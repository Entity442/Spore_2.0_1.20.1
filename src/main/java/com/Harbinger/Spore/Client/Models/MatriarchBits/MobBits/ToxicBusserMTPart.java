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

public class ToxicBusserMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart Tail;
	private final ModelPart Tail2;
	private final ModelPart Tail3;
	private final ModelPart SubHole2;
	private final ModelPart SubHole1Stinger2;
	private final ModelPart Tail4;
	private final ModelPart StingerHole;
	private final ModelPart MainHole;
	private final ModelPart SideStingers;
	private final ModelPart MainStinger;
	private final ModelPart SubHole1;
	private final ModelPart SubHole1Stinger;
	private final ModelPart claws;
	private final ModelPart claws2;
	private final ModelPart flower5;

	public ToxicBusserMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.Tail = this.segment.getChild("Tail");
		this.Tail2 = this.Tail.getChild("Tail2");
		this.Tail3 = this.Tail2.getChild("Tail3");
		this.SubHole2 = this.Tail3.getChild("SubHole2");
		this.SubHole1Stinger2 = this.SubHole2.getChild("SubHole1Stinger2");
		this.Tail4 = this.Tail3.getChild("Tail4");
		this.StingerHole = this.Tail4.getChild("StingerHole");
		this.MainHole = this.StingerHole.getChild("MainHole");
		this.SideStingers = this.MainHole.getChild("SideStingers");
		this.MainStinger = this.MainHole.getChild("MainStinger");
		this.SubHole1 = this.StingerHole.getChild("SubHole1");
		this.SubHole1Stinger = this.SubHole1.getChild("SubHole1Stinger");
		this.claws = this.Tail.getChild("claws");
		this.claws2 = this.Tail.getChild("claws2");
		this.flower5 = this.Tail.getChild("flower5");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition Tail = segment.addOrReplaceChild("Tail", CubeListBuilder.create().texOffs(32, 0).addBox(-3.0F, 0.0F, -1.75F, 6.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0F, 3.0F, 0.9599F, 0.0F, 0.0F));

		PartDefinition Tail2 = Tail.addOrReplaceChild("Tail2", CubeListBuilder.create().texOffs(52, 0).addBox(-2.5F, 0.0F, -1.25F, 5.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition Tail3 = Tail2.addOrReplaceChild("Tail3", CubeListBuilder.create().texOffs(52, 0).addBox(-2.5F, 0.0F, -1.25F, 5.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.6981F, 0.0F, 0.0F));

		PartDefinition SubHole2 = Tail3.addOrReplaceChild("SubHole2", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.5F, 3.6155F, 0.4664F, -0.1745F, 0.0F, 0.0F));

		PartDefinition Center_r1 = SubHole2.addOrReplaceChild("Center_r1", CubeListBuilder.create().texOffs(74, 20).mirror().addBox(-1.0F, 0.0F, -2.0F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6345F, 0.5336F, 0.0F, 0.0F, 0.8029F));

		PartDefinition BackWall_r1 = SubHole2.addOrReplaceChild("BackWall_r1", CubeListBuilder.create().texOffs(5, 2).mirror().addBox(-1.5F, -1.5F, -0.25F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0651F, 0.406F, 1.0012F, 0.2996F, -0.3249F, 0.8729F));

		PartDefinition FrontWall_r1 = SubHole2.addOrReplaceChild("FrontWall_r1", CubeListBuilder.create().texOffs(5, 2).mirror().addBox(-1.5F, -2.5F, -0.5F, 3.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.9329F, -0.2966F, -1.0562F, -0.2506F, 0.0873F, 0.828F));

		PartDefinition ExternalWall_r1 = SubHole2.addOrReplaceChild("ExternalWall_r1", CubeListBuilder.create().texOffs(6, 1).mirror().addBox(-0.5F, -2.5F, -1.5F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5598F, -0.7299F, 0.2836F, 0.0215F, -0.2139F, 0.9375F));

		PartDefinition SubHole1Stinger2 = SubHole2.addOrReplaceChild("SubHole1Stinger2", CubeListBuilder.create().texOffs(79, 17).mirror().addBox(-1.0F, -3.6F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.8713F, 2.6041F, 0.0938F, 0.0F, 0.6109F, 0.8029F));

		PartDefinition StingerPlane_r1 = SubHole1Stinger2.addOrReplaceChild("StingerPlane_r1", CubeListBuilder.create().texOffs(79, 22).mirror().addBox(-0.5F, -1.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.2F, 0.0F, 0.0F, 2.3562F, 0.0F));

		PartDefinition StingerPlane_r2 = SubHole1Stinger2.addOrReplaceChild("StingerPlane_r2", CubeListBuilder.create().texOffs(81, 22).mirror().addBox(-0.5F, 1.3F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(81, 18).mirror().addBox(-0.5F, -0.2F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -1.1F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Tail4 = Tail3.addOrReplaceChild("Tail4", CubeListBuilder.create().texOffs(52, 0).addBox(-1.5F, 0.0F, -1.25F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 6.0F, 0.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition StingerHole = Tail4.addOrReplaceChild("StingerHole", CubeListBuilder.create().texOffs(-4, 1).addBox(-1.5F, 6.0F, -1.75F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, 0.0F));

		PartDefinition BottomSegment_r1 = StingerHole.addOrReplaceChild("BottomSegment_r1", CubeListBuilder.create().texOffs(-1, 4).addBox(-2.0F, -5.5F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.49F, 7.5524F, -1.4501F, -0.1309F, 0.0F, 0.0F));

		PartDefinition TopSegment_r1 = StingerHole.addOrReplaceChild("TopSegment_r1", CubeListBuilder.create().texOffs(-1, 4).addBox(-1.99F, -5.5F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 7.5524F, 1.9501F, 0.1309F, 0.0F, 0.0F));

		PartDefinition MainHole = StingerHole.addOrReplaceChild("MainHole", CubeListBuilder.create().texOffs(77, 20).addBox(-3.25F, 2.0F, -0.75F, 4.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(2.25F, 7.2898F, 0.4109F));

		PartDefinition EastWall_r1 = MainHole.addOrReplaceChild("EastWall_r1", CubeListBuilder.create().texOffs(2, -1).addBox(-1.0F, -2.0038F, -1.4128F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0873F, 0.0F, -0.4363F));

		PartDefinition NorthWall_r1 = MainHole.addOrReplaceChild("NorthWall_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -3.0F, -1.0F, 5.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.75F, 0.7064F, -1.4981F, -0.0873F, 0.0F, 0.0F));

		PartDefinition SouthWall_r1 = MainHole.addOrReplaceChild("SouthWall_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -2.0F, -1.0F, 5.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.75F, 0.7064F, 1.6762F, 0.0873F, 0.2182F, 0.0F));

		PartDefinition WestWall_r1 = MainHole.addOrReplaceChild("WestWall_r1", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-1.0F, -2.5F, -2.5F, 2.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-3.7121F, 0.4549F, 0.0436F, -0.0011F, 0.0608F, 0.2747F));

		PartDefinition SideStingers = MainHole.addOrReplaceChild("SideStingers", CubeListBuilder.create(), PartPose.offset(-2.0F, 1.0F, 0.4281F));

		PartDefinition Stinger_r1 = SideStingers.addOrReplaceChild("Stinger_r1", CubeListBuilder.create().texOffs(105, 5).mirror().addBox(-0.5F, -2.0F, -1.75F, 0.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, -0.4193F, 0.8413F, -0.5389F));

		PartDefinition Stinger_r2 = SideStingers.addOrReplaceChild("Stinger_r2", CubeListBuilder.create().texOffs(105, -3).addBox(-0.25F, -2.0F, -1.5F, 0.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.0F, -0.4281F, 2.8245F, -0.7798F, -2.7049F));

		PartDefinition MainStinger = MainHole.addOrReplaceChild("MainStinger", CubeListBuilder.create().texOffs(79, 17).addBox(-1.0F, 1.5F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.7559F, 0.0F, -0.0541F, 0.0F, 0.2182F, 0.0F));

		PartDefinition StingerPlane_r3 = MainStinger.addOrReplaceChild("StingerPlane_r3", CubeListBuilder.create().texOffs(89, 22).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.3F, 0.0F, 0.0F, 2.3562F, 0.0F));

		PartDefinition StingerPlane_r4 = MainStinger.addOrReplaceChild("StingerPlane_r4", CubeListBuilder.create().texOffs(89, 22).addBox(-0.5F, 1.3F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(81, 18).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition SubHole1 = StingerHole.addOrReplaceChild("SubHole1", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Center_r2 = SubHole1.addOrReplaceChild("Center_r2", CubeListBuilder.create().texOffs(74, 20).addBox(-2.0F, 0.0F, -1.0F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5F, 5.25F, 0.0F, 0.0F, 0.0F, -0.8029F));

		PartDefinition FrontWall_r2 = SubHole1.addOrReplaceChild("FrontWall_r2", CubeListBuilder.create().texOffs(5, 2).addBox(-1.5F, -0.5F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0671F, 4.3189F, -0.4103F, -0.4932F, 0.1357F, -1.1254F));

		PartDefinition BackWall_r2 = SubHole1.addOrReplaceChild("BackWall_r2", CubeListBuilder.create().texOffs(5, 2).addBox(-2.0F, -2.5F, -0.5F, 3.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.399F, 4.035F, 1.3463F, 0.2868F, 0.5085F, -0.7077F));

		PartDefinition ExternalWall_r2 = SubHole1.addOrReplaceChild("ExternalWall_r2", CubeListBuilder.create().texOffs(5, 0).addBox(-0.5F, -2.5F, -1.5F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5598F, 3.8856F, 0.25F, 0.014F, 0.2665F, -0.8121F));

		PartDefinition SubHole1Stinger = SubHole1.addOrReplaceChild("SubHole1Stinger", CubeListBuilder.create().texOffs(79, 17).addBox(-1.0F, -3.6F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(4.8714F, 7.2196F, 0.4397F, 0.0F, 0.6109F, -0.8029F));

		PartDefinition StingerPlane_r5 = SubHole1Stinger.addOrReplaceChild("StingerPlane_r5", CubeListBuilder.create().texOffs(79, 22).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.2F, 0.0F, 0.0F, 2.3562F, 0.0F));

		PartDefinition StingerPlane_r6 = SubHole1Stinger.addOrReplaceChild("StingerPlane_r6", CubeListBuilder.create().texOffs(81, 22).addBox(-0.5F, 1.3F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(81, 18).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.1F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition claws = Tail.addOrReplaceChild("claws", CubeListBuilder.create().texOffs(96, -6).addBox(0.0F, 0.0F, -4.0F, 0.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 6.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition claws2 = Tail.addOrReplaceChild("claws2", CubeListBuilder.create().texOffs(114, -7).addBox(0.0F, 0.0F, -4.0F, 0.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition flower5 = Tail.addOrReplaceChild("flower5", CubeListBuilder.create(), PartPose.offsetAndRotation(1.75F, 2.25F, 0.0F, -1.309F, -0.3491F, 0.0F));

		PartDefinition cube_r1 = flower5.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(74, 6).addBox(-6.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition cube_r2 = flower5.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(74, 6).addBox(0.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition cube_r3 = flower5.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(74, 0).addBox(-4.0F, 0.0F, 0.0F, 7.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r4 = flower5.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(74, 0).addBox(-4.0F, 0.0F, -6.0F, 7.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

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