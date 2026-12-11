package com.Harbinger.Spore.Client.Renderers;

import com.Harbinger.Spore.Client.Models.Worker.*;
import com.Harbinger.Spore.Sentities.Fungoid.*;
import com.Harbinger.Spore.Spore;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;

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
        this.addLayer(new WorkerArm(this));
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
    public void render(Worker worker, float tick, float yaw, PoseStack stack, MultiBufferSource bufferSource, int light) {
        model = worker.getLevel() == FungoidLevels.LARGE.getLevel() ? largeModel : worker.getLevel() == FungoidLevels.MEDIUM.getLevel() ? mediumModel : smallModel;
        super.render(worker, tick, yaw, stack, bufferSource, light);
    }

    public static class WorkerLegLayer extends RenderLayer<Worker, EntityModel<Worker>> {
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
        public EntityModel<Worker> getModel(Worker entity){
            if (entity.getLevel() == FungoidLevels.MEDIUM.getLevel()){
                if (entity.getLegType() == WorkerLegs.WATER.getLevel()){
                    return lv2WaterLeg;
                }else {
                    return lv2RegLeg;
                }
            }
            if (entity.getLevel() == FungoidLevels.LARGE.getLevel()){
                if (entity.getLegType() == WorkerLegs.WATER.getLevel()){
                    return lv3WaterLeg;
                }else if (entity.getLegType() == WorkerLegs.ROUGH.getLevel()){
                    return lv3StepLeg;
                }
            }
            return lv3RegLeg;
        }

        public ResourceLocation getResource(Worker entity){
            if (entity.getLevel() == FungoidLevels.MEDIUM.getLevel()){
                if (entity.getLegType() == WorkerLegs.WATER.getLevel()){
                    return LV2_W_LEG;
                }else {
                    return LV2_LEG;
                }
            }
            if (entity.getLevel() == FungoidLevels.LARGE.getLevel()){
                if (entity.getLegType() == WorkerLegs.WATER.getLevel()){
                    return LV3_W_LEG;
                }else if (entity.getLegType() == WorkerLegs.ROUGH.getLevel()){
                    return LV3_S_LEG;
                }
            }
            return LV3_LEG;
        }

        @Override
        public void render(PoseStack poseStack, MultiBufferSource multiBufferSource, int i, Worker t, float v, float v1, float v2, float v3, float v4, float v5) {
            if (t.isInvisible() || t.getLevel() == 0){
                return;
            }
            EntityModel<Worker> model = getModel(t);
            ResourceLocation location = getResource(t);
            this.getParentModel().copyPropertiesTo(model);
            model.prepareMobModel(t, v, v1, v5);
            model.setupAnim(t, v, v1, v2+t.tickCount, v3, v4);
            renderColoredCutoutModel(model, location, poseStack, multiBufferSource, i, t, 1,1,1);
        }
    }
    public static class WorkerTailLayer extends RenderLayer<Worker, EntityModel<Worker>> {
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
        public EntityModel<Worker> getModel(Worker entity){
            if (entity.getLevel() == FungoidLevels.MEDIUM.getLevel()){
                if (entity.getLegType() == WorkerTail.WATER.getLevel()){
                    return lv2WaterTail;
                }else if (entity.getLegType() == WorkerTail.RANGED.getLevel()) {
                    return lv2RangedTail;
                }else {
                    return lv2RegTail;
                }
            }
            if (entity.getLevel() == FungoidLevels.LARGE.getLevel()){
                if (entity.getLegType() == WorkerTail.WATER.getLevel()){
                    return lv3WaterTail;
                }else if (entity.getLegType() == WorkerTail.RANGED.getLevel()) {
                    return lv3RangedTail;
                }else {
                    return lv3RegTail;
                }
            }
            return lv3RegTail;
        }

        public ResourceLocation getResource(Worker entity){
            if (entity.getLevel() == FungoidLevels.MEDIUM.getLevel()){
                if (entity.getLegType() == WorkerTail.WATER.getLevel()){
                    return LV2_W_TAIL;
                }else if (entity.getLegType() == WorkerTail.RANGED.getLevel()) {
                    return LV2_S_TAIL;
                }else {
                    return LV2_TAIL;
                }
            }
            if (entity.getLevel() == FungoidLevels.LARGE.getLevel()){
                if (entity.getLegType() == WorkerTail.WATER.getLevel()){
                    return LV3_W_TAIL;
                }else if (entity.getLegType() == WorkerTail.RANGED.getLevel()) {
                    return LV3_S_TAIL;
                }else {
                    return LV3_TAIL;
                }
            }
            return LV3_TAIL;
        }

        @Override
        public void render(PoseStack poseStack, MultiBufferSource multiBufferSource, int i, Worker t, float v, float v1, float v2, float v3, float v4, float v5) {
            if (t.isInvisible() || t.getLevel() == 0){
                return;
            }
            EntityModel<Worker> model = getModel(t);
            ResourceLocation location = getResource(t);
            this.getParentModel().copyPropertiesTo(model);
            model.prepareMobModel(t, v, v1, v5);
            model.setupAnim(t, v, v1, v2+t.tickCount, v3, v4);
            renderColoredCutoutModel(model, location, poseStack, multiBufferSource, i, t, 1,1,1);
        }
    }
    public static class WorkerArm extends RenderLayer<Worker, EntityModel<Worker>> {
        private final EntityModel<Worker> lv2arms = new WorkerLevel2BaseArms<>();
        private final EntityModel<Worker> lv2Sarms = new WorkerLevel2ScytheArms<>();
        private final EntityModel<Worker> lv3Sarms = new WorkerLevel3ScytheArms<>();
        private static final ResourceLocation LV2_ARM = new ResourceLocation(Spore.MODID,
                "textures/entity/worker/worker_lvl3alvl2_basearms_texture.png");
        private static final ResourceLocation LV2_S_ARM = new ResourceLocation(Spore.MODID,
                "textures/entity/worker/worker_lvl3alvl2_scythearms_texture.png");


        public WorkerArm(RenderLayerParent<Worker, EntityModel<Worker>> p_117346_) {
            super(p_117346_);
        }
        public EntityModel<Worker> getModel(Worker entity){
            if (entity.getLevel() == FungoidLevels.MEDIUM.getLevel()){
                if (entity.getLegType() == WorkerArms.ATTACK.getLevel()){
                    return lv2Sarms;
                }else {
                    return lv2arms;
                }
            }
            if (entity.getLevel() == FungoidLevels.LARGE.getLevel()){
                if (entity.getLegType() == WorkerArms.ATTACK.getLevel()){
                    return lv3Sarms;
                }
            }
            return null;
        }

        public ResourceLocation getResource(Worker entity){
            return entity.getLegType() == WorkerArms.ATTACK.getLevel() ? LV2_S_ARM : LV2_ARM;
        }

        @Override
        public void render(PoseStack poseStack, MultiBufferSource multiBufferSource, int i, Worker t, float v, float v1, float v2, float v3, float v4, float v5) {
            if (t.isInvisible() || t.getLevel() == 0){
                return;
            }
            EntityModel<Worker> model = getModel(t);
            ResourceLocation location = getResource(t);
            if (model == null){
                return;
            }
            this.getParentModel().copyPropertiesTo(model);
            model.prepareMobModel(t, v, v1, v5);
            model.setupAnim(t, v, v1, v2+t.tickCount, v3, v4);
            renderColoredCutoutModel(model, location, poseStack, multiBufferSource, i, t, 1,1,1);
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
            if (t.isInvisible() || t.getLevel() < 2 || !t.getExoskeleton()){
                return;
            }
            this.getParentModel().copyPropertiesTo(exo);
            exo.prepareMobModel(t, v, v1, v5);
            exo.setupAnim(t, v, v1, v2+t.tickCount, v3, v4);
            renderColoredCutoutModel(exo, EXO, poseStack, multiBufferSource, i, t, 1,1,1);
        }
    }
}
