package com.Harbinger.Spore.Client.Renderers;

import com.Harbinger.Spore.Client.Layers.AbstractWorkerBodyPart;
import com.Harbinger.Spore.Client.Models.Worker.*;
import com.Harbinger.Spore.Sentities.Fungoid.*;
import com.Harbinger.Spore.Spore;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class WorkerMobRenderer extends MobRenderer<Worker, EntityModel<Worker>> {
    private final EntityModel<Worker> smallModel = getModel();
    private final EntityModel<Worker> mediumModel;
    private final EntityModel<Worker> largeModel;
    private static final ResourceLocation SMALL_FUNGOID = new ResourceLocation(Spore.MODID,
            "textures/entity/matriarch/worker_lv1.png");
    private static final ResourceLocation MEDIUM_FUNGOID = new ResourceLocation(Spore.MODID,
            "textures/entity/worker/worker_lvl2_basebody_texture.png");
    private static final ResourceLocation LARGE_FUNGOID = new ResourceLocation(Spore.MODID,
            "textures/entity/worker/worker_lvl3_basebody_texture.png");
    public WorkerMobRenderer(EntityRendererProvider.Context context) {
        super(context, new Worker_lv1Model<>(), 0.5f);
        mediumModel = new WorkerLevel2BaseBody<>();
        largeModel = new WorkerLevel3BaseBody<>();
        this.addLayer(new WorkerLegLayer(this));
        this.addLayer(new WorkerTailLayer(this));
        this.addLayer(new WorkerArm(this,context.getItemInHandRenderer()));
        this.addLayer(new WorkerExo(this));
    }


    @Override
    public ResourceLocation getTextureLocation(Worker fungoidBlob) {
        if (fungoidBlob.getLevel() == FungoidLevels.LARGE.getLevel()){
            return LARGE_FUNGOID;
        }
        if (fungoidBlob.getLevel() == FungoidLevels.MEDIUM.getLevel()){
            return MEDIUM_FUNGOID;
        }
        return SMALL_FUNGOID;
    }

    @Override
    protected void scale(Worker worker, PoseStack poseStack, float value) {
        int i = worker.getGrowAnim();
        if (i > 0){
            float val = 0.5f + (0.5f * (1f/i));
            poseStack.scale(val,val,val);
        }
        super.scale(worker, poseStack, value);
    }

    @Override
    public void render(Worker worker, float tick, float yaw, PoseStack stack, MultiBufferSource bufferSource, int light) {
        model = worker.getLevel() == FungoidLevels.LARGE.getLevel() ? largeModel : worker.getLevel() == FungoidLevels.MEDIUM.getLevel() ? mediumModel : smallModel;
        int down = worker.getDigDownTicks();
        int up = worker.getDigUpTicks();
        stack.pushPose();
        stack.translate(0,worker.getSwimValue(),0);
        if (down > 0){
            float value =  - (1.5f * ((float) 1 /down));
            stack.translate(0,value,0);
        }
        if (up > 0){
            float value =-2f + (1.5f * ((float) 1 /down));
            stack.translate(0,value,0);
        }
        super.render(worker, tick, yaw, stack, bufferSource, light);
        stack.popPose();
    }

    public static class WorkerLegLayer extends AbstractWorkerBodyPart {
        private final EntityModel<Worker> lv2RegLeg = new WorkerLevel2BaseLegs<>();
        private final EntityModel<Worker> lv2WaterLeg = new WorkerLevel2AquaticLegs<>();
        private final EntityModel<Worker> lv3RegLeg = new WorkerLevel3BaseLegs<>();
        private final EntityModel<Worker> lv3WaterLeg = new WorkerLevel3AquaticLegs<>();
        private final EntityModel<Worker> lv3StepLeg = new WorkerLevel3HoovedLegs<>();
        private static final ResourceLocation LV2_LEG = new ResourceLocation(Spore.MODID,
                "textures/entity/worker/worker_lvl2_baselegs_texture.png");
        private static final ResourceLocation LV2_W_LEG = new ResourceLocation(Spore.MODID,
                "textures/entity/worker/worker_lvl3alvl2_aquaticlegs_texture.png");
        private static final ResourceLocation LV3_LEG = new ResourceLocation(Spore.MODID,
                "textures/entity/worker/worker_lvl3_baselegs_texture.png");
        private static final ResourceLocation LV3_W_LEG = new ResourceLocation(Spore.MODID,
                "textures/entity/worker/worker_lvl3alvl2_aquaticlegs_texture.png");
        private static final ResourceLocation LV3_S_LEG = new ResourceLocation(Spore.MODID,
                "textures/entity/worker/worker_lvl3_hoovedlegs_texture.png");


        public WorkerLegLayer(RenderLayerParent<Worker, EntityModel<Worker>> p_117346_) {
            super(p_117346_);
        }

        @Override
        public EntityModel<Worker> getModel(int level, int part) {
            if (level == FungoidLevels.MEDIUM.getLevel()){
                if (part == WorkerLegs.WATER.getLevel()){
                    return lv2WaterLeg;
                }else {
                    return lv2RegLeg;
                }
            }
            if (level == FungoidLevels.LARGE.getLevel()){
                if (part == WorkerLegs.WATER.getLevel()){
                    return lv3WaterLeg;
                }else if (part == WorkerLegs.ROUGH.getLevel()){
                    return lv3StepLeg;
                }
            }
            return lv3RegLeg;
        }

        @Override
        public ResourceLocation getResource(int level, int part) {
            if (level == FungoidLevels.MEDIUM.getLevel()){
                if (part == WorkerLegs.WATER.getLevel()){
                    return LV2_W_LEG;
                }else {
                    return LV2_LEG;
                }
            }
            if (level == FungoidLevels.LARGE.getLevel()){
                if (part == WorkerLegs.WATER.getLevel()){
                    return LV3_W_LEG;
                }else if (part == WorkerLegs.ROUGH.getLevel()){
                    return LV3_S_LEG;
                }
            }
            return LV3_LEG;
        }

        @Override
        public int getBodyPartType(Worker T) {
            return T.getLegType();
        }
    }
    public static class WorkerTailLayer extends AbstractWorkerBodyPart {
        private final EntityModel<Worker> lv2RegTail = new WorkerLevel2BaseTail<>();
        private final EntityModel<Worker> lv2WaterTail = new WorkerLevel2AquaticTail<>();
        private final EntityModel<Worker> lv2RangedTail = new WorkerLevel2ProjectileTail<>();
        private final EntityModel<Worker> lv3RegTail = new WorkerLevel3BaseTail<>();
        private final EntityModel<Worker> lv3WaterTail = new WorkerLevel3AquaticTail<>();
        private final EntityModel<Worker> lv3RangedTail = new WorkerLevel3ProjectileTail<>();
        private static final ResourceLocation LV2_TAIL = new ResourceLocation(Spore.MODID,
                "textures/entity/worker/worker_lvl2_basetail_texture.png");
        private static final ResourceLocation LV2_W_TAIL = new ResourceLocation(Spore.MODID,
                "textures/entity/worker/worker_lvl3alvl2_aquatictail_texture.png");
        private static final ResourceLocation LV2_S_TAIL = new ResourceLocation(Spore.MODID,
                "textures/entity/worker/worker_lvl3alvl2_projectiletail_texture.png");
        private static final ResourceLocation LV3_TAIL = new ResourceLocation(Spore.MODID,
                "textures/entity/worker/worker_lvl3_basetail_texture.png");
        private static final ResourceLocation LV3_W_TAIL = new ResourceLocation(Spore.MODID,
                "textures/entity/worker/worker_lvl3alvl2_aquatictail_texture.png");
        private static final ResourceLocation LV3_S_TAIL = new ResourceLocation(Spore.MODID,
                "textures/entity/worker/worker_lvl3alvl2_projectiletail_texture.png");


        public WorkerTailLayer(RenderLayerParent<Worker, EntityModel<Worker>> p_117346_) {
            super(p_117346_);
        }

        @Override
        public EntityModel<Worker> getModel(int level, int part) {
            if (level == FungoidLevels.MEDIUM.getLevel()) {
                if (part == WorkerTail.WATER.getLevel())  return lv2WaterTail;
                if (part == WorkerTail.RANGED.getLevel()) return lv2RangedTail;
                return lv2RegTail;
            }
            if (level == FungoidLevels.LARGE.getLevel()) {
                if (part == WorkerTail.WATER.getLevel())  return lv3WaterTail;
                if (part == WorkerTail.RANGED.getLevel()) return lv3RangedTail;
                return lv3RegTail;
            }
            return lv3RegTail;
        }

        @Override
        public ResourceLocation getResource(int level, int part) {
            if (level == FungoidLevels.MEDIUM.getLevel()) {
                if (part == WorkerTail.WATER.getLevel())  return LV2_W_TAIL;
                if (part == WorkerTail.RANGED.getLevel()) return LV2_S_TAIL;
                return LV2_TAIL;
            }
            if (level == FungoidLevels.LARGE.getLevel()) {
                if (part == WorkerTail.WATER.getLevel())  return LV3_W_TAIL;
                if (part == WorkerTail.RANGED.getLevel()) return LV3_S_TAIL;
                return LV3_TAIL;
            }
            return LV3_TAIL;
        }

        @Override
        public int getBodyPartType(Worker T) {
            return T.getTailType();
        }
    }
    public static class WorkerArm extends AbstractWorkerBodyPart {
        private final ItemInHandRenderer itemInHandRenderer;
        private final EntityModel<Worker> lv2arms = new WorkerLevel2BaseArms<>();
        private final EntityModel<Worker> lv3arms = new WorkerLevel3BaseArms<>();
        private final EntityModel<Worker> lv2Sarms = new WorkerLevel2ScytheArms<>();
        private final EntityModel<Worker> lv3Sarms = new WorkerLevel3ScytheArms<>();
        private static final ResourceLocation LV2_ARM = new ResourceLocation(Spore.MODID,
                "textures/entity/worker/worker_lvl3alvl2_basearms_texture.png");
        private static final ResourceLocation LV2_S_ARM = new ResourceLocation(Spore.MODID,
                "textures/entity/worker/worker_lvl3alvl2_scythearms_texture.png");


        public WorkerArm(RenderLayerParent<Worker, EntityModel<Worker>> p_117346_, ItemInHandRenderer itemInHandRenderer) {
            super(p_117346_);
            this.itemInHandRenderer = itemInHandRenderer;
        }

        @Override
        public EntityModel<Worker> getModel(int level, int part) {
            if (level == FungoidLevels.MEDIUM.getLevel()){
                if (part == WorkerArms.ATTACK.getLevel()){
                    return lv2Sarms;
                }else {
                    return lv2arms;
                }
            }
            if (level == FungoidLevels.LARGE.getLevel()){
                if (part == WorkerArms.ATTACK.getLevel()){
                    return lv3Sarms;
                }else {
                    return lv3arms;
                }
            }
            return lv2Sarms;
        }

        @Override
        public ResourceLocation getResource(int level, int part) {
            return part == WorkerArms.ATTACK.getLevel() ? LV2_S_ARM : LV2_ARM;
        }

        @Override
        public int getBodyPartType(Worker T) {
            return T.getArmType();
        }

        @Override
        protected void renderPart(PoseStack poseStack, MultiBufferSource bufferSource, int light, Worker t, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float partialTick, int level, int leg, float scale) {
            EntityModel<Worker> model = getModel(level, leg);
            ResourceLocation texture = getResource(level, leg);

            poseStack.pushPose();
            poseStack.scale(scale, scale, scale);

            this.getParentModel().copyPropertiesTo(model);
            model.prepareMobModel(t, limbSwing, limbSwingAmount, partialTick);
            model.setupAnim(t, limbSwing, limbSwingAmount, ageInTicks + t.tickCount, netHeadYaw, headPitch);
            renderColoredCutoutModel(model, texture, poseStack, bufferSource, light, t, 1, 1, 1);
            if (!(model instanceof ArmPositioning armPositioning)){
                poseStack.popPose();
                return;
            }
            ItemStack stack = t.getMainHandItem();
            poseStack.pushPose();
            {
                for(ModelPart part : armPositioning.getRightArm()){
                    part.translateAndRotate(poseStack);
                }
                poseStack.translate(0.1, 1, -0.1);
                poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
                poseStack.mulPose(Axis.XP.rotationDegrees(120.0F));
                poseStack.scale(1.25f, 1.25f, 1.5f);
                itemInHandRenderer.renderItem(t,stack, ItemDisplayContext.THIRD_PERSON_LEFT_HAND,true,poseStack,bufferSource,light);
            }
            poseStack.popPose();
            ItemStack offStack = t.getOffhandItem();
            poseStack.pushPose();
            {
                for(ModelPart part : armPositioning.getLeftArm()){
                    part.translateAndRotate(poseStack);
                }
                poseStack.translate(0.1, 1, -0.1);
                poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
                poseStack.mulPose(Axis.XP.rotationDegrees(120.0F));
                poseStack.scale(1.25f, 1.25f, 1.25f);
                itemInHandRenderer.renderItem(t,offStack, ItemDisplayContext.THIRD_PERSON_LEFT_HAND,true,poseStack,bufferSource,light);
            }
            poseStack.popPose();

            poseStack.popPose();
        }
    }
    public static class WorkerExo extends RenderLayer<Worker, EntityModel<Worker>> {
        private final EntityModel<Worker> exo = new WorkerLevel3Exoskeleton<>();
        private static final ResourceLocation EXO = new ResourceLocation(Spore.MODID,
                "textures/entity/worker/worker_lvl3_exoskeleton_texture.png");


        public WorkerExo(RenderLayerParent<Worker, EntityModel<Worker>> p_117346_) {
            super(p_117346_);
        }

        @Override
        public void render(PoseStack poseStack, MultiBufferSource multiBufferSource, int i, Worker t, float v, float v1, float v2, float v3, float v4, float v5) {
            boolean currentExo = t.getExoskeleton();
            if (t.getLevel() < 2 || !currentExo){
                return;
            }
            this.getParentModel().copyPropertiesTo(exo);
            exo.prepareMobModel(t, v, v1, v5);
            exo.setupAnim(t, v, v1, v2+t.tickCount, v3, v4);
            renderColoredCutoutModel(exo, EXO, poseStack, multiBufferSource, i, t, 1,1,1);
        }
    }
}
