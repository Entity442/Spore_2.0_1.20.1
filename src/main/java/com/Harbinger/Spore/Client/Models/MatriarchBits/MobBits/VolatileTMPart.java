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

public class VolatileTMPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart segment;
	private final ModelPart RightArm;
	private final ModelPart RightForArm;
	private final ModelPart finger;
	private final ModelPart finger2;
	private final ModelPart finger3;
	private final ModelPart tumor2;
	private final ModelPart LeftArm;
	private final ModelPart LeftForArm;
	private final ModelPart finger4;
	private final ModelPart finger5;
	private final ModelPart finger6;
	private final ModelPart tumor3;
	private final ModelPart tumor4;

	public VolatileTMPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.RightArm = this.segment.getChild("RightArm");
		this.RightForArm = this.RightArm.getChild("RightForArm");
		this.finger = this.RightForArm.getChild("finger");
		this.finger2 = this.RightForArm.getChild("finger2");
		this.finger3 = this.RightForArm.getChild("finger3");
		this.tumor2 = this.RightForArm.getChild("tumor2");
		this.LeftArm = this.segment.getChild("LeftArm");
		this.LeftForArm = this.LeftArm.getChild("LeftForArm");
		this.finger4 = this.LeftForArm.getChild("finger4");
		this.finger5 = this.LeftForArm.getChild("finger5");
		this.finger6 = this.LeftForArm.getChild("finger6");
		this.tumor3 = this.LeftForArm.getChild("tumor3");
		this.tumor4 = this.LeftArm.getChild("tumor4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition RightArm = segment.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(32, 71).addBox(-4.0F, -2.0F, -2.5F, 5.0F, 12.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, -4.0F, 0.75F, -1.0084F, 0.6528F, 0.4307F));

		PartDefinition RightForArm = RightArm.addOrReplaceChild("RightForArm", CubeListBuilder.create().texOffs(44, 105).addBox(-2.0F, 0.0F, -2.0F, 3.0F, 9.0F, 4.0F, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(-1.0F, 10.0F, 0.0F, 0.0F, 0.0F, -0.4363F));

		PartDefinition finger = RightForArm.addOrReplaceChild("finger", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -2.0F, -1.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(24, 79).addBox(-3.0F, 0.0F, -0.5F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, 9.0F, -0.5F));

		PartDefinition finger2 = RightForArm.addOrReplaceChild("finger2", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -2.0F, 1.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(24, 79).addBox(-3.0F, 0.0F, 2.0F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, 9.0F, -1.0F));

		PartDefinition finger3 = RightForArm.addOrReplaceChild("finger3", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -2.0F, 0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(24, 79).mirror().addBox(-2.0F, 0.0F, 1.0F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(1.0F, 9.0F, -1.0F));

		PartDefinition tumor2 = RightForArm.addOrReplaceChild("tumor2", CubeListBuilder.create(), PartPose.offset(-1.0F, 3.0F, 1.25F));

		PartDefinition cube_r1 = tumor2.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(20, 109).addBox(-11.0F, -26.0F, 0.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 28.0F, 0.0F, 0.0873F, 0.0F, 0.3927F));

		PartDefinition cube_r2 = tumor2.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(20, 109).addBox(2.0F, -19.0F, 21.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 28.0F, 0.0F, 0.9581F, 0.0283F, -0.1278F));

		PartDefinition LeftArm = segment.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(52, 74).addBox(-2.0F, -2.0F, -2.5F, 5.0F, 12.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -1.0F, 0.75F, -1.4285F, -0.3792F, -0.1292F));

		PartDefinition LeftForArm = LeftArm.addOrReplaceChild("LeftForArm", CubeListBuilder.create().texOffs(58, 105).addBox(-1.0F, 0.0F, -2.0F, 3.0F, 9.0F, 4.0F, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.6109F));

		PartDefinition finger4 = LeftForArm.addOrReplaceChild("finger4", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, -2.0F, -1.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(24, 79).mirror().addBox(-1.0F, 0.0F, -0.5F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(1.0F, 9.0F, -0.5F));

		PartDefinition finger5 = LeftForArm.addOrReplaceChild("finger5", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, -2.0F, 1.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(24, 79).mirror().addBox(-1.0F, 0.0F, 2.0F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(1.0F, 9.0F, -1.0F));

		PartDefinition finger6 = LeftForArm.addOrReplaceChild("finger6", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -2.0F, 0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(24, 79).addBox(-2.0F, 0.0F, 1.0F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, 9.0F, -1.0F));

		PartDefinition tumor3 = LeftForArm.addOrReplaceChild("tumor3", CubeListBuilder.create(), PartPose.offset(1.0F, 3.0F, 1.25F));

		PartDefinition cube_r3 = tumor3.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(88, 113).addBox(7.0F, -26.0F, -4.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 28.0F, -2.0F, -0.0873F, 0.0F, -0.3927F));

		PartDefinition cube_r4 = tumor3.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(88, 113).addBox(-6.0F, -19.0F, -25.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 28.0F, -2.0F, -0.9581F, 0.0283F, 0.1278F));

		PartDefinition tumor4 = LeftArm.addOrReplaceChild("tumor4", CubeListBuilder.create(), PartPose.offset(4.5F, 1.0F, 0.25F));

		PartDefinition cube_r5 = tumor4.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(100, 81).addBox(-14.0F, -25.0F, -5.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(103, 82).addBox(-12.0F, -26.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 28.0F, -2.0F, -0.0873F, 0.0F, 0.3927F));

		PartDefinition cube_r6 = tumor4.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(103, 82).addBox(1.0F, -19.0F, -25.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 28.0F, -2.0F, -0.9581F, -0.0283F, -0.1278F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animateTentacleX(RightArm,Mth.cos(ageInTicks/6)/7);
		animateTentacleX(LeftArm,Mth.sin(ageInTicks/7)/6);
		animateTumor(tumor2,Mth.sin(ageInTicks/6)/6);
		animateTumor(tumor3,Mth.cos(ageInTicks/5)/5);
		animateTumor(tumor4,Mth.sin(ageInTicks/7)/8);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}