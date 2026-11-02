package com.Harbinger.Spore.Client;

import com.Harbinger.Spore.Client.Models.MatriarchBits.MobBits.*;
import com.Harbinger.Spore.Core.Spotion;
import com.Harbinger.Spore.Spore;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import java.util.HashMap;
import java.util.Map;

@OnlyIn(Dist.CLIENT)
public class MatriarchMobPartsMap {

    public static final Map<Integer,BodyBit> RENDERING_PARTS = new HashMap<>(){{
       put(0,new BodyBit(new InfHumanMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/infected.png")));
       put(1,new BodyBit(new InfHumanMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/inf_husk.png")){
           @Override
           public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks,ItemInHandRenderer handRenderer) {
               stack.pushPose();
               stack.scale(1.2f,1.2f,1.2f);
               VertexConsumer consumer = buffer.getBuffer(renderType);
               model.setupAnim(living,0,0,ticks,0,0);
               model.renderToBuffer(stack,consumer,light, OverlayTexture.NO_OVERLAY, 1,1,1,1);
               stack.popPose();
           }
       });
        put(2,new BodyBit(new InfPlayerMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/player/inf_player_steve.png")));
        put(3,new BodyBit(new InfVillagerMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/villager/in_villager.png")));
        put(4,new BodyBit(new InfVillagerMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/z_villager/inf_zombie_villager.png")));
        put(5,new BodyBit(new InfVillagerMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/inf_wanderer.png")));
        put(6,new BodyBit(new InfWitchMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/inf_witch.png")){
            private final ItemStack Potion = PotionUtils.setPotion(new ItemStack(Items.SPLASH_POTION), Spotion.MYCELIUM_POTION.get());

            @Override
            public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks, ItemInHandRenderer itemInHandRenderer) {
                super.render(living, stack, buffer, light, ticks, itemInHandRenderer);
                stack.pushPose();
                if (model instanceof ItemUsageMT mt){
                    for(ModelPart part : mt.getModelList()){
                        part.translateAndRotate(stack);
                    }
                    stack.mulPose(Axis.XP.rotationDegrees(-90.0F));
                    stack.mulPose(Axis.YP.rotationDegrees(180.0F));
                    stack.translate(-0.45,-0.1,0.1);
                    itemInHandRenderer.renderItem(living,Potion, ItemDisplayContext.THIRD_PERSON_LEFT_HAND,true,stack,buffer,light);
                }
                stack.popPose();
            }
        });
    }};



    public static class BodyBit{
        protected final EntityModel<LivingEntity> model;
        protected final RenderType renderType;
        public BodyBit(EntityModel<LivingEntity> model, ResourceLocation textureLocation) {
            this.model = model;
            this.renderType = RenderType.entityCutout(textureLocation);
        }

        public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks, ItemInHandRenderer itemInHandRenderer){
            stack.pushPose();
            model.setupAnim(living,0,0,ticks,0,0);
            model.renderToBuffer(stack,buffer.getBuffer(renderType),light, OverlayTexture.NO_OVERLAY, 1,1,1,1);
            stack.popPose();
        }
    }
}
