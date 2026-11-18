package com.Harbinger.Spore.Client.Models.MatriarchBits.MobBits;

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


public class AxenMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart LeftArmSeg2;
	private final ModelPart LeftArmSeg3;
	private final ModelPart Beyblade;
	private final ModelPart FrontBlade;
	private final ModelPart BackBlade;
	private final ModelPart LeftArmFungus;
	private final ModelPart RightArm;
	private final ModelPart RightShoulderPad;
	private final ModelPart RightArmFungalArmor;
	private final ModelPart RightArmSeg2;
	private final ModelPart ArmRightFungus;

	public AxenMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.LeftArmSeg2 = this.segment.getChild("LeftArmSeg2");
		this.LeftArmSeg3 = this.LeftArmSeg2.getChild("LeftArmSeg3");
		this.Beyblade = this.LeftArmSeg3.getChild("Beyblade");
		this.FrontBlade = this.Beyblade.getChild("FrontBlade");
		this.BackBlade = this.Beyblade.getChild("BackBlade");
		this.LeftArmFungus = this.LeftArmSeg2.getChild("LeftArmFungus");
		this.RightArm = this.segment.getChild("RightArm");
		this.RightShoulderPad = this.RightArm.getChild("RightShoulderPad");
		this.RightArmFungalArmor = this.RightArm.getChild("RightArmFungalArmor");
		this.RightArmSeg2 = this.RightArm.getChild("RightArmSeg2");
		this.ArmRightFungus = this.RightArmSeg2.getChild("ArmRightFungus");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition LeftArmSeg2 = segment.addOrReplaceChild("LeftArmSeg2", CubeListBuilder.create().texOffs(94, 0).addBox(-2.5F, 0.0F, -4.0F, 6.0F, 12.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(0, 43).addBox(1.0F, 0.0F, -5.0F, 3.0F, 8.0F, 5.0F, new CubeDeformation(0.1F))
		.texOffs(0, 43).addBox(1.25F, 3.0F, -3.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, -0.5F, 1.0F, -1.3987F, 1.373F, -3.1211F));

		PartDefinition LeftArmSeg3 = LeftArmSeg2.addOrReplaceChild("LeftArmSeg3", CubeListBuilder.create().texOffs(52, 105).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 14.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 10.0F, -0.75F, -0.3011F, 0.0522F, 0.1666F));

		PartDefinition Beyblade = LeftArmSeg3.addOrReplaceChild("Beyblade", CubeListBuilder.create().texOffs(0, 43).addBox(-3.0F, 4.0F, -3.0F, 4.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Plate_r1 = Beyblade.addOrReplaceChild("Plate_r1", CubeListBuilder.create().texOffs(0, 43).addBox(-1.0F, -1.25F, -2.75F, 2.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1225F, 12.9094F, -0.1038F, -0.3235F, -0.0621F, 0.4239F));

		PartDefinition Plate_r2 = Beyblade.addOrReplaceChild("Plate_r2", CubeListBuilder.create().texOffs(0, 43).addBox(-0.25F, -1.0F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.74F, 8.6511F, 0.4508F, 0.6056F, -0.0543F, -0.1222F));

		PartDefinition Plate_r3 = Beyblade.addOrReplaceChild("Plate_r3", CubeListBuilder.create().texOffs(0, 43).addBox(-0.5F, -4.5F, -2.0F, 1.0F, 11.0F, 3.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.5907F, 7.0716F, 0.97F, 0.2711F, -0.2104F, -0.0439F));

		PartDefinition Plate_r4 = Beyblade.addOrReplaceChild("Plate_r4", CubeListBuilder.create().texOffs(0, 43).addBox(-4.25F, 3.5F, -5.75F, 1.0F, 4.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 43).addBox(-4.5F, -0.6F, -2.5F, 3.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 43).addBox(-2.0F, -1.6F, -1.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.0F, 6.6F, 3.25F, 0.0F, 0.2182F, 0.0F));

		PartDefinition Plate_r5 = Beyblade.addOrReplaceChild("Plate_r5", CubeListBuilder.create().texOffs(0, 43).addBox(-0.25F, -1.5F, -1.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2509F, 3.5F, 2.5548F, 0.0F, 0.48F, 0.0F));

		PartDefinition Plate_r6 = Beyblade.addOrReplaceChild("Plate_r6", CubeListBuilder.create().texOffs(0, 43).addBox(-1.0F, -1.5F, -1.5F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.0F, 6.5F, -1.5F, 0.0F, 0.1309F, 0.0F));

		PartDefinition Plate_r7 = Beyblade.addOrReplaceChild("Plate_r7", CubeListBuilder.create().texOffs(0, 43).addBox(-2.0F, -2.0F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 8.0F, -2.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition Plate_r8 = Beyblade.addOrReplaceChild("Plate_r8", CubeListBuilder.create().texOffs(0, 43).addBox(-3.0F, 0.0F, -1.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 12.6993F, -2.0463F, 0.3054F, 0.0F, 0.0F));

		PartDefinition FrontBlade = Beyblade.addOrReplaceChild("FrontBlade", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 7.9046F, 0.0875F, -0.1745F, 0.0F, 0.0F));

		PartDefinition bottomconnection_r1 = FrontBlade.addOrReplaceChild("bottomconnection_r1", CubeListBuilder.create().texOffs(114, 79).addBox(-0.5F, -1.0F, -11.0F, 1.0F, 2.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.3693F, 11.4654F, -0.3927F, 0.0F, 0.0F));

		PartDefinition bottomBrace_r1 = FrontBlade.addOrReplaceChild("bottomBrace_r1", CubeListBuilder.create().texOffs(71, 170).addBox(0.0F, 0.0F, -2.0F, 1.0F, 12.0F, 2.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-0.5F, -1.2899F, 14.3604F, -0.1745F, 0.0F, 0.0F));

		PartDefinition topconnection_r1 = FrontBlade.addOrReplaceChild("topconnection_r1", CubeListBuilder.create().texOffs(117, 82).addBox(-0.5F, -1.0F, -8.0F, 1.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.823F, 5.58F, 0.0436F, 0.0F, 0.0F));

		PartDefinition topBrace_r1 = FrontBlade.addOrReplaceChild("topBrace_r1", CubeListBuilder.create().texOffs(71, 170).addBox(-1.0F, -14.0F, -2.0F, 1.0F, 14.0F, 2.0F, new CubeDeformation(0.21F)), PartPose.offsetAndRotation(0.5F, -1.2899F, 14.3604F, 0.6545F, 0.0F, 0.0F));

		PartDefinition Plane_r1 = FrontBlade.addOrReplaceChild("Plane_r1", CubeListBuilder.create().texOffs(0, 43).addBox(1.0F, -12.0F, -7.0F, 0.0F, 23.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -0.6811F, 6.817F, 0.1745F, 0.0F, 0.0F));

		PartDefinition BackBlade = Beyblade.addOrReplaceChild("BackBlade", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 6.4951F, 3.1727F, 0.2999F, -0.0576F, 0.1214F));

		PartDefinition bottomconnection_r2 = BackBlade.addOrReplaceChild("bottomconnection_r2", CubeListBuilder.create().texOffs(117, 82).addBox(-1.0F, -1.0F, -0.5F, 1.0F, 2.0F, 8.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.5F, 7.6763F, -12.0394F, 0.3491F, 0.0F, 0.0F));

		PartDefinition bottomBrace_r2 = BackBlade.addOrReplaceChild("bottomBrace_r2", CubeListBuilder.create().texOffs(71, 170).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 9.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.5F, 0.1196F, -14.1434F, 0.1745F, 0.0F, 0.0F));

		PartDefinition topconnection_r2 = BackBlade.addOrReplaceChild("topconnection_r2", CubeListBuilder.create().texOffs(118, 83).addBox(-1.0F, 0.0F, -1.0F, 1.0F, 2.0F, 7.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.5F, -9.357F, -5.8392F, -0.0436F, 0.0F, 0.0F));

		PartDefinition topBrace_r2 = BackBlade.addOrReplaceChild("topBrace_r2", CubeListBuilder.create().texOffs(71, 170).addBox(-2.0F, -12.0F, 0.0F, 1.0F, 12.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 0.1196F, -14.1434F, -0.6545F, 0.0F, 0.0F));

		PartDefinition Plane_r2 = BackBlade.addOrReplaceChild("Plane_r2", CubeListBuilder.create().texOffs(28, 72).addBox(1.0F, -10.0F, -7.0F, 0.0F, 19.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.7284F, -6.6001F, -0.1745F, 0.0F, 0.0F));

		PartDefinition LeftArmFungus = LeftArmSeg2.addOrReplaceChild("LeftArmFungus", CubeListBuilder.create(), PartPose.offset(17.0F, 10.7F, 1.45F));

		PartDefinition Fungus_r1 = LeftArmFungus.addOrReplaceChild("Fungus_r1", CubeListBuilder.create().texOffs(-7, 118).addBox(-4.5F, 4.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.0F, -7.25F, -4.9F, -0.0464F, 0.5351F, -0.3512F));

		PartDefinition Fungus_r2 = LeftArmFungus.addOrReplaceChild("Fungus_r2", CubeListBuilder.create().texOffs(-7, 118).addBox(-2.5F, -4.5F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.0F, -4.25F, -4.9F, 0.1783F, -0.2977F, -0.0909F));

		PartDefinition Fungus_r3 = LeftArmFungus.addOrReplaceChild("Fungus_r3", CubeListBuilder.create().texOffs(-7, 125).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.0F, -7.25F, -0.9F, 0.3325F, 0.5154F, 0.0523F));

		PartDefinition Fungus_r4 = LeftArmFungus.addOrReplaceChild("Fungus_r4", CubeListBuilder.create().texOffs(-7, 132).addBox(-3.5F, 1.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.0F, -7.25F, -0.9F, -0.1797F, -0.4891F, 0.195F));

		PartDefinition Fungus_r5 = LeftArmFungus.addOrReplaceChild("Fungus_r5", CubeListBuilder.create().texOffs(-7, 125).addBox(-4.25F, 1.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.0F, -4.25F, -0.9F, 0.0333F, 0.6219F, 0.3593F));

		PartDefinition Fungus_r6 = LeftArmFungus.addOrReplaceChild("Fungus_r6", CubeListBuilder.create().texOffs(-7, 132).addBox(-3.5F, 3.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.0F, -4.25F, -0.9F, 0.1783F, -0.2977F, -0.0909F));

		PartDefinition RightArm = segment.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(82, 93).addBox(-6.0F, -2.0F, -3.0F, 6.0F, 12.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.25F, 5.5F, -2.25F, -0.1599F, 0.1579F, 0.9893F));

		PartDefinition RightShoulderPad = RightArm.addOrReplaceChild("RightShoulderPad", CubeListBuilder.create().texOffs(82, 78).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(54, 20).addBox(-4.0F, 3.0F, -4.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -3.0F, 0.0F, -0.1745F, 0.0F, -0.5672F));

		PartDefinition RightArmFungalArmor = RightArm.addOrReplaceChild("RightArmFungalArmor", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition plane_r3 = RightArmFungalArmor.addOrReplaceChild("plane_r3", CubeListBuilder.create().texOffs(78, 179).addBox(-1.25F, -7.5F, 1.0F, 6.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0F, -4.5F, -2.5F, 0.0742F, 0.0563F, -0.7299F));

		PartDefinition plane_r4 = RightArmFungalArmor.addOrReplaceChild("plane_r4", CubeListBuilder.create().texOffs(78, 179).addBox(-2.25F, -7.5F, 0.0F, 6.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0F, -4.5F, 2.0F, -0.0479F, 0.2129F, -0.616F));

		PartDefinition plane_r5 = RightArmFungalArmor.addOrReplaceChild("plane_r5", CubeListBuilder.create().texOffs(78, 179).addBox(-3.0F, -7.5F, 0.0F, 6.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, -4.5F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition plate_r9 = RightArmFungalArmor.addOrReplaceChild("plate_r9", CubeListBuilder.create().texOffs(0, 43).addBox(-1.5F, -2.5F, -1.0F, 3.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1144F, 1.52F, -2.9224F, 0.1309F, 0.0F, -0.2618F));

		PartDefinition plate_r10 = RightArmFungalArmor.addOrReplaceChild("plate_r10", CubeListBuilder.create().texOffs(0, 43).addBox(-0.5F, 1.5F, -1.9776F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 43).addBox(-1.5F, -3.5F, -2.0F, 2.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.1144F, 1.52F, -1.9224F, -0.2182F, -0.5236F, 0.1745F));

		PartDefinition plate_r11 = RightArmFungalArmor.addOrReplaceChild("plate_r11", CubeListBuilder.create().texOffs(0, 43).addBox(-1.0F, 0.0F, -0.75F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 43).addBox(0.0F, -3.0F, -3.5F, 3.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.8891F, -1.6351F, 1.5776F, 0.0F, 0.2182F, -0.829F));

		PartDefinition plate_r12 = RightArmFungalArmor.addOrReplaceChild("plate_r12", CubeListBuilder.create().texOffs(0, 43).addBox(2.0F, -6.5F, -2.5F, 2.0F, 9.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5898F, 3.9535F, 1.5776F, 0.0F, 0.0F, 0.1745F));

		PartDefinition plate_r13 = RightArmFungalArmor.addOrReplaceChild("plate_r13", CubeListBuilder.create().texOffs(0, 43).addBox(-1.0F, 0.0F, -3.25F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5898F, 3.4535F, 4.3276F, -0.2494F, -0.0098F, -0.0779F));

		PartDefinition plate_r14 = RightArmFungalArmor.addOrReplaceChild("plate_r14", CubeListBuilder.create().texOffs(0, 43).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.25F, 0.5F, 3.25F, 0.0436F, -0.3054F, 0.0F));

		PartDefinition plate_r15 = RightArmFungalArmor.addOrReplaceChild("plate_r15", CubeListBuilder.create().texOffs(0, 43).addBox(-1.75F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 6.1491F, 1.8347F, -0.0961F, 0.2527F, -0.0692F));

		PartDefinition plate_r16 = RightArmFungalArmor.addOrReplaceChild("plate_r16", CubeListBuilder.create().texOffs(0, 43).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, 4.0F, -0.2618F, 0.0F, 0.0F));

		PartDefinition RightArmSeg2 = RightArm.addOrReplaceChild("RightArmSeg2", CubeListBuilder.create().texOffs(72, 111).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 12.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 9.0F, 0.0F, -0.2618F, 0.0F, -0.1745F));

		PartDefinition ArmRightFungus = RightArmSeg2.addOrReplaceChild("ArmRightFungus", CubeListBuilder.create(), PartPose.offset(0.7837F, 5.5001F, 2.6325F));

		PartDefinition Fungus_r7 = ArmRightFungus.addOrReplaceChild("Fungus_r7", CubeListBuilder.create().texOffs(-7, 125).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0337F, 4.9499F, -2.9325F, -0.1783F, -0.2977F, 0.0909F));

		PartDefinition Fungus_r8 = ArmRightFungus.addOrReplaceChild("Fungus_r8", CubeListBuilder.create().texOffs(-7, 132).addBox(-2.75F, -1.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0337F, 4.9499F, -2.9325F, -0.0333F, 0.6219F, -0.3593F));

		PartDefinition Fungus_r9 = ArmRightFungus.addOrReplaceChild("Fungus_r9", CubeListBuilder.create().texOffs(-7, 132).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0337F, 0.9499F, -3.8325F, -0.0602F, -0.5154F, -0.0523F));

		PartDefinition Fungus_r10 = ArmRightFungus.addOrReplaceChild("Fungus_r10", CubeListBuilder.create().texOffs(-7, 118).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0337F, -2.0501F, -1.9325F, 0.1797F, 0.4891F, 0.195F));

		PartDefinition Fungus_r11 = ArmRightFungus.addOrReplaceChild("Fungus_r11", CubeListBuilder.create().texOffs(-7, 118).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0337F, -2.0501F, -1.9325F, 0.7227F, -0.2399F, -0.1871F));

		PartDefinition Fungus_r12 = ArmRightFungus.addOrReplaceChild("Fungus_r12", CubeListBuilder.create().texOffs(-7, 125).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0337F, 0.9499F, -3.8325F, -0.3979F, 0.4891F, -0.195F));

		PartDefinition Fungus_r13 = ArmRightFungus.addOrReplaceChild("Fungus_r13", CubeListBuilder.create().texOffs(-7, 118).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0337F, 4.9499F, -0.8325F, 0.1783F, -0.2977F, -0.0909F));

		PartDefinition Fungus_r14 = ArmRightFungus.addOrReplaceChild("Fungus_r14", CubeListBuilder.create().texOffs(-7, 118).addBox(-4.25F, -1.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0337F, 4.9499F, -0.8325F, 0.0333F, 0.6219F, 0.3593F));

		PartDefinition Fungus_r15 = ArmRightFungus.addOrReplaceChild("Fungus_r15", CubeListBuilder.create().texOffs(-7, 132).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0337F, 0.9499F, 0.0675F, 0.0602F, -0.5154F, 0.0523F));

		PartDefinition Fungus_r16 = ArmRightFungus.addOrReplaceChild("Fungus_r16", CubeListBuilder.create().texOffs(-7, 125).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0337F, -2.0501F, -1.8325F, -0.1797F, 0.4891F, -0.195F));

		PartDefinition Fungus_r17 = ArmRightFungus.addOrReplaceChild("Fungus_r17", CubeListBuilder.create().texOffs(-7, 125).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0337F, -2.0501F, -1.8325F, -0.7227F, -0.2399F, 0.1871F));

		PartDefinition Fungus_r18 = ArmRightFungus.addOrReplaceChild("Fungus_r18", CubeListBuilder.create().texOffs(-7, 118).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0337F, 0.9499F, 0.0675F, 0.3979F, 0.4891F, 0.195F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animateTentacleZ(RightArm,Mth.sin(ageInTicks/6)/8);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}