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


public class WorkerLevel2BaseLegs<T extends Worker> extends EntityModel<T> implements TentacledModel{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart lvl2_worker_base_legs;
	private final ModelPart upper_legs;
	private final ModelPart upper_right_leg_1;
	private final ModelPart upper_right_leg_2;
	private final ModelPart upper_right_leg_3;
	private final ModelPart upper_left_leg_1;
	private final ModelPart upper_left_leg_2;
	private final ModelPart upper_left_leg_3;
	private final ModelPart upper_left_developing_claws;
	private final ModelPart developing_claw;
	private final ModelPart developing_claw2;
	private final ModelPart developing_claw3;
	private final ModelPart developing_claw4;
	private final ModelPart developing_claw5;
	private final ModelPart lower_legs;
	private final ModelPart lower_right_leg_1;
	private final ModelPart lower_right_leg_2;
	private final ModelPart lower_right_leg_3;
	private final ModelPart lower_right_leg_4;
	private final ModelPart lower_right_claws;
	private final ModelPart claw;
	private final ModelPart claw2;
	private final ModelPart lower_left_leg_1;
	private final ModelPart lower_left_leg_2;
	private final ModelPart lower_left_leg_3;
	private final ModelPart lower_left_leg_4;
	private final ModelPart lower_left_claws;
	private final ModelPart claw3;
	private final ModelPart claw4;

	public WorkerLevel2BaseLegs() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.lvl2_worker_base_legs = root.getChild("lvl2_worker_base_legs");
		this.upper_legs = this.lvl2_worker_base_legs.getChild("upper_legs");
		this.upper_right_leg_1 = this.upper_legs.getChild("upper_right_leg_1");
		this.upper_right_leg_2 = this.upper_right_leg_1.getChild("upper_right_leg_2");
		this.upper_right_leg_3 = this.upper_right_leg_2.getChild("upper_right_leg_3");
		this.upper_left_leg_1 = this.upper_legs.getChild("upper_left_leg_1");
		this.upper_left_leg_2 = this.upper_left_leg_1.getChild("upper_left_leg_2");
		this.upper_left_leg_3 = this.upper_left_leg_2.getChild("upper_left_leg_3");
		this.upper_left_developing_claws = this.upper_left_leg_3.getChild("upper_left_developing_claws");
		this.developing_claw = this.upper_left_developing_claws.getChild("developing_claw");
		this.developing_claw2 = this.upper_left_developing_claws.getChild("developing_claw2");
		this.developing_claw3 = this.upper_left_developing_claws.getChild("developing_claw3");
		this.developing_claw4 = this.upper_left_developing_claws.getChild("developing_claw4");
		this.developing_claw5 = this.upper_left_developing_claws.getChild("developing_claw5");
		this.lower_legs = this.lvl2_worker_base_legs.getChild("lower_legs");
		this.lower_right_leg_1 = this.lower_legs.getChild("lower_right_leg_1");
		this.lower_right_leg_2 = this.lower_right_leg_1.getChild("lower_right_leg_2");
		this.lower_right_leg_3 = this.lower_right_leg_2.getChild("lower_right_leg_3");
		this.lower_right_leg_4 = this.lower_right_leg_3.getChild("lower_right_leg_4");
		this.lower_right_claws = this.lower_right_leg_4.getChild("lower_right_claws");
		this.claw = this.lower_right_claws.getChild("claw");
		this.claw2 = this.lower_right_claws.getChild("claw2");
		this.lower_left_leg_1 = this.lower_legs.getChild("lower_left_leg_1");
		this.lower_left_leg_2 = this.lower_left_leg_1.getChild("lower_left_leg_2");
		this.lower_left_leg_3 = this.lower_left_leg_2.getChild("lower_left_leg_3");
		this.lower_left_leg_4 = this.lower_left_leg_3.getChild("lower_left_leg_4");
		this.lower_left_claws = this.lower_left_leg_4.getChild("lower_left_claws");
		this.claw3 = this.lower_left_claws.getChild("claw3");
		this.claw4 = this.lower_left_claws.getChild("claw4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition lvl2_worker_base_legs = partdefinition.addOrReplaceChild("lvl2_worker_base_legs", CubeListBuilder.create(), PartPose.offset(-1.2607F, -4.3697F, -2.35F));

		PartDefinition upper_legs = lvl2_worker_base_legs.addOrReplaceChild("upper_legs", CubeListBuilder.create(), PartPose.offset(0.2393F, -7.3697F, -8.25F));

		PartDefinition upper_right_leg_1 = upper_legs.addOrReplaceChild("upper_right_leg_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-17.5F, 0.0F, -0.5F, 0.2182F, 0.0F, 0.1745F));

		PartDefinition expanded_flesh_r1 = upper_right_leg_1.addOrReplaceChild("expanded_flesh_r1", CubeListBuilder.create().texOffs(42, 84).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4439F, 8.5F, 3.3782F, 2.5542F, 0.0705F, 2.6186F));

		PartDefinition expanded_flesh_r2 = upper_right_leg_1.addOrReplaceChild("expanded_flesh_r2", CubeListBuilder.create().texOffs(30, 84).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5561F, 2.5F, -3.3218F, 0.6122F, -0.123F, -0.3518F));

