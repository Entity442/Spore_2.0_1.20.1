package com.Harbinger.Spore.Client.Renderers;

import com.Harbinger.Spore.Client.Models.MatriarchBits.Others.SinkerModel;
import com.Harbinger.Spore.Sentities.Matriarch.Others.Sinker;
import com.Harbinger.Spore.Spore;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class SinkerRenderer<Type extends Sinker> extends MobRenderer<Type , SinkerModel<Type>> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(Spore.MODID,
            "textures/entity/matriarch/sinker.png");
    public SinkerRenderer(EntityRendererProvider.Context context) {
        super(context, new SinkerModel<>(), 0.5f);
    }
    @Override
    public ResourceLocation getTextureLocation(Type entity) {
        return TEXTURE;
    }

}