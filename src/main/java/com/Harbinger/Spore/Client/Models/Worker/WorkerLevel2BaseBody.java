package com.Harbinger.Spore.Client.Models.Worker;// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
import com.Harbinger.Spore.Client.Models.TentacledModel;
import com.Harbinger.Spore.Sentities.Fungoid.Worker;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;


public class WorkerLevel2BaseBody<T extends Worker> extends EntityModel<T> implements TentacledModel{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart lvl2_worker_base_body;
	private final ModelPart main_body;
	private final ModelPart upper_body;
	private final ModelPart upper_body_deco;
	private final ModelPart upper_body_biomass_clumps;
	private final ModelPart upper_body_calcified_fragments;
	private final ModelPart upper_body_spine;
	private final ModelPart malformed_skulls;
	private final ModelPart malformed_skull_1;
	private final ModelPart medium_vigil_eye_2;
	private final ModelPart medium_vigil_eye_pupil_2;
	private final ModelPart malformed_skull_2;
	private final ModelPart upper_body_hanging_veins;
	private final ModelPart hanging_vein_1;
	private final ModelPart hanging_vein_2;
	private final ModelPart hanging_vein_3;
	private final ModelPart hanging_vein_4;
	private final ModelPart hanging_vein_5;
	private final ModelPart upper_body_foliage;
	private final ModelPart face_portion;
	private final ModelPart mouth;
	private final ModelPart right_jaw;
	private final ModelPart right_mouth_ribs;
	private final ModelPart rib_1;
	private final ModelPart rib_2;
	private final ModelPart rib_3;
	private final ModelPart left_jaw;
	private final ModelPart left_mouth_ribs;
	private final ModelPart rib_4;
	private final ModelPart rib_5;
	private final ModelPart rib_6;
	private final ModelPart eyes;
	private final ModelPart medium_vigil_eye_1;
	private final ModelPart medium_vigil_eye_pupil_1;
	private final ModelPart small_vigil_eye_1;
	private final ModelPart small_vigil_eye_2;
	private final ModelPart small_vigil_eye_3;
	private final ModelPart small_vigil_eye_4;
	private final ModelPart upper_arms;
	private final ModelPart developing_upper_arm;
	private final ModelPart developing_arm_2;
	private final ModelPart developing_arm_hand;
	private final ModelPart developing_claw_1;
	private final ModelPart developing_claw_2;
	private final ModelPart developing_claw_3;
	private final ModelPart upper_arm_growths;
	private final ModelPart right_upper_arm_growth;
	private final ModelPart left_upper_arm_growth;
	private final ModelPart upper_leg_growths;
	private final ModelPart right_upper_leg_growth;
	private final ModelPart left_upper_leg_growth;
	private final ModelPart lower_body;
	private final ModelPart lower_body_deco;
	private final ModelPart lower_body_biomass_clumps;
	private final ModelPart lower_body_calcified_fragments;
	private final ModelPart lower_body_spine;
	private final ModelPart lower_body_hanging_veins;
	private final ModelPart hanging_vein_6;
	private final ModelPart hanging_vein_7;
	private final ModelPart lower_body_foliage;
	private final ModelPart lower_leg_growths;
	private final ModelPart right_lower_leg_growth;
	private final ModelPart left_lower_leg_growth;