		PartDefinition biomass_clump_r1 = upper_right_leg_1.addOrReplaceChild("biomass_clump_r1", CubeListBuilder.create().texOffs(52, 0).addBox(-3.5F, -5.0F, -3.5F, 7.0F, 10.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, -0.1309F, 0.0F));

		PartDefinition upper_right_leg_2 = upper_right_leg_1.addOrReplaceChild("upper_right_leg_2", CubeListBuilder.create().texOffs(26, 0).addBox(-3.0509F, -1.4186F, -2.608F, 7.0F, 22.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 8.5F, -1.0F, -1.1675F, 0.0509F, -0.169F));

		PartDefinition expanded_flesh_r3 = upper_right_leg_2.addOrReplaceChild("expanded_flesh_r3", CubeListBuilder.create().texOffs(54, 84).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.4491F, 7.0814F, -2.108F, 0.1674F, -0.849F, 0.445F));

		PartDefinition expanded_flesh_r4 = upper_right_leg_2.addOrReplaceChild("expanded_flesh_r4", CubeListBuilder.create().texOffs(78, 17).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0509F, 13.5814F, 2.392F, -0.639F, -1.0962F, 0.1292F));

		PartDefinition upper_right_leg_3 = upper_right_leg_2.addOrReplaceChild("upper_right_leg_3", CubeListBuilder.create().texOffs(26, 28).addBox(-2.5F, -1.5F, -3.5F, 6.0F, 17.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(52, 33).addBox(-2.5F, 6.5F, -3.5F, 6.0F, 9.0F, 7.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.1491F, 20.0814F, 0.392F, 0.9633F, -0.1561F, -0.2637F));

		PartDefinition expanded_flesh_r5 = upper_right_leg_3.addOrReplaceChild("expanded_flesh_r5", CubeListBuilder.create().texOffs(78, 86).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 2.0F, 3.0F, -0.3754F, 0.3614F, -0.4215F));

		PartDefinition expanded_flesh_r6 = upper_right_leg_3.addOrReplaceChild("expanded_flesh_r6", CubeListBuilder.create().texOffs(66, 84).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 2.0F, -3.0F, -0.7024F, 0.1002F, 0.3083F));

		PartDefinition upper_left_leg_1 = upper_legs.addOrReplaceChild("upper_left_leg_1", CubeListBuilder.create(), PartPose.offsetAndRotation(17.5F, 0.0F, 0.5F, 2.8362F, 0.0F, 2.9234F));

		PartDefinition expanded_flesh_r7 = upper_left_leg_1.addOrReplaceChild("expanded_flesh_r7", CubeListBuilder.create().texOffs(72, 60).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4236F, 1.7936F, -0.9175F, -1.3922F, -0.6043F, -0.3301F));

		PartDefinition biomass_clump_r2 = upper_left_leg_1.addOrReplaceChild("biomass_clump_r2", CubeListBuilder.create().texOffs(48, 52).addBox(-3.5F, -5.0F, -3.5F, 5.0F, 10.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9763F, 3.7936F, -0.0651F, 0.0F, -0.1309F, 0.0F));

		PartDefinition upper_left_leg_2 = upper_left_leg_1.addOrReplaceChild("upper_left_leg_2", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -0.5F, -3.0F, 7.0F, 23.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1237F, 8.2936F, -0.0651F, 1.441F, 0.0366F, -0.2319F));

		PartDefinition expanded_flesh_r8 = upper_left_leg_2.addOrReplaceChild("expanded_flesh_r8", CubeListBuilder.create().texOffs(88, 58).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5F, 2.0F, -2.5F, -0.0982F, 0.9924F, 0.7754F));

		PartDefinition expanded_flesh_r9 = upper_left_leg_2.addOrReplaceChild("expanded_flesh_r9", CubeListBuilder.create().texOffs(88, 52).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, 7.0F, 2.5F, -0.641F, -1.0439F, 0.5728F));

		PartDefinition expanded_flesh_r10 = upper_left_leg_2.addOrReplaceChild("expanded_flesh_r10", CubeListBuilder.create().texOffs(88, 46).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5F, 16.0F, 2.5F, 0.9599F, 0.733F, 0.7627F));

		PartDefinition upper_left_leg_3 = upper_left_leg_2.addOrReplaceChild("upper_left_leg_3", CubeListBuilder.create().texOffs(0, 29).addBox(-3.4674F, -1.3555F, -2.7078F, 5.0F, 22.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 22.0F, 0.0F, -1.6083F, 0.1403F, -1.7855F));

		PartDefinition expanded_flesh_r11 = upper_left_leg_3.addOrReplaceChild("expanded_flesh_r11", CubeListBuilder.create().texOffs(78, 33).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.4674F, 3.6445F, 2.2922F, 1.1112F, -0.2364F, 0.1841F));

		PartDefinition expanded_flesh_r12 = upper_left_leg_3.addOrReplaceChild("expanded_flesh_r12", CubeListBuilder.create().texOffs(78, 25).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5326F, 18.6445F, -1.7078F, 1.5131F, -0.2259F, -1.2648F));

		PartDefinition upper_left_developing_claws = upper_left_leg_3.addOrReplaceChild("upper_left_developing_claws", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.6674F, 11.7445F, 0.0922F, 0.0F, 0.1309F, 0.0F));

		PartDefinition developing_claw = upper_left_developing_claws.addOrReplaceChild("developing_claw", CubeListBuilder.create().texOffs(80, 68).addBox(-4.0F, -1.5F, 0.0F, 5.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8F, -0.6F, 1.2F, 0.0832F, -0.0262F, 0.3043F));

		PartDefinition developing_claw2 = upper_left_developing_claws.addOrReplaceChild("developing_claw2", CubeListBuilder.create().texOffs(80, 77).addBox(-4.0F, -1.5F, 0.0F, 5.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8F, 1.4F, -1.8F, -0.0433F, 0.0057F, 0.1308F));

		PartDefinition developing_claw3 = upper_left_developing_claws.addOrReplaceChild("developing_claw3", CubeListBuilder.create().texOffs(0, 84).addBox(-4.0F, -1.5F, 0.0F, 5.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2F, 0.4F, 0.2F, 2.9891F, 0.2136F, 2.5143F));

		PartDefinition developing_claw4 = upper_left_developing_claws.addOrReplaceChild("developing_claw4", CubeListBuilder.create().texOffs(10, 84).addBox(-4.0F, -1.5F, 0.0F, 5.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, 1.4F, 3.2F, 1.5708F, 1.3963F, 1.5708F));

		PartDefinition developing_claw5 = upper_left_developing_claws.addOrReplaceChild("developing_claw5", CubeListBuilder.create().texOffs(20, 84).addBox(-4.0F, -1.5F, 0.0F, 5.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8F, -2.6F, -2.8F, -1.5708F, -1.2217F, 1.5708F));

		PartDefinition lower_legs = lvl2_worker_base_legs.addOrReplaceChild("lower_legs", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2607F, 9.3697F, 9.25F, 0.2618F, 0.0F, 0.0F));

		PartDefinition lower_right_leg_1 = lower_legs.addOrReplaceChild("lower_right_leg_1", CubeListBuilder.create().texOffs(52, 17).addBox(-3.5F, -1.0F, -3.0F, 7.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, 0.0F, 0.5F, -2.4855F, -1.3047F, 2.5701F));

		PartDefinition expanded_flesh_r13 = lower_right_leg_1.addOrReplaceChild("expanded_flesh_r13", CubeListBuilder.create().texOffs(42, 90).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 2.5F, 2.5F, -0.5468F, -0.6219F, 0.6026F));

		PartDefinition lower_right_leg_2 = lower_right_leg_1.addOrReplaceChild("lower_right_leg_2", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0425F, 6.7793F, 0.0F, 0.0F, 0.0F, 2.7925F));

		PartDefinition biomass_clump_r3 = lower_right_leg_2.addOrReplaceChild("biomass_clump_r3", CubeListBuilder.create().texOffs(0, 57).addBox(-2.5F, -5.5F, -2.5F, 5.0F, 11.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1808F, -2.4264F, 0.0F, 0.0F, 0.0F, -0.9599F));

		PartDefinition lower_right_leg_3 = lower_right_leg_2.addOrReplaceChild("lower_right_leg_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.0F, -5.0F, 0.0F, 0.0F, 0.0F, -3.0107F));

		PartDefinition biomass_clump_r4 = lower_right_leg_3.addOrReplaceChild("biomass_clump_r4", CubeListBuilder.create().texOffs(72, 49).addBox(-1.5F, -4.5F, -1.5F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1808F, 1.5736F, -0.5F, 0.0F, 0.0F, 0.4363F));

		PartDefinition lower_right_leg_4 = lower_right_leg_3.addOrReplaceChild("lower_right_leg_4", CubeListBuilder.create().texOffs(60, 69).addBox(-2.4808F, -0.7264F, -2.5F, 5.0F, 10.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8F, 2.4F, 0.0F, -0.0869F, 0.0076F, 0.3487F));

		PartDefinition expanded_flesh_r14 = lower_right_leg_4.addOrReplaceChild("expanded_flesh_r14", CubeListBuilder.create().texOffs(88, 64).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5192F, 6.2736F, 2.5F, -0.9855F, -0.9275F, 1.1844F));

		PartDefinition lower_right_claws = lower_right_leg_4.addOrReplaceChild("lower_right_claws", CubeListBuilder.create(), PartPose.offset(-1.9808F, 7.7736F, 0.0F));

		PartDefinition claw = lower_right_claws.addOrReplaceChild("claw", CubeListBuilder.create().texOffs(80, 5).addBox(-8.0F, -3.0F, 0.0F, 9.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.0F, -0.1745F, 0.0F));

		PartDefinition claw2 = lower_right_claws.addOrReplaceChild("claw2", CubeListBuilder.create().texOffs(80, 10).addBox(-8.0F, -3.0F, 0.0F, 9.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 1.1F, 0.0F, 0.1745F, 0.0F));

		PartDefinition lower_left_leg_1 = lower_legs.addOrReplaceChild("lower_left_leg_1", CubeListBuilder.create().texOffs(22, 52).addBox(-3.5F, -1.0F, -3.0F, 7.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.5F, 0.0F, -0.5F, -0.4696F, -1.1868F, 0.4017F));

		PartDefinition lower_left_leg_2 = lower_left_leg_1.addOrReplaceChild("lower_left_leg_2", CubeListBuilder.create(), PartPose.offsetAndRotation(2.0425F, 6.7793F, 0.0F, 0.0F, 0.0F, 2.7925F));

		PartDefinition expanded_flesh_r15 = lower_left_leg_2.addOrReplaceChild("expanded_flesh_r15", CubeListBuilder.create().texOffs(30, 90).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3307F, -3.9513F, -2.0F, -0.2871F, -0.6006F, -1.6952F));

		PartDefinition biomass_clump_r5 = lower_left_leg_2.addOrReplaceChild("biomass_clump_r5", CubeListBuilder.create().texOffs(20, 68).addBox(-2.5F, -5.5F, -2.5F, 5.0F, 11.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1808F, -2.4264F, 0.0F, 0.0F, 0.0F, -0.9599F));

		PartDefinition lower_left_leg_3 = lower_left_leg_2.addOrReplaceChild("lower_left_leg_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.0F, -5.0F, 0.0F, 0.0F, 0.0F, -3.0543F));

		PartDefinition biomass_clump_r6 = lower_left_leg_3.addOrReplaceChild("biomass_clump_r6", CubeListBuilder.create().texOffs(0, 73).addBox(-1.5F, -4.5F, -1.5F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1808F, 1.5736F, -0.5F, 0.0F, 0.0F, 0.4363F));

		PartDefinition lower_left_leg_4 = lower_left_leg_3.addOrReplaceChild("lower_left_leg_4", CubeListBuilder.create().texOffs(40, 69).addBox(-2.4808F, -0.7264F, -2.5F, 5.0F, 10.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6F, 2.0F, 0.0F, 0.0435F, -0.0038F, 0.349F));

		PartDefinition lower_left_claws = lower_left_leg_4.addOrReplaceChild("lower_left_claws", CubeListBuilder.create(), PartPose.offset(-1.9808F, 7.7736F, 0.0F));

		PartDefinition claw3 = lower_left_claws.addOrReplaceChild("claw3", CubeListBuilder.create().texOffs(78, 41).addBox(-8.0F, -3.0F, 0.0F, 9.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -1.1F, 0.0F, -0.1745F, 0.0F));

		PartDefinition claw4 = lower_left_claws.addOrReplaceChild("claw4", CubeListBuilder.create().texOffs(80, 0).addBox(-8.0F, -3.0F, 0.0F, 9.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.0F, 0.1745F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}
	public void moveY(ModelPart part, float val){
		if (val < -0.2){
			return;
		}
		part.y = part.getInitialPose().y+val;
	}
	public void moveZ(ModelPart part,float val){
		part.z = part.getInitialPose().z+val;
	}
	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float moveVal = Mth.cos(limbSwing * 0.4F)  * 0.2f * limbSwingAmount;

		float val = moveVal* 12f;
		float val1 = moveVal* 16f;
		moveY(lower_right_leg_1,val);
		moveY(lower_left_leg_1,-val);
		moveZ(lower_right_leg_1,val1);
		moveZ(lower_left_leg_1,-val1);

		animateTentacleZ(lower_left_leg_2, moveVal);
		animateTentacleZ(lower_right_leg_2, -moveVal);
		animateTentacleZ(lower_left_leg_3, -moveVal);
		animateTentacleZ(lower_right_leg_3, moveVal);

		moveY(upper_right_leg_1,-val);
		moveY(upper_left_leg_1,val);
		moveZ(upper_right_leg_1,-val1);
		moveZ(upper_left_leg_1,val1);

		float moveVal2 = moveVal * -3;
		animateTentacleX(upper_right_leg_2,moveVal2);
		animateTentacleX(upper_right_leg_3,moveVal2);
		animateTentacleX(upper_left_leg_2,moveVal2);
		animateTentacleZ(upper_left_leg_3,moveVal2);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		lvl2_worker_base_legs.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}