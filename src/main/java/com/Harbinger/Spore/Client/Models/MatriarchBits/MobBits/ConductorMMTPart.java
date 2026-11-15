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

public class ConductorMMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart Body;
	private final ModelPart Chest;
	private final ModelPart Stomach;
	private final ModelPart CarBattery;
	private final ModelPart RightArm;
	private final ModelPart UpperRightArm;
	private final ModelPart LowerRightArm;
	private final ModelPart Taser;
	private final ModelPart body2;
	private final ModelPart end;
	private final ModelPart straps;
	private final ModelPart pokers;
	private final ModelPart electricity;

	public ConductorMMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.Body = this.segment.getChild("Body");
		this.Chest = this.Body.getChild("Chest");
		this.Stomach = this.Body.getChild("Stomach");
		this.CarBattery = this.Body.getChild("CarBattery");
		this.RightArm = this.segment.getChild("RightArm");
		this.UpperRightArm = this.RightArm.getChild("UpperRightArm");
		this.LowerRightArm = this.RightArm.getChild("LowerRightArm");
		this.Taser = this.LowerRightArm.getChild("Taser");
		this.body2 = this.Taser.getChild("body2");
		this.end = this.Taser.getChild("end");
		this.straps = this.Taser.getChild("straps");
		this.pokers = this.Taser.getChild("pokers");
		this.electricity = this.pokers.getChild("electricity");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition Body = segment.addOrReplaceChild("Body", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.5333F, 14.4667F, 0.2333F, 0.0F, 1.2217F, 0.0F));

		PartDefinition Chest = Body.addOrReplaceChild("Chest", CubeListBuilder.create().texOffs(122, 14).addBox(-5.0F, -21.1F, -4.3F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(122, 19).addBox(1.0F, -23.0F, -4.9F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0333F, 8.0333F, -0.2333F));

		PartDefinition Petal_r1 = Chest.addOrReplaceChild("Petal_r1", CubeListBuilder.create().texOffs(-7, 91).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4F, -28.0F, -0.5F, -0.0866F, 0.3128F, 0.0125F));

		PartDefinition Petal_r2 = Chest.addOrReplaceChild("Petal_r2", CubeListBuilder.create().texOffs(-7, 91).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.4F, -24.0F, -4.5F, 0.5889F, 0.1153F, -0.1581F));

		PartDefinition ChestSuit_r1 = Chest.addOrReplaceChild("ChestSuit_r1", CubeListBuilder.create().texOffs(0, 14).addBox(-4.5F, -3.5F, -3.5F, 9.0F, 6.0F, 7.0F, new CubeDeformation(0.1F))
		.texOffs(0, 0).addBox(-4.5F, -3.5F, -3.5F, 9.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -24.7F, -1.7F, 0.3491F, 0.0F, 0.0F));

		PartDefinition Stomach = Body.addOrReplaceChild("Stomach", CubeListBuilder.create(), PartPose.offset(0.0333F, 8.0333F, -0.2333F));

		PartDefinition Petal_r3 = Stomach.addOrReplaceChild("Petal_r3", CubeListBuilder.create().texOffs(-7, 91).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.1F, -19.5F, 2.5F, -0.1862F, -0.0819F, 0.5486F));

		PartDefinition Petal_r4 = Stomach.addOrReplaceChild("Petal_r4", CubeListBuilder.create().texOffs(-7, 99).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6F, -17.5F, 2.2F, -0.3466F, 0.0961F, -0.2544F));

		PartDefinition Petal_r5 = Stomach.addOrReplaceChild("Petal_r5", CubeListBuilder.create().texOffs(-7, 98).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6F, -18.0F, -3.5F, 0.5911F, 0.1266F, 0.3156F));

		PartDefinition StomachSuit_r1 = Stomach.addOrReplaceChild("StomachSuit_r1", CubeListBuilder.create().texOffs(28, 27).addBox(-4.0F, -2.5F, -3.0F, 8.0F, 6.0F, 6.0F, new CubeDeformation(0.1F))
		.texOffs(0, 27).addBox(-4.0F, -3.5F, -3.0F, 8.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -18.9F, -0.2F, 0.1047F, 0.0F, 0.0F));

		PartDefinition CarBattery = Body.addOrReplaceChild("CarBattery", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Petal_r6 = CarBattery.addOrReplaceChild("Petal_r6", CubeListBuilder.create().texOffs(-7, 99).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5667F, -14.4667F, 4.9667F, -0.5694F, 0.8928F, -0.6823F));

		PartDefinition Wire_r1 = CarBattery.addOrReplaceChild("Wire_r1", CubeListBuilder.create().texOffs(89, 108).addBox(-3.5F, -3.5F, -2.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F))
		.texOffs(97, 111).addBox(-3.5F, -3.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(97, 111).addBox(2.5F, -3.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(82, 90).addBox(-5.5F, -0.5F, -9.0F, 11.0F, 1.0F, 12.0F, new CubeDeformation(-0.2F))
		.texOffs(101, 104).addBox(-4.5F, -2.5F, -2.0F, 9.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -15.5F, 3.5F, 0.2986F, -0.0651F, 0.2084F));

		PartDefinition BatteryStrap_r1 = CarBattery.addOrReplaceChild("BatteryStrap_r1", CubeListBuilder.create().texOffs(28, 104).addBox(-5.5F, -0.5F, -9.0F, 11.0F, 1.0F, 12.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5F, -19.5F, -0.75F, 0.4732F, 0.0971F, 0.1359F));

		PartDefinition BatteryStrap_r2 = CarBattery.addOrReplaceChild("BatteryStrap_r2", CubeListBuilder.create().texOffs(36, 90).addBox(-5.5F, -0.5F, -9.0F, 11.0F, 1.0F, 12.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5F, -19.5F, 0.0F, 0.2783F, 0.1274F, -0.4185F));

		PartDefinition BatteryStrap_r3 = CarBattery.addOrReplaceChild("BatteryStrap_r3", CubeListBuilder.create().texOffs(36, 90).addBox(-5.5F, -0.5F, -9.0F, 11.0F, 1.0F, 12.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5F, -15.5F, 3.0F, 0.2783F, 0.1274F, -0.4185F));

		PartDefinition RightArm = segment.addOrReplaceChild("RightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.5F, -3.7F, 2.9F, 1.202F, 0.9269F, 1.271F));

		PartDefinition UpperRightArm = RightArm.addOrReplaceChild("UpperRightArm", CubeListBuilder.create().texOffs(54, 51).addBox(-9.0F, -30.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.2F))
		.texOffs(70, 35).addBox(-9.0F, -30.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.3F)), PartPose.offset(5.0F, 29.0F, 0.0F));

		PartDefinition Petal_r7 = UpperRightArm.addOrReplaceChild("Petal_r7", CubeListBuilder.create().texOffs(-7, 99).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.1F, -26.8F, 0.9F, -0.3319F, 0.1012F, -0.1996F));

		PartDefinition RightShoulderSuit_r1 = UpperRightArm.addOrReplaceChild("RightShoulderSuit_r1", CubeListBuilder.create().texOffs(104, 63).addBox(-3.5F, -1.0F, -3.5F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.75F, -27.0F, 0.5F, 0.0652F, -0.0503F, 0.2051F));

		PartDefinition RightShoulderSuit_r2 = UpperRightArm.addOrReplaceChild("RightShoulderSuit_r2", CubeListBuilder.create().texOffs(104, 72).addBox(-3.5F, -1.0F, -3.5F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.75F, -25.0F, 0.0F, -0.1201F, 0.2815F, -0.4097F));

		PartDefinition RightShoulderSuit_r3 = UpperRightArm.addOrReplaceChild("RightShoulderSuit_r3", CubeListBuilder.create().texOffs(104, 46).addBox(-3.5F, -1.0F, -3.5F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.75F, -25.0F, 0.25F, 0.0F, 0.3054F, 0.0F));

		PartDefinition LowerRightArm = RightArm.addOrReplaceChild("LowerRightArm", CubeListBuilder.create().texOffs(56, 11).addBox(-2.0F, -0.25F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(72, 11).addBox(-2.0F, 0.75F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.1F)), PartPose.offset(-2.0F, 6.75F, 0.0F));

		PartDefinition Petal_r8 = LowerRightArm.addOrReplaceChild("Petal_r8", CubeListBuilder.create().texOffs(-7, 91).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9F, 2.95F, -0.9F, 0.203F, -0.0367F, 0.0278F));

		PartDefinition Taser = LowerRightArm.addOrReplaceChild("Taser", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.2F, 10.95F, -0.9F, 0.0F, 1.5708F, -1.5708F));

		PartDefinition body2 = Taser.addOrReplaceChild("body2", CubeListBuilder.create().texOffs(98, 114).addBox(-3.0F, -3.0F, 2.0F, 4.0F, 3.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition end = Taser.addOrReplaceChild("end", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r1 = end.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(92, 125).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -1.5F, 13.5F, 0.0F, 0.0F, 0.7854F));

		PartDefinition straps = Taser.addOrReplaceChild("straps", CubeListBuilder.create().texOffs(76, 117).addBox(-3.5F, -3.25F, 4.25F, 5.0F, 8.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(76, 117).addBox(-3.5F, -3.25F, 8.25F, 5.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition pokers = Taser.addOrReplaceChild("pokers", CubeListBuilder.create().texOffs(69, 120).addBox(-2.8F, -2.5F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(70, 124).addBox(-0.2F, -2.5F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r2 = pokers.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(63, 121).addBox(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-2.5F, -1.5F, 0.5F, 0.0F, -0.3316F, 0.0F));

		PartDefinition cube_r3 = pokers.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(64, 125).addBox(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5F, -1.5F, 0.5F, 0.0F, 0.3316F, 0.0F));

		PartDefinition electricity = pokers.addOrReplaceChild("electricity", CubeListBuilder.create().texOffs(54, 94).addBox(-3.0F, 0.0F, -3.0F, 3.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, -1.5F, 0.5F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animateTentacleX(RightArm,Mth.sin(ageInTicks/6)/5);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}