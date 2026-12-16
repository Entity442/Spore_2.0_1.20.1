package com.Harbinger.Spore.Client.Layers;

import com.Harbinger.Spore.Sentities.Fungoid.Worker;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public abstract class AbstractWorkerBodyPart  extends RenderLayer<Worker, EntityModel<Worker>> {
    private static final int TRANSITION_TICKS = 40;
    private final Map<UUID, BodyTransition> transitions = new HashMap<>();
    public AbstractWorkerBodyPart(RenderLayerParent<Worker, EntityModel<Worker>> layerParent) {
        super(layerParent);
    }

    public abstract EntityModel<Worker> getModel(int level, int part);
    public abstract ResourceLocation getResource(int level, int part);
    public abstract int getBodyPartType(Worker T);

    @Override
    public void render(PoseStack poseStack, MultiBufferSource multiBufferSource, int light,
                       Worker t, float limbSwing, float limbSwingAmount,
                       float ageInTicks, float netHeadYaw, float headPitch, float partialTick) {
        if (t.getLevel() == 0) {
            return;
        }

        int curLevel = t.getLevel();
        int curLeg = getBodyPartType(t);
        long now = t.level().getGameTime();

        BodyTransition tr = transitions.get(t.getUUID());

        if (tr == null || tr.lastLevel != curLevel || tr.lastLeg != curLeg) {
            if (tr != null) {
                tr = new BodyTransition(tr.lastLevel, tr.lastLeg, now, curLevel, curLeg);
            } else {
                tr = new BodyTransition(curLevel, curLeg, now - TRANSITION_TICKS, curLevel, curLeg);
            }
            transitions.put(t.getUUID(), tr);
        }

        float progress = Mth.clamp((now - tr.startTick) / (float) TRANSITION_TICKS, 0f, 1f);

        if (progress >= 1f || (tr.oldLevel == curLevel && tr.oldLeg == curLeg)) {
            renderPart(poseStack, multiBufferSource, light, t,
                    limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, partialTick,
                    curLevel, curLeg, 1f);
            return;
        }
        float oldScale = 1f - progress;
        if (oldScale > 0.001f) {
            renderPart(poseStack, multiBufferSource, light, t,
                    limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, partialTick,
                    tr.oldLevel, tr.oldLeg, oldScale);
        }
        if (progress > 0.001f) {
            renderPart(poseStack, multiBufferSource, light, t,
                    limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, partialTick,
                    curLevel, curLeg, progress);
        }
    }

    protected void renderPart(PoseStack poseStack, MultiBufferSource bufferSource, int light,
                            Worker t, float limbSwing, float limbSwingAmount,
                            float ageInTicks, float netHeadYaw, float headPitch, float partialTick,
                            int level, int leg, float scale) {
        EntityModel<Worker> model = getModel(level, leg);
        ResourceLocation texture = getResource(level, leg);

        poseStack.pushPose();
        poseStack.scale(scale, scale, scale);

        this.getParentModel().copyPropertiesTo(model);
        model.prepareMobModel(t, limbSwing, limbSwingAmount, partialTick);
        model.setupAnim(t, limbSwing, limbSwingAmount, ageInTicks + t.tickCount, netHeadYaw, headPitch);
        renderColoredCutoutModel(model, texture, poseStack, bufferSource, light, t, 1, 1, 1);

        poseStack.popPose();
    }


    private static final class BodyTransition {
        final int oldLevel;
        final int oldLeg;
        final long startTick;
        int lastLevel;
        int lastLeg;

        BodyTransition(int oldLevel, int oldLeg, long startTick, int lastLevel, int lastLeg) {
            this.oldLevel = oldLevel;
            this.oldLeg = oldLeg;
            this.startTick = startTick;
            this.lastLevel = lastLevel;
            this.lastLeg = lastLeg;
        }
    }
}
