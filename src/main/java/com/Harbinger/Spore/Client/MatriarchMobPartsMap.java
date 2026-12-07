package com.Harbinger.Spore.Client;

import com.Harbinger.Spore.Client.Layers.SporeRenderTypes;
import com.Harbinger.Spore.Client.Models.ConductorBrain;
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
import net.minecraft.util.Mth;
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
               model.setupAnim(living,0,0,ticks,0,0);
               model.renderToBuffer(stack,buffer.getBuffer(renderType),light, OverlayTexture.NO_OVERLAY, 1,1,1,1);
               model.renderToBuffer(stack,buffer.getBuffer(overlay),light, OverlayTexture.NO_OVERLAY, r,g,b,0.25f);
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
                    stack.mulPose(Axis.YP.rotationDegrees(180.0F));
                    stack.translate(0.15,0.35,-0.15);
                    itemInHandRenderer.renderItem(living,Potion, ItemDisplayContext.THIRD_PERSON_LEFT_HAND,true,stack,buffer,light);
                }
                stack.popPose();
            }
        });
        put(7,new BodyBit(new InfPillagerMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/inf_pillager.png")){
            private final ItemStack BOW = new ItemStack(Items.CROSSBOW);

            @Override
            public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks, ItemInHandRenderer itemInHandRenderer) {
                super.render(living, stack, buffer, light, ticks, itemInHandRenderer);
                stack.pushPose();
                if (model instanceof ItemUsageMT mt){
                    for(ModelPart part : mt.getModelList()){
                        part.translateAndRotate(stack);
                    }
                    stack.mulPose(Axis.YP.rotationDegrees(180.0F));
                    stack.translate(0.15,0.35,-0.15);
                    itemInHandRenderer.renderItem(living,BOW, ItemDisplayContext.THIRD_PERSON_LEFT_HAND,true,stack,buffer,light);
                }
                stack.popPose();
            }
        });
        put(8,new BodyBit(new InfPillagerCMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/inf_pillager_captain.png")){
            private final ItemStack BOW = new ItemStack(Items.CROSSBOW);

            @Override
            public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks, ItemInHandRenderer itemInHandRenderer) {
                super.render(living, stack, buffer, light, ticks, itemInHandRenderer);
                stack.pushPose();
                if (model instanceof ItemUsageMT mt){
                    for(ModelPart part : mt.getModelList()){
                        part.translateAndRotate(stack);
                    }
                    stack.mulPose(Axis.YP.rotationDegrees(180.0F));
                    stack.translate(0.15,0.35,-0.15);
                    itemInHandRenderer.renderItem(living,BOW, ItemDisplayContext.THIRD_PERSON_LEFT_HAND,true,stack,buffer,light);
                }
                stack.popPose();
            }
        });
        put(9,new BodyBit(new InfHazmatMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/inf_hazmat.png")));
        put(10,new BodyBit(new InfHazmatTMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/inf_hazmat.png")));
        put(11,new BodyBit(new InfHazmatCMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/inebriater.png")));
        put(12,new BodyBit(new InfBairnMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/bairn/bairn_human.png")));
        put(13,new BodyBit(new InfDrownMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/inf_drowned.png")));
        put(14,new BodyBit(new KnightMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/knight.png")));
        put(15,new BodyBit(new BraiomilMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/baio.png")));
        put(16,new BodyBit(new GrieferMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/griefer.png")));
        put(17,new BodyBit(new GrieferMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/griefer_toxic.png")));
        put(18,new BodyBit(new GrieferMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/griefer_radioactive.png")));
        put(19,new BodyBit(new GrieferMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/griefer_bile.png")));
        put(20,new BodyBit(new GrieferMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/griefer_napalm.png")));
        put(21,new BodyBit(new BusserMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/busser.png")));
        put(22,new BodyBit(new BusserMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/busser_aggressive.png")){
            @Override
            public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks, ItemInHandRenderer itemInHandRenderer) {
                stack.pushPose();
                stack.scale(1.2f,1.2f,1.2f);
                model.setupAnim(living,0,0,ticks,0,0);
                model.renderToBuffer(stack,buffer.getBuffer(renderType),light, OverlayTexture.NO_OVERLAY, 1,1,1,1);
                model.renderToBuffer(stack,buffer.getBuffer(overlay),light, OverlayTexture.NO_OVERLAY, r,g,b,0.25f);
                stack.popPose();
            }
        });
        put(23,new BodyBit(new ToxicBusserMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/toxic_busser.png")));
        put(24,new BodyBit(new BusserBomberMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/busserbomber.png")));
        put(25,new BodyBit(new TransportBusserTMPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/transported_bussy.png")));
        put(26,new BodyBit(new LeaperMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/leaper.png")));
        put(27,new BodyBit(new SpitterMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/spitter.png")));
        put(28,new BodyBit(new SpitterMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/exploding_spitter.png")));
        put(29,new BodyBit(new SpitterMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/spitter_bile.png")));
        put(30,new BodyBit(new SpitterDMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/spitter_dual.png")));
        put(31,new BodyBit(new SpitterSMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/sniper_spitter.png")));
        put(32,new BodyBit(new SlasherMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/slasher.png")));
        put(33,new BodyBit(new SlasherMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/piercer.png")));
        put(34,new BodyBit(new SlasherMMPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/smasher_slasher.png")));
        put(35,new BodyBit(new SlasherGMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/grabber.png")));
        put(36,new BodyBit(new ScrewSlasherMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/screwer.png")));
        put(37,new BodyBit(new StalkerMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/stalker/stalker.png")));
        put(38,new BodyBit(new BruteMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/brute.png")));
        put(39,new BodyBit(new HowlerMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/howler.png")));
        put(40,new BodyBit(new HowlerBMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/freaky_howler.png")));
        put(41,new BodyBit(new HowlerSMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/sculkhowler.png")){
            @Override
            public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks, ItemInHandRenderer itemInHandRenderer) {
                stack.pushPose();
                model.setupAnim(living,0,0,ticks,0,0);
                model.renderToBuffer(stack,buffer.getBuffer(renderType),light, OverlayTexture.NO_OVERLAY, 1,1,1,1);
                stack.popPose();
            }
        });
        put(42,new BodyBit(new HowlerFMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/forlorn_howler.png")));
        put(43,new BodyBit(new HowlerMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/swarmer_howler.png")));
        put(44,new BodyBit(new VolatileTMPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/volatile.png")){
            private static final ResourceLocation GLOW = new ResourceLocation(Spore.MODID,
                    "textures/entity/volatile_pulsation.png");

            @Override
            public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks, ItemInHandRenderer itemInHandRenderer) {
                super.render(living, stack, buffer, light, ticks, itemInHandRenderer);
                stack.pushPose();
                VertexConsumer type = buffer.getBuffer(SporeRenderTypes.glowingTranslucent(GLOW));
                float alpha = 0.5F + 0.5F * Mth.sin(ticks * 0.1F);
                model.renderToBuffer(stack,type,light, OverlayTexture.NO_OVERLAY, 1,1,1,alpha);
                stack.popPose();
            }
        });
        put(45,new BodyBit(new GorgonMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/gorgon.png")){
            private static final ResourceLocation GLOW = new ResourceLocation(Spore.MODID,
                    "textures/entity/gorgon_light.png");

            @Override
            public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks, ItemInHandRenderer itemInHandRenderer) {
                super.render(living, stack, buffer, light, ticks, itemInHandRenderer);
                stack.pushPose();
                VertexConsumer type = buffer.getBuffer(SporeRenderTypes.glowingTranslucent(GLOW));
                float alpha = 0.5F + 0.5F * Mth.sin(ticks * 0.1F);
                model.renderToBuffer(stack,type,light, OverlayTexture.NO_OVERLAY, 1,1,1,alpha);
                stack.popPose();
            }
        });
        put(46,new BodyBit(new MephiticMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/mephitic.png")){
            private final ItemStack Potion = PotionUtils.setPotion(new ItemStack(Items.SPLASH_POTION), Spotion.MYCELIUM_POTION.get());
            private static final ResourceLocation GLOW = new ResourceLocation(Spore.MODID,
                    "textures/entity/eyes/mephitic_glow.png");

            @Override
            public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks, ItemInHandRenderer itemInHandRenderer) {
                super.render(living, stack, buffer, light, ticks, itemInHandRenderer);
                stack.pushPose();
                VertexConsumer type = buffer.getBuffer(SporeRenderTypes.glowingTranslucent(GLOW));
                float alpha = 0.5F + 0.5F * Mth.sin(ticks * 0.1F);
                model.renderToBuffer(stack,type,light, OverlayTexture.NO_OVERLAY, 1,1,1,alpha);
                stack.popPose();
                stack.pushPose();
                if (model instanceof ItemUsageMT mt){
                    for(ModelPart part : mt.getModelList()){
                        part.translateAndRotate(stack);
                    }
                    stack.mulPose(Axis.YP.rotationDegrees(180.0F));
                    itemInHandRenderer.renderItem(living,Potion, ItemDisplayContext.THIRD_PERSON_LEFT_HAND,true,stack,buffer,light);
                }
                stack.popPose();
            }
        });
        put(47,new BodyBit(new ScavengerMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/scavenger.png")));
        put(48,new BodyBit(new JagdMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/jagdhund.png")));
        put(49,new BodyBit(new ThornMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/vervathorn.png")));
        put(50,new BodyBit(new ThornMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/toxic_vervathorn.png")));
        put(51,new BodyBit(new ThornCMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/cactus_verva.png")));
        put(52,new BodyBit(new ThornMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/verdathorn_skewerer.png")));
        put(53,new BodyBit(new ThornMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/roller_verva.png")));
        put(54,new BodyBit(new BloaterMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/bloater.png")));
        put(55,new BodyBit(new NaiadMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/naiad.png")));
        put(56,new BodyBit(new NaiadTMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/naiad_triton.png")));
        put(57,new BodyBit(new NaiadTTMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/turtle_naiad.png")));
        put(58,new BodyBit(new NaiadHMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/hippo_naiad.png")));
        put(59,new BodyBit(new NaiadBMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/naiad_sing.png")));
        put(60,new BodyBit(new EvokerMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/inf_evoker.png")){
            private final ItemStack TOTEM = new ItemStack(Items.TOTEM_OF_UNDYING);

            @Override
            public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks, ItemInHandRenderer itemInHandRenderer) {
                super.render(living, stack, buffer, light, ticks, itemInHandRenderer);
                stack.pushPose();
                if (model instanceof ItemUsageMT mt){
                    for(ModelPart part : mt.getModelList()){
                        part.translateAndRotate(stack);
                    }
                    stack.mulPose(Axis.YP.rotationDegrees(180.0F));
                    stack.translate(0.15,0.35,-0.15);
                    itemInHandRenderer.renderItem(living,TOTEM, ItemDisplayContext.THIRD_PERSON_LEFT_HAND,true,stack,buffer,light);
                }
                stack.popPose();
            }
        });
        put(61,new BodyBit(new VindicatorMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/inf_vindicator.png")){
            private final ItemStack AXE = new ItemStack(Items.IRON_AXE);

            @Override
            public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks, ItemInHandRenderer itemInHandRenderer) {
                super.render(living, stack, buffer, light, ticks, itemInHandRenderer);
                stack.pushPose();
                if (model instanceof ItemUsageMT mt){
                    for(ModelPart part : mt.getModelList()){
                        part.translateAndRotate(stack);
                    }
                    stack.mulPose(Axis.YP.rotationDegrees(180.0F));
                    stack.translate(0.15,0.35,-0.15);
                    itemInHandRenderer.renderItem(living,AXE, ItemDisplayContext.THIRD_PERSON_LEFT_HAND,true,stack,buffer,light);
                }
                stack.popPose();
            }
        });
        put(62,new BodyBit(new InebriatorMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/inebriater.png")){
            private static final ResourceLocation GLOW = new ResourceLocation(Spore.MODID,
                    "textures/entity/eyes/inebriater_ef.png");

            @Override
            public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks, ItemInHandRenderer itemInHandRenderer) {
                super.render(living, stack, buffer, light, ticks, itemInHandRenderer);
                stack.pushPose();
                VertexConsumer type = buffer.getBuffer(SporeRenderTypes.glowingTranslucent(GLOW));
                float alpha = 0.5F + 0.5F * Mth.sin(ticks * 0.1F);
                model.renderToBuffer(stack,type,light, OverlayTexture.NO_OVERLAY, 1,1,1,alpha);
                stack.popPose();
            }
        });
        put(63,new BodyBit(new ChemistMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/chemist.png")));
        put(64,new BodyBit(new ChemistMMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/chemist_mechanic.png")));
        put(65,new BodyBit(new ChemistPMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/pyro_chemist.png")));
        put(66,new BodyBit(new ChemistMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/burst_chemist.png")));
        put(67,new BodyBit(new ChemistMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/spreader_chemist.png")));
        put(68,new BodyBit(new ConductorMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/conductor.png")){
            private static final ResourceLocation POWER_LOCATION = new ResourceLocation("textures/entity/creeper/creeper_armor.png");
            @Override
            public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks, ItemInHandRenderer itemInHandRenderer) {
                super.render(living, stack, buffer, light, ticks, itemInHandRenderer);
                if (!(model instanceof ConductorBrain brain)){
                    return;
                }
                ModelPart part = brain.getBrain();
                VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.energySwirl(POWER_LOCATION, living.tickCount * 0.01F % 1.0F, ticks * 0.01F % 1.0F));
                part.render(stack, vertexconsumer, light, OverlayTexture.NO_OVERLAY, -8355712,1,1,1);
            }
        });
        put(69,new BodyBit(new ConductorMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/chained_conductor.png")){
            private static final ResourceLocation POWER_LOCATION = new ResourceLocation("textures/entity/creeper/creeper_armor.png");
            @Override
            public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks, ItemInHandRenderer itemInHandRenderer) {
                super.render(living, stack, buffer, light, ticks, itemInHandRenderer);
                if (!(model instanceof ConductorBrain brain)){
                    return;
                }
                ModelPart part = brain.getBrain();
                VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.energySwirl(POWER_LOCATION, living.tickCount * 0.01F % 1.0F, ticks * 0.01F % 1.0F));
                part.render(stack, vertexconsumer, light, OverlayTexture.NO_OVERLAY, -8355712,1,1,1);
            }
        });
        put(70,new BodyBit(new ConductorSMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/surge_conductor.png")){
            private static final ResourceLocation POWER_LOCATION = new ResourceLocation("textures/entity/creeper/creeper_armor.png");
            @Override
            public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks, ItemInHandRenderer itemInHandRenderer) {
                super.render(living, stack, buffer, light, ticks, itemInHandRenderer);
                if (!(model instanceof ConductorBrain brain)){
                    return;
                }
                ModelPart part = brain.getBrain();
                VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.energySwirl(POWER_LOCATION, living.tickCount * 0.01F % 1.0F, ticks * 0.01F % 1.0F));
                part.render(stack, vertexconsumer, light, OverlayTexture.NO_OVERLAY, -8355712,1,1,1);
            }
        });
        put(71,new BodyBit(new ConductorCMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/chainer_conductor.png")){
            private static final ResourceLocation POWER_LOCATION = new ResourceLocation("textures/entity/creeper/creeper_armor.png");
            @Override
            public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks, ItemInHandRenderer itemInHandRenderer) {
                super.render(living, stack, buffer, light, ticks, itemInHandRenderer);
                if (!(model instanceof ConductorBrain brain)){
                    return;
                }
                ModelPart part = brain.getBrain();
                VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.energySwirl(POWER_LOCATION, living.tickCount * 0.01F % 1.0F, ticks * 0.01F % 1.0F));
                part.render(stack, vertexconsumer, light, OverlayTexture.NO_OVERLAY, -8355712,1,1,1);
            }
        });
        put(72,new BodyBit(new ConductorMMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/magnetic_conductor.png")));
        put(73,new BodyBit(new NucleaMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/nuckelave.png")));
        put(74,new BodyBit(new ProtectorMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/protector.png")){
            private final ItemStack BOW = new ItemStack(Items.ENDER_PEARL);

            @Override
            public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks, ItemInHandRenderer itemInHandRenderer) {
                super.render(living, stack, buffer, light, ticks, itemInHandRenderer);
                stack.pushPose();
                if (model instanceof ItemUsageMT mt){
                    for(ModelPart part : mt.getModelList()){
                        part.translateAndRotate(stack);
                    }
                    stack.mulPose(Axis.YP.rotationDegrees(180.0F));
                    stack.translate(0.15,0.35,-0.15);
                    itemInHandRenderer.renderItem(living,BOW, ItemDisplayContext.THIRD_PERSON_LEFT_HAND,true,stack,buffer,light);
                }
                stack.popPose();
            }
        });
        put(75,new BodyBit(new ProtectorSMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/studded_protector.png")){
            private final ItemStack BOW = new ItemStack(Items.ENDER_PEARL);

            @Override
            public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks, ItemInHandRenderer itemInHandRenderer) {
                super.render(living, stack, buffer, light, ticks, itemInHandRenderer);
                stack.pushPose();
                if (model instanceof ItemUsageMT mt){
                    for(ModelPart part : mt.getModelList()){
                        part.translateAndRotate(stack);
                    }
                    stack.mulPose(Axis.YP.rotationDegrees(180.0F));
                    stack.translate(0.15,0.35,-0.15);
                    itemInHandRenderer.renderItem(living,BOW, ItemDisplayContext.THIRD_PERSON_LEFT_HAND,true,stack,buffer,light);
                }
                stack.popPose();
            }
        });
        put(76,new BodyBit(new ProtectorCMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/collector_protector.png")){
            private final ItemStack BOW = new ItemStack(Items.ENDER_PEARL);

            @Override
            public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks, ItemInHandRenderer itemInHandRenderer) {
                super.render(living, stack, buffer, light, ticks, itemInHandRenderer);
                stack.pushPose();
                if (model instanceof ItemUsageMT mt){
                    for(ModelPart part : mt.getModelList()){
                        part.translateAndRotate(stack);
                    }
                    stack.mulPose(Axis.YP.rotationDegrees(180.0F));
                    stack.translate(0.15,0.35,-0.15);
                    itemInHandRenderer.renderItem(living,BOW, ItemDisplayContext.THIRD_PERSON_LEFT_HAND,true,stack,buffer,light);
                }
                stack.popPose();
            }
        });
        put(77,new BodyBit(new ProtectorMMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/moss_protector.png")){
            private final ItemStack BOW = new ItemStack(Items.ENDER_PEARL);

            @Override
            public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks, ItemInHandRenderer itemInHandRenderer) {
                super.render(living, stack, buffer, light, ticks, itemInHandRenderer);
                stack.pushPose();
                if (model instanceof ItemUsageMT mt){
                    for(ModelPart part : mt.getModelList()){
                        part.translateAndRotate(stack);
                    }
                    stack.mulPose(Axis.YP.rotationDegrees(180.0F));
                    stack.translate(0.15,0.35,-0.15);
                    itemInHandRenderer.renderItem(living,BOW, ItemDisplayContext.THIRD_PERSON_LEFT_HAND,true,stack,buffer,light);
                }
                stack.popPose();
            }
        });
        put(78,new BodyBit(new ProtectorBMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/bulka_protector.png")){
            private final ItemStack BOW = new ItemStack(Items.ENDER_PEARL);

            @Override
            public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks, ItemInHandRenderer itemInHandRenderer) {
                super.render(living, stack, buffer, light, ticks, itemInHandRenderer);
                stack.pushPose();
                if (model instanceof ItemUsageMT mt){
                    for(ModelPart part : mt.getModelList()){
                        part.translateAndRotate(stack);
                    }
                    stack.mulPose(Axis.YP.rotationDegrees(180.0F));
                    stack.translate(0.15,0.35,-0.15);
                    itemInHandRenderer.renderItem(living,BOW, ItemDisplayContext.THIRD_PERSON_LEFT_HAND,true,stack,buffer,light);
                }
                stack.popPose();
            }
        });
        put(79,new BodyBit(new GargoyleMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/gargoyle.png")));
        put(80,new BodyBit(new GargoyleMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/blooming_gargoyle.png")));
        put(81,new BodyBit(new GargoyleVMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/valk_gargoyle.png")));
        put(82,new BodyBit(new GargoyleBMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/bomber_gargoyle.png")));
        put(83,new BodyBit(new GargoyleIMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/bile_gargoyle.png")));
        put(84,new BodyBit(new PlaguedMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/plagued.png")));
        put(85,new BodyBit(new LaceratorMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/lacerator.png")));
        put(86,new BodyBit(new BioBlobMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/biobloob.png")));
        put(87,new BodyBit(new SauglingMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/saugling.png")));
        put(88,new BodyBit(new ChargerMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/charger.png")));
        put(89,new BodyBit(new InquisitorMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/inquisitor.png")));
        put(90,new BodyBit(new BrotMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/brotkatze.png")));
        put(91,new BodyBit(new WendigoMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/wendigo.png")));
        put(92,new BodyBit(new GroberMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/grober.png")));
        put(93,new BodyBit(new BeserkerMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/beserker.png")));
        put(94,new BodyBit(new HevokerMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/hyper_evoker.png")));
        put(95,new BodyBit(new HollenMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/hollenhund.png")));
        put(96,new BodyBit(new AxenMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/hindicator.png")));
        put(97,new BodyBit(new OgreMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/ogre.png")));
        put(98,new BodyBit(new SpecterMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/specter.png")));
        put(99,new BodyBit(new VanguardMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/vanguard.png")){
            private final ItemStack BOW = new ItemStack(Items.CROSSBOW);

            @Override
            public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks, ItemInHandRenderer itemInHandRenderer) {
                super.render(living, stack, buffer, light, ticks, itemInHandRenderer);
                stack.pushPose();
                if (model instanceof ItemUsageMT mt){
                    for(ModelPart part : mt.getModelList()){
                        part.translateAndRotate(stack);
                    }
                    stack.mulPose(Axis.YP.rotationDegrees(180.0F));
                    stack.translate(0.15,0.35,-0.15);
                    stack.scale(1.5f,1.5f,1.5f);
                    itemInHandRenderer.renderItem(living,BOW, ItemDisplayContext.THIRD_PERSON_LEFT_HAND,true,stack,buffer,light);
                }
                stack.popPose();
            }
        });
        put(100,new BodyBit(new ReaperMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/reaper.png")));
        put(101,new BodyBit(new ScamperMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/scamper.png")));
        put(102,new BodyBit(new GastgaberMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/gast.png")));
        put(103,new BodyBit(new UberMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/uberdosis.png")));
        put(104,new BodyBit(new PteroMTPart<>(),new ResourceLocation(Spore.MODID, "textures/entity/pteravore.png")));
    }};



    public static class BodyBit{
        protected final EntityModel<LivingEntity> model;
        protected final RenderType renderType;
        protected final RenderType overlay;
        protected static final int TINT = -10092442;
        protected static final float r = (float) (TINT >> 16 & 255) / 255.0F;
        protected static final float g = (float) (TINT >> 8 & 255) / 255.0F;
        protected static final float b = (float) (TINT & 255) / 255.0F;
        public BodyBit(EntityModel<LivingEntity> model, ResourceLocation textureLocation) {
            this.model = model;
            this.renderType = RenderType.entityCutoutNoCull(textureLocation);
            this.overlay = RenderType.entityTranslucent(textureLocation);
        }

        public void render(LivingEntity living, PoseStack stack, MultiBufferSource buffer, int light, float ticks, ItemInHandRenderer itemInHandRenderer){
            stack.pushPose();
            model.setupAnim(living,0,0,ticks,0,0);
            model.renderToBuffer(stack,buffer.getBuffer(renderType),light, OverlayTexture.NO_OVERLAY, 1,1,1,1);
            model.renderToBuffer(stack,buffer.getBuffer(overlay),light, OverlayTexture.NO_OVERLAY, r,g,b,0.5f);
            stack.popPose();
        }
    }
}
