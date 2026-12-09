package com.Harbinger.Spore.Client.Renderers;

import com.Harbinger.Spore.Client.Layers.SporeRenderTypes;
import com.Harbinger.Spore.Client.Models.InebriaterModel;
import com.Harbinger.Spore.Client.Models.MatriarchBits.Others.CradleModel;
import com.Harbinger.Spore.Client.Models.MatriarchBits.Others.CradleTendrilEndModel;
import com.Harbinger.Spore.Client.Models.MatriarchBits.Others.CradleTendrilModel;
import com.Harbinger.Spore.Sentities.EvolvedInfected.Inebriator;
import com.Harbinger.Spore.Sentities.Matriarch.CradleGrabTentacle;
import com.Harbinger.Spore.Sentities.Matriarch.IkMatriarchBody;
import com.Harbinger.Spore.Sentities.Matriarch.Others.Cradle;
import com.Harbinger.Spore.Spore;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import java.util.List;

@OnlyIn(Dist.CLIENT)
public class CradleRenderer<Type extends Cradle> extends OrganoidMobRenderer<Type , CradleModel<Type>> {
    protected final CradleTendrilModel<Type> tendrilModel = new CradleTendrilModel<>();
    protected final CradleTendrilEndModel<Type> tendrilEndModel = new CradleTendrilEndModel<>();

    private static final ResourceLocation TEXTURE = new ResourceLocation(Spore.MODID,
            "textures/entity/matriarch/cradle.png");
    private static final ResourceLocation TENTACLE = new ResourceLocation(Spore.MODID,
            "textures/entity/matriarch/cradle_tendril.png");
    private static final ResourceLocation TENTACLE_TIP = new ResourceLocation(Spore.MODID,
            "textures/entity/matriarch/cradle_tendril_end.png");
    public CradleRenderer(EntityRendererProvider.Context context) {
        super(context, new CradleModel<>(), 0.5f);
        this.addLayer(new CradleGlow<>(this));
    }
    @Override
    public ResourceLocation getTextureLocation(Type entity) {
        return TEXTURE;
    }


    @Override
    public void render(Type type, float val, float partial, PoseStack poseStack, MultiBufferSource source, int light) {
        super.render(type, val, partial, poseStack, source, light);
        Vec3 entityPos = type.getPosition(partial);
        poseStack.pushPose();
        {
            poseStack.translate(-entityPos.x, -entityPos.y + 2, -entityPos.z);
            if (!type.isInvisible()){
                renderTentacle(poseStack,type,light,source,type.getTentacle(),partial);
            }
        }
        poseStack.popPose();
    }
    private void renderTentacle(PoseStack stack, Type type, int light, MultiBufferSource buffer, CradleGrabTentacle body, float partial) {
        List<Vec3> segments = body.getEntities();
        if (segments == null || segments.size() < 2) return;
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
        for (int i = 0; i < segments.size(); i++) {
            Vec3 currentPos = segments.get(i);
            renderConnection(origin, currentPos,light, stack, buffer,1,g,b,i == 1);
            origin = currentPos;
        }
    }
    private void renderConnection(Vec3 from, Vec3 to, int light, PoseStack stack, MultiBufferSource buffer
            , float r, float g, float b,boolean last) {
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
                VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(last ? TENTACLE_TIP : TENTACLE));
                stack.mulPose(Axis.XP.rotationDegrees( 90));
                stack.translate(0,-length/2,0);
                EntityModel<Type> entityModel = last ? tendrilEndModel : tendrilModel;
                entityModel.renderToBuffer(stack,consumer,light, OverlayTexture.NO_OVERLAY, r,g,b,1);
            }
            stack.popPose();
        }
        stack.popPose();
    }

    static class CradleGlow<T extends Cradle,M extends CradleModel<T>> extends RenderLayer<T, M> {
        private static final ResourceLocation TOXIN_TEXTURE = new ResourceLocation(Spore.MODID,
                "textures/entity/eyes/cradle_glow.png");
        public CradleGlow(RenderLayerParent<T, M> p_117346_) {
            super(p_117346_);
        }
        @Override
        public void render(PoseStack matrixStack, MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
            if (!entity.isInvisible()){
                float alpha = 0.5F + 0.5F * Mth.sin(ageInTicks * 0.1F);
                VertexConsumer vertexConsumer = buffer.getBuffer(SporeRenderTypes.glowingTranslucent(TOXIN_TEXTURE));
                getParentModel().renderToBuffer(matrixStack, vertexConsumer, packedLight, 15728640, 1.0F, 1.0F, 1.0F, alpha);
            }
        }
    }
}