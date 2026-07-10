package com.Harbinger.Spore.Client.Renderers;

import com.Harbinger.Spore.Client.Models.ChargerBendModel;
import com.Harbinger.Spore.Client.Models.ChargerBits;
import com.Harbinger.Spore.Client.Models.ChargerCrawlingModel;
import com.Harbinger.Spore.Client.Models.ChargerModel;
import com.Harbinger.Spore.Client.Special.BaseInfectedRenderer;
import com.Harbinger.Spore.Sentities.EvolvedInfected.Charger;
import com.Harbinger.Spore.Spore;
import com.google.common.collect.Maps;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.DyeableLeatherItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.armortrim.ArmorTrim;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.ForgeHooksClient;

import javax.annotation.Nullable;
import java.util.*;

@OnlyIn(Dist.CLIENT)
public class ChargerRenderer<Type extends Charger> extends BaseInfectedRenderer<Type , EntityModel<Type>> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(Spore.MODID,
            "textures/entity/charger.png");
    private static final ResourceLocation EYES_TEXTURE = new ResourceLocation(Spore.MODID,
            "textures/entity/empty.png");
    private final EntityModel<Type> defModel = this.getModel();
    private final EntityModel<Type> bendModel = new ChargerBendModel<>();
    private final EntityModel<Type> crawlingModel = new ChargerCrawlingModel<>();
    public ChargerRenderer(EntityRendererProvider.Context context) {
        super(context, new ChargerModel<>(context.bakeLayer(ChargerModel.LAYER_LOCATION)), 0.5f);
        addLayer(new ChargerArmorLayer<>(this, context.getModelManager()));
    }
    @Override
    public ResourceLocation getTextureLocation(Type entity) {
        return TEXTURE;
    }

    @Override
    public ResourceLocation eyeLayerTexture() {
        return EYES_TEXTURE;
    }

    @Override
    public void render(Type type, float value1, float value2, PoseStack stack, MultiBufferSource bufferSource, int light) {
        model = type.getVariant() == Charger.CHARGER_WALK_MODIFIER.BEND ? bendModel : type.getVariant() == Charger.CHARGER_WALK_MODIFIER.CRAWL ? crawlingModel : defModel;
        super.render(type, value1, value2, stack, bufferSource, light);
    }

    public static class ChargerArmorLayer<T extends Charger> extends RenderLayer<T, EntityModel<T>> {
        private static final Map<String, ResourceLocation> ARMOR_LOCATION_CACHE = Maps.newHashMap();
        private final TextureAtlas armorTrimAtlas;
        private static final ResourceLocation BLOOD_LAYER1 = new ResourceLocation(Spore.MODID,
                "textures/overlay/blood_overlay.png");
        private static final ResourceLocation BLOOD_LAYER2 = new ResourceLocation(Spore.MODID,
                "textures/overlay/blood_overlay_2.png");
        public ChargerArmorLayer(RenderLayerParent<T, EntityModel<T>> renderLayerParent, ModelManager manager) {
            super(renderLayerParent);
            armorTrimAtlas = manager.getAtlas(Sheets.ARMOR_TRIMS_SHEET);
        }

        @Override
        public void render(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float v, float v1, float v2, float v3, float v4, float v5) {
            if (!(getParentModel() instanceof ChargerBits bits)){
                return;
            }
            renderArmorPart(entity,EquipmentSlot.HEAD,bits.HeadWear(),bits.HeadList(),poseStack,bufferSource, packedLight);
            renderArmorPart(entity,EquipmentSlot.CHEST,bits.Chest(),bits.ChestList(),poseStack,bufferSource, packedLight);
            renderArmorPart(entity,EquipmentSlot.CHEST,bits.LeftArm(),bits.LeftArmList(),poseStack,bufferSource, packedLight);
            renderArmorPart(entity,EquipmentSlot.CHEST,bits.RightArm(),bits.RightArmList(),poseStack,bufferSource, packedLight);
            renderArmorPart(entity,EquipmentSlot.LEGS,bits.RightLeg(),bits.RightLegList(),poseStack,bufferSource, packedLight);
            renderArmorPart(entity,EquipmentSlot.LEGS,bits.LeftLeg(),bits.LeftLegList(),poseStack,bufferSource, packedLight);
        }


        private void renderArmorPart(T entity, EquipmentSlot slot , ModelPart arm, List<ModelPart> path, PoseStack stack, MultiBufferSource bufferSource, int packedLight){
            ItemStack itemStack = entity.getItemBySlot(slot);
            boolean flag = itemStack.hasFoil();
            if (itemStack.getItem() instanceof ArmorItem armorItem){
                stack.pushPose();
                for (ModelPart modelPart : path){
                    modelPart.translateAndRotate(stack);
                }
                arm.visible = true;
                if (armorItem instanceof DyeableLeatherItem) {
                    int i = ((DyeableLeatherItem)armorItem).getColor(itemStack);
                    float f = (float)(i >> 16 & 255) / 255.0F;
                    float f1 = (float)(i >> 8 & 255) / 255.0F;
                    float f2 = (float)(i & 255) / 255.0F;
                    renderArmor(arm,slot,stack,bufferSource,packedLight,OverlayTexture.NO_OVERLAY,f,f1,f2,1,this.getArmorResource(entity, itemStack, slot, (String)null),flag);
                } else {
                    renderArmor(arm,slot,stack,bufferSource,packedLight,OverlayTexture.NO_OVERLAY,1,1,1,1,this.getArmorResource(entity, itemStack, slot, (String)null),flag);
                }
                ArmorTrim.getTrim(entity.level().registryAccess(), itemStack).ifPresent((p_289638_) -> {
                    this.renderTrim(arm,armorItem.getMaterial(), stack, bufferSource, packedLight, p_289638_, flag);
                });
                stack.popPose();
            }
        }
        private void renderArmor(ModelPart part,EquipmentSlot slot, PoseStack stack, MultiBufferSource bufferSource, int packedLight, int packedOverlay, float r, float g, float b, float alpha, ResourceLocation location, boolean glint){
            VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityCutoutNoCull(location));
            part.render(stack, consumer, packedLight, packedOverlay,  r,g,b,alpha);
            if (glint){
                part.render(stack, bufferSource.getBuffer(RenderType.entityGlint()), packedLight, packedOverlay,r,g,b,  alpha);
            }
            renderBloodLayer(part,slot,stack,bufferSource,packedLight);
        }


        private void renderTrim(ModelPart modelPart,ArmorMaterial material, PoseStack stack, MultiBufferSource source, int light, ArmorTrim armorTrim, boolean flag) {
            TextureAtlasSprite textureatlassprite = this.armorTrimAtlas.getSprite(flag ? armorTrim.innerTexture(material) : armorTrim.outerTexture(material));
            VertexConsumer vertexconsumer = textureatlassprite.wrap(source.getBuffer(Sheets.armorTrimsSheet()));
            modelPart.render(stack, vertexconsumer, light, OverlayTexture.NO_OVERLAY, 1,1,1,1);
        }

        private void renderBloodLayer(ModelPart part,EquipmentSlot slot, PoseStack stack, MultiBufferSource bufferSource, int packedLight){
            VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityTranslucent(slot == EquipmentSlot.LEGS ? BLOOD_LAYER2 : BLOOD_LAYER1));
            part.render(stack,consumer,packedLight,OverlayTexture.NO_OVERLAY);
        }

        public ResourceLocation getArmorResource(Entity entity, ItemStack stack, EquipmentSlot slot, @Nullable String type) {
            ArmorItem item = (ArmorItem)stack.getItem();
            String texture = item.getMaterial().getName();
            String domain = "minecraft";
            int idx = texture.indexOf(58);
            if (idx != -1) {
                domain = texture.substring(0, idx);
                texture = texture.substring(idx + 1);
            }

            String s1 = String.format(Locale.ROOT, "%s:textures/models/armor/%s_layer_%d%s.png", domain, texture,slot == EquipmentSlot.LEGS ? 2 :  1, type == null ? "" : String.format(Locale.ROOT, "_%s", type));
            s1 = ForgeHooksClient.getArmorTexture(entity, stack, s1, slot, type);
            ResourceLocation resourcelocation = ARMOR_LOCATION_CACHE.get(s1);
            if (resourcelocation == null) {
                resourcelocation = new ResourceLocation(s1);
                ARMOR_LOCATION_CACHE.put(s1, resourcelocation);
            }
            return resourcelocation;
        }
    }


}