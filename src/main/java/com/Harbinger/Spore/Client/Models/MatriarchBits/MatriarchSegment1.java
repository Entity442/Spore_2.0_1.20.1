package com.Harbinger.Spore.Client.Models.MatriarchBits;// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
import com.Harbinger.Spore.Client.Models.TentacledModel;
import com.Harbinger.Spore.Core.Ssounds;
import com.Harbinger.Spore.Sentities.Matriarch.Matriarch;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class MatriarchSegment1<T extends Matriarch> extends EntityModel<T> implements TentacledModel ,MatriarchAnimationCommand{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public final ModelPart body;
	private final ModelPart frontJaw;
	private final ModelPart LeftJaw;
	private final ModelPart Tumor8;
	private final ModelPart Tumor9;
	private final ModelPart Tumor10;
	private final ModelPart Brain15;
	private final ModelPart Brain39;
	private final ModelPart Brain40;
	private final ModelPart Brain41;
	private final ModelPart Brain42;
	private final ModelPart Brain43;
	private final ModelPart Brain16;
	private final ModelPart Brain28;
	private final ModelPart Brain29;
	private final ModelPart Tumor19;
	private final ModelPart RightJaw;
	private final ModelPart body1;
	private final ModelPart Tumor11;
	private final ModelPart Tumor12;
	private final ModelPart Tumor13;
	private final ModelPart Brain30;
	private final ModelPart Brain31;
	private final ModelPart Brain32;
	private final ModelPart Brain33;
	private final ModelPart Brain34;
	private final ModelPart Brain35;
	private final ModelPart Brain36;
	private final ModelPart Brain37;
	private final ModelPart Brain38;
	private final ModelPart Tumor20;
	private final ModelPart backJaw;
	private final ModelPart LeftHinge;
	private final ModelPart LeftJaw2;
	private final ModelPart rib4;
	private final ModelPart rib5;
	private final ModelPart rib6;
	private final ModelPart rib7;
	private final ModelPart body3;
	private final ModelPart Tumor16;
	private final ModelPart Tumor17;
	private final ModelPart body2;
	private final ModelPart RightHinge;
	private final ModelPart RightJaw2;
	private final ModelPart rib;
	private final ModelPart rib2;
	private final ModelPart rib3;
	private final ModelPart body4;
	private final ModelPart body5;
	private final ModelPart body6;
	private final ModelPart Tumor14;
	private final ModelPart Tumor15;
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
	private final ModelPart Tumor18;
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
	private final ModelPart rightOldCooling;
	private final ModelPart RightHinge2;
	private final ModelPart RightMiddleHinge;
	private final ModelPart RightTopHinge;
	private final ModelPart leftOldCooling;
	private final ModelPart LeftHinge2;
	private final ModelPart LeftMiddleHinge;
	private final ModelPart LeftTopHinge;
	int opening = 0;
	int brainOp = 0;
	boolean brainOpen;
	boolean backOpen;
	public MatriarchSegment1() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.body = root.getChild("body");
		this.frontJaw = this.body.getChild("frontJaw");
		this.LeftJaw = this.frontJaw.getChild("LeftJaw");
		this.Tumor8 = this.LeftJaw.getChild("Tumor8");
		this.Tumor9 = this.LeftJaw.getChild("Tumor9");
		this.Tumor10 = this.LeftJaw.getChild("Tumor10");
		this.Brain15 = this.LeftJaw.getChild("Brain15");
		this.Brain39 = this.LeftJaw.getChild("Brain39");
		this.Brain40 = this.LeftJaw.getChild("Brain40");
		this.Brain41 = this.LeftJaw.getChild("Brain41");
		this.Brain42 = this.LeftJaw.getChild("Brain42");
		this.Brain43 = this.LeftJaw.getChild("Brain43");
		this.Brain16 = this.LeftJaw.getChild("Brain16");
		this.Brain28 = this.LeftJaw.getChild("Brain28");
		this.Brain29 = this.LeftJaw.getChild("Brain29");
		this.Tumor19 = this.LeftJaw.getChild("Tumor19");
		this.RightJaw = this.frontJaw.getChild("RightJaw");
		this.body1 = this.RightJaw.getChild("body1");
		this.Tumor11 = this.RightJaw.getChild("Tumor11");
		this.Tumor12 = this.RightJaw.getChild("Tumor12");
		this.Tumor13 = this.RightJaw.getChild("Tumor13");
		this.Brain30 = this.RightJaw.getChild("Brain30");
		this.Brain31 = this.RightJaw.getChild("Brain31");
		this.Brain32 = this.RightJaw.getChild("Brain32");
		this.Brain33 = this.RightJaw.getChild("Brain33");
		this.Brain34 = this.RightJaw.getChild("Brain34");
		this.Brain35 = this.RightJaw.getChild("Brain35");
		this.Brain36 = this.RightJaw.getChild("Brain36");
		this.Brain37 = this.RightJaw.getChild("Brain37");
		this.Brain38 = this.RightJaw.getChild("Brain38");
		this.Tumor20 = this.RightJaw.getChild("Tumor20");
		this.backJaw = this.body.getChild("backJaw");
		this.LeftHinge = this.backJaw.getChild("LeftHinge");
		this.LeftJaw2 = this.LeftHinge.getChild("LeftJaw2");
		this.rib4 = this.LeftJaw2.getChild("rib4");
		this.rib5 = this.LeftJaw2.getChild("rib5");
		this.rib6 = this.LeftJaw2.getChild("rib6");
		this.rib7 = this.LeftJaw2.getChild("rib7");
		this.body3 = this.LeftJaw2.getChild("body3");
		this.Tumor16 = this.LeftHinge.getChild("Tumor16");
		this.Tumor17 = this.LeftHinge.getChild("Tumor17");
		this.body2 = this.LeftHinge.getChild("body2");
		this.RightHinge = this.backJaw.getChild("RightHinge");
		this.RightJaw2 = this.RightHinge.getChild("RightJaw2");
		this.rib = this.RightJaw2.getChild("rib");
		this.rib2 = this.RightJaw2.getChild("rib2");
		this.rib3 = this.RightJaw2.getChild("rib3");
		this.body4 = this.RightJaw2.getChild("body4");
		this.body5 = this.RightJaw2.getChild("body5");
		this.body6 = this.RightJaw2.getChild("body6");
		this.Tumor14 = this.RightHinge.getChild("Tumor14");
		this.Tumor15 = this.RightHinge.getChild("Tumor15");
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
		this.Tumor18 = this.Tumors.getChild("Tumor18");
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
		this.rightOldCooling = this.body.getChild("rightOldCooling");
		this.RightHinge2 = this.rightOldCooling.getChild("RightHinge2");
		this.RightMiddleHinge = this.RightHinge2.getChild("RightMiddleHinge");
		this.RightTopHinge = this.RightMiddleHinge.getChild("RightTopHinge");
		this.leftOldCooling = this.body.getChild("leftOldCooling");
		this.LeftHinge2 = this.leftOldCooling.getChild("LeftHinge2");
		this.LeftMiddleHinge = this.LeftHinge2.getChild("LeftMiddleHinge");
		this.LeftTopHinge = this.LeftMiddleHinge.getChild("LeftTopHinge");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -24.0F, 0.0F, 0.0F, 3.1416F, -3.1416F));

		PartDefinition cube_r1 = body.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(828, 107).addBox(-4.0F, -19.0F, 6.0F, 26.0F, 25.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-70.0F, -21.0F, -40.0F, -0.424F, 0.802F, -0.4373F));

		PartDefinition meaty_biomass_r1 = body.addOrReplaceChild("meaty_biomass_r1", CubeListBuilder.create().texOffs(825, 114).addBox(-7.5F, -12.5F, -10.0F, 15.0F, 25.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(55.4862F, -29.3918F, 34.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition meaty_biomass_r2 = body.addOrReplaceChild("meaty_biomass_r2", CubeListBuilder.create().texOffs(824, 113).addBox(-11.5F, -12.5F, -10.5F, 23.0F, 25.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(59.4457F, 23.242F, 34.5F, 0.0F, 0.0F, -2.6616F));

		PartDefinition meaty_biomass_r3 = body.addOrReplaceChild("meaty_biomass_r3", CubeListBuilder.create().texOffs(824, 113).addBox(-11.5F, -12.5F, -10.5F, 23.0F, 25.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-55.3418F, 20.9128F, 31.5544F, 0.2618F, 0.0F, -2.6616F));

		PartDefinition meaty_biomass_r4 = body.addOrReplaceChild("meaty_biomass_r4", CubeListBuilder.create().texOffs(824, 113).addBox(-11.5F, -16.5F, -10.5F, 23.0F, 33.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-54.8958F, -19.944F, 31.8132F, 0.2618F, 0.0F, -2.6616F));

		PartDefinition core_biomass_r1 = body.addOrReplaceChild("core_biomass_r1", CubeListBuilder.create().texOffs(0, 160).addBox(-32.0F, -48.0F, -32.0F, 64.0F, 96.0F, 64.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-45.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition core_biomass_r2 = body.addOrReplaceChild("core_biomass_r2", CubeListBuilder.create().texOffs(0, 0).addBox(-32.0F, -48.0F, -32.0F, 64.0F, 96.0F, 64.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(45.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition frontJaw = body.addOrReplaceChild("frontJaw", CubeListBuilder.create(), PartPose.offset(-1.5F, -5.0F, -34.0F));

		PartDefinition LeftJaw = frontJaw.addOrReplaceChild("LeftJaw", CubeListBuilder.create().texOffs(384, 462).addBox(-38.6516F, -38.0F, -16.7702F, 39.0F, 85.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(44.5F, 0.0F, -9.0F, 0.0596F, -0.3888F, -0.1414F));

		PartDefinition cube_r2 = LeftJaw.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -4.0F, -1.0F, 0.0F, 43.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-21.6516F, 2.0F, 0.2298F, 0.0F, 0.0F, -0.3054F));

		PartDefinition cube_r3 = LeftJaw.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -4.0F, -1.0F, 0.0F, 43.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-26.6516F, -5.0F, 0.2298F, 0.0F, 0.0F, -0.5672F));

		PartDefinition cube_r4 = LeftJaw.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -4.0F, -1.0F, 0.0F, 43.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.6516F, -17.0F, 0.2298F, 0.0F, 0.0F, -0.3054F));

		PartDefinition cube_r5 = LeftJaw.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -4.0F, -1.0F, 0.0F, 43.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.6516F, -18.0F, 0.2298F, 0.0F, 0.0F, 0.1309F));

		PartDefinition cube_r6 = LeftJaw.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -4.0F, -1.0F, 0.0F, 43.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.6516F, -25.0F, 0.2298F, 0.0F, 0.0F, 0.2182F));

		PartDefinition cube_r7 = LeftJaw.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -4.0F, -1.0F, 0.0F, 43.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.6516F, 3.0F, 0.2298F, 0.0F, 0.0F, 0.1745F));

		PartDefinition cube_r8 = LeftJaw.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(826, 129).addBox(-10.0F, -12.0F, -7.0F, 20.0F, 24.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-34.53F, -20.4685F, -17.6345F, -0.0161F, 0.48F, -0.1059F));

		PartDefinition cube_r9 = LeftJaw.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(826, 129).addBox(-10.0F, -12.0F, -7.0F, 20.0F, 24.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.53F, 42.5315F, -12.6345F, -0.1679F, -0.7033F, 1.7154F));

		PartDefinition cube_r10 = LeftJaw.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(826, 129).addBox(-10.0F, -12.0F, -7.0F, 20.0F, 24.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.53F, 18.5315F, -18.6345F, -0.1064F, -0.0777F, 0.7356F));

		PartDefinition cube_r11 = LeftJaw.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(826, 129).addBox(-10.0F, -12.0F, -7.0F, 20.0F, 24.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-21.53F, 3.5315F, -18.6345F, 0.1023F, 0.2607F, -1.0267F));

		PartDefinition cube_r12 = LeftJaw.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(819, 132).addBox(-15.0F, -15.5F, -5.5F, 30.0F, 31.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-31.13F, 35.1253F, -16.4728F, -0.0114F, 0.0865F, -0.1314F));

		PartDefinition cube_r13 = LeftJaw.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(819, 132).addBox(-15.0F, -15.5F, -5.5F, 30.0F, 31.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.3329F, -29.1948F, -17.2425F, 0.0097F, 0.218F, 0.0447F));

		PartDefinition cube_r14 = LeftJaw.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(819, 132).addBox(-15.0F, -15.5F, -5.5F, 30.0F, 31.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3329F, -10.1948F, -17.2425F, 0.0114F, 0.0865F, 0.1314F));

		PartDefinition rib_r1 = LeftJaw.addOrReplaceChild("rib_r1", CubeListBuilder.create().texOffs(283, 106).addBox(-16.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-38.6516F, 38.0F, -9.7702F, 0.0F, 0.0F, -0.3491F));

		PartDefinition rib_r2 = LeftJaw.addOrReplaceChild("rib_r2", CubeListBuilder.create().texOffs(284, 107).addBox(-16.0F, -1.0F, -3.0F, 19.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-54.9016F, 44.0F, -9.7702F, -0.0411F, -0.3027F, -0.1683F));

		PartDefinition rib_r3 = LeftJaw.addOrReplaceChild("rib_r3", CubeListBuilder.create().texOffs(283, 106).addBox(-20.0F, -2.0F, -4.0F, 23.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-38.6516F, 15.0F, -9.7702F, 0.0F, 0.0F, -0.0436F));

		PartDefinition rib_r4 = LeftJaw.addOrReplaceChild("rib_r4", CubeListBuilder.create().texOffs(284, 107).addBox(-16.0F, -1.0F, -3.0F, 19.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-59.6516F, 15.5F, -11.7702F, 0.0F, -0.6109F, 0.0F));

		PartDefinition rib_r5 = LeftJaw.addOrReplaceChild("rib_r5", CubeListBuilder.create().texOffs(283, 106).addBox(-16.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-38.6516F, -11.0F, -9.7702F, 0.0F, 0.0F, -0.0436F));

		PartDefinition rib_r6 = LeftJaw.addOrReplaceChild("rib_r6", CubeListBuilder.create().texOffs(284, 107).addBox(-17.0F, -1.0F, -3.0F, 20.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-55.6516F, -10.75F, -9.7702F, 0.0F, -0.3054F, 0.0F));

		PartDefinition rib_r7 = LeftJaw.addOrReplaceChild("rib_r7", CubeListBuilder.create().texOffs(284, 107).addBox(-16.0F, -1.0F, -4.0F, 19.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-54.6516F, -39.5F, -9.7702F, 0.0F, -0.3054F, 0.3054F));

		PartDefinition rib_r8 = LeftJaw.addOrReplaceChild("rib_r8", CubeListBuilder.create().texOffs(283, 106).addBox(-16.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-38.6516F, -34.0F, -9.7702F, 0.0F, 0.0F, 0.3054F));

		PartDefinition cube_r15 = LeftJaw.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(408, 462).addBox(-11.0F, -40.5F, -6.0F, 22.0F, 81.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3484F, 4.5F, 0.2298F, 0.0F, -1.0036F, 0.0F));

		PartDefinition cube_r16 = LeftJaw.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(928, 0).addBox(-19.5F, -0.5F, -5.0F, 39.0F, 19.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.1516F, -32.5F, -10.7702F, 1.1302F, 0.2225F, 3.0124F));

		PartDefinition cube_r17 = LeftJaw.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(928, 0).addBox(-19.5F, -0.5F, -5.0F, 39.0F, 19.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.1516F, 47.5F, -10.7702F, 1.1092F, -0.1554F, -0.017F));

		PartDefinition Tumor8 = LeftJaw.addOrReplaceChild("Tumor8", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.4183F, -16.5346F, -6.741F, 1.4407F, -0.0496F, -0.385F));

		PartDefinition Tumor_r1 = Tumor8.addOrReplaceChild("Tumor_r1", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.691F, -0.1042F, 9.3564F, 0.2065F, -0.2714F, 1.1548F));

		PartDefinition Tumor_r2 = Tumor8.addOrReplaceChild("Tumor_r2", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8864F, 0.152F, -5.2267F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r3 = Tumor8.addOrReplaceChild("Tumor_r3", CubeListBuilder.create().texOffs(35, 406).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.0977F, 4.5239F, 8.0648F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor9 = LeftJaw.addOrReplaceChild("Tumor9", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4183F, 5.4654F, -6.741F, 1.4407F, -0.0496F, -0.385F));

		PartDefinition Tumor_r4 = Tumor9.addOrReplaceChild("Tumor_r4", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8864F, 0.152F, -2.2267F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r5 = Tumor9.addOrReplaceChild("Tumor_r5", CubeListBuilder.create().texOffs(35, 406).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0977F, 3.5239F, 4.0648F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor10 = LeftJaw.addOrReplaceChild("Tumor10", CubeListBuilder.create(), PartPose.offsetAndRotation(-17.4183F, 20.4654F, -6.741F, 1.4644F, -0.2116F, 0.7299F));

		PartDefinition Tumor_r6 = Tumor10.addOrReplaceChild("Tumor_r6", CubeListBuilder.create().texOffs(35, 406).addBox(-4.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9023F, -3.4761F, -2.9352F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor_r7 = Tumor10.addOrReplaceChild("Tumor_r7", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.691F, -0.1042F, 9.3564F, 0.2065F, -0.2714F, 1.1548F));

		PartDefinition Tumor_r8 = Tumor10.addOrReplaceChild("Tumor_r8", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.691F, -1.1042F, 1.3564F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r9 = Tumor10.addOrReplaceChild("Tumor_r9", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-27.8864F, 2.152F, 13.7733F, -0.0091F, -0.333F, 0.467F));

		PartDefinition Tumor_r10 = Tumor10.addOrReplaceChild("Tumor_r10", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8864F, 0.152F, -5.2267F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r11 = Tumor10.addOrReplaceChild("Tumor_r11", CubeListBuilder.create().texOffs(35, 406).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0977F, 3.5239F, 4.0648F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Brain15 = LeftJaw.addOrReplaceChild("Brain15", CubeListBuilder.create(), PartPose.offsetAndRotation(-17.849F, 17.1412F, -7.3342F, -1.5863F, -0.1525F, -0.2679F));

		PartDefinition Center_r1 = Brain15.addOrReplaceChild("Center_r1", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain39 = LeftJaw.addOrReplaceChild("Brain39", CubeListBuilder.create().texOffs(720, 406).addBox(-3.5F, -2.5F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-4.1114F, 0.7734F, 10.6658F, -1.2346F, -0.8338F, -0.0441F));

		PartDefinition Brain40 = LeftJaw.addOrReplaceChild("Brain40", CubeListBuilder.create().texOffs(720, 406).addBox(-3.5F, -2.5F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-4.1114F, -15.2266F, 7.6658F, -1.0414F, 0.156F, -1.8702F));

		PartDefinition Brain41 = LeftJaw.addOrReplaceChild("Brain41", CubeListBuilder.create().texOffs(720, 406).addBox(-3.5F, -2.5F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-2.1114F, -30.2266F, 8.6658F, -1.8442F, -0.7305F, -0.225F));

		PartDefinition Brain42 = LeftJaw.addOrReplaceChild("Brain42", CubeListBuilder.create().texOffs(720, 406).addBox(-3.5F, -2.5F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-2.1114F, 31.7734F, 11.6658F, -0.5789F, -1.2326F, -0.8994F));

		PartDefinition Brain43 = LeftJaw.addOrReplaceChild("Brain43", CubeListBuilder.create().texOffs(720, 406).addBox(-3.5F, -2.5F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-5.1114F, 22.7734F, 5.6658F, -1.9711F, -0.7992F, 0.4967F));

		PartDefinition Brain16 = LeftJaw.addOrReplaceChild("Brain16", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.849F, -10.8588F, -7.3342F, -1.7171F, 0.0657F, -0.2712F));

		PartDefinition Center_r2 = Brain16.addOrReplaceChild("Center_r2", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain28 = LeftJaw.addOrReplaceChild("Brain28", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.849F, -0.8588F, -7.3342F, -1.4703F, -0.3121F, -0.6326F));

		PartDefinition Center_r3 = Brain28.addOrReplaceChild("Center_r3", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain29 = LeftJaw.addOrReplaceChild("Brain29", CubeListBuilder.create(), PartPose.offsetAndRotation(-17.849F, -21.8588F, -7.3342F, -1.2839F, 0.0568F, -0.2058F));

		PartDefinition Center_r4 = Brain29.addOrReplaceChild("Center_r4", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Tumor19 = LeftJaw.addOrReplaceChild("Tumor19", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.4183F, 20.4654F, 3.259F, 0.5475F, -0.413F, 1.4167F));

		PartDefinition Tumor_r12 = Tumor19.addOrReplaceChild("Tumor_r12", CubeListBuilder.create().texOffs(35, 406).addBox(-4.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.9023F, -3.4761F, -6.9352F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor_r13 = Tumor19.addOrReplaceChild("Tumor_r13", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-24.309F, 2.8958F, 13.3564F, 0.2065F, -0.2714F, 1.1548F));

		PartDefinition Tumor_r14 = Tumor19.addOrReplaceChild("Tumor_r14", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.309F, -1.1042F, 1.3564F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r15 = Tumor19.addOrReplaceChild("Tumor_r15", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-37.8864F, 2.152F, 18.7733F, -0.0091F, -0.333F, 0.467F));

		PartDefinition Tumor_r16 = Tumor19.addOrReplaceChild("Tumor_r16", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8864F, 0.152F, -5.2267F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r17 = Tumor19.addOrReplaceChild("Tumor_r17", CubeListBuilder.create().texOffs(35, 406).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0977F, 5.5239F, 4.0648F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition RightJaw = frontJaw.addOrReplaceChild("RightJaw", CubeListBuilder.create().texOffs(170, 464).addBox(0.9749F, -38.0F, -17.9209F, 42.0F, 85.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-44.5F, 0.0F, -5.0F, 0.0596F, 0.3888F, 0.1414F));

		PartDefinition cube_r18 = RightJaw.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -4.0F, -1.0F, 0.0F, 43.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9749F, 2.0F, 0.0791F, 0.0F, 0.0F, -0.3054F));

		PartDefinition cube_r19 = RightJaw.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -4.0F, -1.0F, 0.0F, 43.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.9749F, -5.0F, 0.0791F, 0.0F, 0.0F, -0.5672F));

		PartDefinition cube_r20 = RightJaw.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -4.0F, -1.0F, 0.0F, 43.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.9749F, -17.0F, 0.0791F, 0.0F, 0.0F, -0.3054F));

		PartDefinition cube_r21 = RightJaw.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -4.0F, -1.0F, 0.0F, 43.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.9749F, -18.0F, 0.0791F, 0.0F, 0.0F, 0.1309F));

		PartDefinition cube_r22 = RightJaw.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -4.0F, -1.0F, 0.0F, 43.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.9749F, -25.0F, 0.0791F, 0.0F, 0.0F, 0.2182F));

		PartDefinition cube_r23 = RightJaw.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -4.0F, -1.0F, 0.0F, 43.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.9749F, 3.0F, 0.0791F, 0.0F, 0.0F, 0.1745F));

		PartDefinition cube_r24 = RightJaw.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(831, 110).addBox(-4.0F, -13.0F, 6.0F, 19.0F, 19.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.9749F, 24.0F, -28.9209F, -0.1092F, -0.3152F, 2.681F));

		PartDefinition cube_r25 = RightJaw.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(831, 110).addBox(-4.0F, -13.0F, 6.0F, 19.0F, 19.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.9749F, -27.0F, -25.9209F, 0.2902F, -0.1261F, -0.8503F));

		PartDefinition cube_r26 = RightJaw.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(828, 107).addBox(-13.0F, -12.5F, -6.5F, 26.0F, 25.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(33.3336F, -5.6946F, -16.025F, 0.0448F, -0.0899F, 0.1191F));

		PartDefinition cube_r27 = RightJaw.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(831, 110).addBox(-4.0F, -13.0F, 6.0F, 19.0F, 19.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.9749F, -27.0F, -25.9209F, 0.0F, 0.3491F, 0.0F));

		PartDefinition cube_r28 = RightJaw.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(831, 110).addBox(-9.5F, -9.5F, -5.0F, 19.0F, 19.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.9054F, 45.5F, -7.4654F, 2.3279F, -0.2808F, -0.257F));

		PartDefinition cube_r29 = RightJaw.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(831, 110).addBox(-9.5F, -9.5F, -5.0F, 19.0F, 19.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(37.9054F, 30.5F, -19.4654F, 0.2546F, -0.4114F, -0.577F));

		PartDefinition cube_r30 = RightJaw.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(831, 110).addBox(-4.0F, -13.0F, 6.0F, 19.0F, 19.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.9749F, 24.0F, -28.9209F, 0.0F, 0.3491F, 0.0F));

		PartDefinition rib_r9 = RightJaw.addOrReplaceChild("rib_r9", CubeListBuilder.create().texOffs(284, 106).addBox(-3.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(42.9749F, 27.0F, -12.9209F, 0.0F, 0.0F, -0.0873F));

		PartDefinition rib_r10 = RightJaw.addOrReplaceChild("rib_r10", CubeListBuilder.create().texOffs(286, 108).addBox(-3.0F, -1.0F, -2.0F, 19.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(59.9749F, 25.25F, -13.9209F, 0.0443F, 0.482F, -0.2353F));

		PartDefinition rib_r11 = RightJaw.addOrReplaceChild("rib_r11", CubeListBuilder.create().texOffs(284, 106).addBox(-3.0F, -2.0F, -4.0F, 23.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(42.9749F, 2.0F, -12.9209F, 0.0F, 0.0F, 0.0436F));

		PartDefinition rib_r12 = RightJaw.addOrReplaceChild("rib_r12", CubeListBuilder.create().texOffs(285, 107).addBox(-3.0F, -1.0F, -3.0F, 19.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(63.9749F, 2.25F, -12.9209F, 0.0F, 0.3054F, 0.0F));

		PartDefinition rib_r13 = RightJaw.addOrReplaceChild("rib_r13", CubeListBuilder.create().texOffs(284, 106).addBox(-3.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(42.9749F, -22.0F, -12.9209F, 0.0F, 0.0F, 0.0436F));

		PartDefinition rib_r14 = RightJaw.addOrReplaceChild("rib_r14", CubeListBuilder.create().texOffs(285, 107).addBox(-3.0F, -1.0F, -3.0F, 20.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(59.9749F, -21.5F, -13.4209F, 0.0F, 0.3491F, 0.0F));

		PartDefinition cube_r31 = RightJaw.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(210, 466).addBox(-11.0F, -40.5F, -6.0F, 22.0F, 81.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9749F, 4.5F, 0.0791F, 0.0F, 1.0908F, 0.0F));

		PartDefinition cube_r32 = RightJaw.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(920, 30).addBox(-21.0F, -0.5F, -5.0F, 42.0F, 19.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.9749F, -32.5F, -11.9209F, 1.2163F, -0.2298F, -3.0102F));

		PartDefinition cube_r33 = RightJaw.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(920, 30).addBox(-21.0F, -0.5F, -5.0F, 42.0F, 19.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.9749F, 47.5F, -11.9209F, 1.1092F, 0.1554F, 0.017F));

		PartDefinition body1 = RightJaw.addOrReplaceChild("body1", CubeListBuilder.create(), PartPose.offsetAndRotation(6.7849F, -16.6555F, -16.0471F, -1.8788F, -0.2011F, -1.1429F));

		PartDefinition Leg_r1 = body1.addOrReplaceChild("Leg_r1", CubeListBuilder.create().texOffs(770, 41).addBox(-1.1032F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1597F, 0.7638F, 0.5852F));

		PartDefinition Arm_r1 = body1.addOrReplaceChild("Arm_r1", CubeListBuilder.create().texOffs(770, 41).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2366F, -5.5182F, 2.8999F, 0.0232F, 0.8265F, 0.2967F));

		PartDefinition Arm_r2 = body1.addOrReplaceChild("Arm_r2", CubeListBuilder.create().texOffs(770, 41).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, 0.0163F, -0.2642F, 0.2753F));

		PartDefinition TorsoBase_r1 = body1.addOrReplaceChild("TorsoBase_r1", CubeListBuilder.create().texOffs(770, 41).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.724F, 0.1286F, 0.4614F, 0.5318F));

		PartDefinition TorsoTop_r1 = body1.addOrReplaceChild("TorsoTop_r1", CubeListBuilder.create().texOffs(770, 41).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(770, 41).addBox(-14.0F, -5.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r1 = body1.addOrReplaceChild("Jaw_r1", CubeListBuilder.create().texOffs(770, 41).addBox(-0.752F, -4.9611F, -4.1134F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.1819F, -2.6742F, 8.0896F, 0.1692F, 0.2135F, 0.7249F));

		PartDefinition Tumor11 = RightJaw.addOrReplaceChild("Tumor11", CubeListBuilder.create(), PartPose.offsetAndRotation(32.2082F, -8.5346F, -5.8917F, 1.4462F, 0.0621F, 0.4369F));

		PartDefinition Tumor_r18 = Tumor11.addOrReplaceChild("Tumor_r18", CubeListBuilder.create().texOffs(35, 406).addBox(-4.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.9023F, -4.4761F, -7.9352F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor_r19 = Tumor11.addOrReplaceChild("Tumor_r19", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.691F, -0.1042F, 9.3564F, 0.2065F, -0.2714F, 1.1548F));

		PartDefinition Tumor_r20 = Tumor11.addOrReplaceChild("Tumor_r20", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.691F, -1.1042F, 1.3564F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r21 = Tumor11.addOrReplaceChild("Tumor_r21", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8864F, 0.152F, -5.2267F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r22 = Tumor11.addOrReplaceChild("Tumor_r22", CubeListBuilder.create().texOffs(35, 406).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.0977F, 4.5239F, 8.0648F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor12 = RightJaw.addOrReplaceChild("Tumor12", CubeListBuilder.create(), PartPose.offsetAndRotation(19.2082F, 20.4654F, -5.8917F, 1.5488F, -0.1374F, -1.4339F));

		PartDefinition Tumor_r23 = Tumor12.addOrReplaceChild("Tumor_r23", CubeListBuilder.create().texOffs(35, 406).addBox(-4.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.9023F, -4.4761F, -7.9352F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor_r24 = Tumor12.addOrReplaceChild("Tumor_r24", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.691F, -0.1042F, 6.3564F, 0.2306F, -0.5271F, 1.0933F));

		PartDefinition Tumor_r25 = Tumor12.addOrReplaceChild("Tumor_r25", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.309F, 0.8958F, 3.3564F, 0.1994F, 0.0706F, 1.2251F));

		PartDefinition Tumor_r26 = Tumor12.addOrReplaceChild("Tumor_r26", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.691F, -0.1042F, 9.3564F, 0.2065F, -0.2714F, 1.1548F));

		PartDefinition Tumor_r27 = Tumor12.addOrReplaceChild("Tumor_r27", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.691F, -1.1042F, 1.3564F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r28 = Tumor12.addOrReplaceChild("Tumor_r28", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8864F, 0.152F, -5.2267F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor13 = RightJaw.addOrReplaceChild("Tumor13", CubeListBuilder.create(), PartPose.offsetAndRotation(12.2082F, -7.5346F, -5.8917F, 1.7024F, -0.0453F, -2.8347F));

		PartDefinition Tumor_r29 = Tumor13.addOrReplaceChild("Tumor_r29", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1136F, -3.848F, -17.2267F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r30 = Tumor13.addOrReplaceChild("Tumor_r30", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8864F, 0.152F, -5.2267F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r31 = Tumor13.addOrReplaceChild("Tumor_r31", CubeListBuilder.create().texOffs(35, 406).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.0977F, 4.5239F, 8.0648F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Brain30 = RightJaw.addOrReplaceChild("Brain30", CubeListBuilder.create(), PartPose.offsetAndRotation(12.7775F, -0.8588F, -6.4849F, -1.2958F, -0.3121F, -0.6326F));

		PartDefinition Center_r5 = Brain30.addOrReplaceChild("Center_r5", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain31 = RightJaw.addOrReplaceChild("Brain31", CubeListBuilder.create(), PartPose.offsetAndRotation(18.7775F, 22.1412F, -7.4849F, -1.5342F, -0.2739F, 0.281F));

		PartDefinition Center_r6 = Brain31.addOrReplaceChild("Center_r6", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain32 = RightJaw.addOrReplaceChild("Brain32", CubeListBuilder.create(), PartPose.offsetAndRotation(13.7775F, -10.8588F, -6.4849F, -1.4248F, -0.4493F, -0.0236F));

		PartDefinition Center_r7 = Brain32.addOrReplaceChild("Center_r7", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain33 = RightJaw.addOrReplaceChild("Brain33", CubeListBuilder.create(), PartPose.offsetAndRotation(30.7775F, 27.1412F, -9.4849F, -2.0367F, 0.3393F, -0.5678F));

		PartDefinition Center_r8 = Brain33.addOrReplaceChild("Center_r8", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain34 = RightJaw.addOrReplaceChild("Brain34", CubeListBuilder.create(), PartPose.offsetAndRotation(27.7775F, -8.8588F, -6.4849F, -1.7438F, 0.4041F, -0.1622F));

		PartDefinition Center_r9 = Brain34.addOrReplaceChild("Center_r9", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain35 = RightJaw.addOrReplaceChild("Brain35", CubeListBuilder.create().texOffs(720, 406).addBox(-3.5F, -2.5F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(4.5367F, -6.7132F, 7.8799F, -2.0944F, 0.2291F, -1.1961F));

		PartDefinition Brain36 = RightJaw.addOrReplaceChild("Brain36", CubeListBuilder.create().texOffs(720, 406).addBox(-3.5F, -2.5F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(4.5367F, 10.2868F, 8.8799F, -1.2955F, 0.7926F, 0.3776F));

		PartDefinition Brain37 = RightJaw.addOrReplaceChild("Brain37", CubeListBuilder.create().texOffs(720, 406).addBox(-3.5F, -2.5F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(10.5367F, 24.2868F, 5.8799F, -2.7248F, 1.0764F, -1.281F));

		PartDefinition Brain38 = RightJaw.addOrReplaceChild("Brain38", CubeListBuilder.create().texOffs(720, 406).addBox(-3.5F, -2.5F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(14.5368F, -25.7132F, 5.8799F, -1.5708F, 0.8727F, 0.0F));

		PartDefinition Tumor20 = RightJaw.addOrReplaceChild("Tumor20", CubeListBuilder.create(), PartPose.offsetAndRotation(5.2082F, 20.4654F, 8.1083F, 0.5306F, 0.7826F, -0.9885F));

		PartDefinition Tumor_r32 = Tumor20.addOrReplaceChild("Tumor_r32", CubeListBuilder.create().texOffs(35, 406).addBox(-4.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(29.9023F, -11.4761F, 37.0648F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor_r33 = Tumor20.addOrReplaceChild("Tumor_r33", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.691F, -8.1042F, 24.3564F, 0.2306F, -0.5271F, 1.0933F));

		PartDefinition Tumor_r34 = Tumor20.addOrReplaceChild("Tumor_r34", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.309F, 0.8958F, -0.6436F, 0.1994F, 0.0706F, 1.2251F));

		PartDefinition Tumor_r35 = Tumor20.addOrReplaceChild("Tumor_r35", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.691F, -5.1042F, 14.3564F, 0.2946F, -0.8224F, 0.9921F));

		PartDefinition Tumor_r36 = Tumor20.addOrReplaceChild("Tumor_r36", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.691F, -1.1042F, 1.3564F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r37 = Tumor20.addOrReplaceChild("Tumor_r37", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.8864F, 0.152F, -10.2267F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition backJaw = body.addOrReplaceChild("backJaw", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -5.0F, 54.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition LeftHinge = backJaw.addOrReplaceChild("LeftHinge", CubeListBuilder.create().texOffs(512, 233).addBox(-23.0F, -38.0F, -1.0F, 24.0F, 85.0F, 12.0F, new CubeDeformation(0.4F)), PartPose.offsetAndRotation(42.0F, 0.0F, 11.0F, 0.0F, -1.0036F, 0.0F));

		PartDefinition cube_r34 = LeftHinge.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -4.0F, -1.0F, 0.0F, 43.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.0F, 0.0F, 19.0F, 0.0F, 0.0F, -0.0873F));

		PartDefinition cube_r35 = LeftHinge.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -30.0F, -1.0F, 0.0F, 52.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.0F, 0.0F, 19.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r36 = LeftHinge.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -30.0F, -1.0F, 0.0F, 69.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0F, 0.0F, 19.0F, 0.0F, 0.0F, 0.1309F));

		PartDefinition cube_r37 = LeftHinge.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -30.0F, -1.0F, 0.0F, 69.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0F, 0.0F, 19.0F, 0.0F, 0.0F, -0.1309F));

		PartDefinition cube_r38 = LeftHinge.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(878, 116).addBox(-3.0F, -2.0F, -5.0F, 15.0F, 21.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.0F, 19.0F, -2.0F, 0.0F, 0.2182F, 0.0F));

		PartDefinition LeftJaw2 = LeftHinge.addOrReplaceChild("LeftJaw2", CubeListBuilder.create().texOffs(500, 530).addBox(-23.0F, -38.0F, -4.0F, 23.0F, 85.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-22.0F, 0.0F, 3.0F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r39 = LeftJaw2.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(840, 125).addBox(-9.0F, -3.5F, -11.0F, 18.0F, 7.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.2096F, -28.9621F, -3.4056F, 1.7991F, 0.0308F, 1.8748F));

		PartDefinition cube_r40 = LeftJaw2.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(872, 110).addBox(-7.5F, -4.5F, -4.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-21.7149F, -8.5F, -0.4621F, 1.7012F, 0.0114F, 1.4843F));

		PartDefinition cube_r41 = LeftJaw2.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(878, 116).addBox(-7.5F, -4.5F, -4.5F, 15.0F, 15.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.7149F, 40.5F, -3.4621F, 1.2654F, 0.0F, 1.5708F));

		PartDefinition cube_r42 = LeftJaw2.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -4.0F, -1.0F, 0.0F, 43.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -10.0F, 9.0F, 0.0F, 0.0F, 0.1745F));

		PartDefinition cube_r43 = LeftJaw2.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -4.0F, -1.0F, 0.0F, 43.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0F, -17.0F, 9.0F, 0.0F, 0.0F, -0.0873F));

		PartDefinition rib4 = LeftJaw2.addOrReplaceChild("rib4", CubeListBuilder.create(), PartPose.offsetAndRotation(-21.809F, -31.4991F, 3.3043F, 0.0078F, 0.262F, -0.0409F));

		PartDefinition rib_r15 = rib4.addOrReplaceChild("rib_r15", CubeListBuilder.create().texOffs(286, 106).addBox(-13.0F, -1.0F, -3.0F, 16.0F, 7.0F, 7.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(-30.691F, -6.5009F, 5.4957F, -0.3434F, 0.4981F, -0.4535F));

		PartDefinition rib_r16 = rib4.addOrReplaceChild("rib_r16", CubeListBuilder.create().texOffs(286, 106).addBox(-13.0F, -1.0F, -3.0F, 16.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.191F, -8.0009F, -0.3043F, -0.0704F, 0.3352F, -0.1051F));

		PartDefinition rib_r17 = rib4.addOrReplaceChild("rib_r17", CubeListBuilder.create().texOffs(286, 106).addBox(-16.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-1.191F, -2.5009F, -0.3043F, 0.0F, 0.0F, 0.3054F));

		PartDefinition rib5 = LeftJaw2.addOrReplaceChild("rib5", CubeListBuilder.create(), PartPose.offsetAndRotation(-21.5288F, -8.5728F, 2.5525F, -0.0595F, 0.3413F, -0.2758F));

		PartDefinition rib_r18 = rib5.addOrReplaceChild("rib_r18", CubeListBuilder.create().texOffs(286, 106).addBox(-16.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-1.4712F, -2.4272F, 0.4475F, 0.0F, 0.0F, -0.0436F));

		PartDefinition rib_r19 = rib5.addOrReplaceChild("rib_r19", CubeListBuilder.create().texOffs(286, 106).addBox(-17.0F, -2.0F, -2.0F, 20.0F, 7.0F, 6.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(-34.2712F, -2.0272F, 5.2475F, 0.3295F, 0.7268F, 0.4754F));

		PartDefinition rib_r20 = rib5.addOrReplaceChild("rib_r20", CubeListBuilder.create().texOffs(286, 106).addBox(-17.0F, -2.0F, -2.0F, 20.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.4712F, -1.4272F, 0.4475F, 0.0F, 0.2182F, 0.0F));

		PartDefinition rib6 = LeftJaw2.addOrReplaceChild("rib6", CubeListBuilder.create(), PartPose.offsetAndRotation(-21.2557F, 16.623F, 0.6224F, -0.0604F, 0.1791F, 0.1534F));

		PartDefinition rib_r21 = rib6.addOrReplaceChild("rib_r21", CubeListBuilder.create().texOffs(286, 106).addBox(-20.0F, -2.0F, -4.0F, 23.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-1.7443F, -1.623F, 0.2776F, 0.0F, 0.0F, -0.0436F));

		PartDefinition rib_r22 = rib6.addOrReplaceChild("rib_r22", CubeListBuilder.create().texOffs(286, 106).addBox(-12.0F, -1.0F, -3.0F, 15.0F, 7.0F, 7.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(-35.7443F, 3.027F, 2.7776F, -0.1572F, 0.3614F, -0.4215F));

		PartDefinition rib_r23 = rib6.addOrReplaceChild("rib_r23", CubeListBuilder.create().texOffs(286, 106).addBox(-12.0F, -1.0F, -3.0F, 15.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-22.7443F, -1.373F, 0.2776F, -0.0396F, 0.1248F, -0.3079F));

		PartDefinition rib7 = LeftJaw2.addOrReplaceChild("rib7", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.5318F, 38.9397F, 2.5152F, 0.0F, 0.1309F, 0.0F));

		PartDefinition rib_r24 = rib7.addOrReplaceChild("rib_r24", CubeListBuilder.create().texOffs(286, 106).addBox(-16.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-2.4682F, -0.9397F, 0.4848F, 0.0F, 0.0F, -0.3491F));

		PartDefinition rib_r25 = rib7.addOrReplaceChild("rib_r25", CubeListBuilder.create().texOffs(286, 106).addBox(-11.0F, -1.0F, -3.0F, 14.0F, 6.0F, 7.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(-29.6682F, 2.4603F, 4.0847F, 0.2348F, 0.7517F, 0.3146F));

		PartDefinition rib_r26 = rib7.addOrReplaceChild("rib_r26", CubeListBuilder.create().texOffs(286, 106).addBox(-11.0F, -1.0F, -3.0F, 14.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.4682F, 5.0603F, 0.4848F, 0.0543F, 0.2616F, 0.1705F));

		PartDefinition body3 = LeftJaw2.addOrReplaceChild("body3", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.2151F, 16.3445F, -5.0471F, -1.6546F, -0.3569F, 0.6382F));

		PartDefinition Leg_r2 = body3.addOrReplaceChild("Leg_r2", CubeListBuilder.create().texOffs(770, 41).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -2.0F, 0.0F, -3.115F, 1.2391F, -2.5994F));

		PartDefinition Arm_r3 = body3.addOrReplaceChild("Arm_r3", CubeListBuilder.create().texOffs(770, 41).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7634F, -3.5182F, 13.8999F, 0.7023F, -0.9708F, 2.6879F));

		PartDefinition Arm_r4 = body3.addOrReplaceChild("Arm_r4", CubeListBuilder.create().texOffs(770, 41).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2366F, -5.5182F, 2.8999F, -0.2039F, 0.5312F, -2.8169F));

		PartDefinition Arm_r5 = body3.addOrReplaceChild("Arm_r5", CubeListBuilder.create().texOffs(770, 41).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, -0.3072F, 0.0497F, -1.4177F));

		PartDefinition TorsoBase_r2 = body3.addOrReplaceChild("TorsoBase_r2", CubeListBuilder.create().texOffs(770, 41).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.224F, 0.1534F, 0.7207F, 0.576F));

		PartDefinition TorsoTop_r2 = body3.addOrReplaceChild("TorsoTop_r2", CubeListBuilder.create().texOffs(770, 41).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r2 = body3.addOrReplaceChild("Jaw_r2", CubeListBuilder.create().texOffs(770, 41).addBox(-1.0795F, -7.709F, -3.6711F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.2967F, -0.2349F, 1.3339F));

		PartDefinition Head_r1 = body3.addOrReplaceChild("Head_r1", CubeListBuilder.create().texOffs(770, 41).addBox(-7.6287F, -6.9637F, -2.8756F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.3585F, 0.0676F, 1.1151F));

		PartDefinition Tumor16 = LeftHinge.addOrReplaceChild("Tumor16", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.0F, 26.0F, 18.0F, -1.5124F, -0.1773F, -1.9154F));

		PartDefinition Tumor_r38 = Tumor16.addOrReplaceChild("Tumor_r38", CubeListBuilder.create().texOffs(35, 406).addBox(-10.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 1.0F, -5.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition Tumor_r39 = Tumor16.addOrReplaceChild("Tumor_r39", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7887F, 5.3719F, 0.2916F, 0.2065F, 0.2714F, -1.1548F));

		PartDefinition Tumor_r40 = Tumor16.addOrReplaceChild("Tumor_r40", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7887F, 4.3719F, 4.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r41 = Tumor16.addOrReplaceChild("Tumor_r41", CubeListBuilder.create().texOffs(35, 406).addBox(-7.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7887F, 5.6281F, -2.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r42 = Tumor16.addOrReplaceChild("Tumor_r42", CubeListBuilder.create().texOffs(35, 406).addBox(-5.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 9.0F, 7.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition Tumor17 = LeftHinge.addOrReplaceChild("Tumor17", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.0F, -12.0F, 18.0F, -1.7252F, 0.1052F, 0.5688F));

		PartDefinition Tumor_r43 = Tumor17.addOrReplaceChild("Tumor_r43", CubeListBuilder.create().texOffs(35, 406).addBox(-10.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 1.0F, -5.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition Tumor_r44 = Tumor17.addOrReplaceChild("Tumor_r44", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7887F, 5.3719F, 0.2916F, 0.2065F, 0.2714F, -1.1548F));

		PartDefinition Tumor_r45 = Tumor17.addOrReplaceChild("Tumor_r45", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7887F, 4.3719F, 4.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r46 = Tumor17.addOrReplaceChild("Tumor_r46", CubeListBuilder.create().texOffs(35, 406).addBox(-7.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7887F, 5.6281F, -2.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r47 = Tumor17.addOrReplaceChild("Tumor_r47", CubeListBuilder.create().texOffs(35, 406).addBox(-5.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 9.0F, 7.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition body2 = LeftHinge.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.2151F, -14.6555F, -1.0471F, -1.6493F, -0.0868F, -0.6262F));

		PartDefinition Leg_r3 = body2.addOrReplaceChild("Leg_r3", CubeListBuilder.create().texOffs(770, 41).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1597F, 0.7638F, 0.5852F));

		PartDefinition Arm_r6 = body2.addOrReplaceChild("Arm_r6", CubeListBuilder.create().texOffs(770, 41).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2366F, -5.5182F, 2.8999F, 0.0232F, 0.8265F, 0.2967F));

		PartDefinition Arm_r7 = body2.addOrReplaceChild("Arm_r7", CubeListBuilder.create().texOffs(770, 41).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, 0.0163F, -0.2642F, 0.2753F));

		PartDefinition TorsoBase_r3 = body2.addOrReplaceChild("TorsoBase_r3", CubeListBuilder.create().texOffs(770, 41).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.724F, 0.1286F, 0.4614F, 0.5318F));

		PartDefinition TorsoTop_r3 = body2.addOrReplaceChild("TorsoTop_r3", CubeListBuilder.create().texOffs(770, 41).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(770, 41).addBox(-14.0F, -5.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r3 = body2.addOrReplaceChild("Jaw_r3", CubeListBuilder.create().texOffs(770, 41).addBox(-0.752F, -4.9611F, -4.1134F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.1819F, -2.6742F, 8.0896F, 0.1692F, 0.2135F, 0.7249F));

		PartDefinition RightHinge = backJaw.addOrReplaceChild("RightHinge", CubeListBuilder.create().texOffs(86, 542).addBox(-1.0F, -38.0F, -11.0F, 21.0F, 85.0F, 12.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-36.0F, 0.0F, 19.0F, 0.0F, 1.0036F, 0.0F));

		PartDefinition cube_r44 = RightHinge.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -30.0F, -1.0F, 0.0F, 69.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.0F, 0.0F, 9.0F, 0.0F, 0.0F, 0.1309F));

		PartDefinition cube_r45 = RightHinge.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -30.0F, -1.0F, 0.0F, 69.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.0F, 0.0F, 9.0F, 0.0F, 0.0F, -0.1309F));

		PartDefinition cube_r46 = RightHinge.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -30.0F, -1.0F, 0.0F, 52.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, 0.0F, 9.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r47 = RightHinge.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -4.0F, -1.0F, 0.0F, 43.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 9.0F, 0.0F, 0.0F, -0.0873F));

		PartDefinition cube_r48 = RightHinge.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(817, 90).addBox(-1.0F, -19.0F, -11.0F, 18.0F, 22.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, 20.0F, -11.0F, -0.2897F, -0.1635F, 2.229F));

		PartDefinition cube_r49 = RightHinge.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(830, 102).addBox(-1.0F, -19.0F, -11.0F, 18.0F, 22.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -11.0F, -0.1309F, -0.3054F, 1.5708F));

		PartDefinition cube_r50 = RightHinge.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(841, 117).addBox(-1.0F, -19.0F, -5.0F, 18.0F, 19.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -17.0F, -11.0F, 0.2618F, 0.0F, 0.0873F));

		PartDefinition cube_r51 = RightHinge.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(847, 123).addBox(-1.0F, -19.0F, -5.0F, 18.0F, 19.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -11.0F, 0.0F, 0.0F, 0.3054F));

		PartDefinition RightJaw2 = RightHinge.addOrReplaceChild("RightJaw2", CubeListBuilder.create().texOffs(512, 136).addBox(1.0F, -38.0F, -5.0F, 25.0F, 85.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.0F, 0.0F, -6.0F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r52 = RightJaw2.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -4.0F, -1.0F, 0.0F, 43.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0F, -17.0F, 7.0F, 0.0F, 0.0F, -0.0873F));

		PartDefinition cube_r53 = RightJaw2.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(487, 252).addBox(1.0F, -4.0F, -1.0F, 0.0F, 43.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.0F, -10.0F, 7.0F, 0.0F, 0.0F, 0.1745F));

		PartDefinition cube_r54 = RightJaw2.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(848, 107).addBox(-10.0F, -12.5F, -8.0F, 20.0F, 25.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -15.5F, -3.0F, 0.0F, 0.3054F, -0.0873F));

		PartDefinition cube_r55 = RightJaw2.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(848, 107).addBox(-10.0F, -11.0F, -8.0F, 20.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.9216F, 45.6056F, 1.0F, 0.0F, 0.0F, -0.0436F));

		PartDefinition cube_r56 = RightJaw2.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(848, 107).addBox(-8.0F, -22.0F, -5.0F, 20.0F, 25.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.0F, 26.0F, -6.0F, 0.0F, 0.0F, 0.1745F));

		PartDefinition rib = RightJaw2.addOrReplaceChild("rib", CubeListBuilder.create(), PartPose.offsetAndRotation(23.6884F, -20.5728F, 3.8644F, 0.0F, 0.1745F, 0.0F));

		PartDefinition rib_r27 = rib.addOrReplaceChild("rib_r27", CubeListBuilder.create().texOffs(287, 106).addBox(-3.0F, -2.0F, -3.0F, 20.0F, 7.0F, 7.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(31.3116F, -0.4272F, 13.7356F, 0.0F, -1.3526F, 0.0F));

		PartDefinition rib_r28 = rib.addOrReplaceChild("rib_r28", CubeListBuilder.create().texOffs(287, 106).addBox(-3.0F, -2.0F, -3.0F, 20.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.3116F, -0.4272F, 0.1356F, 0.0F, -0.7854F, 0.0F));

		PartDefinition rib_r29 = rib.addOrReplaceChild("rib_r29", CubeListBuilder.create().texOffs(287, 106).addBox(-3.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(2.3116F, -1.4272F, 0.1356F, 0.0F, 0.0F, 0.0436F));

		PartDefinition rib2 = RightJaw2.addOrReplaceChild("rib2", CubeListBuilder.create(), PartPose.offsetAndRotation(23.5125F, 3.9563F, 0.8128F, -0.1534F, -0.1209F, -0.329F));

		PartDefinition rib_r30 = rib2.addOrReplaceChild("rib_r30", CubeListBuilder.create().texOffs(287, 106).addBox(-3.0F, -1.0F, -3.0F, 19.0F, 7.0F, 7.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(33.7875F, 5.7937F, 9.1872F, -1.1338F, -0.9128F, 1.2167F));

		PartDefinition rib_r31 = rib2.addOrReplaceChild("rib_r31", CubeListBuilder.create().texOffs(287, 106).addBox(-3.0F, -1.0F, -3.0F, 19.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.4875F, -1.2063F, -0.8128F, -0.3408F, -0.6219F, 0.5468F));

		PartDefinition rib_r32 = rib2.addOrReplaceChild("rib_r32", CubeListBuilder.create().texOffs(287, 106).addBox(-3.0F, -2.0F, -4.0F, 23.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(2.4875F, -1.9563F, -0.8128F, 0.0F, 0.0F, 0.0436F));

		PartDefinition rib3 = RightJaw2.addOrReplaceChild("rib3", CubeListBuilder.create(), PartPose.offsetAndRotation(24.589F, 28.5529F, -1.231F, -0.1099F, -0.1874F, 0.6224F));

		PartDefinition rib_r33 = rib3.addOrReplaceChild("rib_r33", CubeListBuilder.create().texOffs(287, 106).addBox(-3.0F, -1.0F, -4.0F, 19.0F, 6.0F, 8.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(29.411F, -12.4529F, 4.931F, 0.3257F, -0.5248F, -0.7927F));

		PartDefinition rib_r34 = rib3.addOrReplaceChild("rib_r34", CubeListBuilder.create().texOffs(287, 106).addBox(-3.0F, -1.0F, -4.0F, 19.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.411F, -2.5529F, 0.631F, 0.1446F, -0.27F, -0.6305F));

		PartDefinition rib_r35 = rib3.addOrReplaceChild("rib_r35", CubeListBuilder.create().texOffs(287, 106).addBox(-3.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(1.411F, -1.5529F, -0.369F, 0.0F, 0.0F, -0.0873F));

		PartDefinition body4 = RightJaw2.addOrReplaceChild("body4", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7849F, 6.3445F, -7.0471F, 1.1998F, 0.4472F, -2.2918F));

		PartDefinition Leg_r4 = body4.addOrReplaceChild("Leg_r4", CubeListBuilder.create().texOffs(770, 41).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1597F, 0.7638F, 0.5852F));

		PartDefinition Arm_r8 = body4.addOrReplaceChild("Arm_r8", CubeListBuilder.create().texOffs(770, 41).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2366F, -5.5182F, 2.8999F, 0.0232F, 0.8265F, 0.2967F));

		PartDefinition Arm_r9 = body4.addOrReplaceChild("Arm_r9", CubeListBuilder.create().texOffs(770, 41).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, 0.0163F, -0.2642F, 0.2753F));

		PartDefinition TorsoBase_r4 = body4.addOrReplaceChild("TorsoBase_r4", CubeListBuilder.create().texOffs(770, 41).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.724F, 0.1286F, 0.4614F, 0.5318F));

		PartDefinition TorsoTop_r4 = body4.addOrReplaceChild("TorsoTop_r4", CubeListBuilder.create().texOffs(770, 41).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(770, 41).addBox(-14.0F, -5.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r4 = body4.addOrReplaceChild("Jaw_r4", CubeListBuilder.create().texOffs(770, 41).addBox(-0.752F, -4.9611F, -4.1134F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.1819F, -2.6742F, 8.0896F, 0.1692F, 0.2135F, 0.7249F));

		PartDefinition body5 = RightJaw2.addOrReplaceChild("body5", CubeListBuilder.create(), PartPose.offsetAndRotation(29.7204F, -11.3521F, 1.2243F, 1.5122F, 0.3503F, 2.3156F));

		PartDefinition Arm_r10 = body5.addOrReplaceChild("Arm_r10", CubeListBuilder.create().texOffs(770, 41).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.3732F, -8.1269F, -16.5397F, 3.123F, -0.5647F, -2.8521F));

		PartDefinition Arm_r11 = body5.addOrReplaceChild("Arm_r11", CubeListBuilder.create().texOffs(770, 41).addBox(-0.6481F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1131F, 2.4728F, 4.9257F, 0.2584F, 1.096F, 0.8454F));

		PartDefinition TorsoTop_r5 = body5.addOrReplaceChild("TorsoTop_r5", CubeListBuilder.create().texOffs(770, 41).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8033F, 2.7969F, -2.3135F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r5 = body5.addOrReplaceChild("Jaw_r5", CubeListBuilder.create().texOffs(770, 41).addBox(-0.718F, -7.7282F, -3.6711F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1967F, 2.7969F, 2.6865F, 0.7519F, 0.6848F, 0.9912F));

		PartDefinition Head_r2 = body5.addOrReplaceChild("Head_r2", CubeListBuilder.create().texOffs(770, 41).addBox(-6.6598F, -7.4785F, -3.5448F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1967F, 2.7969F, 2.6865F, 0.4483F, 1.1185F, 0.6147F));

		PartDefinition body6 = RightJaw2.addOrReplaceChild("body6", CubeListBuilder.create(), PartPose.offsetAndRotation(19.7849F, -27.6555F, -6.0471F, -1.2137F, -0.385F, -1.2964F));

		PartDefinition Leg_r5 = body6.addOrReplaceChild("Leg_r5", CubeListBuilder.create().texOffs(770, 41).addBox(-1.1032F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1597F, 0.7638F, 0.5852F));

		PartDefinition Arm_r12 = body6.addOrReplaceChild("Arm_r12", CubeListBuilder.create().texOffs(770, 41).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2365F, -5.5182F, 2.8999F, 0.0232F, 0.8265F, 0.2967F));

		PartDefinition Arm_r13 = body6.addOrReplaceChild("Arm_r13", CubeListBuilder.create().texOffs(770, 41).addBox(-0.6481F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, 0.0163F, -0.2642F, 0.2753F));

		PartDefinition TorsoBase_r5 = body6.addOrReplaceChild("TorsoBase_r5", CubeListBuilder.create().texOffs(770, 41).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.724F, 0.1286F, 0.4614F, 0.5318F));

		PartDefinition TorsoTop_r6 = body6.addOrReplaceChild("TorsoTop_r6", CubeListBuilder.create().texOffs(770, 41).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(770, 41).addBox(-14.0F, -5.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r6 = body6.addOrReplaceChild("Jaw_r6", CubeListBuilder.create().texOffs(770, 41).addBox(-0.752F, -4.9611F, -4.1134F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.1819F, -2.6742F, 8.0896F, 0.1692F, 0.2135F, 0.7249F));

		PartDefinition Tumor14 = RightHinge.addOrReplaceChild("Tumor14", CubeListBuilder.create(), PartPose.offsetAndRotation(11.0F, 26.0F, 10.0F, -1.6134F, 0.1817F, 1.3148F));

		PartDefinition Tumor_r48 = Tumor14.addOrReplaceChild("Tumor_r48", CubeListBuilder.create().texOffs(35, 406).addBox(-10.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 1.0F, -5.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition Tumor_r49 = Tumor14.addOrReplaceChild("Tumor_r49", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7887F, 5.3719F, 0.2916F, 0.2065F, 0.2714F, -1.1548F));

		PartDefinition Tumor_r50 = Tumor14.addOrReplaceChild("Tumor_r50", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7887F, 4.3719F, 4.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r51 = Tumor14.addOrReplaceChild("Tumor_r51", CubeListBuilder.create().texOffs(35, 406).addBox(-7.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7887F, 5.6281F, -2.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r52 = Tumor14.addOrReplaceChild("Tumor_r52", CubeListBuilder.create().texOffs(35, 406).addBox(-5.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 9.0F, 7.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition Tumor15 = RightHinge.addOrReplaceChild("Tumor15", CubeListBuilder.create(), PartPose.offsetAndRotation(11.0F, -11.0F, 10.0F, -1.5124F, -0.1773F, -1.9154F));

		PartDefinition Tumor_r53 = Tumor15.addOrReplaceChild("Tumor_r53", CubeListBuilder.create().texOffs(35, 406).addBox(-10.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 1.0F, -5.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition Tumor_r54 = Tumor15.addOrReplaceChild("Tumor_r54", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7887F, 5.3719F, 0.2916F, 0.2065F, 0.2714F, -1.1548F));

		PartDefinition Tumor_r55 = Tumor15.addOrReplaceChild("Tumor_r55", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7887F, 4.3719F, 4.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r56 = Tumor15.addOrReplaceChild("Tumor_r56", CubeListBuilder.create().texOffs(35, 406).addBox(-7.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7887F, 5.6281F, -2.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r57 = Tumor15.addOrReplaceChild("Tumor_r57", CubeListBuilder.create().texOffs(35, 406).addBox(-5.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 9.0F, 7.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition arch = body.addOrReplaceChild("arch", CubeListBuilder.create(), PartPose.offsetAndRotation(-80.505F, -38.5112F, 4.809F, 0.0F, -1.5708F, -1.0036F));

		PartDefinition cube_r57 = arch.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(317, 46).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.0F, 28.0F, 59.0F, 0.0F, -0.4363F, -1.2654F));

		PartDefinition cube_r58 = arch.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(317, 46).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.0F, 13.0F, 37.0F, 0.0F, -0.48F, -1.2654F));

		PartDefinition cube_r59 = arch.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(317, 46).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 29.0F, 62.0F, 0.0898F, -0.361F, -1.9911F));

		PartDefinition cube_r60 = arch.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(317, 46).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 14.0F, 37.0F, 0.0898F, -0.361F, -1.9911F));

		PartDefinition cube_r61 = arch.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(317, 46).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 6.0F, 6.0F, 0.0844F, -0.1002F, -1.9677F));

		PartDefinition cube_r62 = arch.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(317, 46).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-22.0F, 0.0F, 6.0F, 0.0F, -0.1309F, -1.2654F));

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

		PartDefinition cube_r63 = arch2.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(322, 49).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.0F, 28.0F, 59.0F, 0.0F, -0.4363F, -1.2654F));

		PartDefinition cube_r64 = arch2.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(322, 49).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.0F, 13.0F, 37.0F, 0.0F, -0.48F, -1.2654F));

		PartDefinition cube_r65 = arch2.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(322, 49).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 29.0F, 62.0F, 0.0898F, -0.361F, -1.9911F));

		PartDefinition cube_r66 = arch2.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(322, 49).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 14.0F, 37.0F, 0.0898F, -0.361F, -1.9911F));

		PartDefinition cube_r67 = arch2.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(322, 49).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 6.0F, 6.0F, 0.0844F, -0.1002F, -1.9677F));

		PartDefinition cube_r68 = arch2.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(322, 49).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-22.0F, 0.0F, 6.0F, 0.0F, -0.1309F, -1.2654F));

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

		PartDefinition cube_r69 = topConnector.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(758, 86).addBox(-32.0F, -16.0F, -32.0F, 64.0F, 32.0F, 64.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2876F, -2.9573F, 24.3224F, -0.2568F, 0.777F, -0.1904F));

		PartDefinition cube_r70 = topConnector.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(758, 86).addBox(-32.0F, -16.0F, -32.0F, 64.0F, 32.0F, 64.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2876F, -1.9573F, -24.3224F, 0.2568F, 0.777F, 0.1904F));

		PartDefinition bottomConnector = body.addOrReplaceChild("bottomConnector", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 54.0F, 0.0F, 0.0F, 0.0F, -3.1416F));

		PartDefinition cube_r71 = bottomConnector.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(758, 86).addBox(-47.0F, -32.0F, 0.0F, 48.0F, 32.0F, 48.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.0F, 13.0F, 0.0F, 3.1413F, 0.7816F, -3.0185F));

		PartDefinition cube_r72 = bottomConnector.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(758, 86).addBox(-47.0F, -32.0F, 0.0F, 48.0F, 32.0F, 48.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0F, 13.0F, 0.0F, -0.0003F, -0.7816F, -0.1231F));

		PartDefinition cube_r73 = bottomConnector.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(758, 86).addBox(-32.0F, -16.0F, -32.0F, 64.0F, 32.0F, 64.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2876F, 1.0427F, 24.3224F, -0.2527F, 0.7608F, -0.1829F));

		PartDefinition cube_r74 = bottomConnector.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(758, 86).addBox(-32.0F, -16.0F, -32.0F, 64.0F, 32.0F, 64.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2876F, 1.0427F, -24.3224F, 0.2527F, 0.7608F, 0.1829F));

		PartDefinition neocortex = body.addOrReplaceChild("neocortex", CubeListBuilder.create().texOffs(152, 636).addBox(-19.0F, -20.0F, -1.0F, 20.0F, 20.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offset(10.0F, -7.0F, -17.0F));

		PartDefinition cube_r75 = neocortex.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(114, 639).addBox(-4.0F, -5.0F, -3.0F, 11.0F, 12.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.75F, 26.0F, 8.0F, 0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r76 = neocortex.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(152, 636).addBox(-9.0F, -8.0F, -7.0F, 20.0F, 20.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0F, 34.0F, 13.0F, 0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r77 = neocortex.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(114, 639).addBox(-4.0F, -5.0F, -3.0F, 11.0F, 12.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0F, -25.0F, 6.0F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r78 = neocortex.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(115, 640).addBox(-4.0F, -3.0F, -3.0F, 11.0F, 10.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.5F, 1.0F, 5.0F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r79 = neocortex.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(152, 636).addBox(-9.0F, -8.0F, -7.0F, 20.0F, 20.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0F, 11.0F, 8.0F, 0.0873F, 0.0F, 0.0F));

		PartDefinition brains = body.addOrReplaceChild("brains", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Brain1 = brains.addOrReplaceChild("Brain1", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.1974F, 12.1412F, -12.564F, 1.5708F, 0.6109F, 3.1416F));

		PartDefinition Center_r10 = Brain1.addOrReplaceChild("Center_r10", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain2 = brains.addOrReplaceChild("Brain2", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.1974F, -0.8588F, -12.564F, 1.9527F, 0.4891F, -2.4343F));

		PartDefinition Center_r11 = Brain2.addOrReplaceChild("Center_r11", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain3 = brains.addOrReplaceChild("Brain3", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.1974F, -14.8588F, -12.564F, 1.5708F, 0.6109F, 3.1416F));

		PartDefinition Center_r12 = Brain3.addOrReplaceChild("Center_r12", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain4 = brains.addOrReplaceChild("Brain4", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.1974F, 4.1412F, -19.564F, 1.7212F, 0.5944F, -2.8773F));

		PartDefinition Center_r13 = Brain4.addOrReplaceChild("Center_r13", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain5 = brains.addOrReplaceChild("Brain5", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.1974F, -5.8588F, -16.564F, 1.9937F, 0.4549F, -2.3442F));

		PartDefinition Center_r14 = Brain5.addOrReplaceChild("Center_r14", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain6 = brains.addOrReplaceChild("Brain6", CubeListBuilder.create(), PartPose.offsetAndRotation(-33.1974F, 12.1412F, -29.564F, 1.8835F, 0.5338F, -2.5755F));

		PartDefinition Center_r15 = Brain6.addOrReplaceChild("Center_r15", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain7 = brains.addOrReplaceChild("Brain7", CubeListBuilder.create(), PartPose.offsetAndRotation(-21.1974F, 23.1412F, -16.564F, 2.0127F, 0.4366F, -2.3003F));

		PartDefinition Center_r16 = Brain7.addOrReplaceChild("Center_r16", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain8 = brains.addOrReplaceChild("Brain8", CubeListBuilder.create(), PartPose.offsetAndRotation(-32.1974F, -9.8588F, -27.564F, 1.9737F, 0.4724F, -2.3888F));

		PartDefinition Center_r17 = Brain8.addOrReplaceChild("Center_r17", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain9 = brains.addOrReplaceChild("Brain9", CubeListBuilder.create(), PartPose.offsetAndRotation(-35.1974F, 0.1412F, -30.564F, 1.8585F, 0.5467F, -2.6241F));

		PartDefinition Center_r18 = Brain9.addOrReplaceChild("Center_r18", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain10 = brains.addOrReplaceChild("Brain10", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.1974F, 22.1412F, -28.564F, 1.9527F, 0.4891F, -2.4343F));

		PartDefinition Center_r19 = Brain10.addOrReplaceChild("Center_r19", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain11 = brains.addOrReplaceChild("Brain11", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.1974F, -22.8588F, -19.564F, 1.7212F, 0.5944F, -2.8773F));

		PartDefinition Center_r20 = Brain11.addOrReplaceChild("Center_r20", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain12 = brains.addOrReplaceChild("Brain12", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.1974F, -16.8588F, -28.564F, 1.7212F, 0.5944F, -2.8773F));

		PartDefinition Center_r21 = Brain12.addOrReplaceChild("Center_r21", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain13 = brains.addOrReplaceChild("Brain13", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.1974F, 32.1412F, -19.564F, 1.7212F, 0.5944F, -2.8773F));

		PartDefinition Center_r22 = Brain13.addOrReplaceChild("Center_r22", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain14 = brains.addOrReplaceChild("Brain14", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.1974F, 28.1412F, -14.564F, 1.7212F, 0.5944F, -2.8773F));

		PartDefinition Center_r23 = Brain14.addOrReplaceChild("Center_r23", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition brains2 = body.addOrReplaceChild("brains2", CubeListBuilder.create(), PartPose.offsetAndRotation(55.0F, 0.0F, -50.0F, 0.0F, 1.4835F, 0.0F));

		PartDefinition Brain17 = brains2.addOrReplaceChild("Brain17", CubeListBuilder.create(), PartPose.offsetAndRotation(-21.1974F, -16.8588F, -14.564F, 1.5708F, 0.6109F, 3.1416F));

		PartDefinition Center_r24 = Brain17.addOrReplaceChild("Center_r24", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain18 = brains2.addOrReplaceChild("Brain18", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.1974F, 4.1412F, -19.564F, 1.7212F, 0.5944F, -2.8773F));

		PartDefinition Center_r25 = Brain18.addOrReplaceChild("Center_r25", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain19 = brains2.addOrReplaceChild("Brain19", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.1974F, -5.8588F, -16.564F, 1.9937F, 0.4549F, -2.3442F));

		PartDefinition Center_r26 = Brain19.addOrReplaceChild("Center_r26", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain20 = brains2.addOrReplaceChild("Brain20", CubeListBuilder.create(), PartPose.offsetAndRotation(-33.1974F, 12.1412F, -29.564F, 1.8835F, 0.5338F, -2.5755F));

		PartDefinition Center_r27 = Brain20.addOrReplaceChild("Center_r27", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -1.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain21 = brains2.addOrReplaceChild("Brain21", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.1974F, 17.1412F, -16.564F, 2.0127F, 0.4366F, -2.3003F));

		PartDefinition Center_r28 = Brain21.addOrReplaceChild("Center_r28", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain22 = brains2.addOrReplaceChild("Brain22", CubeListBuilder.create(), PartPose.offsetAndRotation(-32.1974F, -9.8588F, -27.564F, 1.9737F, 0.4724F, -2.3888F));

		PartDefinition Center_r29 = Brain22.addOrReplaceChild("Center_r29", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -2.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain23 = brains2.addOrReplaceChild("Brain23", CubeListBuilder.create(), PartPose.offsetAndRotation(-35.1974F, 0.1412F, -30.564F, 1.8585F, 0.5467F, -2.6241F));

		PartDefinition Center_r30 = Brain23.addOrReplaceChild("Center_r30", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -2.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain24 = brains2.addOrReplaceChild("Brain24", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.1974F, 22.1412F, -25.564F, 1.9527F, 0.4891F, -2.4343F));

		PartDefinition Center_r31 = Brain24.addOrReplaceChild("Center_r31", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain25 = brains2.addOrReplaceChild("Brain25", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.1974F, -22.8588F, -19.564F, 1.7212F, 0.5944F, -2.8773F));

		PartDefinition Center_r32 = Brain25.addOrReplaceChild("Center_r32", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain26 = brains2.addOrReplaceChild("Brain26", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.1974F, -16.8588F, -28.564F, 1.7212F, 0.5944F, -2.8773F));

		PartDefinition Center_r33 = Brain26.addOrReplaceChild("Center_r33", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2376F, -4.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain27 = brains2.addOrReplaceChild("Brain27", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.1974F, 32.1412F, -19.564F, 1.7212F, 0.5944F, -2.8773F));

		PartDefinition Center_r34 = Brain27.addOrReplaceChild("Center_r34", CubeListBuilder.create().texOffs(720, 406).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(17.2376F, -7.8679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition brainMembrane = body.addOrReplaceChild("brainMembrane", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r80 = brainMembrane.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(558, 330).addBox(-42.0F, -38.0F, -1.0F, 43.0F, 80.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(37.0F, 0.0F, -37.0F, 0.0F, -0.4363F, 0.0F));

		PartDefinition cube_r81 = brainMembrane.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(0, 542).addBox(-1.0F, -38.0F, -1.0F, 43.0F, 80.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-37.0F, 0.0F, -37.0F, 0.0F, 0.4363F, 0.0F));

		PartDefinition Tumors = body.addOrReplaceChild("Tumors", CubeListBuilder.create().texOffs(1, 336).addBox(-15.0F, -6.0F, -39.0F, 31.0F, 79.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -29.0F, 32.0F));

		PartDefinition Tumor = Tumors.addOrReplaceChild("Tumor", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.0F, 40.0F, -13.0F, 1.9621F, 0.9674F, 0.3275F));

		PartDefinition Tumor_r58 = Tumor.addOrReplaceChild("Tumor_r58", CubeListBuilder.create().texOffs(35, 406).addBox(-4.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 1.0F, -5.0F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor_r59 = Tumor.addOrReplaceChild("Tumor_r59", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.7887F, 5.3719F, 12.2916F, 0.2065F, -0.2714F, 1.1548F));

		PartDefinition Tumor_r60 = Tumor.addOrReplaceChild("Tumor_r60", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7887F, 4.3719F, 4.2916F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r61 = Tumor.addOrReplaceChild("Tumor_r61", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7887F, 5.6281F, -2.2916F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r62 = Tumor.addOrReplaceChild("Tumor_r62", CubeListBuilder.create().texOffs(35, 406).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 9.0F, 7.0F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor2 = Tumors.addOrReplaceChild("Tumor2", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.0F, 14.0F, -13.0F, 0.7883F, 0.7382F, -1.1127F));

		PartDefinition Tumor_r63 = Tumor2.addOrReplaceChild("Tumor_r63", CubeListBuilder.create().texOffs(35, 406).addBox(-4.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 1.0F, -5.0F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor_r64 = Tumor2.addOrReplaceChild("Tumor_r64", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.7887F, 5.3719F, 12.2916F, 0.2065F, -0.2714F, 1.1548F));

		PartDefinition Tumor_r65 = Tumor2.addOrReplaceChild("Tumor_r65", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7887F, 4.3719F, 4.2916F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r66 = Tumor2.addOrReplaceChild("Tumor_r66", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7887F, 5.6281F, -2.2916F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r67 = Tumor2.addOrReplaceChild("Tumor_r67", CubeListBuilder.create().texOffs(35, 406).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 9.0F, 7.0F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor3 = Tumors.addOrReplaceChild("Tumor3", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.0F, 66.0F, -13.0F, 2.7475F, 0.9674F, 0.3275F));

		PartDefinition Tumor_r68 = Tumor3.addOrReplaceChild("Tumor_r68", CubeListBuilder.create().texOffs(0, 414).addBox(-4.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 1.0F, -5.0F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor_r69 = Tumor3.addOrReplaceChild("Tumor_r69", CubeListBuilder.create().texOffs(0, 414).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.7887F, 5.3719F, 12.2916F, 0.2065F, -0.2714F, 1.1548F));

		PartDefinition Tumor_r70 = Tumor3.addOrReplaceChild("Tumor_r70", CubeListBuilder.create().texOffs(0, 414).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7887F, 4.3719F, 4.2916F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r71 = Tumor3.addOrReplaceChild("Tumor_r71", CubeListBuilder.create().texOffs(0, 414).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7887F, 5.6281F, -2.2916F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r72 = Tumor3.addOrReplaceChild("Tumor_r72", CubeListBuilder.create().texOffs(0, 414).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 9.0F, 7.0F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor4 = Tumors.addOrReplaceChild("Tumor4", CubeListBuilder.create(), PartPose.offsetAndRotation(20.0F, 66.0F, -13.0F, 2.7475F, -0.9674F, -0.3275F));

		PartDefinition Tumor_r73 = Tumor4.addOrReplaceChild("Tumor_r73", CubeListBuilder.create().texOffs(64, 384).addBox(-10.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 1.0F, -5.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition Tumor_r74 = Tumor4.addOrReplaceChild("Tumor_r74", CubeListBuilder.create().texOffs(64, 384).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.7887F, 5.3719F, 12.2916F, 0.2065F, 0.2714F, -1.1548F));

		PartDefinition Tumor_r75 = Tumor4.addOrReplaceChild("Tumor_r75", CubeListBuilder.create().texOffs(64, 384).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7887F, 4.3719F, 4.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r76 = Tumor4.addOrReplaceChild("Tumor_r76", CubeListBuilder.create().texOffs(64, 384).addBox(-7.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7887F, 5.6281F, -2.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r77 = Tumor4.addOrReplaceChild("Tumor_r77", CubeListBuilder.create().texOffs(64, 384).addBox(-5.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 9.0F, 7.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition Tumor5 = Tumors.addOrReplaceChild("Tumor5", CubeListBuilder.create(), PartPose.offsetAndRotation(20.0F, 40.0F, -13.0F, 1.9621F, -0.9674F, -0.3275F));

		PartDefinition Tumor_r78 = Tumor5.addOrReplaceChild("Tumor_r78", CubeListBuilder.create().texOffs(30, 347).addBox(-10.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 1.0F, -5.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition Tumor_r79 = Tumor5.addOrReplaceChild("Tumor_r79", CubeListBuilder.create().texOffs(30, 347).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.7887F, 5.3719F, 12.2916F, 0.2065F, 0.2714F, -1.1548F));

		PartDefinition Tumor_r80 = Tumor5.addOrReplaceChild("Tumor_r80", CubeListBuilder.create().texOffs(30, 347).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7887F, 4.3719F, 4.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r81 = Tumor5.addOrReplaceChild("Tumor_r81", CubeListBuilder.create().texOffs(30, 347).addBox(-7.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7887F, 5.6281F, -2.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r82 = Tumor5.addOrReplaceChild("Tumor_r82", CubeListBuilder.create().texOffs(30, 347).addBox(-5.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 9.0F, 7.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition Tumor6 = Tumors.addOrReplaceChild("Tumor6", CubeListBuilder.create(), PartPose.offsetAndRotation(20.0F, 14.0F, -13.0F, 0.7883F, -0.7382F, 1.1127F));

		PartDefinition Tumor_r83 = Tumor6.addOrReplaceChild("Tumor_r83", CubeListBuilder.create().texOffs(63, 344).addBox(-10.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 1.0F, -5.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition Tumor_r84 = Tumor6.addOrReplaceChild("Tumor_r84", CubeListBuilder.create().texOffs(63, 344).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.7887F, 5.3719F, 12.2916F, 0.2065F, 0.2714F, -1.1548F));

		PartDefinition Tumor_r85 = Tumor6.addOrReplaceChild("Tumor_r85", CubeListBuilder.create().texOffs(63, 344).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7887F, 4.3719F, 4.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r86 = Tumor6.addOrReplaceChild("Tumor_r86", CubeListBuilder.create().texOffs(63, 344).addBox(-7.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7887F, 5.6281F, -2.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r87 = Tumor6.addOrReplaceChild("Tumor_r87", CubeListBuilder.create().texOffs(63, 344).addBox(-5.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 9.0F, 7.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition Tumor7 = Tumors.addOrReplaceChild("Tumor7", CubeListBuilder.create(), PartPose.offsetAndRotation(5.0F, 40.0F, -20.0F, 1.7954F, 0.0399F, -1.3335F));

		PartDefinition Tumor_r88 = Tumor7.addOrReplaceChild("Tumor_r88", CubeListBuilder.create().texOffs(35, 406).addBox(-10.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 1.0F, -5.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition Tumor_r89 = Tumor7.addOrReplaceChild("Tumor_r89", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.7887F, 5.3719F, 12.2916F, 0.2065F, 0.2714F, -1.1548F));

		PartDefinition Tumor_r90 = Tumor7.addOrReplaceChild("Tumor_r90", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7887F, 4.3719F, 4.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r91 = Tumor7.addOrReplaceChild("Tumor_r91", CubeListBuilder.create().texOffs(35, 406).addBox(-7.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7887F, 5.6281F, -2.2916F, -0.2384F, 0.1248F, -1.1897F));

		PartDefinition Tumor_r92 = Tumor7.addOrReplaceChild("Tumor_r92", CubeListBuilder.create().texOffs(35, 406).addBox(-5.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 9.0F, 7.0F, 0.2359F, -0.422F, -0.5307F));

		PartDefinition Tumor18 = Tumors.addOrReplaceChild("Tumor18", CubeListBuilder.create(), PartPose.offsetAndRotation(-38.0F, 40.0F, 1.0F, 2.0706F, 0.4F, 1.0066F));

		PartDefinition Tumor_r93 = Tumor18.addOrReplaceChild("Tumor_r93", CubeListBuilder.create().texOffs(35, 406).addBox(-4.0F, -4.0F, -10.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 1.0F, -5.0F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor_r94 = Tumor18.addOrReplaceChild("Tumor_r94", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.7887F, 5.3719F, 12.2916F, 0.2065F, -0.2714F, 1.1548F));

		PartDefinition Tumor_r95 = Tumor18.addOrReplaceChild("Tumor_r95", CubeListBuilder.create().texOffs(35, 406).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7887F, 4.3719F, 4.2916F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r96 = Tumor18.addOrReplaceChild("Tumor_r96", CubeListBuilder.create().texOffs(35, 406).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 9.0F, 7.0F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition details = body.addOrReplaceChild("details", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bodycube = details.addOrReplaceChild("bodycube", CubeListBuilder.create().texOffs(752, 0).addBox(-11.0F, -11.0F, -11.0F, 22.0F, 22.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(59.0F, -4.0F, -32.0F, -0.3491F, 0.0F, 0.829F));

		PartDefinition body9 = bodycube.addOrReplaceChild("body9", CubeListBuilder.create(), PartPose.offsetAndRotation(4.81F, -11.6555F, -6.1262F, 0.0F, 0.0F, -0.2618F));

		PartDefinition Leg_r6 = body9.addOrReplaceChild("Leg_r6", CubeListBuilder.create().texOffs(752, 0).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1597F, 0.7638F, 0.5852F));

		PartDefinition Arm_r14 = body9.addOrReplaceChild("Arm_r14", CubeListBuilder.create().texOffs(752, 0).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2365F, -5.5182F, 2.9F, 0.0232F, 0.8265F, 0.2967F));

		PartDefinition Arm_r15 = body9.addOrReplaceChild("Arm_r15", CubeListBuilder.create().texOffs(752, 0).addBox(-0.6481F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, 0.0163F, -0.2642F, 0.2753F));

		PartDefinition TorsoBase_r6 = body9.addOrReplaceChild("TorsoBase_r6", CubeListBuilder.create().texOffs(752, 0).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.724F, 0.1286F, 0.4614F, 0.5318F));

		PartDefinition TorsoTop_r7 = body9.addOrReplaceChild("TorsoTop_r7", CubeListBuilder.create().texOffs(752, 0).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(752, 0).addBox(-14.0F, -5.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r7 = body9.addOrReplaceChild("Jaw_r7", CubeListBuilder.create().texOffs(752, 0).addBox(-0.752F, -4.9611F, -4.1134F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.1819F, -2.6742F, 8.0896F, 0.1692F, 0.2135F, 0.7249F));

		PartDefinition body10 = bodycube.addOrReplaceChild("body10", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.1125F, 5.3332F, 8.6328F, -1.0769F, 0.4703F, -1.3315F));

		PartDefinition TorsoBase_r7 = body10.addOrReplaceChild("TorsoBase_r7", CubeListBuilder.create().texOffs(752, 0).addBox(-3.0F, -2.5F, -4.0F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6797F, 2.274F, 1.5314F, 0.2559F, -0.056F, -0.8362F));

		PartDefinition TorsoTop_r8 = body10.addOrReplaceChild("TorsoTop_r8", CubeListBuilder.create().texOffs(752, 0).addBox(-8.8585F, -2.3037F, -4.0214F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1324F, -0.1259F, -2.4979F));

		PartDefinition TorsoTop_r9 = body10.addOrReplaceChild("TorsoTop_r9", CubeListBuilder.create().texOffs(752, 0).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r3 = body10.addOrReplaceChild("Head_r3", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.6455F, 0.4072F, -0.0777F));

		PartDefinition body11 = bodycube.addOrReplaceChild("body11", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3273F, 6.75F, 8.2967F, -1.1037F, -1.3086F, 1.7832F));

		PartDefinition Leg_r7 = body11.addOrReplaceChild("Leg_r7", CubeListBuilder.create().texOffs(752, 0).addBox(-1.5F, -4.75F, 0.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4423F, 0.867F, 2.4473F, 0.3488F, 0.0149F, -0.041F));

		PartDefinition Leg_r8 = body11.addOrReplaceChild("Leg_r8", CubeListBuilder.create().texOffs(752, 0).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.218F, -0.0094F, -0.0426F));

		PartDefinition Arm_r16 = body11.addOrReplaceChild("Arm_r16", CubeListBuilder.create().texOffs(752, 0).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r4 = body11.addOrReplaceChild("Head_r4", CubeListBuilder.create().texOffs(752, 0).addBox(-7.9576F, -5.5095F, -3.4703F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0681F, -13.8684F, -2.7962F, 0.1564F, 0.2635F, -0.4592F));

		PartDefinition TorsoTop_r10 = body11.addOrReplaceChild("TorsoTop_r10", CubeListBuilder.create().texOffs(752, 0).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r8 = body11.addOrReplaceChild("TorsoBase_r8", CubeListBuilder.create().texOffs(752, 0).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body12 = bodycube.addOrReplaceChild("body12", CubeListBuilder.create(), PartPose.offsetAndRotation(8.662F, 8.5285F, -7.4026F, 0.0F, 0.0F, -3.1416F));

		PartDefinition TorsoBase_r9 = body12.addOrReplaceChild("TorsoBase_r9", CubeListBuilder.create().texOffs(752, 0).addBox(-5.6588F, -1.1658F, -4.3882F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6797F, 0.274F, 1.5314F, 0.228F, 0.1298F, -1.5559F));

		PartDefinition TorsoTop_r11 = body12.addOrReplaceChild("TorsoTop_r11", CubeListBuilder.create().texOffs(752, 0).addBox(-8.8585F, -2.3037F, -4.0213F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1368F, -0.3406F, -2.4406F));

		PartDefinition TorsoTop_r12 = body12.addOrReplaceChild("TorsoTop_r12", CubeListBuilder.create().texOffs(752, 0).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r5 = body12.addOrReplaceChild("Head_r5", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -2.3286F, 2.3866F, 0.4273F, 0.4072F, -0.0777F));

		PartDefinition body13 = bodycube.addOrReplaceChild("body13", CubeListBuilder.create(), PartPose.offsetAndRotation(11.0F, 0.5793F, 0.6424F, 2.6337F, -0.2875F, -1.6197F));

		PartDefinition Arm_r17 = body13.addOrReplaceChild("Arm_r17", CubeListBuilder.create().texOffs(752, 0).addBox(-1.081F, -2.3302F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.457F, -0.9938F, 2.204F, 1.6609F, -0.5587F, -1.5066F));

		PartDefinition TorsoBase_r10 = body13.addOrReplaceChild("TorsoBase_r10", CubeListBuilder.create().texOffs(752, 0).addBox(-3.5F, -2.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, -2.2954F, 0.4741F, 0.461F, -0.0476F));

		PartDefinition TorsoTop_r13 = body13.addOrReplaceChild("TorsoTop_r13", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r6 = body13.addOrReplaceChild("Head_r6", CubeListBuilder.create().texOffs(752, 0).addBox(-4.5F, -4.75F, -4.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, 7.4599F, 1.2101F, -0.0972F, 0.2852F));

		PartDefinition body14 = bodycube.addOrReplaceChild("body14", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.8448F, 11.9794F, 0.14F, 0.3999F, 0.1796F, -0.3999F));

		PartDefinition Leg_r9 = body14.addOrReplaceChild("Leg_r9", CubeListBuilder.create().texOffs(752, 0).addBox(-0.336F, -1.8936F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8845F, -3.5592F, -4.5018F, -1.6261F, 0.9235F, 0.0354F));

		PartDefinition TorsoBase_r11 = body14.addOrReplaceChild("TorsoBase_r11", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -4.0F, -2.75F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8042F, -0.1988F, -4.3066F, -0.4485F, 0.4285F, 0.1972F));

		PartDefinition Arm_r18 = body14.addOrReplaceChild("Arm_r18", CubeListBuilder.create().texOffs(752, 0).addBox(-1.081F, -1.1698F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, 0.9938F, 2.204F, 2.3868F, 0.3569F, 1.7879F));

		PartDefinition Arm_r19 = body14.addOrReplaceChild("Arm_r19", CubeListBuilder.create().texOffs(752, 0).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7504F, -0.4172F, 4.1598F, -0.8274F, 0.6507F, 0.0884F));

		PartDefinition TorsoBottom_r1 = body14.addOrReplaceChild("TorsoBottom_r1", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition body15 = bodycube.addOrReplaceChild("body15", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.3942F, 1.9735F, -8.9049F, 1.5645F, 1.2653F, 3.092F));

		PartDefinition Leg_r10 = body15.addOrReplaceChild("Leg_r10", CubeListBuilder.create().texOffs(752, 0).addBox(-1.6379F, -0.8419F, -1.5864F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4095F, -3.5211F, 3.0704F, 0.2978F, -0.1848F, 0.5394F));

		PartDefinition Leg_r11 = body15.addOrReplaceChild("Leg_r11", CubeListBuilder.create().texOffs(752, 0).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.211F, 0.056F, 0.2559F));

		PartDefinition Arm_r20 = body15.addOrReplaceChild("Arm_r20", CubeListBuilder.create().texOffs(752, 0).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r7 = body15.addOrReplaceChild("Head_r7", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.167F, -16.9397F, -2.5094F, -1.8953F, -1.1912F, 2.0859F));

		PartDefinition TorsoTop_r14 = body15.addOrReplaceChild("TorsoTop_r14", CubeListBuilder.create().texOffs(752, 0).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r12 = body15.addOrReplaceChild("TorsoBase_r12", CubeListBuilder.create().texOffs(752, 0).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body16 = bodycube.addOrReplaceChild("body16", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.0F, 7.0F, -3.0F, 1.0971F, 0.9275F, 0.9855F));

		PartDefinition Infected_body_r1 = body16.addOrReplaceChild("Infected_body_r1", CubeListBuilder.create().texOffs(752, 0).addBox(-3.0F, -1.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -11.0F, 0.0F, 0.9163F, 0.0F, 1.0472F));

		PartDefinition Infected_body_r2 = body16.addOrReplaceChild("Infected_body_r2", CubeListBuilder.create().texOffs(752, 0).addBox(-1.0F, 0.0F, -2.0F, 3.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -11.0F, 0.0F, 1.9248F, -0.1639F, -0.0602F));

		PartDefinition Infected_body_r3 = body16.addOrReplaceChild("Infected_body_r3", CubeListBuilder.create().texOffs(752, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.4995F, -0.6925F, 0.8636F));

		PartDefinition Infected_body_r4 = body16.addOrReplaceChild("Infected_body_r4", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.0F, 0.0F, -0.7418F, 0.0F, -0.3054F));

		PartDefinition Infected_body_r5 = body16.addOrReplaceChild("Infected_body_r5", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, 4.0F, -2.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.0F, 0.0F, -0.1309F, 0.0F, 0.0873F));

		PartDefinition Infected_body_r6 = body16.addOrReplaceChild("Infected_body_r6", CubeListBuilder.create().texOffs(752, 0).addBox(-3.5F, -7.0F, -2.0F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.303F, 0.0393F, -0.1249F));

		PartDefinition bodycube2 = details.addOrReplaceChild("bodycube2", CubeListBuilder.create().texOffs(752, 0).addBox(-11.0F, -11.0F, -11.0F, 22.0F, 22.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-62.0F, 32.0F, -28.0F, -0.3491F, 0.0F, 0.829F));

		PartDefinition body17 = bodycube2.addOrReplaceChild("body17", CubeListBuilder.create(), PartPose.offsetAndRotation(4.81F, -11.6555F, -6.1262F, 0.0F, 0.0F, -0.2618F));

		PartDefinition Leg_r12 = body17.addOrReplaceChild("Leg_r12", CubeListBuilder.create().texOffs(752, 0).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1597F, 0.7638F, 0.5852F));

		PartDefinition Arm_r21 = body17.addOrReplaceChild("Arm_r21", CubeListBuilder.create().texOffs(752, 0).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2365F, -5.5182F, 2.9F, 0.0232F, 0.8265F, 0.2967F));

		PartDefinition Arm_r22 = body17.addOrReplaceChild("Arm_r22", CubeListBuilder.create().texOffs(752, 0).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, 0.0163F, -0.2642F, 0.2753F));

		PartDefinition TorsoBase_r13 = body17.addOrReplaceChild("TorsoBase_r13", CubeListBuilder.create().texOffs(752, 0).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.724F, 0.1286F, 0.4614F, 0.5318F));

		PartDefinition TorsoTop_r15 = body17.addOrReplaceChild("TorsoTop_r15", CubeListBuilder.create().texOffs(752, 0).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(752, 0).addBox(-14.0F, -5.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r8 = body17.addOrReplaceChild("Jaw_r8", CubeListBuilder.create().texOffs(752, 0).addBox(-0.752F, -4.9611F, -4.1134F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.1819F, -2.6742F, 8.0896F, 0.1692F, 0.2135F, 0.7249F));

		PartDefinition body18 = bodycube2.addOrReplaceChild("body18", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.1125F, 5.3332F, 8.6328F, -1.0769F, 0.4703F, -1.3315F));

		PartDefinition TorsoBase_r14 = body18.addOrReplaceChild("TorsoBase_r14", CubeListBuilder.create().texOffs(752, 0).addBox(-3.0F, -2.5F, -4.0F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6797F, 2.274F, 1.5314F, 0.2559F, -0.056F, -0.8362F));

		PartDefinition TorsoTop_r16 = body18.addOrReplaceChild("TorsoTop_r16", CubeListBuilder.create().texOffs(752, 0).addBox(-8.8585F, -2.3037F, -4.0214F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1324F, -0.1259F, -2.4979F));

		PartDefinition TorsoTop_r17 = body18.addOrReplaceChild("TorsoTop_r17", CubeListBuilder.create().texOffs(752, 0).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r8 = body18.addOrReplaceChild("Head_r8", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.6455F, 0.4072F, -0.0777F));

		PartDefinition body19 = bodycube2.addOrReplaceChild("body19", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3273F, 6.75F, 8.2967F, -1.1037F, -1.3086F, 1.7832F));

		PartDefinition Leg_r13 = body19.addOrReplaceChild("Leg_r13", CubeListBuilder.create().texOffs(752, 0).addBox(-1.5F, -4.75F, 0.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4423F, 0.867F, 2.4473F, 0.3488F, 0.0149F, -0.041F));

		PartDefinition Leg_r14 = body19.addOrReplaceChild("Leg_r14", CubeListBuilder.create().texOffs(752, 0).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.218F, -0.0094F, -0.0426F));

		PartDefinition Arm_r23 = body19.addOrReplaceChild("Arm_r23", CubeListBuilder.create().texOffs(752, 0).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r9 = body19.addOrReplaceChild("Head_r9", CubeListBuilder.create().texOffs(752, 0).addBox(-7.9576F, -5.5095F, -3.4703F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0681F, -13.8684F, -2.7962F, 0.1564F, 0.2635F, -0.4592F));

		PartDefinition TorsoTop_r18 = body19.addOrReplaceChild("TorsoTop_r18", CubeListBuilder.create().texOffs(752, 0).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r15 = body19.addOrReplaceChild("TorsoBase_r15", CubeListBuilder.create().texOffs(752, 0).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body20 = bodycube2.addOrReplaceChild("body20", CubeListBuilder.create(), PartPose.offsetAndRotation(8.662F, 8.5285F, -7.4026F, 0.0F, 0.0F, -3.1416F));

		PartDefinition TorsoBase_r16 = body20.addOrReplaceChild("TorsoBase_r16", CubeListBuilder.create().texOffs(752, 0).addBox(-5.6588F, -1.1658F, -4.3882F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6797F, 0.274F, 1.5314F, 0.228F, 0.1298F, -1.5559F));

		PartDefinition TorsoTop_r19 = body20.addOrReplaceChild("TorsoTop_r19", CubeListBuilder.create().texOffs(752, 0).addBox(-8.8585F, -2.3037F, -4.0213F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1368F, -0.3406F, -2.4406F));

		PartDefinition TorsoTop_r20 = body20.addOrReplaceChild("TorsoTop_r20", CubeListBuilder.create().texOffs(752, 0).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r10 = body20.addOrReplaceChild("Head_r10", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -2.3286F, 2.3866F, 0.4273F, 0.4072F, -0.0777F));

		PartDefinition body21 = bodycube2.addOrReplaceChild("body21", CubeListBuilder.create(), PartPose.offsetAndRotation(11.0F, 0.5793F, 0.6424F, 2.6337F, -0.2875F, -1.6197F));

		PartDefinition Arm_r24 = body21.addOrReplaceChild("Arm_r24", CubeListBuilder.create().texOffs(752, 0).addBox(-1.081F, -2.3302F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, -0.9938F, 2.204F, 1.6609F, -0.5587F, -1.5066F));

		PartDefinition TorsoBase_r17 = body21.addOrReplaceChild("TorsoBase_r17", CubeListBuilder.create().texOffs(752, 0).addBox(-3.5F, -2.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, -2.2954F, 0.4741F, 0.461F, -0.0476F));

		PartDefinition TorsoTop_r21 = body21.addOrReplaceChild("TorsoTop_r21", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r11 = body21.addOrReplaceChild("Head_r11", CubeListBuilder.create().texOffs(752, 0).addBox(-4.5F, -4.75F, -4.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, 7.4599F, 1.2101F, -0.0972F, 0.2852F));

		PartDefinition body22 = bodycube2.addOrReplaceChild("body22", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.8448F, 11.9794F, 0.14F, 0.3999F, 0.1796F, -0.3999F));

		PartDefinition Leg_r15 = body22.addOrReplaceChild("Leg_r15", CubeListBuilder.create().texOffs(752, 0).addBox(-0.336F, -1.8936F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8845F, -3.5592F, -4.5018F, -1.6261F, 0.9235F, 0.0354F));

		PartDefinition TorsoBase_r18 = body22.addOrReplaceChild("TorsoBase_r18", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -4.0F, -2.75F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8042F, -0.1988F, -4.3066F, -0.4485F, 0.4285F, 0.1972F));

		PartDefinition Arm_r25 = body22.addOrReplaceChild("Arm_r25", CubeListBuilder.create().texOffs(752, 0).addBox(-1.081F, -1.1697F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, 0.9938F, 2.204F, 2.3868F, 0.3569F, 1.7879F));

		PartDefinition Arm_r26 = body22.addOrReplaceChild("Arm_r26", CubeListBuilder.create().texOffs(752, 0).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7504F, -0.4173F, 4.1598F, -0.8274F, 0.6507F, 0.0884F));

		PartDefinition TorsoBottom_r2 = body22.addOrReplaceChild("TorsoBottom_r2", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition body23 = bodycube2.addOrReplaceChild("body23", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.3942F, 1.9735F, -8.9049F, 1.5645F, 1.2653F, 3.092F));

		PartDefinition Leg_r16 = body23.addOrReplaceChild("Leg_r16", CubeListBuilder.create().texOffs(752, 0).addBox(-1.6379F, -0.8419F, -1.5864F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4096F, -3.5211F, 3.0704F, 0.2978F, -0.1848F, 0.5394F));

		PartDefinition Leg_r17 = body23.addOrReplaceChild("Leg_r17", CubeListBuilder.create().texOffs(752, 0).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.211F, 0.056F, 0.2559F));

		PartDefinition Arm_r27 = body23.addOrReplaceChild("Arm_r27", CubeListBuilder.create().texOffs(752, 0).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r12 = body23.addOrReplaceChild("Head_r12", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.167F, -16.9397F, -2.5094F, -1.8953F, -1.1912F, 2.0859F));

		PartDefinition TorsoTop_r22 = body23.addOrReplaceChild("TorsoTop_r22", CubeListBuilder.create().texOffs(752, 0).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r19 = body23.addOrReplaceChild("TorsoBase_r19", CubeListBuilder.create().texOffs(752, 0).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body24 = bodycube2.addOrReplaceChild("body24", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.0F, 7.0F, -3.0F, 1.0971F, 0.9275F, 0.9855F));

		PartDefinition Infected_body_r7 = body24.addOrReplaceChild("Infected_body_r7", CubeListBuilder.create().texOffs(752, 0).addBox(-3.0F, -1.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -11.0F, 0.0F, 0.9163F, 0.0F, 1.0472F));

		PartDefinition Infected_body_r8 = body24.addOrReplaceChild("Infected_body_r8", CubeListBuilder.create().texOffs(752, 0).addBox(-1.0F, 0.0F, -2.0F, 3.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -11.0F, 0.0F, 1.9248F, -0.1639F, -0.0602F));

		PartDefinition Infected_body_r9 = body24.addOrReplaceChild("Infected_body_r9", CubeListBuilder.create().texOffs(752, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.4995F, -0.6925F, 0.8636F));

		PartDefinition Infected_body_r10 = body24.addOrReplaceChild("Infected_body_r10", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.0F, 0.0F, -0.7418F, 0.0F, -0.3054F));

		PartDefinition Infected_body_r11 = body24.addOrReplaceChild("Infected_body_r11", CubeListBuilder.create().texOffs(752, 0).addBox(-4.0F, 4.0F, -2.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.0F, 0.0F, -0.1309F, 0.0F, 0.0873F));

		PartDefinition Infected_body_r12 = body24.addOrReplaceChild("Infected_body_r12", CubeListBuilder.create().texOffs(752, 0).addBox(-3.5F, -7.0F, -2.0F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.303F, 0.0393F, -0.1249F));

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

		return LayerDefinition.create(meshdefinition, 1024, 1024);
	}
	private void AnimateBrain(ModelPart part , float v){
		part.xScale = 1 + Mth.sin(v/8)/8;
		part.yScale = 1 + Mth.cos(v/8)/7;
		part.zScale = 1 + Mth.sin(v/8)/8;
	}
	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float mawOpening = opening * 0.01f;
		float brainOpp = brainOp * 0.05f;
		if (backOpen){
			if (opening < 80){
				if (opening == 1){
					entity.playSoundsForPlayersInRange(Ssounds.MATRIARCH_OPENING.get());
				}
				opening++;
			}
		}else {
			if (opening > 0){
				opening--;
			}
		}
		if (brainOpen){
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



		AnimateBrain(Brain1,ageInTicks);
		AnimateBrain(Brain2,-ageInTicks);
		AnimateBrain(Brain3,ageInTicks);
		AnimateBrain(Brain4,ageInTicks);
		AnimateBrain(Brain5,-ageInTicks);
		AnimateBrain(Brain6,-ageInTicks);
		AnimateBrain(Brain7,-ageInTicks);
		AnimateBrain(Brain8,ageInTicks);
		AnimateBrain(Brain9,ageInTicks);
		AnimateBrain(Brain10,-ageInTicks);
		AnimateBrain(Brain11,ageInTicks);
		AnimateBrain(Brain12,-ageInTicks);
		AnimateBrain(Brain13,ageInTicks);
		AnimateBrain(Brain14,ageInTicks);
		AnimateBrain(Brain15,-ageInTicks);
		AnimateBrain(Brain16,ageInTicks);
		AnimateBrain(Brain17,-ageInTicks);
		AnimateBrain(Brain18,ageInTicks);
		AnimateBrain(Brain19,ageInTicks);
		AnimateBrain(Brain20,-ageInTicks);
		AnimateBrain(Brain21,ageInTicks);
		AnimateBrain(Brain22,-ageInTicks);
		AnimateBrain(Brain23,ageInTicks);
		AnimateBrain(Brain24,ageInTicks);
		AnimateBrain(Brain25,-ageInTicks);
		AnimateBrain(Brain26,ageInTicks);
		AnimateBrain(Brain27,ageInTicks);
		AnimateBrain(Brain28,-ageInTicks);
		AnimateBrain(Brain29,ageInTicks);
		AnimateBrain(Brain30,ageInTicks);
		AnimateBrain(Brain31,-ageInTicks);
		AnimateBrain(Brain32,ageInTicks);
		AnimateBrain(Brain33,-ageInTicks);
		AnimateBrain(Brain34,ageInTicks);
		AnimateBrain(Brain35,ageInTicks);
		AnimateBrain(Brain36,-ageInTicks);
		AnimateBrain(Brain37,ageInTicks);
		AnimateBrain(Brain38,-ageInTicks);
		AnimateBrain(Brain39,-ageInTicks);
		AnimateBrain(Brain40,ageInTicks);
		AnimateBrain(Brain41,-ageInTicks);
		AnimateBrain(Brain42,ageInTicks);
		AnimateBrain(Brain43,-ageInTicks);

		float val1 = Mth.cos(ageInTicks/7)/10;
		float val2 = Mth.sin(ageInTicks/8)/10;
		float val3 = Mth.cos(ageInTicks/6)/10;
		float val4 = Mth.sin(ageInTicks/5)/10;

		animateTumor(Tumor,val1);
		animateTumor(Tumor2,val2);
		animateTumor(Tumor3,-val3);
		animateTumor(Tumor4,val4);
		animateTumor(Tumor5,-val1);
		animateTumor(Tumor6,val2);
		animateTumor(Tumor7,val3);
		animateTumor(Tumor8,-val4);
		animateTumor(Tumor9,val1);
		animateTumor(Tumor10,val2);
		animateTumor(Tumor11,-val3);
		animateTumor(Tumor12,val4);
		animateTumor(Tumor13,val1);
		animateTumor(Tumor14,-val2);
		animateTumor(Tumor15,val3);
		animateTumor(Tumor16,val4);
		animateTumor(Tumor17,-val1);
		animateTumor(Tumor18,val2);
		animateTumor(Tumor19,-val3);
		animateTumor(Tumor20,val4);

		animateTentacleZ(rightOldCooling,val4);
		animateTentacleZ(leftOldCooling,-val4);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public void setOpen(boolean val) {
		backOpen = !val;
	}

	@Override
	public void setBrainOpen(boolean val) {
		brainOpen = val;
	}
}