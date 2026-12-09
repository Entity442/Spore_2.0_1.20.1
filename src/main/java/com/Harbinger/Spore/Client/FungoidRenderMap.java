package com.Harbinger.Spore.Client;

import com.Harbinger.Spore.Client.Models.MatriarchBits.MobBits.InfHumanMTPart;
import com.Harbinger.Spore.Client.Models.Worker.Worker_lv1Model;
import com.Harbinger.Spore.Spore;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;

import java.util.HashMap;
import java.util.Map;

public class FungoidRenderMap {
    public static final Map<Integer, BodyBit> RENDERING_PARTS = new HashMap<>(){{
        put(0,new BodyBit(new Worker_lv1Model<>(),new ResourceLocation(Spore.MODID, "textures/entity/matriarch/worker_lv1.png")));
    }};


    public static class BodyBit{
        protected final EntityModel<LivingEntity> model;
        protected final RenderType renderType;
        public BodyBit(EntityModel<LivingEntity> model, ResourceLocation textureLocation) {
            this.model = model;
            this.renderType = RenderType.entityCutoutNoCull(textureLocation);
        }

        public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks,float limb,float limbSwing,float head, float yaw){
            stack.pushPose();
            stack.mulPose(Axis.ZP.rotationDegrees(-180F));
            stack.mulPose(Axis.YP.rotationDegrees(living.yBodyRot + 180));
            stack.translate(0, -1.25F, 0);
            model.setupAnim(living,limb,limbSwing,ticks,yaw,head);
            model.renderToBuffer(stack,buffer.getBuffer(renderType),light, OverlayTexture.NO_OVERLAY, 1,1,1,1);
            stack.popPose();
        }
    }
}
