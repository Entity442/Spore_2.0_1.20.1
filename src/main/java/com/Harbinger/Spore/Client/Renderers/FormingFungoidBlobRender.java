package com.Harbinger.Spore.Client.Renderers;

import com.Harbinger.Spore.Client.FungoidRenderMap;
import com.Harbinger.Spore.Client.Layers.TranslucentLayer;
import com.Harbinger.Spore.Client.Models.FormingFungoidModel;
import com.Harbinger.Spore.Sentities.Fungoid.FungoidBlob;
import com.Harbinger.Spore.Spore;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class FormingFungoidBlobRender extends MobRenderer<FungoidBlob, EntityModel<FungoidBlob>> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(Spore.MODID,
            "textures/entity/matriarch/fungoid_forming.png");
    public FormingFungoidBlobRender(EntityRendererProvider.Context context) {
        super(context, new FormingFungoidModel<>(), 0.5f);
        this.addLayer(new FungoidMembrane<>(this));
    }

    @Override
    public ResourceLocation getTextureLocation(FungoidBlob fungoidBlob) {
        return TEXTURE;
    }

    public static class FungoidMembrane<T extends FungoidBlob> extends TranslucentLayer<T> {
        private static final ResourceLocation SYRINGE = new ResourceLocation(Spore.MODID,
                "textures/entity/eyes/fungoid_blob_membrane.png");

        public FungoidMembrane(RenderLayerParent<T, EntityModel<T>> p_117346_) {
            super(p_117346_);
        }

        @Override
        public ResourceLocation getTexture(T type) {
            return SYRINGE;
        }
    }


    @Override
    public void render(FungoidBlob fungoidBlob, float yaw, float ticks, PoseStack stack, MultiBufferSource bufferSource, int light) {
        float f8 = fungoidBlob.walkAnimation.speed(ticks);
        float f5 = fungoidBlob.walkAnimation.position(ticks);
        float f = Mth.rotLerp(ticks, fungoidBlob.yBodyRotO, fungoidBlob.yBodyRot);
        float f1 = Mth.rotLerp(ticks, fungoidBlob.yHeadRotO, fungoidBlob.yHeadRot);
        float f6 = Mth.lerp(ticks, fungoidBlob.xRotO, fungoidBlob.getXRot());
        float f2 = f1 - f;
        stack.pushPose();
        float size = 1 - (1 * (Math.max(1,fungoidBlob.getGrowth())/FungoidBlob.MAX_GROWTH));
        stack.scale(size,size,size);
        super.render(fungoidBlob, yaw, ticks, stack, bufferSource, light);
        stack.popPose();
        stack.pushPose();
        float size2 = 1 - ((float) 1 / Math.max(1,fungoidBlob.getGrowth()));
        stack.scale(size2,size2,size2);
        FungoidRenderMap.BodyBit bodyBit = FungoidRenderMap.RENDERING_PARTS.get(fungoidBlob.getFungoidType());
        bodyBit.render(fungoidBlob,stack,bufferSource,light,(fungoidBlob.tickCount + ticks),f5,f8,f6,f2);
        stack.popPose();
    }
}
