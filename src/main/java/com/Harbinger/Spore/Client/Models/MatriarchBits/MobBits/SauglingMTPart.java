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


public class SauglingMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart saugling;
	private final ModelPart body;
	private final ModelPart tumor;
	private final ModelPart head;
	private final ModelPart top;
	private final ModelPart tentacle2;
	private final ModelPart minit2;
	private final ModelPart tentacle1;
	private final ModelPart minit;
	private final ModelPart tentacle;
	private final ModelPart bone22;
	private final ModelPart tentacle3;
	private final ModelPart minit3;
	private final ModelPart brain;
	private final ModelPart leftArm;
	private final ModelPart leftForArm;
	private final ModelPart leftTentacle;
	private final ModelPart rightArm;
	private final ModelPart leftFormArm;
	private final ModelPart leftTentacle2;
	private final ModelPart leftArm2;
	private final ModelPart leftForArm2;
	private final ModelPart leftTentacle3;
	private final ModelPart rightArm2;
	private final ModelPart leftFormArm2;
	private final ModelPart leftTentacle4;

	public SauglingMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.saugling = this.segment.getChild("saugling");
		this.body = this.saugling.getChild("body");
		this.tumor = this.body.getChild("tumor");
		this.head = this.saugling.getChild("head");
		this.top = this.head.getChild("top");
		this.tentacle2 = this.head.getChild("tentacle2");
		this.minit2 = this.tentacle2.getChild("minit2");
		this.tentacle1 = this.head.getChild("tentacle1");
		this.minit = this.tentacle1.getChild("minit");
		this.tentacle = this.head.getChild("tentacle");
		this.bone22 = this.tentacle.getChild("bone22");
		this.tentacle3 = this.head.getChild("tentacle3");
		this.minit3 = this.tentacle3.getChild("minit3");
		this.brain = this.head.getChild("brain");
		this.leftArm = this.saugling.getChild("leftArm");
		this.leftForArm = this.leftArm.getChild("leftForArm");
		this.leftTentacle = this.leftForArm.getChild("leftTentacle");
		this.rightArm = this.saugling.getChild("rightArm");
		this.leftFormArm = this.rightArm.getChild("leftFormArm");
		this.leftTentacle2 = this.leftFormArm.getChild("leftTentacle2");
		this.leftArm2 = this.saugling.getChild("leftArm2");
		this.leftForArm2 = this.leftArm2.getChild("leftForArm2");
		this.leftTentacle3 = this.leftForArm2.getChild("leftTentacle3");
		this.rightArm2 = this.saugling.getChild("rightArm2");
		this.leftFormArm2 = this.rightArm2.getChild("leftFormArm2");
		this.leftTentacle4 = this.leftFormArm2.getChild("leftTentacle4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition saugling = segment.addOrReplaceChild("saugling", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0F, -0.65F, 2.85F, 2.5964F, 1.4406F, 1.8593F));

		PartDefinition body = saugling.addOrReplaceChild("body", CubeListBuilder.create().texOffs(25, 34).addBox(-3.0F, -2.0F, -2.0F, 6.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, -3.35F, -3.85F));

		PartDefinition Fungus_r1 = body.addOrReplaceChild("Fungus_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2F, 4.05F, -2.95F, 0.2641F, 0.2697F, 0.0094F));

		PartDefinition Fungus_r2 = body.addOrReplaceChild("Fungus_r2", CubeListBuilder.create().texOffs(29, 0).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.05F, 1.85F, -0.1305F, 0.1003F, -0.1442F));

		PartDefinition Fungus_r3 = body.addOrReplaceChild("Fungus_r3", CubeListBuilder.create().texOffs(29, 8).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 3.35F, 1.85F, -0.126F, -0.4536F, -0.0704F));

		PartDefinition tumor = body.addOrReplaceChild("tumor", CubeListBuilder.create(), PartPose.offset(1.0404F, 0.6377F, -1.3935F));

		PartDefinition Tumor_r1 = tumor.addOrReplaceChild("Tumor_r1", CubeListBuilder.create().texOffs(68, 49).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.2278F, -0.3461F, -1.1971F));

		PartDefinition Tumor_r2 = tumor.addOrReplaceChild("Tumor_r2", CubeListBuilder.create().texOffs(54, 24).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7904F, 1.0272F, -0.0778F, -0.2978F, -0.1848F, -0.5394F));

		PartDefinition Tumor_r3 = tumor.addOrReplaceChild("Tumor_r3", CubeListBuilder.create().texOffs(58, 69).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 1.4923F, -0.2995F, -1.0681F));

		PartDefinition head = saugling.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(3.0F, -7.05F, -3.55F, -0.7854F, 0.0F, 0.0F));

		PartDefinition Fungus_r4 = head.addOrReplaceChild("Fungus_r4", CubeListBuilder.create().texOffs(0, 16).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -4.35F, -2.25F, 0.2871F, -0.4824F, -0.1475F));

		PartDefinition Fungus_r5 = head.addOrReplaceChild("Fungus_r5", CubeListBuilder.create().texOffs(0, 24).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2F, -1.75F, 1.35F, 0.0749F, -0.3377F, 0.2372F));

		PartDefinition Fungus_r6 = head.addOrReplaceChild("Fungus_r6", CubeListBuilder.create().texOffs(0, 8).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2F, -3.05F, 1.85F, 0.3099F, -0.5758F, -0.5381F));

		PartDefinition Fungus_r7 = head.addOrReplaceChild("Fungus_r7", CubeListBuilder.create().texOffs(29, 16).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 0.45F, 3.65F, -0.0661F, -0.2977F, -0.0909F));

		PartDefinition head_r1 = head.addOrReplaceChild("head_r1", CubeListBuilder.create().texOffs(58, 18).addBox(-3.0F, 0.7F, 1.0F, 6.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(29, 24).addBox(-3.0F, -2.3F, -3.0F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3142F, 0.0F, 0.0F));

		PartDefinition top = head.addOrReplaceChild("top", CubeListBuilder.create(), PartPose.offset(0.0F, -0.8F, 3.2F));

		PartDefinition head_r2 = top.addOrReplaceChild("head_r2", CubeListBuilder.create().texOffs(0, 32).addBox(-3.0F, -2.3256F, -5.7932F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3491F, 0.0F, 0.0F));

		PartDefinition tentacle2 = head.addOrReplaceChild("tentacle2", CubeListBuilder.create(), PartPose.offset(-2.1F, 1.1F, 0.4F));

		PartDefinition cube_r1 = tentacle2.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(46, 34).addBox(-1.0F, -2.0F, -5.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, 0.9F, -0.3F, -0.0873F, 0.2618F, 0.0F));

		PartDefinition minit2 = tentacle2.addOrReplaceChild("minit2", CubeListBuilder.create(), PartPose.offset(-2.0F, 0.0F, -5.0F));

		PartDefinition cube_r2 = minit2.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(51, 52).addBox(0.0F, -1.0F, -6.0F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.384F, 0.5585F, 0.0F));

		PartDefinition tentacle1 = head.addOrReplaceChild("tentacle1", CubeListBuilder.create(), PartPose.offset(-1.7F, 1.3F, 0.3F));

		PartDefinition cube_r3 = tentacle1.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(46, 43).addBox(-1.0F, -2.0F, -5.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4F, 0.7F, -0.2F, 0.3031F, 0.1481F, -0.0627F));

		PartDefinition minit = tentacle1.addOrReplaceChild("minit", CubeListBuilder.create(), PartPose.offset(0.0F, 2.0F, -5.0F));

		PartDefinition cube_r4 = minit.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 59).addBox(0.0F, -1.0F, -6.0F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.8573F, 0.0516F, 0.1229F));

		PartDefinition tentacle = head.addOrReplaceChild("tentacle", CubeListBuilder.create(), PartPose.offset(-0.4F, -0.5F, -1.6F));

		PartDefinition cube_r5 = tentacle.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 41).addBox(-1.0F, -2.0F, -5.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.7F, 1.7F, -0.19F, 0.1508F, 0.1298F));

		PartDefinition bone22 = tentacle.addOrReplaceChild("bone22", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -3.6F));

		PartDefinition cube_r6 = bone22.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(58, 0).addBox(0.0F, -1.0F, -6.0F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1396F, 0.0F, 0.0F));

		PartDefinition tentacle3 = head.addOrReplaceChild("tentacle3", CubeListBuilder.create(), PartPose.offset(1.2F, 0.1F, 0.3F));

		PartDefinition cube_r7 = tentacle3.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(0, 50).addBox(-1.0F, -2.0F, -5.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, 1.2F, -1.2F, 0.0873F, -0.3316F, 0.0F));

		PartDefinition minit3 = tentacle3.addOrReplaceChild("minit3", CubeListBuilder.create(), PartPose.offset(1.0F, 1.0F, -6.0F));

		PartDefinition cube_r8 = minit3.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(58, 9).addBox(0.0F, -1.0F, -6.0F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.4573F, 0.2299F, 0.1473F));

		PartDefinition brain = head.addOrReplaceChild("brain", CubeListBuilder.create(), PartPose.offset(-2.764F, -1.7588F, 2.836F));

		PartDefinition Right_r1 = brain.addOrReplaceChild("Right_r1", CubeListBuilder.create().texOffs(71, 22).addBox(1.0F, -1.0F, -4.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.2F))
		.texOffs(0, 68).addBox(2.0F, -1.0F, -4.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(30, 71).addBox(3.5F, -1.0F, -4.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3316F, 0.0F, 0.0F));

		PartDefinition leftArm = saugling.addOrReplaceChild("leftArm", CubeListBuilder.create().texOffs(32, 61).addBox(-1.5F, -1.2F, -1.6F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5F, -4.15F, -3.25F, -1.1781F, 0.0F, 0.0F));

		PartDefinition leftForArm = leftArm.addOrReplaceChild("leftForArm", CubeListBuilder.create().texOffs(75, 0).addBox(-1.1F, -0.2F, -1.1F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, -0.9163F, 0.0F, 0.0F));

		PartDefinition leftTentacle = leftForArm.addOrReplaceChild("leftTentacle", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, -0.7418F, 0.0F, 0.0F));

		PartDefinition cube_r9 = leftTentacle.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(41, 71).addBox(0.0F, -2.0F, -1.0F, 0.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 3.0F, 1.8675F, 0.0F, 0.0F));

		PartDefinition cube_r10 = leftTentacle.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(55, 76).addBox(0.0F, -2.0F, -1.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.8F, 0.8F, 0.4363F, 0.0F, 0.0F));

		PartDefinition rightArm = saugling.addOrReplaceChild("rightArm", CubeListBuilder.create().texOffs(45, 61).addBox(-1.5F, -1.2F, -1.6F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -4.15F, -3.25F, -1.1781F, 0.0F, 0.0F));

		PartDefinition leftFormArm = rightArm.addOrReplaceChild("leftFormArm", CubeListBuilder.create().texOffs(71, 68).addBox(-1.0F, -0.2F, -1.1F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, -0.7418F, 0.0F, 0.0F));

		PartDefinition leftTentacle2 = leftFormArm.addOrReplaceChild("leftTentacle2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, -0.829F, 0.0F, 0.0F));

		PartDefinition cube_r11 = leftTentacle2.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(48, 71).addBox(0.0F, -2.0F, -1.0F, 0.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 3.0F, 1.8675F, 0.0F, 0.0F));

		PartDefinition cube_r12 = leftTentacle2.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(76, 42).addBox(0.0F, -2.0F, -1.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.8F, 0.8F, 0.4363F, 0.0F, 0.0F));

		PartDefinition leftArm2 = saugling.addOrReplaceChild("leftArm2", CubeListBuilder.create().texOffs(32, 61).addBox(-1.5F, -1.2F, -1.6F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.75F, 0.85F, -3.75F, -1.6064F, -0.6501F, 0.6821F));

		PartDefinition leftForArm2 = leftArm2.addOrReplaceChild("leftForArm2", CubeListBuilder.create().texOffs(75, 0).addBox(-1.1F, -0.2F, -1.1F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, -0.9163F, 0.0F, 0.0F));

		PartDefinition leftTentacle3 = leftForArm2.addOrReplaceChild("leftTentacle3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, -1.309F, 0.0F, 0.0F));

		PartDefinition cube_r13 = leftTentacle3.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(41, 71).addBox(0.0F, -2.0F, -1.0F, 0.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 3.0F, 1.8675F, 0.0F, 0.0F));

		PartDefinition cube_r14 = leftTentacle3.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(55, 76).addBox(0.0F, -2.0F, -1.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.8F, 0.8F, 0.4363F, 0.0F, 0.0F));

		PartDefinition rightArm2 = saugling.addOrReplaceChild("rightArm2", CubeListBuilder.create().texOffs(45, 61).addBox(-1.5F, -1.2F, -1.6F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.85F, -3.75F, -1.4867F, 0.5608F, -0.2404F));

		PartDefinition leftFormArm2 = rightArm2.addOrReplaceChild("leftFormArm2", CubeListBuilder.create().texOffs(71, 68).addBox(-1.0F, -0.2F, -1.1F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, -0.7418F, 0.0F, 0.0F));

		PartDefinition leftTentacle4 = leftFormArm2.addOrReplaceChild("leftTentacle4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, -1.309F, 0.0F, 0.0F));

		PartDefinition cube_r15 = leftTentacle4.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(48, 71).addBox(0.0F, -2.0F, -1.0F, 0.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 3.0F, 1.8675F, 0.0F, 0.0F));

		PartDefinition cube_r16 = leftTentacle4.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(76, 42).addBox(0.0F, -2.0F, -1.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.8F, 0.8F, 0.4363F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float tentacles = Mth.sin(ageInTicks/5)/3;
		float tentacles1 = Mth.sin(ageInTicks/5)/3;
		animateTentacleY(tentacle2,tentacles);
		animateTentacleY(tentacle3,-tentacles);
		animateTentacleX(tentacle1,tentacles);
		animateTentacleX(tentacle,-tentacles);
		animateTentacleY(minit2,tentacles1);
		animateTentacleY(minit3,-tentacles1);
		animateTentacleX(minit,tentacles1);
		animateTentacleX(bone22,-tentacles1);
		animateTentacleX(leftArm,tentacles1);
		animateTentacleX(rightArm,-tentacles1);
		animateTentacleY(leftArm2,tentacles);
		animateTentacleY(rightArm2,-tentacles);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}