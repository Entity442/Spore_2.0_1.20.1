package com.Harbinger.Spore.Client.Renderers;

import com.Harbinger.Spore.Client.Layers.TranslucentLayer;
import com.Harbinger.Spore.Client.Models.FormingFungoidModel;
import com.Harbinger.Spore.Sentities.Fungoid.FungoidBlob;
import com.Harbinger.Spore.Spore;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.resources.ResourceLocation;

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

}
