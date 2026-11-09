package com.Harbinger.Spore.Client.Models.MatriarchBits;// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
import com.Harbinger.Spore.Sentities.Matriarch.Matriarch;
import com.Harbinger.Spore.Spore;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;

public class MatriarchBase<T extends LivingEntity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(Spore.MODID, "matriarchbase"), "main");
	private final ModelPart base;
	private final ModelPart arch;
	private final ModelPart arch2;
	private final ModelPart arch3;
	private final ModelPart arch4;
	private final ModelPart root1;
	private final ModelPart roots;
	private final ModelPart flower;
	private final ModelPart flower2;
	private final ModelPart roots2;
	private final ModelPart flower3;
	private final ModelPart root2;
	private final ModelPart roots3;
	private final ModelPart flower4;
	private final ModelPart roots4;
	private final ModelPart flower5;
	private final ModelPart root3;
	private final ModelPart roots5;
	private final ModelPart roots6;
	private final ModelPart root4;
	private final ModelPart roots7;
	private final ModelPart flower9;
	private final ModelPart roots8;
	private final ModelPart flower7;
	private final ModelPart flower8;
	private final ModelPart root5;
	private final ModelPart roots9;
	private final ModelPart roots10;
	private final ModelPart roots11;
	private final ModelPart roots12;
	private final ModelPart bodies;
	private final ModelPart body1;
	private final ModelPart body2;
	private final ModelPart body3;
	private final ModelPart body4;
	private final ModelPart body5;
	private final ModelPart body5leg;
	private final ModelPart body5leg2;
	private final ModelPart body5head;
	private final ModelPart body6;
	private final ModelPart body7;
	private final ModelPart body8;
	private final ModelPart body33;
	private final ModelPart body34;
	private final ModelPart body35;
	private final ModelPart body44;
	private final ModelPart body45;
	private final ModelPart body46;
	private final ModelPart body47;
	private final ModelPart body64;
	private final ModelPart body65;
	private final ModelPart Body66;
	private final ModelPart body67;
	private final ModelPart body68;
	private final ModelPart body68head;
	private final ModelPart body68arm;
	private final ModelPart body68arm2;
	private final ModelPart body68leg;
	private final ModelPart body68leg2;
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
	private final ModelPart bodycube3;
	private final ModelPart body25;
	private final ModelPart body26;
	private final ModelPart body27;
	private final ModelPart body28;
	private final ModelPart body29;
	private final ModelPart body30;
	private final ModelPart body31;
	private final ModelPart body32;
	private final ModelPart bodycube4;
	private final ModelPart body36;
	private final ModelPart body37;
	private final ModelPart body38;
	private final ModelPart body39;
	private final ModelPart body40;
	private final ModelPart body41;
	private final ModelPart body42;
	private final ModelPart body43;
	private final ModelPart bodycube5;
	private final ModelPart body48;
	private final ModelPart body49;
	private final ModelPart body50;
	private final ModelPart body51;
	private final ModelPart body52;
	private final ModelPart body53;
	private final ModelPart body54;
	private final ModelPart body55;
	private final ModelPart bodycube6;
	private final ModelPart body56;
	private final ModelPart body57;
	private final ModelPart body58;
	private final ModelPart body59;
	private final ModelPart body60;
	private final ModelPart body61;
	private final ModelPart body62;
	private final ModelPart body63;
	private final ModelPart topHardening;

	public MatriarchBase() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.base = root.getChild("base");
		this.arch = this.base.getChild("arch");
		this.arch2 = this.base.getChild("arch2");
		this.arch3 = this.base.getChild("arch3");
		this.arch4 = this.base.getChild("arch4");
		this.root1 = this.base.getChild("root1");
		this.roots = this.root1.getChild("roots");
		this.flower = this.roots.getChild("flower");
		this.flower2 = this.roots.getChild("flower2");
		this.roots2 = this.root1.getChild("roots2");
		this.flower3 = this.roots2.getChild("flower3");
		this.root2 = this.base.getChild("root2");
		this.roots3 = this.root2.getChild("roots3");
		this.flower4 = this.roots3.getChild("flower4");
		this.roots4 = this.root2.getChild("roots4");
		this.flower5 = this.roots4.getChild("flower5");
		this.root3 = this.base.getChild("root3");
		this.roots5 = this.root3.getChild("roots5");
		this.roots6 = this.root3.getChild("roots6");
		this.root4 = this.base.getChild("root4");
		this.roots7 = this.root4.getChild("roots7");
		this.flower9 = this.roots7.getChild("flower9");
		this.roots8 = this.root4.getChild("roots8");
		this.flower7 = this.roots8.getChild("flower7");
		this.flower8 = this.roots8.getChild("flower8");
		this.root5 = this.base.getChild("root5");
		this.roots9 = this.root5.getChild("roots9");
		this.roots10 = this.root5.getChild("roots10");
		this.roots11 = this.root5.getChild("roots11");
		this.roots12 = this.root5.getChild("roots12");
		this.bodies = this.base.getChild("bodies");
		this.body1 = this.bodies.getChild("body1");
		this.body2 = this.bodies.getChild("body2");
		this.body3 = this.bodies.getChild("body3");
		this.body4 = this.bodies.getChild("body4");
		this.body5 = this.bodies.getChild("body5");
		this.body5leg = this.body5.getChild("body5leg");
		this.body5leg2 = this.body5.getChild("body5leg2");
		this.body5head = this.body5.getChild("body5head");
		this.body6 = this.bodies.getChild("body6");
		this.body7 = this.bodies.getChild("body7");
		this.body8 = this.bodies.getChild("body8");
		this.body33 = this.bodies.getChild("body33");
		this.body34 = this.bodies.getChild("body34");
		this.body35 = this.bodies.getChild("body35");
		this.body44 = this.bodies.getChild("body44");
		this.body45 = this.bodies.getChild("body45");
		this.body46 = this.bodies.getChild("body46");
		this.body47 = this.bodies.getChild("body47");
		this.body64 = this.bodies.getChild("body64");
		this.body65 = this.bodies.getChild("body65");
		this.Body66 = this.bodies.getChild("Body66");
		this.body67 = this.bodies.getChild("body67");
		this.body68 = this.bodies.getChild("body68");
		this.body68head = this.body68.getChild("body68head");
		this.body68arm = this.body68.getChild("body68arm");
		this.body68arm2 = this.body68.getChild("body68arm2");
		this.body68leg = this.body68.getChild("body68leg");
		this.body68leg2 = this.body68.getChild("body68leg2");
		this.details = this.base.getChild("details");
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
		this.bodycube3 = this.details.getChild("bodycube3");
		this.body25 = this.bodycube3.getChild("body25");
		this.body26 = this.bodycube3.getChild("body26");
		this.body27 = this.bodycube3.getChild("body27");
		this.body28 = this.bodycube3.getChild("body28");
		this.body29 = this.bodycube3.getChild("body29");
		this.body30 = this.bodycube3.getChild("body30");
		this.body31 = this.bodycube3.getChild("body31");
		this.body32 = this.bodycube3.getChild("body32");
		this.bodycube4 = this.details.getChild("bodycube4");
		this.body36 = this.bodycube4.getChild("body36");
		this.body37 = this.bodycube4.getChild("body37");
		this.body38 = this.bodycube4.getChild("body38");
		this.body39 = this.bodycube4.getChild("body39");
		this.body40 = this.bodycube4.getChild("body40");
		this.body41 = this.bodycube4.getChild("body41");
		this.body42 = this.bodycube4.getChild("body42");
		this.body43 = this.bodycube4.getChild("body43");
		this.bodycube5 = this.details.getChild("bodycube5");
		this.body48 = this.bodycube5.getChild("body48");
		this.body49 = this.bodycube5.getChild("body49");
		this.body50 = this.bodycube5.getChild("body50");
		this.body51 = this.bodycube5.getChild("body51");
		this.body52 = this.bodycube5.getChild("body52");
		this.body53 = this.bodycube5.getChild("body53");
		this.body54 = this.bodycube5.getChild("body54");
		this.body55 = this.bodycube5.getChild("body55");
		this.bodycube6 = this.details.getChild("bodycube6");
		this.body56 = this.bodycube6.getChild("body56");
		this.body57 = this.bodycube6.getChild("body57");
		this.body58 = this.bodycube6.getChild("body58");
		this.body59 = this.bodycube6.getChild("body59");
		this.body60 = this.bodycube6.getChild("body60");
		this.body61 = this.bodycube6.getChild("body61");
		this.body62 = this.bodycube6.getChild("body62");
		this.body63 = this.bodycube6.getChild("body63");
		this.topHardening = this.base.getChild("topHardening");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition base = partdefinition.addOrReplaceChild("base", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r1 = base.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-70.0F, -144.0F, -74.0F, 144.0F, 144.0F, 144.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition arch = base.addOrReplaceChild("arch", CubeListBuilder.create(), PartPose.offsetAndRotation(-95.505F, -131.5112F, 4.809F, 0.0F, -1.5708F, -1.0036F));

		PartDefinition cube_r2 = arch.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.0F, 28.0F, 59.0F, 0.0F, -0.4363F, -1.2654F));

		PartDefinition cube_r3 = arch.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.0F, 13.0F, 37.0F, 0.0F, -0.48F, -1.2654F));

		PartDefinition cube_r4 = arch.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 29.0F, 62.0F, 0.0898F, -0.361F, -1.9911F));

		PartDefinition cube_r5 = arch.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 14.0F, 37.0F, 0.0898F, -0.361F, -1.9911F));

		PartDefinition cube_r6 = arch.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 6.0F, 6.0F, 0.0844F, -0.1002F, -1.9677F));

		PartDefinition cube_r7 = arch.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-22.0F, 0.0F, 6.0F, 0.0F, -0.1309F, -1.2654F));

		PartDefinition plane_r1 = arch.addOrReplaceChild("plane_r1", CubeListBuilder.create().texOffs(137, 538).addBox(0.0F, -25.8474F, -5.4995F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.75F, 35.2783F, 102.4721F, -0.9459F, -0.1332F, 0.132F));

		PartDefinition Ridge_r1 = arch.addOrReplaceChild("Ridge_r1", CubeListBuilder.create().texOffs(41, 52).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.75F, 35.2783F, 102.4721F, -0.6841F, -0.1332F, 0.132F));

		PartDefinition plane_r2 = arch.addOrReplaceChild("plane_r2", CubeListBuilder.create().texOffs(131, 474).addBox(0.0F, -25.8474F, -5.4995F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.75F, 11.2783F, 74.4721F, -0.8999F, 0.2128F, 0.1339F));

		PartDefinition Ridge_r2 = arch.addOrReplaceChild("Ridge_r2", CubeListBuilder.create().texOffs(41, 52).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.75F, 11.2783F, 74.4721F, -0.6381F, 0.2128F, 0.1339F));

		PartDefinition plane_r3 = arch.addOrReplaceChild("plane_r3", CubeListBuilder.create().texOffs(133, 504).addBox(0.0F, -27.8474F, -5.4995F, 0.0F, 32.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.75F, -1.7217F, 52.4721F, -0.457F, 0.173F, 0.1329F));

		PartDefinition Ridge_r3 = arch.addOrReplaceChild("Ridge_r3", CubeListBuilder.create().texOffs(41, 52).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.75F, -1.7217F, 52.4721F, -0.1952F, 0.173F, 0.1329F));

		PartDefinition plane_r4 = arch.addOrReplaceChild("plane_r4", CubeListBuilder.create().texOffs(131, 474).addBox(0.0F, -25.8474F, -5.4995F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.75F, -10.7217F, 30.4721F, -0.48F, 0.0F, 0.1309F));

		PartDefinition Ridge_r4 = arch.addOrReplaceChild("Ridge_r4", CubeListBuilder.create().texOffs(41, 52).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.75F, -10.7217F, 30.4721F, -0.2182F, 0.0F, 0.1309F));

		PartDefinition plane_r5 = arch.addOrReplaceChild("plane_r5", CubeListBuilder.create().texOffs(133, 504).addBox(0.0F, -27.8474F, -5.4995F, 0.0F, 32.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, -14.2217F, 8.4721F, -0.3491F, 0.0F, -0.1745F));

		PartDefinition Ridge_r5 = arch.addOrReplaceChild("Ridge_r5", CubeListBuilder.create().texOffs(41, 52).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, -15.2217F, 8.4721F, -0.0873F, 0.0F, -0.1745F));

		PartDefinition plane_r6 = arch.addOrReplaceChild("plane_r6", CubeListBuilder.create().texOffs(137, 538).addBox(0.0F, -30.0F, 0.0F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -9.0535F, -20.1833F, -0.1309F, 0.0F, 0.0F));

		PartDefinition Ridge_r6 = arch.addOrReplaceChild("Ridge_r6", CubeListBuilder.create().texOffs(41, 52).addBox(-8.0F, -10.0F, 1.0F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F))
		.texOffs(328, 532).addBox(-20.0F, -7.0F, -1.0F, 27.0F, 18.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, -20.0F, 0.1309F, 0.0F, 0.0F));

		PartDefinition Base_r1 = arch.addOrReplaceChild("Base_r1", CubeListBuilder.create().texOffs(328, 532).addBox(-14.0F, -3.0F, -3.0F, 27.0F, 32.0F, 39.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, 36.7967F, 91.8776F, -0.5672F, 0.0F, 0.0F));

		PartDefinition Base_r2 = arch.addOrReplaceChild("Base_r2", CubeListBuilder.create().texOffs(336, 535).addBox(-12.0F, 0.0F, -3.0F, 23.0F, 29.0F, 39.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, 11.7967F, 68.8776F, -0.7854F, 0.0F, 0.0F));

		PartDefinition Base_r3 = arch.addOrReplaceChild("Base_r3", CubeListBuilder.create().texOffs(328, 532).addBox(-11.0F, 0.0F, -3.0F, 21.0F, 29.0F, 39.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -5.2033F, 33.8776F, -0.3927F, 0.0F, 0.0F));

		PartDefinition Base_r4 = arch.addOrReplaceChild("Base_r4", CubeListBuilder.create().texOffs(328, 532).addBox(-12.0F, 0.0F, 0.0F, 23.0F, 25.0F, 29.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -12.2033F, 3.8776F, -0.2182F, 0.0F, 0.0F));

		PartDefinition arch2 = base.addOrReplaceChild("arch2", CubeListBuilder.create(), PartPose.offsetAndRotation(101.495F, -131.5112F, -6.191F, -2.0514F, 1.5273F, -1.0042F));

		PartDefinition cube_r8 = arch2.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.0F, 29.0F, 57.0F, 0.0F, -0.4363F, -1.2654F));

		PartDefinition cube_r9 = arch2.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.0F, 14.0F, 35.0F, 0.0F, -0.48F, -1.2654F));

		PartDefinition cube_r10 = arch2.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 30.0F, 60.0F, 0.0898F, -0.361F, -1.9911F));

		PartDefinition cube_r11 = arch2.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 15.0F, 35.0F, 0.0898F, -0.361F, -1.9911F));

		PartDefinition cube_r12 = arch2.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 7.0F, 4.0F, 0.0844F, -0.1002F, -1.9677F));

		PartDefinition cube_r13 = arch2.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-21.0F, 1.0F, 4.0F, 0.0F, -0.1309F, -1.2654F));

		PartDefinition plane_r7 = arch2.addOrReplaceChild("plane_r7", CubeListBuilder.create().texOffs(133, 504).addBox(0.0F, -27.8474F, -5.4995F, 0.0F, 32.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.75F, 35.2783F, 102.4721F, -0.9459F, -0.1332F, 0.132F));

		PartDefinition Ridge_r7 = arch2.addOrReplaceChild("Ridge_r7", CubeListBuilder.create().texOffs(41, 52).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.75F, 35.2783F, 102.4721F, -0.6841F, -0.1332F, 0.132F));

		PartDefinition plane_r8 = arch2.addOrReplaceChild("plane_r8", CubeListBuilder.create().texOffs(131, 474).addBox(0.0F, -25.8474F, -5.4995F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.75F, 11.2783F, 74.4721F, -0.8999F, 0.2128F, 0.1339F));

		PartDefinition Ridge_r8 = arch2.addOrReplaceChild("Ridge_r8", CubeListBuilder.create().texOffs(41, 52).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.75F, 11.2783F, 74.4721F, -0.6381F, 0.2128F, 0.1339F));

		PartDefinition plane_r9 = arch2.addOrReplaceChild("plane_r9", CubeListBuilder.create().texOffs(133, 504).addBox(0.0F, -27.8474F, -5.4995F, 0.0F, 32.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.75F, -1.7217F, 52.4721F, -0.457F, 0.173F, 0.1329F));

		PartDefinition Ridge_r9 = arch2.addOrReplaceChild("Ridge_r9", CubeListBuilder.create().texOffs(44, 50).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.75F, -1.7217F, 52.4721F, -0.1952F, 0.173F, 0.1329F));

		PartDefinition plane_r10 = arch2.addOrReplaceChild("plane_r10", CubeListBuilder.create().texOffs(131, 474).addBox(0.0F, -25.8474F, -5.4995F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.75F, -10.7217F, 30.4721F, -0.48F, 0.0F, 0.1309F));

		PartDefinition Ridge_r10 = arch2.addOrReplaceChild("Ridge_r10", CubeListBuilder.create().texOffs(41, 52).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.75F, -10.7217F, 30.4721F, -0.2182F, 0.0F, 0.1309F));

		PartDefinition plane_r11 = arch2.addOrReplaceChild("plane_r11", CubeListBuilder.create().texOffs(137, 538).addBox(0.0F, -25.8474F, -5.4995F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, -14.2217F, 8.4721F, -0.3491F, 0.0F, -0.1745F));

		PartDefinition Ridge_r11 = arch2.addOrReplaceChild("Ridge_r11", CubeListBuilder.create().texOffs(41, 52).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, -15.2217F, 8.4721F, -0.0873F, 0.0F, -0.1745F));

		PartDefinition plane_r12 = arch2.addOrReplaceChild("plane_r12", CubeListBuilder.create().texOffs(131, 474).addBox(0.0F, -30.0F, 0.0F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -9.0535F, -20.1833F, -0.1309F, 0.0F, 0.0F));

		PartDefinition Ridge_r12 = arch2.addOrReplaceChild("Ridge_r12", CubeListBuilder.create().texOffs(41, 52).addBox(-8.0F, -10.0F, 1.0F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F))
		.texOffs(328, 532).addBox(-20.0F, -7.0F, -1.0F, 27.0F, 18.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, -20.0F, 0.1309F, 0.0F, 0.0F));

		PartDefinition Base_r5 = arch2.addOrReplaceChild("Base_r5", CubeListBuilder.create().texOffs(328, 532).addBox(-14.0F, -3.0F, -3.0F, 27.0F, 32.0F, 39.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, 36.7967F, 91.8776F, -0.5672F, 0.0F, 0.0F));

		PartDefinition Base_r6 = arch2.addOrReplaceChild("Base_r6", CubeListBuilder.create().texOffs(328, 532).addBox(-12.0F, 0.0F, -3.0F, 23.0F, 29.0F, 39.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, 11.7967F, 68.8776F, -0.7854F, 0.0F, 0.0F));

		PartDefinition Base_r7 = arch2.addOrReplaceChild("Base_r7", CubeListBuilder.create().texOffs(328, 532).addBox(-11.0F, 0.0F, -3.0F, 21.0F, 29.0F, 39.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -5.2033F, 33.8776F, -0.3927F, 0.0F, 0.0F));

		PartDefinition Base_r8 = arch2.addOrReplaceChild("Base_r8", CubeListBuilder.create().texOffs(328, 532).addBox(-12.0F, 0.0F, 0.0F, 23.0F, 25.0F, 29.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -12.2033F, 3.8776F, -0.2182F, 0.0F, 0.0F));

		PartDefinition arch3 = base.addOrReplaceChild("arch3", CubeListBuilder.create(), PartPose.offsetAndRotation(8.495F, -131.5112F, 97.809F, -1.0821F, -0.0112F, 0.013F));

		PartDefinition cube_r14 = arch3.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.0F, 28.0F, 53.0F, 0.0F, -0.4363F, -1.2654F));

		PartDefinition cube_r15 = arch3.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.0F, 13.0F, 31.0F, 0.0F, -0.48F, -1.2654F));

		PartDefinition cube_r16 = arch3.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 29.0F, 56.0F, 0.0898F, -0.361F, -1.9911F));

		PartDefinition cube_r17 = arch3.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 14.0F, 31.0F, 0.0898F, -0.361F, -1.9911F));

		PartDefinition cube_r18 = arch3.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 6.0F, 0.0F, 0.0844F, -0.1002F, -1.9677F));

		PartDefinition cube_r19 = arch3.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-22.0F, 0.0F, 0.0F, 0.0F, -0.1309F, -1.2654F));

		PartDefinition plane_r13 = arch3.addOrReplaceChild("plane_r13", CubeListBuilder.create().texOffs(131, 474).addBox(0.0F, -25.8474F, -5.4995F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.75F, 35.2783F, 102.4721F, -0.9459F, -0.1332F, 0.132F));

		PartDefinition Ridge_r13 = arch3.addOrReplaceChild("Ridge_r13", CubeListBuilder.create().texOffs(44, 50).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.75F, 35.2783F, 102.4721F, -0.6841F, -0.1332F, 0.132F));

		PartDefinition plane_r14 = arch3.addOrReplaceChild("plane_r14", CubeListBuilder.create().texOffs(137, 538).addBox(0.0F, -25.8474F, -5.4995F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.75F, 11.2783F, 74.4721F, -0.8999F, 0.2128F, 0.1339F));

		PartDefinition Ridge_r14 = arch3.addOrReplaceChild("Ridge_r14", CubeListBuilder.create().texOffs(44, 50).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.75F, 11.2783F, 74.4721F, -0.6381F, 0.2128F, 0.1339F));

		PartDefinition plane_r15 = arch3.addOrReplaceChild("plane_r15", CubeListBuilder.create().texOffs(131, 474).addBox(0.0F, -25.8474F, -5.4995F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.75F, -1.7217F, 52.4721F, -0.457F, 0.173F, 0.1329F));

		PartDefinition Ridge_r15 = arch3.addOrReplaceChild("Ridge_r15", CubeListBuilder.create().texOffs(41, 52).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.75F, -1.7217F, 52.4721F, -0.1952F, 0.173F, 0.1329F));

		PartDefinition plane_r16 = arch3.addOrReplaceChild("plane_r16", CubeListBuilder.create().texOffs(133, 504).addBox(0.0F, -27.8474F, -5.4995F, 0.0F, 32.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.75F, -10.7217F, 30.4721F, -0.48F, 0.0F, 0.1309F));

		PartDefinition Ridge_r16 = arch3.addOrReplaceChild("Ridge_r16", CubeListBuilder.create().texOffs(44, 50).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.75F, -10.7217F, 30.4721F, -0.2182F, 0.0F, 0.1309F));

		PartDefinition plane_r17 = arch3.addOrReplaceChild("plane_r17", CubeListBuilder.create().texOffs(131, 474).addBox(0.0F, -25.8474F, -5.4995F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, -14.2217F, 8.4721F, -0.3491F, 0.0F, -0.1745F));

		PartDefinition Ridge_r17 = arch3.addOrReplaceChild("Ridge_r17", CubeListBuilder.create().texOffs(41, 52).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, -15.2217F, 8.4721F, -0.0873F, 0.0F, -0.1745F));

		PartDefinition plane_r18 = arch3.addOrReplaceChild("plane_r18", CubeListBuilder.create().texOffs(133, 504).addBox(0.0F, -32.0F, 0.0F, 0.0F, 32.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -9.0535F, -20.1833F, -0.1309F, 0.0F, 0.0F));

		PartDefinition Ridge_r18 = arch3.addOrReplaceChild("Ridge_r18", CubeListBuilder.create().texOffs(46, 51).addBox(-8.0F, -10.0F, 1.0F, 4.0F, 3.0F, 17.0F, new CubeDeformation(0.0F))
		.texOffs(328, 532).addBox(-20.0F, -7.0F, -1.0F, 27.0F, 18.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, -20.0F, 0.1309F, 0.0F, 0.0F));

		PartDefinition Base_r9 = arch3.addOrReplaceChild("Base_r9", CubeListBuilder.create().texOffs(328, 532).addBox(-14.0F, -3.0F, -3.0F, 27.0F, 32.0F, 39.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, 36.7967F, 91.8776F, -0.5672F, 0.0F, 0.0F));

		PartDefinition Base_r10 = arch3.addOrReplaceChild("Base_r10", CubeListBuilder.create().texOffs(328, 532).addBox(-12.0F, 0.0F, -3.0F, 23.0F, 29.0F, 39.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, 11.7967F, 68.8776F, -0.7854F, 0.0F, 0.0F));

		PartDefinition Base_r11 = arch3.addOrReplaceChild("Base_r11", CubeListBuilder.create().texOffs(328, 532).addBox(-11.0F, 0.0F, -3.0F, 21.0F, 29.0F, 39.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -5.2033F, 33.8776F, -0.3927F, 0.0F, 0.0F));

		PartDefinition Base_r12 = arch3.addOrReplaceChild("Base_r12", CubeListBuilder.create().texOffs(328, 532).addBox(-12.0F, 0.0F, 0.0F, 23.0F, 25.0F, 29.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -12.2033F, 3.8776F, -0.2182F, 0.0F, 0.0F));

		PartDefinition arch4 = base.addOrReplaceChild("arch4", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.505F, -131.5112F, -104.191F, 2.0897F, 0.1102F, -3.1165F));

		PartDefinition cube_r20 = arch4.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.0F, 40.0F, 65.0F, 0.0F, -0.4363F, -1.2654F));

		PartDefinition cube_r21 = arch4.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.0F, 25.0F, 43.0F, 0.0F, -0.48F, -1.2654F));

		PartDefinition cube_r22 = arch4.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 41.0F, 68.0F, 0.0898F, -0.361F, -1.9911F));

		PartDefinition cube_r23 = arch4.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 26.0F, 43.0F, 0.0898F, -0.361F, -1.9911F));

		PartDefinition cube_r24 = arch4.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 18.0F, 12.0F, 0.0844F, -0.1002F, -1.9677F));

		PartDefinition cube_r25 = arch4.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(0, 50).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-23.0F, 12.0F, 12.0F, 0.0F, -0.1309F, -1.2654F));

		PartDefinition plane_r19 = arch4.addOrReplaceChild("plane_r19", CubeListBuilder.create().texOffs(131, 474).addBox(0.0F, -25.8474F, -5.4995F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.75F, 35.2783F, 102.4721F, -0.9459F, -0.1332F, 0.132F));

		PartDefinition Ridge_r19 = arch4.addOrReplaceChild("Ridge_r19", CubeListBuilder.create().texOffs(41, 52).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.75F, 35.2783F, 102.4721F, -0.6841F, -0.1332F, 0.132F));

		PartDefinition plane_r20 = arch4.addOrReplaceChild("plane_r20", CubeListBuilder.create().texOffs(137, 538).addBox(0.0F, -25.8474F, -5.4995F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.75F, 11.2783F, 74.4721F, -0.8999F, 0.2128F, 0.1339F));

		PartDefinition Ridge_r20 = arch4.addOrReplaceChild("Ridge_r20", CubeListBuilder.create().texOffs(41, 52).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.75F, 11.2783F, 74.4721F, -0.6381F, 0.2128F, 0.1339F));

		PartDefinition plane_r21 = arch4.addOrReplaceChild("plane_r21", CubeListBuilder.create().texOffs(133, 504).addBox(0.0F, -27.8474F, -5.4995F, 0.0F, 32.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.75F, -1.7217F, 52.4721F, -0.457F, 0.173F, 0.1329F));

		PartDefinition Ridge_r21 = arch4.addOrReplaceChild("Ridge_r21", CubeListBuilder.create().texOffs(41, 52).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.75F, -1.7217F, 52.4721F, -0.1952F, 0.173F, 0.1329F));

		PartDefinition plane_r22 = arch4.addOrReplaceChild("plane_r22", CubeListBuilder.create().texOffs(133, 504).addBox(0.0F, -27.8474F, -5.4995F, 0.0F, 32.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.75F, -10.7217F, 30.4721F, -0.48F, 0.0F, 0.1309F));

		PartDefinition Ridge_r22 = arch4.addOrReplaceChild("Ridge_r22", CubeListBuilder.create().texOffs(41, 52).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.75F, -10.7217F, 30.4721F, -0.2182F, 0.0F, 0.1309F));

		PartDefinition plane_r23 = arch4.addOrReplaceChild("plane_r23", CubeListBuilder.create().texOffs(131, 474).addBox(0.0F, -25.8474F, -5.4995F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, -14.2217F, 8.4721F, -0.3491F, 0.0F, -0.1745F));

		PartDefinition Ridge_r23 = arch4.addOrReplaceChild("Ridge_r23", CubeListBuilder.create().texOffs(41, 52).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, -15.2217F, 8.4721F, -0.0873F, 0.0F, -0.1745F));

		PartDefinition plane_r24 = arch4.addOrReplaceChild("plane_r24", CubeListBuilder.create().texOffs(137, 538).addBox(0.0F, -30.0F, 0.0F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -9.0535F, -20.1833F, -0.1309F, 0.0F, 0.0F));

		PartDefinition Ridge_r24 = arch4.addOrReplaceChild("Ridge_r24", CubeListBuilder.create().texOffs(41, 52).addBox(-8.0F, -10.0F, 1.0F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F))
		.texOffs(328, 532).addBox(-20.0F, -7.0F, -1.0F, 27.0F, 18.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, -20.0F, 0.1309F, 0.0F, 0.0F));

		PartDefinition Base_r13 = arch4.addOrReplaceChild("Base_r13", CubeListBuilder.create().texOffs(328, 532).addBox(-14.0F, -3.0F, -3.0F, 27.0F, 32.0F, 39.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, 36.7967F, 91.8776F, -0.5672F, 0.0F, 0.0F));

		PartDefinition Base_r14 = arch4.addOrReplaceChild("Base_r14", CubeListBuilder.create().texOffs(328, 532).addBox(-12.0F, 0.0F, -3.0F, 23.0F, 29.0F, 39.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, 11.7967F, 68.8776F, -0.7854F, 0.0F, 0.0F));

		PartDefinition Base_r15 = arch4.addOrReplaceChild("Base_r15", CubeListBuilder.create().texOffs(328, 532).addBox(-11.0F, 0.0F, -3.0F, 21.0F, 29.0F, 39.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -5.2033F, 33.8776F, -0.3927F, 0.0F, 0.0F));

		PartDefinition Base_r16 = arch4.addOrReplaceChild("Base_r16", CubeListBuilder.create().texOffs(328, 532).addBox(-12.0F, 0.0F, 0.0F, 23.0F, 25.0F, 29.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -12.2033F, 3.8776F, -0.2182F, 0.0F, 0.0F));

		PartDefinition root1 = base.addOrReplaceChild("root1", CubeListBuilder.create(), PartPose.offset(-88.0F, -15.0F, 70.0F));

		PartDefinition cube_r26 = root1.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(0, 354).addBox(-1.0F, -45.0F, -24.0F, 40.0F, 45.0F, 36.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.336F, -0.0665F, 0.3873F));

		PartDefinition cube_r27 = root1.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(698, 361).addBox(-9.0F, -69.0F, -19.0F, 34.0F, 70.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 0.0F, 7.0F, 1.564F, -0.0485F, -0.0295F));

		PartDefinition cube_r28 = root1.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(698, 271).addBox(-9.0F, -69.0F, -19.0F, 34.0F, 70.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 0.0F, 7.0F, 1.5507F, -1.2265F, -0.011F));

		PartDefinition cube_r29 = root1.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(572, 488).addBox(-9.0F, -69.0F, -29.0F, 34.0F, 70.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0121F, -0.74F, 1.0778F));

		PartDefinition cube_r30 = root1.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(0, 656).addBox(-9.0F, -62.0F, -29.0F, 34.0F, 63.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.829F, 0.0F, 0.5672F));

		PartDefinition cube_r31 = root1.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(460, 488).addBox(-1.0F, -91.0F, -29.0F, 26.0F, 91.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1309F, 0.0F, 0.5672F));

		PartDefinition roots = root1.addOrReplaceChild("roots", CubeListBuilder.create(), PartPose.offsetAndRotation(17.0F, 0.0F, 0.0F, 0.0F, 0.6545F, 0.0F));

		PartDefinition cube_r32 = roots.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(849, 458).addBox(-27.0F, -5.0F, -7.5F, 27.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-122.1165F, 18.0769F, 113.3556F, 0.0054F, 0.2356F, -0.3883F));

		PartDefinition cube_r33 = roots.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(124, 799).addBox(-47.0F, 2.0F, -6.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-82.0F, -2.0F, 99.0F, 0.0367F, 0.2328F, -0.2537F));

		PartDefinition cube_r34 = roots.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(863, 462).addBox(-19.0F, -5.0F, -7.5F, 20.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5518F, 20.3644F, 98.3856F, -3.0566F, 0.0598F, -2.6261F));

		PartDefinition cube_r35 = roots.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(124, 799).addBox(-47.0F, 2.0F, -6.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-45.0F, -2.0F, 99.0F, -3.0715F, 0.0768F, -2.8441F));

		PartDefinition cube_r36 = roots.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(124, 799).addBox(-47.0F, 2.0F, -6.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-59.0F, -2.0F, 127.0F, -2.7223F, 0.8413F, -2.6027F));

		PartDefinition cube_r37 = roots.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(0, 441).addBox(-74.0F, -6.0F, -14.0F, 88.0F, 20.0F, 27.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-55.0F, 0.0F, 50.0F, 0.0F, 1.4399F, 0.0F));

		PartDefinition cube_r38 = roots.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(0, 288).addBox(-74.0F, -8.0F, -14.0F, 88.0F, 22.0F, 29.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.6545F, 0.0F));

		PartDefinition flower = roots.addOrReplaceChild("flower", CubeListBuilder.create(), PartPose.offsetAndRotation(-69.0F, -5.0F, 66.0F, 0.2618F, -0.4363F, -0.6109F));

		PartDefinition cube_r39 = flower.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(1, 6).addBox(-11.25F, -12.0F, -7.0F, 0.0F, 12.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, -8.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r40 = flower.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(1, 6).addBox(0.0F, -12.0F, 4.25F, 0.0F, 12.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, -8.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r41 = flower.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(16, 16).addBox(-16.0F, 0.0F, -16.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r42 = flower.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(0, 0).addBox(-16.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r43 = flower.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(32, 0).addBox(0.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition cube_r44 = flower.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(48, 16).addBox(-16.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition flower2 = roots.addOrReplaceChild("flower2", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.0F, -8.0F, 30.0F, -0.2053F, -0.5522F, 0.1466F));

		PartDefinition cube_r45 = flower2.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(1, 6).addBox(-11.25F, -12.0F, -7.0F, 0.0F, 12.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, -8.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r46 = flower2.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(1, 6).addBox(0.0F, -12.0F, 4.25F, 0.0F, 12.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, -8.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r47 = flower2.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(16, 16).addBox(-16.0F, 0.0F, -16.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r48 = flower2.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(0, 0).addBox(-16.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r49 = flower2.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(32, 0).addBox(0.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition cube_r50 = flower2.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(48, 16).addBox(-16.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition roots2 = root1.addOrReplaceChild("roots2", CubeListBuilder.create(), PartPose.offsetAndRotation(17.0F, 0.0F, 0.0F, 0.0F, -0.3927F, 0.0F));

		PartDefinition cube_r51 = roots2.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(828, 460).addBox(-26.0F, -5.25F, -7.5F, 27.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-159.5657F, 18.0769F, 74.9677F, 0.3159F, -0.3219F, -0.5841F));

		PartDefinition cube_r52 = roots2.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(124, 799).addBox(-47.0F, 2.0F, -6.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-119.0F, -2.0F, 88.0F, 0.2034F, -0.401F, -0.2685F));

		PartDefinition cube_r53 = roots2.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(844, 462).addBox(-28.5F, -5.75F, -7.0F, 27.0F, 9.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-98.49F, 18.1708F, 6.5307F, -0.1068F, -0.4833F, -0.5058F));

		PartDefinition cube_r54 = roots2.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(124, 799).addBox(-47.0F, 2.0F, -6.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-62.0F, -2.0F, 25.0F, -0.2155F, -0.4481F, -0.2647F));

		PartDefinition cube_r55 = roots2.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(851, 462).addBox(-26.0F, -5.5F, -7.5F, 25.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.4524F, 20.0722F, 96.1034F, -2.6538F, 0.5941F, -2.4483F));

		PartDefinition cube_r56 = roots2.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(124, 799).addBox(-47.0F, 2.0F, -6.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-45.0F, -2.0F, 72.0F, -2.8368F, 0.696F, -2.7508F));

		PartDefinition cube_r57 = roots2.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(846, 461).addBox(-27.5F, -5.25F, -7.5F, 26.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-95.5F, 24.147F, 154.5671F, -1.5708F, 1.0036F, -1.5708F));

		PartDefinition cube_r58 = roots2.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(124, 799).addBox(-47.0F, 2.0F, -6.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-99.0F, 0.0F, 116.0F, -1.5708F, 1.2217F, -1.5708F));

		PartDefinition cube_r59 = roots2.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(230, 441).addBox(-74.0F, -6.0F, -14.0F, 88.0F, 20.0F, 27.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-55.0F, 0.0F, 50.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r60 = roots2.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(234, 288).addBox(-74.0F, -8.0F, -14.0F, 88.0F, 22.0F, 29.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.6545F, 0.0F));

		PartDefinition flower3 = roots2.addOrReplaceChild("flower3", CubeListBuilder.create(), PartPose.offsetAndRotation(-80.0F, -5.0F, 80.0F, -0.0226F, -0.6505F, 0.0587F));

		PartDefinition cube_r61 = flower3.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(1, 6).addBox(-11.25F, -12.0F, -7.0F, 0.0F, 12.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, -8.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r62 = flower3.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(1, 6).addBox(0.0F, -12.0F, 4.25F, 0.0F, 12.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, -8.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r63 = flower3.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(16, 16).addBox(-16.0F, 0.0F, -16.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r64 = flower3.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(0, 0).addBox(-16.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r65 = flower3.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(32, 0).addBox(0.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition cube_r66 = flower3.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(48, 16).addBox(-16.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition root2 = base.addOrReplaceChild("root2", CubeListBuilder.create(), PartPose.offset(88.0F, -15.0F, 70.0F));

		PartDefinition cube_r67 = root2.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(0, 354).addBox(-39.0F, -64.0F, -44.0F, 40.0F, 56.0F, 25.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-42.0F, 0.0F, -4.0F, 2.3485F, -1.3246F, -2.7565F));

		PartDefinition cube_r68 = root2.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(582, 498).addBox(-25.0F, -69.0F, -19.0F, 34.0F, 70.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 0.0F, 7.0F, 1.564F, 0.0485F, 0.0295F));

		PartDefinition cube_r69 = root2.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(698, 361).addBox(-25.0F, -69.0F, -19.0F, 34.0F, 70.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 0.0F, 7.0F, 1.3762F, 1.2265F, 0.011F));

		PartDefinition cube_r70 = root2.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(572, 488).addBox(-25.0F, -69.0F, -29.0F, 34.0F, 70.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1558F, 0.7062F, -0.7307F));

		PartDefinition cube_r71 = root2.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(572, 488).addBox(-25.0F, -34.0F, -29.0F, 34.0F, 35.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.0F, -13.0F, -10.0F, 0.829F, 0.0F, -0.5672F));

		PartDefinition cube_r72 = root2.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(460, 488).addBox(-25.0F, -91.0F, -29.0F, 26.0F, 91.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.255F, -0.0651F, -0.3589F));

		PartDefinition roots3 = root2.addOrReplaceChild("roots3", CubeListBuilder.create(), PartPose.offsetAndRotation(-17.0F, 0.0F, 0.0F, 0.0F, -0.6545F, 0.0F));

		PartDefinition cube_r73 = roots3.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(843, 458).addBox(1.5F, -5.25F, -7.5F, 16.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(179.9716F, 18.8329F, 42.8578F, 0.0799F, 0.2366F, 0.4506F));

		PartDefinition cube_r74 = roots3.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(808, 580).addBox(-14.0F, 2.0F, -6.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(140.0F, -2.0F, 50.0F, 0.0368F, 0.2468F, 0.2712F));

		PartDefinition cube_r75 = roots3.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(852, 459).addBox(2.5F, -5.0F, -7.5F, 20.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(99.627F, 13.1838F, 119.3502F, 2.8313F, -1.3771F, -3.1049F));

		PartDefinition cube_r76 = roots3.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(808, 580).addBox(-14.0F, 2.0F, -6.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(107.0F, -2.0F, 78.0F, -2.7777F, -1.3734F, 2.492F));

		PartDefinition cube_r77 = roots3.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(815, 463).addBox(-15.0F, -3.0F, -6.0F, 15.0F, 8.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(72.8888F, 2.0235F, 123.5102F, -2.6855F, -0.5703F, 2.5173F));

		PartDefinition cube_r78 = roots3.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(811, 459).addBox(-60.5355F, -5.3893F, -8.7554F, 61.0F, 11.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(28.9013F, 21.7433F, 158.4571F, -2.7969F, -0.6386F, 2.7127F));

		PartDefinition cube_r79 = roots3.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(229, 441).addBox(-14.0F, -6.0F, -14.0F, 88.0F, 20.0F, 27.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(66.0F, 0.0F, 44.0F, 0.0F, -0.2182F, 0.0F));

		PartDefinition cube_r80 = roots3.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(234, 288).addBox(-14.0F, -8.0F, -14.0F, 88.0F, 22.0F, 29.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.6545F, 0.0F));

		PartDefinition flower4 = roots3.addOrReplaceChild("flower4", CubeListBuilder.create(), PartPose.offsetAndRotation(110.0F, -4.0F, 67.0F, -0.3927F, -0.6545F, 0.1745F));

		PartDefinition cube_r81 = flower4.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(1, 6).addBox(-11.25F, -12.0F, -7.0F, 0.0F, 12.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, -8.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r82 = flower4.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(1, 6).addBox(0.0F, -12.0F, 4.25F, 0.0F, 12.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, -8.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r83 = flower4.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(16, 16).addBox(-16.0F, 0.0F, -16.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r84 = flower4.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(0, 0).addBox(-16.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r85 = flower4.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(32, 0).addBox(0.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition cube_r86 = flower4.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(48, 16).addBox(-16.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition roots4 = root2.addOrReplaceChild("roots4", CubeListBuilder.create(), PartPose.offsetAndRotation(-17.0F, 0.0F, 0.0F, 0.0F, 0.3927F, 0.0F));

		PartDefinition cube_r87 = roots4.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(823, 461).addBox(-1.0F, -5.0F, -7.5F, 34.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(158.678F, 17.8327F, 75.358F, 0.2714F, 0.3598F, 0.4512F));

		PartDefinition cube_r88 = roots4.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(808, 580).addBox(-14.0F, 2.0F, -6.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(119.0F, -2.0F, 88.0F, 0.2034F, 0.401F, 0.2685F));

		PartDefinition cube_r89 = roots4.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(819, 463).addBox(-14.0F, 4.0F, -3.0F, 42.0F, 8.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(114.0F, 14.0F, 7.0F, -0.1943F, -0.065F, 0.372F));

		PartDefinition cube_r90 = roots4.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(808, 580).addBox(-14.0F, 2.0F, -6.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(62.0F, -2.0F, 25.0F, -0.2155F, 0.4481F, 0.2647F));

		PartDefinition cube_r91 = roots4.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(862, 460).addBox(-12.5F, -7.25F, -5.5F, 24.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(121.1457F, -1.2404F, 214.5328F, 0.7198F, -0.9869F, -0.7176F));

		PartDefinition cube_r92 = roots4.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(817, 456).addBox(-8.0F, 1.0F, -2.0F, 52.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(105.0F, 2.0F, 161.0F, 0.5251F, -1.1243F, -0.4815F));

		PartDefinition cube_r93 = roots4.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(808, 580).addBox(-7.0F, 0.0F, -6.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(99.0F, -2.9308F, 108.7988F, -1.5708F, -1.4399F, 1.5708F));

		PartDefinition cube_r94 = roots4.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(230, 441).addBox(-14.0F, -6.0F, -14.0F, 88.0F, 20.0F, 27.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(55.0F, 0.0F, 50.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r95 = roots4.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(0, 288).addBox(-14.0F, -8.0F, -14.0F, 88.0F, 22.0F, 29.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.6545F, 0.0F));

		PartDefinition flower5 = roots4.addOrReplaceChild("flower5", CubeListBuilder.create(), PartPose.offsetAndRotation(81.0F, -4.0F, 90.0F, -0.4363F, -0.7418F, -0.0873F));

		PartDefinition cube_r96 = flower5.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(1, 6).addBox(-11.25F, -12.0F, -7.0F, 0.0F, 12.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, -8.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r97 = flower5.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(1, 6).addBox(0.0F, -12.0F, 4.25F, 0.0F, 12.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, -8.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r98 = flower5.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(16, 16).addBox(-16.0F, 0.0F, -16.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r99 = flower5.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(0, 0).addBox(-16.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r100 = flower5.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(32, 0).addBox(0.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition cube_r101 = flower5.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(48, 16).addBox(-16.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition root3 = base.addOrReplaceChild("root3", CubeListBuilder.create(), PartPose.offset(88.0F, -15.0F, -70.0F));

		PartDefinition cube_r102 = root3.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(0, 353).addBox(-21.0F, -21.0F, -7.0F, 22.0F, 43.0F, 38.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.0F, -41.0F, 0.0F, 0.0F, 0.3927F, -0.6545F));

		PartDefinition cube_r103 = root3.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(699, 271).addBox(-25.0F, -69.0F, -1.0F, 34.0F, 70.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 0.0F, -7.0F, -1.564F, -0.0485F, 0.0295F));

		PartDefinition cube_r104 = root3.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(582, 498).addBox(-25.0F, -69.0F, -1.0F, 34.0F, 70.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 0.0F, -7.0F, -1.2632F, -1.3535F, -0.1064F));

		PartDefinition cube_r105 = root3.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(573, 487).addBox(-25.0F, -69.0F, -1.0F, 34.0F, 70.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1122F, -0.7062F, -0.7307F));

		PartDefinition cube_r106 = root3.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(0, 656).addBox(-25.0F, -34.0F, -1.0F, 34.0F, 35.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.0F, -13.0F, 10.0F, -0.829F, 0.0F, -0.5672F));

		PartDefinition cube_r107 = root3.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(460, 488).addBox(-25.0F, -91.0F, -1.0F, 26.0F, 91.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1293F, 0.0541F, -0.4456F));

		PartDefinition roots5 = root3.addOrReplaceChild("roots5", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.0F, 0.0F, -23.0F, 0.0F, 1.2654F, 0.0F));

		PartDefinition cube_r108 = roots5.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(856, 458).addBox(0.5F, -5.0F, -7.5F, 26.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(129.2297F, 19.0926F, -0.3929F, -0.0586F, -0.2427F, 0.361F));

		PartDefinition cube_r109 = roots5.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(808, 580).addBox(-14.0F, 2.0F, -13.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(88.3238F, -2.0F, -7.7795F, -0.0368F, -0.2468F, 0.2712F));

		PartDefinition cube_r110 = roots5.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(830, 459).addBox(1.0F, -5.0F, -7.5F, 31.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(47.7165F, 13.3618F, -78.6006F, 2.3197F, 1.2982F, 2.0218F));

		PartDefinition cube_r111 = roots5.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(808, 580).addBox(-14.0F, 2.0F, -13.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(55.3238F, -2.0F, -35.7795F, 2.7777F, 1.3734F, 2.492F));

		PartDefinition cube_r112 = roots5.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(236, 290).addBox(-14.0F, -6.0F, -13.0F, 88.0F, 20.0F, 27.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.3238F, 0.0F, -1.7795F, 0.0F, 0.2182F, 0.0F));

		PartDefinition roots6 = root3.addOrReplaceChild("roots6", CubeListBuilder.create(), PartPose.offset(-17.0F, 0.0F, 0.0F));

		PartDefinition cube_r113 = roots6.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(849, 456).addBox(2.0F, -5.0F, -7.5F, 25.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(157.7903F, 17.5885F, -75.7483F, -0.2869F, -0.3478F, 0.4959F));

		PartDefinition cube_r114 = roots6.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(808, 580).addBox(-14.0F, 2.0F, -13.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(119.0F, -2.0F, -88.0F, -0.2034F, -0.401F, 0.2685F));

		PartDefinition cube_r115 = roots6.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(826, 459).addBox(2.0F, -4.5F, -7.5F, 37.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(98.2314F, 18.2114F, -7.1875F, 0.1516F, -0.472F, 0.4084F));

		PartDefinition cube_r116 = roots6.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(808, 580).addBox(-14.0F, 2.0F, -13.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(62.0F, -2.0F, -25.0F, 0.2155F, -0.4481F, 0.2647F));

		PartDefinition cube_r117 = roots6.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(824, 462).addBox(3.0F, -3.75F, -6.5F, 29.0F, 7.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(106.1534F, -0.4786F, -196.0169F, -0.9816F, 1.0997F, -0.9738F));

		PartDefinition cube_r118 = roots6.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(821, 458).addBox(-3.0F, -5.0F, -8.0F, 50.0F, 10.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(94.5359F, 8.8538F, -155.6506F, -0.7963F, 1.2018F, -0.7713F));

		PartDefinition cube_r119 = roots6.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(808, 580).addBox(-14.0F, 2.0F, -13.0F, 57.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(99.0F, -4.0F, -116.0F, 1.5708F, 1.4399F, 1.5708F));

		PartDefinition cube_r120 = roots6.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(0, 441).addBox(-14.0F, -6.0F, -13.0F, 88.0F, 20.0F, 27.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(55.0F, 0.0F, -50.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r121 = roots6.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(1, 288).addBox(-14.0F, -8.0F, -15.0F, 88.0F, 22.0F, 29.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.6545F, 0.0F));

		PartDefinition root4 = base.addOrReplaceChild("root4", CubeListBuilder.create(), PartPose.offset(-88.0F, -15.0F, -70.0F));

		PartDefinition cube_r122 = root4.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(10, 353).addBox(-40.0F, -13.0F, -21.0F, 34.0F, 33.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.0F, -52.0F, 36.0F, 1.2353F, -0.2091F, -0.6923F));

		PartDefinition cube_r123 = root4.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(0, 353).addBox(-40.0F, -13.0F, -42.0F, 41.0F, 13.0F, 43.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(56.0F, -45.0F, 18.0F, 0.6109F, 0.0F, -0.7418F));

		PartDefinition cube_r124 = root4.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(582, 498).addBox(-9.0F, -69.0F, -1.0F, 34.0F, 70.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 0.0F, -7.0F, -1.564F, 0.0485F, -0.0295F));

		PartDefinition cube_r125 = root4.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(698, 271).addBox(-9.0F, -69.0F, -1.0F, 34.0F, 70.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 0.0F, -7.0F, 0.1631F, 1.5046F, 1.5399F));

		PartDefinition cube_r126 = root4.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(573, 488).addBox(-9.0F, -69.0F, -1.0F, 34.0F, 70.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.0F, -6.0F, 0.0F, 0.2339F, 0.7079F, 1.1915F));

		PartDefinition cube_r127 = root4.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(573, 488).addBox(-9.0F, -69.0F, -1.0F, 34.0F, 70.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2623F, 0.679F, 0.5642F));

		PartDefinition cube_r128 = root4.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(571, 523).addBox(-9.0F, -34.0F, -1.0F, 34.0F, 35.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.0F, -13.0F, 10.0F, -0.829F, 0.0F, 0.5672F));

		PartDefinition cube_r129 = root4.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(461, 488).addBox(-1.0F, -91.0F, -1.0F, 26.0F, 91.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.255F, -0.0651F, 0.3589F));

		PartDefinition roots7 = root4.addOrReplaceChild("roots7", CubeListBuilder.create(), PartPose.offsetAndRotation(5.0F, 0.0F, -23.0F, 0.0F, -1.2654F, 0.0F));

		PartDefinition cube_r130 = roots7.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(828, 460).addBox(-24.0F, -4.25F, -7.5F, 24.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-98.5063F, 15.6022F, -70.6359F, 0.6033F, -0.9952F, -0.9677F));

		PartDefinition cube_r131 = roots7.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(124, 799).addBox(-47.0F, 2.0F, -13.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-86.3238F, -2.0F, -29.7795F, 0.1792F, -1.0978F, -0.4808F));

		PartDefinition cube_r132 = roots7.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(138, 803).addBox(-19.5F, -4.75F, -7.5F, 20.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-130.8298F, 18.9314F, 10.4076F, -0.139F, 0.3543F, -0.5557F));

		PartDefinition cube_r133 = roots7.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(124, 799).addBox(-47.0F, 2.0F, -13.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-91.3238F, -2.0F, -2.7795F, -0.0384F, 0.3776F, -0.2763F));

		PartDefinition cube_r134 = roots7.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(0, 441).addBox(-74.0F, -6.0F, -13.0F, 88.0F, 20.0F, 27.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.3238F, 0.0F, -1.7795F, 0.0F, -0.2182F, 0.0F));

		PartDefinition flower9 = roots7.addOrReplaceChild("flower9", CubeListBuilder.create(), PartPose.offsetAndRotation(-88.0F, -5.0F, -5.0F, -0.5236F, 0.0F, -0.3927F));

		PartDefinition cube_r135 = flower9.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(1, 6).addBox(-11.25F, -12.0F, -7.0F, 0.0F, 12.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, -8.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r136 = flower9.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(1, 6).addBox(0.0F, -12.0F, 4.25F, 0.0F, 12.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, -8.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r137 = flower9.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(16, 16).addBox(-16.0F, 0.0F, -16.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r138 = flower9.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(0, 0).addBox(-16.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r139 = flower9.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(32, 0).addBox(0.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition cube_r140 = flower9.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(48, 16).addBox(-16.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition roots8 = root4.addOrReplaceChild("roots8", CubeListBuilder.create(), PartPose.offset(17.0F, 0.0F, 0.0F));

		PartDefinition cube_r141 = roots8.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(860, 459).addBox(-20.5F, -4.5F, -7.5F, 20.0F, 8.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-159.03F, 18.4374F, -75.2558F, -0.2714F, 0.3598F, -0.4512F));

		PartDefinition cube_r142 = roots8.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(124, 799).addBox(-47.0F, 2.0F, -13.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-119.0F, -2.0F, -88.0F, -0.2034F, 0.401F, -0.2685F));

		PartDefinition cube_r143 = roots8.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(846, 460).addBox(-28.0F, -4.75F, -7.5F, 27.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-99.1013F, 18.4472F, -6.7543F, 0.1068F, 0.4833F, -0.5058F));

		PartDefinition cube_r144 = roots8.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(124, 799).addBox(-47.0F, 2.0F, -13.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-62.0F, -2.0F, -25.0F, 0.2155F, 0.4481F, -0.2647F));

		PartDefinition cube_r145 = roots8.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(833, 461).addBox(-24.0F, -4.0F, -6.5F, 26.0F, 9.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-95.0F, 10.562F, -161.4884F, 1.5708F, -1.2654F, -1.5708F));

		PartDefinition cube_r146 = roots8.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(124, 799).addBox(-47.0F, 2.0F, -13.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-99.0F, -4.0F, -116.0F, 1.5708F, -1.4399F, -1.5708F));

		PartDefinition cube_r147 = roots8.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(230, 441).addBox(-74.0F, -6.0F, -13.0F, 88.0F, 20.0F, 27.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-55.0F, 0.0F, -50.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r148 = roots8.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(0, 288).addBox(-74.0F, -8.0F, -15.0F, 88.0F, 22.0F, 29.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.6545F, 0.0F));

		PartDefinition flower7 = roots8.addOrReplaceChild("flower7", CubeListBuilder.create(), PartPose.offsetAndRotation(-32.0F, -7.0F, -10.0F, -0.5723F, -0.453F, -0.2303F));

		PartDefinition cube_r149 = flower7.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(1, 6).addBox(-11.25F, -12.0F, -7.0F, 0.0F, 12.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, -8.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r150 = flower7.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(1, 6).addBox(0.0F, -12.0F, 4.25F, 0.0F, 12.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, -8.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r151 = flower7.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(16, 16).addBox(-16.0F, 0.0F, -16.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r152 = flower7.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(0, 0).addBox(-16.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r153 = flower7.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(32, 0).addBox(0.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition cube_r154 = flower7.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(48, 16).addBox(-16.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition flower8 = roots8.addOrReplaceChild("flower8", CubeListBuilder.create(), PartPose.offsetAndRotation(-113.0F, -5.0F, -91.0F, 0.0F, -0.5236F, -0.4363F));

		PartDefinition cube_r155 = flower8.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(1, 6).addBox(-11.25F, -12.0F, -7.0F, 0.0F, 12.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, -8.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r156 = flower8.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(1, 6).addBox(0.0F, -12.0F, 4.25F, 0.0F, 12.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, -8.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r157 = flower8.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(16, 16).addBox(-16.0F, 0.0F, -16.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r158 = flower8.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(0, 0).addBox(-16.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r159 = flower8.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(32, 0).addBox(0.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition cube_r160 = flower8.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(48, 16).addBox(-16.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition root5 = base.addOrReplaceChild("root5", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0F, 15.0F, -10.0F, 1.4971F, -0.0468F, 0.6999F));

		PartDefinition roots9 = root5.addOrReplaceChild("roots9", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.0F, 0.0F, -23.0F, 1.3803F, 0.9121F, 1.2341F));

		PartDefinition cube_r161 = roots9.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(808, 580).addBox(-14.0F, 2.0F, -13.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(88.3238F, 7.0F, -7.7795F, -0.148F, -0.2016F, 0.7616F));

		PartDefinition cube_r162 = roots9.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(808, 580).addBox(-14.0F, 2.0F, -13.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(55.3238F, 4.0F, -27.7795F, 0.8715F, 0.7934F, 0.7032F));

		PartDefinition cube_r163 = roots9.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(236, 290).addBox(-14.0F, -6.0F, -13.0F, 88.0F, 20.0F, 27.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.3238F, 0.0F, -1.7795F, 0.0F, 0.2182F, 0.0F));

		PartDefinition roots10 = root5.addOrReplaceChild("roots10", CubeListBuilder.create(), PartPose.offsetAndRotation(-17.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.8727F));

		PartDefinition cube_r164 = roots10.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(809, 580).addBox(-14.0F, 2.0F, -13.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(91.0F, 66.0F, -54.0F, -0.2034F, -0.401F, 0.2685F));

		PartDefinition cube_r165 = roots10.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(808, 580).addBox(-14.0F, 2.0F, -13.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(62.0F, -2.0F, -25.0F, 0.2155F, -0.4481F, 0.2647F));

		PartDefinition cube_r166 = roots10.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(808, 456).addBox(-14.0F, 2.0F, -13.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(74.0F, 70.0F, -127.0F, -0.4173F, 1.0075F, -0.3587F));

		PartDefinition cube_r167 = roots10.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(808, 580).addBox(-14.0F, 2.0F, -13.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(71.0F, 64.0F, -82.0F, 1.5708F, 1.4399F, 1.5708F));

		PartDefinition cube_r168 = roots10.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(0, 441).addBox(-14.0F, -6.0F, -13.0F, 88.0F, 20.0F, 27.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(55.0F, 13.0F, -50.0F, 0.7256F, 0.3326F, 1.2181F));

		PartDefinition cube_r169 = roots10.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(1, 288).addBox(-14.0F, -8.0F, -15.0F, 88.0F, 22.0F, 29.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.6545F, 0.0F));

		PartDefinition roots11 = root5.addOrReplaceChild("roots11", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.0F, 42.0F, 24.0F, -1.9317F, 0.5536F, 0.7948F));

		PartDefinition cube_r170 = roots11.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(808, 580).addBox(-14.0F, 2.0F, -13.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(88.3238F, 7.0F, -7.7795F, -0.148F, -0.2016F, 0.7616F));

		PartDefinition cube_r171 = roots11.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(844, 455).addBox(5.0F, -4.75F, -7.5F, 29.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(74.3015F, 31.6184F, -53.481F, 0.7716F, 0.8894F, 0.5695F));

		PartDefinition cube_r172 = roots11.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(808, 580).addBox(-14.0F, 2.0F, -13.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(55.3238F, 4.0F, -27.7795F, 0.8715F, 0.7934F, 0.7032F));

		PartDefinition cube_r173 = roots11.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(236, 290).addBox(-14.0F, -6.0F, -13.0F, 88.0F, 20.0F, 27.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.3238F, 0.0F, -1.7795F, 0.0F, 0.2182F, 0.0F));

		PartDefinition roots12 = root5.addOrReplaceChild("roots12", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.0F, -28.0F, 24.0F, -1.2885F, -0.2249F, 0.4229F));

		PartDefinition cube_r174 = roots12.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(808, 580).addBox(-14.0F, 2.0F, -13.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(88.3238F, 7.0F, -7.7795F, -0.148F, -0.2016F, 0.7616F));

		PartDefinition cube_r175 = roots12.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(808, 580).addBox(-14.0F, 2.0F, -13.0F, 61.0F, 12.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(55.3238F, 4.0F, -27.7795F, 0.8715F, 0.7934F, 0.7032F));

		PartDefinition cube_r176 = roots12.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(236, 290).addBox(-14.0F, -6.0F, -13.0F, 88.0F, 20.0F, 27.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.3238F, 0.0F, -1.7795F, 0.0F, 0.2182F, 0.0F));

		PartDefinition bodies = base.addOrReplaceChild("bodies", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition body1 = bodies.addOrReplaceChild("body1", CubeListBuilder.create(), PartPose.offsetAndRotation(43.81F, -94.6555F, 61.8738F, -2.2715F, -0.2011F, -1.1429F));

		PartDefinition Leg_r1 = body1.addOrReplaceChild("Leg_r1", CubeListBuilder.create().texOffs(493, 19).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1597F, 0.7638F, 0.5852F));

		PartDefinition Arm_r1 = body1.addOrReplaceChild("Arm_r1", CubeListBuilder.create().texOffs(493, 19).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2365F, -5.5182F, 2.9F, 0.0232F, 0.8265F, 0.2967F));

		PartDefinition Arm_r2 = body1.addOrReplaceChild("Arm_r2", CubeListBuilder.create().texOffs(493, 19).addBox(-0.6481F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, 0.0163F, -0.2642F, 0.2753F));

		PartDefinition TorsoBase_r1 = body1.addOrReplaceChild("TorsoBase_r1", CubeListBuilder.create().texOffs(493, 19).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.724F, 0.1286F, 0.4614F, 0.5318F));

		PartDefinition TorsoTop_r1 = body1.addOrReplaceChild("TorsoTop_r1", CubeListBuilder.create().texOffs(493, 19).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(493, 19).addBox(-14.0F, -5.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r1 = body1.addOrReplaceChild("Jaw_r1", CubeListBuilder.create().texOffs(493, 19).addBox(-0.752F, -4.9611F, -4.1134F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.1819F, -2.6742F, 8.0896F, 0.1692F, 0.2135F, 0.7249F));

		PartDefinition body2 = bodies.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(70.6727F, -78.25F, 29.2967F, 0.3487F, -1.0376F, 0.5965F));

		PartDefinition Leg_r2 = body2.addOrReplaceChild("Leg_r2", CubeListBuilder.create().texOffs(493, 19).addBox(-1.5F, -4.75F, 0.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4423F, 0.867F, 2.4473F, 0.3488F, 0.0149F, -0.041F));

		PartDefinition Leg_r3 = body2.addOrReplaceChild("Leg_r3", CubeListBuilder.create().texOffs(493, 19).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.218F, -0.0094F, -0.0426F));

		PartDefinition Arm_r3 = body2.addOrReplaceChild("Arm_r3", CubeListBuilder.create().texOffs(493, 19).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r1 = body2.addOrReplaceChild("Head_r1", CubeListBuilder.create().texOffs(493, 19).addBox(-4.0F, -2.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9319F, -17.8684F, -2.7962F, 0.2921F, 0.0905F, 0.2751F));

		PartDefinition TorsoTop_r2 = body2.addOrReplaceChild("TorsoTop_r2", CubeListBuilder.create().texOffs(493, 19).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r2 = body2.addOrReplaceChild("TorsoBase_r2", CubeListBuilder.create().texOffs(493, 19).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body3 = bodies.addOrReplaceChild("body3", CubeListBuilder.create(), PartPose.offsetAndRotation(19.8875F, -47.0222F, 83.4909F, 0.9599F, 0.0F, -2.138F));

		PartDefinition TorsoBase_r3 = body3.addOrReplaceChild("TorsoBase_r3", CubeListBuilder.create().texOffs(493, 19).addBox(-3.0F, -0.5F, -4.0F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6797F, -3.274F, 1.5314F, -0.2616F, 0.0113F, 1.0893F));

		PartDefinition TorsoBottom_r1 = body3.addOrReplaceChild("TorsoBottom_r1", CubeListBuilder.create().texOffs(493, 19).addBox(-8.8585F, -0.6963F, -4.0213F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, 1.187F, -1.0061F, -0.6379F, -1.0548F, 1.7291F));

		PartDefinition TorsoBottom_r2 = body3.addOrReplaceChild("TorsoBottom_r2", CubeListBuilder.create().texOffs(493, 19).addBox(-10.0F, -2.25F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, 3.3286F, 2.3866F, -0.0283F, -0.1085F, 0.4234F));

		PartDefinition Head_r2 = body3.addOrReplaceChild("Head_r2", CubeListBuilder.create().texOffs(493, 19).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, 3.3286F, 2.3866F, -0.6455F, 0.4072F, 0.0777F));

		PartDefinition body4 = bodies.addOrReplaceChild("body4", CubeListBuilder.create(), PartPose.offsetAndRotation(51.7312F, -123.9627F, 52.9424F, -1.8782F, 0.3045F, -0.5879F));

		PartDefinition Leg_r4 = body4.addOrReplaceChild("Leg_r4", CubeListBuilder.create().texOffs(493, 19).addBox(-1.1031F, -0.7548F, -1.73F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.4672F, 2.2911F, 5.6196F, -0.1597F, -0.7638F, 0.5852F));

		PartDefinition Arm_r4 = body4.addOrReplaceChild("Arm_r4", CubeListBuilder.create().texOffs(493, 19).addBox(-0.5219F, -0.4371F, -1.2876F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7693F, -3.2271F, 2.7196F, -0.0232F, -0.8265F, 0.2967F));

		PartDefinition Arm_r5 = body4.addOrReplaceChild("Arm_r5", CubeListBuilder.create().texOffs(493, 19).addBox(-0.6481F, -1.3468F, -1.5882F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.283F, -0.6274F, -6.7458F, -0.0163F, 0.2642F, 0.2753F));

		PartDefinition TorsoBase_r4 = body4.addOrReplaceChild("TorsoBase_r4", CubeListBuilder.create().texOffs(493, 19).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.376F, 1.0111F, 1.8956F, -0.1286F, -0.4614F, 0.5318F));

		PartDefinition TorsoTop_r3 = body4.addOrReplaceChild("TorsoTop_r3", CubeListBuilder.create().texOffs(493, 19).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(493, 19).addBox(-14.0F, -5.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4072F, 1.6966F, 0.4934F, -0.0177F, -0.4775F, 0.2877F));

		PartDefinition Jaw_r2 = body4.addOrReplaceChild("Jaw_r2", CubeListBuilder.create().texOffs(493, 19).addBox(-0.752F, -4.9611F, -3.8866F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7146F, -0.3831F, -2.47F, -0.1692F, -0.2135F, 0.7249F));

		PartDefinition body5 = bodies.addOrReplaceChild("body5", CubeListBuilder.create().texOffs(493, 19).addBox(-4.0F, -3.0F, -2.0F, 8.0F, 5.0F, 7.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(85.0F, -122.0F, 20.0F, -0.8228F, -0.3973F, 1.8607F));

		PartDefinition cube_r177 = body5.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(493, 19).addBox(-3.0F, -2.5F, -7.0F, 6.0F, 4.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.1309F, -0.1745F, 0.0F));

		PartDefinition body5leg = body5.addOrReplaceChild("body5leg", CubeListBuilder.create().texOffs(493, 19).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, 0.0F, 0.5F, 0.3054F, 0.0F, -1.2654F));

		PartDefinition cube_r178 = body5leg.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(493, 19).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.05F)), PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, -0.8248F, -0.0964F, -0.0887F));

		PartDefinition body5leg2 = body5.addOrReplaceChild("body5leg2", CubeListBuilder.create().texOffs(493, 19).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, 0.0F, 0.5F, -1.0472F, 0.0F, 1.3963F));

		PartDefinition cube_r179 = body5leg2.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(493, 19).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.05F)), PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, -0.7289F, -0.2651F, 0.2298F));

		PartDefinition body5head = body5.addOrReplaceChild("body5head", CubeListBuilder.create().texOffs(493, 19).addBox(-4.0F, -4.0F, -1.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.25F, 5.0F, 0.3796F, -0.0854F, -1.2254F));

		PartDefinition cube_r180 = body5head.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(493, 19).addBox(-4.0F, 0.0F, 0.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, -1.0F, -0.5824F, -0.1084F, -0.5133F));

		PartDefinition body6 = bodies.addOrReplaceChild("body6", CubeListBuilder.create(), PartPose.offsetAndRotation(64.0F, -118.4207F, 39.6424F, 0.9599F, 0.7854F, 0.0F));

		PartDefinition Arm_r6 = body6.addOrReplaceChild("Arm_r6", CubeListBuilder.create().texOffs(493, 19).addBox(-1.081F, -2.3302F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.457F, -0.9938F, 2.204F, 1.6609F, -0.5587F, -1.5066F));

		PartDefinition TorsoBase_r5 = body6.addOrReplaceChild("TorsoBase_r5", CubeListBuilder.create().texOffs(493, 19).addBox(-3.5F, -2.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, -2.2954F, 0.4741F, 0.461F, -0.0476F));

		PartDefinition TorsoTop_r4 = body6.addOrReplaceChild("TorsoTop_r4", CubeListBuilder.create().texOffs(493, 19).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r3 = body6.addOrReplaceChild("Head_r3", CubeListBuilder.create().texOffs(493, 19).addBox(-4.5F, -4.75F, -4.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, 7.4599F, 1.2101F, -0.0972F, 0.2852F));

		PartDefinition body7 = bodies.addOrReplaceChild("body7", CubeListBuilder.create(), PartPose.offsetAndRotation(30.516F, -69.5898F, 74.7496F, -0.1676F, -0.8932F, 0.3988F));

		PartDefinition Leg_r5 = body7.addOrReplaceChild("Leg_r5", CubeListBuilder.create().texOffs(493, 19).addBox(-1.5F, -4.75F, 0.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4366F, 9.2068F, 1.7609F, 0.3488F, 0.0149F, -0.041F));

		PartDefinition Leg_r6 = body7.addOrReplaceChild("Leg_r6", CubeListBuilder.create().texOffs(493, 19).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.523F, 5.0385F, -2.4364F, -0.218F, -0.0094F, -0.0426F));

		PartDefinition Arm_r7 = body7.addOrReplaceChild("Arm_r7", CubeListBuilder.create().texOffs(493, 19).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2342F, -6.4446F, 2.8873F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r4 = body7.addOrReplaceChild("Head_r4", CubeListBuilder.create().texOffs(493, 19).addBox(-6.0F, -2.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9375F, -9.5286F, -3.4826F, 0.237F, 0.1945F, -0.1077F));

		PartDefinition TorsoTop_r5 = body7.addOrReplaceChild("TorsoTop_r5", CubeListBuilder.create().texOffs(493, 19).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0056F, -0.6602F, -0.6864F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r6 = body7.addOrReplaceChild("TorsoBase_r6", CubeListBuilder.create().texOffs(493, 19).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4944F, 3.3398F, -0.1864F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body8 = bodies.addOrReplaceChild("body8", CubeListBuilder.create(), PartPose.offsetAndRotation(-49.1125F, -97.6668F, 49.6328F, -1.0769F, 0.4703F, -1.3315F));

		PartDefinition TorsoBase_r7 = body8.addOrReplaceChild("TorsoBase_r7", CubeListBuilder.create().texOffs(493, 19).addBox(-3.0F, -2.5F, -4.0F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6797F, 3.274F, 1.5314F, 0.2559F, -0.056F, -0.8362F));

		PartDefinition TorsoTop_r6 = body8.addOrReplaceChild("TorsoTop_r6", CubeListBuilder.create().texOffs(493, 19).addBox(-8.8585F, -2.3037F, -4.0213F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.2192F, -0.7048F, -2.5364F));

		PartDefinition TorsoTop_r7 = body8.addOrReplaceChild("TorsoTop_r7", CubeListBuilder.create().texOffs(493, 19).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r5 = body8.addOrReplaceChild("Head_r5", CubeListBuilder.create().texOffs(493, 19).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.6455F, 0.4072F, -0.0777F));

		PartDefinition body33 = bodies.addOrReplaceChild("body33", CubeListBuilder.create(), PartPose.offsetAndRotation(-81.6177F, -73.4885F, 16.952F, -0.6109F, 0.3927F, -3.1416F));

		PartDefinition Leg_r7 = body33.addOrReplaceChild("Leg_r7", CubeListBuilder.create().texOffs(493, 19).addBox(-1.5F, -1.0F, -5.0F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.8159F, 2.3674F, -1.5033F, -2.5447F, 0.613F, -1.6654F));

		PartDefinition TorsoBase_r8 = body33.addOrReplaceChild("TorsoBase_r8", CubeListBuilder.create().texOffs(493, 19).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9599F, 1.6167F, 3.4316F, -0.9443F, 0.4081F, 0.0114F));

		PartDefinition Arm_r8 = body33.addOrReplaceChild("Arm_r8", CubeListBuilder.create().texOffs(493, 19).addBox(-1.919F, -2.3303F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.3317F, -2.1134F, -1.0678F, -0.4749F, -0.0861F, -0.0821F));

		PartDefinition Arm_r9 = body33.addOrReplaceChild("Arm_r9", CubeListBuilder.create().texOffs(493, 19).addBox(-1.9496F, -0.9033F, -7.8252F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3079F, -3.3228F, -3.853F, -0.6895F, 0.5305F, 0.4982F));

		PartDefinition TorsoTop_r8 = body33.addOrReplaceChild("TorsoTop_r8", CubeListBuilder.create().texOffs(493, 19).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8748F, -1.1196F, -0.8638F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition Head_r6 = body33.addOrReplaceChild("Head_r6", CubeListBuilder.create().texOffs(493, 19).addBox(-3.7022F, -0.41F, -3.6522F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.13F, -4.0992F, -2.9916F, -2.6335F, 0.6629F, -0.1841F));

		PartDefinition body34 = bodies.addOrReplaceChild("body34", CubeListBuilder.create(), PartPose.offsetAndRotation(-47.19F, -126.6555F, 53.8738F, -0.8941F, -0.2394F, -1.9768F));

		PartDefinition Leg_r8 = body34.addOrReplaceChild("Leg_r8", CubeListBuilder.create().texOffs(493, 19).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1597F, 0.7638F, 0.5852F));

		PartDefinition Arm_r10 = body34.addOrReplaceChild("Arm_r10", CubeListBuilder.create().texOffs(493, 19).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2365F, -5.5182F, 2.9F, 0.2947F, 0.7844F, 0.6709F));

		PartDefinition Arm_r11 = body34.addOrReplaceChild("Arm_r11", CubeListBuilder.create().texOffs(493, 19).addBox(-0.6481F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, 0.0163F, -0.2642F, 0.2753F));

		PartDefinition TorsoBase_r9 = body34.addOrReplaceChild("TorsoBase_r9", CubeListBuilder.create().texOffs(493, 19).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.724F, 0.1286F, 0.4614F, 0.5318F));

		PartDefinition TorsoTop_r9 = body34.addOrReplaceChild("TorsoTop_r9", CubeListBuilder.create().texOffs(493, 19).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(493, 19).addBox(-14.0F, -5.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r3 = body34.addOrReplaceChild("Jaw_r3", CubeListBuilder.create().texOffs(493, 19).addBox(-0.752F, -4.9611F, -4.1134F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.1819F, -2.6742F, 8.0896F, 0.1692F, 0.2135F, 0.7249F));

		PartDefinition body35 = bodies.addOrReplaceChild("body35", CubeListBuilder.create().texOffs(493, 19).addBox(-1.0F, -3.0F, -2.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-26.4523F, -92.9177F, 71.0F, -1.5708F, -0.7854F, 0.0F));

		PartDefinition Leg_r9 = body35.addOrReplaceChild("Leg_r9", CubeListBuilder.create().texOffs(493, 19).addBox(-4.0F, -1.5F, -1.5F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3241F, 0.8525F, 2.1658F, -0.0088F, 0.4082F, -0.6342F));

		PartDefinition Head_r7 = body35.addOrReplaceChild("Head_r7", CubeListBuilder.create().texOffs(493, 19).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.365F, 1.0059F, -4.1978F, 0.1344F, 0.0263F, -0.1684F));

		PartDefinition Arm_r12 = body35.addOrReplaceChild("Arm_r12", CubeListBuilder.create().texOffs(493, 19).addBox(-1.5F, -1.5F, -0.5F, 3.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.6785F, -2.7301F, -5.7825F, 0.2187F, -0.6429F, -0.1325F));

		PartDefinition TorsoTop_r10 = body35.addOrReplaceChild("TorsoTop_r10", CubeListBuilder.create().texOffs(493, 19).addBox(-4.25F, -1.25F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, -1.5F, -7.0F, 0.0699F, 0.2698F, -0.4077F));

		PartDefinition body44 = bodies.addOrReplaceChild("body44", CubeListBuilder.create(), PartPose.offsetAndRotation(-81.6177F, -73.4885F, -17.048F, -0.6109F, 1.9199F, -3.1416F));

		PartDefinition Leg_r10 = body44.addOrReplaceChild("Leg_r10", CubeListBuilder.create().texOffs(493, 19).addBox(-1.5F, -1.0F, -5.0F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.8159F, 2.3674F, -1.5033F, -2.5447F, 0.613F, -1.6654F));

		PartDefinition TorsoBase_r10 = body44.addOrReplaceChild("TorsoBase_r10", CubeListBuilder.create().texOffs(493, 19).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2099F, 1.6167F, 2.6816F, -1.0752F, 0.4081F, 0.0114F));

		PartDefinition Arm_r13 = body44.addOrReplaceChild("Arm_r13", CubeListBuilder.create().texOffs(493, 19).addBox(-1.919F, -2.3303F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.3317F, -2.1134F, -1.0678F, -0.4749F, -0.0861F, -0.0821F));

		PartDefinition Arm_r14 = body44.addOrReplaceChild("Arm_r14", CubeListBuilder.create().texOffs(493, 19).addBox(-1.9496F, -0.9033F, -7.8252F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3079F, -3.3228F, -3.853F, -0.6895F, 0.5305F, 0.4982F));

		PartDefinition TorsoTop_r11 = body44.addOrReplaceChild("TorsoTop_r11", CubeListBuilder.create().texOffs(493, 19).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8748F, -1.1196F, -0.8638F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition Head_r8 = body44.addOrReplaceChild("Head_r8", CubeListBuilder.create().texOffs(493, 19).addBox(-3.7022F, -0.41F, -3.6522F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.13F, -4.0992F, -2.9916F, -2.6335F, 0.6629F, -0.1841F));

		PartDefinition body45 = bodies.addOrReplaceChild("body45", CubeListBuilder.create(), PartPose.offsetAndRotation(-41.19F, -99.6555F, -60.1262F, -0.8941F, 2.2477F, -1.9768F));

		PartDefinition Leg_r11 = body45.addOrReplaceChild("Leg_r11", CubeListBuilder.create().texOffs(493, 19).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1597F, 0.7638F, 0.5852F));

		PartDefinition Arm_r15 = body45.addOrReplaceChild("Arm_r15", CubeListBuilder.create().texOffs(493, 19).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2365F, -5.5182F, 2.9F, 0.2947F, 0.7844F, 0.6709F));

		PartDefinition Arm_r16 = body45.addOrReplaceChild("Arm_r16", CubeListBuilder.create().texOffs(493, 19).addBox(-0.6481F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, 0.0163F, -0.2642F, 0.2753F));

		PartDefinition TorsoBase_r11 = body45.addOrReplaceChild("TorsoBase_r11", CubeListBuilder.create().texOffs(493, 19).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.724F, 0.1286F, 0.4614F, 0.5318F));

		PartDefinition TorsoTop_r12 = body45.addOrReplaceChild("TorsoTop_r12", CubeListBuilder.create().texOffs(493, 19).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(493, 19).addBox(-14.0F, -5.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r4 = body45.addOrReplaceChild("Jaw_r4", CubeListBuilder.create().texOffs(493, 19).addBox(-0.752F, -4.9611F, -4.1134F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.1819F, -2.6742F, 8.0896F, 0.1692F, 0.2135F, 0.7249F));

		PartDefinition body46 = bodies.addOrReplaceChild("body46", CubeListBuilder.create(), PartPose.offsetAndRotation(-26.0F, -63.4207F, -74.3576F, 0.9599F, 0.7854F, 0.0F));

		PartDefinition Arm_r17 = body46.addOrReplaceChild("Arm_r17", CubeListBuilder.create().texOffs(493, 19).addBox(-1.081F, -2.3302F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, -0.9938F, 2.204F, 1.6609F, -0.5587F, -1.5066F));

		PartDefinition TorsoBase_r12 = body46.addOrReplaceChild("TorsoBase_r12", CubeListBuilder.create().texOffs(493, 19).addBox(-3.5F, -2.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, -2.2954F, 0.4741F, 0.461F, -0.0476F));

		PartDefinition TorsoTop_r13 = body46.addOrReplaceChild("TorsoTop_r13", CubeListBuilder.create().texOffs(493, 19).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r9 = body46.addOrReplaceChild("Head_r9", CubeListBuilder.create().texOffs(493, 19).addBox(-4.5F, -4.75F, -4.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, 7.4599F, 1.2101F, -0.0972F, 0.2852F));

		PartDefinition body47 = bodies.addOrReplaceChild("body47", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.484F, -122.5898F, -79.2504F, 1.1842F, 0.5884F, -3.0218F));

		PartDefinition Leg_r12 = body47.addOrReplaceChild("Leg_r12", CubeListBuilder.create().texOffs(493, 19).addBox(-1.5F, -4.75F, 0.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4366F, 9.2068F, 1.7609F, 0.3488F, 0.0149F, -0.041F));

		PartDefinition Leg_r13 = body47.addOrReplaceChild("Leg_r13", CubeListBuilder.create().texOffs(493, 19).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.523F, 5.0385F, -2.4364F, -0.218F, -0.0094F, -0.0426F));

		PartDefinition Arm_r18 = body47.addOrReplaceChild("Arm_r18", CubeListBuilder.create().texOffs(493, 19).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2342F, -6.4446F, 2.8873F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r10 = body47.addOrReplaceChild("Head_r10", CubeListBuilder.create().texOffs(493, 19).addBox(-6.0F, -2.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9375F, -9.5286F, -3.4826F, 0.237F, 0.1945F, -0.1077F));

		PartDefinition TorsoTop_r14 = body47.addOrReplaceChild("TorsoTop_r14", CubeListBuilder.create().texOffs(493, 19).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0056F, -0.6602F, -0.6864F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r13 = body47.addOrReplaceChild("TorsoBase_r13", CubeListBuilder.create().texOffs(493, 19).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4944F, 3.3398F, -0.1864F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body64 = bodies.addOrReplaceChild("body64", CubeListBuilder.create().texOffs(493, 19).addBox(-1.0F, -3.0F, -2.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(37.5477F, -97.9177F, -66.0F, 1.5708F, -1.0908F, 0.0F));

		PartDefinition Leg_r14 = body64.addOrReplaceChild("Leg_r14", CubeListBuilder.create().texOffs(493, 19).addBox(-4.0F, -1.5F, -1.5F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.3241F, -0.1475F, 2.1658F, 0.0663F, 0.4031F, -0.4443F));

		PartDefinition Head_r11 = body64.addOrReplaceChild("Head_r11", CubeListBuilder.create().texOffs(493, 19).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.365F, 1.0059F, -4.1978F, 0.1344F, 0.0263F, -0.1684F));

		PartDefinition Arm_r19 = body64.addOrReplaceChild("Arm_r19", CubeListBuilder.create().texOffs(493, 19).addBox(-1.5F, -1.5F, -0.5F, 3.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.6785F, -2.7301F, -5.7825F, 0.2187F, -0.6429F, -0.1325F));

		PartDefinition TorsoTop_r15 = body64.addOrReplaceChild("TorsoTop_r15", CubeListBuilder.create().texOffs(493, 19).addBox(-4.25F, -1.25F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, -1.5F, -7.0F, 0.0699F, 0.2698F, -0.4077F));

		PartDefinition body65 = bodies.addOrReplaceChild("body65", CubeListBuilder.create(), PartPose.offsetAndRotation(82.9227F, -68.4959F, -23.2789F, 0.829F, 2.3562F, 0.0F));

		PartDefinition TorsoBase_r14 = body65.addOrReplaceChild("TorsoBase_r14", CubeListBuilder.create().texOffs(493, 19).addBox(-3.0F, -2.5F, -3.25F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8042F, -2.1988F, 3.3066F, 0.7795F, 0.461F, -0.0476F));

		PartDefinition Arm_r20 = body65.addOrReplaceChild("Arm_r20", CubeListBuilder.create().texOffs(493, 19).addBox(-1.919F, -0.6698F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.457F, 0.9938F, -2.204F, 1.0611F, -0.2558F, -0.192F));

		PartDefinition Arm_r21 = body65.addOrReplaceChild("Arm_r21", CubeListBuilder.create().texOffs(493, 19).addBox(0.0019F, -1.9253F, -1.1123F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2454F, 2.6507F, -4.0053F, 0.3089F, 0.9815F, 0.0943F));

		PartDefinition TorsoBottom_r3 = body65.addOrReplaceChild("TorsoBottom_r3", CubeListBuilder.create().texOffs(493, 19).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r12 = body65.addOrReplaceChild("Head_r12", CubeListBuilder.create().texOffs(493, 19).addBox(-3.5F, -3.25F, -3.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1049F, 3.9697F, -7.4599F, 1.2101F, -0.0972F, 0.2852F));

		PartDefinition Body66 = bodies.addOrReplaceChild("Body66", CubeListBuilder.create(), PartPose.offsetAndRotation(75.225F, -83.5004F, -31.5238F, -1.5708F, 0.0F, 0.0F));

		PartDefinition Arm_r22 = Body66.addOrReplaceChild("Arm_r22", CubeListBuilder.create().texOffs(493, 19).addBox(-2.6989F, -1.3885F, -0.7522F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8291F, 2.1266F, -2.0948F, -0.1321F, 0.6937F, -0.6672F));

		PartDefinition Arm_r23 = Body66.addOrReplaceChild("Arm_r23", CubeListBuilder.create().texOffs(493, 19).addBox(-0.9834F, -1.2395F, -0.99F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.33F, -0.0543F, -8.3035F, -2.845F, -0.717F, 2.6241F));

		PartDefinition TorsoTop_r16 = Body66.addOrReplaceChild("TorsoTop_r16", CubeListBuilder.create().texOffs(493, 19).addBox(-3.6473F, -2.7889F, -1.0111F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.885F, -4.8781F, -1.2293F, -0.4207F, 1.4447F, -1.2856F));

		PartDefinition TorsoTop_r17 = Body66.addOrReplaceChild("TorsoTop_r17", CubeListBuilder.create().texOffs(493, 19).addBox(-3.5F, -2.0F, -3.5F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5228F, -2.6983F, 0.7538F, 0.7071F, 0.6554F, -0.1855F));

		PartDefinition TorsoBottom_r4 = Body66.addOrReplaceChild("TorsoBottom_r4", CubeListBuilder.create().texOffs(493, 19).addBox(-4.0F, -2.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4556F, 0.0F, -3.7013F, 0.358F, 0.6554F, -0.1855F));

		PartDefinition body67 = bodies.addOrReplaceChild("body67", CubeListBuilder.create(), PartPose.offsetAndRotation(27.6058F, -115.0265F, -74.9049F, -0.0873F, 0.9599F, 0.2618F));

		PartDefinition Leg_r15 = body67.addOrReplaceChild("Leg_r15", CubeListBuilder.create().texOffs(493, 19).addBox(-1.6379F, -0.8419F, -1.5864F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4095F, -3.5211F, 3.0704F, 0.2978F, -0.1848F, 0.5394F));

		PartDefinition Leg_r16 = body67.addOrReplaceChild("Leg_r16", CubeListBuilder.create().texOffs(493, 19).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.211F, 0.056F, 0.2559F));

		PartDefinition Arm_r24 = body67.addOrReplaceChild("Arm_r24", CubeListBuilder.create().texOffs(493, 19).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r13 = body67.addOrReplaceChild("Head_r13", CubeListBuilder.create().texOffs(493, 19).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.167F, -16.9397F, -2.5094F, -1.8953F, -1.1912F, 2.0859F));

		PartDefinition TorsoTop_r18 = body67.addOrReplaceChild("TorsoTop_r18", CubeListBuilder.create().texOffs(493, 19).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r15 = body67.addOrReplaceChild("TorsoBase_r15", CubeListBuilder.create().texOffs(493, 19).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body68 = bodies.addOrReplaceChild("body68", CubeListBuilder.create(), PartPose.offsetAndRotation(55.0F, -119.0F, -50.0F, 2.3595F, 0.7887F, 2.1909F));

		PartDefinition cube_r181 = body68.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(493, 19).addBox(-4.0F, 0.0F, -2.5F, 8.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1304F, 0.0114F, 0.0865F));

		PartDefinition cube_r182 = body68.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(493, 19).addBox(-4.5F, -6.0F, -3.0F, 9.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3054F, 0.0F, 0.0F));

		PartDefinition body68head = body68.addOrReplaceChild("body68head", CubeListBuilder.create().texOffs(493, 19).addBox(-4.0F, -9.0F, -5.0F, 8.0F, 9.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(493, 19).addBox(-4.0F, 0.0F, -5.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, -2.0F, -0.3054F, 0.0F, 0.0F));

		PartDefinition body68arm = body68.addOrReplaceChild("body68arm", CubeListBuilder.create().texOffs(493, 19).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -5.0F, -1.0F, -2.6659F, -0.2751F, 0.3431F));

		PartDefinition cube_r183 = body68arm.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(493, 19).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 7.0F, 0.0F, -0.3491F, 0.0F, 0.0F));

		PartDefinition body68arm2 = body68.addOrReplaceChild("body68arm2", CubeListBuilder.create().texOffs(493, 19).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -5.0F, -1.0F, 1.4266F, 1.2624F, 3.0914F));

		PartDefinition cube_r184 = body68arm2.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(493, 19).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 7.0F, 0.0F, -1.0435F, -0.1133F, -0.0657F));

		PartDefinition body68leg = body68.addOrReplaceChild("body68leg", CubeListBuilder.create().texOffs(493, 19).addBox(-1.0F, -1.0F, -2.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 4.0F, 0.0F, -0.2618F, 0.0F, -0.6981F));

		PartDefinition cube_r185 = body68leg.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(493, 19).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.5F, 6.0F, 0.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition body68leg2 = body68.addOrReplaceChild("body68leg2", CubeListBuilder.create().texOffs(493, 19).addBox(-2.0F, -1.0F, -2.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 4.0F, 0.0F, 0.1555F, -0.1536F, 0.7734F));

		PartDefinition cube_r186 = body68leg2.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(493, 19).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-0.5F, 6.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition details = base.addOrReplaceChild("details", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bodycube = details.addOrReplaceChild("bodycube", CubeListBuilder.create().texOffs(460, 1).addBox(-11.0F, -11.0F, -11.0F, 22.0F, 22.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(30.0F, -109.0F, 68.0F, -0.3491F, 0.0F, 0.829F));

		PartDefinition body9 = bodycube.addOrReplaceChild("body9", CubeListBuilder.create(), PartPose.offsetAndRotation(4.81F, -11.6555F, -6.1262F, 0.0F, 0.0F, -0.2618F));

		PartDefinition Leg_r17 = body9.addOrReplaceChild("Leg_r17", CubeListBuilder.create().texOffs(460, 1).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1597F, 0.7638F, 0.5852F));

		PartDefinition Arm_r25 = body9.addOrReplaceChild("Arm_r25", CubeListBuilder.create().texOffs(460, 1).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2365F, -5.5182F, 2.9F, 0.0232F, 0.8265F, 0.2967F));

		PartDefinition Arm_r26 = body9.addOrReplaceChild("Arm_r26", CubeListBuilder.create().texOffs(460, 1).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, 0.0163F, -0.2642F, 0.2753F));

		PartDefinition TorsoBase_r16 = body9.addOrReplaceChild("TorsoBase_r16", CubeListBuilder.create().texOffs(460, 1).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.724F, 0.1286F, 0.4614F, 0.5318F));

		PartDefinition TorsoTop_r19 = body9.addOrReplaceChild("TorsoTop_r19", CubeListBuilder.create().texOffs(460, 1).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(460, 1).addBox(-14.0F, -5.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r5 = body9.addOrReplaceChild("Jaw_r5", CubeListBuilder.create().texOffs(460, 1).addBox(-0.752F, -4.9611F, -4.1134F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.1819F, -2.6742F, 8.0896F, 0.1692F, 0.2135F, 0.7249F));

		PartDefinition body10 = bodycube.addOrReplaceChild("body10", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.1125F, 5.3332F, 8.6328F, -1.0769F, 0.4703F, -1.3315F));

		PartDefinition TorsoBase_r17 = body10.addOrReplaceChild("TorsoBase_r17", CubeListBuilder.create().texOffs(460, 1).addBox(-3.0F, -2.5F, -4.0F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6797F, 2.274F, 1.5314F, 0.2559F, -0.056F, -0.8362F));

		PartDefinition TorsoTop_r20 = body10.addOrReplaceChild("TorsoTop_r20", CubeListBuilder.create().texOffs(460, 1).addBox(-8.8585F, -2.3037F, -4.0213F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1324F, -0.1259F, -2.4979F));

		PartDefinition TorsoTop_r21 = body10.addOrReplaceChild("TorsoTop_r21", CubeListBuilder.create().texOffs(460, 1).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r14 = body10.addOrReplaceChild("Head_r14", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.6455F, 0.4072F, -0.0777F));

		PartDefinition body11 = bodycube.addOrReplaceChild("body11", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3273F, 6.75F, 8.2967F, -1.1037F, -1.3086F, 1.7832F));

		PartDefinition Leg_r18 = body11.addOrReplaceChild("Leg_r18", CubeListBuilder.create().texOffs(460, 1).addBox(-1.5F, -4.75F, 0.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4423F, 0.867F, 2.4473F, 0.3488F, 0.0149F, -0.041F));

		PartDefinition Leg_r19 = body11.addOrReplaceChild("Leg_r19", CubeListBuilder.create().texOffs(460, 1).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.218F, -0.0094F, -0.0426F));

		PartDefinition Arm_r27 = body11.addOrReplaceChild("Arm_r27", CubeListBuilder.create().texOffs(460, 1).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r15 = body11.addOrReplaceChild("Head_r15", CubeListBuilder.create().texOffs(460, 1).addBox(-7.9576F, -5.5095F, -3.4703F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0681F, -13.8684F, -2.7962F, 0.1564F, 0.2635F, -0.4592F));

		PartDefinition TorsoTop_r22 = body11.addOrReplaceChild("TorsoTop_r22", CubeListBuilder.create().texOffs(460, 1).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r18 = body11.addOrReplaceChild("TorsoBase_r18", CubeListBuilder.create().texOffs(460, 1).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body12 = bodycube.addOrReplaceChild("body12", CubeListBuilder.create(), PartPose.offsetAndRotation(8.662F, 8.5285F, -7.4026F, 0.0F, 0.0F, -3.1416F));

		PartDefinition TorsoBase_r19 = body12.addOrReplaceChild("TorsoBase_r19", CubeListBuilder.create().texOffs(460, 1).addBox(-5.6588F, -1.1658F, -4.3882F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6797F, 0.274F, 1.5314F, 0.228F, 0.1298F, -1.5559F));

		PartDefinition TorsoTop_r23 = body12.addOrReplaceChild("TorsoTop_r23", CubeListBuilder.create().texOffs(460, 1).addBox(-8.8585F, -2.3037F, -4.0213F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1368F, -0.3406F, -2.4406F));

		PartDefinition TorsoTop_r24 = body12.addOrReplaceChild("TorsoTop_r24", CubeListBuilder.create().texOffs(460, 1).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r16 = body12.addOrReplaceChild("Head_r16", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -2.3286F, 2.3866F, 0.4273F, 0.4072F, -0.0777F));

		PartDefinition body13 = bodycube.addOrReplaceChild("body13", CubeListBuilder.create(), PartPose.offsetAndRotation(11.0F, 0.5793F, 0.6424F, 2.6337F, -0.2875F, -1.6197F));

		PartDefinition Arm_r28 = body13.addOrReplaceChild("Arm_r28", CubeListBuilder.create().texOffs(460, 1).addBox(-1.081F, -2.3302F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, -0.9938F, 2.204F, 1.6609F, -0.5587F, -1.5066F));

		PartDefinition TorsoBase_r20 = body13.addOrReplaceChild("TorsoBase_r20", CubeListBuilder.create().texOffs(460, 1).addBox(-3.5F, -2.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, -2.2954F, 0.4741F, 0.461F, -0.0476F));

		PartDefinition TorsoTop_r25 = body13.addOrReplaceChild("TorsoTop_r25", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r17 = body13.addOrReplaceChild("Head_r17", CubeListBuilder.create().texOffs(460, 1).addBox(-4.5F, -4.75F, -4.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, 7.4599F, 1.2101F, -0.0972F, 0.2852F));

		PartDefinition body14 = bodycube.addOrReplaceChild("body14", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.8448F, 11.9794F, 0.14F, 0.3999F, 0.1796F, -0.3999F));

		PartDefinition Leg_r20 = body14.addOrReplaceChild("Leg_r20", CubeListBuilder.create().texOffs(460, 1).addBox(-0.336F, -1.8936F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8845F, -3.5592F, -4.5018F, -1.6261F, 0.9235F, 0.0354F));

		PartDefinition TorsoBase_r21 = body14.addOrReplaceChild("TorsoBase_r21", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -4.0F, -2.75F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8042F, -0.1988F, -4.3066F, -0.4485F, 0.4285F, 0.1972F));

		PartDefinition Arm_r29 = body14.addOrReplaceChild("Arm_r29", CubeListBuilder.create().texOffs(460, 1).addBox(-1.081F, -1.1697F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.457F, 0.9938F, 2.204F, 2.3868F, 0.3569F, 1.7879F));

		PartDefinition Arm_r30 = body14.addOrReplaceChild("Arm_r30", CubeListBuilder.create().texOffs(460, 1).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7504F, -0.4173F, 4.1598F, -0.8274F, 0.6507F, 0.0884F));

		PartDefinition TorsoBottom_r5 = body14.addOrReplaceChild("TorsoBottom_r5", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition body15 = bodycube.addOrReplaceChild("body15", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.3942F, 1.9735F, -8.9049F, 1.5645F, 1.2653F, 3.092F));

		PartDefinition Leg_r21 = body15.addOrReplaceChild("Leg_r21", CubeListBuilder.create().texOffs(460, 1).addBox(-1.6379F, -0.8419F, -1.5864F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4095F, -3.5211F, 3.0704F, 0.2978F, -0.1848F, 0.5394F));

		PartDefinition Leg_r22 = body15.addOrReplaceChild("Leg_r22", CubeListBuilder.create().texOffs(460, 1).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.211F, 0.056F, 0.2559F));

		PartDefinition Arm_r31 = body15.addOrReplaceChild("Arm_r31", CubeListBuilder.create().texOffs(460, 1).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r18 = body15.addOrReplaceChild("Head_r18", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.167F, -16.9397F, -2.5094F, -1.8953F, -1.1912F, 2.0859F));

		PartDefinition TorsoTop_r26 = body15.addOrReplaceChild("TorsoTop_r26", CubeListBuilder.create().texOffs(460, 1).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r22 = body15.addOrReplaceChild("TorsoBase_r22", CubeListBuilder.create().texOffs(460, 1).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body16 = bodycube.addOrReplaceChild("body16", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.0F, 7.0F, -3.0F, 1.0971F, 0.9275F, 0.9855F));

		PartDefinition Infected_body_r1 = body16.addOrReplaceChild("Infected_body_r1", CubeListBuilder.create().texOffs(460, 1).addBox(-3.0F, -1.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -11.0F, 0.0F, 0.9163F, 0.0F, 1.0472F));

		PartDefinition Infected_body_r2 = body16.addOrReplaceChild("Infected_body_r2", CubeListBuilder.create().texOffs(460, 1).addBox(-1.0F, 0.0F, -2.0F, 3.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -11.0F, 0.0F, 1.9248F, -0.1639F, -0.0602F));

		PartDefinition Infected_body_r3 = body16.addOrReplaceChild("Infected_body_r3", CubeListBuilder.create().texOffs(460, 1).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.4995F, -0.6925F, 0.8636F));

		PartDefinition Infected_body_r4 = body16.addOrReplaceChild("Infected_body_r4", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.0F, 0.0F, -0.7418F, 0.0F, -0.3054F));

		PartDefinition Infected_body_r5 = body16.addOrReplaceChild("Infected_body_r5", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, 4.0F, -2.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.0F, 0.0F, -0.1309F, 0.0F, 0.0873F));

		PartDefinition Infected_body_r6 = body16.addOrReplaceChild("Infected_body_r6", CubeListBuilder.create().texOffs(460, 1).addBox(-3.5F, -7.0F, -2.0F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.303F, 0.0393F, -0.1249F));

		PartDefinition bodycube2 = details.addOrReplaceChild("bodycube2", CubeListBuilder.create().texOffs(454, 0).addBox(-11.0F, -11.0F, -11.0F, 22.0F, 22.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-28.0F, -107.0F, 68.0F, -0.3491F, 0.0F, 0.829F));

		PartDefinition body17 = bodycube2.addOrReplaceChild("body17", CubeListBuilder.create(), PartPose.offsetAndRotation(4.81F, -11.6555F, -6.1262F, 0.0F, 0.0F, -0.2618F));

		PartDefinition Leg_r23 = body17.addOrReplaceChild("Leg_r23", CubeListBuilder.create().texOffs(454, 0).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1597F, 0.7638F, 0.5852F));

		PartDefinition Arm_r32 = body17.addOrReplaceChild("Arm_r32", CubeListBuilder.create().texOffs(454, 0).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2365F, -5.5182F, 2.9F, 0.0232F, 0.8265F, 0.2967F));

		PartDefinition Arm_r33 = body17.addOrReplaceChild("Arm_r33", CubeListBuilder.create().texOffs(454, 0).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, 0.0163F, -0.2642F, 0.2753F));

		PartDefinition TorsoBase_r23 = body17.addOrReplaceChild("TorsoBase_r23", CubeListBuilder.create().texOffs(454, 0).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.724F, 0.1286F, 0.4614F, 0.5318F));

		PartDefinition TorsoTop_r27 = body17.addOrReplaceChild("TorsoTop_r27", CubeListBuilder.create().texOffs(454, 0).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(454, 0).addBox(-14.0F, -5.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r6 = body17.addOrReplaceChild("Jaw_r6", CubeListBuilder.create().texOffs(454, 0).addBox(-0.752F, -4.9611F, -4.1134F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.1819F, -2.6742F, 8.0896F, 0.1692F, 0.2135F, 0.7249F));

		PartDefinition body18 = bodycube2.addOrReplaceChild("body18", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.1125F, 5.3332F, 8.6328F, -1.0769F, 0.4703F, -1.3315F));

		PartDefinition TorsoBase_r24 = body18.addOrReplaceChild("TorsoBase_r24", CubeListBuilder.create().texOffs(454, 0).addBox(-3.0F, -2.5F, -4.0F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6797F, 2.274F, 1.5314F, 0.2559F, -0.056F, -0.8362F));

		PartDefinition TorsoTop_r28 = body18.addOrReplaceChild("TorsoTop_r28", CubeListBuilder.create().texOffs(454, 0).addBox(-8.8585F, -2.3037F, -4.0213F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1324F, -0.1259F, -2.4979F));

		PartDefinition TorsoTop_r29 = body18.addOrReplaceChild("TorsoTop_r29", CubeListBuilder.create().texOffs(454, 0).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r19 = body18.addOrReplaceChild("Head_r19", CubeListBuilder.create().texOffs(454, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.6455F, 0.4072F, -0.0777F));

		PartDefinition body19 = bodycube2.addOrReplaceChild("body19", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3273F, 6.75F, 8.2967F, -1.1037F, -1.3086F, 1.7832F));

		PartDefinition Leg_r24 = body19.addOrReplaceChild("Leg_r24", CubeListBuilder.create().texOffs(454, 0).addBox(-1.5F, -4.75F, 0.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4423F, 0.867F, 2.4473F, 0.3488F, 0.0149F, -0.041F));

		PartDefinition Leg_r25 = body19.addOrReplaceChild("Leg_r25", CubeListBuilder.create().texOffs(454, 0).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.218F, -0.0094F, -0.0426F));

		PartDefinition Arm_r34 = body19.addOrReplaceChild("Arm_r34", CubeListBuilder.create().texOffs(454, 0).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r20 = body19.addOrReplaceChild("Head_r20", CubeListBuilder.create().texOffs(454, 0).addBox(-7.9576F, -5.5095F, -3.4703F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0681F, -13.8684F, -2.7962F, 0.1564F, 0.2635F, -0.4592F));

		PartDefinition TorsoTop_r30 = body19.addOrReplaceChild("TorsoTop_r30", CubeListBuilder.create().texOffs(454, 0).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r25 = body19.addOrReplaceChild("TorsoBase_r25", CubeListBuilder.create().texOffs(454, 0).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body20 = bodycube2.addOrReplaceChild("body20", CubeListBuilder.create(), PartPose.offsetAndRotation(8.662F, 8.5285F, -7.4026F, 0.0F, 0.0F, -3.1416F));

		PartDefinition TorsoBase_r26 = body20.addOrReplaceChild("TorsoBase_r26", CubeListBuilder.create().texOffs(454, 0).addBox(-5.6588F, -1.1658F, -4.3882F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6797F, 0.274F, 1.5314F, 0.228F, 0.1298F, -1.5559F));

		PartDefinition TorsoTop_r31 = body20.addOrReplaceChild("TorsoTop_r31", CubeListBuilder.create().texOffs(454, 0).addBox(-8.8585F, -2.3037F, -4.0213F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1368F, -0.3406F, -2.4406F));

		PartDefinition TorsoTop_r32 = body20.addOrReplaceChild("TorsoTop_r32", CubeListBuilder.create().texOffs(454, 0).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r21 = body20.addOrReplaceChild("Head_r21", CubeListBuilder.create().texOffs(454, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -2.3286F, 2.3866F, 0.4273F, 0.4072F, -0.0777F));

		PartDefinition body21 = bodycube2.addOrReplaceChild("body21", CubeListBuilder.create(), PartPose.offsetAndRotation(11.0F, 0.5793F, 0.6424F, 2.6337F, -0.2875F, -1.6197F));

		PartDefinition Arm_r35 = body21.addOrReplaceChild("Arm_r35", CubeListBuilder.create().texOffs(454, 0).addBox(-1.081F, -2.3302F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.457F, -0.9938F, 2.204F, 1.6609F, -0.5587F, -1.5066F));

		PartDefinition TorsoBase_r27 = body21.addOrReplaceChild("TorsoBase_r27", CubeListBuilder.create().texOffs(454, 0).addBox(-3.5F, -2.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, -2.2954F, 0.4741F, 0.461F, -0.0476F));

		PartDefinition TorsoTop_r33 = body21.addOrReplaceChild("TorsoTop_r33", CubeListBuilder.create().texOffs(454, 0).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r22 = body21.addOrReplaceChild("Head_r22", CubeListBuilder.create().texOffs(454, 0).addBox(-4.5F, -4.75F, -4.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, 7.4599F, 1.2101F, -0.0972F, 0.2852F));

		PartDefinition body22 = bodycube2.addOrReplaceChild("body22", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.8448F, 11.9794F, 0.14F, 0.3999F, 0.1796F, -0.3999F));

		PartDefinition Leg_r26 = body22.addOrReplaceChild("Leg_r26", CubeListBuilder.create().texOffs(454, 0).addBox(-0.336F, -1.8936F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8845F, -3.5592F, -4.5018F, -1.6261F, 0.9235F, 0.0354F));

		PartDefinition TorsoBase_r28 = body22.addOrReplaceChild("TorsoBase_r28", CubeListBuilder.create().texOffs(454, 0).addBox(-4.0F, -4.0F, -2.75F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8042F, -0.1988F, -4.3066F, -0.4485F, 0.4285F, 0.1972F));

		PartDefinition Arm_r36 = body22.addOrReplaceChild("Arm_r36", CubeListBuilder.create().texOffs(454, 0).addBox(-1.081F, -1.1697F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.457F, 0.9938F, 2.204F, 2.3868F, 0.3569F, 1.7879F));

		PartDefinition Arm_r37 = body22.addOrReplaceChild("Arm_r37", CubeListBuilder.create().texOffs(454, 0).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7504F, -0.4173F, 4.1598F, -0.8274F, 0.6507F, 0.0884F));

		PartDefinition TorsoBottom_r6 = body22.addOrReplaceChild("TorsoBottom_r6", CubeListBuilder.create().texOffs(454, 0).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition body23 = bodycube2.addOrReplaceChild("body23", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.3942F, 1.9735F, -8.9049F, 1.5645F, 1.2653F, 3.092F));

		PartDefinition Leg_r27 = body23.addOrReplaceChild("Leg_r27", CubeListBuilder.create().texOffs(454, 0).addBox(-1.6379F, -0.8419F, -1.5864F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4095F, -3.5211F, 3.0704F, 0.2978F, -0.1848F, 0.5394F));

		PartDefinition Leg_r28 = body23.addOrReplaceChild("Leg_r28", CubeListBuilder.create().texOffs(454, 0).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.211F, 0.056F, 0.2559F));

		PartDefinition Arm_r38 = body23.addOrReplaceChild("Arm_r38", CubeListBuilder.create().texOffs(454, 0).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r23 = body23.addOrReplaceChild("Head_r23", CubeListBuilder.create().texOffs(454, 0).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.167F, -16.9397F, -2.5094F, -1.8953F, -1.1912F, 2.0859F));

		PartDefinition TorsoTop_r34 = body23.addOrReplaceChild("TorsoTop_r34", CubeListBuilder.create().texOffs(454, 0).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r29 = body23.addOrReplaceChild("TorsoBase_r29", CubeListBuilder.create().texOffs(454, 0).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body24 = bodycube2.addOrReplaceChild("body24", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.0F, 7.0F, -3.0F, 1.0971F, 0.9275F, 0.9855F));

		PartDefinition Infected_body_r7 = body24.addOrReplaceChild("Infected_body_r7", CubeListBuilder.create().texOffs(454, 0).addBox(-3.0F, -1.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -11.0F, 0.0F, 0.9163F, 0.0F, 1.0472F));

		PartDefinition Infected_body_r8 = body24.addOrReplaceChild("Infected_body_r8", CubeListBuilder.create().texOffs(454, 0).addBox(-1.0F, 0.0F, -2.0F, 3.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -11.0F, 0.0F, 1.9248F, -0.1639F, -0.0602F));

		PartDefinition Infected_body_r9 = body24.addOrReplaceChild("Infected_body_r9", CubeListBuilder.create().texOffs(454, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.4995F, -0.6925F, 0.8636F));

		PartDefinition Infected_body_r10 = body24.addOrReplaceChild("Infected_body_r10", CubeListBuilder.create().texOffs(454, 0).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.0F, 0.0F, -0.7418F, 0.0F, -0.3054F));

		PartDefinition Infected_body_r11 = body24.addOrReplaceChild("Infected_body_r11", CubeListBuilder.create().texOffs(454, 0).addBox(-4.0F, 4.0F, -2.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.0F, 0.0F, -0.1309F, 0.0F, 0.0873F));

		PartDefinition Infected_body_r12 = body24.addOrReplaceChild("Infected_body_r12", CubeListBuilder.create().texOffs(454, 0).addBox(-3.5F, -7.0F, -2.0F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.303F, 0.0393F, -0.1249F));

		PartDefinition bodycube3 = details.addOrReplaceChild("bodycube3", CubeListBuilder.create().texOffs(459, 2).addBox(-11.0F, -11.0F, -11.0F, 22.0F, 22.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-69.0F, -108.0F, 25.0F, -0.7418F, 1.7453F, 1.5272F));

		PartDefinition body25 = bodycube3.addOrReplaceChild("body25", CubeListBuilder.create(), PartPose.offsetAndRotation(4.81F, -11.6555F, -6.1262F, 0.0F, 0.0F, -0.2618F));

		PartDefinition Leg_r29 = body25.addOrReplaceChild("Leg_r29", CubeListBuilder.create().texOffs(459, 2).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1597F, 0.7638F, 0.5852F));

		PartDefinition Arm_r39 = body25.addOrReplaceChild("Arm_r39", CubeListBuilder.create().texOffs(459, 2).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2365F, -5.5182F, 2.9F, 0.0232F, 0.8265F, 0.2967F));

		PartDefinition Arm_r40 = body25.addOrReplaceChild("Arm_r40", CubeListBuilder.create().texOffs(459, 2).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, 0.0163F, -0.2642F, 0.2753F));

		PartDefinition TorsoBase_r30 = body25.addOrReplaceChild("TorsoBase_r30", CubeListBuilder.create().texOffs(459, 2).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.724F, 0.1286F, 0.4614F, 0.5318F));

		PartDefinition TorsoTop_r35 = body25.addOrReplaceChild("TorsoTop_r35", CubeListBuilder.create().texOffs(459, 2).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(459, 2).addBox(-14.0F, -5.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r7 = body25.addOrReplaceChild("Jaw_r7", CubeListBuilder.create().texOffs(459, 2).addBox(-0.752F, -4.9611F, -4.1134F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.1819F, -2.6742F, 8.0896F, 0.1692F, 0.2135F, 0.7249F));

		PartDefinition body26 = bodycube3.addOrReplaceChild("body26", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.1125F, 5.3332F, 8.6328F, -1.0769F, 0.4703F, -1.3315F));

		PartDefinition TorsoBase_r31 = body26.addOrReplaceChild("TorsoBase_r31", CubeListBuilder.create().texOffs(459, 2).addBox(-3.0F, -2.5F, -4.0F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6797F, 2.274F, 1.5314F, 0.2559F, -0.056F, -0.8362F));

		PartDefinition TorsoTop_r36 = body26.addOrReplaceChild("TorsoTop_r36", CubeListBuilder.create().texOffs(459, 2).addBox(-8.8585F, -2.3037F, -4.0214F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1324F, -0.1259F, -2.4979F));

		PartDefinition TorsoTop_r37 = body26.addOrReplaceChild("TorsoTop_r37", CubeListBuilder.create().texOffs(459, 2).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r24 = body26.addOrReplaceChild("Head_r24", CubeListBuilder.create().texOffs(459, 2).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.6455F, 0.4072F, -0.0777F));

		PartDefinition body27 = bodycube3.addOrReplaceChild("body27", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3273F, 6.75F, 8.2967F, -1.1037F, -1.3086F, 1.7832F));

		PartDefinition Leg_r30 = body27.addOrReplaceChild("Leg_r30", CubeListBuilder.create().texOffs(459, 2).addBox(-1.5F, -4.75F, 0.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4423F, 0.867F, 2.4473F, 0.3488F, 0.0149F, -0.041F));

		PartDefinition Leg_r31 = body27.addOrReplaceChild("Leg_r31", CubeListBuilder.create().texOffs(459, 2).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.218F, -0.0094F, -0.0426F));

		PartDefinition Arm_r41 = body27.addOrReplaceChild("Arm_r41", CubeListBuilder.create().texOffs(459, 2).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r25 = body27.addOrReplaceChild("Head_r25", CubeListBuilder.create().texOffs(459, 2).addBox(-7.9576F, -5.5095F, -3.4703F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0681F, -13.8684F, -2.7962F, 0.1564F, 0.2635F, -0.4592F));

		PartDefinition TorsoTop_r38 = body27.addOrReplaceChild("TorsoTop_r38", CubeListBuilder.create().texOffs(459, 2).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r32 = body27.addOrReplaceChild("TorsoBase_r32", CubeListBuilder.create().texOffs(459, 2).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body28 = bodycube3.addOrReplaceChild("body28", CubeListBuilder.create(), PartPose.offsetAndRotation(8.662F, 8.5285F, -7.4026F, 0.0F, 0.0F, -3.1416F));

		PartDefinition TorsoBase_r33 = body28.addOrReplaceChild("TorsoBase_r33", CubeListBuilder.create().texOffs(459, 2).addBox(-5.6588F, -1.1658F, -4.3882F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6797F, 0.274F, 1.5314F, 0.228F, 0.1298F, -1.5559F));

		PartDefinition TorsoTop_r39 = body28.addOrReplaceChild("TorsoTop_r39", CubeListBuilder.create().texOffs(459, 2).addBox(-8.8585F, -2.3037F, -4.0213F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1368F, -0.3406F, -2.4406F));

		PartDefinition TorsoTop_r40 = body28.addOrReplaceChild("TorsoTop_r40", CubeListBuilder.create().texOffs(459, 2).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r26 = body28.addOrReplaceChild("Head_r26", CubeListBuilder.create().texOffs(459, 2).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -2.3286F, 2.3866F, 0.4273F, 0.4072F, -0.0777F));

		PartDefinition body29 = bodycube3.addOrReplaceChild("body29", CubeListBuilder.create(), PartPose.offsetAndRotation(11.0F, 0.5793F, 0.6424F, 2.6337F, -0.2875F, -1.6197F));

		PartDefinition Arm_r42 = body29.addOrReplaceChild("Arm_r42", CubeListBuilder.create().texOffs(459, 2).addBox(-1.081F, -2.3302F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, -0.9938F, 2.204F, 1.6609F, -0.5587F, -1.5066F));

		PartDefinition TorsoBase_r34 = body29.addOrReplaceChild("TorsoBase_r34", CubeListBuilder.create().texOffs(459, 2).addBox(-3.5F, -2.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, -2.2954F, 0.4741F, 0.461F, -0.0476F));

		PartDefinition TorsoTop_r41 = body29.addOrReplaceChild("TorsoTop_r41", CubeListBuilder.create().texOffs(459, 2).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r27 = body29.addOrReplaceChild("Head_r27", CubeListBuilder.create().texOffs(459, 2).addBox(-4.5F, -4.75F, -4.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, 7.46F, 1.2101F, -0.0972F, 0.2852F));

		PartDefinition body30 = bodycube3.addOrReplaceChild("body30", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.8448F, 11.9794F, 0.14F, 0.3999F, 0.1796F, -0.3999F));

		PartDefinition Leg_r32 = body30.addOrReplaceChild("Leg_r32", CubeListBuilder.create().texOffs(459, 2).addBox(-0.336F, -1.8936F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8845F, -3.5592F, -4.5018F, -1.6261F, 0.9235F, 0.0354F));

		PartDefinition TorsoBase_r35 = body30.addOrReplaceChild("TorsoBase_r35", CubeListBuilder.create().texOffs(459, 2).addBox(-4.0F, -4.0F, -2.75F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8042F, -0.1988F, -4.3066F, -0.4485F, 0.4285F, 0.1972F));

		PartDefinition Arm_r43 = body30.addOrReplaceChild("Arm_r43", CubeListBuilder.create().texOffs(459, 2).addBox(-1.081F, -1.1697F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.457F, 0.9938F, 2.204F, 2.3868F, 0.3569F, 1.7879F));

		PartDefinition Arm_r44 = body30.addOrReplaceChild("Arm_r44", CubeListBuilder.create().texOffs(459, 2).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7504F, -0.4173F, 4.1598F, -0.8274F, 0.6507F, 0.0884F));

		PartDefinition TorsoBottom_r7 = body30.addOrReplaceChild("TorsoBottom_r7", CubeListBuilder.create().texOffs(459, 2).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition body31 = bodycube3.addOrReplaceChild("body31", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.3942F, 1.9735F, -8.9049F, 1.5645F, 1.2653F, 3.092F));

		PartDefinition Leg_r33 = body31.addOrReplaceChild("Leg_r33", CubeListBuilder.create().texOffs(459, 2).addBox(-1.6379F, -0.8419F, -1.5864F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4096F, -3.5211F, 3.0704F, 0.2978F, -0.1848F, 0.5394F));

		PartDefinition Leg_r34 = body31.addOrReplaceChild("Leg_r34", CubeListBuilder.create().texOffs(459, 2).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.211F, 0.056F, 0.2559F));

		PartDefinition Arm_r45 = body31.addOrReplaceChild("Arm_r45", CubeListBuilder.create().texOffs(459, 2).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r28 = body31.addOrReplaceChild("Head_r28", CubeListBuilder.create().texOffs(459, 2).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.167F, -16.9397F, -2.5094F, -1.8953F, -1.1912F, 2.0859F));

		PartDefinition TorsoTop_r42 = body31.addOrReplaceChild("TorsoTop_r42", CubeListBuilder.create().texOffs(459, 2).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r36 = body31.addOrReplaceChild("TorsoBase_r36", CubeListBuilder.create().texOffs(459, 2).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body32 = bodycube3.addOrReplaceChild("body32", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.0F, 7.0F, -3.0F, 1.0971F, 0.9275F, 0.9855F));

		PartDefinition Infected_body_r13 = body32.addOrReplaceChild("Infected_body_r13", CubeListBuilder.create().texOffs(459, 2).addBox(-3.0F, -1.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -11.0F, 0.0F, 0.9163F, 0.0F, 1.0472F));

		PartDefinition Infected_body_r14 = body32.addOrReplaceChild("Infected_body_r14", CubeListBuilder.create().texOffs(459, 2).addBox(-1.0F, 0.0F, -2.0F, 3.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -11.0F, 0.0F, 1.9248F, -0.1639F, -0.0602F));

		PartDefinition Infected_body_r15 = body32.addOrReplaceChild("Infected_body_r15", CubeListBuilder.create().texOffs(459, 2).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.4995F, -0.6925F, 0.8636F));

		PartDefinition Infected_body_r16 = body32.addOrReplaceChild("Infected_body_r16", CubeListBuilder.create().texOffs(459, 2).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.0F, 0.0F, -0.7418F, 0.0F, -0.3054F));

		PartDefinition Infected_body_r17 = body32.addOrReplaceChild("Infected_body_r17", CubeListBuilder.create().texOffs(459, 2).addBox(-4.0F, 4.0F, -2.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.0F, 0.0F, -0.1309F, 0.0F, 0.0873F));

		PartDefinition Infected_body_r18 = body32.addOrReplaceChild("Infected_body_r18", CubeListBuilder.create().texOffs(459, 2).addBox(-3.5F, -7.0F, -2.0F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.303F, 0.0393F, -0.1249F));

		PartDefinition bodycube4 = details.addOrReplaceChild("bodycube4", CubeListBuilder.create().texOffs(460, 1).addBox(-11.0F, -11.0F, -11.0F, 22.0F, 22.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-69.0F, -108.0F, -26.0F, 0.1186F, -0.1316F, 2.2457F));

		PartDefinition body36 = bodycube4.addOrReplaceChild("body36", CubeListBuilder.create(), PartPose.offsetAndRotation(4.81F, -11.6555F, -6.1262F, 0.0F, 0.0F, -0.2618F));

		PartDefinition Leg_r35 = body36.addOrReplaceChild("Leg_r35", CubeListBuilder.create().texOffs(460, 1).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1597F, 0.7638F, 0.5852F));

		PartDefinition Arm_r46 = body36.addOrReplaceChild("Arm_r46", CubeListBuilder.create().texOffs(460, 1).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2365F, -5.5182F, 2.9F, 0.0232F, 0.8265F, 0.2967F));

		PartDefinition Arm_r47 = body36.addOrReplaceChild("Arm_r47", CubeListBuilder.create().texOffs(460, 1).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, 0.0163F, -0.2642F, 0.2753F));

		PartDefinition TorsoBase_r37 = body36.addOrReplaceChild("TorsoBase_r37", CubeListBuilder.create().texOffs(460, 1).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.724F, 0.1286F, 0.4614F, 0.5318F));

		PartDefinition TorsoTop_r43 = body36.addOrReplaceChild("TorsoTop_r43", CubeListBuilder.create().texOffs(460, 1).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(460, 1).addBox(-14.0F, -5.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r8 = body36.addOrReplaceChild("Jaw_r8", CubeListBuilder.create().texOffs(460, 1).addBox(-0.752F, -4.9611F, -4.1134F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.1819F, -2.6742F, 8.0896F, 0.1692F, 0.2135F, 0.7249F));

		PartDefinition body37 = bodycube4.addOrReplaceChild("body37", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.1125F, 5.3332F, 8.6328F, -1.0769F, 0.4703F, -1.3315F));

		PartDefinition TorsoBase_r38 = body37.addOrReplaceChild("TorsoBase_r38", CubeListBuilder.create().texOffs(460, 1).addBox(-3.0F, -2.5F, -4.0F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6797F, 2.274F, 1.5314F, 0.2559F, -0.056F, -0.8362F));

		PartDefinition TorsoTop_r44 = body37.addOrReplaceChild("TorsoTop_r44", CubeListBuilder.create().texOffs(460, 1).addBox(-8.8585F, -2.3037F, -4.0214F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1324F, -0.1259F, -2.4979F));

		PartDefinition TorsoTop_r45 = body37.addOrReplaceChild("TorsoTop_r45", CubeListBuilder.create().texOffs(460, 1).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r29 = body37.addOrReplaceChild("Head_r29", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.6455F, 0.4072F, -0.0777F));

		PartDefinition body38 = bodycube4.addOrReplaceChild("body38", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3273F, 6.75F, 8.2967F, -1.1037F, -1.3086F, 1.7832F));

		PartDefinition Leg_r36 = body38.addOrReplaceChild("Leg_r36", CubeListBuilder.create().texOffs(460, 1).addBox(-1.5F, -4.75F, 0.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4423F, 0.867F, 2.4473F, 0.3488F, 0.0149F, -0.041F));

		PartDefinition Leg_r37 = body38.addOrReplaceChild("Leg_r37", CubeListBuilder.create().texOffs(460, 1).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.218F, -0.0094F, -0.0426F));

		PartDefinition Arm_r48 = body38.addOrReplaceChild("Arm_r48", CubeListBuilder.create().texOffs(460, 1).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r30 = body38.addOrReplaceChild("Head_r30", CubeListBuilder.create().texOffs(460, 1).addBox(-7.9576F, -5.5095F, -3.4703F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0681F, -13.8684F, -2.7962F, 0.1564F, 0.2635F, -0.4592F));

		PartDefinition TorsoTop_r46 = body38.addOrReplaceChild("TorsoTop_r46", CubeListBuilder.create().texOffs(460, 1).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r39 = body38.addOrReplaceChild("TorsoBase_r39", CubeListBuilder.create().texOffs(460, 1).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body39 = bodycube4.addOrReplaceChild("body39", CubeListBuilder.create(), PartPose.offsetAndRotation(8.662F, 8.5285F, -7.4026F, 0.0F, 0.0F, -3.1416F));

		PartDefinition TorsoBase_r40 = body39.addOrReplaceChild("TorsoBase_r40", CubeListBuilder.create().texOffs(460, 1).addBox(-5.6588F, -1.1658F, -4.3882F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6797F, 0.274F, 1.5314F, 0.228F, 0.1298F, -1.5559F));

		PartDefinition TorsoTop_r47 = body39.addOrReplaceChild("TorsoTop_r47", CubeListBuilder.create().texOffs(460, 1).addBox(-8.8585F, -2.3037F, -4.0213F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1368F, -0.3406F, -2.4406F));

		PartDefinition TorsoTop_r48 = body39.addOrReplaceChild("TorsoTop_r48", CubeListBuilder.create().texOffs(460, 1).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r31 = body39.addOrReplaceChild("Head_r31", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -2.3286F, 2.3866F, 0.4273F, 0.4072F, -0.0777F));

		PartDefinition body40 = bodycube4.addOrReplaceChild("body40", CubeListBuilder.create(), PartPose.offsetAndRotation(11.0F, 0.5793F, 0.6424F, 2.6337F, -0.2875F, -1.6197F));

		PartDefinition Arm_r49 = body40.addOrReplaceChild("Arm_r49", CubeListBuilder.create().texOffs(460, 1).addBox(-1.081F, -2.3302F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, -0.9938F, 2.204F, 1.6609F, -0.5587F, -1.5066F));

		PartDefinition TorsoBase_r41 = body40.addOrReplaceChild("TorsoBase_r41", CubeListBuilder.create().texOffs(460, 1).addBox(-3.5F, -2.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, -2.2954F, 0.4741F, 0.461F, -0.0476F));

		PartDefinition TorsoTop_r49 = body40.addOrReplaceChild("TorsoTop_r49", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r32 = body40.addOrReplaceChild("Head_r32", CubeListBuilder.create().texOffs(460, 1).addBox(-4.5F, -4.75F, -4.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, 7.4599F, 1.2101F, -0.0972F, 0.2852F));

		PartDefinition body41 = bodycube4.addOrReplaceChild("body41", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.8448F, 11.9794F, 0.14F, 0.3999F, 0.1796F, -0.3999F));

		PartDefinition Leg_r38 = body41.addOrReplaceChild("Leg_r38", CubeListBuilder.create().texOffs(460, 1).addBox(-0.336F, -1.8936F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8845F, -3.5592F, -4.5018F, -1.6261F, 0.9235F, 0.0354F));

		PartDefinition TorsoBase_r42 = body41.addOrReplaceChild("TorsoBase_r42", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -4.0F, -2.75F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8042F, -0.1988F, -4.3066F, -0.4485F, 0.4285F, 0.1972F));

		PartDefinition Arm_r50 = body41.addOrReplaceChild("Arm_r50", CubeListBuilder.create().texOffs(460, 1).addBox(-1.081F, -1.1697F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.457F, 0.9938F, 2.204F, 2.3868F, 0.3569F, 1.7879F));

		PartDefinition Arm_r51 = body41.addOrReplaceChild("Arm_r51", CubeListBuilder.create().texOffs(460, 1).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7504F, -0.4173F, 4.1598F, -0.8274F, 0.6507F, 0.0884F));

		PartDefinition TorsoBottom_r8 = body41.addOrReplaceChild("TorsoBottom_r8", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition body42 = bodycube4.addOrReplaceChild("body42", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.3942F, 1.9735F, -8.9049F, 1.5645F, 1.2653F, 3.092F));

		PartDefinition Leg_r39 = body42.addOrReplaceChild("Leg_r39", CubeListBuilder.create().texOffs(460, 1).addBox(-1.6379F, -0.8419F, -1.5864F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4096F, -3.5211F, 3.0704F, 0.2978F, -0.1848F, 0.5394F));

		PartDefinition Leg_r40 = body42.addOrReplaceChild("Leg_r40", CubeListBuilder.create().texOffs(460, 1).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.211F, 0.056F, 0.2559F));

		PartDefinition Arm_r52 = body42.addOrReplaceChild("Arm_r52", CubeListBuilder.create().texOffs(460, 1).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r33 = body42.addOrReplaceChild("Head_r33", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.167F, -16.9397F, -2.5094F, -1.8953F, -1.1912F, 2.0859F));

		PartDefinition TorsoTop_r50 = body42.addOrReplaceChild("TorsoTop_r50", CubeListBuilder.create().texOffs(460, 1).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r43 = body42.addOrReplaceChild("TorsoBase_r43", CubeListBuilder.create().texOffs(460, 1).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body43 = bodycube4.addOrReplaceChild("body43", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.0F, 7.0F, -3.0F, 1.0971F, 0.9275F, 0.9855F));

		PartDefinition Infected_body_r19 = body43.addOrReplaceChild("Infected_body_r19", CubeListBuilder.create().texOffs(460, 1).addBox(-3.0F, -1.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -11.0F, 0.0F, 0.9163F, 0.0F, 1.0472F));

		PartDefinition Infected_body_r20 = body43.addOrReplaceChild("Infected_body_r20", CubeListBuilder.create().texOffs(460, 1).addBox(-1.0F, 0.0F, -2.0F, 3.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -11.0F, 0.0F, 1.9248F, -0.1639F, -0.0602F));

		PartDefinition Infected_body_r21 = body43.addOrReplaceChild("Infected_body_r21", CubeListBuilder.create().texOffs(460, 1).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.4995F, -0.6925F, 0.8636F));

		PartDefinition Infected_body_r22 = body43.addOrReplaceChild("Infected_body_r22", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.0F, 0.0F, -0.7418F, 0.0F, -0.3054F));

		PartDefinition Infected_body_r23 = body43.addOrReplaceChild("Infected_body_r23", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, 4.0F, -2.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.0F, 0.0F, -0.1309F, 0.0F, 0.0873F));

		PartDefinition Infected_body_r24 = body43.addOrReplaceChild("Infected_body_r24", CubeListBuilder.create().texOffs(460, 1).addBox(-3.5F, -7.0F, -2.0F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.303F, 0.0393F, -0.1249F));

		PartDefinition bodycube5 = details.addOrReplaceChild("bodycube5", CubeListBuilder.create().texOffs(460, 1).addBox(-11.0F, -11.0F, -11.0F, 22.0F, 22.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(73.0F, -119.0F, -27.0F, -0.7418F, 1.7453F, 1.5272F));

		PartDefinition body48 = bodycube5.addOrReplaceChild("body48", CubeListBuilder.create(), PartPose.offsetAndRotation(4.81F, -11.6555F, -6.1262F, 0.0F, 0.0F, -0.2618F));

		PartDefinition Leg_r41 = body48.addOrReplaceChild("Leg_r41", CubeListBuilder.create().texOffs(460, 1).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1597F, 0.7638F, 0.5852F));

		PartDefinition Arm_r53 = body48.addOrReplaceChild("Arm_r53", CubeListBuilder.create().texOffs(460, 1).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2365F, -5.5182F, 2.9F, 0.0232F, 0.8265F, 0.2967F));

		PartDefinition Arm_r54 = body48.addOrReplaceChild("Arm_r54", CubeListBuilder.create().texOffs(460, 1).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, 0.0163F, -0.2642F, 0.2753F));

		PartDefinition TorsoBase_r44 = body48.addOrReplaceChild("TorsoBase_r44", CubeListBuilder.create().texOffs(460, 1).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.724F, 0.1286F, 0.4614F, 0.5318F));

		PartDefinition TorsoTop_r51 = body48.addOrReplaceChild("TorsoTop_r51", CubeListBuilder.create().texOffs(460, 1).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(460, 1).addBox(-14.0F, -5.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r9 = body48.addOrReplaceChild("Jaw_r9", CubeListBuilder.create().texOffs(460, 1).addBox(-0.752F, -4.9611F, -4.1134F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.1819F, -2.6742F, 8.0896F, 0.1692F, 0.2135F, 0.7249F));

		PartDefinition body49 = bodycube5.addOrReplaceChild("body49", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.1125F, 5.3332F, 8.6328F, -1.0769F, 0.4703F, -1.3315F));

		PartDefinition TorsoBase_r45 = body49.addOrReplaceChild("TorsoBase_r45", CubeListBuilder.create().texOffs(460, 1).addBox(-3.0F, -2.5F, -4.0F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6797F, 2.274F, 1.5314F, 0.2559F, -0.056F, -0.8362F));

		PartDefinition TorsoTop_r52 = body49.addOrReplaceChild("TorsoTop_r52", CubeListBuilder.create().texOffs(460, 1).addBox(-8.8585F, -2.3037F, -4.0214F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1324F, -0.1259F, -2.4979F));

		PartDefinition TorsoTop_r53 = body49.addOrReplaceChild("TorsoTop_r53", CubeListBuilder.create().texOffs(460, 1).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r34 = body49.addOrReplaceChild("Head_r34", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.6455F, 0.4072F, -0.0777F));

		PartDefinition body50 = bodycube5.addOrReplaceChild("body50", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3273F, 6.75F, 8.2967F, -1.1037F, -1.3086F, 1.7832F));

		PartDefinition Leg_r42 = body50.addOrReplaceChild("Leg_r42", CubeListBuilder.create().texOffs(460, 1).addBox(-1.5F, -4.75F, 0.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4423F, 0.867F, 2.4473F, 0.3488F, 0.0149F, -0.041F));

		PartDefinition Leg_r43 = body50.addOrReplaceChild("Leg_r43", CubeListBuilder.create().texOffs(460, 1).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.218F, -0.0094F, -0.0426F));

		PartDefinition Arm_r55 = body50.addOrReplaceChild("Arm_r55", CubeListBuilder.create().texOffs(460, 1).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r35 = body50.addOrReplaceChild("Head_r35", CubeListBuilder.create().texOffs(460, 1).addBox(-7.9576F, -5.5095F, -3.4703F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0681F, -13.8684F, -2.7962F, 0.1564F, 0.2635F, -0.4592F));

		PartDefinition TorsoTop_r54 = body50.addOrReplaceChild("TorsoTop_r54", CubeListBuilder.create().texOffs(460, 1).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r46 = body50.addOrReplaceChild("TorsoBase_r46", CubeListBuilder.create().texOffs(460, 1).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body51 = bodycube5.addOrReplaceChild("body51", CubeListBuilder.create(), PartPose.offsetAndRotation(8.662F, 8.5285F, -7.4026F, 0.0F, 0.0F, -3.1416F));

		PartDefinition TorsoBase_r47 = body51.addOrReplaceChild("TorsoBase_r47", CubeListBuilder.create().texOffs(460, 1).addBox(-5.6588F, -1.1658F, -4.3882F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6797F, 0.274F, 1.5314F, 0.228F, 0.1298F, -1.5559F));

		PartDefinition TorsoTop_r55 = body51.addOrReplaceChild("TorsoTop_r55", CubeListBuilder.create().texOffs(460, 1).addBox(-8.8585F, -2.3037F, -4.0213F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1368F, -0.3406F, -2.4406F));

		PartDefinition TorsoTop_r56 = body51.addOrReplaceChild("TorsoTop_r56", CubeListBuilder.create().texOffs(460, 1).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r36 = body51.addOrReplaceChild("Head_r36", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -2.3286F, 2.3866F, 0.4273F, 0.4072F, -0.0777F));

		PartDefinition body52 = bodycube5.addOrReplaceChild("body52", CubeListBuilder.create(), PartPose.offsetAndRotation(11.0F, 0.5793F, 0.6424F, 2.6337F, -0.2875F, -1.6197F));

		PartDefinition Arm_r56 = body52.addOrReplaceChild("Arm_r56", CubeListBuilder.create().texOffs(460, 1).addBox(-1.081F, -2.3302F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.457F, -0.9938F, 2.204F, 1.6609F, -0.5587F, -1.5066F));

		PartDefinition TorsoBase_r48 = body52.addOrReplaceChild("TorsoBase_r48", CubeListBuilder.create().texOffs(460, 1).addBox(-3.5F, -2.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, -2.2954F, 0.4741F, 0.461F, -0.0476F));

		PartDefinition TorsoTop_r57 = body52.addOrReplaceChild("TorsoTop_r57", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r37 = body52.addOrReplaceChild("Head_r37", CubeListBuilder.create().texOffs(460, 1).addBox(-4.5F, -4.75F, -4.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, 7.4599F, 1.2101F, -0.0972F, 0.2852F));

		PartDefinition body53 = bodycube5.addOrReplaceChild("body53", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.8448F, 11.9794F, 0.14F, 0.3999F, 0.1796F, -0.3999F));

		PartDefinition Leg_r44 = body53.addOrReplaceChild("Leg_r44", CubeListBuilder.create().texOffs(460, 1).addBox(-0.336F, -1.8936F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8845F, -3.5592F, -4.5018F, -1.6261F, 0.9235F, 0.0354F));

		PartDefinition TorsoBase_r49 = body53.addOrReplaceChild("TorsoBase_r49", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -4.0F, -2.75F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8042F, -0.1988F, -4.3066F, -0.4485F, 0.4285F, 0.1972F));

		PartDefinition Arm_r57 = body53.addOrReplaceChild("Arm_r57", CubeListBuilder.create().texOffs(460, 1).addBox(-1.081F, -1.1697F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.457F, 0.9938F, 2.204F, 2.3868F, 0.3569F, 1.7879F));

		PartDefinition Arm_r58 = body53.addOrReplaceChild("Arm_r58", CubeListBuilder.create().texOffs(460, 1).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7504F, -0.4173F, 4.1598F, -0.8274F, 0.6507F, 0.0884F));

		PartDefinition TorsoBottom_r9 = body53.addOrReplaceChild("TorsoBottom_r9", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition body54 = bodycube5.addOrReplaceChild("body54", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.3942F, 1.9735F, -8.9049F, 1.5645F, 1.2653F, 3.092F));

		PartDefinition Leg_r45 = body54.addOrReplaceChild("Leg_r45", CubeListBuilder.create().texOffs(460, 1).addBox(-1.6379F, -0.8419F, -1.5864F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4095F, -3.5211F, 3.0704F, 0.2978F, -0.1848F, 0.5394F));

		PartDefinition Leg_r46 = body54.addOrReplaceChild("Leg_r46", CubeListBuilder.create().texOffs(460, 1).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.211F, 0.056F, 0.2559F));

		PartDefinition Arm_r59 = body54.addOrReplaceChild("Arm_r59", CubeListBuilder.create().texOffs(460, 1).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r38 = body54.addOrReplaceChild("Head_r38", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.167F, -16.9397F, -2.5094F, -1.8953F, -1.1912F, 2.0859F));

		PartDefinition TorsoTop_r58 = body54.addOrReplaceChild("TorsoTop_r58", CubeListBuilder.create().texOffs(460, 1).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r50 = body54.addOrReplaceChild("TorsoBase_r50", CubeListBuilder.create().texOffs(460, 1).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body55 = bodycube5.addOrReplaceChild("body55", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.0F, 7.0F, -3.0F, 1.0971F, 0.9275F, 0.9855F));

		PartDefinition Infected_body_r25 = body55.addOrReplaceChild("Infected_body_r25", CubeListBuilder.create().texOffs(460, 1).addBox(-3.0F, -1.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -11.0F, 0.0F, 0.9163F, 0.0F, 1.0472F));

		PartDefinition Infected_body_r26 = body55.addOrReplaceChild("Infected_body_r26", CubeListBuilder.create().texOffs(460, 1).addBox(-1.0F, 0.0F, -2.0F, 3.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -11.0F, 0.0F, 1.9248F, -0.1639F, -0.0602F));

		PartDefinition Infected_body_r27 = body55.addOrReplaceChild("Infected_body_r27", CubeListBuilder.create().texOffs(460, 1).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.4995F, -0.6925F, 0.8636F));

		PartDefinition Infected_body_r28 = body55.addOrReplaceChild("Infected_body_r28", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.0F, 0.0F, -0.7418F, 0.0F, -0.3054F));

		PartDefinition Infected_body_r29 = body55.addOrReplaceChild("Infected_body_r29", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, 4.0F, -2.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.0F, 0.0F, -0.1309F, 0.0F, 0.0873F));

		PartDefinition Infected_body_r30 = body55.addOrReplaceChild("Infected_body_r30", CubeListBuilder.create().texOffs(460, 1).addBox(-3.5F, -7.0F, -2.0F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.303F, 0.0393F, -0.1249F));

		PartDefinition bodycube6 = details.addOrReplaceChild("bodycube6", CubeListBuilder.create().texOffs(460, 1).addBox(-11.0F, -11.0F, -11.0F, 22.0F, 22.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.0F, -70.0F, -76.0F, -2.9671F, 3.0543F, 0.2618F));

		PartDefinition body56 = bodycube6.addOrReplaceChild("body56", CubeListBuilder.create(), PartPose.offsetAndRotation(4.81F, -11.6555F, -6.1262F, 0.0F, 0.0F, -0.2618F));

		PartDefinition Leg_r47 = body56.addOrReplaceChild("Leg_r47", CubeListBuilder.create().texOffs(460, 1).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1597F, 0.7638F, 0.5852F));

		PartDefinition Arm_r60 = body56.addOrReplaceChild("Arm_r60", CubeListBuilder.create().texOffs(460, 1).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2366F, -5.5182F, 2.9F, 0.0232F, 0.8265F, 0.2967F));

		PartDefinition Arm_r61 = body56.addOrReplaceChild("Arm_r61", CubeListBuilder.create().texOffs(460, 1).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, 0.0163F, -0.2642F, 0.2753F));

		PartDefinition TorsoBase_r51 = body56.addOrReplaceChild("TorsoBase_r51", CubeListBuilder.create().texOffs(460, 1).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.724F, 0.1286F, 0.4614F, 0.5318F));

		PartDefinition TorsoTop_r59 = body56.addOrReplaceChild("TorsoTop_r59", CubeListBuilder.create().texOffs(460, 1).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(460, 1).addBox(-14.0F, -5.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r10 = body56.addOrReplaceChild("Jaw_r10", CubeListBuilder.create().texOffs(460, 1).addBox(-0.752F, -4.9611F, -4.1134F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.1819F, -2.6742F, 8.0896F, 0.1692F, 0.2135F, 0.7249F));

		PartDefinition body57 = bodycube6.addOrReplaceChild("body57", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.1125F, 5.3332F, 8.6328F, -1.0769F, 0.4703F, -1.3315F));

		PartDefinition TorsoBase_r52 = body57.addOrReplaceChild("TorsoBase_r52", CubeListBuilder.create().texOffs(460, 1).addBox(-3.0F, -2.5F, -4.0F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6797F, 2.274F, 1.5314F, 0.2559F, -0.056F, -0.8362F));

		PartDefinition TorsoTop_r60 = body57.addOrReplaceChild("TorsoTop_r60", CubeListBuilder.create().texOffs(460, 1).addBox(-8.8585F, -2.3037F, -4.0213F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1324F, -0.1259F, -2.4979F));

		PartDefinition TorsoTop_r61 = body57.addOrReplaceChild("TorsoTop_r61", CubeListBuilder.create().texOffs(460, 1).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r39 = body57.addOrReplaceChild("Head_r39", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.6455F, 0.4072F, -0.0777F));

		PartDefinition body58 = bodycube6.addOrReplaceChild("body58", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3273F, 6.75F, 8.2967F, -1.1037F, -1.3086F, 1.7832F));

		PartDefinition Leg_r48 = body58.addOrReplaceChild("Leg_r48", CubeListBuilder.create().texOffs(460, 1).addBox(-1.5F, -4.75F, 0.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4423F, 0.867F, 2.4473F, 0.3488F, 0.0149F, -0.041F));

		PartDefinition Leg_r49 = body58.addOrReplaceChild("Leg_r49", CubeListBuilder.create().texOffs(460, 1).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.218F, -0.0094F, -0.0426F));

		PartDefinition Arm_r62 = body58.addOrReplaceChild("Arm_r62", CubeListBuilder.create().texOffs(460, 1).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r40 = body58.addOrReplaceChild("Head_r40", CubeListBuilder.create().texOffs(460, 1).addBox(-7.9576F, -5.5095F, -3.4703F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0681F, -13.8684F, -2.7962F, 0.1564F, 0.2635F, -0.4592F));

		PartDefinition TorsoTop_r62 = body58.addOrReplaceChild("TorsoTop_r62", CubeListBuilder.create().texOffs(460, 1).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r53 = body58.addOrReplaceChild("TorsoBase_r53", CubeListBuilder.create().texOffs(460, 1).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body59 = bodycube6.addOrReplaceChild("body59", CubeListBuilder.create(), PartPose.offsetAndRotation(8.662F, 8.5285F, -7.4026F, 0.0F, 0.0F, -3.1416F));

		PartDefinition TorsoBase_r54 = body59.addOrReplaceChild("TorsoBase_r54", CubeListBuilder.create().texOffs(460, 1).addBox(-5.6588F, -1.1658F, -4.3882F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6797F, 0.274F, 1.5314F, 0.228F, 0.1298F, -1.5559F));

		PartDefinition TorsoTop_r63 = body59.addOrReplaceChild("TorsoTop_r63", CubeListBuilder.create().texOffs(460, 1).addBox(-8.8585F, -2.3037F, -4.0213F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1368F, -0.3406F, -2.4406F));

		PartDefinition TorsoTop_r64 = body59.addOrReplaceChild("TorsoTop_r64", CubeListBuilder.create().texOffs(460, 1).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r41 = body59.addOrReplaceChild("Head_r41", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -2.3286F, 2.3866F, 0.4273F, 0.4072F, -0.0777F));

		PartDefinition body60 = bodycube6.addOrReplaceChild("body60", CubeListBuilder.create(), PartPose.offsetAndRotation(11.0F, 0.5793F, 0.6424F, 2.6337F, -0.2875F, -1.6197F));

		PartDefinition Arm_r63 = body60.addOrReplaceChild("Arm_r63", CubeListBuilder.create().texOffs(460, 1).addBox(-1.081F, -2.3302F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, -0.9938F, 2.204F, 1.6609F, -0.5587F, -1.5066F));

		PartDefinition TorsoBase_r55 = body60.addOrReplaceChild("TorsoBase_r55", CubeListBuilder.create().texOffs(460, 1).addBox(-3.5F, -2.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, -2.2954F, 0.4741F, 0.461F, -0.0476F));

		PartDefinition TorsoTop_r65 = body60.addOrReplaceChild("TorsoTop_r65", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r42 = body60.addOrReplaceChild("Head_r42", CubeListBuilder.create().texOffs(460, 1).addBox(-4.5F, -4.75F, -4.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, 7.4599F, 1.2101F, -0.0972F, 0.2852F));

		PartDefinition body61 = bodycube6.addOrReplaceChild("body61", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.8448F, 11.9794F, 0.14F, 0.3999F, 0.1796F, -0.3999F));

		PartDefinition Leg_r50 = body61.addOrReplaceChild("Leg_r50", CubeListBuilder.create().texOffs(460, 1).addBox(-0.336F, -1.8936F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8845F, -3.5592F, -4.5018F, -1.6261F, 0.9235F, 0.0354F));

		PartDefinition TorsoBase_r56 = body61.addOrReplaceChild("TorsoBase_r56", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -4.0F, -2.75F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8042F, -0.1988F, -4.3066F, -0.4485F, 0.4285F, 0.1972F));

		PartDefinition Arm_r64 = body61.addOrReplaceChild("Arm_r64", CubeListBuilder.create().texOffs(460, 1).addBox(-1.081F, -1.1698F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.457F, 0.9938F, 2.204F, 2.3868F, 0.3569F, 1.7879F));

		PartDefinition Arm_r65 = body61.addOrReplaceChild("Arm_r65", CubeListBuilder.create().texOffs(460, 1).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7504F, -0.4172F, 4.1598F, -0.8274F, 0.6507F, 0.0884F));

		PartDefinition TorsoBottom_r10 = body61.addOrReplaceChild("TorsoBottom_r10", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition body62 = bodycube6.addOrReplaceChild("body62", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.3942F, 1.9735F, -8.9049F, 1.5645F, 1.2653F, 3.092F));

		PartDefinition Leg_r51 = body62.addOrReplaceChild("Leg_r51", CubeListBuilder.create().texOffs(460, 1).addBox(-1.6379F, -0.8419F, -1.5864F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4096F, -3.5211F, 3.0704F, 0.2978F, -0.1848F, 0.5394F));

		PartDefinition Leg_r52 = body62.addOrReplaceChild("Leg_r52", CubeListBuilder.create().texOffs(460, 1).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.211F, 0.056F, 0.2559F));

		PartDefinition Arm_r66 = body62.addOrReplaceChild("Arm_r66", CubeListBuilder.create().texOffs(460, 1).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r43 = body62.addOrReplaceChild("Head_r43", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.167F, -16.9397F, -2.5094F, -1.8953F, -1.1912F, 2.0859F));

		PartDefinition TorsoTop_r66 = body62.addOrReplaceChild("TorsoTop_r66", CubeListBuilder.create().texOffs(460, 1).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r57 = body62.addOrReplaceChild("TorsoBase_r57", CubeListBuilder.create().texOffs(460, 1).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition body63 = bodycube6.addOrReplaceChild("body63", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.0F, 7.0F, -3.0F, 1.0971F, 0.9275F, 0.9855F));

		PartDefinition Infected_body_r31 = body63.addOrReplaceChild("Infected_body_r31", CubeListBuilder.create().texOffs(460, 1).addBox(-3.0F, -1.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -11.0F, 0.0F, 0.9163F, 0.0F, 1.0472F));

		PartDefinition Infected_body_r32 = body63.addOrReplaceChild("Infected_body_r32", CubeListBuilder.create().texOffs(460, 1).addBox(-1.0F, 0.0F, -2.0F, 3.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -11.0F, 0.0F, 1.9248F, -0.1639F, -0.0602F));

		PartDefinition Infected_body_r33 = body63.addOrReplaceChild("Infected_body_r33", CubeListBuilder.create().texOffs(460, 1).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.4995F, -0.6925F, 0.8636F));

		PartDefinition Infected_body_r34 = body63.addOrReplaceChild("Infected_body_r34", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.0F, 0.0F, -0.7418F, 0.0F, -0.3054F));

		PartDefinition Infected_body_r35 = body63.addOrReplaceChild("Infected_body_r35", CubeListBuilder.create().texOffs(460, 1).addBox(-4.0F, 4.0F, -2.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.0F, 0.0F, -0.1309F, 0.0F, 0.0873F));

		PartDefinition Infected_body_r36 = body63.addOrReplaceChild("Infected_body_r36", CubeListBuilder.create().texOffs(460, 1).addBox(-3.5F, -7.0F, -2.0F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.303F, 0.0393F, -0.1249F));

		PartDefinition topHardening = base.addOrReplaceChild("topHardening", CubeListBuilder.create(), PartPose.offset(0.0F, -143.0F, 0.0F));

		PartDefinition cube_r187 = topHardening.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(0, 354).addBox(-33.0F, -11.0F, -1.0F, 54.0F, 20.0F, 25.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(71.0F, 8.0F, -33.0F, 1.0023F, -0.8678F, 0.0513F));

		PartDefinition cube_r188 = topHardening.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(0, 354).addBox(-33.0F, -11.0F, -1.0F, 54.0F, 20.0F, 25.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(35.0F, 8.0F, -71.0F, 0.9959F, -0.4851F, -0.0808F));

		PartDefinition cube_r189 = topHardening.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(0, 354).addBox(-24.0F, -11.0F, -33.0F, 25.0F, 20.0F, 54.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-46.0F, -1.0F, -34.0F, 0.7982F, -0.7062F, -0.9999F));

		PartDefinition cube_r190 = topHardening.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(10, 364).addBox(-24.0F, -11.0F, -33.0F, 25.0F, 20.0F, 44.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, -6.0F, -71.0F, -2.4062F, -0.5658F, -1.2713F));

		PartDefinition cube_r191 = topHardening.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(0, 354).addBox(-24.0F, -11.0F, -33.0F, 25.0F, 11.0F, 34.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, -1.0F, 83.0F, 0.4567F, -0.1603F, 0.0687F));

		PartDefinition cube_r192 = topHardening.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(0, 354).addBox(-24.0F, -11.0F, -33.0F, 25.0F, 11.0F, 34.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(87.0F, -1.0F, 15.0F, 0.4567F, -0.1603F, 0.0687F));

		PartDefinition cube_r193 = topHardening.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(0, 354).addBox(-24.0F, -11.0F, -33.0F, 25.0F, 11.0F, 34.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-60.0F, -1.0F, -2.0F, 0.4567F, -0.1603F, 0.0687F));

		PartDefinition cube_r194 = topHardening.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(0, 354).addBox(-1.0F, -11.0F, -21.0F, 25.0F, 20.0F, 54.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(33.0F, -1.0F, 44.0F, -0.5422F, -0.8241F, 0.8337F));

		PartDefinition cube_r195 = topHardening.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(0, 354).addBox(-1.0F, -11.0F, -1.0F, 25.0F, 11.0F, 34.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(66.0F, -4.0F, 8.0F, -0.4419F, -0.4366F, 0.7295F));

		PartDefinition cube_r196 = topHardening.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(0, 354).addBox(-33.0F, -11.0F, -1.0F, 54.0F, 20.0F, 25.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-34.0F, -1.0F, 46.0F, -0.8337F, -0.8241F, 0.1559F));

		PartDefinition cube_r197 = topHardening.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(0, 354).addBox(-33.0F, -11.0F, -1.0F, 54.0F, 20.0F, 25.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-55.0F, -6.0F, 17.0F, -0.97F, -1.2492F, 0.0529F));

		PartDefinition cube_r198 = topHardening.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(0, 354).addBox(-33.0F, -11.0F, -1.0F, 34.0F, 11.0F, 25.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, -10.0F, 66.0F, -0.7295F, -0.4366F, -0.4419F));

		return LayerDefinition.create(meshdefinition, 2048, 2048);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		base.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}