package com.Harbinger.Spore.Client.Models.MatriarchBits;// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
import com.Harbinger.Spore.Client.Models.TentacledModel;
import com.Harbinger.Spore.Sentities.Matriarch.Matriarch;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class MatriarchSegment1<T extends Matriarch> extends EntityModel<T> implements TentacledModel {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart body;
	private final ModelPart frontJaw;
	private final ModelPart LeftJaw;
	private final ModelPart RightJaw;
	private final ModelPart body1;
	private final ModelPart backJaw;
	private final ModelPart LeftHinge;
	private final ModelPart LeftJaw2;
	private final ModelPart RightHinge;
	private final ModelPart RightJaw2;
	private final ModelPart rightOldCooling;
	private final ModelPart RightHinge2;
	private final ModelPart RightMiddleHinge;
	private final ModelPart RightTopHinge;
	private final ModelPart leftOldCooling;
	private final ModelPart LeftHinge2;
	private final ModelPart LeftMiddleHinge;
	private final ModelPart LeftTopHinge;
	private final ModelPart arch;
	private final ModelPart arch2;
	private final ModelPart topConnector;
	private final ModelPart bottomConnector;
	private final ModelPart neocortex;
	private final ModelPart brains;
	private final ModelPart Brain1;
	private final ModelPart Brain2;
	private final ModelPart Brain3;
	private final ModelPart Brain4;
	private final ModelPart Brain5;
	private final ModelPart Brain6;
	private final ModelPart Brain7;
	private final ModelPart Brain8;
	private final ModelPart Brain9;
	private final ModelPart Brain10;
	private final ModelPart Brain11;
	private final ModelPart Brain12;
	private final ModelPart Brain13;
	private final ModelPart Brain14;
	private final ModelPart brains2;
	private final ModelPart Brain17;
	private final ModelPart Brain18;
	private final ModelPart Brain19;
	private final ModelPart Brain20;
	private final ModelPart Brain21;
	private final ModelPart Brain22;
	private final ModelPart Brain23;
	private final ModelPart Brain24;
	private final ModelPart Brain25;
	private final ModelPart Brain26;
	private final ModelPart Brain27;
	private final ModelPart brainMembrane;
	private final ModelPart Tumors;
	private final ModelPart Tumor;
	private final ModelPart Tumor2;
	private final ModelPart Tumor3;
	private final ModelPart Tumor4;
	private final ModelPart Tumor5;
	private final ModelPart Tumor6;
	private final ModelPart Tumor7;
	private final ModelPart details;
	private final ModelPart bodycube;
	private final ModelPart body9;
	private final ModelPart body10;
	private final ModelPart body11;
	private final ModelPart body12;
	private final ModelPart body13;
	private final ModelPart body14;
	private final ModelPart body15;
	private final ModelPart body16;
	private final ModelPart bodycube2;
	private final ModelPart body17;
	private final ModelPart body18;
	private final ModelPart body19;
	private final ModelPart body20;
	private final ModelPart body21;
	private final ModelPart body22;
	private final ModelPart body23;
	private final ModelPart body24;
	int opening = 0;
	int brainOp = 0;

	public MatriarchSegment1() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.body = root.getChild("body");
		this.frontJaw = this.body.getChild("frontJaw");
		this.LeftJaw = this.frontJaw.getChild("LeftJaw");
		this.RightJaw = this.frontJaw.getChild("RightJaw");
		this.body1 = this.RightJaw.getChild("body1");
		this.backJaw = this.body.getChild("backJaw");
		this.LeftHinge = this.backJaw.getChild("LeftHinge");
		this.LeftJaw2 = this.LeftHinge.getChild("LeftJaw2");
		this.RightHinge = this.backJaw.getChild("RightHinge");
		this.RightJaw2 = this.RightHinge.getChild("RightJaw2");
		this.rightOldCooling = this.body.getChild("rightOldCooling");
		this.RightHinge2 = this.rightOldCooling.getChild("RightHinge2");
		this.RightMiddleHinge = this.RightHinge2.getChild("RightMiddleHinge");
		this.RightTopHinge = this.RightMiddleHinge.getChild("RightTopHinge");
		this.leftOldCooling = this.body.getChild("leftOldCooling");
		this.LeftHinge2 = this.leftOldCooling.getChild("LeftHinge2");
		this.LeftMiddleHinge = this.LeftHinge2.getChild("LeftMiddleHinge");
		this.LeftTopHinge = this.LeftMiddleHinge.getChild("LeftTopHinge");
		this.arch = this.body.getChild("arch");
		this.arch2 = this.body.getChild("arch2");
		this.topConnector = this.body.getChild("topConnector");
		this.bottomConnector = this.body.getChild("bottomConnector");
		this.neocortex = this.body.getChild("neocortex");
		this.brains = this.body.getChild("brains");
		this.Brain1 = this.brains.getChild("Brain1");
		this.Brain2 = this.brains.getChild("Brain2");
		this.Brain3 = this.brains.getChild("Brain3");
		this.Brain4 = this.brains.getChild("Brain4");
		this.Brain5 = this.brains.getChild("Brain5");
		this.Brain6 = this.brains.getChild("Brain6");
		this.Brain7 = this.brains.getChild("Brain7");
		this.Brain8 = this.brains.getChild("Brain8");
		this.Brain9 = this.brains.getChild("Brain9");
		this.Brain10 = this.brains.getChild("Brain10");
		this.Brain11 = this.brains.getChild("Brain11");
		this.Brain12 = this.brains.getChild("Brain12");
		this.Brain13 = this.brains.getChild("Brain13");
		this.Brain14 = this.brains.getChild("Brain14");
		this.brains2 = this.body.getChild("brains2");
		this.Brain17 = this.brains2.getChild("Brain17");
		this.Brain18 = this.brains2.getChild("Brain18");
		this.Brain19 = this.brains2.getChild("Brain19");
		this.Brain20 = this.brains2.getChild("Brain20");
		this.Brain21 = this.brains2.getChild("Brain21");
		this.Brain22 = this.brains2.getChild("Brain22");
		this.Brain23 = this.brains2.getChild("Brain23");
		this.Brain24 = this.brains2.getChild("Brain24");
		this.Brain25 = this.brains2.getChild("Brain25");
		this.Brain26 = this.brains2.getChild("Brain26");
		this.Brain27 = this.brains2.getChild("Brain27");
		this.brainMembrane = this.body.getChild("brainMembrane");
		this.Tumors = this.body.getChild("Tumors");
		this.Tumor = this.Tumors.getChild("Tumor");
		this.Tumor2 = this.Tumors.getChild("Tumor2");
		this.Tumor3 = this.Tumors.getChild("Tumor3");
		this.Tumor4 = this.Tumors.getChild("Tumor4");
		this.Tumor5 = this.Tumors.getChild("Tumor5");
		this.Tumor6 = this.Tumors.getChild("Tumor6");
		this.Tumor7 = this.Tumors.getChild("Tumor7");
		this.details = this.body.getChild("details");
		this.bodycube = this.details.getChild("bodycube");
		this.body9 = this.bodycube.getChild("body9");
		this.body10 = this.bodycube.getChild("body10");
		this.body11 = this.bodycube.getChild("body11");
		this.body12 = this.bodycube.getChild("body12");
		this.body13 = this.bodycube.getChild("body13");
		this.body14 = this.bodycube.getChild("body14");
		this.body15 = this.bodycube.getChild("body15");
		this.body16 = this.bodycube.getChild("body16");
		this.bodycube2 = this.details.getChild("bodycube2");
		this.body17 = this.bodycube2.getChild("body17");
		this.body18 = this.bodycube2.getChild("body18");
		this.body19 = this.bodycube2.getChild("body19");
		this.body20 = this.bodycube2.getChild("body20");
		this.body21 = this.bodycube2.getChild("body21");
		this.body22 = this.bodycube2.getChild("body22");
		this.body23 = this.bodycube2.getChild("body23");
		this.body24 = this.bodycube2.getChild("body24");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -24.0F, 0.0F, 0.0F, 3.1416F, -3.1416F));

		PartDefinition cube_r1 = body.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(825, 114).addBox(-14.0F, -25.0F, -19.0F, 15.0F, 25.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(65.0F, -19.0F, 43.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r2 = body.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(824, 113).addBox(-14.0F, -25.0F, -19.0F, 23.0F, 25.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(63.0F, 11.0F, 43.0F, 0.0F, 0.0F, -2.6616F));

		PartDefinition cube_r3 = body.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(824, 113).addBox(-14.0F, -25.0F, -19.0F, 23.0F, 25.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-53.0F, 11.0F, 43.0F, 0.2618F, 0.0F, -2.6616F));

		PartDefinition cube_r4 = body.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(824, 113).addBox(-14.0F, -28.0F, -19.0F, 23.0F, 33.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-53.0F, -29.0F, 43.0F, 0.2618F, 0.0F, -2.6616F));

		PartDefinition cube_r5 = body.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 160).addBox(-32.0F, -96.0F, -32.0F, 64.0F, 96.0F, 64.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-45.0F, 48.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r6 = body.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 0).addBox(-32.0F, -96.0F, -32.0F, 64.0F, 96.0F, 64.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(45.0F, 48.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition frontJaw = body.addOrReplaceChild("frontJaw", CubeListBuilder.create(), PartPose.offset(0.0F, -5.0F, -55.0F));

		PartDefinition LeftJaw = frontJaw.addOrReplaceChild("LeftJaw", CubeListBuilder.create().texOffs(384, 462).addBox(-45.0F, -38.0F, -1.0F, 46.0F, 85.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(42.0F, 0.0F, 11.0F, 0.0F, -0.6981F, 0.0F));

		PartDefinition cube_r7 = LeftJaw.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(826, 129).addBox(-19.0F, -24.0F, -7.0F, 20.0F, 24.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, 0.0F, -4.0F, 0.1023F, 0.2607F, -1.0267F));

		PartDefinition cube_r8 = LeftJaw.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(819, 132).addBox(-29.0F, -31.0F, -4.0F, 30.0F, 31.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 26.0F, -4.0F, -0.0562F, 0.0668F, -0.7F));

		PartDefinition cube_r9 = LeftJaw.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(819, 132).addBox(-29.0F, -31.0F, -4.0F, 30.0F, 31.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, 0.0F, -4.0F, 0.0114F, 0.0865F, 0.1314F));

		PartDefinition rib_r1 = LeftJaw.addOrReplaceChild("rib_r1", CubeListBuilder.create().texOffs(283, 106).addBox(-16.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-45.0F, 38.0F, 6.0F, 0.0F, 0.0F, -0.3491F));

		PartDefinition rib_r2 = LeftJaw.addOrReplaceChild("rib_r2", CubeListBuilder.create().texOffs(284, 107).addBox(-16.0F, -1.0F, -3.0F, 19.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-61.25F, 44.0F, 6.0F, -0.0411F, -0.3027F, -0.1683F));

		PartDefinition rib_r3 = LeftJaw.addOrReplaceChild("rib_r3", CubeListBuilder.create().texOffs(283, 106).addBox(-20.0F, -2.0F, -4.0F, 23.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-45.0F, 15.0F, 6.0F, 0.0F, 0.0F, -0.0436F));

		PartDefinition rib_r4 = LeftJaw.addOrReplaceChild("rib_r4", CubeListBuilder.create().texOffs(284, 107).addBox(-16.0F, -1.0F, -3.0F, 19.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-66.0F, 15.5F, 4.0F, 0.0F, -0.6109F, 0.0F));

		PartDefinition rib_r5 = LeftJaw.addOrReplaceChild("rib_r5", CubeListBuilder.create().texOffs(283, 106).addBox(-16.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-45.0F, -11.0F, 6.0F, 0.0F, 0.0F, -0.0436F));

		PartDefinition rib_r6 = LeftJaw.addOrReplaceChild("rib_r6", CubeListBuilder.create().texOffs(284, 107).addBox(-17.0F, -1.0F, -3.0F, 20.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-62.0F, -10.75F, 6.0F, 0.0F, -0.3054F, 0.0F));

		PartDefinition rib_r7 = LeftJaw.addOrReplaceChild("rib_r7", CubeListBuilder.create().texOffs(284, 107).addBox(-16.0F, -1.0F, -4.0F, 19.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-61.0F, -39.5F, 6.0F, 0.0F, -0.3054F, 0.3054F));

		PartDefinition rib_r8 = LeftJaw.addOrReplaceChild("rib_r8", CubeListBuilder.create().texOffs(283, 106).addBox(-16.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-45.0F, -34.0F, 6.0F, 0.0F, 0.0F, 0.3054F));

		PartDefinition RightJaw = frontJaw.addOrReplaceChild("RightJaw", CubeListBuilder.create().texOffs(166, 464).addBox(-1.0F, -38.0F, -11.0F, 46.0F, 85.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-36.0F, 0.0F, 19.0F, 0.0F, 0.6981F, 0.0F));

		PartDefinition cube_r10 = RightJaw.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(831, 110).addBox(-4.0F, -13.0F, 6.0F, 19.0F, 19.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.0F, 24.0F, -22.0F, -0.1092F, -0.3152F, 2.681F));

		PartDefinition cube_r11 = RightJaw.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(831, 110).addBox(-4.0F, -13.0F, 6.0F, 19.0F, 19.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.0F, -27.0F, -19.0F, 0.2902F, -0.1261F, -0.8503F));

		PartDefinition cube_r12 = RightJaw.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(828, 107).addBox(-4.0F, -19.0F, 6.0F, 26.0F, 25.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-26.0F, -20.0F, -19.0F, -0.1526F, 0.3152F, -0.4606F));

		PartDefinition cube_r13 = RightJaw.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(831, 110).addBox(-4.0F, -13.0F, 6.0F, 19.0F, 19.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.0F, -27.0F, -19.0F, 0.0F, 0.3491F, 0.0F));

		PartDefinition cube_r14 = RightJaw.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(831, 110).addBox(-4.0F, -13.0F, 6.0F, 19.0F, 19.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.0F, 24.0F, -22.0F, 0.0F, 0.3491F, 0.0F));

		PartDefinition rib_r9 = RightJaw.addOrReplaceChild("rib_r9", CubeListBuilder.create().texOffs(284, 106).addBox(-3.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(45.0F, 27.0F, -6.0F, 0.0F, 0.0F, -0.0873F));

		PartDefinition rib_r10 = RightJaw.addOrReplaceChild("rib_r10", CubeListBuilder.create().texOffs(286, 108).addBox(-3.0F, -1.0F, -2.0F, 19.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(62.0F, 25.25F, -7.0F, 0.0443F, 0.482F, -0.2353F));

		PartDefinition rib_r11 = RightJaw.addOrReplaceChild("rib_r11", CubeListBuilder.create().texOffs(284, 106).addBox(-3.0F, -2.0F, -4.0F, 23.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(45.0F, 2.0F, -6.0F, 0.0F, 0.0F, 0.0436F));

		PartDefinition rib_r12 = RightJaw.addOrReplaceChild("rib_r12", CubeListBuilder.create().texOffs(285, 107).addBox(-3.0F, -1.0F, -3.0F, 19.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(66.0F, 2.25F, -6.0F, 0.0F, 0.3054F, 0.0F));

		PartDefinition rib_r13 = RightJaw.addOrReplaceChild("rib_r13", CubeListBuilder.create().texOffs(284, 106).addBox(-3.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(45.0F, -22.0F, -6.0F, 0.0F, 0.0F, 0.0436F));

		PartDefinition rib_r14 = RightJaw.addOrReplaceChild("rib_r14", CubeListBuilder.create().texOffs(285, 107).addBox(-3.0F, -1.0F, -3.0F, 20.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(62.0F, -21.5F, -6.5F, 0.0F, 0.3491F, 0.0F));

		PartDefinition body1 = RightJaw.addOrReplaceChild("body1", CubeListBuilder.create(), PartPose.offsetAndRotation(8.81F, -16.6555F, -9.1262F, -1.8788F, -0.2011F, -1.1429F));

		PartDefinition Leg_r1 = body1.addOrReplaceChild("Leg_r1", CubeListBuilder.create().texOffs(770, 41).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1597F, 0.7638F, 0.5852F));

		PartDefinition Arm_r1 = body1.addOrReplaceChild("Arm_r1", CubeListBuilder.create().texOffs(770, 41).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2365F, -5.5182F, 2.9F, 0.0232F, 0.8265F, 0.2967F));

		PartDefinition Arm_r2 = body1.addOrReplaceChild("Arm_r2", CubeListBuilder.create().texOffs(770, 41).addBox(-0.6481F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, 0.0163F, -0.2642F, 0.2753F));

		PartDefinition TorsoBase_r1 = body1.addOrReplaceChild("TorsoBase_r1", CubeListBuilder.create().texOffs(770, 41).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.724F, 0.1286F, 0.4614F, 0.5318F));

		PartDefinition TorsoTop_r1 = body1.addOrReplaceChild("TorsoTop_r1", CubeListBuilder.create().texOffs(770, 41).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(770, 41).addBox(-14.0F, -5.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r1 = body1.addOrReplaceChild("Jaw_r1", CubeListBuilder.create().texOffs(770, 41).addBox(-0.752F, -4.9611F, -4.1134F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.1819F, -2.6742F, 8.0896F, 0.1692F, 0.2135F, 0.7249F));

		PartDefinition backJaw = body.addOrReplaceChild("backJaw", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -5.0F, 54.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition LeftHinge = backJaw.addOrReplaceChild("LeftHinge", CubeListBuilder.create().texOffs(512, 233).addBox(-23.0F, -38.0F, -1.0F, 24.0F, 85.0F, 12.0F, new CubeDeformation(0.4F)), PartPose.offsetAndRotation(42.0F, 0.0F, 11.0F, 0.0F, -0.6981F, 0.0F));

		PartDefinition cube_r15 = LeftHinge.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(878, 116).addBox(-3.0F, -2.0F, -5.0F, 15.0F, 21.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.0F, 19.0F, -2.0F, 0.0F, 0.2182F, 0.0F));

		PartDefinition LeftJaw2 = LeftHinge.addOrReplaceChild("LeftJaw2", CubeListBuilder.create().texOffs(500, 530).addBox(-23.0F, -38.0F, -4.0F, 23.0F, 85.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(-22.0F, 0.0F, 3.0F));

		PartDefinition rib_r15 = LeftJaw2.addOrReplaceChild("rib_r15", CubeListBuilder.create().texOffs(286, 106).addBox(-16.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-23.0F, 38.0F, 3.0F, 0.0F, 0.0F, -0.3491F));

		PartDefinition rib_r16 = LeftJaw2.addOrReplaceChild("rib_r16", CubeListBuilder.create().texOffs(286, 106).addBox(-11.0F, -1.0F, -3.0F, 14.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-39.0F, 44.0F, 3.0F, -0.0407F, 0.264F, -0.1911F));

		PartDefinition rib_r17 = LeftJaw2.addOrReplaceChild("rib_r17", CubeListBuilder.create().texOffs(286, 106).addBox(-20.0F, -2.0F, -4.0F, 23.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-23.0F, 15.0F, 3.0F, 0.0F, 0.0F, -0.0436F));

		PartDefinition rib_r18 = LeftJaw2.addOrReplaceChild("rib_r18", CubeListBuilder.create().texOffs(286, 106).addBox(-12.0F, -1.0F, -3.0F, 15.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-44.0F, 15.25F, 3.0F, 0.0F, 0.1309F, 0.0F));

		PartDefinition rib_r19 = LeftJaw2.addOrReplaceChild("rib_r19", CubeListBuilder.create().texOffs(286, 106).addBox(-16.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-23.0F, -11.0F, 3.0F, 0.0F, 0.0F, -0.0436F));

		PartDefinition rib_r20 = LeftJaw2.addOrReplaceChild("rib_r20", CubeListBuilder.create().texOffs(286, 106).addBox(-17.0F, -2.0F, -2.0F, 20.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-40.0F, -10.0F, 3.0F, 0.0F, 0.2182F, 0.0F));

		PartDefinition rib_r21 = LeftJaw2.addOrReplaceChild("rib_r21", CubeListBuilder.create().texOffs(286, 106).addBox(-13.0F, -1.0F, -3.0F, 16.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-39.0F, -39.5F, 3.0F, 0.0F, 0.1745F, 0.3054F));

		PartDefinition rib_r22 = LeftJaw2.addOrReplaceChild("rib_r22", CubeListBuilder.create().texOffs(286, 106).addBox(-16.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-23.0F, -34.0F, 3.0F, 0.0F, 0.0F, 0.3054F));

		PartDefinition RightHinge = backJaw.addOrReplaceChild("RightHinge", CubeListBuilder.create().texOffs(86, 542).addBox(-1.0F, -38.0F, -11.0F, 21.0F, 85.0F, 12.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-36.0F, 0.0F, 19.0F, 0.0F, 0.6981F, 0.0F));

		PartDefinition cube_r16 = RightHinge.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(817, 81).addBox(-1.0F, -19.0F, -11.0F, 18.0F, 22.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, 20.0F, -11.0F, -0.2897F, -0.1635F, 2.229F));

		PartDefinition cube_r17 = RightHinge.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(817, 81).addBox(-1.0F, -19.0F, -11.0F, 18.0F, 22.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -11.0F, -0.1309F, -0.3054F, 1.5708F));

		PartDefinition cube_r18 = RightHinge.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(841, 117).addBox(-1.0F, -19.0F, -5.0F, 18.0F, 19.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -17.0F, -11.0F, 0.2618F, 0.0F, 0.0873F));

		PartDefinition cube_r19 = RightHinge.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(847, 123).addBox(-1.0F, -19.0F, -5.0F, 18.0F, 19.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -11.0F, 0.0F, 0.0F, 0.3054F));

		PartDefinition RightJaw2 = RightHinge.addOrReplaceChild("RightJaw2", CubeListBuilder.create().texOffs(512, 136).addBox(1.0F, -38.0F, -5.0F, 25.0F, 85.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(19.0F, 0.0F, -6.0F));

		PartDefinition cube_r20 = RightJaw2.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(858, 117).addBox(-8.0F, -22.0F, -5.0F, 20.0F, 25.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.0F, 26.0F, -6.0F, 0.0F, 0.0F, 0.1745F));

		PartDefinition rib_r23 = RightJaw2.addOrReplaceChild("rib_r23", CubeListBuilder.create().texOffs(287, 106).addBox(-3.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(26.0F, 27.0F, 0.0F, 0.0F, 0.0F, -0.0873F));

		PartDefinition rib_r24 = RightJaw2.addOrReplaceChild("rib_r24", CubeListBuilder.create().texOffs(287, 106).addBox(-3.0F, -1.0F, -4.0F, 19.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(41.0F, 26.0F, 1.0F, 0.0411F, -0.3027F, -0.2681F));

		PartDefinition rib_r25 = RightJaw2.addOrReplaceChild("rib_r25", CubeListBuilder.create().texOffs(287, 106).addBox(-3.0F, -2.0F, -4.0F, 23.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(26.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0436F));

		PartDefinition rib_r26 = RightJaw2.addOrReplaceChild("rib_r26", CubeListBuilder.create().texOffs(287, 106).addBox(-3.0F, -1.0F, -3.0F, 19.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(47.0F, 2.75F, 2.0F, 0.0F, -0.6109F, 0.0F));

		PartDefinition rib_r27 = RightJaw2.addOrReplaceChild("rib_r27", CubeListBuilder.create().texOffs(287, 106).addBox(-3.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(26.0F, -22.0F, 0.0F, 0.0F, 0.0F, 0.0436F));

		PartDefinition rib_r28 = RightJaw2.addOrReplaceChild("rib_r28", CubeListBuilder.create().texOffs(287, 106).addBox(-3.0F, -2.0F, -3.0F, 20.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(43.0F, -21.0F, 0.0F, 0.0F, -0.3054F, 0.0F));

		PartDefinition rightOldCooling = body.addOrReplaceChild("rightOldCooling", CubeListBuilder.create(), PartPose.offset(58.0F, 36.0F, 32.0F));

		PartDefinition RightHinge2 = rightOldCooling.addOrReplaceChild("RightHinge2", CubeListBuilder.create().texOffs(338, -6).addBox(-3.683F, -57.5391F, -5.0F, 7.0F, 62.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, -4.0F, -1.996F, -0.943F, -1.9847F));

		PartDefinition LowerRidgeRib1Tip_r1 = RightHinge2.addOrReplaceChild("LowerRidgeRib1Tip_r1", CubeListBuilder.create().texOffs(310, 8).addBox(-0.4572F, -40.9112F, -4.6052F, 6.0F, 4.0F, 27.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.6624F, 7.2109F, 36.0746F, 0.0F, 0.6981F, 0.0F));

		PartDefinition LowerRidgeRib1_r1 = RightHinge2.addOrReplaceChild("LowerRidgeRib1_r1", CubeListBuilder.create().texOffs(310, 8).addBox(-2.2752F, -42.9012F, -2.784F, 6.0F, 7.0F, 31.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.183F, 7.4609F, 7.5F, 0.0F, 0.3491F, 0.0F));

		PartDefinition TopRidgeRib3_r1 = RightHinge2.addOrReplaceChild("TopRidgeRib3_r1", CubeListBuilder.create().texOffs(306, 2).addBox(-3.5643F, -2.647F, -2.0596F, 4.0F, 6.0F, 37.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.9124F, -74.5391F, 5.0746F, 0.4606F, 0.3152F, 0.1526F));

		PartDefinition TopRidgeRib3Tip_r1 = RightHinge2.addOrReplaceChild("TopRidgeRib3Tip_r1", CubeListBuilder.create().texOffs(317, 12).addBox(-10.91F, -1.657F, 21.1543F, 3.0F, 4.0F, 23.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.9124F, -97.5391F, 3.0746F, 0.7862F, 0.5351F, 0.4723F));

		PartDefinition TopRidgeRib3_r2 = RightHinge2.addOrReplaceChild("TopRidgeRib3_r2", CubeListBuilder.create().texOffs(316, 12).addBox(-3.5643F, -2.647F, -2.0596F, 4.0F, 6.0F, 27.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.9124F, -97.5391F, 3.0746F, 0.6848F, 0.2748F, 0.218F));

		PartDefinition LowerRidgeRib1Tip_r2 = RightHinge2.addOrReplaceChild("LowerRidgeRib1Tip_r2", CubeListBuilder.create().texOffs(305, 3).addBox(-0.4572F, -40.9112F, -27.3948F, 3.0F, 4.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(27.1624F, -7.5391F, -47.0746F, 0.0F, -0.7854F, 0.0F));

		PartDefinition LowerRidgeRib1Tip_r3 = RightHinge2.addOrReplaceChild("LowerRidgeRib1Tip_r3", CubeListBuilder.create().texOffs(310, 8).addBox(-0.4572F, -40.9112F, -22.3948F, 6.0F, 4.0F, 27.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.6624F, -7.7891F, -30.0746F, 0.0F, -0.6981F, 0.0F));

		PartDefinition LowerRidgeRib1_r2 = RightHinge2.addOrReplaceChild("LowerRidgeRib1_r2", CubeListBuilder.create().texOffs(310, 8).addBox(-2.2752F, -42.9012F, -28.216F, 6.0F, 7.0F, 31.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.183F, -7.5391F, -1.5F, 0.0F, -0.3491F, 0.0F));

		PartDefinition RightMiddleHinge = RightHinge2.addOrReplaceChild("RightMiddleHinge", CubeListBuilder.create().texOffs(338, -6).addBox(-15.4095F, -87.487F, -5.0F, 7.0F, 54.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.183F, -19.5391F, 0.0F, 0.0F, 0.0F, 0.3491F));

		PartDefinition RightTopHinge = RightMiddleHinge.addOrReplaceChild("RightTopHinge", CubeListBuilder.create().texOffs(342, -2).addBox(-36.5F, -117.0F, -3.0F, 7.0F, 54.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0905F, -15.487F, 0.0F, 0.0F, 0.0F, 0.3054F));

		PartDefinition TopRidgeRib3_r3 = RightTopHinge.addOrReplaceChild("TopRidgeRib3_r3", CubeListBuilder.create().texOffs(316, 12).addBox(-3.5643F, -2.647F, -24.9404F, 4.0F, 6.0F, 27.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.9951F, -24.513F, -2.0746F, -0.2778F, -0.3367F, -0.2551F));

		PartDefinition TopRidgeRib3Tip_r2 = RightTopHinge.addOrReplaceChild("TopRidgeRib3Tip_r2", CubeListBuilder.create().texOffs(317, 12).addBox(-10.91F, -1.657F, -44.1543F, 3.0F, 4.0F, 23.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.9951F, -24.513F, -2.0746F, -0.3365F, -0.6699F, -0.1352F));

		PartDefinition TopRidgeRib3Tip_r3 = RightTopHinge.addOrReplaceChild("TopRidgeRib3Tip_r3", CubeListBuilder.create().texOffs(307, 2).addBox(-10.91F, -1.657F, -54.1543F, 3.0F, 4.0F, 33.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.9951F, -52.513F, -10.0746F, -0.5468F, -0.6219F, 0.3408F));

		PartDefinition TopRidgeRib3_r4 = RightTopHinge.addOrReplaceChild("TopRidgeRib3_r4", CubeListBuilder.create().texOffs(306, 2).addBox(-3.5643F, -2.647F, -34.9404F, 4.0F, 6.0F, 37.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-25.9951F, -48.513F, -2.0746F, -0.4606F, -0.3152F, 0.1526F));

		PartDefinition TopRidgeRib3Tip_r4 = RightTopHinge.addOrReplaceChild("TopRidgeRib3Tip_r4", CubeListBuilder.create().texOffs(317, 12).addBox(-10.91F, -1.657F, -44.1543F, 3.0F, 4.0F, 23.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-30.9951F, -72.513F, -2.0746F, -0.7862F, -0.5351F, 0.4723F));

		PartDefinition TopRidgeRib3_r5 = RightTopHinge.addOrReplaceChild("TopRidgeRib3_r5", CubeListBuilder.create().texOffs(316, 12).addBox(-3.5643F, -2.647F, -24.9404F, 4.0F, 6.0F, 27.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-30.9951F, -72.513F, -2.0746F, -0.6848F, -0.2748F, 0.218F));

		PartDefinition leftOldCooling = body.addOrReplaceChild("leftOldCooling", CubeListBuilder.create(), PartPose.offset(-57.0F, 36.0F, 32.0F));

		PartDefinition LeftHinge2 = leftOldCooling.addOrReplaceChild("LeftHinge2", CubeListBuilder.create().texOffs(338, -6).mirror().addBox(-3.317F, -57.5391F, -5.0F, 7.0F, 62.0F, 10.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, -5.0F, -7.0F, -1.5257F, 0.6225F, 2.3972F));

		PartDefinition LowerRidgeRib1Tip_r4 = LeftHinge2.addOrReplaceChild("LowerRidgeRib1Tip_r4", CubeListBuilder.create().texOffs(310, 8).mirror().addBox(-5.5428F, -40.9112F, -4.6052F, 6.0F, 4.0F, 27.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-10.6624F, 7.2109F, 36.0746F, 0.0F, -0.6981F, 0.0F));

		PartDefinition LowerRidgeRib1_r3 = LeftHinge2.addOrReplaceChild("LowerRidgeRib1_r3", CubeListBuilder.create().texOffs(310, 8).mirror().addBox(-3.7248F, -42.9012F, -2.784F, 6.0F, 7.0F, 31.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.183F, 7.4609F, 7.5F, 0.0F, -0.3491F, 0.0F));

		PartDefinition TopRidgeRib3_r6 = LeftHinge2.addOrReplaceChild("TopRidgeRib3_r6", CubeListBuilder.create().texOffs(306, 2).mirror().addBox(-0.4357F, -2.647F, -2.0596F, 4.0F, 6.0F, 37.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-9.9124F, -74.5391F, 5.0746F, 0.4606F, -0.3152F, -0.1526F));

		PartDefinition TopRidgeRib3Tip_r5 = LeftHinge2.addOrReplaceChild("TopRidgeRib3Tip_r5", CubeListBuilder.create().texOffs(317, 12).mirror().addBox(7.91F, -1.657F, 21.1543F, 3.0F, 4.0F, 23.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-16.9124F, -97.5391F, 3.0746F, 0.7862F, -0.5351F, -0.4723F));

		PartDefinition TopRidgeRib3_r7 = LeftHinge2.addOrReplaceChild("TopRidgeRib3_r7", CubeListBuilder.create().texOffs(316, 12).mirror().addBox(-0.4357F, -2.647F, -2.0596F, 4.0F, 6.0F, 27.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-16.9124F, -97.5391F, 3.0746F, 0.6848F, -0.2748F, -0.218F));

		PartDefinition LowerRidgeRib1Tip_r5 = LeftHinge2.addOrReplaceChild("LowerRidgeRib1Tip_r5", CubeListBuilder.create().texOffs(305, 3).mirror().addBox(-2.5428F, -40.9112F, -27.3948F, 3.0F, 4.0F, 32.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-27.1624F, -7.5391F, -47.0746F, 0.0F, 0.7854F, 0.0F));

		PartDefinition LowerRidgeRib1Tip_r6 = LeftHinge2.addOrReplaceChild("LowerRidgeRib1Tip_r6", CubeListBuilder.create().texOffs(310, 8).mirror().addBox(-5.5428F, -40.9112F, -22.3948F, 6.0F, 4.0F, 27.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-10.6624F, -7.7891F, -30.0746F, 0.0F, 0.6981F, 0.0F));

		PartDefinition LowerRidgeRib1_r4 = LeftHinge2.addOrReplaceChild("LowerRidgeRib1_r4", CubeListBuilder.create().texOffs(310, 8).mirror().addBox(-3.7248F, -42.9012F, -28.216F, 6.0F, 7.0F, 31.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.183F, -7.5391F, -1.5F, 0.0F, 0.3491F, 0.0F));

		PartDefinition LeftMiddleHinge = LeftHinge2.addOrReplaceChild("LeftMiddleHinge", CubeListBuilder.create().texOffs(338, -6).mirror().addBox(8.4095F, -87.487F, -5.0F, 7.0F, 54.0F, 10.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.183F, -19.5391F, 0.0F, 0.0F, 0.0F, -0.3491F));

		PartDefinition LeftTopHinge = LeftMiddleHinge.addOrReplaceChild("LeftTopHinge", CubeListBuilder.create().texOffs(342, -2).mirror().addBox(29.5F, -117.0F, -3.0F, 7.0F, 54.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0905F, -15.487F, 0.0F, 0.0F, 0.0F, -0.3054F));

		PartDefinition TopRidgeRib3_r8 = LeftTopHinge.addOrReplaceChild("TopRidgeRib3_r8", CubeListBuilder.create().texOffs(316, 12).mirror().addBox(-0.4357F, -2.647F, -24.9404F, 4.0F, 6.0F, 27.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(18.9951F, -24.513F, -2.0746F, -0.2778F, 0.3367F, 0.2551F));

		PartDefinition TopRidgeRib3Tip_r6 = LeftTopHinge.addOrReplaceChild("TopRidgeRib3Tip_r6", CubeListBuilder.create().texOffs(317, 12).mirror().addBox(7.91F, -1.657F, -44.1543F, 3.0F, 4.0F, 23.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(18.9951F, -24.513F, -2.0746F, -0.3365F, 0.6699F, 0.1352F));

		PartDefinition TopRidgeRib3Tip_r7 = LeftTopHinge.addOrReplaceChild("TopRidgeRib3Tip_r7", CubeListBuilder.create().texOffs(307, 2).mirror().addBox(7.91F, -1.657F, -54.1543F, 3.0F, 4.0F, 33.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(20.9951F, -52.513F, -10.0746F, -0.5468F, 0.6219F, -0.3408F));

		PartDefinition TopRidgeRib3_r9 = LeftTopHinge.addOrReplaceChild("TopRidgeRib3_r9", CubeListBuilder.create().texOffs(306, 2).mirror().addBox(-0.4357F, -2.647F, -34.9404F, 4.0F, 6.0F, 37.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(25.9951F, -48.513F, -2.0746F, -0.4606F, 0.3152F, -0.1526F));

		PartDefinition TopRidgeRib3Tip_r8 = LeftTopHinge.addOrReplaceChild("TopRidgeRib3Tip_r8", CubeListBuilder.create().texOffs(317, 12).mirror().addBox(7.91F, -1.657F, -44.1543F, 3.0F, 4.0F, 23.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(30.9951F, -72.513F, -2.0746F, -0.7862F, 0.5351F, -0.4723F));

		PartDefinition TopRidgeRib3_r10 = LeftTopHinge.addOrReplaceChild("TopRidgeRib3_r10", CubeListBuilder.create().texOffs(316, 12).mirror().addBox(-0.4357F, -2.647F, -24.9404F, 4.0F, 6.0F, 27.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(30.9951F, -72.513F, -2.0746F, -0.6848F, 0.2748F, -0.218F));

		PartDefinition arch = body.addOrReplaceChild("arch", CubeListBuilder.create(), PartPose.offsetAndRotation(-80.505F, -38.5112F, 4.809F, 0.0F, -1.5708F, -1.0036F));

		PartDefinition cube_r21 = arch.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(317, 46).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.0F, 28.0F, 59.0F, 0.0F, -0.4363F, -1.2654F));

		PartDefinition cube_r22 = arch.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(317, 46).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.0F, 13.0F, 37.0F, 0.0F, -0.48F, -1.2654F));

		PartDefinition cube_r23 = arch.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(317, 46).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 29.0F, 62.0F, 0.0898F, -0.361F, -1.9911F));

		PartDefinition cube_r24 = arch.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(317, 46).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 14.0F, 37.0F, 0.0898F, -0.361F, -1.9911F));

		PartDefinition cube_r25 = arch.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(317, 46).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 6.0F, 6.0F, 0.0844F, -0.1002F, -1.9677F));

		PartDefinition cube_r26 = arch.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(317, 46).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-22.0F, 0.0F, 6.0F, 0.0F, -0.1309F, -1.2654F));

		PartDefinition plane_r1 = arch.addOrReplaceChild("plane_r1", CubeListBuilder.create().texOffs(297, 233).addBox(0.0F, -25.8474F, -5.4995F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.75F, 11.2783F, 74.4721F, -0.8999F, 0.2128F, 0.1339F));

		PartDefinition Ridge_r1 = arch.addOrReplaceChild("Ridge_r1", CubeListBuilder.create().texOffs(369, 42).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.75F, 11.2783F, 74.4721F, -0.6381F, 0.2128F, 0.1339F));

		PartDefinition plane_r2 = arch.addOrReplaceChild("plane_r2", CubeListBuilder.create().texOffs(301, 265).addBox(0.0F, -27.8474F, -5.4995F, 0.0F, 32.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.75F, -1.7217F, 52.4721F, -0.457F, 0.173F, 0.1329F));

		PartDefinition Ridge_r2 = arch.addOrReplaceChild("Ridge_r2", CubeListBuilder.create().texOffs(369, 42).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.75F, -1.7217F, 52.4721F, -0.1952F, 0.173F, 0.1329F));

		PartDefinition plane_r3 = arch.addOrReplaceChild("plane_r3", CubeListBuilder.create().texOffs(295, 200).addBox(0.0F, -25.8474F, -5.4995F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.75F, -10.7217F, 30.4721F, -0.48F, 0.0F, 0.1309F));

		PartDefinition Ridge_r3 = arch.addOrReplaceChild("Ridge_r3", CubeListBuilder.create().texOffs(369, 42).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.75F, -10.7217F, 30.4721F, -0.2182F, 0.0F, 0.1309F));

		PartDefinition plane_r4 = arch.addOrReplaceChild("plane_r4", CubeListBuilder.create().texOffs(301, 265).addBox(0.0F, -27.8474F, -5.4995F, 0.0F, 32.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, -14.2217F, 8.4721F, -0.3491F, 0.0F, -0.1745F));

		PartDefinition Ridge_r4 = arch.addOrReplaceChild("Ridge_r4", CubeListBuilder.create().texOffs(369, 42).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, -15.2217F, 8.4721F, -0.0873F, 0.0F, -0.1745F));

		PartDefinition plane_r5 = arch.addOrReplaceChild("plane_r5", CubeListBuilder.create().texOffs(295, 200).addBox(0.0F, -30.0F, 0.0F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -9.0535F, -20.1833F, -0.1309F, 0.0F, 0.0F));

		PartDefinition Ridge_r5 = arch.addOrReplaceChild("Ridge_r5", CubeListBuilder.create().texOffs(369, 42).addBox(-8.0F, -10.0F, 1.0F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, -20.0F, 0.1309F, 0.0F, 0.0F));

		PartDefinition Base_r1 = arch.addOrReplaceChild("Base_r1", CubeListBuilder.create().texOffs(278, 3).addBox(-12.0F, 0.0F, -3.0F, 23.0F, 29.0F, 39.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, 11.7967F, 68.8776F, -0.7854F, 0.0F, 0.0F));

		PartDefinition Base_r2 = arch.addOrReplaceChild("Base_r2", CubeListBuilder.create().texOffs(294, 0).addBox(-11.0F, 0.0F, -3.0F, 21.0F, 29.0F, 39.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -5.2033F, 33.8776F, -0.3927F, 0.0F, 0.0F));

		PartDefinition Base_r3 = arch.addOrReplaceChild("Base_r3", CubeListBuilder.create().texOffs(297, 8).addBox(-12.0F, 0.0F, 0.0F, 23.0F, 25.0F, 29.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -12.2033F, 3.8776F, -0.2182F, 0.0F, 0.0F));

		PartDefinition Base_r4 = arch.addOrReplaceChild("Base_r4", CubeListBuilder.create().texOffs(278, 3).addBox(-20.0F, -7.0F, -1.0F, 27.0F, 18.0F, 56.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.0F, 42.0F, -49.0F, 0.9599F, 0.0F, 0.0F));

		PartDefinition Base_r5 = arch.addOrReplaceChild("Base_r5", CubeListBuilder.create().texOffs(298, 3).addBox(-20.0F, -7.0F, -1.0F, 27.0F, 18.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.0F, -20.0F, 0.1309F, 0.0F, 0.0F));

		PartDefinition arch2 = body.addOrReplaceChild("arch2", CubeListBuilder.create(), PartPose.offsetAndRotation(82.495F, -37.5112F, -1.191F, -1.3178F, 1.4762F, -0.3223F));

		PartDefinition cube_r27 = arch2.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(322, 49).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.0F, 28.0F, 59.0F, 0.0F, -0.4363F, -1.2654F));

		PartDefinition cube_r28 = arch2.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(322, 49).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.0F, 13.0F, 37.0F, 0.0F, -0.48F, -1.2654F));

		PartDefinition cube_r29 = arch2.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(322, 49).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 29.0F, 62.0F, 0.0898F, -0.361F, -1.9911F));

		PartDefinition cube_r30 = arch2.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(322, 49).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 14.0F, 37.0F, 0.0898F, -0.361F, -1.9911F));

		PartDefinition cube_r31 = arch2.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(322, 49).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 6.0F, 6.0F, 0.0844F, -0.1002F, -1.9677F));

		PartDefinition cube_r32 = arch2.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(322, 49).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-22.0F, 0.0F, 6.0F, 0.0F, -0.1309F, -1.2654F));

		PartDefinition plane_r6 = arch2.addOrReplaceChild("plane_r6", CubeListBuilder.create().texOffs(297, 233).addBox(0.0F, -25.8474F, -5.4995F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.75F, 11.2783F, 74.4721F, -0.8816F, -0.0046F, -0.0824F));

		PartDefinition Ridge_r6 = arch2.addOrReplaceChild("Ridge_r6", CubeListBuilder.create().texOffs(358, 27).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.75F, 11.2783F, 74.4721F, -0.6198F, -0.0046F, -0.0824F));

		PartDefinition plane_r7 = arch2.addOrReplaceChild("plane_r7", CubeListBuilder.create().texOffs(295, 200).addBox(0.0F, -27.8474F, -5.4995F, 0.0F, 32.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.75F, -1.7217F, 52.4721F, -0.457F, 0.173F, 0.1329F));

		PartDefinition Ridge_r7 = arch2.addOrReplaceChild("Ridge_r7", CubeListBuilder.create().texOffs(358, 27).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.75F, -1.7217F, 52.4721F, -0.1952F, 0.173F, 0.1329F));

		PartDefinition plane_r8 = arch2.addOrReplaceChild("plane_r8", CubeListBuilder.create().texOffs(301, 265).addBox(0.0F, -25.8474F, -5.4995F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.75F, -10.7217F, 30.4721F, -0.48F, 0.0F, 0.1309F));

		PartDefinition Ridge_r8 = arch2.addOrReplaceChild("Ridge_r8", CubeListBuilder.create().texOffs(358, 27).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.75F, -10.7217F, 30.4721F, -0.2182F, 0.0F, 0.1309F));

		PartDefinition plane_r9 = arch2.addOrReplaceChild("plane_r9", CubeListBuilder.create().texOffs(297, 233).addBox(0.0F, -27.8474F, -5.4995F, 0.0F, 32.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, -14.2217F, 8.4721F, -0.3491F, 0.0F, 0.0436F));

		PartDefinition Ridge_r9 = arch2.addOrReplaceChild("Ridge_r9", CubeListBuilder.create().texOffs(358, 27).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, -15.2217F, 8.4721F, -0.0873F, 0.0F, 0.0436F));

		PartDefinition plane_r10 = arch2.addOrReplaceChild("plane_r10", CubeListBuilder.create().texOffs(301, 265).addBox(0.0F, -30.0F, 0.0F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -9.0535F, -20.1833F, -0.1309F, 0.0F, 0.0873F));

		PartDefinition Ridge_r10 = arch2.addOrReplaceChild("Ridge_r10", CubeListBuilder.create().texOffs(358, 27).addBox(-8.0F, -10.0F, 1.0F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, -20.0F, 0.1309F, 0.0F, 0.0873F));

		PartDefinition Base_r6 = arch2.addOrReplaceChild("Base_r6", CubeListBuilder.create().texOffs(286, 0).addBox(-12.0F, 0.0F, -3.0F, 23.0F, 29.0F, 39.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, 11.7967F, 68.8776F, -0.7854F, 0.0F, 0.0F));

		PartDefinition Base_r7 = arch2.addOrReplaceChild("Base_r7", CubeListBuilder.create().texOffs(286, 0).addBox(-11.0F, 0.0F, -3.0F, 21.0F, 29.0F, 39.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -5.2033F, 33.8776F, -0.3927F, 0.0F, 0.0F));

		PartDefinition Base_r8 = arch2.addOrReplaceChild("Base_r8", CubeListBuilder.create().texOffs(286, 0).addBox(-12.0F, 0.0F, 0.0F, 23.0F, 25.0F, 29.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -12.2033F, 3.8776F, -0.2182F, 0.0F, 0.0F));

		PartDefinition Base_r9 = arch2.addOrReplaceChild("Base_r9", CubeListBuilder.create().texOffs(283, 1).addBox(-20.0F, -7.0F, -29.0F, 27.0F, 18.0F, 60.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.0F, 22.0F, -37.0F, 0.9163F, 0.0F, 0.0F));

		PartDefinition Base_r10 = arch2.addOrReplaceChild("Base_r10", CubeListBuilder.create().texOffs(286, 12).addBox(-20.0F, -7.0F, -1.0F, 27.0F, 18.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, -20.0F, 0.1309F, 0.0F, 0.0F));

		PartDefinition topConnector = body.addOrReplaceChild("topConnector", CubeListBuilder.create(), PartPose.offset(0.0F, -47.0F, 0.0F));

		PartDefinition cube_r33 = topConnector.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(758, 86).addBox(-63.0F, -32.0F, 0.0F, 64.0F, 32.0F, 64.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, -23.0F, -0.4979F, 0.7208F, -0.352F));

		PartDefinition cube_r34 = topConnector.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(758, 86).addBox(-1.0F, -32.0F, -64.0F, 64.0F, 32.0F, 64.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.0F, 23.0F, 0.4979F, 0.7208F, 0.352F));

		PartDefinition bottomConnector = body.addOrReplaceChild("bottomConnector", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 54.0F, 0.0F, 0.0F, 0.0F, -3.1416F));

		PartDefinition cube_r35 = bottomConnector.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(758, 86).addBox(-47.0F, -32.0F, 0.0F, 48.0F, 32.0F, 48.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.0F, 13.0F, 0.0F, 3.1413F, 0.7816F, -3.0185F));

		PartDefinition cube_r36 = bottomConnector.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(758, 86).addBox(-47.0F, -32.0F, 0.0F, 48.0F, 32.0F, 48.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0F, 13.0F, 0.0F, -0.0003F, -0.7816F, -0.1231F));

		PartDefinition cube_r37 = bottomConnector.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(758, 86).addBox(-63.0F, -32.0F, 0.0F, 64.0F, 32.0F, 64.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, -23.0F, -0.4979F, 0.7208F, -0.352F));

		PartDefinition cube_r38 = bottomConnector.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(758, 86).addBox(-1.0F, -32.0F, -64.0F, 64.0F, 32.0F, 64.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.0F, 23.0F, 0.4979F, 0.7208F, 0.352F));

		PartDefinition neocortex = body.addOrReplaceChild("neocortex", CubeListBuilder.create().texOffs(152, 636).addBox(-19.0F, -20.0F, -1.0F, 20.0F, 20.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offset(10.0F, -7.0F, -17.0F));

		PartDefinition cube_r39 = neocortex.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(114, 639).addBox(-4.0F, -5.0F, -3.0F, 11.0F, 12.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.75F, 26.0F, 8.0F, 0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r40 = neocortex.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(152, 636).addBox(-9.0F, -8.0F, -7.0F, 20.0F, 20.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0F, 34.0F, 13.0F, 0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r41 = neocortex.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(114, 639).addBox(-4.0F, -5.0F, -3.0F, 11.0F, 12.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0F, -25.0F, 6.0F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r42 = neocortex.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(115, 640).addBox(-4.0F, -3.0F, -3.0F, 11.0F, 10.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.5F, 1.0F, 5.0F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r43 = neocortex.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(152, 636).addBox(-9.0F, -8.0F, -7.0F, 20.0F, 20.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0F, 11.0F, 8.0F, 0.0873F, 0.0F, 0.0F));

		PartDefinition brains = body.addOrReplaceChild("brains", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Brain1 = brains.addOrReplaceChild("Brain1", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.1974F, 12.1412F, -12.564F, 1.5708F, 0.6109F, 3.1416F));

		PartDefinition Center_r1 = Brain1.addOrReplaceChild("Center_r1", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain2 = brains.addOrReplaceChild("Brain2", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.1974F, -0.8588F, -12.564F, 1.9527F, 0.4891F, -2.4343F));

		PartDefinition Center_r2 = Brain2.addOrReplaceChild("Center_r2", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain3 = brains.addOrReplaceChild("Brain3", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.1974F, -14.8588F, -12.564F, 1.5708F, 0.6109F, 3.1416F));

		PartDefinition Center_r3 = Brain3.addOrReplaceChild("Center_r3", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain4 = brains.addOrReplaceChild("Brain4", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.1974F, 4.1412F, -19.564F, 1.7212F, 0.5944F, -2.8773F));

		PartDefinition Center_r4 = Brain4.addOrReplaceChild("Center_r4", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain5 = brains.addOrReplaceChild("Brain5", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.1974F, -5.8588F, -16.564F, 1.9937F, 0.4549F, -2.3442F));

		PartDefinition Center_r5 = Brain5.addOrReplaceChild("Center_r5", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain6 = brains.addOrReplaceChild("Brain6", CubeListBuilder.create(), PartPose.offsetAndRotation(-33.1974F, 12.1412F, -29.564F, 1.8835F, 0.5338F, -2.5755F));

		PartDefinition Center_r6 = Brain6.addOrReplaceChild("Center_r6", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain7 = brains.addOrReplaceChild("Brain7", CubeListBuilder.create(), PartPose.offsetAndRotation(-21.1974F, 23.1412F, -16.564F, 2.0127F, 0.4366F, -2.3003F));

		PartDefinition Center_r7 = Brain7.addOrReplaceChild("Center_r7", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain8 = brains.addOrReplaceChild("Brain8", CubeListBuilder.create(), PartPose.offsetAndRotation(-32.1974F, -9.8588F, -27.564F, 1.9737F, 0.4724F, -2.3888F));

		PartDefinition Center_r8 = Brain8.addOrReplaceChild("Center_r8", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain9 = brains.addOrReplaceChild("Brain9", CubeListBuilder.create(), PartPose.offsetAndRotation(-35.1974F, 0.1412F, -30.564F, 1.8585F, 0.5467F, -2.6241F));

		PartDefinition Center_r9 = Brain9.addOrReplaceChild("Center_r9", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain10 = brains.addOrReplaceChild("Brain10", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.1974F, 22.1412F, -28.564F, 1.9527F, 0.4891F, -2.4343F));

		PartDefinition Center_r10 = Brain10.addOrReplaceChild("Center_r10", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain11 = brains.addOrReplaceChild("Brain11", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.1974F, -22.8588F, -19.564F, 1.7212F, 0.5944F, -2.8773F));

		PartDefinition Center_r11 = Brain11.addOrReplaceChild("Center_r11", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain12 = brains.addOrReplaceChild("Brain12", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.1974F, -16.8588F, -28.564F, 1.7212F, 0.5944F, -2.8773F));

		PartDefinition Center_r12 = Brain12.addOrReplaceChild("Center_r12", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain13 = brains.addOrReplaceChild("Brain13", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.1974F, 32.1412F, -19.564F, 1.7212F, 0.5944F, -2.8773F));

		PartDefinition Center_r13 = Brain13.addOrReplaceChild("Center_r13", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain14 = brains.addOrReplaceChild("Brain14", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.1974F, 28.1412F, -14.564F, 1.7212F, 0.5944F, -2.8773F));

		PartDefinition Center_r14 = Brain14.addOrReplaceChild("Center_r14", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition brains2 = body.addOrReplaceChild("brains2", CubeListBuilder.create(), PartPose.offsetAndRotation(55.0F, 0.0F, -50.0F, 0.0F, 1.4835F, 0.0F));

		PartDefinition Brain17 = brains2.addOrReplaceChild("Brain17", CubeListBuilder.create(), PartPose.offsetAndRotation(-21.1974F, -16.8588F, -14.564F, 1.5708F, 0.6109F, 3.1416F));

		PartDefinition Center_r15 = Brain17.addOrReplaceChild("Center_r15", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain18 = brains2.addOrReplaceChild("Brain18", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.1974F, 4.1412F, -19.564F, 1.7212F, 0.5944F, -2.8773F));

		PartDefinition Center_r16 = Brain18.addOrReplaceChild("Center_r16", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain19 = brains2.addOrReplaceChild("Brain19", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.1974F, -5.8588F, -16.564F, 1.9937F, 0.4549F, -2.3442F));

		PartDefinition Center_r17 = Brain19.addOrReplaceChild("Center_r17", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain20 = brains2.addOrReplaceChild("Brain20", CubeListBuilder.create(), PartPose.offsetAndRotation(-33.1974F, 12.1412F, -29.564F, 1.8835F, 0.5338F, -2.5755F));

		PartDefinition Center_r18 = Brain20.addOrReplaceChild("Center_r18", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -1.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain21 = brains2.addOrReplaceChild("Brain21", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.1974F, 17.1412F, -16.564F, 2.0127F, 0.4366F, -2.3003F));

		PartDefinition Center_r19 = Brain21.addOrReplaceChild("Center_r19", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain22 = brains2.addOrReplaceChild("Brain22", CubeListBuilder.create(), PartPose.offsetAndRotation(-32.1974F, -9.8588F, -27.564F, 1.9737F, 0.4724F, -2.3888F));

		PartDefinition Center_r20 = Brain22.addOrReplaceChild("Center_r20", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -2.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain23 = brains2.addOrReplaceChild("Brain23", CubeListBuilder.create(), PartPose.offsetAndRotation(-35.1974F, 0.1412F, -30.564F, 1.8585F, 0.5467F, -2.6241F));

		PartDefinition Center_r21 = Brain23.addOrReplaceChild("Center_r21", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -2.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain24 = brains2.addOrReplaceChild("Brain24", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.1974F, 22.1412F, -25.564F, 1.9527F, 0.4891F, -2.4343F));

		PartDefinition Center_r22 = Brain24.addOrReplaceChild("Center_r22", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain25 = brains2.addOrReplaceChild("Brain25", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.1974F, -22.8588F, -19.564F, 1.7212F, 0.5944F, -2.8773F));

		PartDefinition Center_r23 = Brain25.addOrReplaceChild("Center_r23", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain26 = brains2.addOrReplaceChild("Brain26", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.1974F, -16.8588F, -28.564F, 1.7212F, 0.5944F, -2.8773F));

		PartDefinition Center_r24 = Brain26.addOrReplaceChild("Center_r24", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain27 = brains2.addOrReplaceChild("Brain27", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.1974F, 32.1412F, -19.564F, 1.7212F, 0.5944F, -2.8773F));

		PartDefinition Center_r25 = Brain27.addOrReplaceChild("Center_r25", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(17.2376F, -7.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition brainMembrane = body.addOrReplaceChild("brainMembrane", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r44 = brainMembrane.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(558, 330).addBox(-42.0F, -38.0F, -1.0F, 43.0F, 80.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(37.0F, 0.0F, -37.0F, 0.0F, -0.4363F, 0.0F));

		PartDefinition cube_r45 = brainMembrane.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(0, 542).addBox(-1.0F, -38.0F, -1.0F, 43.0F, 80.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-37.0F, 0.0F, -37.0F, 0.0F, 0.4363F, 0.0F));

		PartDefinition Tumors = body.addOrReplaceChild("Tumors", CubeListBuilder.create().texOffs(1, 336).addBox(-15.0F, -6.0F, -39.0F, 31.0F, 79.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -29.0F, 32.0F));

		PartDefinition Tumor = Tumors.addOrReplaceChild("Tumor", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.0F, 40.0F, -13.0F, 1.9621F, 0.9674F, 0.3275F));

		PartDefinition Tumor_r1 = Tumor.addOrReplaceChild("Tumor_r1", CubeListBuilder.create().texOffs(35, 406).addBox(-4.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 1.0F, -5.0F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor_r2 = Tumor.addOrReplaceChild("Tumor_r2", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.7887F, 5.3719F, 12.2916F, 0.2065F, -0.2714F, 1.1548F));

		PartDefinition Tumor_r3 = Tumor.addOrReplaceChild("Tumor_r3", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7887F, 4.3719F, 4.2916F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r4 = Tumor.addOrReplaceChild("Tumor_r4", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7887F, 5.6281F, -2.2916F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r5 = Tumor.addOrReplaceChild("Tumor_r5", CubeListBuilder.create().texOffs(35, 406).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 9.0F, 7.0F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor2 = Tumors.addOrReplaceChild("Tumor2", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.0F, 14.0F, -13.0F, 0.7883F, 0.7382F, -1.1127F));

		PartDefinition Tumor_r6 = Tumor2.addOrReplaceChild("Tumor_r6", CubeListBuilder.create().texOffs(35, 406).addBox(-4.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 1.0F, -5.0F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor_r7 = Tumor2.addOrReplaceChild("Tumor_r7", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.7887F, 5.3719F, 12.2916F, 0.2065F, -0.2714F, 1.1548F));

		PartDefinition Tumor_r8 = Tumor2.addOrReplaceChild("Tumor_r8", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7887F, 4.3719F, 4.2916F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r9 = Tumor2.addOrReplaceChild("Tumor_r9", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7887F, 5.6281F, -2.2916F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r10 = Tumor2.addOrReplaceChild("Tumor_r10", CubeListBuilder.create().texOffs(35, 406).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 9.0F, 7.0F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor3 = Tumors.addOrReplaceChild("Tumor3", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.0F, 66.0F, -13.0F, 2.7475F, 0.9674F, 0.3275F));

		PartDefinition Tumor_r11 = Tumor3.addOrReplaceChild("Tumor_r11", CubeListBuilder.create().texOffs(0, 414).addBox(-4.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 1.0F, -5.0F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor_r12 = Tumor3.addOrReplaceChild("Tumor_r12", CubeListBuilder.create().texOffs(0, 414).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.7887F, 5.3719F, 12.2916F, 0.2065F, -0.2714F, 1.1548F));

		PartDefinition Tumor_r13 = Tumor3.addOrReplaceChild("Tumor_r13", CubeListBuilder.create().texOffs(0, 414).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7887F, 4.3719F, 4.2916F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r14 = Tumor3.addOrReplaceChild("Tumor_r14", CubeListBuilder.create().texOffs(0, 414).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7887F, 5.6281F, -2.2916F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r15 = Tumor3.addOrReplaceChild("Tumor_r15", CubeListBuilder.create().texOffs(0, 414).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 9.0F, 7.0F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor4 = Tumors.addOrReplaceChild("Tumor4", CubeListBuilder.create(), PartPose.offsetAndRotation(20.0F, 66.0F, -13.0F, 2.7475F, -0.9674F, -0.3275F));

		PartDefinition Tumor_r16 = Tumor4.addOrReplaceChild("Tumor_r16", CubeListBuilder.create().texOffs(64, 384).addBox(-10.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 1.0F, -5.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition Tumor_r17 = Tumor4.addOrReplaceChild("Tumor_r17", CubeListBuilder.create().texOffs(64, 384).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.7887F, 5.3719F, 12.2916F, 0.2065F, 0.2714F, -1.1548F));

		PartDefinition Tumor_r18 = Tumor4.addOrReplaceChild("Tumor_r18", CubeListBuilder.create().texOffs(64, 384).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7887F, 4.3719F, 4.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r19 = Tumor4.addOrReplaceChild("Tumor_r19", CubeListBuilder.create().texOffs(64, 384).addBox(-7.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7887F, 5.6281F, -2.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r20 = Tumor4.addOrReplaceChild("Tumor_r20", CubeListBuilder.create().texOffs(64, 384).addBox(-5.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 9.0F, 7.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition Tumor5 = Tumors.addOrReplaceChild("Tumor5", CubeListBuilder.create(), PartPose.offsetAndRotation(20.0F, 40.0F, -13.0F, 1.9621F, -0.9674F, -0.3275F));

		PartDefinition Tumor_r21 = Tumor5.addOrReplaceChild("Tumor_r21", CubeListBuilder.create().texOffs(30, 347).addBox(-10.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 1.0F, -5.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition Tumor_r22 = Tumor5.addOrReplaceChild("Tumor_r22", CubeListBuilder.create().texOffs(30, 347).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.7887F, 5.3719F, 12.2916F, 0.2065F, 0.2714F, -1.1548F));

		PartDefinition Tumor_r23 = Tumor5.addOrReplaceChild("Tumor_r23", CubeListBuilder.create().texOffs(30, 347).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7887F, 4.3719F, 4.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r24 = Tumor5.addOrReplaceChild("Tumor_r24", CubeListBuilder.create().texOffs(30, 347).addBox(-7.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7887F, 5.6281F, -2.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r25 = Tumor5.addOrReplaceChild("Tumor_r25", CubeListBuilder.create().texOffs(30, 347).addBox(-5.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 9.0F, 7.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition Tumor6 = Tumors.addOrReplaceChild("Tumor6", CubeListBuilder.create(), PartPose.offsetAndRotation(20.0F, 14.0F, -13.0F, 0.7883F, -0.7382F, 1.1127F));

		PartDefinition Tumor_r26 = Tumor6.addOrReplaceChild("Tumor_r26", CubeListBuilder.create().texOffs(63, 344).addBox(-10.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 1.0F, -5.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition Tumor_r27 = Tumor6.addOrReplaceChild("Tumor_r27", CubeListBuilder.create().texOffs(63, 344).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.7887F, 5.3719F, 12.2916F, 0.2065F, 0.2714F, -1.1548F));

		PartDefinition Tumor_r28 = Tumor6.addOrReplaceChild("Tumor_r28", CubeListBuilder.create().texOffs(63, 344).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7887F, 4.3719F, 4.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r29 = Tumor6.addOrReplaceChild("Tumor_r29", CubeListBuilder.create().texOffs(63, 344).addBox(-7.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7887F, 5.6281F, -2.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r30 = Tumor6.addOrReplaceChild("Tumor_r30", CubeListBuilder.create().texOffs(63, 344).addBox(-5.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 9.0F, 7.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition Tumor7 = Tumors.addOrReplaceChild("Tumor7", CubeListBuilder.create(), PartPose.offsetAndRotation(5.0F, 40.0F, -20.0F, 1.7954F, 0.0399F, -1.3335F));

		PartDefinition Tumor_r31 = Tumor7.addOrReplaceChild("Tumor_r31", CubeListBuilder.create().texOffs(35, 406).addBox(-10.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 1.0F, -5.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition Tumor_r32 = Tumor7.addOrReplaceChild("Tumor_r32", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.7887F, 5.3719F, 12.2916F, 0.2065F, 0.2714F, -1.1548F));

		PartDefinition Tumor_r33 = Tumor7.addOrReplaceChild("Tumor_r33", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7887F, 4.3719F, 4.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r34 = Tumor7.addOrReplaceChild("Tumor_r34", CubeListBuilder.create().texOffs(35, 406).addBox(-7.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7887F, 5.6281F, -2.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r35 = Tumor7.addOrReplaceChild("Tumor_r35", CubeListBuilder.create().texOffs(35, 406).addBox(-5.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 9.0F, 7.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition details = body.addOrReplaceChild("details", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bodycube = details.addOrReplaceChild("bodycube", CubeListBuilder.create().texOffs(752, 0).addBox(-11.0F, -11.0F, -11.0F, 22.0F, 22.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(63.0F, -4.0F, -33.0F, -0.3491F, 0.0F, 0.829F));

		PartDefinition body9 = bodycube.addOrReplaceChild("body9", CubeListBuilder.create(), PartPose.offsetAndRotation(4.81F, -11.6555F, -6.1262F, 0.0F, 0.0F, -0.2618F));

		PartDefinition Leg_r2 = body9.addOrReplaceChild("Leg_r2", CubeListBuilder.create().texOffs(752, 0).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1597F, 0.7638F, 0.5852F));

		PartDefinition Arm_r3 = body9.addOrReplaceChild("Arm_r3", CubeListBuilder.create().texOffs(752, 0).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2365F, -5.5182F, 2.9F, 0.0232F, 0.8265F, 0.2967F));

		PartDefinition Arm_r4 = body9.addOrReplaceChild("Arm_r4", CubeListBuilder.create().texOffs(752, 0).addBox(-0.6481F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, 0.0163F, -0.2642F, 0.2753F));

		PartDefinition TorsoBase_r2 = body9.addOrReplaceChild("TorsoBase_r2", CubeListBuilder.create().texOffs(752, 0).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.724F, 0.1286F, 0.4614F, 0.5318F));

		PartDefinition TorsoTop_r2 = body9.addOrReplaceChild("TorsoTop_r2", CubeListBuilder.create().texOffs(752, 0).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(752, 0).addBox(-14.0F, -5.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r2 = body9.addOrReplaceChild("Jaw_r2", CubeListBuilder.create().texOffs(752, 0).addBox(-0.752F, -4.9611F, -4.1134F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.1819F, -2.6742F, 8.0896F, 0.1692F, 0.2135F, 0.7249F));

		PartDefinition body10 = bodycube.addOrReplaceChild("body10", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.1125F, 5.3332F, 8.6328F, -1.0769F, 0.4703F, -1.3315F));

		PartDefinition TorsoBase_r3 = body10.addOrReplaceChild("TorsoBase_r3", CubeListBuilder.create().texOffs(752, 0).addBox(-3.0F, -2.5F, -4.0F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6797F, 2.274F, 1.5314F, 0.2559F, -0.056F, -0.8362F));

		PartDefinition TorsoTop_r3 = body10.addOrReplaceChild("TorsoTop_r3", CubeListBuilder.create().texOffs(752, 0).addBox(-8.8585F, -2.3037F, -4.0214F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1324F, -0.1259F, -2.4979F));

		PartDefinition TorsoTop_r4 = body10.addOrReplaceChild("TorsoTop_r4", CubeListBuilder.create().texOffs(752, 0).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r1 = body10.addOrReplaceChild("Head_r1", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.6455F, 0.4072F, -0.0777F));

		PartDefinition body11 = bodycube.addOrReplaceChild("body11", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3273F, 6.75F, 8.2967F, -1.1037F, -1.3086F, 1.7832F));

		PartDefinition Leg_r3 = body11.addOrReplaceChild("Leg_r3", CubeListBuilder.create().texOffs(752, 0).addBox(-1.5F, -4.75F, 0.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4423F, 0.867F, 2.4473F, 0.3488F, 0.0149F, -0.041F));

		PartDefinition Leg_r4 = body11.addOrReplaceChild("Leg_r4", CubeListBuilder.create().texOffs(752, 0).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.218F, -0.0094F, -0.0426F));

		PartDefinition Arm_r5 = body11.addOrReplaceChild("Arm_r5", CubeListBuilder.create().texOffs(752, 0).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r2 = body11.addOrReplaceChild("Head_r2", CubeListBuilder.create().texOffs(752, 0).addBox(-7.9576F, -5.5095F, -3.4703F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0681F, -13.8684F, -2.7962F, 0.1564F, 0.2635F, -0.4592F));

		PartDefinition TorsoTop_r5 = body11.addOrReplaceChild("TorsoTop_r5", CubeListBuilder.create().texOffs(752, 0).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r4 = body11.addOrReplaceChild("TorsoBase_r4", CubeListBuilder.create().texOffs(752, 0).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body12 = bodycube.addOrReplaceChild("body12", CubeListBuilder.create(), PartPose.offsetAndRotation(8.662F, 8.5285F, -7.4026F, 0.0F, 0.0F, -3.1416F));

		PartDefinition TorsoBase_r5 = body12.addOrReplaceChild("TorsoBase_r5", CubeListBuilder.create().texOffs(752, 0).addBox(-5.6588F, -1.1658F, -4.3882F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6797F, 0.274F, 1.5314F, 0.228F, 0.1298F, -1.5559F));

		PartDefinition TorsoTop_r6 = body12.addOrReplaceChild("TorsoTop_r6", CubeListBuilder.create().texOffs(752, 0).addBox(-8.8585F, -2.3037F, -4.0213F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1368F, -0.3406F, -2.4406F));

		PartDefinition TorsoTop_r7 = body12.addOrReplaceChild("TorsoTop_r7", CubeListBuilder.create().texOffs(752, 0).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r3 = body12.addOrReplaceChild("Head_r3", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -2.3286F, 2.3866F, 0.4273F, 0.4072F, -0.0777F));

		PartDefinition body13 = bodycube.addOrReplaceChild("body13", CubeListBuilder.create(), PartPose.offsetAndRotation(11.0F, 0.5793F, 0.6424F, 2.6337F, -0.2875F, -1.6197F));

		PartDefinition Arm_r6 = body13.addOrReplaceChild("Arm_r6", CubeListBuilder.create().texOffs(752, 0).addBox(-1.081F, -2.3302F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.457F, -0.9938F, 2.204F, 1.6609F, -0.5587F, -1.5066F));

		PartDefinition TorsoBase_r6 = body13.addOrReplaceChild("TorsoBase_r6", CubeListBuilder.create().texOffs(752, 0).addBox(-3.5F, -2.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, -2.2954F, 0.4741F, 0.461F, -0.0476F));

		PartDefinition TorsoTop_r8 = body13.addOrReplaceChild("TorsoTop_r8", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r4 = body13.addOrReplaceChild("Head_r4", CubeListBuilder.create().texOffs(752, 0).addBox(-4.5F, -4.75F, -4.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, 7.4599F, 1.2101F, -0.0972F, 0.2852F));

		PartDefinition body14 = bodycube.addOrReplaceChild("body14", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.8448F, 11.9794F, 0.14F, 0.3999F, 0.1796F, -0.3999F));

		PartDefinition Leg_r5 = body14.addOrReplaceChild("Leg_r5", CubeListBuilder.create().texOffs(752, 0).addBox(-0.336F, -1.8936F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8845F, -3.5592F, -4.5018F, -1.6261F, 0.9235F, 0.0354F));

		PartDefinition TorsoBase_r7 = body14.addOrReplaceChild("TorsoBase_r7", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -4.0F, -2.75F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8042F, -0.1988F, -4.3066F, -0.4485F, 0.4285F, 0.1972F));

		PartDefinition Arm_r7 = body14.addOrReplaceChild("Arm_r7", CubeListBuilder.create().texOffs(752, 0).addBox(-1.081F, -1.1698F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, 0.9938F, 2.204F, 2.3868F, 0.3569F, 1.7879F));

		PartDefinition Arm_r8 = body14.addOrReplaceChild("Arm_r8", CubeListBuilder.create().texOffs(752, 0).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7504F, -0.4172F, 4.1598F, -0.8274F, 0.6507F, 0.0884F));

		PartDefinition TorsoBottom_r1 = body14.addOrReplaceChild("TorsoBottom_r1", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition body15 = bodycube.addOrReplaceChild("body15", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.3942F, 1.9735F, -8.9049F, 1.5645F, 1.2653F, 3.092F));

		PartDefinition Leg_r6 = body15.addOrReplaceChild("Leg_r6", CubeListBuilder.create().texOffs(752, 0).addBox(-1.6379F, -0.8419F, -1.5864F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4095F, -3.5211F, 3.0704F, 0.2978F, -0.1848F, 0.5394F));

		PartDefinition Leg_r7 = body15.addOrReplaceChild("Leg_r7", CubeListBuilder.create().texOffs(752, 0).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.211F, 0.056F, 0.2559F));

		PartDefinition Arm_r9 = body15.addOrReplaceChild("Arm_r9", CubeListBuilder.create().texOffs(752, 0).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r5 = body15.addOrReplaceChild("Head_r5", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.167F, -16.9397F, -2.5094F, -1.8953F, -1.1912F, 2.0859F));

		PartDefinition TorsoTop_r9 = body15.addOrReplaceChild("TorsoTop_r9", CubeListBuilder.create().texOffs(752, 0).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r8 = body15.addOrReplaceChild("TorsoBase_r8", CubeListBuilder.create().texOffs(752, 0).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body16 = bodycube.addOrReplaceChild("body16", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.0F, 7.0F, -3.0F, 1.0971F, 0.9275F, 0.9855F));

		PartDefinition Infected_body_r1 = body16.addOrReplaceChild("Infected_body_r1", CubeListBuilder.create().texOffs(752, 0).addBox(-3.0F, -1.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -11.0F, 0.0F, 0.9163F, 0.0F, 1.0472F));

		PartDefinition Infected_body_r2 = body16.addOrReplaceChild("Infected_body_r2", CubeListBuilder.create().texOffs(752, 0).addBox(-1.0F, 0.0F, -2.0F, 3.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -11.0F, 0.0F, 1.9248F, -0.1639F, -0.0602F));

		PartDefinition Infected_body_r3 = body16.addOrReplaceChild("Infected_body_r3", CubeListBuilder.create().texOffs(752, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.4995F, -0.6925F, 0.8636F));

		PartDefinition Infected_body_r4 = body16.addOrReplaceChild("Infected_body_r4", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.0F, 0.0F, -0.7418F, 0.0F, -0.3054F));

		PartDefinition Infected_body_r5 = body16.addOrReplaceChild("Infected_body_r5", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, 4.0F, -2.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.0F, 0.0F, -0.1309F, 0.0F, 0.0873F));

		PartDefinition Infected_body_r6 = body16.addOrReplaceChild("Infected_body_r6", CubeListBuilder.create().texOffs(752, 0).addBox(-3.5F, -7.0F, -2.0F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.303F, 0.0393F, -0.1249F));

		PartDefinition bodycube2 = details.addOrReplaceChild("bodycube2", CubeListBuilder.create().texOffs(752, 0).addBox(-11.0F, -11.0F, -11.0F, 22.0F, 22.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-60.0F, 32.0F, -38.0F, -0.3491F, 0.0F, 0.829F));

		PartDefinition body17 = bodycube2.addOrReplaceChild("body17", CubeListBuilder.create(), PartPose.offsetAndRotation(4.81F, -11.6555F, -6.1262F, 0.0F, 0.0F, -0.2618F));

		PartDefinition Leg_r8 = body17.addOrReplaceChild("Leg_r8", CubeListBuilder.create().texOffs(752, 0).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1597F, 0.7638F, 0.5852F));

		PartDefinition Arm_r10 = body17.addOrReplaceChild("Arm_r10", CubeListBuilder.create().texOffs(752, 0).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2365F, -5.5182F, 2.9F, 0.0232F, 0.8265F, 0.2967F));

		PartDefinition Arm_r11 = body17.addOrReplaceChild("Arm_r11", CubeListBuilder.create().texOffs(752, 0).addBox(-0.6481F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, 0.0163F, -0.2642F, 0.2753F));

		PartDefinition TorsoBase_r9 = body17.addOrReplaceChild("TorsoBase_r9", CubeListBuilder.create().texOffs(752, 0).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.724F, 0.1286F, 0.4614F, 0.5318F));

		PartDefinition TorsoTop_r10 = body17.addOrReplaceChild("TorsoTop_r10", CubeListBuilder.create().texOffs(752, 0).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(752, 0).addBox(-14.0F, -5.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r3 = body17.addOrReplaceChild("Jaw_r3", CubeListBuilder.create().texOffs(752, 0).addBox(-0.752F, -4.9611F, -4.1134F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.1819F, -2.6742F, 8.0896F, 0.1692F, 0.2135F, 0.7249F));

		PartDefinition body18 = bodycube2.addOrReplaceChild("body18", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.1125F, 5.3332F, 8.6328F, -1.0769F, 0.4703F, -1.3315F));

		PartDefinition TorsoBase_r10 = body18.addOrReplaceChild("TorsoBase_r10", CubeListBuilder.create().texOffs(752, 0).addBox(-3.0F, -2.5F, -4.0F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6797F, 2.274F, 1.5314F, 0.2559F, -0.056F, -0.8362F));

		PartDefinition TorsoTop_r11 = body18.addOrReplaceChild("TorsoTop_r11", CubeListBuilder.create().texOffs(752, 0).addBox(-8.8585F, -2.3037F, -4.0213F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1324F, -0.1259F, -2.4979F));

		PartDefinition TorsoTop_r12 = body18.addOrReplaceChild("TorsoTop_r12", CubeListBuilder.create().texOffs(752, 0).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r6 = body18.addOrReplaceChild("Head_r6", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.6455F, 0.4072F, -0.0777F));

		PartDefinition body19 = bodycube2.addOrReplaceChild("body19", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3273F, 6.75F, 8.2967F, -1.1037F, -1.3086F, 1.7832F));

		PartDefinition Leg_r9 = body19.addOrReplaceChild("Leg_r9", CubeListBuilder.create().texOffs(752, 0).addBox(-1.5F, -4.75F, 0.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4423F, 0.867F, 2.4473F, 0.3488F, 0.0149F, -0.041F));

		PartDefinition Leg_r10 = body19.addOrReplaceChild("Leg_r10", CubeListBuilder.create().texOffs(752, 0).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.218F, -0.0094F, -0.0426F));

		PartDefinition Arm_r12 = body19.addOrReplaceChild("Arm_r12", CubeListBuilder.create().texOffs(752, 0).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r7 = body19.addOrReplaceChild("Head_r7", CubeListBuilder.create().texOffs(752, 0).addBox(-7.9576F, -5.5095F, -3.4703F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0681F, -13.8684F, -2.7962F, 0.1564F, 0.2635F, -0.4592F));

		PartDefinition TorsoTop_r13 = body19.addOrReplaceChild("TorsoTop_r13", CubeListBuilder.create().texOffs(752, 0).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r11 = body19.addOrReplaceChild("TorsoBase_r11", CubeListBuilder.create().texOffs(752, 0).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body20 = bodycube2.addOrReplaceChild("body20", CubeListBuilder.create(), PartPose.offsetAndRotation(8.662F, 8.5285F, -7.4026F, 0.0F, 0.0F, -3.1416F));

		PartDefinition TorsoBase_r12 = body20.addOrReplaceChild("TorsoBase_r12", CubeListBuilder.create().texOffs(752, 0).addBox(-5.6588F, -1.1658F, -4.3882F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6797F, 0.274F, 1.5314F, 0.228F, 0.1298F, -1.5559F));

		PartDefinition TorsoTop_r14 = body20.addOrReplaceChild("TorsoTop_r14", CubeListBuilder.create().texOffs(752, 0).addBox(-8.8585F, -2.3037F, -4.0213F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1368F, -0.3406F, -2.4406F));

		PartDefinition TorsoTop_r15 = body20.addOrReplaceChild("TorsoTop_r15", CubeListBuilder.create().texOffs(752, 0).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r8 = body20.addOrReplaceChild("Head_r8", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -2.3286F, 2.3866F, 0.4273F, 0.4072F, -0.0777F));

		PartDefinition body21 = bodycube2.addOrReplaceChild("body21", CubeListBuilder.create(), PartPose.offsetAndRotation(11.0F, 0.5793F, 0.6424F, 2.6337F, -0.2875F, -1.6197F));

		PartDefinition Arm_r13 = body21.addOrReplaceChild("Arm_r13", CubeListBuilder.create().texOffs(752, 0).addBox(-1.081F, -2.3302F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, -0.9938F, 2.204F, 1.6609F, -0.5587F, -1.5066F));

		PartDefinition TorsoBase_r13 = body21.addOrReplaceChild("TorsoBase_r13", CubeListBuilder.create().texOffs(752, 0).addBox(-3.5F, -2.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, -2.2954F, 0.4741F, 0.461F, -0.0476F));

		PartDefinition TorsoTop_r16 = body21.addOrReplaceChild("TorsoTop_r16", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r9 = body21.addOrReplaceChild("Head_r9", CubeListBuilder.create().texOffs(752, 0).addBox(-4.5F, -4.75F, -4.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, 7.4599F, 1.2101F, -0.0972F, 0.2852F));

		PartDefinition body22 = bodycube2.addOrReplaceChild("body22", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.8448F, 11.9794F, 0.14F, 0.3999F, 0.1796F, -0.3999F));

		PartDefinition Leg_r11 = body22.addOrReplaceChild("Leg_r11", CubeListBuilder.create().texOffs(752, 0).addBox(-0.336F, -1.8936F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8845F, -3.5592F, -4.5018F, -1.6261F, 0.9235F, 0.0354F));

		PartDefinition TorsoBase_r14 = body22.addOrReplaceChild("TorsoBase_r14", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -4.0F, -2.75F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8042F, -0.1988F, -4.3066F, -0.4485F, 0.4285F, 0.1972F));

		PartDefinition Arm_r14 = body22.addOrReplaceChild("Arm_r14", CubeListBuilder.create().texOffs(752, 0).addBox(-1.081F, -1.1697F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, 0.9938F, 2.204F, 2.3868F, 0.3569F, 1.7879F));

		PartDefinition Arm_r15 = body22.addOrReplaceChild("Arm_r15", CubeListBuilder.create().texOffs(752, 0).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7504F, -0.4173F, 4.1598F, -0.8274F, 0.6507F, 0.0884F));

		PartDefinition TorsoBottom_r2 = body22.addOrReplaceChild("TorsoBottom_r2", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition body23 = bodycube2.addOrReplaceChild("body23", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.3942F, 1.9735F, -8.9049F, 1.5645F, 1.2653F, 3.092F));

		PartDefinition Leg_r12 = body23.addOrReplaceChild("Leg_r12", CubeListBuilder.create().texOffs(752, 0).addBox(-1.6379F, -0.8419F, -1.5864F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4096F, -3.5211F, 3.0704F, 0.2978F, -0.1848F, 0.5394F));

		PartDefinition Leg_r13 = body23.addOrReplaceChild("Leg_r13", CubeListBuilder.create().texOffs(752, 0).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.211F, 0.056F, 0.2559F));

		PartDefinition Arm_r16 = body23.addOrReplaceChild("Arm_r16", CubeListBuilder.create().texOffs(752, 0).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r10 = body23.addOrReplaceChild("Head_r10", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.167F, -16.9397F, -2.5094F, -1.8953F, -1.1912F, 2.0859F));

		PartDefinition TorsoTop_r17 = body23.addOrReplaceChild("TorsoTop_r17", CubeListBuilder.create().texOffs(752, 0).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r15 = body23.addOrReplaceChild("TorsoBase_r15", CubeListBuilder.create().texOffs(752, 0).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body24 = bodycube2.addOrReplaceChild("body24", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.0F, 7.0F, -3.0F, 1.0971F, 0.9275F, 0.9855F));

		PartDefinition Infected_body_r7 = body24.addOrReplaceChild("Infected_body_r7", CubeListBuilder.create().texOffs(752, 0).addBox(-3.0F, -1.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -11.0F, 0.0F, 0.9163F, 0.0F, 1.0472F));

		PartDefinition Infected_body_r8 = body24.addOrReplaceChild("Infected_body_r8", CubeListBuilder.create().texOffs(752, 0).addBox(-1.0F, 0.0F, -2.0F, 3.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -11.0F, 0.0F, 1.9248F, -0.1639F, -0.0602F));

		PartDefinition Infected_body_r9 = body24.addOrReplaceChild("Infected_body_r9", CubeListBuilder.create().texOffs(752, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.4995F, -0.6925F, 0.8636F));

		PartDefinition Infected_body_r10 = body24.addOrReplaceChild("Infected_body_r10", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.0F, 0.0F, -0.7418F, 0.0F, -0.3054F));

		PartDefinition Infected_body_r11 = body24.addOrReplaceChild("Infected_body_r11", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, 4.0F, -2.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.0F, 0.0F, -0.1309F, 0.0F, 0.0873F));

		PartDefinition Infected_body_r12 = body24.addOrReplaceChild("Infected_body_r12", CubeListBuilder.create().texOffs(752, 0).addBox(-3.5F, -7.0F, -2.0F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.303F, 0.0393F, -0.1249F));

		return LayerDefinition.create(meshdefinition, 1024, 1024);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float mawOpening = opening * 0.02f;
		float brainOpp = brainOp * 0.05f;
		if (true){
			if (opening < 40){
				opening++;
			}
		}else {
			if (opening > 0){
				opening--;
			}
		}
		if (true){
			if (brainOp < 40){
				brainOp++;
			}
		}else {
			if (brainOp > 0){
				brainOp--;
			}
		}
		animateTentacleY(LeftHinge,-mawOpening);
		animateTentacleY(LeftJaw2,-mawOpening);
		animateTentacleY(RightHinge,mawOpening);
		animateTentacleY(RightJaw2,mawOpening);

		animateTentacleY(LeftJaw,-brainOpp);
		animateTentacleY(RightJaw,brainOpp);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}