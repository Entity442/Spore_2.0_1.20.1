package com.Harbinger.Spore.Client.Renderers;

import com.Harbinger.Spore.Client.MatriarchMobPartsMap;
import com.Harbinger.Spore.Client.Models.MatriarchBits.SinkerModel;
import com.Harbinger.Spore.Sentities.Utility.Sinker;
import com.Harbinger.Spore.Spore;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class SinkerRenderer<Type extends Sinker> extends MobRenderer<Type , SinkerModel<Type>> {
    private final ItemInHandRenderer renderer;
    private static final ResourceLocation TEXTURE = new ResourceLocation(Spore.MODID,
            "textures/entity/matriarch/sinker.png");
    public SinkerRenderer(EntityRendererProvider.Context context) {
        super(context, new SinkerModel<>(), 0.5f);
        renderer = context.getItemInHandRenderer();
    }
    @Override
    public ResourceLocation getTextureLocation(Type entity) {
        return TEXTURE;
    }

    @Override
    public void render(Type type, float val, float partial, PoseStack stack, MultiBufferSource bufferSource, int light) {
        super.render(type, val, partial, stack, bufferSource, light);
        if (MatriarchMobPartsMap.RENDERING_PARTS.containsKey(type.getGrow())){
            MatriarchMobPartsMap.RENDERING_PARTS.get(type.getGrow()).render(type,stack,bufferSource,light,(type.tickCount + partial),renderer);
        }
    }
}