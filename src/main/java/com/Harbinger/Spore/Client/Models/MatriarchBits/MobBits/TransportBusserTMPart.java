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

public class TransportBusserTMPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart Tail;
	private final ModelPart Tendril5;
	private final ModelPart TendrilEnd5;
	private final ModelPart Tendril4;
	private final ModelPart TendrilEnd4;
	private final ModelPart Tail2;
	private final ModelPart Tail3;
	private final ModelPart Tail4;
	private final ModelPart Claw;
	private final ModelPart Tendrils;
	private final ModelPart Tendril;
	private final ModelPart TendrilEnd;
	private final ModelPart Tendril2;
	private final ModelPart TendrilEnd2;
	private final ModelPart Tendril3;
	private final ModelPart TendrilEnd3;
	private final ModelPart claws;
	private final ModelPart claws2;
	private final ModelPart flower5;

	public TransportBusserTMPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.Tail = this.segment.getChild("Tail");
		this.Tendril5 = this.Tail.getChild("Tendril5");
		this.TendrilEnd5 = this.Tendril5.getChild("TendrilEnd5");
		this.Tendril4 = this.Tail.getChild("Tendril4");
		this.TendrilEnd4 = this.Tendril4.getChild("TendrilEnd4");
		this.Tail2 = this.Tail.getChild("Tail2");
		this.Tail3 = this.Tail2.getChild("Tail3");
		this.Tail4 = this.Tail3.getChild("Tail4");
		this.Claw = this.Tail4.getChild("Claw");
		this.Tendrils = this.Tail3.getChild("Tendrils");
		this.Tendril = this.Tendrils.getChild("Tendril");
		this.TendrilEnd = this.Tendril.getChild("TendrilEnd");
		this.Tendril2 = this.Tendrils.getChild("Tendril2");
		this.TendrilEnd2 = this.Tendril2.getChild("TendrilEnd2");
		this.Tendril3 = this.Tendrils.getChild("Tendril3");
		this.TendrilEnd3 = this.Tendril3.getChild("TendrilEnd3");
		this.claws = this.Tail.getChild("claws");
		this.claws2 = this.Tail.getChild("claws2");
		this.flower5 = this.Tail.getChild("flower5");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition Tail = segment.addOrReplaceChild("Tail", CubeListBuilder.create().texOffs(54, 55).addBox(-3.0F, 0.0F, -1.75F, 6.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0F, 3.0F, 0.9599F, 0.0F, 0.0F));

		PartDefinition Tendril5 = Tail.addOrReplaceChild("Tendril5", CubeListBuilder.create(), PartPose.offsetAndRotation(2.2F, 1.3416F, 1.6707F, 0.1658F, 0.3704F, -2.1391F));

		PartDefinition cube_r1 = Tendril5.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(98, 18).addBox(-5.0F, -2.0F, -1.0F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.5061F, 0.0F));

		PartDefinition TendrilEnd5 = Tendril5.addOrReplaceChild("TendrilEnd5", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.4F, -0.5F, 2.3F, -1.0627F, -0.9633F, 1.1489F));

		PartDefinition cube_r2 = TendrilEnd5.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(86, 102).addBox(-10.0F, -2.0F, -1.0F, 7.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 1.0F, 4.2F, 0.2942F, 0.7353F, 0.4529F));

		PartDefinition cube_r3 = TendrilEnd5.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(98, 28).addBox(-6.0F, -1.0F, -1.0F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.2741F, 0.0F));

		PartDefinition Tendril4 = Tail.addOrReplaceChild("Tendril4", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.1F, 4.0416F, 1.0707F, -0.9913F, 0.2785F, -0.5271F));

		PartDefinition cube_r4 = Tendril4.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(98, 18).addBox(-5.0F, -2.0F, -1.0F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.5061F, 0.0F));

		PartDefinition TendrilEnd4 = Tendril4.addOrReplaceChild("TendrilEnd4", CubeListBuilder.create(), PartPose.offset(-4.0F, 0.0F, 3.1F));

		PartDefinition cube_r5 = TendrilEnd4.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(86, 102).addBox(-10.0F, -2.0F, -1.0F, 7.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, 0.0F, 3.3F, 0.0F, 0.7679F, 0.0F));

		PartDefinition cube_r6 = TendrilEnd4.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(98, 28).addBox(-6.0F, -1.0F, -1.0F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.2741F, 0.0F));

		PartDefinition Tail2 = Tail.addOrReplaceChild("Tail2", CubeListBuilder.create().texOffs(93, 82).addBox(-2.5F, 0.0F, -1.25F, 5.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition Tail3 = Tail2.addOrReplaceChild("Tail3", CubeListBuilder.create().texOffs(93, 92).addBox(-2.5F, 0.0F, -1.25F, 5.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.6981F, 0.0F, 0.0F));

		PartDefinition Tail4 = Tail3.addOrReplaceChild("Tail4", CubeListBuilder.create().texOffs(0, 96).addBox(-1.5F, 0.0F, -1.25F, 4.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 6.0F, 0.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition Claw = Tail4.addOrReplaceChild("Claw", CubeListBuilder.create(), PartPose.offset(0.5F, 9.0F, 0.0F));

		PartDefinition cube_r7 = Claw.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(80, 82).addBox(1.0F, -4.0F, -3.0F, 0.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4451F));

		PartDefinition cube_r8 = Claw.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(28, 80).addBox(1.0F, -4.0F, -3.0F, 0.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.0F, 0.0F, 0.0F, 0.0F, -0.1134F));

		PartDefinition cube_r9 = Claw.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(15, 80).addBox(-1.0F, -4.0F, -3.0F, 0.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3229F));

		PartDefinition Tendrils = Tail3.addOrReplaceChild("Tendrils", CubeListBuilder.create(), PartPose.offsetAndRotation(0.9F, 7.7F, -2.0F, -1.3526F, 0.0F, 0.0F));

		PartDefinition Tendril = Tendrils.addOrReplaceChild("Tendril", CubeListBuilder.create(), PartPose.offset(-3.0F, -1.5584F, 0.4707F));

		PartDefinition cube_r10 = Tendril.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(98, 18).addBox(-5.0F, -2.0F, -1.0F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.5061F, 0.0F));

		PartDefinition TendrilEnd = Tendril.addOrReplaceChild("TendrilEnd", CubeListBuilder.create(), PartPose.offset(-4.0F, 0.0F, 3.1F));

		PartDefinition cube_r11 = TendrilEnd.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(86, 102).addBox(-10.0F, -2.0F, -1.0F, 7.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, 0.0F, 3.3F, 0.0F, 0.7679F, 0.0F));

		PartDefinition cube_r12 = TendrilEnd.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(98, 28).addBox(-6.0F, -1.0F, -1.0F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.2741F, 0.0F));

		PartDefinition Tendril2 = Tendrils.addOrReplaceChild("Tendril2", CubeListBuilder.create(), PartPose.offset(-2.2F, -1.0584F, 3.7707F));

		PartDefinition cube_r13 = Tendril2.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(90, 66).addBox(-5.0F, -2.0F, -1.0F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.3491F, 0.0F));

		PartDefinition TendrilEnd2 = Tendril2.addOrReplaceChild("TendrilEnd2", CubeListBuilder.create(), PartPose.offset(-4.3F, 0.0F, 2.0F));

		PartDefinition cube_r14 = TendrilEnd2.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(101, 102).addBox(-10.0F, -2.0F, -1.0F, 7.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, 0.0F, 1.7F, 0.0F, 2.1468F, 0.0F));

		PartDefinition cube_r15 = TendrilEnd2.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(0, 48).addBox(-6.0F, -1.0F, -1.0F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.8151F, 0.0F));

		PartDefinition Tendril3 = Tendrils.addOrReplaceChild("Tendril3", CubeListBuilder.create().texOffs(98, 23).addBox(-5.0F, -2.0F, -1.0F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3F, -1.5584F, 1.0707F, 0.0F, 2.7053F, 0.0F));

		PartDefinition TendrilEnd3 = Tendril3.addOrReplaceChild("TendrilEnd3", CubeListBuilder.create(), PartPose.offset(-5.2F, 0.0F, -0.2F));

		PartDefinition cube_r16 = TendrilEnd3.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(102, 34).addBox(-10.0F, -2.0F, -1.0F, 7.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6F, 0.0F, -1.2F, 0.0F, -1.4661F, 0.0F));

		PartDefinition cube_r17 = TendrilEnd3.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(98, 31).addBox(-6.0F, -1.0F, -1.0F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.0821F, 0.0F));

		PartDefinition claws = Tail.addOrReplaceChild("claws", CubeListBuilder.create().texOffs(50, 73).addBox(0.0F, 0.0F, -4.0F, 0.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 6.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition claws2 = Tail.addOrReplaceChild("claws2", CubeListBuilder.create().texOffs(65, 73).addBox(0.0F, 0.0F, -4.0F, 0.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition flower5 = Tail.addOrReplaceChild("flower5", CubeListBuilder.create(), PartPose.offsetAndRotation(1.75F, 2.25F, 0.0F, -1.309F, -0.3491F, 0.0F));

		PartDefinition cube_r18 = flower5.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(25, 59).addBox(-6.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition cube_r19 = flower5.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(0, 59).addBox(0.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition cube_r20 = flower5.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(25, 45).addBox(-4.0F, 0.0F, 0.0F, 7.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r21 = flower5.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(25, 38).addBox(-4.0F, 0.0F, -6.0F, 7.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val = Mth.cos(ageInTicks/5)/4;
		animateTentacleX(Tail,val);
		animateTentacleX(Tail2,val);
		animateTentacleX(Tail3,val);
		animateTentacleX(Tail4,val);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}