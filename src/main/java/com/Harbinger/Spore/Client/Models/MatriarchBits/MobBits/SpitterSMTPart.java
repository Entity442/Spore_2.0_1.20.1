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

public class SpitterSMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart segment;
	private final ModelPart neck;
	private final ModelPart neckJoint;
	private final ModelPart neck2;
	private final ModelPart neckJoint2;
	private final ModelPart head;
	private final ModelPart nose;
	private final ModelPart theenfunganization;
	private final ModelPart RightMandible;
	private final ModelPart RMJ;
	private final ModelPart RightMandible2;
	private final ModelPart RMJ2;
	private final ModelPart RightMandible3;
	private final ModelPart RMJ3;
	private final ModelPart LeftMandible;
	private final ModelPart LMJ;
	private final ModelPart LeftMandible2;
	private final ModelPart LMJ2;
	private final ModelPart LeftMandible3;
	private final ModelPart LMJ3;
	private final ModelPart mutated_tube;
	private final ModelPart mutated_tube2;
	private final ModelPart mutated_tube3;
	private final ModelPart mutated_tube4;
	private final ModelPart mutated_tube5;

	public SpitterSMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.neck = this.segment.getChild("neck");
		this.neckJoint = this.neck.getChild("neckJoint");
		this.neck2 = this.neckJoint.getChild("neck2");
		this.neckJoint2 = this.neck2.getChild("neckJoint2");
		this.head = this.neckJoint2.getChild("head");
		this.nose = this.head.getChild("nose");
		this.theenfunganization = this.head.getChild("theenfunganization");
		this.RightMandible = this.neck2.getChild("RightMandible");
		this.RMJ = this.RightMandible.getChild("RMJ");
		this.RightMandible2 = this.RMJ.getChild("RightMandible2");
		this.RMJ2 = this.RightMandible2.getChild("RMJ2");
		this.RightMandible3 = this.RMJ2.getChild("RightMandible3");
		this.RMJ3 = this.RightMandible3.getChild("RMJ3");
		this.LeftMandible = this.neck2.getChild("LeftMandible");
		this.LMJ = this.LeftMandible.getChild("LMJ");
		this.LeftMandible2 = this.LMJ.getChild("LeftMandible2");
		this.LMJ2 = this.LeftMandible2.getChild("LMJ2");
		this.LeftMandible3 = this.LMJ2.getChild("LeftMandible3");
		this.LMJ3 = this.LeftMandible3.getChild("LMJ3");
		this.mutated_tube = this.neck.getChild("mutated_tube");
		this.mutated_tube2 = this.mutated_tube.getChild("mutated_tube2");
		this.mutated_tube3 = this.mutated_tube2.getChild("mutated_tube3");
		this.mutated_tube4 = this.mutated_tube3.getChild("mutated_tube4");
		this.mutated_tube5 = this.mutated_tube4.getChild("mutated_tube5");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition neck = segment.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 4.0F, 2.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition neckJoint = neck.addOrReplaceChild("neckJoint", CubeListBuilder.create().texOffs(23, 38).addBox(-2.5F, -2.0F, -3.0F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition neck2 = neckJoint.addOrReplaceChild("neck2", CubeListBuilder.create(), PartPose.offset(0.0F, -1.75F, 0.0F));

		PartDefinition neckJoint2 = neck2.addOrReplaceChild("neckJoint2", CubeListBuilder.create().texOffs(24, 0).addBox(-2.5F, -2.0F, -3.0F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3491F, 0.0F, 0.0F));

		PartDefinition head = neckJoint2.addOrReplaceChild("head", CubeListBuilder.create().texOffs(52, 36).addBox(-3.5F, -2.0F, -4.5F, 7.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-4.0F, -9.8F, -5.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(-0.2F))
		.texOffs(62, 0).addBox(-4.0F, -10.0F, -5.0F, 8.0F, 7.75F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(28, 19).addBox(-4.0F, -2.0F, 1.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 26).addBox(-3.5F, -2.0F, -4.0F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(24, 2).addBox(3.5F, -2.0F, -4.0F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.25F, -2.0F, -1.1345F, 0.0F, 0.0F));

		PartDefinition nose = head.addOrReplaceChild("nose", CubeListBuilder.create(), PartPose.offset(0.0F, -3.25F, -4.5F));

		PartDefinition cube_r1 = nose.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(2, 2).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.5F, 0.0F, -0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r2 = nose.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -0.0293F, -1.5141F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -0.2399F, -2.039F, 0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r3 = nose.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 2).addBox(0.0F, -0.75F, -3.85F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2653F, -0.0028F, 0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r4 = nose.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(4, 0).addBox(0.0F, 0.0F, -2.0F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.25F, 0.0F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r5 = nose.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r6 = nose.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(2, 0).addBox(-0.5F, -1.0F, -3.75F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.013F, 0.0131F, 0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r7 = nose.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(4, 0).addBox(0.0F, 0.0F, -2.0F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.5F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r8 = nose.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(0, 2).addBox(0.0F, -0.75F, -3.85F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.4857F, -0.006F, 0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r9 = nose.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(2, 2).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 0.5F, 0.0F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r10 = nose.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, 0.1207F, -2.0141F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, -0.269F, -1.9654F, 0.9163F, 0.0F, 0.0F));

		PartDefinition theenfunganization = head.addOrReplaceChild("theenfunganization", CubeListBuilder.create(), PartPose.offset(0.0F, -6.0F, -1.0F));

		PartDefinition cube_r11 = theenfunganization.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(25, 61).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -3.0F, 0.25F, 0.3927F, -0.829F, 0.2618F));

		PartDefinition cube_r12 = theenfunganization.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(25, 61).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -1.75F, -4.25F, 1.1781F, 0.3491F, -0.1745F));

		PartDefinition cube_r13 = theenfunganization.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(25, 61).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -1.0F, 0.25F, 0.2618F, 0.5672F, 1.0472F));

		PartDefinition cube_r14 = theenfunganization.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(25, 61).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -1.0F, -3.75F, 0.9599F, -0.2182F, 0.4363F));

		PartDefinition cube_r15 = theenfunganization.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(25, 61).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -1.0F, -0.75F, 0.2618F, -0.1745F, -1.2217F));

		PartDefinition cube_r16 = theenfunganization.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(25, 61).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -4.0F, 1.25F, 0.1309F, -0.2182F, 0.3054F));

		PartDefinition cube_r17 = theenfunganization.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(25, 61).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -2.0F, -2.75F, 0.48F, -0.7854F, 0.5236F));

		PartDefinition cube_r18 = theenfunganization.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(25, 61).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -2.0F, 0.25F, 0.3491F, 0.6545F, -0.5236F));

		PartDefinition cube_r19 = theenfunganization.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(72, 0).addBox(-6.0F, -34.0F, -12.0F, 6.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 33.0F, 6.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r20 = theenfunganization.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(72, 0).addBox(-8.0F, -31.0F, -4.0F, 6.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 33.0F, 6.0F, 0.0495F, 0.045F, 0.258F));

		PartDefinition cube_r21 = theenfunganization.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(25, 61).addBox(-1.0F, -31.0F, -7.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 33.0F, 6.0F, 0.0F, 0.0F, -0.2182F));

		PartDefinition cube_r22 = theenfunganization.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(25, 61).addBox(-6.0F, -34.0F, -15.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 33.0F, 6.0F, -0.2597F, 0.0338F, 0.1265F));

		PartDefinition RightMandible = neck2.addOrReplaceChild("RightMandible", CubeListBuilder.create(), PartPose.offset(-3.0F, -0.25F, -1.5F));

		PartDefinition RMJ = RightMandible.addOrReplaceChild("RMJ", CubeListBuilder.create().texOffs(11, 37).addBox(0.0F, -2.5F, -6.0F, 0.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(48, 7).addBox(-0.5F, -0.5F, -6.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2182F, 0.6109F, 0.0F));

		PartDefinition RightMandible2 = RMJ.addOrReplaceChild("RightMandible2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -6.0F));

		PartDefinition RMJ2 = RightMandible2.addOrReplaceChild("RMJ2", CubeListBuilder.create().texOffs(11, 35).addBox(0.0F, -2.5F, -6.0F, 0.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(46, 0).addBox(-0.5F, -0.5F, -6.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2182F, -0.3927F, 0.0F));

		PartDefinition RightMandible3 = RMJ2.addOrReplaceChild("RightMandible3", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -6.0F));

		PartDefinition RMJ3 = RightMandible3.addOrReplaceChild("RMJ3", CubeListBuilder.create().texOffs(61, 26).addBox(-0.5F, -0.5F, -6.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(48, 9).addBox(0.0F, -1.5F, -6.0F, 0.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1309F, -0.3927F, 0.0F));

		PartDefinition LeftMandible = neck2.addOrReplaceChild("LeftMandible", CubeListBuilder.create(), PartPose.offset(3.0F, -0.25F, -1.5F));

		PartDefinition LMJ = LeftMandible.addOrReplaceChild("LMJ", CubeListBuilder.create().texOffs(32, 2).mirror().addBox(0.0F, -2.5F, -6.0F, 0.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(44, 32).mirror().addBox(-0.5F, -0.5F, -6.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2182F, -0.6109F, 0.0F));

		PartDefinition LeftMandible2 = LMJ.addOrReplaceChild("LeftMandible2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -6.0F));

		PartDefinition LMJ2 = LeftMandible2.addOrReplaceChild("LMJ2", CubeListBuilder.create().texOffs(28, 17).mirror().addBox(0.0F, -2.5F, -6.0F, 0.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(38, 1).mirror().addBox(-0.5F, -0.5F, -6.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2182F, 0.3927F, 0.0F));

		PartDefinition LeftMandible3 = LMJ2.addOrReplaceChild("LeftMandible3", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -6.0F));

		PartDefinition LMJ3 = LeftMandible3.addOrReplaceChild("LMJ3", CubeListBuilder.create().texOffs(61, 19).addBox(-0.5F, -0.5F, -6.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(48, 8).addBox(0.0F, -1.5F, -6.0F, 0.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1309F, 0.3927F, 0.0F));

		PartDefinition mutated_tube = neck.addOrReplaceChild("mutated_tube", CubeListBuilder.create().texOffs(10, 68).addBox(-1.5F, -1.5F, -4.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.offset(0.0F, 0.0F, -3.0F));

		PartDefinition mutated_tube2 = mutated_tube.addOrReplaceChild("mutated_tube2", CubeListBuilder.create().texOffs(0, 59).addBox(-1.5F, -1.5F, -3.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.0F, 0.0F, -3.5F, 0.4363F, 0.0F, 0.0F));

		PartDefinition mutated_tube3 = mutated_tube2.addOrReplaceChild("mutated_tube3", CubeListBuilder.create().texOffs(9, 61).addBox(-1.5F, -1.5F, -3.5F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.75F, 0.3491F, 0.0F, 0.0F));

		PartDefinition mutated_tube4 = mutated_tube3.addOrReplaceChild("mutated_tube4", CubeListBuilder.create().texOffs(0, 65).addBox(-1.5F, -1.5F, -3.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.75F, -0.4363F, 0.0F, 0.0F));

		PartDefinition mutated_tube5 = mutated_tube4.addOrReplaceChild("mutated_tube5", CubeListBuilder.create().texOffs(0, 71).addBox(-1.5F, -1.5F, -3.5F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-0.2F))
		.texOffs(49, 39).addBox(-3.0F, -3.0F, -3.55F, 6.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.75F, -0.3491F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animateTentacleY(neck,Mth.cos(ageInTicks/4)/6);
		this.neck2.xRot = Mth.sin(ageInTicks/8)/8;
		this.RightMandible.xRot = Mth.sin(ageInTicks/5)/4;
		this.LeftMandible.xRot = Mth.sin(ageInTicks/5)/6;
		this.RightMandible.zRot = Mth.sin(ageInTicks/5)/4;
		this.LeftMandible.zRot = -Mth.sin(ageInTicks/4)/5;
		this.RightMandible2.xRot = Mth.sin(ageInTicks/6)/5;
		this.LeftMandible2.xRot = Mth.sin(ageInTicks/5)/6;
		this.RightMandible2.zRot = Mth.sin(ageInTicks/5)/6;
		this.LeftMandible2.zRot = -Mth.sin(ageInTicks/6)/5;
		this.nose.xRot =1 + Mth.sin(ageInTicks/8)/8;
		this.RightMandible3.yRot = Mth.sin(ageInTicks/5)/6;
		this.LeftMandible3.yRot = -Mth.sin(ageInTicks/6)/5;
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}