package com.Harbinger.Spore.Client.Models.MatriarchBits.MobBits;// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
import com.Harbinger.Spore.Client.Models.TentacledModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.builders.*;

public class GrieferMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart segment;
	private final ModelPart head;
	private final ModelPart flower2;
	private final ModelPart flower3;
	private final ModelPart tumor;
	private final ModelPart tumor2;
	private final ModelPart flower;
	private final ModelPart tumor3;

	public GrieferMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.head = this.segment.getChild("head");
		this.flower2 = this.head.getChild("flower2");
		this.flower3 = this.head.getChild("flower3");
		this.tumor = this.segment.getChild("tumor");
		this.tumor2 = this.segment.getChild("tumor2");
		this.flower = this.tumor2.getChild("flower");
		this.tumor3 = this.segment.getChild("tumor3");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition head = segment.addOrReplaceChild("head", CubeListBuilder.create().texOffs(32, 24).addBox(-4.0F, -4.0F, -9.0F, 8.0F, 6.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(60, 45).addBox(-4.0F, 2.0F, -9.0F, 8.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, -1.25F, 0.6545F, -0.7854F, 0.0F));

		PartDefinition flower2 = head.addOrReplaceChild("flower2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -2.0F, -5.75F, 0.4361F, -0.0094F, 0.0426F));

		PartDefinition cube_r1 = flower2.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(102, 0).addBox(0.0F, 0.0F, -3.84F, 7.68F, 0.0F, 7.68F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition cube_r2 = flower2.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(102, 0).addBox(-7.68F, 0.0F, -3.84F, 7.68F, 0.0F, 7.68F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition cube_r3 = flower2.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(102, 0).addBox(-5.12F, 0.0F, -7.68F, 8.96F, 0.0F, 7.68F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.64F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r4 = flower2.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(102, 0).addBox(-5.12F, 0.0F, 0.0F, 8.96F, 0.0F, 7.68F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.64F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition flower3 = head.addOrReplaceChild("flower3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -4.0F, -5.75F, 0.3035F, -0.0227F, 0.1731F));

		PartDefinition cube_r5 = flower3.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(74, 0).addBox(0.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition cube_r6 = flower3.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(74, 0).addBox(-6.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition cube_r7 = flower3.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(74, 0).addBox(-4.0F, 0.0F, -6.0F, 7.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r8 = flower3.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(74, 0).addBox(-4.0F, 0.0F, 0.0F, 7.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition tumor = segment.addOrReplaceChild("tumor", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, 0.0F, 0.0F, 0.0F, 2.6616F, 0.0F));

		PartDefinition cube_r9 = tumor.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(-8, 96).addBox(-6.0F, -31.0F, -2.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 31.0F, 0.0F, -0.0436F, 0.0F, 0.2618F));

		PartDefinition cube_r10 = tumor.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(-8, 96).addBox(-7.0F, -33.0F, -11.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 31.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r11 = tumor.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(-8, 96).addBox(-1.0F, -34.0F, -11.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 31.0F, 0.0F, -0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r12 = tumor.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(0, 80).addBox(-12.0F, -36.0F, -6.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 31.0F, 0.0F, 0.0F, 0.0F, 0.3491F));

		PartDefinition tumor2 = segment.addOrReplaceChild("tumor2", CubeListBuilder.create(), PartPose.offsetAndRotation(5.0F, -1.0F, 4.0F, 0.0F, 0.0F, 1.0908F));

		PartDefinition cube_r13 = tumor2.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(-8, 96).addBox(-7.0F, -33.0F, -5.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 32.0F, 3.0F, 0.1739F, 0.0151F, -0.0859F));

		PartDefinition cube_r14 = tumor2.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(0, 80).addBox(-2.0F, -34.0F, -12.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 32.0F, 3.0F, -0.2164F, -0.0283F, -0.1278F));

		PartDefinition cube_r15 = tumor2.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(0, 80).addBox(-2.0F, -36.0F, -15.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 32.0F, 3.0F, -0.1745F, 0.0F, -0.0873F));

		PartDefinition flower = tumor2.addOrReplaceChild("flower", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0F, -2.0F, 2.0F, -0.637F, -0.1678F, -0.374F));

		PartDefinition cube_r16 = flower.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(74, 0).addBox(0.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition cube_r17 = flower.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(74, 0).addBox(-6.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition cube_r18 = flower.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(74, 0).addBox(-4.0F, 0.0F, -6.0F, 7.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r19 = flower.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(74, 0).addBox(-4.0F, 0.0F, 0.0F, 7.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition tumor3 = segment.addOrReplaceChild("tumor3", CubeListBuilder.create(), PartPose.offset(-5.0F, 4.0F, 2.0F));

		PartDefinition cube_r20 = tumor3.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(0, 80).addBox(-12.0F, -27.0F, -4.0F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 28.0F, -2.0F, -0.0873F, 0.0F, 0.3927F));

		PartDefinition cube_r21 = tumor3.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(-8, 96).addBox(-4.0F, -26.0F, -3.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 28.0F, -2.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r22 = tumor3.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(0, 80).addBox(-1.0F, -21.0F, -25.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 28.0F, -2.0F, -0.9581F, -0.0283F, -0.1278F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animateTumor(tumor,Mth.sin(ageInTicks / 8) / 10);
		animateTumor(tumor2,Mth.sin(ageInTicks / 6) / 7);
		animateTumor(tumor3,Mth.sin(ageInTicks / 7) / 9);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}