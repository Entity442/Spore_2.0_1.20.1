package com.Harbinger.Spore.Client.Renderers;

import com.Harbinger.Spore.Client.Models.TODModel;
import com.Harbinger.Spore.Client.Models.ZoaholicModel;
import com.Harbinger.Spore.Client.Special.BaseBlockEntityRenderer;
import com.Harbinger.Spore.Client.Special.BlockEntityModel;
import com.Harbinger.Spore.SBlockEntities.TodBEntity;
import com.Harbinger.Spore.SBlockEntities.ZoaholicBlockEntity;
import com.Harbinger.Spore.Sentities.AmbientBlockSparks;
import com.Harbinger.Spore.Sentities.AmbientSparks;
import com.Harbinger.Spore.Spore;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

import java.util.List;

@OnlyIn(Dist.CLIENT)
public class TodRenderer extends BaseBlockEntityRenderer<TodBEntity> {
    private final BoltBit<?> chains = new BoltBit<>();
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
        if (blockEntity.getSparks().isEmpty()){
            return;
        }
        BlockPos entityPos = blockEntity.getBlockPos();
        pPoseStack.pushPose();
        pPoseStack.translate(-entityPos.getX(), -entityPos.getY(), -entityPos.getZ());
        for (AmbientBlockSparks sparks : blockEntity.getSparks()){
            renderChain(sparks.getConnections(),pPoseStack,pPackedLight,pBuffer);
        }
        pPoseStack.popPose();
    }
    public void renderBit(PoseStack stack,int light,VertexConsumer consumer){
        chains.renderToBuffer(stack,consumer,light, OverlayTexture.NO_OVERLAY, 1,1,1,1);
    }
    private void renderChain(List<Vec3> entities, PoseStack stack, int light, MultiBufferSource buffer) {
        if (entities == null || entities.size() < 2) return;
        Vec3 origin = null;

        for (Vec3 currentPos : entities) {
            renderConnection(origin, currentPos, light, stack, buffer);
            origin = currentPos;
        }
    }
    private void renderConnection(Vec3 from, Vec3 to,int light, PoseStack stack, MultiBufferSource buffer) {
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
                stack.mulPose(Axis.XP.rotationDegrees(90));
                stack.translate(0,-length/2,0);
                stack.scale(1,length*1.05f,1);
                VertexConsumer consumer = buffer.getBuffer(RenderType.lightning());
                renderBit(stack,light,consumer);
            }
            stack.popPose();
        }
        stack.popPose();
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

    public static class BoltBit<T extends TodBEntity> extends BlockEntityModel<T> {
        // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
         private final ModelPart bone;

        public BoltBit() {
            ModelPart root = createBodyLayer().bakeRoot();
            this.bone = root.getChild("bone");
        }

        @Override
        public void setupAnim(T entity, float ageInTicks) {

        }

        public static LayerDefinition createBodyLayer() {
            MeshDefinition meshdefinition = new MeshDefinition();
            PartDefinition partdefinition = meshdefinition.getRoot();

            PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -16.0F, -0.5F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

            return LayerDefinition.create(meshdefinition, 32, 32);
        }



        @Override
        public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float r, float g, float b, float alpha) {
            bone.render(poseStack, vertexConsumer, packedLight, packedOverlay,r,g,b, alpha);
        }
    }
}
