package com.Harbinger.Spore.Client.Models.Worker;

import com.Harbinger.Spore.Client.Models.TentacledModel;
import com.Harbinger.Spore.Sentities.Fungoid.Worker;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class WorkerLevel3BaseBody<T extends Worker> extends EntityModel<T> implements TentacledModel{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart lvl3_worker_base_body;
	private final ModelPart main_body;
	private final ModelPart front_body;
	private final ModelPart front_body_deco;
	private final ModelPart front_body_biomass_clumps;
	private final ModelPart front_body_calcified_fragments;
	private final ModelPart front_body_spine;
	private final ModelPart malformed_skulls;
	private final ModelPart malformed_skull_1;
	private final ModelPart malformed_skull_2;
	private final ModelPart malformed_skull_3;
	private final ModelPart malformed_skull_4;
	private final ModelPart front_body_hanging_veins;
	private final ModelPart hanging_vein_1;
	private final ModelPart hanging_vein_2;
	private final ModelPart hanging_vein_3;
	private final ModelPart hanging_vein_4;
	private final ModelPart hanging_vein_5;
	private final ModelPart front_body_foliage;
	private final ModelPart face_portion;
	private final ModelPart mouth;
	private final ModelPart mouth_outline;
	private final ModelPart mouth_innards;
	private final ModelPart eyes;
	private final ModelPart medium_vigil_eye_1;
	private final ModelPart medium_vigil_eye_pupil_1;
	private final ModelPart medium_vigil_eye_2;
	private final ModelPart medium_vigil_eye_pupil_2;
	private final ModelPart medium_vigil_eye_3;
	private final ModelPart medium_vigil_eye_pupil_3;
	private final ModelPart small_vigil_eye_1;
	private final ModelPart small_vigil_eye_2;
	private final ModelPart small_vigil_eye_3;
	private final ModelPart small_vigil_eye_4;
	private final ModelPart front_arms;
	private final ModelPart upper_arms;
	private final ModelPart right_upper_arm_1;
	private final ModelPart right_upper_arm_2;
	private final ModelPart right_upper_arm_3;
	private final ModelPart right_upper_hand;
	private final ModelPart right_upper_finger_1;
	private final ModelPart right_upper_finger_2;
	private final ModelPart right_upper_finger_3;
	private final ModelPart right_upper_finger_4;
	private final ModelPart left_upper_arm_1;
	private final ModelPart left_upper_arm_2;
	private final ModelPart left_upper_arm_3;
	private final ModelPart left_upper_hand;
	private final ModelPart left_upper_finger_1;
	private final ModelPart left_upper_finger_2;
	private final ModelPart left_upper_finger_3;
	private final ModelPart left_upper_finger_4;
	private final ModelPart lower_arm_growths;
	private final ModelPart right_lower_arm_growth;
	private final ModelPart left_lower_arm_growth;
	private final ModelPart front_leg_growths;
	private final ModelPart right_front_leg_growth;
	private final ModelPart left_front_leg_growth;
	private final ModelPart belly_maw;
	private final ModelPart maw;
	private final ModelPart maw_outline;
	private final ModelPart maw_innards;
	private final ModelPart maw_ribs;
	private final ModelPart right_maw_ribs;
	private final ModelPart rib_1;
	private final ModelPart rib_2;
	private final ModelPart rib_3;
	private final ModelPart rib_4;
	private final ModelPart rib_5;
	private final ModelPart rib_6;
	private final ModelPart left_maw_ribs;
	private final ModelPart rib_7;
	private final ModelPart rib_8;
	private final ModelPart rib_9;
	private final ModelPart rib_10;
	private final ModelPart rib_11;
	private final ModelPart maw_saliva;
	private final ModelPart saliva_1;
	private final ModelPart saliva_2;
	private final ModelPart saliva_3;
	private final ModelPart saliva_4;
	private final ModelPart saliva_5;
	private final ModelPart middle_body;
	private final ModelPart middle_body_deco;
	private final ModelPart middle_body_biomass_clumps;
	private final ModelPart middle_body_calcified_fragments;
	private final ModelPart middle_body_spine;
	private final ModelPart middle_body_hanging_veins;
	private final ModelPart hanging_vein_6;
	private final ModelPart hanging_vein_7;
	private final ModelPart middle_body_foliage;
	private final ModelPart middle_leg_stumps;
	private final ModelPart right_middle_leg_growth;
	private final ModelPart left_middle_leg_growth;
	private final ModelPart back_body;
	private final ModelPart back_body_deco;
	private final ModelPart back_body_biomass_clumps;
	private final ModelPart back_body_calcified_fragments;
	private final ModelPart back_body_spine;
	private final ModelPart back_body_hanging_veins;
	private final ModelPart hanging_vein_8;
	private final ModelPart hanging_vein_9;
	private final ModelPart back_body_foliage;
	private final ModelPart back_leg_stumps;
	private final ModelPart right_back_leg_growth;
	private final ModelPart left_back_leg_growth;

	public WorkerLevel3BaseBody() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.lvl3_worker_base_body = root.getChild("lvl3_worker_base_body");
		this.main_body = this.lvl3_worker_base_body.getChild("main_body");
		this.front_body = this.main_body.getChild("front_body");
		this.front_body_deco = this.front_body.getChild("front_body_deco");
		this.front_body_biomass_clumps = this.front_body_deco.getChild("front_body_biomass_clumps");
		this.front_body_calcified_fragments = this.front_body_deco.getChild("front_body_calcified_fragments");
		this.front_body_spine = this.front_body_deco.getChild("front_body_spine");
		this.malformed_skulls = this.front_body_deco.getChild("malformed_skulls");
		this.malformed_skull_1 = this.malformed_skulls.getChild("malformed_skull_1");
		this.malformed_skull_2 = this.malformed_skulls.getChild("malformed_skull_2");
		this.malformed_skull_3 = this.malformed_skulls.getChild("malformed_skull_3");
		this.malformed_skull_4 = this.malformed_skulls.getChild("malformed_skull_4");
		this.front_body_hanging_veins = this.front_body_deco.getChild("front_body_hanging_veins");
		this.hanging_vein_1 = this.front_body_hanging_veins.getChild("hanging_vein_1");
		this.hanging_vein_2 = this.front_body_hanging_veins.getChild("hanging_vein_2");
		this.hanging_vein_3 = this.front_body_hanging_veins.getChild("hanging_vein_3");
		this.hanging_vein_4 = this.front_body_hanging_veins.getChild("hanging_vein_4");
		this.hanging_vein_5 = this.front_body_hanging_veins.getChild("hanging_vein_5");
		this.front_body_foliage = this.front_body_deco.getChild("front_body_foliage");
		this.face_portion = this.front_body.getChild("face_portion");
		this.mouth = this.face_portion.getChild("mouth");
		this.mouth_outline = this.mouth.getChild("mouth_outline");
		this.mouth_innards = this.mouth.getChild("mouth_innards");
		this.eyes = this.face_portion.getChild("eyes");
		this.medium_vigil_eye_1 = this.eyes.getChild("medium_vigil_eye_1");
		this.medium_vigil_eye_pupil_1 = this.medium_vigil_eye_1.getChild("medium_vigil_eye_pupil_1");
		this.medium_vigil_eye_2 = this.eyes.getChild("medium_vigil_eye_2");
		this.medium_vigil_eye_pupil_2 = this.medium_vigil_eye_2.getChild("medium_vigil_eye_pupil_2");
		this.medium_vigil_eye_3 = this.eyes.getChild("medium_vigil_eye_3");
		this.medium_vigil_eye_pupil_3 = this.medium_vigil_eye_3.getChild("medium_vigil_eye_pupil_3");
		this.small_vigil_eye_1 = this.eyes.getChild("small_vigil_eye_1");
		this.small_vigil_eye_2 = this.eyes.getChild("small_vigil_eye_2");
		this.small_vigil_eye_3 = this.eyes.getChild("small_vigil_eye_3");
		this.small_vigil_eye_4 = this.eyes.getChild("small_vigil_eye_4");
		this.front_arms = this.front_body.getChild("front_arms");
		this.upper_arms = this.front_arms.getChild("upper_arms");
		this.right_upper_arm_1 = this.upper_arms.getChild("right_upper_arm_1");
		this.right_upper_arm_2 = this.right_upper_arm_1.getChild("right_upper_arm_2");
		this.right_upper_arm_3 = this.right_upper_arm_2.getChild("right_upper_arm_3");
		this.right_upper_hand = this.right_upper_arm_3.getChild("right_upper_hand");
		this.right_upper_finger_1 = this.right_upper_hand.getChild("right_upper_finger_1");
		this.right_upper_finger_2 = this.right_upper_hand.getChild("right_upper_finger_2");
		this.right_upper_finger_3 = this.right_upper_hand.getChild("right_upper_finger_3");
		this.right_upper_finger_4 = this.right_upper_hand.getChild("right_upper_finger_4");
		this.left_upper_arm_1 = this.upper_arms.getChild("left_upper_arm_1");
		this.left_upper_arm_2 = this.left_upper_arm_1.getChild("left_upper_arm_2");
		this.left_upper_arm_3 = this.left_upper_arm_2.getChild("left_upper_arm_3");
		this.left_upper_hand = this.left_upper_arm_3.getChild("left_upper_hand");
		this.left_upper_finger_1 = this.left_upper_hand.getChild("left_upper_finger_1");
		this.left_upper_finger_2 = this.left_upper_hand.getChild("left_upper_finger_2");
		this.left_upper_finger_3 = this.left_upper_hand.getChild("left_upper_finger_3");
		this.left_upper_finger_4 = this.left_upper_hand.getChild("left_upper_finger_4");
		this.lower_arm_growths = this.front_arms.getChild("lower_arm_growths");
		this.right_lower_arm_growth = this.lower_arm_growths.getChild("right_lower_arm_growth");
		this.left_lower_arm_growth = this.lower_arm_growths.getChild("left_lower_arm_growth");
		this.front_leg_growths = this.front_body.getChild("front_leg_growths");
		this.right_front_leg_growth = this.front_leg_growths.getChild("right_front_leg_growth");
		this.left_front_leg_growth = this.front_leg_growths.getChild("left_front_leg_growth");
		this.belly_maw = this.main_body.getChild("belly_maw");
		this.maw = this.belly_maw.getChild("maw");
		this.maw_outline = this.maw.getChild("maw_outline");
		this.maw_innards = this.maw.getChild("maw_innards");
		this.maw_ribs = this.belly_maw.getChild("maw_ribs");
		this.right_maw_ribs = this.maw_ribs.getChild("right_maw_ribs");
		this.rib_1 = this.right_maw_ribs.getChild("rib_1");
		this.rib_2 = this.right_maw_ribs.getChild("rib_2");
		this.rib_3 = this.right_maw_ribs.getChild("rib_3");
		this.rib_4 = this.right_maw_ribs.getChild("rib_4");
		this.rib_5 = this.right_maw_ribs.getChild("rib_5");
		this.rib_6 = this.right_maw_ribs.getChild("rib_6");
		this.left_maw_ribs = this.maw_ribs.getChild("left_maw_ribs");
		this.rib_7 = this.left_maw_ribs.getChild("rib_7");
		this.rib_8 = this.left_maw_ribs.getChild("rib_8");
		this.rib_9 = this.left_maw_ribs.getChild("rib_9");
		this.rib_10 = this.left_maw_ribs.getChild("rib_10");
		this.rib_11 = this.left_maw_ribs.getChild("rib_11");
		this.maw_saliva = this.belly_maw.getChild("maw_saliva");
		this.saliva_1 = this.maw_saliva.getChild("saliva_1");
		this.saliva_2 = this.maw_saliva.getChild("saliva_2");
		this.saliva_3 = this.maw_saliva.getChild("saliva_3");
		this.saliva_4 = this.maw_saliva.getChild("saliva_4");
		this.saliva_5 = this.maw_saliva.getChild("saliva_5");
		this.middle_body = this.main_body.getChild("middle_body");
		this.middle_body_deco = this.middle_body.getChild("middle_body_deco");
		this.middle_body_biomass_clumps = this.middle_body_deco.getChild("middle_body_biomass_clumps");
		this.middle_body_calcified_fragments = this.middle_body_deco.getChild("middle_body_calcified_fragments");
		this.middle_body_spine = this.middle_body_deco.getChild("middle_body_spine");
		this.middle_body_hanging_veins = this.middle_body_deco.getChild("middle_body_hanging_veins");
		this.hanging_vein_6 = this.middle_body_hanging_veins.getChild("hanging_vein_6");
		this.hanging_vein_7 = this.middle_body_hanging_veins.getChild("hanging_vein_7");
		this.middle_body_foliage = this.middle_body_deco.getChild("middle_body_foliage");
		this.middle_leg_stumps = this.middle_body.getChild("middle_leg_stumps");
		this.right_middle_leg_growth = this.middle_leg_stumps.getChild("right_middle_leg_growth");
		this.left_middle_leg_growth = this.middle_leg_stumps.getChild("left_middle_leg_growth");
		this.back_body = this.middle_body.getChild("back_body");
		this.back_body_deco = this.back_body.getChild("back_body_deco");
		this.back_body_biomass_clumps = this.back_body_deco.getChild("back_body_biomass_clumps");
		this.back_body_calcified_fragments = this.back_body_deco.getChild("back_body_calcified_fragments");
		this.back_body_spine = this.back_body_deco.getChild("back_body_spine");
		this.back_body_hanging_veins = this.back_body_deco.getChild("back_body_hanging_veins");
		this.hanging_vein_8 = this.back_body_hanging_veins.getChild("hanging_vein_8");
		this.hanging_vein_9 = this.back_body_hanging_veins.getChild("hanging_vein_9");
		this.back_body_foliage = this.back_body_deco.getChild("back_body_foliage");
		this.back_leg_stumps = this.back_body.getChild("back_leg_stumps");
		this.right_back_leg_growth = this.back_leg_stumps.getChild("right_back_leg_growth");
		this.left_back_leg_growth = this.back_leg_stumps.getChild("left_back_leg_growth");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition lvl3_worker_base_body = partdefinition.addOrReplaceChild("lvl3_worker_base_body", CubeListBuilder.create(), PartPose.offset(-0.3895F, -8.8802F, 3.8057F));

		PartDefinition main_body = lvl3_worker_base_body.addOrReplaceChild("main_body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition front_body = main_body.addOrReplaceChild("front_body", CubeListBuilder.create(), PartPose.offset(0.0757F, -0.0454F, -0.155F));

		PartDefinition biomass_large_r1 = front_body.addOrReplaceChild("biomass_large_r1", CubeListBuilder.create().texOffs(0, 43).addBox(-11.0F, -10.5F, -14.5F, 20.0F, 21.0F, 23.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.3138F, 0.4256F, -5.1507F, -0.0437F, 0.0436F, 0.129F));

		PartDefinition biomass_large_r2 = front_body.addOrReplaceChild("biomass_large_r2", CubeListBuilder.create().texOffs(0, 0).addBox(-11.0F, -10.5F, -14.5F, 22.0F, 21.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6862F, -3.5744F, -6.1507F, 0.0437F, 0.0436F, -0.0417F));

		PartDefinition biomass_large_r3 = front_body.addOrReplaceChild("biomass_large_r3", CubeListBuilder.create().texOffs(86, 43).addBox(-9.0F, -10.5F, -14.5F, 20.0F, 21.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6862F, 3.4256F, -8.1507F, 0.0437F, -0.0436F, -0.1764F));

		PartDefinition front_body_deco = front_body.addOrReplaceChild("front_body_deco", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition front_body_biomass_clumps = front_body_deco.addOrReplaceChild("front_body_biomass_clumps", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition biomass_clump_r1 = front_body_biomass_clumps.addOrReplaceChild("biomass_clump_r1", CubeListBuilder.create().texOffs(222, 49).addBox(-4.5F, -4.5F, -4.5F, 9.0F, 7.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.8138F, -6.5744F, -7.1507F, -0.1916F, 0.1783F, 0.0832F));

		PartDefinition biomass_clump_r2 = front_body_biomass_clumps.addOrReplaceChild("biomass_clump_r2", CubeListBuilder.create().texOffs(154, 220).addBox(-4.5F, -4.5F, -4.5F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.8138F, -9.5744F, -13.1507F, -0.024F, -0.2224F, -0.2277F));

		PartDefinition biomass_clump_r3 = front_body_biomass_clumps.addOrReplaceChild("biomass_clump_r3", CubeListBuilder.create().texOffs(118, 218).addBox(-4.5F, -4.5F, -4.5F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.1862F, -9.5744F, -9.1507F, -0.024F, -0.2224F, -0.2277F));

		PartDefinition biomass_clump_r4 = front_body_biomass_clumps.addOrReplaceChild("biomass_clump_r4", CubeListBuilder.create().texOffs(216, 175).addBox(-4.5F, -4.5F, -4.5F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.1862F, -5.5744F, -17.1507F, -0.0533F, 0.2184F, -0.1167F));

		PartDefinition front_body_calcified_fragments = front_body_deco.addOrReplaceChild("front_body_calcified_fragments", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition calcified_fragment_r1 = front_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r1", CubeListBuilder.create().texOffs(0, 259).addBox(-1.5F, -2.0F, -4.5F, 5.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.1862F, 11.9256F, -4.1507F, 0.0579F, -0.2555F, 1.3452F));

		PartDefinition calcified_fragment_r2 = front_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r2", CubeListBuilder.create().texOffs(258, 56).addBox(-3.5F, -2.0F, -4.5F, 7.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.1862F, 5.9256F, -20.1507F, -0.1007F, -0.1934F, 1.4175F));

		PartDefinition calcified_fragment_r3 = front_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r3", CubeListBuilder.create().texOffs(188, 261).addBox(-3.5F, -2.0F, -3.5F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.1862F, -1.0744F, -4.1507F, 0.1757F, 0.144F, 1.5077F));

		PartDefinition calcified_fragment_r4 = front_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r4", CubeListBuilder.create().texOffs(256, 65).addBox(-2.5F, -2.0F, -4.5F, 6.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.8138F, 9.9256F, -14.1507F, 0.088F, -0.1304F, 1.7775F));

		PartDefinition calcified_fragment_r5 = front_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r5", CubeListBuilder.create().texOffs(128, 254).addBox(-3.5F, -2.0F, -4.5F, 6.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.8138F, -2.0744F, 1.8493F, -0.114F, 0.1459F, 1.6848F));

		PartDefinition calcified_fragment_r6 = front_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r6", CubeListBuilder.create().texOffs(258, 223).addBox(-3.5F, -2.0F, -4.5F, 5.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.8138F, -7.0744F, -12.1507F, 0.131F, -0.0433F, 1.5651F));

		PartDefinition calcified_fragment_r7 = front_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r7", CubeListBuilder.create().texOffs(230, 134).addBox(-3.5F, -2.0F, -4.5F, 7.0F, 4.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.1862F, -5.0744F, -20.1507F, 0.1752F, -0.0859F, -0.2334F));

		PartDefinition calcified_fragment_r8 = front_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r8", CubeListBuilder.create().texOffs(224, 161).addBox(-3.5F, -2.0F, -4.5F, 7.0F, 4.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.8138F, -10.0744F, -15.1507F, -0.0873F, 0.0F, 0.2618F));

		PartDefinition calcified_fragment_r9 = front_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r9", CubeListBuilder.create().texOffs(258, 148).addBox(-3.5F, -2.0F, -4.5F, 7.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.1862F, -11.0744F, -24.1507F, 0.0726F, -0.2163F, -0.134F));

		PartDefinition calcified_fragment_r10 = front_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r10", CubeListBuilder.create().texOffs(266, 98).addBox(-3.5F, -2.0F, -3.5F, 5.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.8138F, -14.0744F, -11.1507F, -0.0636F, 0.2684F, 0.0902F));

		PartDefinition calcified_fragment_r11 = front_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r11", CubeListBuilder.create().texOffs(242, 0).addBox(-3.5F, -2.0F, -4.5F, 7.0F, 6.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.8138F, -13.0744F, -0.1507F, -0.48F, -0.0873F, 0.0F));

		PartDefinition calcified_fragment_r12 = front_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r12", CubeListBuilder.create().texOffs(0, 246).addBox(-3.5F, -2.0F, -4.5F, 7.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.1862F, -14.0744F, -9.1507F, -0.0436F, -0.091F, -0.0834F));

		PartDefinition calcified_fragment_r13 = front_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r13", CubeListBuilder.create().texOffs(230, 244).addBox(-3.5F, -2.0F, -4.5F, 7.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.8138F, -10.0744F, -4.1507F, -0.0873F, 0.0F, 0.0873F));

		PartDefinition front_body_spine = front_body_deco.addOrReplaceChild("front_body_spine", CubeListBuilder.create(), PartPose.offset(-0.6398F, -14.3684F, -8.3326F));

		PartDefinition bone_spikes_r1 = front_body_spine.addOrReplaceChild("bone_spikes_r1", CubeListBuilder.create().texOffs(166, 0).addBox(0.0F, -4.5F, -12.0F, 0.0F, 9.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3306F, -2.6564F, -0.2572F, -0.0853F, -0.0437F, 0.0018F));

		PartDefinition spine_ridge_r1 = front_body_spine.addOrReplaceChild("spine_ridge_r1", CubeListBuilder.create().texOffs(290, 120).addBox(-3.0F, -2.5F, -0.5F, 6.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4336F, 0.3816F, 8.9577F, -0.1323F, 0.032F, -0.0903F));

		PartDefinition spine_ridge_r2 = front_body_spine.addOrReplaceChild("spine_ridge_r2", CubeListBuilder.create().texOffs(78, 269).addBox(-3.0F, -2.5F, -0.5F, 6.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3336F, 0.3816F, 5.9577F, -0.6984F, 0.081F, -0.0528F));

		PartDefinition spine_ridge_r3 = front_body_spine.addOrReplaceChild("spine_ridge_r3", CubeListBuilder.create().texOffs(216, 261).addBox(-3.0F, -2.5F, -0.5F, 6.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1336F, 0.3816F, 2.9577F, -0.1323F, 0.032F, -0.0903F));

		PartDefinition spine_ridge_r4 = front_body_spine.addOrReplaceChild("spine_ridge_r4", CubeListBuilder.create().texOffs(168, 238).addBox(-3.0F, -2.5F, -0.5F, 6.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0664F, -0.1184F, -0.0423F, 0.1747F, -0.0055F, -0.0414F));

		PartDefinition spine_ridge_r5 = front_body_spine.addOrReplaceChild("spine_ridge_r5", CubeListBuilder.create().texOffs(234, 42).addBox(-3.0F, -2.5F, -0.5F, 6.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3336F, 0.3816F, -3.0423F, -0.1291F, 0.0434F, -0.0038F));

		PartDefinition spine_ridge_r6 = front_body_spine.addOrReplaceChild("spine_ridge_r6", CubeListBuilder.create().texOffs(214, 26).addBox(-3.0F, -2.5F, -0.5F, 6.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9336F, 0.3816F, -6.0423F, -0.1309F, 0.0872F, -0.0417F));

		PartDefinition spine_ridge_r7 = front_body_spine.addOrReplaceChild("spine_ridge_r7", CubeListBuilder.create().texOffs(72, 111).addBox(-3.0F, -2.5F, -0.5F, 6.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0336F, 0.3816F, -9.0423F, -0.1328F, 0.0436F, -0.0854F));

		PartDefinition spine_r1 = front_body_spine.addOrReplaceChild("spine_r1", CubeListBuilder.create().texOffs(238, 208).addBox(-2.5F, -2.0F, -5.5F, 5.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3066F, 0.4324F, 5.9216F, -0.0853F, 0.0435F, 0.0019F));

		PartDefinition spine_r2 = front_body_spine.addOrReplaceChild("spine_r2", CubeListBuilder.create().texOffs(238, 193).addBox(-2.5F, -2.0F, -5.5F, 5.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6277F, 0.4529F, -5.0679F, 0.0895F, -0.0868F, -0.0097F));

		PartDefinition malformed_skulls = front_body_deco.addOrReplaceChild("malformed_skulls", CubeListBuilder.create(), PartPose.offset(0.8138F, -10.5744F, -16.6507F));

		PartDefinition malformed_skull_1 = malformed_skulls.addOrReplaceChild("malformed_skull_1", CubeListBuilder.create().texOffs(0, 230).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, -4.5F, -3.0F, -0.1156F, 0.1298F, -0.118F));

		PartDefinition overdeveloped_skull_r1 = malformed_skull_1.addOrReplaceChild("overdeveloped_skull_r1", CubeListBuilder.create().texOffs(216, 193).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 3.0F, 3.0F, -0.1747F, -0.043F, 0.0948F));

		PartDefinition overdeveloped_skull_r2 = malformed_skull_1.addOrReplaceChild("overdeveloped_skull_r2", CubeListBuilder.create().texOffs(144, 167).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -2.3F, -3.0F, 0.1164F, 0.1567F, 0.176F));

		PartDefinition overdeveloped_skull_r3 = malformed_skull_1.addOrReplaceChild("overdeveloped_skull_r3", CubeListBuilder.create().texOffs(270, 200).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -2.0F, -2.0F, 0.132F, -0.1298F, -0.1044F));

		PartDefinition malformed_skull_2 = malformed_skulls.addOrReplaceChild("malformed_skull_2", CubeListBuilder.create().texOffs(230, 118).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.5F, -3.5F, 0.0F, 0.0873F, -0.3491F, 0.0F));

		PartDefinition overdeveloped_skull_r4 = malformed_skull_2.addOrReplaceChild("overdeveloped_skull_r4", CubeListBuilder.create().texOffs(128, 167).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 3.0F, -3.0F, 0.1747F, -0.043F, -0.0512F));

		PartDefinition overdeveloped_skull_r5 = malformed_skull_2.addOrReplaceChild("overdeveloped_skull_r5", CubeListBuilder.create().texOffs(202, 286).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, -2.5F, 2.5F, -0.1955F, 0.0966F, -0.1955F));

		PartDefinition overdeveloped_skull_r6 = malformed_skull_2.addOrReplaceChild("overdeveloped_skull_r6", CubeListBuilder.create().texOffs(286, 160).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 0.5F, -2.5F, 0.1362F, -0.4852F, 0.1082F));

		PartDefinition malformed_skull_3 = malformed_skulls.addOrReplaceChild("malformed_skull_3", CubeListBuilder.create().texOffs(234, 26).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.5F, 6.5F, -3.0F, 0.0003F, -0.7816F, 0.1231F));

		PartDefinition overdeveloped_skull_r7 = malformed_skull_3.addOrReplaceChild("overdeveloped_skull_r7", CubeListBuilder.create().texOffs(284, 287).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, 2.5F, -2.5F, 0.0901F, -0.2577F, -0.1806F));

		PartDefinition overdeveloped_skull_r8 = malformed_skull_3.addOrReplaceChild("overdeveloped_skull_r8", CubeListBuilder.create().texOffs(286, 223).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 0.5F, 2.5F, -0.1329F, 0.173F, 0.0643F));

		PartDefinition malformed_skull_4 = malformed_skulls.addOrReplaceChild("malformed_skull_4", CubeListBuilder.create().texOffs(32, 234).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5F, 1.5F, 6.0F, -0.0873F, 1.2217F, 0.0F));

		PartDefinition overdeveloped_skull_r9 = malformed_skull_4.addOrReplaceChild("overdeveloped_skull_r9", CubeListBuilder.create().texOffs(262, 248).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, 3.0F, 3.0F, 0.0F, 0.3054F, -0.1745F));

		PartDefinition overdeveloped_skull_r10 = malformed_skull_4.addOrReplaceChild("overdeveloped_skull_r10", CubeListBuilder.create().texOffs(262, 126).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 3.0F, 3.0F, -0.7903F, 0.9338F, -0.6819F));

		PartDefinition overdeveloped_skull_r11 = malformed_skull_4.addOrReplaceChild("overdeveloped_skull_r11", CubeListBuilder.create().texOffs(190, 220).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 3.0F, -1.0F, -0.1764F, -0.1946F, -0.0985F));

		PartDefinition overdeveloped_skull_r12 = malformed_skull_4.addOrReplaceChild("overdeveloped_skull_r12", CubeListBuilder.create().texOffs(20, 288).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -2.5F, -2.5F, 0.134F, -0.2163F, 0.0583F));

		PartDefinition front_body_hanging_veins = front_body_deco.addOrReplaceChild("front_body_hanging_veins", CubeListBuilder.create(), PartPose.offset(-0.5862F, 12.6256F, -8.4507F));

		PartDefinition hanging_vein_1 = front_body_hanging_veins.addOrReplaceChild("hanging_vein_1", CubeListBuilder.create().texOffs(104, 222).addBox(-3.5F, -0.5F, 0.0F, 7.0F, 11.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-8.6F, 2.8F, 2.8F));

		PartDefinition hanging_vein_2 = front_body_hanging_veins.addOrReplaceChild("hanging_vein_2", CubeListBuilder.create().texOffs(222, 286).addBox(-3.5F, -0.5F, 0.0F, 7.0F, 11.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-7.6F, 1.8F, -6.2F));

		PartDefinition hanging_vein_3 = front_body_hanging_veins.addOrReplaceChild("hanging_vein_3", CubeListBuilder.create().texOffs(168, 288).addBox(-3.5F, -0.5F, 0.0F, 7.0F, 11.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(11.4F, -2.2F, -11.2F));

		PartDefinition hanging_vein_4 = front_body_hanging_veins.addOrReplaceChild("hanging_vein_4", CubeListBuilder.create().texOffs(112, 291).addBox(-3.5F, -0.5F, 0.0F, 7.0F, 11.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(13.4F, -1.2F, 4.8F));

		PartDefinition hanging_vein_5 = front_body_hanging_veins.addOrReplaceChild("hanging_vein_5", CubeListBuilder.create().texOffs(40, 293).addBox(-3.5F, -0.5F, 0.0F, 7.0F, 11.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-8.6F, -1.2F, 9.8F));

		PartDefinition front_body_foliage = front_body_deco.addOrReplaceChild("front_body_foliage", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition fungal_petal_r1 = front_body_foliage.addOrReplaceChild("fungal_petal_r1", CubeListBuilder.create().texOffs(-10, 309).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.6862F, -3.0744F, -12.6507F, -3.1416F, -0.9163F, 2.7489F));

		PartDefinition fungal_petal_r2 = front_body_foliage.addOrReplaceChild("fungal_petal_r2", CubeListBuilder.create().texOffs(-10, 309).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.6862F, 12.9256F, -22.6507F, 0.2618F, 0.0F, -0.2182F));

		PartDefinition fungal_petal_r3 = front_body_foliage.addOrReplaceChild("fungal_petal_r3", CubeListBuilder.create().texOffs(-10, 309).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.6862F, 4.9256F, -5.6507F, -0.1427F, -0.9114F, -0.236F));

		PartDefinition fungal_petal_r4 = front_body_foliage.addOrReplaceChild("fungal_petal_r4", CubeListBuilder.create().texOffs(-10, 309).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.6862F, -8.0744F, -19.6507F, 3.1416F, -0.5236F, 2.8362F));

		PartDefinition fungal_petal_r5 = front_body_foliage.addOrReplaceChild("fungal_petal_r5", CubeListBuilder.create().texOffs(-10, 309).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.3138F, 6.9256F, 2.3493F, 0.0F, 0.5236F, 0.5236F));

		PartDefinition fungal_petal_r6 = front_body_foliage.addOrReplaceChild("fungal_petal_r6", CubeListBuilder.create().texOffs(-10, 309).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(22.3138F, -7.0744F, -3.6507F, -0.1415F, 0.3892F, 0.1642F));

		PartDefinition fungal_petal_r7 = front_body_foliage.addOrReplaceChild("fungal_petal_r7", CubeListBuilder.create().texOffs(-10, 309).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.3138F, -4.0744F, -11.6507F, 0.0F, -0.2182F, 0.3491F));

		PartDefinition fungal_petal_r8 = front_body_foliage.addOrReplaceChild("fungal_petal_r8", CubeListBuilder.create().texOffs(-10, 309).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.3138F, 0.9256F, -19.6507F, 0.346F, -0.05F, 0.121F));

		PartDefinition face_portion = front_body.addOrReplaceChild("face_portion", CubeListBuilder.create(), PartPose.offset(0.1474F, -0.1089F, -22.654F));

		PartDefinition biomass_large_r4 = face_portion.addOrReplaceChild("biomass_large_r4", CubeListBuilder.create().texOffs(164, 118).addBox(-12.0F, -9.0F, -3.5F, 24.0F, 18.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.058F, 0.3951F, 2.6295F, 0.0437F, 0.0436F, -0.0417F));

		PartDefinition mouth = face_portion.addOrReplaceChild("mouth", CubeListBuilder.create(), PartPose.offset(-0.1323F, -0.3054F, -0.8761F));

		PartDefinition mouth_outline = mouth.addOrReplaceChild("mouth_outline", CubeListBuilder.create(), PartPose.offset(-0.3423F, 0.114F, 1.0513F));

		PartDefinition biomass_clump_r5 = mouth_outline.addOrReplaceChild("biomass_clump_r5", CubeListBuilder.create().texOffs(136, 238).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.6699F, 5.8876F, 0.5201F, 0.2521F, -0.2096F, -0.2688F));

		PartDefinition biomass_clump_r6 = mouth_outline.addOrReplaceChild("biomass_clump_r6", CubeListBuilder.create().texOffs(202, 244).addBox(-3.0F, -4.0F, -4.0F, 6.0F, 9.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4667F, -1.4892F, 1.1804F, -0.0506F, -0.0003F, -0.0698F));

		PartDefinition biomass_clump_r7 = mouth_outline.addOrReplaceChild("biomass_clump_r7", CubeListBuilder.create().texOffs(72, 99).addBox(-2.0F, -4.5F, -1.5F, 4.0F, 9.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.4725F, 5.8778F, -1.4839F, -0.0091F, 0.0498F, 1.3262F));

		PartDefinition biomass_clump_r8 = mouth_outline.addOrReplaceChild("biomass_clump_r8", CubeListBuilder.create().texOffs(72, 87).addBox(-2.0F, -4.5F, -1.5F, 4.0F, 9.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.1604F, -5.2657F, -1.5707F, -0.0344F, 0.0371F, 0.7586F));

		PartDefinition biomass_clump_r9 = mouth_outline.addOrReplaceChild("biomass_clump_r9", CubeListBuilder.create().texOffs(222, 65).addBox(-5.0F, -4.0F, -4.0F, 9.0F, 9.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.3333F, 0.7108F, 0.2804F, -0.0506F, -0.0003F, -0.0698F));

		PartDefinition biomass_clump_r10 = mouth_outline.addOrReplaceChild("biomass_clump_r10", CubeListBuilder.create().texOffs(88, 28).addBox(-9.0F, -3.0F, -4.0F, 18.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6521F, 9.2924F, -0.1179F, 0.3421F, -0.0003F, -0.0698F));

		PartDefinition biomass_clump_r11 = mouth_outline.addOrReplaceChild("biomass_clump_r11", CubeListBuilder.create().texOffs(38, 183).addBox(-8.0F, -3.0F, -4.0F, 16.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3479F, -9.7076F, 0.6821F, -0.1815F, -0.0003F, -0.0698F));

		PartDefinition biomass_clump_r12 = mouth_outline.addOrReplaceChild("biomass_clump_r12", CubeListBuilder.create().texOffs(64, 237).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6699F, -8.1124F, 0.5201F, -0.2108F, -0.139F, 0.1239F));

		PartDefinition biomass_clump_r13 = mouth_outline.addOrReplaceChild("biomass_clump_r13", CubeListBuilder.create().texOffs(128, 200).addBox(-4.5F, -3.5F, -5.5F, 10.0F, 7.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.9746F, -7.125F, -1.9932F, 0.1332F, 0.0024F, -0.3488F));

		PartDefinition biomass_clump_r14 = mouth_outline.addOrReplaceChild("biomass_clump_r14", CubeListBuilder.create().texOffs(104, 236).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.3301F, -6.1124F, 0.5201F, -0.2768F, 0.0983F, -0.3461F));

		PartDefinition biomass_clump_r15 = mouth_outline.addOrReplaceChild("biomass_clump_r15", CubeListBuilder.create().texOffs(234, 98).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.3301F, 7.8876F, -0.4799F, 0.2273F, 0.1638F, 0.1832F));

		PartDefinition mouth_innards = mouth.addOrReplaceChild("mouth_innards", CubeListBuilder.create(), PartPose.offset(0.4677F, 2.3829F, -0.9083F));

		PartDefinition teeth_r1 = mouth_innards.addOrReplaceChild("teeth_r1", CubeListBuilder.create().texOffs(224, 228).addBox(-8.5F, -8.0F, 0.0F, 17.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1254F, -2.4969F, 0.0571F, 0.0437F, 0.0436F, -0.0417F));

		PartDefinition teeth_r2 = mouth_innards.addOrReplaceChild("teeth_r2", CubeListBuilder.create().texOffs(190, 228).addBox(-8.5F, -8.0F, 0.0F, 17.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1254F, -2.4969F, -0.3429F, 0.0437F, 0.0436F, -0.0417F));

		PartDefinition biomass_layer_r1 = mouth_innards.addOrReplaceChild("biomass_layer_r1", CubeListBuilder.create().texOffs(224, 145).addBox(-8.5F, -8.0F, 0.0F, 17.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1254F, -2.4969F, -0.1429F, 0.0437F, 0.0436F, -0.0417F));

		PartDefinition saliva_r1 = mouth_innards.addOrReplaceChild("saliva_r1", CubeListBuilder.create().texOffs(170, 75).addBox(-7.0F, -3.0F, -4.0F, 15.0F, 6.0F, 5.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-0.158F, 7.0236F, 1.8417F, 0.3421F, -0.0003F, -0.0698F));

		PartDefinition eyes = face_portion.addOrReplaceChild("eyes", CubeListBuilder.create(), PartPose.offset(0.1486F, -0.0443F, -2.7514F));

		PartDefinition medium_vigil_eye_1 = eyes.addOrReplaceChild("medium_vigil_eye_1", CubeListBuilder.create().texOffs(120, 267).addBox(-3.0F, -3.0F, -4.375F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.9746F, -6.8956F, -2.1703F, 0.3202F, -0.3408F, -0.071F));

		PartDefinition medium_vigil_eye_pupil_1 = medium_vigil_eye_1.addOrReplaceChild("medium_vigil_eye_pupil_1", CubeListBuilder.create().texOffs(238, 223).addBox(-2.0F, -2.0F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.625F));

		PartDefinition medium_vigil_eye_2 = eyes.addOrReplaceChild("medium_vigil_eye_2", CubeListBuilder.create().texOffs(54, 269).addBox(-3.0F, -3.0F, -4.375F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.4746F, 0.7044F, 1.1297F, 0.0876F, -0.0869F, -0.0076F));

		PartDefinition medium_vigil_eye_pupil_2 = medium_vigil_eye_2.addOrReplaceChild("medium_vigil_eye_pupil_2", CubeListBuilder.create().texOffs(248, 42).addBox(-2.0F, -2.0F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.625F));

		PartDefinition medium_vigil_eye_3 = eyes.addOrReplaceChild("medium_vigil_eye_3", CubeListBuilder.create().texOffs(144, 270).addBox(-3.0F, -3.0F, -4.375F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.8254F, -8.8956F, 1.1297F, 0.132F, 0.1298F, 0.0172F));

		PartDefinition medium_vigil_eye_pupil_3 = medium_vigil_eye_3.addOrReplaceChild("medium_vigil_eye_pupil_3", CubeListBuilder.create().texOffs(248, 223).addBox(-2.0F, -2.0F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.625F));

		PartDefinition small_vigil_eye_1 = eyes.addOrReplaceChild("small_vigil_eye_1", CubeListBuilder.create().texOffs(68, 216).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5309F, -11.3783F, -0.8472F, -0.4414F, -0.1542F, 0.0965F));

		PartDefinition small_vigil_eye_2 = eyes.addOrReplaceChild("small_vigil_eye_2", CubeListBuilder.create().texOffs(294, 92).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.5309F, 2.6217F, -0.8472F, -0.2598F, -0.173F, -0.023F));

		PartDefinition small_vigil_eye_3 = eyes.addOrReplaceChild("small_vigil_eye_3", CubeListBuilder.create().texOffs(300, 275).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.5309F, 10.6217F, -0.8472F, 0.3062F, 0.0852F, 0.0189F));

		PartDefinition small_vigil_eye_4 = eyes.addOrReplaceChild("small_vigil_eye_4", CubeListBuilder.create().texOffs(300, 281).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.4691F, 12.6217F, 0.1528F, 1.0405F, 0.1394F, -0.0138F));

		PartDefinition front_arms = front_body.addOrReplaceChild("front_arms", CubeListBuilder.create(), PartPose.offset(0.1138F, -0.0744F, -26.7757F));

		PartDefinition upper_arms = front_arms.addOrReplaceChild("upper_arms", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3F, -7.5F, 0.125F, 0.3927F, 0.0F, 0.0F));

		PartDefinition right_upper_arm_1 = upper_arms.addOrReplaceChild("right_upper_arm_1", CubeListBuilder.create().texOffs(284, 270).addBox(-2.0F, -0.5F, -2.0F, 4.0F, 13.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.5F, 1.0F, -2.0F, -0.6981F, 0.5236F, 0.0F));

		PartDefinition expanded_flesh_r1 = right_upper_arm_1.addOrReplaceChild("expanded_flesh_r1", CubeListBuilder.create().texOffs(56, 304).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 6.0F, -1.5F, 0.0903F, -0.2608F, -0.2415F));

		PartDefinition expanded_flesh_r2 = right_upper_arm_1.addOrReplaceChild("expanded_flesh_r2", CubeListBuilder.create().texOffs(304, 120).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 8.0F, 1.5F, -0.1429F, -0.3887F, 0.6974F));

		PartDefinition right_upper_arm_2 = right_upper_arm_1.addOrReplaceChild("right_upper_arm_2", CubeListBuilder.create().texOffs(216, 270).addBox(-2.4F, -0.5F, -2.5F, 5.0F, 11.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, -0.3843F, -0.0829F, -0.202F));

		PartDefinition expanded_flesh_r3 = right_upper_arm_2.addOrReplaceChild("expanded_flesh_r3", CubeListBuilder.create().texOffs(294, 188).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6F, 2.5F, -1.5F, 0.121F, -0.2864F, -0.5178F));

		PartDefinition expanded_flesh_r4 = right_upper_arm_2.addOrReplaceChild("expanded_flesh_r4", CubeListBuilder.create().texOffs(8, 139).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9F, 7.5F, 2.0F, 0.3532F, 0.2457F, 0.3604F));

		PartDefinition right_upper_arm_3 = right_upper_arm_2.addOrReplaceChild("right_upper_arm_3", CubeListBuilder.create().texOffs(186, 285).addBox(-1.7F, -0.5F, -2.1F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.0F, -1.0F, -0.582F, -0.1975F, -0.2898F));

		PartDefinition expanded_flesh_r5 = right_upper_arm_3.addOrReplaceChild("expanded_flesh_r5", CubeListBuilder.create().texOffs(294, 196).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7F, 2.5F, 0.9F, 0.0925F, 0.2891F, 0.3645F));

		PartDefinition expanded_flesh_r6 = right_upper_arm_3.addOrReplaceChild("expanded_flesh_r6", CubeListBuilder.create().texOffs(196, 304).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8F, 8.0F, -1.6F, -0.293F, -0.5782F, -0.0885F));

		PartDefinition right_upper_hand = right_upper_arm_3.addOrReplaceChild("right_upper_hand", CubeListBuilder.create().texOffs(286, 39).addBox(-2.3802F, -1.103F, -2.5035F, 5.0F, 6.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1802F, 9.603F, -0.0965F, 0.6122F, -0.0806F, -0.0335F));

		PartDefinition right_upper_finger_1 = right_upper_hand.addOrReplaceChild("right_upper_finger_1", CubeListBuilder.create(), PartPose.offset(0.9198F, 2.4301F, -1.7665F));

		PartDefinition claw_r1 = right_upper_finger_1.addOrReplaceChild("claw_r1", CubeListBuilder.create().texOffs(118, 203).addBox(0.0F, -4.0F, -2.5F, 0.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.7124F, -3.6256F, -0.2182F, 0.0F, 0.0F));

		PartDefinition biomass_clump_r16 = right_upper_finger_1.addOrReplaceChild("biomass_clump_r16", CubeListBuilder.create().texOffs(38, 304).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5331F, 0.7631F, -0.2182F, 0.0F, 0.0F));

		PartDefinition right_upper_finger_2 = right_upper_hand.addOrReplaceChild("right_upper_finger_2", CubeListBuilder.create(), PartPose.offset(2.0465F, 1.1322F, 0.8965F));

		PartDefinition claw_r2 = right_upper_finger_2.addOrReplaceChild("claw_r2", CubeListBuilder.create().texOffs(286, 70).addBox(-2.0F, -4.0F, 0.0F, 4.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.3058F, 8.2808F, 0.0F, 0.0F, 0.0F, -0.1745F));

		PartDefinition biomass_clump_r17 = right_upper_finger_2.addOrReplaceChild("biomass_clump_r17", CubeListBuilder.create().texOffs(232, 193).addBox(0.0F, 0.0F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2267F, -0.2352F, 0.0F, 0.0F, 0.0F, -0.1745F));

		PartDefinition right_upper_finger_3 = right_upper_hand.addOrReplaceChild("right_upper_finger_3", CubeListBuilder.create(), PartPose.offset(-1.3923F, -0.7148F, -1.9231F));

		PartDefinition claw_r3 = right_upper_finger_3.addOrReplaceChild("claw_r3", CubeListBuilder.create().texOffs(64, 123).addBox(0.0F, -4.0F, -2.0F, 0.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.317F, 7.5266F, -4.4345F, -0.3708F, 0.4721F, -0.0902F));

		PartDefinition biomass_clump_r18 = right_upper_finger_3.addOrReplaceChild("biomass_clump_r18", CubeListBuilder.create().texOffs(92, 253).addBox(-0.5F, 0.0F, -0.9F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3121F, -0.3882F, 0.1196F, -0.3708F, 0.4721F, -0.0902F));

		PartDefinition right_upper_finger_4 = right_upper_hand.addOrReplaceChild("right_upper_finger_4", CubeListBuilder.create(), PartPose.offset(-1.6938F, 2.2554F, 0.2965F));

		PartDefinition claw_r4 = right_upper_finger_4.addOrReplaceChild("claw_r4", CubeListBuilder.create().texOffs(46, 304).addBox(-2.5F, -4.0F, 0.0F, 5.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.613F, 5.756F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition biomass_clump_r19 = right_upper_finger_4.addOrReplaceChild("biomass_clump_r19", CubeListBuilder.create().texOffs(140, 304).addBox(-2.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6136F, -0.3584F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition left_upper_arm_1 = upper_arms.addOrReplaceChild("left_upper_arm_1", CubeListBuilder.create().texOffs(168, 270).addBox(-2.0F, -0.5F, -3.0F, 4.0F, 13.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.5F, -1.0F, 3.0F, -0.8727F, -0.6109F, 0.0F));

		PartDefinition expanded_flesh_r7 = left_upper_arm_1.addOrReplaceChild("expanded_flesh_r7", CubeListBuilder.create().texOffs(294, 204).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.5F, -2.0F, -0.6656F, -0.3006F, 0.1828F));

		PartDefinition left_upper_arm_2 = left_upper_arm_1.addOrReplaceChild("left_upper_arm_2", CubeListBuilder.create().texOffs(150, 282).addBox(-2.4F, -0.5F, -2.5F, 5.0F, 13.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, -0.5236F, 0.2291F, 0.3747F));

		PartDefinition expanded_flesh_r8 = left_upper_arm_2.addOrReplaceChild("expanded_flesh_r8", CubeListBuilder.create().texOffs(304, 287).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, 1.0F, 0.5F, 0.3873F, -0.0049F, 0.1548F));

		PartDefinition expanded_flesh_r9 = left_upper_arm_2.addOrReplaceChild("expanded_flesh_r9", CubeListBuilder.create().texOffs(236, 294).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9F, 11.0F, -1.0F, 0.1741F, -0.1591F, 0.1493F));

		PartDefinition left_upper_arm_3 = left_upper_arm_2.addOrReplaceChild("left_upper_arm_3", CubeListBuilder.create().texOffs(284, 174).addBox(-1.7F, -0.5F, -3.1F, 4.0F, 9.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 7.0F, 0.0F, -0.4272F, 0.0916F, 0.1983F));

		PartDefinition expanded_flesh_r10 = left_upper_arm_3.addOrReplaceChild("expanded_flesh_r10", CubeListBuilder.create().texOffs(304, 293).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8F, 0.0F, 1.4F, 0.4785F, 0.0802F, 0.3299F));

		PartDefinition left_upper_hand = left_upper_arm_3.addOrReplaceChild("left_upper_hand", CubeListBuilder.create().texOffs(0, 284).addBox(-2.3802F, -1.103F, -3.5035F, 5.0F, 9.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1802F, 6.603F, -0.0965F, 0.6109F, 0.0F, 0.0F));

		PartDefinition expanded_flesh_r11 = left_upper_hand.addOrReplaceChild("expanded_flesh_r11", CubeListBuilder.create().texOffs(0, 139).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3198F, -0.803F, -3.2035F, -0.0582F, -0.8288F, -0.4237F));

		PartDefinition left_upper_finger_1 = left_upper_hand.addOrReplaceChild("left_upper_finger_1", CubeListBuilder.create(), PartPose.offsetAndRotation(1.9198F, 5.4301F, -2.7665F, -1.5708F, -1.2654F, 1.5708F));

		PartDefinition claw_r5 = left_upper_finger_1.addOrReplaceChild("claw_r5", CubeListBuilder.create().texOffs(154, 119).addBox(0.0F, -4.0F, -2.5F, 0.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.7124F, -3.6256F, -0.2182F, 0.0F, 0.0F));

		PartDefinition biomass_clump_r20 = left_upper_finger_1.addOrReplaceChild("biomass_clump_r20", CubeListBuilder.create().texOffs(30, 298).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5331F, 0.7631F, -0.2182F, 0.0F, 0.0F));

		PartDefinition left_upper_finger_2 = left_upper_hand.addOrReplaceChild("left_upper_finger_2", CubeListBuilder.create(), PartPose.offset(2.0465F, 0.1322F, -0.1035F));

		PartDefinition claw_r6 = left_upper_finger_2.addOrReplaceChild("claw_r6", CubeListBuilder.create().texOffs(64, 135).addBox(-2.0F, -4.0F, 0.0F, 4.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.3058F, 8.2808F, 0.0F, 0.0F, 0.0F, -0.1745F));

		PartDefinition biomass_clump_r21 = left_upper_finger_2.addOrReplaceChild("biomass_clump_r21", CubeListBuilder.create().texOffs(166, 33).addBox(0.0F, 0.0F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2267F, -0.2352F, 0.0F, 0.0F, 0.0F, -0.1745F));

		PartDefinition left_upper_finger_3 = left_upper_hand.addOrReplaceChild("left_upper_finger_3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.6077F, 3.2852F, 0.8769F, -3.0052F, 0.4304F, 3.1415F));

		PartDefinition claw_r7 = left_upper_finger_3.addOrReplaceChild("claw_r7", CubeListBuilder.create().texOffs(96, 237).addBox(0.0F, -4.0F, -2.0F, 0.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.317F, 7.5266F, -4.4345F, -0.3708F, 0.4721F, -0.0902F));

		PartDefinition biomass_clump_r22 = left_upper_finger_3.addOrReplaceChild("biomass_clump_r22", CubeListBuilder.create().texOffs(32, 207).addBox(-0.5F, 0.0F, -0.9F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3121F, -0.3882F, 0.1196F, -0.3708F, 0.4721F, -0.0902F));

		PartDefinition left_upper_finger_4 = left_upper_hand.addOrReplaceChild("left_upper_finger_4", CubeListBuilder.create(), PartPose.offset(-1.6938F, 5.2555F, -0.7035F));

		PartDefinition claw_r8 = left_upper_finger_4.addOrReplaceChild("claw_r8", CubeListBuilder.create().texOffs(274, 302).addBox(-2.5F, -4.0F, 0.0F, 5.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.613F, 5.756F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition biomass_clump_r23 = left_upper_finger_4.addOrReplaceChild("biomass_clump_r23", CubeListBuilder.create().texOffs(278, 126).addBox(-2.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6136F, -0.3584F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition lower_arm_growths = front_arms.addOrReplaceChild("lower_arm_growths", CubeListBuilder.create(), PartPose.offset(0.3F, 7.5F, -0.125F));

		PartDefinition right_lower_arm_growth = lower_arm_growths.addOrReplaceChild("right_lower_arm_growth", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.4F, 0.5F, -0.5F, 0.2618F, 0.0F, 0.0F));

		PartDefinition biomass_clump_r24 = right_lower_arm_growth.addOrReplaceChild("biomass_clump_r24", CubeListBuilder.create().texOffs(268, 294).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, -1.0F, 0.75F, -0.3006F, 0.2157F, -0.1984F));

		PartDefinition biomass_clump_r25 = right_lower_arm_growth.addOrReplaceChild("biomass_clump_r25", CubeListBuilder.create().texOffs(304, 299).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 1.5F, -0.75F, 1.2969F, -0.2947F, 0.0814F));

		PartDefinition biomass_clump_r26 = right_lower_arm_growth.addOrReplaceChild("biomass_clump_r26", CubeListBuilder.create().texOffs(68, 305).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -1.5F, 0.25F, 0.1298F, -0.0832F, -0.1919F));

		PartDefinition biomass_clump_r27 = right_lower_arm_growth.addOrReplaceChild("biomass_clump_r27", CubeListBuilder.create().texOffs(252, 294).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 1.0F, -0.25F, 0.6981F, 0.6109F, 0.0F));

		PartDefinition left_lower_arm_growth = lower_arm_growths.addOrReplaceChild("left_lower_arm_growth", CubeListBuilder.create(), PartPose.offsetAndRotation(10.4F, -0.5F, 0.5F, 0.6109F, -0.1745F, 0.0F));

		PartDefinition biomass_clump_r28 = left_lower_arm_growth.addOrReplaceChild("biomass_clump_r28", CubeListBuilder.create().texOffs(218, 297).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, -1.0F, 0.75F, -0.3006F, 0.2157F, -0.1984F));

		PartDefinition biomass_clump_r29 = left_lower_arm_growth.addOrReplaceChild("biomass_clump_r29", CubeListBuilder.create().texOffs(122, 305).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 1.5F, -0.75F, 1.2969F, -0.2947F, 0.0814F));

		PartDefinition biomass_clump_r30 = left_lower_arm_growth.addOrReplaceChild("biomass_clump_r30", CubeListBuilder.create().texOffs(80, 305).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -1.5F, 0.25F, 0.1298F, -0.0832F, -0.1919F));

		PartDefinition biomass_clump_r31 = left_lower_arm_growth.addOrReplaceChild("biomass_clump_r31", CubeListBuilder.create().texOffs(202, 296).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 1.0F, -0.25F, 0.6981F, 0.6109F, 0.0F));

		PartDefinition front_leg_growths = front_body.addOrReplaceChild("front_leg_growths", CubeListBuilder.create(), PartPose.offset(0.6416F, 3.3999F, -11.1672F));

		PartDefinition right_front_leg_growth = front_leg_growths.addOrReplaceChild("right_front_leg_growth", CubeListBuilder.create(), PartPose.offset(-20.0F, 1.5F, -2.0F));

		PartDefinition biomass_clump_r32 = right_front_leg_growth.addOrReplaceChild("biomass_clump_r32", CubeListBuilder.create().texOffs(260, 270).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0473F, -2.4808F, -2.0472F, -0.3006F, 0.2157F, -0.1984F));

		PartDefinition biomass_clump_r33 = right_front_leg_growth.addOrReplaceChild("biomass_clump_r33", CubeListBuilder.create().texOffs(288, 146).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2808F, 2.2351F, -2.9364F, 1.2969F, -0.2947F, 0.0814F));

		PartDefinition biomass_clump_r34 = right_front_leg_growth.addOrReplaceChild("biomass_clump_r34", CubeListBuilder.create().texOffs(72, 288).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1098F, -2.3711F, 2.7925F, -0.6198F, -0.447F, -0.6462F));

		PartDefinition biomass_clump_r35 = right_front_leg_growth.addOrReplaceChild("biomass_clump_r35", CubeListBuilder.create().texOffs(236, 270).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1237F, 2.6168F, 2.191F, 0.6981F, 0.6109F, 0.0F));

		PartDefinition left_front_leg_growth = front_leg_growths.addOrReplaceChild("left_front_leg_growth", CubeListBuilder.create(), PartPose.offset(20.0F, -1.5F, 2.0F));

		PartDefinition biomass_clump_r36 = left_front_leg_growth.addOrReplaceChild("biomass_clump_r36", CubeListBuilder.create().texOffs(186, 273).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0473F, -2.4808F, -2.0472F, -0.1526F, 0.3363F, 0.3321F));

		PartDefinition biomass_clump_r37 = left_front_leg_growth.addOrReplaceChild("biomass_clump_r37", CubeListBuilder.create().texOffs(288, 258).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2808F, 2.2351F, -2.9364F, 1.2343F, -0.6699F, 0.2139F));

		PartDefinition biomass_clump_r38 = left_front_leg_growth.addOrReplaceChild("biomass_clump_r38", CubeListBuilder.create().texOffs(288, 248).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1098F, -2.3711F, 2.7925F, -1.184F, -0.9696F, 0.1666F));

		PartDefinition biomass_clump_r39 = left_front_leg_growth.addOrReplaceChild("biomass_clump_r39", CubeListBuilder.create().texOffs(0, 272).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1237F, 2.6168F, 2.191F, 0.521F, 0.7619F, -0.2776F));

		PartDefinition belly_maw = main_body.addOrReplaceChild("belly_maw", CubeListBuilder.create(), PartPose.offset(0.0757F, -0.0454F, -0.155F));

		PartDefinition maw = belly_maw.addOrReplaceChild("maw", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition maw_outline = maw.addOrReplaceChild("maw_outline", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition biomass_large_r5 = maw_outline.addOrReplaceChild("biomass_large_r5", CubeListBuilder.create().texOffs(170, 202).addBox(-4.0F, -3.0F, -6.0F, 8.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.5814F, 12.8193F, -14.9926F, -0.21F, -0.2461F, -0.0919F));

		PartDefinition biomass_large_r6 = maw_outline.addOrReplaceChild("biomass_large_r6", CubeListBuilder.create().texOffs(170, 49).addBox(-3.5F, -3.5F, -9.5F, 7.0F, 7.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.2017F, 13.0116F, -3.0239F, 0.0716F, 0.1655F, -0.1759F));

		PartDefinition biomass_large_r7 = maw_outline.addOrReplaceChild("biomass_large_r7", CubeListBuilder.create().texOffs(80, 203).addBox(-3.0F, -3.0F, -6.5F, 6.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0964F, 11.2587F, 5.6874F, 0.2357F, 1.0476F, -0.0063F));

		PartDefinition biomass_large_r8 = maw_outline.addOrReplaceChild("biomass_large_r8", CubeListBuilder.create().texOffs(86, 183).addBox(-3.0F, -2.5F, -7.5F, 6.0F, 5.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.1744F, 10.1934F, 4.2682F, -0.0471F, -0.3902F, 0.0872F));

		PartDefinition biomass_large_r9 = maw_outline.addOrReplaceChild("biomass_large_r9", CubeListBuilder.create().texOffs(266, 26).addBox(-2.0F, -2.0F, -5.0F, 4.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.7643F, 10.5609F, -15.9804F, -1.0178F, 0.5132F, -1.1685F));

		PartDefinition biomass_large_r10 = maw_outline.addOrReplaceChild("biomass_large_r10", CubeListBuilder.create().texOffs(262, 236).addBox(-3.0F, -2.0F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.6053F, 9.8592F, -13.7713F, -0.5869F, -0.1381F, -0.0961F));

		PartDefinition biomass_large_r11 = maw_outline.addOrReplaceChild("biomass_large_r11", CubeListBuilder.create().texOffs(38, 197).addBox(-3.5F, -2.5F, -7.0F, 7.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.9134F, 12.2982F, -5.1034F, -0.0438F, -0.0872F, 0.1347F));

		PartDefinition maw_innards = maw.addOrReplaceChild("maw_innards", CubeListBuilder.create(), PartPose.offset(0.571F, 12.9209F, -6.2234F));

		PartDefinition teeth_r3 = maw_innards.addOrReplaceChild("teeth_r3", CubeListBuilder.create().texOffs(82, 143).addBox(-9.5F, 2.5F, -13.0F, 17.0F, 0.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3424F, -2.8227F, 1.12F, -0.0113F, -0.0969F, -0.2157F));

		PartDefinition teeth_r4 = maw_innards.addOrReplaceChild("teeth_r4", CubeListBuilder.create().texOffs(0, 143).addBox(-9.5F, 2.5F, -13.0F, 17.0F, 0.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3424F, -2.4227F, 1.12F, -0.0113F, -0.0969F, -0.2157F));

		PartDefinition biomass_layer_r2 = maw_innards.addOrReplaceChild("biomass_layer_r2", CubeListBuilder.create().texOffs(72, 119).addBox(-9.5F, 2.5F, -13.0F, 17.0F, 0.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3424F, -2.6227F, 1.12F, -0.0113F, -0.0969F, -0.2157F));

		PartDefinition maw_ribs = belly_maw.addOrReplaceChild("maw_ribs", CubeListBuilder.create(), PartPose.offset(0.6712F, 14.0028F, -5.951F));

		PartDefinition right_maw_ribs = maw_ribs.addOrReplaceChild("right_maw_ribs", CubeListBuilder.create(), PartPose.offset(-6.4333F, 0.85F, -0.4F));

		PartDefinition rib_1 = right_maw_ribs.addOrReplaceChild("rib_1", CubeListBuilder.create().texOffs(302, 170).addBox(-1.5F, -0.5F, 0.0F, 5.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2667F, -0.4F, -10.0F, -0.1731F, 0.0227F, 0.478F));

		PartDefinition rib_2 = right_maw_ribs.addOrReplaceChild("rib_2", CubeListBuilder.create().texOffs(278, 248).addBox(-1.5F, -0.5F, 0.0F, 5.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2667F, 0.2F, -6.0F, 0.0F, 0.0F, 0.1745F));

		PartDefinition rib_3 = right_maw_ribs.addOrReplaceChild("rib_3", CubeListBuilder.create().texOffs(92, 301).addBox(-1.5F, -0.5F, 0.0F, 5.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5333F, 0.6F, -1.3F, 0.0F, 0.0F, -0.1309F));

		PartDefinition rib_4 = right_maw_ribs.addOrReplaceChild("rib_4", CubeListBuilder.create().texOffs(102, 301).addBox(-1.5F, -0.5F, 0.0F, 5.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1333F, 0.0F, 2.0F, 0.0F, 0.0F, 0.1745F));

		PartDefinition rib_5 = right_maw_ribs.addOrReplaceChild("rib_5", CubeListBuilder.create().texOffs(186, 301).addBox(-1.5F, -0.5F, 0.0F, 5.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1333F, 0.0F, 5.3F, 0.0F, 0.0F, -0.1745F));

		PartDefinition rib_6 = right_maw_ribs.addOrReplaceChild("rib_6", CubeListBuilder.create().texOffs(112, 302).addBox(-1.5F, -0.5F, 0.0F, 5.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2667F, -0.4F, 10.0F, 0.2618F, 0.0F, -0.48F));

		PartDefinition left_maw_ribs = maw_ribs.addOrReplaceChild("left_maw_ribs", CubeListBuilder.create(), PartPose.offset(6.4333F, -0.85F, 0.4F));

		PartDefinition rib_7 = left_maw_ribs.addOrReplaceChild("rib_7", CubeListBuilder.create().texOffs(302, 178).addBox(-3.5F, -0.5F, 0.0F, 5.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4F, -0.7F, -7.8F, -0.1739F, -0.0151F, -0.3914F));

		PartDefinition rib_8 = left_maw_ribs.addOrReplaceChild("rib_8", CubeListBuilder.create().texOffs(234, 302).addBox(-3.5F, -0.5F, 0.0F, 5.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4F, 0.3F, -3.8F, 0.0F, 0.0F, 0.0873F));

		PartDefinition rib_9 = left_maw_ribs.addOrReplaceChild("rib_9", CubeListBuilder.create().texOffs(244, 302).addBox(-3.5F, -0.5F, 0.0F, 5.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4F, 0.6F, 0.2F, 0.0F, 0.0F, 0.4363F));

		PartDefinition rib_10 = left_maw_ribs.addOrReplaceChild("rib_10", CubeListBuilder.create().texOffs(254, 302).addBox(-3.5F, -0.5F, 0.0F, 5.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4F, 0.9F, 4.2F, 0.0F, 0.0F, -0.0436F));

		PartDefinition rib_11 = left_maw_ribs.addOrReplaceChild("rib_11", CubeListBuilder.create().texOffs(264, 302).addBox(-3.5F, -0.5F, 0.0F, 5.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6F, -1.1F, 7.2F, 0.1992F, -0.15F, 0.3502F));

		PartDefinition maw_saliva = belly_maw.addOrReplaceChild("maw_saliva", CubeListBuilder.create(), PartPose.offset(-0.1F, 11.3F, -6.2F));

		PartDefinition saliva_1 = maw_saliva.addOrReplaceChild("saliva_1", CubeListBuilder.create().texOffs(294, 297).addBox(-2.5F, -0.5F, 0.0F, 5.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6F, -0.8F, 5.2F, 0.0F, 0.1745F, 0.0F));

		PartDefinition saliva_2 = maw_saliva.addOrReplaceChild("saliva_2", CubeListBuilder.create().texOffs(0, 298).addBox(-2.5F, -0.5F, 0.0F, 5.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.4F, 1.2F, 3.2F, 0.0F, -0.5236F, 0.0F));

		PartDefinition saliva_3 = maw_saliva.addOrReplaceChild("saliva_3", CubeListBuilder.create().texOffs(298, 0).addBox(-2.5F, -0.5F, 0.0F, 5.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(1.6F, 0.2F, -5.8F));

		PartDefinition saliva_4 = maw_saliva.addOrReplaceChild("saliva_4", CubeListBuilder.create().texOffs(10, 298).addBox(-2.5F, -0.5F, 0.0F, 5.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4F, 1.2F, -10.8F, 0.0F, -0.3491F, 0.0F));

		PartDefinition saliva_5 = maw_saliva.addOrReplaceChild("saliva_5", CubeListBuilder.create().texOffs(298, 10).addBox(-2.5F, -0.5F, 0.0F, 5.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, -1.8F, 8.2F, 0.0F, -0.1309F, 0.0F));

		PartDefinition middle_body = main_body.addOrReplaceChild("middle_body", CubeListBuilder.create(), PartPose.offset(-0.0757F, 0.0454F, 0.155F));

		PartDefinition biomass_large_r12 = middle_body.addOrReplaceChild("biomass_large_r12", CubeListBuilder.create().texOffs(164, 86).addBox(-8.5F, -7.0F, -9.0F, 17.0F, 14.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.4341F, 1.0987F, 7.1718F, -0.1204F, 0.0451F, 0.2635F));

		PartDefinition biomass_large_r13 = middle_body.addOrReplaceChild("biomass_large_r13", CubeListBuilder.create().texOffs(0, 87).addBox(-7.0F, -6.0F, -11.0F, 14.0F, 14.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3674F, -5.2489F, 9.1796F, -0.0542F, 0.0082F, -0.5202F));

		PartDefinition biomass_large_r14 = middle_body.addOrReplaceChild("biomass_large_r14", CubeListBuilder.create().texOffs(86, 86).addBox(-10.0F, -7.0F, -9.5F, 20.0F, 14.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0667F, 4.2503F, 7.6485F, -0.0481F, 0.0262F, -0.1715F));

		PartDefinition middle_body_deco = middle_body.addOrReplaceChild("middle_body_deco", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition middle_body_biomass_clumps = middle_body_deco.addOrReplaceChild("middle_body_biomass_clumps", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition biomass_clump_r40 = middle_body_biomass_clumps.addOrReplaceChild("biomass_clump_r40", CubeListBuilder.create().texOffs(258, 134).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.7929F, 7.6621F, 0.3413F, 0.833F, 1.2063F, 1.5043F));

		PartDefinition biomass_clump_r41 = middle_body_biomass_clumps.addOrReplaceChild("biomass_clump_r41", CubeListBuilder.create().texOffs(258, 42).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.4929F, 4.6621F, 15.0413F, -0.2309F, -0.0288F, -0.3685F));

		PartDefinition biomass_clump_r42 = middle_body_biomass_clumps.addOrReplaceChild("biomass_clump_r42", CubeListBuilder.create().texOffs(260, 282).addBox(-3.5F, -3.5F, -2.5F, 7.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.2071F, 7.6621F, 10.3413F, -0.309F, 0.046F, 0.2018F));

		PartDefinition biomass_clump_r43 = middle_body_biomass_clumps.addOrReplaceChild("biomass_clump_r43", CubeListBuilder.create().texOffs(64, 253).addBox(-3.5F, -4.5F, -3.5F, 7.0F, 9.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.229F, -1.5872F, 5.2042F, -0.1375F, -0.0295F, 0.2886F));

		PartDefinition biomass_clump_r44 = middle_body_biomass_clumps.addOrReplaceChild("biomass_clump_r44", CubeListBuilder.create().texOffs(258, 160).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.5071F, -6.5379F, 11.3413F, -0.0036F, 0.046F, 0.2018F));

		PartDefinition biomass_clump_r45 = middle_body_biomass_clumps.addOrReplaceChild("biomass_clump_r45", CubeListBuilder.create().texOffs(32, 216).addBox(-4.5F, -4.5F, -4.5F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.9652F, -7.6652F, 4.5393F, 0.1648F, -0.1731F, -0.0865F));

		PartDefinition middle_body_calcified_fragments = middle_body_deco.addOrReplaceChild("middle_body_calcified_fragments", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition calcified_fragment_r14 = middle_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r14", CubeListBuilder.create().texOffs(262, 114).addBox(-3.5F, -2.0F, -3.5F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.0349F, 12.0348F, 13.2393F, -0.2192F, 0.0094F, -0.218F));

		PartDefinition calcified_fragment_r15 = middle_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r15", CubeListBuilder.create().texOffs(260, 257).addBox(-3.5F, -2.0F, -3.5F, 5.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.5348F, -9.1652F, 8.5393F, -0.2182F, -0.2618F, -0.3491F));

		PartDefinition calcified_fragment_r16 = middle_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r16", CubeListBuilder.create().texOffs(158, 257).addBox(-3.5F, -2.0F, -4.5F, 6.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.2348F, -0.9652F, 2.0393F, 0.1734F, 0.0656F, -0.1214F));

		PartDefinition calcified_fragment_r17 = middle_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r17", CubeListBuilder.create().texOffs(168, 244).addBox(-3.5F, -1.0F, -5.5F, 7.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0349F, -1.9652F, 13.5393F, -0.1309F, 0.1745F, -0.3054F));

		PartDefinition calcified_fragment_r18 = middle_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r18", CubeListBuilder.create().texOffs(234, 82).addBox(-3.5F, -2.0F, -5.5F, 6.0F, 6.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9651F, -11.9652F, 4.5393F, 0.1691F, -0.3067F, 0.0159F));

		PartDefinition calcified_fragment_r19 = middle_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r19", CubeListBuilder.create().texOffs(92, 265).addBox(-3.5F, -2.0F, -4.5F, 7.0F, 4.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9651F, -10.9652F, 9.5393F, 0.0F, 0.2182F, 0.1745F));

		PartDefinition calcified_fragment_r20 = middle_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r20", CubeListBuilder.create().texOffs(32, 250).addBox(-3.5F, -2.0F, -4.5F, 7.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.9651F, -4.9652F, 8.5393F, -0.1752F, 0.0859F, 0.2902F));

		PartDefinition middle_body_spine = middle_body_deco.addOrReplaceChild("middle_body_spine", CubeListBuilder.create(), PartPose.offset(0.0707F, -12.3791F, 11.3683F));

		PartDefinition bone_spikes_r2 = middle_body_spine.addOrReplaceChild("bone_spikes_r2", CubeListBuilder.create().texOffs(176, 175).addBox(0.0F, -3.5F, -10.0F, 0.0F, 7.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.142F, -3.9406F, 0.8872F, -0.2356F, 0.0F, -0.0417F));

		PartDefinition spine_ridge_r8 = middle_body_spine.addOrReplaceChild("spine_ridge_r8", CubeListBuilder.create().texOffs(300, 268).addBox(-2.5F, -3.0F, -0.5F, 5.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0128F, 1.1688F, 7.458F, 0.1133F, -0.0479F, -0.0312F));

		PartDefinition spine_ridge_r9 = middle_body_spine.addOrReplaceChild("spine_ridge_r9", CubeListBuilder.create().texOffs(174, 299).addBox(-2.5F, -3.0F, -0.5F, 5.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0128F, 0.8688F, 4.458F, -0.235F, -0.0157F, -0.0838F));

		PartDefinition spine_ridge_r10 = middle_body_spine.addOrReplaceChild("spine_ridge_r10", CubeListBuilder.create().texOffs(162, 299).addBox(-2.5F, -3.0F, -0.5F, 5.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0128F, 0.5688F, 1.458F, -0.2351F, 0.0268F, -0.094F));

		PartDefinition spine_ridge_r11 = middle_body_spine.addOrReplaceChild("spine_ridge_r11", CubeListBuilder.create().texOffs(150, 299).addBox(-2.5F, -3.0F, -0.5F, 5.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0128F, 0.2688F, -1.542F, 0.07F, -0.0055F, -0.0414F));

		PartDefinition spine_ridge_r12 = middle_body_spine.addOrReplaceChild("spine_ridge_r12", CubeListBuilder.create().texOffs(80, 298).addBox(-2.5F, -3.0F, -0.5F, 5.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0128F, -0.0312F, -4.542F, -0.2357F, -0.0479F, -0.0312F));

		PartDefinition spine_ridge_r13 = middle_body_spine.addOrReplaceChild("spine_ridge_r13", CubeListBuilder.create().texOffs(68, 298).addBox(-2.5F, -3.0F, -0.5F, 5.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0128F, -0.3312F, -7.542F, -0.2355F, 0.0047F, 0.0011F));

		PartDefinition spine_r3 = middle_body_spine.addOrReplaceChild("spine_r3", CubeListBuilder.create().texOffs(128, 175).addBox(-2.0F, -2.5F, -10.0F, 4.0F, 5.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0655F, 0.6278F, -0.1353F, -0.1047F, 0.0F, -0.0417F));

		PartDefinition middle_body_hanging_veins = middle_body_deco.addOrReplaceChild("middle_body_hanging_veins", CubeListBuilder.create(), PartPose.offset(0.0F, 10.0F, 0.0F));

		PartDefinition hanging_vein_6 = middle_body_hanging_veins.addOrReplaceChild("hanging_vein_6", CubeListBuilder.create().texOffs(54, 293).addBox(-3.5F, -0.5F, 0.0F, 7.0F, 11.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.0348F, 1.3348F, 11.0393F));

		PartDefinition hanging_vein_7 = middle_body_hanging_veins.addOrReplaceChild("hanging_vein_7", CubeListBuilder.create().texOffs(294, 70).addBox(-3.5F, -0.5F, 0.0F, 7.0F, 11.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(4.9652F, -1.6652F, 14.0393F));

		PartDefinition middle_body_foliage = middle_body_deco.addOrReplaceChild("middle_body_foliage", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition fungal_petal_r9 = middle_body_foliage.addOrReplaceChild("fungal_petal_r9", CubeListBuilder.create().texOffs(-10, 309).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.5348F, 5.8348F, 14.0393F, -2.8252F, 0.5034F, 2.8435F));

		PartDefinition fungal_petal_r10 = middle_body_foliage.addOrReplaceChild("fungal_petal_r10", CubeListBuilder.create().texOffs(-10, 309).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.5349F, -5.1652F, 9.0393F, 0.0F, 0.6109F, -0.6109F));

		PartDefinition fungal_petal_r11 = middle_body_foliage.addOrReplaceChild("fungal_petal_r11", CubeListBuilder.create().texOffs(-10, 309).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.5349F, 0.8348F, 16.0393F, -0.2313F, -0.7957F, -0.2315F));

		PartDefinition fungal_petal_r12 = middle_body_foliage.addOrReplaceChild("fungal_petal_r12", CubeListBuilder.create().texOffs(-10, 309).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5349F, -9.1652F, 1.0393F, 0.2777F, -1.0746F, -0.2893F));

		PartDefinition fungal_petal_r13 = middle_body_foliage.addOrReplaceChild("fungal_petal_r13", CubeListBuilder.create().texOffs(-10, 309).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.4651F, 1.8348F, 15.0393F, -0.6323F, 0.7033F, -0.1976F));

		PartDefinition fungal_petal_r14 = middle_body_foliage.addOrReplaceChild("fungal_petal_r14", CubeListBuilder.create().texOffs(-10, 309).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4652F, -9.1652F, 18.0393F, -0.9063F, -1.2923F, 1.0617F));

		PartDefinition fungal_petal_r15 = middle_body_foliage.addOrReplaceChild("fungal_petal_r15", CubeListBuilder.create().texOffs(-10, 309).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.4651F, -8.1652F, 1.0393F, 0.2233F, -0.2129F, 0.1702F));

		PartDefinition middle_leg_stumps = middle_body.addOrReplaceChild("middle_leg_stumps", CubeListBuilder.create(), PartPose.offset(0.293F, 4.3091F, 9.0228F));

		PartDefinition right_middle_leg_growth = middle_leg_stumps.addOrReplaceChild("right_middle_leg_growth", CubeListBuilder.create(), PartPose.offset(-16.5F, 1.5F, -0.5F));

		PartDefinition biomass_clump_r46 = right_middle_leg_growth.addOrReplaceChild("biomass_clump_r46", CubeListBuilder.create().texOffs(274, 12).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0473F, -2.4808F, -2.0472F, -0.3673F, 0.0251F, -0.7375F));

		PartDefinition biomass_clump_r47 = right_middle_leg_growth.addOrReplaceChild("biomass_clump_r47", CubeListBuilder.create().texOffs(290, 233).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2808F, 2.2351F, -2.9364F, 1.2632F, 0.5457F, -0.1634F));

		PartDefinition biomass_clump_r48 = right_middle_leg_growth.addOrReplaceChild("biomass_clump_r48", CubeListBuilder.create().texOffs(290, 110).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1098F, -2.3711F, 2.7925F, -0.5715F, 0.2518F, -1.1043F));

		PartDefinition biomass_clump_r49 = right_middle_leg_growth.addOrReplaceChild("biomass_clump_r49", CubeListBuilder.create().texOffs(274, 0).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1237F, 2.6168F, 2.191F, 0.9049F, 0.5751F, 0.3336F));

		PartDefinition left_middle_leg_growth = middle_leg_stumps.addOrReplaceChild("left_middle_leg_growth", CubeListBuilder.create(), PartPose.offset(16.5F, -1.5F, 0.5F));

		PartDefinition biomass_clump_r50 = left_middle_leg_growth.addOrReplaceChild("biomass_clump_r50", CubeListBuilder.create().texOffs(78, 276).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0473F, -2.4808F, -2.0472F, -0.2093F, 0.8089F, 0.2303F));

		PartDefinition biomass_clump_r51 = left_middle_leg_growth.addOrReplaceChild("biomass_clump_r51", CubeListBuilder.create().texOffs(286, 126).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2808F, 2.2351F, -2.9364F, 1.2343F, -0.6699F, 0.2139F));

		PartDefinition biomass_clump_r52 = left_middle_leg_growth.addOrReplaceChild("biomass_clump_r52", CubeListBuilder.create().texOffs(292, 98).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1098F, -2.3711F, 2.7925F, -2.1367F, -0.9013F, 1.3063F));

		PartDefinition biomass_clump_r53 = left_middle_leg_growth.addOrReplaceChild("biomass_clump_r53", CubeListBuilder.create().texOffs(24, 276).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1237F, 2.6168F, 2.191F, 0.7199F, -0.0834F, -0.2653F));

		PartDefinition back_body = middle_body.addOrReplaceChild("back_body", CubeListBuilder.create(), PartPose.offset(-0.2307F, 0.5142F, 16.9734F));

		PartDefinition biomass_large_r15 = back_body.addOrReplaceChild("biomass_large_r15", CubeListBuilder.create().texOffs(164, 145).addBox(-5.0F, -5.0F, -10.0F, 10.0F, 10.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7585F, -3.1826F, 7.413F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition biomass_large_r16 = back_body.addOrReplaceChild("biomass_large_r16", CubeListBuilder.create().texOffs(88, 0).addBox(-10.0F, -4.5F, -9.5F, 20.0F, 9.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7585F, 3.1826F, 6.5869F, -0.0457F, 0.0303F, -0.0843F));

		PartDefinition back_body_deco = back_body.addOrReplaceChild("back_body_deco", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition back_body_biomass_clumps = back_body_deco.addOrReplaceChild("back_body_biomass_clumps", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition biomass_clump_r54 = back_body_biomass_clumps.addOrReplaceChild("biomass_clump_r54", CubeListBuilder.create().texOffs(68, 222).addBox(-6.0F, -4.5F, -3.0F, 12.0F, 9.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0577F, 2.4837F, 15.4025F, -0.1745F, 0.0175F, -0.0524F));

		PartDefinition biomass_clump_r55 = back_body_biomass_clumps.addOrReplaceChild("biomass_clump_r55", CubeListBuilder.create().texOffs(270, 212).addBox(-2.5F, -2.5F, -3.0F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.1097F, 0.2271F, 15.4652F, -0.5081F, -0.1821F, -0.6345F));

		PartDefinition biomass_clump_r56 = back_body_biomass_clumps.addOrReplaceChild("biomass_clump_r56", CubeListBuilder.create().texOffs(292, 212).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0292F, -5.9301F, 10.8948F, -0.1579F, -0.6593F, -0.4189F));

		PartDefinition biomass_clump_r57 = back_body_biomass_clumps.addOrReplaceChild("biomass_clump_r57", CubeListBuilder.create().texOffs(266, 88).addBox(-4.5F, -2.5F, -2.5F, 9.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.4019F, 7.5921F, 0.9627F, -0.3106F, -0.4166F, 0.051F));

		PartDefinition biomass_clump_r58 = back_body_biomass_clumps.addOrReplaceChild("biomass_clump_r58", CubeListBuilder.create().texOffs(266, 78).addBox(-4.5F, -2.5F, -2.5F, 9.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0263F, 7.7857F, -0.0272F, -0.2213F, -0.0145F, 0.0758F));

		PartDefinition biomass_clump_r59 = back_body_biomass_clumps.addOrReplaceChild("biomass_clump_r59", CubeListBuilder.create().texOffs(28, 263).addBox(-2.5F, -2.5F, -4.0F, 5.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9861F, -2.039F, 9.407F, -0.2213F, -0.0145F, 0.0758F));

		PartDefinition biomass_clump_r60 = back_body_biomass_clumps.addOrReplaceChild("biomass_clump_r60", CubeListBuilder.create().texOffs(286, 136).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0292F, -6.9301F, 4.8948F, -0.2309F, -0.0288F, -0.3685F));

		PartDefinition biomass_clump_r61 = back_body_biomass_clumps.addOrReplaceChild("biomass_clump_r61", CubeListBuilder.create().texOffs(270, 188).addBox(-2.5F, -2.5F, -3.5F, 5.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.9729F, -0.3065F, 2.8679F, -0.2309F, -0.0288F, -0.3685F));

		PartDefinition back_body_calcified_fragments = back_body_deco.addOrReplaceChild("back_body_calcified_fragments", CubeListBuilder.create().texOffs(252, 175).addBox(-9.3042F, -3.4795F, 5.0659F, 7.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition calcified_fragment_r21 = back_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r21", CubeListBuilder.create().texOffs(140, 28).addBox(-0.5F, -2.0F, -4.5F, 3.0F, 4.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.8042F, 4.5205F, 1.5659F, -0.0873F, 0.0F, -1.7017F));

		PartDefinition calcified_fragment_r22 = back_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r22", CubeListBuilder.create().texOffs(230, 257).addBox(-3.5F, -2.0F, -4.5F, 6.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.5958F, 2.5205F, -1.4341F, -1.5708F, 0.0F, 0.0F));

		PartDefinition calcified_fragment_r23 = back_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r23", CubeListBuilder.create().texOffs(242, 15).addBox(-3.5F, -2.0F, -4.5F, 7.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.1958F, 6.8205F, 12.5659F, -0.0873F, 0.0873F, -0.0873F));

		PartDefinition calcified_fragment_r24 = back_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r24", CubeListBuilder.create().texOffs(96, 252).addBox(-3.5F, -2.0F, -4.5F, 7.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.1958F, -1.4795F, 4.5659F, 0.0447F, -0.218F, -0.0097F));

		PartDefinition back_body_spine = back_body_deco.addOrReplaceChild("back_body_spine", CubeListBuilder.create(), PartPose.offset(0.0566F, -6.9277F, 11.1678F));

		PartDefinition bone_spikes_r3 = back_body_spine.addOrReplaceChild("bone_spikes_r3", CubeListBuilder.create().texOffs(0, 207).addBox(0.0F, -3.5F, -8.0F, 0.0F, 7.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2328F, -5.5734F, 0.4541F, -0.1922F, -0.0695F, -0.0344F));

		PartDefinition spine_ridge_r14 = back_body_spine.addOrReplaceChild("spine_ridge_r14", CubeListBuilder.create().texOffs(284, 297).addBox(-2.0F, -4.5F, -0.5F, 4.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3212F, 1.3342F, 5.8012F, -0.2361F, -0.0734F, -0.0251F));

		PartDefinition spine_ridge_r15 = back_body_spine.addOrReplaceChild("spine_ridge_r15", CubeListBuilder.create().texOffs(140, 294).addBox(-2.0F, -4.5F, -0.5F, 4.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1211F, 1.0341F, 3.1012F, -0.2338F, -0.126F, -0.0575F));

		PartDefinition spine_ridge_r16 = back_body_spine.addOrReplaceChild("spine_ridge_r16", CubeListBuilder.create().texOffs(20, 298).addBox(-2.0F, -4.5F, -0.5F, 4.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0212F, 0.7341F, 0.1012F, -0.2415F, -0.0527F, 0.0599F));

		PartDefinition spine_ridge_r17 = back_body_spine.addOrReplaceChild("spine_ridge_r17", CubeListBuilder.create().texOffs(210, 75).addBox(-2.0F, -4.5F, -0.5F, 4.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2788F, 0.4341F, -2.8988F, -0.061F, -0.0309F, -0.0353F));

		PartDefinition spine_ridge_r18 = back_body_spine.addOrReplaceChild("spine_ridge_r18", CubeListBuilder.create().texOffs(154, 132).addBox(-2.0F, -4.5F, -0.5F, 4.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3788F, 0.1341F, -5.8988F, -0.2328F, -0.0835F, -0.0676F));

		PartDefinition spine_r4 = back_body_spine.addOrReplaceChild("spine_r4", CubeListBuilder.create().texOffs(0, 183).addBox(-1.5F, -4.0F, -8.0F, 3.0F, 8.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0385F, 0.9026F, -0.4598F, -0.1049F, -0.0695F, -0.0344F));

		PartDefinition back_body_hanging_veins = back_body_deco.addOrReplaceChild("back_body_hanging_veins", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition hanging_vein_8 = back_body_hanging_veins.addOrReplaceChild("hanging_vein_8", CubeListBuilder.create().texOffs(294, 81).addBox(-3.5F, -0.5F, 0.0F, 7.0F, 11.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.8042F, 6.8205F, 4.0659F));

		PartDefinition hanging_vein_9 = back_body_hanging_veins.addOrReplaceChild("hanging_vein_9", CubeListBuilder.create().texOffs(126, 294).addBox(-3.5F, -0.5F, 0.0F, 7.0F, 11.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(3.1958F, 4.8205F, 12.0659F));

		PartDefinition back_body_foliage = back_body_deco.addOrReplaceChild("back_body_foliage", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition fungal_petal_r16 = back_body_foliage.addOrReplaceChild("fungal_petal_r16", CubeListBuilder.create().texOffs(-10, 309).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.3042F, 7.3205F, 16.0659F, -0.6162F, -0.9623F, 0.2486F));

		PartDefinition fungal_petal_r17 = back_body_foliage.addOrReplaceChild("fungal_petal_r17", CubeListBuilder.create().texOffs(-10, 309).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3042F, -5.6795F, 17.0659F, -0.203F, -0.6751F, -0.3143F));

		PartDefinition fungal_petal_r18 = back_body_foliage.addOrReplaceChild("fungal_petal_r18", CubeListBuilder.create().texOffs(-10, 309).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.3042F, 0.3205F, 3.0659F, -0.1745F, -0.3491F, -0.1309F));

		PartDefinition fungal_petal_r19 = back_body_foliage.addOrReplaceChild("fungal_petal_r19", CubeListBuilder.create().texOffs(-10, 309).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.6958F, 4.3205F, 1.0659F, 0.3486F, -0.711F, 0.1162F));

		PartDefinition fungal_petal_r20 = back_body_foliage.addOrReplaceChild("fungal_petal_r20", CubeListBuilder.create().texOffs(-10, 309).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.6958F, -4.6795F, 17.0659F, -0.1301F, 0.451F, 0.2668F));

		PartDefinition fungal_petal_r21 = back_body_foliage.addOrReplaceChild("fungal_petal_r21", CubeListBuilder.create().texOffs(-10, 309).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.6958F, -6.6795F, 2.0659F, 0.0F, 0.48F, 0.5672F));

		PartDefinition back_leg_stumps = back_body.addOrReplaceChild("back_leg_stumps", CubeListBuilder.create(), PartPose.offset(0.5236F, 3.2949F, 8.5494F));

		PartDefinition right_back_leg_growth = back_leg_stumps.addOrReplaceChild("right_back_leg_growth", CubeListBuilder.create(), PartPose.offset(-10.5F, 1.0F, 1.0F));

		PartDefinition biomass_clump_r62 = right_back_leg_growth.addOrReplaceChild("biomass_clump_r62", CubeListBuilder.create().texOffs(48, 281).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0473F, -2.4808F, -2.0472F, -0.3103F, -0.3265F, -0.0296F));

		PartDefinition biomass_clump_r63 = right_back_leg_growth.addOrReplaceChild("biomass_clump_r63", CubeListBuilder.create().texOffs(92, 291).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2808F, 2.2351F, -2.9364F, 1.5215F, -0.3967F, -0.5604F));

		PartDefinition biomass_clump_r64 = right_back_leg_growth.addOrReplaceChild("biomass_clump_r64", CubeListBuilder.create().texOffs(286, 50).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1098F, -2.3711F, 2.7925F, -0.6362F, -0.4214F, -0.6073F));

		PartDefinition biomass_clump_r65 = right_back_leg_growth.addOrReplaceChild("biomass_clump_r65", CubeListBuilder.create().texOffs(102, 279).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1237F, 2.6168F, 2.191F, 0.929F, 0.8535F, 0.341F));

		PartDefinition left_back_leg_growth = back_leg_stumps.addOrReplaceChild("left_back_leg_growth", CubeListBuilder.create(), PartPose.offset(10.5F, -1.0F, -1.0F));

		PartDefinition biomass_clump_r66 = left_back_leg_growth.addOrReplaceChild("biomass_clump_r66", CubeListBuilder.create().texOffs(236, 282).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0473F, -2.4808F, -2.0472F, 0.0101F, 0.368F, 0.7963F));

		PartDefinition biomass_clump_r67 = left_back_leg_growth.addOrReplaceChild("biomass_clump_r67", CubeListBuilder.create().texOffs(292, 24).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2808F, 2.2351F, -2.9364F, -0.3145F, -1.2952F, 1.8968F));

		PartDefinition biomass_clump_r68 = left_back_leg_growth.addOrReplaceChild("biomass_clump_r68", CubeListBuilder.create().texOffs(286, 60).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1098F, -2.3711F, 2.7925F, 1.0536F, -1.1246F, -2.1768F));

		PartDefinition biomass_clump_r69 = left_back_leg_growth.addOrReplaceChild("biomass_clump_r69", CubeListBuilder.create().texOffs(126, 282).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1237F, 2.6168F, 2.191F, -0.053F, 0.8913F, -1.0392F));

		return LayerDefinition.create(meshdefinition, 512, 512);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val1 = Mth.cos(ageInTicks/6)/5;
		float val2 = Mth.sin(ageInTicks/6)/7;
		float val3 = Mth.cos(ageInTicks/8)/7;
		float val4 = Mth.sin(ageInTicks/6)/8;

		animateTentacleZ(right_maw_ribs,val4);
		animateTentacleZ(left_maw_ribs,-val4);
		animateTentacleX(right_upper_arm_1,val3);
		animateTentacleY(right_upper_arm_1,-val4);
		animateTentacleX(right_upper_arm_2,val2);
		animateTentacleX(right_upper_arm_3,-val1);
		animateTentacleX(right_upper_hand,val4);

		animateTentacleX(right_upper_finger_1,val4);
		animateTentacleX(right_upper_finger_3,-val2);
		animateTentacleZ(right_upper_finger_2,val3);
		animateTentacleZ(right_upper_finger_4,-val3);

		animateTentacleX(left_upper_arm_1,-val3);
		animateTentacleY(left_upper_arm_2,val4);
		animateTentacleX(left_upper_arm_2,-val2);
		animateTentacleX(left_upper_arm_3,val1);
		animateTentacleX(left_upper_hand,val3);

		animateTentacleX(left_upper_finger_3,val4);
		animateTentacleX(left_upper_finger_2,val3);
		animateTentacleZ(left_upper_finger_1,val3);
		animateTentacleZ(right_upper_finger_4,-val3);

		animateTentacleZ(medium_vigil_eye_1,val3);
		animateTentacleY(medium_vigil_eye_1,val2);

		animateTentacleZ(medium_vigil_eye_2,val1);
		animateTentacleY(medium_vigil_eye_2,val4);

		animateTentacleZ(medium_vigil_eye_3,val2);
		animateTentacleY(medium_vigil_eye_3,val3);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		lvl3_worker_base_body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}