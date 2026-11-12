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

public class NaiadTTMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart Torso;
	private final ModelPart ActualTorso;
	private final ModelPart UpperChest;
	private final ModelPart Head;
	private final ModelPart LowerJaw;
	private final ModelPart HeadFoliage;
	private final ModelPart Arms;
	private final ModelPart RightArm;
	private final ModelPart RightArmTop;
	private final ModelPart Shell2;
	private final ModelPart RightArmBottom;
	private final ModelPart LeftArm;
	private final ModelPart LeftArmTop;
	private final ModelPart Shell;
	private final ModelPart LeftArmBottom;

	public NaiadTTMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.Torso = this.segment.getChild("Torso");
		this.ActualTorso = this.Torso.getChild("ActualTorso");
		this.UpperChest = this.ActualTorso.getChild("UpperChest");
		this.Head = this.Torso.getChild("Head");
		this.LowerJaw = this.Head.getChild("LowerJaw");
		this.HeadFoliage = this.Head.getChild("HeadFoliage");
		this.Arms = this.Torso.getChild("Arms");
		this.RightArm = this.Arms.getChild("RightArm");
		this.RightArmTop = this.RightArm.getChild("RightArmTop");
		this.Shell2 = this.RightArmTop.getChild("Shell2");
		this.RightArmBottom = this.RightArm.getChild("RightArmBottom");
		this.LeftArm = this.Arms.getChild("LeftArm");
		this.LeftArmTop = this.LeftArm.getChild("LeftArmTop");
		this.Shell = this.LeftArmTop.getChild("Shell");
		this.LeftArmBottom = this.LeftArm.getChild("LeftArmBottom");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition Torso = segment.addOrReplaceChild("Torso", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0F, 2.0F, 1.5F, 0.0F, 0.0F, -1.3526F));

		PartDefinition ActualTorso = Torso.addOrReplaceChild("ActualTorso", CubeListBuilder.create(), PartPose.offset(0.0F, 3.0F, -3.0F));

		PartDefinition UpperChest = ActualTorso.addOrReplaceChild("UpperChest", CubeListBuilder.create().texOffs(28, 28).addBox(-4.4944F, -6.399F, -3.1147F, 9.0F, 7.0F, 5.0F, new CubeDeformation(0.1F)), PartPose.offset(-0.0056F, -8.601F, 2.1147F));

		PartDefinition GillFoliage4_r1 = UpperChest.addOrReplaceChild("GillFoliage4_r1", CubeListBuilder.create().texOffs(44, 97).addBox(-1.0F, 0.0F, -2.0F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4056F, 1.801F, -3.2146F, 1.9846F, -0.7941F, 1.5625F));

		PartDefinition GillFoliage1_r1 = UpperChest.addOrReplaceChild("GillFoliage1_r1", CubeListBuilder.create().texOffs(44, 97).addBox(-1.0F, 0.0F, -2.0F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7944F, 1.901F, -3.4147F, 1.3738F, -0.7941F, 1.5625F));

		PartDefinition UpperChest_r1 = UpperChest.addOrReplaceChild("UpperChest_r1", CubeListBuilder.create().texOffs(102, 102).addBox(-4.0F, -2.0F, 0.0F, 9.0F, 8.0F, 4.0F, new CubeDeformation(1.0F)), PartPose.offsetAndRotation(-0.4944F, -4.399F, -2.6147F, 0.0873F, 0.0F, 0.0F));

		PartDefinition UpperChest_r2 = UpperChest.addOrReplaceChild("UpperChest_r2", CubeListBuilder.create().texOffs(0, 28).addBox(-4.0F, -2.0F, -1.0F, 9.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4944F, -4.399F, -2.1147F, 0.0873F, 0.0F, 0.0F));

		PartDefinition Head = Torso.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -7.9F, -6.3F, 8.0F, 6.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 114).addBox(-4.0F, -7.9F, -6.3F, 8.0F, 6.0F, 8.0F, new CubeDeformation(0.25F))
		.texOffs(20, 48).addBox(-4.0F, -1.9F, -2.3F, 8.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -12.1F, -1.7F, -0.9599F, 0.0F, 0.0F));

		PartDefinition Ear3_r1 = Head.addOrReplaceChild("Ear3_r1", CubeListBuilder.create().texOffs(42, 73).mirror().addBox(0.0F, -6.6981F, -0.22F, 0.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.1F, -5.4F, -1.2F, -1.6679F, -0.7009F, 0.5044F));

		PartDefinition Ear2_r1 = Head.addOrReplaceChild("Ear2_r1", CubeListBuilder.create().texOffs(42, 73).addBox(0.0F, -6.6981F, -0.22F, 0.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.1F, -5.4F, -1.2F, -1.6679F, 0.7009F, -0.5044F));

		PartDefinition LowerJaw = Head.addOrReplaceChild("LowerJaw", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.6278F, -2.1397F, -0.0873F, 0.0F, 0.0F));

		PartDefinition SideTeeth2_r1 = LowerJaw.addOrReplaceChild("SideTeeth2_r1", CubeListBuilder.create().texOffs(36, 55).addBox(-2.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.8F, -0.3396F, -2.2238F, 1.5708F, 1.501F, 1.5708F));

		PartDefinition SideTeeth1_r1 = LowerJaw.addOrReplaceChild("SideTeeth1_r1", CubeListBuilder.create().texOffs(36, 54).addBox(-2.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8F, -0.4001F, -2.1189F, 1.5708F, -1.501F, -1.5708F));

		PartDefinition FrontTeeth_r1 = LowerJaw.addOrReplaceChild("FrontTeeth_r1", CubeListBuilder.create().texOffs(92, 12).addBox(-4.0F, -1.0F, 0.0F, 8.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8173F, -4.3375F, 0.2269F, 0.0F, 0.0F));

		PartDefinition LowerJawMain_r1 = LowerJaw.addOrReplaceChild("LowerJawMain_r1", CubeListBuilder.create().texOffs(0, 40).addBox(-4.0F, -0.0212F, -4.2864F, 8.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -0.2711F, -0.0865F, 0.0873F, 0.0F, 0.0F));

		PartDefinition HeadFoliage = Head.addOrReplaceChild("HeadFoliage", CubeListBuilder.create().texOffs(0, 46).addBox(-1.0F, -36.0F, -9.2F, 5.0F, 6.0F, 5.0F, new CubeDeformation(0.1F)), PartPose.offset(0.0F, 28.1F, 2.9F));

		PartDefinition SeaGrass1_r1 = HeadFoliage.addOrReplaceChild("SeaGrass1_r1", CubeListBuilder.create().texOffs(93, 49).addBox(-1.0F, -3.0F, -3.0F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9F, -35.2F, -4.2F, -0.2618F, 0.7069F, -0.0349F));

		PartDefinition Arms = Torso.addOrReplaceChild("Arms", CubeListBuilder.create(), PartPose.offset(0.0F, -11.0F, -2.0F));

		PartDefinition RightArm = Arms.addOrReplaceChild("RightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.6F, 0.1F, 0.1F, -1.7017F, 0.2443F, -0.1896F));

		PartDefinition RightArmTop = RightArm.addOrReplaceChild("RightArmTop", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition shell_coral_r1 = RightArmTop.addOrReplaceChild("shell_coral_r1", CubeListBuilder.create().texOffs(68, 121).addBox(-4.8099F, -4.4255F, 0.1643F, 9.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5997F, 0.999F, -0.6309F, -2.8126F, -0.0904F, 1.7694F));

		PartDefinition shell_coral_r2 = RightArmTop.addOrReplaceChild("shell_coral_r2", CubeListBuilder.create().texOffs(36, 113).addBox(-1.6517F, -0.5783F, -1.407F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(-3.5997F, 0.999F, -0.6309F, -3.134F, 0.043F, 1.7455F));

		PartDefinition RightArmTop_r1 = RightArmTop.addOrReplaceChild("RightArmTop_r1", CubeListBuilder.create().texOffs(80, 43).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9F, 0.9F, -0.2F, 0.0F, 0.0F, 0.0873F));

		PartDefinition Shell2 = RightArmTop.addOrReplaceChild("Shell2", CubeListBuilder.create().texOffs(44, 48).mirror().addBox(-0.8F, -3.0F, -5.0F, 4.0F, 3.0F, 6.0F, new CubeDeformation(-0.2F)).mirror(false)
		.texOffs(52, 73).mirror().addBox(2.8F, -3.0F, -5.0F, 2.0F, 3.0F, 5.0F, new CubeDeformation(-0.2F)).mirror(false)
		.texOffs(77, 9).mirror().addBox(2.8F, -3.0F, -5.0F, 2.0F, 3.0F, 5.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.7F, -0.1F, -1.7F, 2.9979F, 0.0445F, 2.5475F));

		PartDefinition RightArmBottom = RightArm.addOrReplaceChild("RightArmBottom", CubeListBuilder.create(), PartPose.offset(-1.8F, 4.9F, 0.2F));

		PartDefinition RightArmFin_r1 = RightArmBottom.addOrReplaceChild("RightArmFin_r1", CubeListBuilder.create().texOffs(92, 62).addBox(-1.6298F, -2.824F, -0.1099F, 0.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, 2.6F, 1.1F, 0.32F, -1.2426F, -0.2154F));

		PartDefinition RightArmBottom_r1 = RightArmBottom.addOrReplaceChild("RightArmBottom_r1", CubeListBuilder.create().texOffs(76, 73).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.6F, 1.8F, -0.4F, 0.0F, 0.0F, -0.0436F));

		PartDefinition LeftArm = Arms.addOrReplaceChild("LeftArm", CubeListBuilder.create(), PartPose.offsetAndRotation(4.6F, 0.1F, 0.1F, -1.7453F, -0.2443F, -0.1745F));

		PartDefinition LeftArmTop = LeftArm.addOrReplaceChild("LeftArmTop", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition LeftArmTop_r1 = LeftArmTop.addOrReplaceChild("LeftArmTop_r1", CubeListBuilder.create().texOffs(80, 64).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9F, 0.9F, -0.2F, 0.0F, 0.0F, -0.0873F));

		PartDefinition Shell = LeftArmTop.addOrReplaceChild("Shell", CubeListBuilder.create().texOffs(44, 48).addBox(-3.2F, -3.0F, -5.0F, 4.0F, 3.0F, 6.0F, new CubeDeformation(-0.2F))
		.texOffs(52, 73).addBox(-4.8F, -3.0F, -5.0F, 2.0F, 3.0F, 5.0F, new CubeDeformation(-0.2F))
		.texOffs(77, 9).addBox(-4.8F, -3.0F, -5.0F, 2.0F, 3.0F, 5.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.7F, -0.1F, -1.7F, 2.9979F, -0.0445F, -2.5475F));

		PartDefinition shell_coral_r3 = Shell.addOrReplaceChild("shell_coral_r3", CubeListBuilder.create().texOffs(71, 121).addBox(-1.8099F, -4.4255F, 0.1643F, 6.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0997F, -3.901F, 0.0691F, -2.8126F, -0.0904F, 1.7694F));

		PartDefinition LeftArmBottom = LeftArm.addOrReplaceChild("LeftArmBottom", CubeListBuilder.create(), PartPose.offset(1.8F, 4.9F, 0.2F));

		PartDefinition LeftArmFin_r1 = LeftArmBottom.addOrReplaceChild("LeftArmFin_r1", CubeListBuilder.create().texOffs(92, 62).addBox(-0.2536F, -2.8222F, -0.153F, 0.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 2.6F, -0.5F, 0.0548F, 1.188F, -0.0382F));

		PartDefinition LeftArmBottom_r1 = LeftArmBottom.addOrReplaceChild("LeftArmBottom_r1", CubeListBuilder.create().texOffs(16, 80).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.3F, 1.8F, -0.4F, 0.0F, 0.0F, 0.0436F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val = Mth.sin(ageInTicks/6)/6;
		float ve = Mth.sin(ageInTicks/6)/5;
		animateTentacleZ(RightArm,val);
		animateTentacleZ(LeftArm,-val);
		animateTentacleY(Torso,Mth.cos(ageInTicks/4)/5);
		animateTentacleX(LowerJaw,ve +0.2f);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}