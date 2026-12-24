package com.Harbinger.Spore.Client.Renderers;

import com.Harbinger.Spore.Client.Models.TODModel;
import com.Harbinger.Spore.Client.Models.ZoaholicModel;
import com.Harbinger.Spore.Client.Special.BaseBlockEntityRenderer;
import com.Harbinger.Spore.SBlockEntities.TodBEntity;
import com.Harbinger.Spore.SBlockEntities.ZoaholicBlockEntity;
import com.Harbinger.Spore.Spore;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class TodRenderer extends BaseBlockEntityRenderer<TodBEntity> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(Spore.MODID,"textures/block/tod/tod.png");
    private static final ResourceLocation GLASS = new ResourceLocation(Spore.MODID,"textures/block/tod/tod_glass.png");
    public TodRenderer() {
        super(new TODModel<>());
    }
    @Override
    public ResourceLocation getTexture(TodBEntity block) {
        return TEXTURE;
    }

    @Override
    public void render(@NotNull TodBEntity blockEntity, float partialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight, int pPackedOverlay) {
        super.render(blockEntity, partialTicks, pPoseStack, pBuffer, pPackedLight, pPackedOverlay);
        if (unRenderBlock(blockEntity)){
            renderGlassTransparency(blockEntity,pPoseStack,pBuffer,pPackedLight,pPackedOverlay);
        }
    }

    public void renderGlassTransparency(TodBEntity blockEntity,PoseStack stack,MultiBufferSource bufferSource, int pPackedLight, int pPackedOverlay){
        VertexConsumer vertexConsumer = bufferSource.getBuffer(RenderType.entityTranslucent(GLASS));
        this.setModelScale(stack,blockEntity);
        this.getModel().renderToBuffer(stack,vertexConsumer,pPackedLight, pPackedOverlay,1,1,1,1);
    }


    @Override
    public void setModelScale(PoseStack pPoseStack, TodBEntity block) {
        int e = block.getSide();
        setModelScale(pPoseStack,block,e);
    }
}
