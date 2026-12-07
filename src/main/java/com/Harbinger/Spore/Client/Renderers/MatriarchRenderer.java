package com.Harbinger.Spore.Client.Renderers;

import com.Harbinger.Spore.Client.MatriarchMobPartsMap;
import com.Harbinger.Spore.Client.Models.MatriarchBits.*;
import com.Harbinger.Spore.Sentities.AmbientSparks;
import com.Harbinger.Spore.Sentities.Matriarch.IkMatriarchBody;
import com.Harbinger.Spore.Sentities.Matriarch.IkMatriarchCoolingTendrils;
import com.Harbinger.Spore.Sentities.Matriarch.Matriarch;
import com.Harbinger.Spore.Sentities.Matriarch.TentacleVectorHelper;
import com.Harbinger.Spore.Spore;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class MatriarchRenderer<T extends Matriarch> extends MobRenderer<T, MatriarchBase<T>> {
    private final ItemInHandRenderer itemInHandRenderer;
    private final MatriarchFaceModel<T> face = new MatriarchFaceModel<>();
    private final CoolingTentacle<T> coolingBit = new CoolingTentacle<>();
    private final CoolingTentacleTip<T> coolingTipBit = new CoolingTentacleTip<>();
    private final MatriarchSegment1<T> baseSegModel = new MatriarchSegment1<>();
    private final MatriarchSegment2<T> midSegModel = new MatriarchSegment2<>();
    private final MatriarchSegment2<T> midSegModel2 = new MatriarchSegment2<>();
    private final MatriarchSegment3<T> preEndSegModel = new MatriarchSegment3<>();
    private final Segment<T> segment = new Segment<>();
    private final SegmentTip<T> segmentTip = new SegmentTip<>();
    private final EntityModel<T> chains = new ConductorRenderer.BoltBit<>();
    private static final ResourceLocation COOLING_TENTACLE = new ResourceLocation(Spore.MODID, "textures/entity/matriarch/cooling_tentacle.png");
    private static final ResourceLocation MATRIARCH_TIPS = new ResourceLocation(Spore.MODID, "textures/entity/matriarch/segment.png");
    private static final ResourceLocation MATRIARCH_MIDDLE = new ResourceLocation(Spore.MODID, "textures/entity/matriarch/matriarch_seg_1.png");
    private static final ResourceLocation MATRIARCH_BASE = new ResourceLocation(Spore.MODID, "textures/entity/matriarch/matriarch_base.png");
    private static final ResourceLocation MATRIARCH_FACE = new ResourceLocation(Spore.MODID, "textures/entity/matriarch/matriarch_face.png");
    public MatriarchRenderer(EntityRendererProvider.Context context) {
        super(context, new MatriarchBase<>(), 12);
        itemInHandRenderer = context.getItemInHandRenderer();
    }

    @Override
    public ResourceLocation getTextureLocation(T t) {
        return MATRIARCH_BASE;
    }

    @Override
    public void render(T type, float yaw, float partial, PoseStack stack, MultiBufferSource bufferSource, int light) {
        boolean spawn = type.getSpawnTick() > 0;
        if (spawn) {
            float a = type.getBbHeight();
            int spawnTick = type.getSpawnTick();
            float value = -a + (a / ((float) Matriarch.SPAWN_TICK / spawnTick));
            if (!Float.isFinite(value)) {
                value = 0;
            }
            stack.pushPose();
            stack.translate(0, value, 0);
            super.render(type, yaw, partial, stack, bufferSource, light);
            stack.popPose();
        } else {
            super.render(type, yaw, partial, stack, bufferSource, light);
        }

        handleOpening(type);
        Vec3 entityPos = type.getPosition(partial);
        stack.pushPose();
        {
            stack.translate(-entityPos.x, -entityPos.y + 2, -entityPos.z);
            if (!type.isInvisible()){
                renderTentacle(stack,type,light, bufferSource, type.getMatriarchBody(),partial);
                stack.translate(0,-2,0);
                for (IkMatriarchCoolingTendrils ikMatriarchCoolingTendrils : type.getCoolingTendril()){
                    renderCoolingTentacle(stack,type,light,bufferSource,ikMatriarchCoolingTendrils,partial);
                }
                for (int slot : type.getOffensiveTentacleSlots()) {renderOffensiveTentacle(stack, type, light, bufferSource, type.getMatriarchOffensiveTentacles(slot), partial);}

                for (AmbientSparks sparks : type.getSparks()){
                    renderChain(sparks.getConnections(),stack,light,bufferSource,false);
                }
            }
            stack.popPose();
        }
    }
    private void renderChain(List<Vec3> entities, PoseStack stack, int light, MultiBufferSource buffer,boolean extra) {
        if (entities == null || entities.size() < 2) return;
        Vec3 origin = null;

        for (Vec3 currentPos : entities) {
            renderConnection(origin, currentPos, light, stack, buffer,extra);
            origin = currentPos;
        }
    }
    private void renderConnection(Vec3 from, Vec3 to,int light, PoseStack stack, MultiBufferSource buffer,boolean extra) {
        if (from == null || to == null) return;
        Vec3 direction = to.subtract(from);
        float length = (float) direction.length();
        if (length < 0.0001f) return;
        float thickness = extra ? 2 : 1;
        direction = direction.normalize();

        float yaw = (float) Math.atan2(direction.x, direction.z);
        float pitch = (float) -Math.asin(direction.y);
        stack.pushPose();
        {
            stack.translate(from.x, from.y, from.z);
            stack.mulPose(Axis.YP.rotation(yaw));
            stack.mulPose(Axis.XP.rotation(pitch));
            stack.pushPose();
            {
                stack.mulPose(Axis.XP.rotationDegrees(90));
                stack.translate(0,-length/2,0);
                stack.scale(thickness,length*1.05f,thickness);
                VertexConsumer consumer = buffer.getBuffer(RenderType.lightning());
                renderBit(stack,light,consumer);
            }
            stack.popPose();
        }
        stack.popPose();
    }
    public void renderBit(PoseStack stack,int light,VertexConsumer consumer){
        chains.renderToBuffer(stack,consumer,light, OverlayTexture.NO_OVERLAY, 1,1,1,1);
    }
    public EntityModel<T> getModelForBit(int i){
        return switch (i) {
            case 1 -> baseSegModel;
            case 2 -> midSegModel;
            case 3 -> midSegModel2;
            case 4 -> preEndSegModel;
            default -> face;
        };
    }
    public void handleOpening(T type){
        baseSegModel.setOpen(type.getSegment1HPR());
        midSegModel.setOpen(type.getSegment2HPR());
        midSegModel2.setOpen(type.getSegment3HPR());
        preEndSegModel.setOpen(type.getSegment4HPR());
        baseSegModel.setBrainOpen(type.getSegment1HPR() && type.getHeatOpening());
        midSegModel.setBrainOpen(type.getSegment2HPR() && type.getHeatOpening());
        midSegModel2.setBrainOpen(type.getSegment3HPR() && type.getHeatOpening());
        preEndSegModel.setBrainOpen(type.getSegment4HPR() && type.getHeatOpening());
    }

    @Override
    public boolean shouldRender(
            T e,
            Frustum camera,
            double camX,
            double camY,
            double camZ
    ) {
        return e.distanceToSqr(camX, camY, camZ) <= 1024.0 * 1024.0;
    }

    private void renderTentacle(PoseStack stack, T type, int light, MultiBufferSource buffer, IkMatriarchBody body, float partial) {
        Vec3[] segments = body.getEntities();
        if (segments == null || segments.length < 2) return;
        float hurtTime = type.hurtTime - partial;
        float flashIntensity = 0.0F;
        Vec3 origin = null;
        if (hurtTime > 0) {
            flashIntensity = Math.min(hurtTime / 10.0F, 1.0F);
        }
        float baseG = 1;
        float baseB = 1;
        float flash = flashIntensity * 0.5f;
        float g = Mth.lerp(flash, baseG, 0.2f);
        float b = Mth.lerp(flash, baseB, 0.2f);

        for (int i = 0; i < segments.length; i++) {
            Vec3 currentPos = segments[i];
            renderConnection(origin, currentPos,type,light, stack, buffer,partial,1,g,b,i == segments.length-1,i);
            origin = currentPos;
        }
    }
    private void renderConnection(Vec3 from, Vec3 to, T parent, int light, PoseStack stack, MultiBufferSource buffer, float partial
            , float r, float g, float b,boolean last,int count) {
        if (from == null || to == null) return;
        Vec3 direction = to.subtract(from);
        float length = (float) direction.length();
        if (length < 0.0001f) return;

        direction = direction.normalize();
        float yaw = (float) Math.atan2(direction.x, direction.z);
        float pitch = (float) -Math.asin(direction.y);
        stack.pushPose();
        {
            stack.translate(from.x, from.y, from.z);
            stack.mulPose(Axis.YP.rotation(yaw));
            stack.mulPose(Axis.XP.rotation(pitch));
            stack.pushPose();
            {
                VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(last ? MATRIARCH_FACE : MATRIARCH_MIDDLE));
                EntityModel<T> matriarch = last ? face  : getModelForBit(count);
                stack.mulPose(Axis.XP.rotationDegrees( 90));
                stack.translate(0,length/2,0);
                matriarch.setupAnim(parent,0,0,parent.tickCount + partial,0,0);
                matriarch.renderToBuffer(stack,consumer,light, OverlayTexture.NO_OVERLAY, r,g,b,1);
            }
            stack.popPose();
        }
        stack.popPose();
    }
    public float getSegmentThickness(int index,int size) {
        float progress = (float) index / Math.max(1, size - 1);
        return Mth.lerp(progress, 0.5f, 4f);
    }
    private void renderOffensiveTentacle(PoseStack stack, T type, int light, MultiBufferSource buffer, List<TentacleVectorHelper> tendrils, float partial) {
        if (tendrils.size() < 2) return;
        float hurtTime = type.hurtTime - partial;
        float flashIntensity = 0.0F;
        Vec3 origin = null;
        if (hurtTime > 0) {
            flashIntensity = Math.min(hurtTime / 10.0F, 1.0F);
        }
        float baseG = 1;
        float baseB = 1;
        float flash = flashIntensity * 0.5f;
        float g = Mth.lerp(flash, baseG, 0.2f);
        float b = Mth.lerp(flash, baseB, 0.2f);
        for (int i = 0; i < tendrils.size(); i++) {
            boolean last = i == 1;
            Vec3 currentPos = tendrils.get(i).vec3();
            renderOffensive(origin, currentPos,type ,light,getSegmentThickness(i,tendrils.size()),tendrils.get(i),i,buffer, stack,partial,1,g,b,last);
            origin = currentPos;
        }
    }
    private void renderCoolingTentacle(PoseStack stack, T type, int light, MultiBufferSource buffer, IkMatriarchCoolingTendrils tendrils, float partial) {
        Vec3[] segments = tendrils.getEntities();
        if (segments == null || segments.length < 2) return;
        float hurtTime = type.hurtTime - partial;
        float flashIntensity = 0.0F;
        Vec3 origin = null;
        if (hurtTime > 0) {
            flashIntensity = Math.min(hurtTime / 10.0F, 1.0F);
        }
        float baseG = 1;
        float baseB = 1;
        float flash = flashIntensity * 0.5f;
        float g = Mth.lerp(flash, baseG, 0.2f);
        float b = Mth.lerp(flash, baseB, 0.2f);
        VertexConsumer segmentConsumer  = buffer.getBuffer(RenderType.entityTranslucent(COOLING_TENTACLE));
        for (int i = 0; i < segments.length; i++) {
            boolean last = i == tendrils.getSize();
            Vec3 currentPos = segments[i];
            float size = tendrils.getSizes()[i];
            renderConnection(origin, currentPos,type,segmentConsumer ,light,size, stack,partial,1,g,b,last);
            origin = currentPos;
            if (last){
                break;
            }
        }
    }
    private void renderConnection(Vec3 from, Vec3 to, T parent,VertexConsumer consumer, int light,float size, PoseStack stack, float partial
            , float r, float g, float b,boolean last) {
        if (from == null || to == null) return;
        Vec3 direction = to.subtract(from);
        float length = (float) direction.length();
        if (length < 0.0001f) return;
        EntityModel<T> entityModel = last ? coolingTipBit : coolingBit;
        direction = direction.normalize();

        float yaw = (float) Math.atan2(direction.x, direction.z);
        float pitch = (float) -Math.asin(direction.y);
        stack.pushPose();
        {
            stack.translate(from.x, from.y, from.z);
            stack.mulPose(Axis.YP.rotation(yaw));
            stack.mulPose(Axis.XP.rotation(pitch));
            stack.pushPose();
            {
                stack.mulPose(Axis.XP.rotationDegrees( 90));
                stack.translate(0,-length/2,0);
                stack.scale(size,length*1.05f,size);
                entityModel.setupAnim(parent,0,0,parent.tickCount + partial,0,0);
                entityModel.renderToBuffer(stack,consumer,light, OverlayTexture.NO_OVERLAY, r,g,b,1);
            }
            stack.popPose();
        }
        stack.popPose();
    }
    private void renderOffensive(Vec3 from, Vec3 to, T parent, int light,float size,TentacleVectorHelper vectorHelper,int i,MultiBufferSource buffer, PoseStack stack, float partial
            , float r, float g, float b,boolean last) {
        if (from == null || to == null) return;
        Vec3 direction = to.subtract(from);
        float length = (float) direction.length();
        if (length < 0.0001f) return;
        EntityModel<T> entityModel = last ? segmentTip : segment;
        direction = direction.normalize();
        float ticks = parent.tickCount + partial;
        float yaw = (float) Math.atan2(direction.x, direction.z);
        float pitch = (float) -Math.asin(direction.y);
        stack.pushPose();
        {
            stack.translate(from.x, from.y, from.z);
            stack.mulPose(Axis.YP.rotation(yaw));
            stack.mulPose(Axis.XP.rotation(pitch));

            stack.pushPose();
            {
                stack.mulPose(Axis.XP.rotationDegrees( 90));
                stack.translate(0,-length/2,0);
                stack.pushPose();
                stack.scale(size,1,size);
                VertexConsumer segmentConsumer  = buffer.getBuffer(RenderType.entityCutoutNoCull(MATRIARCH_TIPS));
                entityModel.renderToBuffer(stack,segmentConsumer,light, OverlayTexture.NO_OVERLAY, r,g,b,1);
                stack.popPose();
                if (MatriarchMobPartsMap.RENDERING_PARTS.containsKey(vectorHelper.id())){
                    float range = (size * 0.75f);
                    stack.scale(range,range,range);
                    MatriarchMobPartsMap.RENDERING_PARTS.get(vectorHelper.id()).render(parent,stack,buffer,light,ticks,itemInHandRenderer);
                }
            }
            stack.popPose();
        }
        stack.popPose();
    }
}