	public WorkerLevel2BaseBody() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.lvl2_worker_base_body = root.getChild("lvl2_worker_base_body");
		this.main_body = this.lvl2_worker_base_body.getChild("main_body");
		this.upper_body = this.main_body.getChild("upper_body");
		this.upper_body_deco = this.upper_body.getChild("upper_body_deco");
		this.upper_body_biomass_clumps = this.upper_body_deco.getChild("upper_body_biomass_clumps");
		this.upper_body_calcified_fragments = this.upper_body_deco.getChild("upper_body_calcified_fragments");
		this.upper_body_spine = this.upper_body_deco.getChild("upper_body_spine");
		this.malformed_skulls = this.upper_body_deco.getChild("malformed_skulls");
		this.malformed_skull_1 = this.malformed_skulls.getChild("malformed_skull_1");
		this.medium_vigil_eye_2 = this.malformed_skull_1.getChild("medium_vigil_eye_2");
		this.medium_vigil_eye_pupil_2 = this.medium_vigil_eye_2.getChild("medium_vigil_eye_pupil_2");
		this.malformed_skull_2 = this.malformed_skulls.getChild("malformed_skull_2");
		this.upper_body_hanging_veins = this.upper_body_deco.getChild("upper_body_hanging_veins");
		this.hanging_vein_1 = this.upper_body_hanging_veins.getChild("hanging_vein_1");
		this.hanging_vein_2 = this.upper_body_hanging_veins.getChild("hanging_vein_2");
		this.hanging_vein_3 = this.upper_body_hanging_veins.getChild("hanging_vein_3");
		this.hanging_vein_4 = this.upper_body_hanging_veins.getChild("hanging_vein_4");
		this.hanging_vein_5 = this.upper_body_hanging_veins.getChild("hanging_vein_5");
		this.upper_body_foliage = this.upper_body_deco.getChild("upper_body_foliage");
		this.face_portion = this.upper_body.getChild("face_portion");
		this.mouth = this.face_portion.getChild("mouth");
		this.right_jaw = this.mouth.getChild("right_jaw");
		this.right_mouth_ribs = this.right_jaw.getChild("right_mouth_ribs");
		this.rib_1 = this.right_mouth_ribs.getChild("rib_1");
		this.rib_2 = this.right_mouth_ribs.getChild("rib_2");
		this.rib_3 = this.right_mouth_ribs.getChild("rib_3");
		this.left_jaw = this.mouth.getChild("left_jaw");
		this.left_mouth_ribs = this.left_jaw.getChild("left_mouth_ribs");
		this.rib_4 = this.left_mouth_ribs.getChild("rib_4");
		this.rib_5 = this.left_mouth_ribs.getChild("rib_5");
		this.rib_6 = this.left_mouth_ribs.getChild("rib_6");
		this.eyes = this.face_portion.getChild("eyes");
		this.medium_vigil_eye_1 = this.eyes.getChild("medium_vigil_eye_1");
		this.medium_vigil_eye_pupil_1 = this.medium_vigil_eye_1.getChild("medium_vigil_eye_pupil_1");
		this.small_vigil_eye_1 = this.eyes.getChild("small_vigil_eye_1");
		this.small_vigil_eye_2 = this.eyes.getChild("small_vigil_eye_2");
		this.small_vigil_eye_3 = this.eyes.getChild("small_vigil_eye_3");
		this.small_vigil_eye_4 = this.eyes.getChild("small_vigil_eye_4");
		this.upper_arms = this.upper_body.getChild("upper_arms");
		this.developing_upper_arm = this.upper_arms.getChild("developing_upper_arm");
		this.developing_arm_2 = this.developing_upper_arm.getChild("developing_arm_2");
		this.developing_arm_hand = this.developing_arm_2.getChild("developing_arm_hand");
		this.developing_claw_1 = this.developing_arm_hand.getChild("developing_claw_1");
		this.developing_claw_2 = this.developing_arm_hand.getChild("developing_claw_2");
		this.developing_claw_3 = this.developing_arm_hand.getChild("developing_claw_3");
		this.upper_arm_growths = this.upper_arms.getChild("upper_arm_growths");
		this.right_upper_arm_growth = this.upper_arm_growths.getChild("right_upper_arm_growth");
		this.left_upper_arm_growth = this.upper_arm_growths.getChild("left_upper_arm_growth");
		this.upper_leg_growths = this.upper_body.getChild("upper_leg_growths");
		this.right_upper_leg_growth = this.upper_leg_growths.getChild("right_upper_leg_growth");
		this.left_upper_leg_growth = this.upper_leg_growths.getChild("left_upper_leg_growth");
		this.lower_body = this.main_body.getChild("lower_body");
		this.lower_body_deco = this.lower_body.getChild("lower_body_deco");
		this.lower_body_biomass_clumps = this.lower_body_deco.getChild("lower_body_biomass_clumps");
		this.lower_body_calcified_fragments = this.lower_body_deco.getChild("lower_body_calcified_fragments");
		this.lower_body_spine = this.lower_body_deco.getChild("lower_body_spine");
		this.lower_body_hanging_veins = this.lower_body_deco.getChild("lower_body_hanging_veins");
		this.hanging_vein_6 = this.lower_body_hanging_veins.getChild("hanging_vein_6");
		this.hanging_vein_7 = this.lower_body_hanging_veins.getChild("hanging_vein_7");
		this.lower_body_foliage = this.lower_body_deco.getChild("lower_body_foliage");
		this.lower_leg_growths = this.lower_body.getChild("lower_leg_growths");
		this.right_lower_leg_growth = this.lower_leg_growths.getChild("right_lower_leg_growth");
		this.left_lower_leg_growth = this.lower_leg_growths.getChild("left_lower_leg_growth");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition lvl2_worker_base_body = partdefinition.addOrReplaceChild("lvl2_worker_base_body", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.0492F, -6.9571F, -1.3287F, -0.6981F, 0.0F, 0.0F));

		PartDefinition main_body = lvl2_worker_base_body.addOrReplaceChild("main_body", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.8727F, 0.0F, 0.0F));

		PartDefinition upper_body = main_body.addOrReplaceChild("upper_body", CubeListBuilder.create(), PartPose.offset(0.0F, 5.0F, 6.0F));

		PartDefinition biomass_large_r1 = upper_body.addOrReplaceChild("biomass_large_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-6.0F, -4.5F, -11.5F, 12.0F, 9.0F, 23.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.8275F, -10.298F, -8.2354F, -0.9134F, 0.408F, 0.5131F));

		PartDefinition biomass_large_r2 = upper_body.addOrReplaceChild("biomass_large_r2", CubeListBuilder.create().texOffs(0, 32).addBox(-6.0F, -4.0F, -11.5F, 12.0F, 8.0F, 23.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6933F, -10.8333F, -9.049F, -0.9862F, -0.2693F, -0.408F));

		PartDefinition biomass_large_r3 = upper_body.addOrReplaceChild("biomass_large_r3", CubeListBuilder.create().texOffs(52, 93).addBox(-8.0F, -4.0F, -6.5F, 16.0F, 8.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.138F, -16.3584F, -9.8271F, -0.9191F, 0.123F, -0.045F));

		PartDefinition biomass_large_r4 = upper_body.addOrReplaceChild("biomass_large_r4", CubeListBuilder.create().texOffs(70, 0).addBox(-7.5F, -5.0F, -9.0F, 15.0F, 10.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2896F, -6.5719F, -3.7921F, -1.0893F, 0.0774F, 0.0404F));

		PartDefinition upper_body_deco = upper_body.addOrReplaceChild("upper_body_deco", CubeListBuilder.create(), PartPose.offset(0.0F, -5.0F, -6.0F));

		PartDefinition upper_body_biomass_clumps = upper_body_deco.addOrReplaceChild("upper_body_biomass_clumps", CubeListBuilder.create(), PartPose.offset(-2.1319F, -4.7859F, 2.5259F));

		PartDefinition biomass_clump_r1 = upper_body_biomass_clumps.addOrReplaceChild("biomass_clump_r1", CubeListBuilder.create().texOffs(124, 137).addBox(-4.5F, -3.5F, -4.0F, 9.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.4324F, -9.5791F, -5.4867F, -0.4702F, -0.1001F, -0.1942F));

		PartDefinition biomass_clump_r2 = upper_body_biomass_clumps.addOrReplaceChild("biomass_clump_r2", CubeListBuilder.create().texOffs(30, 155).addBox(-3.0F, -3.5F, -4.0F, 6.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0406F, -4.5121F, -1.2613F, -1.0857F, -0.3297F, -0.2912F));

		PartDefinition biomass_clump_r3 = upper_body_biomass_clumps.addOrReplaceChild("biomass_clump_r3", CubeListBuilder.create().texOffs(90, 153).addBox(-4.0F, -3.0F, -4.0F, 8.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.4864F, 7.1033F, 6.5093F, -1.0842F, -0.2929F, -0.4236F));

		PartDefinition biomass_clump_r4 = upper_body_biomass_clumps.addOrReplaceChild("biomass_clump_r4", CubeListBuilder.create().texOffs(154, 116).addBox(-4.0F, -3.0F, -3.5F, 8.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.9594F, 6.9879F, 0.2387F, -2.9401F, 0.2515F, 0.7491F));

		PartDefinition upper_body_calcified_fragments = upper_body_deco.addOrReplaceChild("upper_body_calcified_fragments", CubeListBuilder.create(), PartPose.offset(0.082F, -7.4412F, 0.127F));

		PartDefinition calcified_fragment_r1 = upper_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r1", CubeListBuilder.create().texOffs(178, 45).addBox(-3.5F, -3.5F, -3.0F, 7.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.1034F, -8.6986F, -4.3828F, -0.0433F, 0.0057F, 0.1308F));

		PartDefinition calcified_fragment_r2 = upper_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r2", CubeListBuilder.create().texOffs(162, 91).addBox(-2.0F, -2.5F, -4.5F, 4.0F, 5.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.3966F, 6.8014F, -2.8828F, -1.0072F, 0.1905F, -0.1379F));

		PartDefinition calcified_fragment_r3 = upper_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r3", CubeListBuilder.create().texOffs(0, 154).addBox(-3.0F, -3.0F, -4.5F, 6.0F, 6.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.6323F, 5.866F, -0.8477F, 0.04F, -0.2691F, 1.7514F));

		PartDefinition calcified_fragment_r4 = upper_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r4", CubeListBuilder.create().texOffs(58, 155).addBox(-2.5F, -3.0F, -4.5F, 5.0F, 6.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.9515F, -5.5626F, 1.3305F, -1.6218F, 0.0391F, -1.6513F));

		PartDefinition calcified_fragment_r5 = upper_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r5", CubeListBuilder.create().texOffs(156, 152).addBox(-2.5F, -2.0F, -4.5F, 5.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.9038F, 2.7944F, 5.0284F, -0.9767F, 0.4907F, -1.4258F));

		PartDefinition calcified_fragment_r6 = upper_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r6", CubeListBuilder.create().texOffs(158, 129).addBox(-3.0F, -2.0F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5162F, -1.2005F, 1.7544F, -0.9583F, 0.0756F, 0.0437F));

		PartDefinition upper_body_spine = upper_body_deco.addOrReplaceChild("upper_body_spine", CubeListBuilder.create(), PartPose.offset(0.2211F, -9.5163F, 3.5899F));

		PartDefinition bone_spikes_r1 = upper_body_spine.addOrReplaceChild("bone_spikes_r1", CubeListBuilder.create().texOffs(70, 28).addBox(0.0F, -4.0F, -13.0F, 0.0F, 8.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0176F, -2.0004F, 2.3423F, -0.8279F, 0.0729F, 0.0368F));

		PartDefinition spine_ridge_r1 = upper_body_spine.addOrReplaceChild("spine_ridge_r1", CubeListBuilder.create().texOffs(160, 21).addBox(-2.0F, -2.5F, -0.5F, 4.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1877F, 10.0046F, 6.084F, -1.5805F, -0.091F, -0.0518F));

		PartDefinition spine_ridge_r2 = upper_body_spine.addOrReplaceChild("spine_ridge_r2", CubeListBuilder.create().texOffs(80, 206).addBox(-2.5F, -2.0F, -0.5F, 5.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.047F, 3.8393F, 3.437F, -1.2136F, 0.1181F, 0.1276F));

		PartDefinition spine_ridge_r3 = upper_body_spine.addOrReplaceChild("spine_ridge_r3", CubeListBuilder.create().texOffs(0, 206).addBox(-2.5F, -2.0F, -0.5F, 5.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.253F, 0.0393F, 0.537F, -0.8876F, 0.2548F, 0.2382F));

		PartDefinition spine_ridge_r4 = upper_body_spine.addOrReplaceChild("spine_ridge_r4", CubeListBuilder.create().texOffs(204, 53).addBox(-2.5F, -2.0F, -0.5F, 5.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.253F, -2.9607F, -1.663F, -0.6517F, -0.0199F, 0.0205F));

		PartDefinition spine_ridge_r5 = upper_body_spine.addOrReplaceChild("spine_ridge_r5", CubeListBuilder.create().texOffs(128, 176).addBox(-2.5F, -2.0F, -0.5F, 5.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1293F, -5.4653F, -4.3327F, -0.6125F, 0.1024F, 0.0045F));

		PartDefinition spine_ridge_r6 = upper_body_spine.addOrReplaceChild("spine_ridge_r6", CubeListBuilder.create().texOffs(64, 170).addBox(-2.5F, -2.0F, -0.5F, 5.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1707F, -8.4653F, -7.3327F, -1.1408F, 0.0432F, -0.0598F));

		PartDefinition spine_r1 = upper_body_spine.addOrReplaceChild("spine_r1", CubeListBuilder.create().texOffs(178, 58).addBox(-1.5F, -2.0F, -4.5F, 3.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2218F, 10.1841F, 5.6568F, -1.1884F, 0.071F, 0.0133F));

		PartDefinition spine_r2 = upper_body_spine.addOrReplaceChild("spine_r2", CubeListBuilder.create().texOffs(90, 137).addBox(-2.0F, -1.5F, -6.5F, 4.0F, 3.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0333F, 1.2314F, 1.0588F, -0.9082F, 0.1181F, 0.1276F));

		PartDefinition spine_r3 = upper_body_spine.addOrReplaceChild("spine_r3", CubeListBuilder.create().texOffs(24, 186).addBox(-2.0F, -1.5F, -4.0F, 4.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0238F, -6.4068F, -5.7874F, -0.7434F, 0.1024F, 0.0045F));

		PartDefinition malformed_skulls = upper_body_deco.addOrReplaceChild("malformed_skulls", CubeListBuilder.create(), PartPose.offset(8.0492F, -16.0429F, -9.1713F));

		PartDefinition malformed_skull_1 = malformed_skulls.addOrReplaceChild("malformed_skull_1", CubeListBuilder.create().texOffs(0, 138).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, -2.0F, 0.5F, 0.0436F, -0.0019F, 0.0436F));

		PartDefinition overdeveloped_skull_r1 = malformed_skull_1.addOrReplaceChild("overdeveloped_skull_r1", CubeListBuilder.create().texOffs(188, 161).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, -0.5F, 2.5F, -0.0852F, -0.0189F, -0.2174F));

		PartDefinition overdeveloped_skull_r2 = malformed_skull_1.addOrReplaceChild("overdeveloped_skull_r2", CubeListBuilder.create().texOffs(188, 83).addBox(-3.0F, -2.0F, -2.5F, 6.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -3.0F, -2.5F, 0.2182F, 0.0F, 0.1745F));

		PartDefinition medium_vigil_eye_2 = malformed_skull_1.addOrReplaceChild("medium_vigil_eye_2", CubeListBuilder.create().texOffs(152, 181).addBox(-3.0F, -3.0F, -4.375F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0076F, 0.9257F, 1.375F));

		PartDefinition medium_vigil_eye_pupil_2 = medium_vigil_eye_2.addOrReplaceChild("medium_vigil_eye_pupil_2", CubeListBuilder.create().texOffs(140, 176).addBox(-2.0F, -2.0F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.625F));

		PartDefinition malformed_skull_2 = malformed_skulls.addOrReplaceChild("malformed_skull_2", CubeListBuilder.create().texOffs(124, 152).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 2.0F, -0.5F, 0.5952F, -0.2128F, 0.4279F));

		PartDefinition overdeveloped_skull_r3 = malformed_skull_2.addOrReplaceChild("overdeveloped_skull_r3", CubeListBuilder.create().texOffs(0, 198).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -3.0F, 3.0F, -0.4702F, -0.1001F, -0.1942F));

		PartDefinition overdeveloped_skull_r4 = malformed_skull_2.addOrReplaceChild("overdeveloped_skull_r4", CubeListBuilder.create().texOffs(24, 197).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5F, -1.0F, 1.0F, 0.0341F, 0.1264F, 0.264F));

		PartDefinition overdeveloped_skull_r5 = malformed_skull_2.addOrReplaceChild("overdeveloped_skull_r5", CubeListBuilder.create().texOffs(48, 186).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -3.0F, -3.0F, 0.2182F, 0.0F, -0.2182F));

		PartDefinition upper_body_hanging_veins = upper_body_deco.addOrReplaceChild("upper_body_hanging_veins", CubeListBuilder.create(), PartPose.offset(-1.4508F, -3.3629F, -7.0513F));

		PartDefinition hanging_vein_1 = upper_body_hanging_veins.addOrReplaceChild("hanging_vein_1", CubeListBuilder.create().texOffs(124, 203).addBox(-2.5F, -0.5F, 0.0F, 5.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, 9.82F, 5.38F, -0.1745F, 0.0F, 0.0F));

		PartDefinition hanging_vein_2 = upper_body_hanging_veins.addOrReplaceChild("hanging_vein_2", CubeListBuilder.create().texOffs(134, 203).addBox(-2.5F, -0.5F, 0.0F, 5.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.0F, 7.82F, 4.38F, -0.1745F, 0.0F, 0.0F));

		PartDefinition hanging_vein_3 = upper_body_hanging_veins.addOrReplaceChild("hanging_vein_3", CubeListBuilder.create().texOffs(144, 203).addBox(-2.5F, -0.5F, 0.0F, 5.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.0F, -0.18F, -1.12F, -0.1745F, 0.0F, 0.0F));

		PartDefinition hanging_vein_4 = upper_body_hanging_veins.addOrReplaceChild("hanging_vein_4", CubeListBuilder.create().texOffs(154, 203).addBox(-2.5F, -0.5F, 0.0F, 5.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.0F, -7.28F, -5.12F, -0.1745F, 0.0F, 0.0F));

		PartDefinition hanging_vein_5 = upper_body_hanging_veins.addOrReplaceChild("hanging_vein_5", CubeListBuilder.create().texOffs(164, 203).addBox(-2.5F, -0.5F, 0.0F, 5.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -10.18F, -3.52F, -0.1745F, 0.0F, 0.0F));

		PartDefinition upper_body_foliage = upper_body_deco.addOrReplaceChild("upper_body_foliage", CubeListBuilder.create(), PartPose.offset(-1.4546F, -7.8182F, -0.7273F));

		PartDefinition fungal_petal_r1 = upper_body_foliage.addOrReplaceChild("fungal_petal_r1", CubeListBuilder.create().texOffs(32, 178).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.5455F, -7.1818F, -8.2727F, 0.2618F, -0.6981F, 1.309F));

		PartDefinition fungal_petal_r2 = upper_body_foliage.addOrReplaceChild("fungal_petal_r2", CubeListBuilder.create().texOffs(32, 170).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.4546F, -4.1818F, -11.2727F, -0.5817F, -0.6062F, 0.4575F));

		PartDefinition fungal_petal_r3 = upper_body_foliage.addOrReplaceChild("fungal_petal_r3", CubeListBuilder.create().texOffs(170, 29).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5454F, 3.8182F, -12.2727F, 0.6545F, 0.0F, -0.2618F));

		PartDefinition fungal_petal_r4 = upper_body_foliage.addOrReplaceChild("fungal_petal_r4", CubeListBuilder.create().texOffs(0, 178).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4546F, 10.8182F, -6.2727F, 0.829F, 0.3054F, 0.2618F));

		PartDefinition fungal_petal_r5 = upper_body_foliage.addOrReplaceChild("fungal_petal_r5", CubeListBuilder.create().texOffs(170, 21).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.4545F, -5.1818F, -1.2727F, 1.0887F, 0.2129F, 0.6456F));

		PartDefinition fungal_petal_r6 = upper_body_foliage.addOrReplaceChild("fungal_petal_r6", CubeListBuilder.create().texOffs(0, 170).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5454F, -7.1818F, 4.7273F, -0.303F, -0.0393F, 0.1369F));

		PartDefinition fungal_petal_r7 = upper_body_foliage.addOrReplaceChild("fungal_petal_r7", CubeListBuilder.create().texOffs(118, 168).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.4546F, 2.8182F, 7.7273F, -0.2182F, 0.4363F, 0.0F));

		PartDefinition fungal_petal_r8 = upper_body_foliage.addOrReplaceChild("fungal_petal_r8", CubeListBuilder.create().texOffs(86, 167).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5454F, 7.8182F, 12.7273F, 1.029F, -0.6796F, -0.8925F));

		PartDefinition fungal_petal_r9 = upper_body_foliage.addOrReplaceChild("fungal_petal_r9", CubeListBuilder.create().texOffs(156, 165).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.5454F, -6.1818F, 1.7273F, 0.0F, 0.7854F, -0.3927F));

		PartDefinition fungal_petal_r10 = upper_body_foliage.addOrReplaceChild("fungal_petal_r10", CubeListBuilder.create().texOffs(162, 105).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.5455F, -1.1818F, 4.7273F, -0.25F, 0.2505F, -0.5202F));

		PartDefinition fungal_petal_r11 = upper_body_foliage.addOrReplaceChild("fungal_petal_r11", CubeListBuilder.create().texOffs(158, 141).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.4545F, 5.8182F, 7.7273F, -0.4363F, -0.0436F, -0.5236F));

		PartDefinition face_portion = upper_body.addOrReplaceChild("face_portion", CubeListBuilder.create(), PartPose.offset(0.0F, -5.0F, -6.0F));

		PartDefinition mouth = face_portion.addOrReplaceChild("mouth", CubeListBuilder.create(), PartPose.offset(-0.5008F, -4.6696F, -2.5729F));

		PartDefinition saliva_r1 = mouth.addOrReplaceChild("saliva_r1", CubeListBuilder.create().texOffs(0, 63).addBox(-8.0F, 0.0F, -11.5F, 16.0F, 0.0F, 23.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2904F, 4.149F, -5.7782F, -1.7453F, 0.0F, 0.0F));

		PartDefinition right_jaw = mouth.addOrReplaceChild("right_jaw", CubeListBuilder.create(), PartPose.offset(-4.55F, 0.55F, 0.25F));

		PartDefinition teeth_r1 = right_jaw.addOrReplaceChild("teeth_r1", CubeListBuilder.create().texOffs(122, 28).addBox(-1.5F, 0.0F, -10.5F, 3.0F, 0.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2045F, 1.0959F, -2.3762F, -0.8968F, 0.4132F, 0.3412F));

		PartDefinition teeth_r2 = right_jaw.addOrReplaceChild("teeth_r2", CubeListBuilder.create().texOffs(104, 116).addBox(-2.0F, 0.0F, -10.5F, 4.0F, 0.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0254F, 1.9691F, -4.0537F, -1.0397F, 0.505F, 0.17F));

		PartDefinition teeth_r3 = right_jaw.addOrReplaceChild("teeth_r3", CubeListBuilder.create().texOffs(130, 49).addBox(-1.5F, 0.0F, -10.5F, 3.0F, 0.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6396F, 2.5612F, -5.1911F, -0.8934F, 0.6862F, 0.5109F));

		PartDefinition teeth_r4 = right_jaw.addOrReplaceChild("teeth_r4", CubeListBuilder.create().texOffs(110, 93).addBox(-1.5F, 0.0F, -11.5F, 3.0F, 0.0F, 23.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.455F, 3.2086F, -6.4348F, -0.9901F, 0.5704F, 0.3405F));

		PartDefinition biomass_large_r5 = right_jaw.addOrReplaceChild("biomass_large_r5", CubeListBuilder.create().texOffs(78, 62).addBox(-1.5F, -4.0F, -11.5F, 3.0F, 8.0F, 23.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4F, 0.9F, -2.0F, -0.9901F, 0.5704F, 0.3405F));

		PartDefinition right_mouth_ribs = right_jaw.addOrReplaceChild("right_mouth_ribs", CubeListBuilder.create(), PartPose.offset(-4.7333F, 4.1667F, -4.0F));

		PartDefinition rib_1 = right_mouth_ribs.addOrReplaceChild("rib_1", CubeListBuilder.create().texOffs(178, 83).addBox(-1.5F, -0.5F, 0.0F, 5.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2333F, -5.6667F, -3.0F, -0.6677F, 0.2217F, 0.2719F));

		PartDefinition rib_2 = right_mouth_ribs.addOrReplaceChild("rib_2", CubeListBuilder.create().texOffs(204, 45).addBox(-1.5F, -0.5F, 0.0F, 5.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0333F, 0.3333F, 0.0F, -0.6537F, 0.4718F, 0.5355F));

		PartDefinition rib_3 = right_mouth_ribs.addOrReplaceChild("rib_3", CubeListBuilder.create().texOffs(16, 205).addBox(-1.5F, -0.5F, 0.0F, 5.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2667F, 5.3333F, 3.0F, -0.6677F, 0.2217F, 0.2719F));

		PartDefinition left_jaw = mouth.addOrReplaceChild("left_jaw", CubeListBuilder.create(), PartPose.offset(4.55F, -0.55F, -0.25F));

		PartDefinition teeth_r5 = left_jaw.addOrReplaceChild("teeth_r5", CubeListBuilder.create().texOffs(130, 70).addBox(-1.5F, 0.0F, -10.5F, 3.0F, 0.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9683F, 2.568F, -2.6832F, -0.9593F, -0.3401F, -0.29F));

		PartDefinition teeth_r6 = left_jaw.addOrReplaceChild("teeth_r6", CubeListBuilder.create().texOffs(0, 117).addBox(-2.0F, 0.0F, -10.5F, 4.0F, 0.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1254F, 3.0691F, -3.5537F, -0.937F, -0.7992F, -0.4088F));

		PartDefinition teeth_r7 = left_jaw.addOrReplaceChild("teeth_r7", CubeListBuilder.create().texOffs(136, 0).addBox(-1.5F, 0.0F, -10.5F, 3.0F, 0.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7957F, 3.6854F, -4.7837F, -1.0692F, -0.3626F, -0.2515F));

		PartDefinition teeth_r8 = left_jaw.addOrReplaceChild("teeth_r8", CubeListBuilder.create().texOffs(52, 114).addBox(-1.5F, 0.0F, -11.5F, 3.0F, 0.0F, 23.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.555F, 4.3086F, -5.9348F, -0.9901F, -0.5704F, -0.3405F));

		PartDefinition biomass_large_r6 = left_jaw.addOrReplaceChild("biomass_large_r6", CubeListBuilder.create().texOffs(0, 86).addBox(-1.5F, -4.0F, -11.5F, 3.0F, 8.0F, 23.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 2.0F, -1.5F, -0.9901F, -0.5704F, -0.3405F));

		PartDefinition left_mouth_ribs = left_jaw.addOrReplaceChild("left_mouth_ribs", CubeListBuilder.create(), PartPose.offset(4.3333F, 4.2667F, -4.7333F));

		PartDefinition rib_4 = left_mouth_ribs.addOrReplaceChild("rib_4", CubeListBuilder.create().texOffs(26, 205).addBox(-3.5F, -0.5F, 0.0F, 5.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5667F, -6.6667F, -3.2667F, -0.6677F, -0.2217F, -0.2719F));

		PartDefinition rib_5 = left_mouth_ribs.addOrReplaceChild("rib_5", CubeListBuilder.create().texOffs(36, 205).addBox(-3.5F, -0.5F, 0.0F, 5.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0333F, 0.3333F, 0.1333F, -0.6537F, -0.4718F, -0.5355F));

		PartDefinition rib_6 = left_mouth_ribs.addOrReplaceChild("rib_6", CubeListBuilder.create().texOffs(46, 205).addBox(-3.5F, -0.5F, 0.0F, 5.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5333F, 6.3333F, 3.1333F, -0.6677F, -0.2217F, -0.2719F));

		PartDefinition eyes = face_portion.addOrReplaceChild("eyes", CubeListBuilder.create(), PartPose.offset(2.3314F, -4.4034F, -8.7193F));

		PartDefinition medium_vigil_eye_1 = eyes.addOrReplaceChild("medium_vigil_eye_1", CubeListBuilder.create().texOffs(128, 181).addBox(-3.0F, -3.0F, -4.375F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.8745F, -4.6138F, -0.877F, 0.3463F, -0.122F, -0.2896F));

		PartDefinition medium_vigil_eye_pupil_1 = medium_vigil_eye_1.addOrReplaceChild("medium_vigil_eye_pupil_1", CubeListBuilder.create().texOffs(76, 170).addBox(-2.0F, -2.0F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.625F));

		PartDefinition small_vigil_eye_1 = eyes.addOrReplaceChild("small_vigil_eye_1", CubeListBuilder.create().texOffs(56, 205).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.8314F, 1.9034F, 1.2193F, 0.5831F, 0.2201F, 0.143F));

		PartDefinition small_vigil_eye_2 = eyes.addOrReplaceChild("small_vigil_eye_2", CubeListBuilder.create().texOffs(52, 86).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.9686F, -3.0966F, -3.7807F, 0.4013F, -0.2013F, -0.0846F));

		PartDefinition small_vigil_eye_3 = eyes.addOrReplaceChild("small_vigil_eye_3", CubeListBuilder.create().texOffs(64, 86).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.3686F, 0.9034F, 0.2193F, 0.1444F, 0.2873F, 0.1033F));

		PartDefinition small_vigil_eye_4 = eyes.addOrReplaceChild("small_vigil_eye_4", CubeListBuilder.create().texOffs(68, 205).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.3686F, 4.9034F, 2.2193F, 0.4394F, -0.0916F, -0.0013F));

		PartDefinition upper_arms = upper_body.addOrReplaceChild("upper_arms", CubeListBuilder.create(), PartPose.offset(-3.2221F, -8.1381F, -9.7352F));

		PartDefinition developing_upper_arm = upper_arms.addOrReplaceChild("developing_upper_arm", CubeListBuilder.create().texOffs(112, 184).addBox(-2.0F, -13.5F, -2.0F, 4.0F, 15.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.4713F, -7.1952F, 1.1861F, -0.0109F, -0.1132F, -0.4138F));

		PartDefinition developing_arm_2 = developing_upper_arm.addOrReplaceChild("developing_arm_2", CubeListBuilder.create().texOffs(32, 138).addBox(-2.0F, -13.0F, -1.5F, 4.0F, 14.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -12.5F, 0.1F, 0.2577F, 0.0058F, -1.0049F));

		PartDefinition expanded_flesh_r1 = developing_arm_2.addOrReplaceChild("expanded_flesh_r1", CubeListBuilder.create().texOffs(16, 213).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, -12.5F, -1.2F, 0.3429F, 0.1974F, -0.4456F));

		PartDefinition expanded_flesh_r2 = developing_arm_2.addOrReplaceChild("expanded_flesh_r2", CubeListBuilder.create().texOffs(0, 211).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, 1.5F, 0.0F, -0.6981F, 0.2618F));

		PartDefinition developing_arm_hand = developing_arm_2.addOrReplaceChild("developing_arm_hand", CubeListBuilder.create().texOffs(98, 196).addBox(-1.5F, -6.0F, -2.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -12.5F, 0.0F, 0.0F, 0.0F, -0.8727F));

		PartDefinition developing_claw_1 = developing_arm_hand.addOrReplaceChild("developing_claw_1", CubeListBuilder.create().texOffs(202, 58).addBox(-2.0F, -7.5F, 0.0F, 6.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -4.5F, 1.0F, 0.0F, 0.0F, 0.5672F));

		PartDefinition developing_claw_2 = developing_arm_hand.addOrReplaceChild("developing_claw_2", CubeListBuilder.create().texOffs(202, 67).addBox(-2.0F, -7.5F, 0.0F, 6.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -4.5F, -1.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition developing_claw_3 = developing_arm_hand.addOrReplaceChild("developing_claw_3", CubeListBuilder.create().texOffs(112, 203).addBox(-2.0F, -7.5F, 0.0F, 6.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -4.5F, 0.0F, 3.1416F, 0.0F, 2.8362F));

		PartDefinition upper_arm_growths = upper_arms.addOrReplaceChild("upper_arm_growths", CubeListBuilder.create(), PartPose.offset(3.4713F, 7.1952F, -1.1861F));

		PartDefinition right_upper_arm_growth = upper_arm_growths.addOrReplaceChild("right_upper_arm_growth", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.5F, -1.1F, -0.5F, 0.8017F, 0.3991F, 0.2232F));

		PartDefinition biomass_clump_r5 = right_upper_arm_growth.addOrReplaceChild("biomass_clump_r5", CubeListBuilder.create().texOffs(202, 21).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, -1.0F, 0.75F, -0.3006F, 0.2157F, -0.1984F));

		PartDefinition biomass_clump_r6 = right_upper_arm_growth.addOrReplaceChild("biomass_clump_r6", CubeListBuilder.create().texOffs(136, 21).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 1.5F, -0.75F, 1.2969F, -0.2947F, 0.0814F));

		PartDefinition biomass_clump_r7 = right_upper_arm_growth.addOrReplaceChild("biomass_clump_r7", CubeListBuilder.create().texOffs(148, 21).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -1.5F, 0.25F, 0.1298F, -0.0832F, -0.1919F));

		PartDefinition biomass_clump_r8 = right_upper_arm_growth.addOrReplaceChild("biomass_clump_r8", CubeListBuilder.create().texOffs(200, 181).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 1.0F, -0.25F, 0.6981F, 0.6109F, 0.0F));

		PartDefinition left_upper_arm_growth = upper_arm_growths.addOrReplaceChild("left_upper_arm_growth", CubeListBuilder.create(), PartPose.offsetAndRotation(11.5F, 1.1F, 0.5F, 0.9289F, -0.5989F, -0.0683F));

		PartDefinition biomass_clump_r9 = left_upper_arm_growth.addOrReplaceChild("biomass_clump_r9", CubeListBuilder.create().texOffs(202, 37).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, -1.0F, 0.75F, -0.3006F, 0.2157F, -0.1984F));

		PartDefinition biomass_clump_r10 = left_upper_arm_growth.addOrReplaceChild("biomass_clump_r10", CubeListBuilder.create().texOffs(194, 203).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 1.5F, -0.75F, 1.2969F, -0.2947F, 0.0814F));

		PartDefinition biomass_clump_r11 = left_upper_arm_growth.addOrReplaceChild("biomass_clump_r11", CubeListBuilder.create().texOffs(202, 76).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -1.5F, 0.25F, 0.1298F, -0.0832F, -0.1919F));

		PartDefinition biomass_clump_r12 = left_upper_arm_growth.addOrReplaceChild("biomass_clump_r12", CubeListBuilder.create().texOffs(202, 29).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 1.0F, -0.25F, 0.6981F, 0.6109F, 0.0F));

		PartDefinition upper_leg_growths = upper_body.addOrReplaceChild("upper_leg_growths", CubeListBuilder.create(), PartPose.offset(-0.623F, -12.5686F, -14.1878F));

		PartDefinition right_upper_leg_growth = upper_leg_growths.addOrReplaceChild("right_upper_leg_growth", CubeListBuilder.create(), PartPose.offsetAndRotation(-17.0F, -0.5F, -1.0F, 0.7071F, -0.3607F, -0.4784F));

		PartDefinition biomass_clump_r13 = right_upper_leg_growth.addOrReplaceChild("biomass_clump_r13", CubeListBuilder.create().texOffs(64, 183).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0473F, -2.4808F, -2.0472F, -0.3006F, 0.2157F, -0.1984F));

		PartDefinition biomass_clump_r14 = right_upper_leg_growth.addOrReplaceChild("biomass_clump_r14", CubeListBuilder.create().texOffs(190, 137).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2808F, 2.2351F, -2.9364F, 1.2969F, -0.2947F, 0.0814F));

		PartDefinition biomass_clump_r15 = right_upper_leg_growth.addOrReplaceChild("biomass_clump_r15", CubeListBuilder.create().texOffs(188, 171).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1098F, -2.3711F, 2.7925F, -0.6198F, -0.447F, -0.6462F));

		PartDefinition biomass_clump_r16 = right_upper_leg_growth.addOrReplaceChild("biomass_clump_r16", CubeListBuilder.create().texOffs(176, 181).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1237F, 2.6168F, 2.191F, 0.6981F, 0.6109F, 0.0F));

		PartDefinition left_upper_leg_growth = upper_leg_growths.addOrReplaceChild("left_upper_leg_growth", CubeListBuilder.create(), PartPose.offsetAndRotation(17.0F, 0.5F, 1.0F, 2.6425F, -0.1131F, -2.6461F));

		PartDefinition biomass_clump_r17 = left_upper_leg_growth.addOrReplaceChild("biomass_clump_r17", CubeListBuilder.create().texOffs(184, 0).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0473F, -2.4808F, -2.0472F, -0.3006F, 0.2157F, -0.1984F));

		PartDefinition biomass_clump_r18 = left_upper_leg_growth.addOrReplaceChild("biomass_clump_r18", CubeListBuilder.create().texOffs(188, 92).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2808F, 2.2351F, -2.9364F, 1.2969F, -0.2947F, 0.0814F));

		PartDefinition biomass_clump_r19 = left_upper_leg_growth.addOrReplaceChild("biomass_clump_r19", CubeListBuilder.create().texOffs(194, 102).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1098F, -2.3711F, 2.7925F, -0.6198F, -0.447F, -0.6462F));

		PartDefinition biomass_clump_r20 = left_upper_leg_growth.addOrReplaceChild("biomass_clump_r20", CubeListBuilder.create().texOffs(178, 71).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1237F, 2.6168F, 2.191F, 0.6981F, 0.6109F, 0.0F));

		PartDefinition lower_body = main_body.addOrReplaceChild("lower_body", CubeListBuilder.create().texOffs(50, 137).addBox(-6.0389F, -0.3486F, -4.0634F, 12.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.3381F, 5.0828F, 5.7488F));

		PartDefinition lower_body_deco = lower_body.addOrReplaceChild("lower_body_deco", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition lower_body_biomass_clumps = lower_body_deco.addOrReplaceChild("lower_body_biomass_clumps", CubeListBuilder.create(), PartPose.offset(-2.2889F, 5.9014F, -0.0634F));

		PartDefinition biomass_clump_r21 = lower_body_biomass_clumps.addOrReplaceChild("biomass_clump_r21", CubeListBuilder.create().texOffs(184, 12).addBox(-3.5F, -2.0F, -2.5F, 7.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.25F, -1.25F, -3.5F, 0.2333F, 0.1278F, 0.26F));

		PartDefinition biomass_clump_r22 = lower_body_biomass_clumps.addOrReplaceChild("biomass_clump_r22", CubeListBuilder.create().texOffs(186, 125).addBox(-3.0F, -3.5F, -2.5F, 6.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.25F, 1.25F, 3.5F, -0.215F, 0.0376F, 0.1705F));

		PartDefinition lower_body_calcified_fragments = lower_body_deco.addOrReplaceChild("lower_body_calcified_fragments", CubeListBuilder.create(), PartPose.offset(4.9611F, 4.6514F, 0.9366F));

		PartDefinition calcified_fragment_r7 = lower_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r7", CubeListBuilder.create().texOffs(82, 196).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 4.0F, 0.1068F, -0.3786F, -0.2823F));

		PartDefinition calcified_fragment_r8 = lower_body_calcified_fragments.addOrReplaceChild("calcified_fragment_r8", CubeListBuilder.create().texOffs(66, 195).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, -4.0F, -0.2182F, 0.0F, 0.8727F));

		PartDefinition lower_body_spine = lower_body_deco.addOrReplaceChild("lower_body_spine", CubeListBuilder.create(), PartPose.offset(-0.2915F, 2.13F, 4.8025F));

		PartDefinition spine_r4 = lower_body_spine.addOrReplaceChild("spine_r4", CubeListBuilder.create().texOffs(48, 195).addBox(-1.0F, -1.5F, -3.5F, 2.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.7557F, 0.071F, 0.0133F));

		PartDefinition lower_body_hanging_veins = lower_body_deco.addOrReplaceChild("lower_body_hanging_veins", CubeListBuilder.create(), PartPose.offset(0.7111F, 2.3742F, 6.0799F));

		PartDefinition hanging_vein_6 = lower_body_hanging_veins.addOrReplaceChild("hanging_vein_6", CubeListBuilder.create().texOffs(174, 203).addBox(-2.5F, -0.5F, 0.0F, 5.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.5F, -3.0F, 1.5F, -0.1745F, 0.0F, 0.0F));

		PartDefinition hanging_vein_7 = lower_body_hanging_veins.addOrReplaceChild("hanging_vein_7", CubeListBuilder.create().texOffs(184, 203).addBox(-2.5F, -0.5F, 0.0F, 5.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5F, 3.0F, -0.5F, -0.1745F, 0.0F, 0.0F));

		PartDefinition lower_body_foliage = lower_body_deco.addOrReplaceChild("lower_body_foliage", CubeListBuilder.create(), PartPose.offset(-1.3381F, 4.6672F, 2.7512F));

		PartDefinition fungal_petal_r12 = lower_body_foliage.addOrReplaceChild("fungal_petal_r12", CubeListBuilder.create().texOffs(96, 176).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, 1.25F, -8.5F, 0.852F, 0.6741F, 0.3211F));

		PartDefinition fungal_petal_r13 = lower_body_foliage.addOrReplaceChild("fungal_petal_r13", CubeListBuilder.create().texOffs(64, 175).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0F, -2.75F, 2.5F, -0.3491F, 0.0F, -0.2618F));

		PartDefinition fungal_petal_r14 = lower_body_foliage.addOrReplaceChild("fungal_petal_r14", CubeListBuilder.create().texOffs(150, 173).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 3.25F, 2.5F, -0.2123F, -0.3076F, 0.2743F));

		PartDefinition fungal_petal_r15 = lower_body_foliage.addOrReplaceChild("fungal_petal_r15", CubeListBuilder.create().texOffs(170, 37).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, -1.75F, 3.5F, -0.4504F, 0.791F, -0.3709F));

		PartDefinition lower_leg_growths = lower_body.addOrReplaceChild("lower_leg_growths", CubeListBuilder.create(), PartPose.offset(0.0389F, 3.3486F, 0.0634F));

		PartDefinition right_lower_leg_growth = lower_leg_growths.addOrReplaceChild("right_lower_leg_growth", CubeListBuilder.create(), PartPose.offset(-7.0F, -0.5F, 0.0F));

		PartDefinition biomass_clump_r23 = right_lower_leg_growth.addOrReplaceChild("biomass_clump_r23", CubeListBuilder.create().texOffs(184, 113).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0473F, -2.4808F, -2.0472F, -0.3006F, 0.2157F, -0.1984F));

		PartDefinition biomass_clump_r24 = right_lower_leg_growth.addOrReplaceChild("biomass_clump_r24", CubeListBuilder.create().texOffs(148, 193).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2808F, 2.2351F, -2.9364F, 1.2969F, -0.2947F, 0.0814F));

		PartDefinition biomass_clump_r25 = right_lower_leg_growth.addOrReplaceChild("biomass_clump_r25", CubeListBuilder.create().texOffs(128, 193).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1098F, -2.3711F, 2.7925F, -0.6198F, -0.447F, -0.6462F));

		PartDefinition biomass_clump_r26 = right_lower_leg_growth.addOrReplaceChild("biomass_clump_r26", CubeListBuilder.create().texOffs(88, 184).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1237F, 2.6168F, 2.191F, 0.6981F, 0.6109F, 0.0F));

		PartDefinition left_lower_leg_growth = lower_leg_growths.addOrReplaceChild("left_lower_leg_growth", CubeListBuilder.create(), PartPose.offsetAndRotation(7.0F, 0.5F, 0.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition biomass_clump_r27 = left_lower_leg_growth.addOrReplaceChild("biomass_clump_r27", CubeListBuilder.create().texOffs(0, 186).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0473F, -2.4808F, -2.0472F, -0.3006F, 0.2157F, -0.1984F));

		PartDefinition biomass_clump_r28 = left_lower_leg_growth.addOrReplaceChild("biomass_clump_r28", CubeListBuilder.create().texOffs(188, 193).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2808F, 2.2351F, -2.9364F, 1.2969F, -0.2947F, 0.0814F));

		PartDefinition biomass_clump_r29 = left_lower_leg_growth.addOrReplaceChild("biomass_clump_r29", CubeListBuilder.create().texOffs(168, 193).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1098F, -2.3711F, 2.7925F, -0.6198F, -0.447F, -0.6462F));

		PartDefinition biomass_clump_r30 = left_lower_leg_growth.addOrReplaceChild("biomass_clump_r30", CubeListBuilder.create().texOffs(184, 149).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1237F, 2.6168F, 2.191F, 0.6981F, 0.6109F, 0.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float mouth = Mth.sin(ageInTicks/8)/12;
		float v1 = Mth.sin(ageInTicks/6)/6;
		float v2 = Mth.cos(ageInTicks/8)/7;
		float v3 = Mth.sin(ageInTicks/7)/6;
		animateTentacleZ(right_jaw,mouth);
		animateTentacleZ(left_jaw,-mouth);
		animateTentacleZ(rib_1,v1);
		animateTentacleZ(rib_2,v2);
		animateTentacleZ(rib_3,-v1);
		animateTentacleZ(rib_4,v3);
		animateTentacleZ(rib_5,v1);
		animateTentacleZ(rib_6,-v2);
		animateTentacleZ(medium_vigil_eye_1,-v3);
		animateTentacleZ(developing_upper_arm,v3);
		animateTentacleZ(developing_arm_2,v3);
		animateTentacleX(developing_arm_2,v1);
		animateTentacleZ(developing_arm_hand,v3);
		animateTentacleZ(developing_claw_1,v2);
		animateTentacleZ(developing_claw_2,v2);
		animateTentacleZ(developing_claw_3,-v2);
		animateTentacleY(malformed_skull_1,netHeadYaw / (180F / (float) Math.PI));
		animateTentacleX(malformed_skull_1,headPitch /  ( 90F / (float) Math.PI));
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		lvl2_worker_base_body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}