package com.Harbinger.Spore.Client.Renderers;

import com.Harbinger.Spore.Client.Models.MatriarchBits.MatriarchBase;
import com.Harbinger.Spore.Sentities.Matriarch.Matriarch;
import com.Harbinger.Spore.Spore;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class MatriarchRenderer<T extends Matriarch> extends MobRenderer<T, MatriarchBase<T>> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(Spore.MODID, "textures/entity/blank.png");
    public MatriarchRenderer(EntityRendererProvider.Context context) {
        super(context, new MatriarchBase<>(), 3);
    }

    @Override
    public ResourceLocation getTextureLocation(T t) {
        return TEXTURE;
    }
}
