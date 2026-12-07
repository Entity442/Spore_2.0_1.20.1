package com.Harbinger.Spore.Client.Models.MatriarchBits.MobBits;// Made with Blockbench 5.2.4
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

public class PteroMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart neck1;
	private final ModelPart neck2;
	private final ModelPart neck3;
	private final ModelPart Head;
	private final ModelPart headLeft;
	private final ModelPart RLowerFang;
	private final ModelPart upperFamg;
	private final ModelPart headTumors;
	private final ModelPart headCrown;
	private final ModelPart headFungus;
	private final ModelPart headRight;
	private final ModelPart upperFang;
	private final ModelPart lowerFang;

	public PteroMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.neck1 = this.segment.getChild("neck1");
		this.neck2 = this.neck1.getChild("neck2");
		this.neck3 = this.neck2.getChild("neck3");
		this.Head = this.neck3.getChild("Head");
		this.headLeft = this.Head.getChild("headLeft");
		this.RLowerFang = this.headLeft.getChild("RLowerFang");
		this.upperFamg = this.headLeft.getChild("upperFamg");
		this.headTumors = this.headLeft.getChild("headTumors");
		this.headCrown = this.headLeft.getChild("headCrown");
		this.headFungus = this.headLeft.getChild("headFungus");
		this.headRight = this.Head.getChild("headRight");
		this.upperFang = this.headRight.getChild("upperFang");
		this.lowerFang = this.headRight.getChild("lowerFang");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition neck1 = segment.addOrReplaceChild("neck1", CubeListBuilder.create().texOffs(62, 190).addBox(-5.0F, -1.25F, -7.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, 3.0F, 3.0999F, 0.0643F, -3.0826F));

		PartDefinition spine_r1 = neck1.addOrReplaceChild("spine_r1", CubeListBuilder.create().texOffs(232, 16).addBox(-1.0F, -0.5F, -5.5F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8309F, -1.2067F, -2.4548F, -0.0919F, -0.096F, -0.0043F));

		PartDefinition neck2 = neck1.addOrReplaceChild("neck2", CubeListBuilder.create().texOffs(186, 28).addBox(-3.2392F, -13.3259F, -3.7057F, 7.0F, 16.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(74, 92).addBox(-0.8202F, -13.4971F, 1.7669F, 2.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2608F, 2.7904F, -6.9717F, 0.6109F, 0.0F, -0.0436F));

		PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.9885F, -10.8046F, -2.4557F, 0.1309F, 0.0F, 0.0436F));

		PartDefinition spine_r2 = neck3.addOrReplaceChild("spine_r2", CubeListBuilder.create().texOffs(94, 190).addBox(-1.0F, -6.0F, -12.0F, 2.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -1.8279F, 5.6056F, 0.0873F, 0.0F, 0.0F));

		PartDefinition base_r1 = neck3.addOrReplaceChild("base_r1", CubeListBuilder.create().texOffs(54, 138).addBox(-0.5F, -7.0F, -15.0F, 6.0F, 7.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7467F, 0.1527F, 5.0F, 0.0F, 0.0F, 0.1309F));

		PartDefinition Head = neck3.addOrReplaceChild("Head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, -2.0F, -9.0F, -0.48F, 0.0F, 0.0F));

		PartDefinition headLeft = Head.addOrReplaceChild("headLeft", CubeListBuilder.create().texOffs(146, 31).addBox(-8.0F, -7.0F, -12.0F, 8.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(150, 55).addBox(-8.0F, -7.0F, -12.0F, 8.0F, 12.0F, 12.0F, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.1309F, 0.0F));

		PartDefinition RLowerFang = headLeft.addOrReplaceChild("RLowerFang", CubeListBuilder.create().texOffs(168, 237).addBox(-1.0F, -1.0F, -2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4655F, 3.7925F, -12.4752F, 0.3331F, 0.0225F, -0.5232F));

		PartDefinition plane2_r1 = RLowerFang.addOrReplaceChild("plane2_r1", CubeListBuilder.create().texOffs(118, 178).addBox(-3.0F, 1.0F, -10.0F, 7.0F, 0.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3141F, 0.2595F, 0.1355F));

		PartDefinition upperFamg = headLeft.addOrReplaceChild("upperFamg", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.4655F, -3.7641F, -11.4752F, -0.3331F, 0.0225F, 0.5232F));

		PartDefinition plane4_r1 = upperFamg.addOrReplaceChild("plane4_r1", CubeListBuilder.create().texOffs(226, 8).addBox(-2.0F, -1.0F, -6.0F, 5.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.2476F, -0.2724F, -0.5027F));

		PartDefinition plane3_r1 = upperFamg.addOrReplaceChild("plane3_r1", CubeListBuilder.create().texOffs(226, 0).addBox(-2.0F, -1.0F, -6.0F, 5.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.3141F, 0.2595F, -0.1355F));

		PartDefinition headTumors = headLeft.addOrReplaceChild("headTumors", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.4486F, 3.504F, -1.115F, -0.3054F, -0.6981F, 0.0F));

		PartDefinition Tumor_r1 = headTumors.addOrReplaceChild("Tumor_r1", CubeListBuilder.create().texOffs(56, 102).addBox(1.5F, -1.5F, -2.75F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-2.5569F, 3.0453F, 1.0957F, 0.3312F, 0.6681F, -0.7794F));

		PartDefinition Tumor_r2 = headTumors.addOrReplaceChild("Tumor_r2", CubeListBuilder.create().texOffs(156, 178).addBox(-2.75F, -2.5F, -2.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3875F, -3.383F, -2.3347F, 0.6625F, 0.0949F, 0.6994F));

		PartDefinition Tumor_r3 = headTumors.addOrReplaceChild("Tumor_r3", CubeListBuilder.create().texOffs(208, 169).addBox(-2.0F, -3.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8667F, -1.3456F, 0.831F, 0.9163F, 0.5236F, 0.0F));

		PartDefinition headCrown = headLeft.addOrReplaceChild("headCrown", CubeListBuilder.create(), PartPose.offset(-5.6291F, -7.2748F, -3.1346F));

		PartDefinition Petal4_r1 = headCrown.addOrReplaceChild("Petal4_r1", CubeListBuilder.create().texOffs(-7, 0).addBox(-2.0F, -1.0F, -4.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.8861F, -0.5245F, 0.0399F, 0.1745F, 0.0F, 0.4363F));

		PartDefinition Petal3_r1 = headCrown.addOrReplaceChild("Petal3_r1", CubeListBuilder.create().texOffs(-7, 7).addBox(-6.0F, -2.0F, -4.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6315F, 1.4073F, 0.0399F, 0.263F, -0.1603F, -0.1693F));

		PartDefinition Petal2_r1 = headCrown.addOrReplaceChild("Petal2_r1", CubeListBuilder.create().texOffs(-7, 0).addBox(-4.0F, 0.0F, -4.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1139F, -0.5245F, -3.9601F, -0.4363F, 0.0F, 0.0F));

		PartDefinition Petal1_r1 = headCrown.addOrReplaceChild("Petal1_r1", CubeListBuilder.create().texOffs(-7, 7).addBox(-4.0F, 0.0F, -5.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1139F, -0.5245F, 4.0399F, 0.3838F, 0.2129F, -0.4821F));

		PartDefinition headFungus = headLeft.addOrReplaceChild("headFungus", CubeListBuilder.create(), PartPose.offset(-9.2871F, 1.175F, -7.9201F));

		PartDefinition Fungus_r1 = headFungus.addOrReplaceChild("Fungus_r1", CubeListBuilder.create().texOffs(-7, 0).addBox(-2.5F, 7.25F, -11.25F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.8685F, -4.5866F, -1.9219F, 0.7634F, 0.1482F, 0.7943F));

		PartDefinition Fungus_r2 = headFungus.addOrReplaceChild("Fungus_r2", CubeListBuilder.create().texOffs(-7, 14).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5593F, -2.2108F, -2.1025F, -0.2664F, -0.4504F, 0.3859F));

		PartDefinition Fungus_r3 = headFungus.addOrReplaceChild("Fungus_r3", CubeListBuilder.create().texOffs(-7, 0).addBox(-5.5F, 0.0F, -10.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5575F, 2.8681F, -0.7511F, -0.3667F, 0.5152F, -0.3599F));

		PartDefinition Fungus_r4 = headFungus.addOrReplaceChild("Fungus_r4", CubeListBuilder.create().texOffs(-7, 7).addBox(-4.5F, -1.0F, -1.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, 2.7892F, -2.1025F, -0.3719F, -0.2779F, -0.4546F));

		PartDefinition headRight = Head.addOrReplaceChild("headRight", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.1309F, 0.0F));

		PartDefinition cube_r1 = headRight.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(28, 200).addBox(-2.0F, 0.0F, -6.5F, 2.0F, 7.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -2.0F, -4.5F, 0.0F, 0.0F, 0.0873F));

		PartDefinition cube_r2 = headRight.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(122, 205).addBox(-2.0F, -5.0F, -5.4926F, 2.0F, 5.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -2.0F, -3.5F, 0.0F, 0.0F, -0.2182F));

		PartDefinition upperFang = headRight.addOrReplaceChild("upperFang", CubeListBuilder.create().texOffs(232, 118).addBox(-2.0F, -2.0F, -2.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6875F, -3.1014F, -10.1472F, -0.3568F, -0.2048F, 0.0757F));

		PartDefinition plane2_r2 = upperFang.addOrReplaceChild("plane2_r2", CubeListBuilder.create().texOffs(80, 178).addBox(-4.0F, 1.0F, -10.0F, 7.0F, 0.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.035F, -0.2595F, -0.1355F));

		PartDefinition plane1_r1 = upperFang.addOrReplaceChild("plane1_r1", CubeListBuilder.create().texOffs(202, 19).addBox(-4.0F, -1.0F, -7.0F, 6.0F, 0.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.2618F, 0.0F));

		PartDefinition lowerFang = headRight.addOrReplaceChild("lowerFang", CubeListBuilder.create().texOffs(168, 230).addBox(-3.0F, -1.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2546F, 4.1443F, -10.7065F, -0.0666F, -0.273F, -0.8292F));

		PartDefinition plane2_r3 = lowerFang.addOrReplaceChild("plane2_r3", CubeListBuilder.create().texOffs(34, 179).mirror().addBox(0.0F, -4.0F, -12.0F, 0.0F, 7.0F, 14.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.035F, -0.2595F, -0.1355F));

		PartDefinition plane1_r2 = lowerFang.addOrReplaceChild("plane1_r2", CubeListBuilder.create().texOffs(204, 102).mirror().addBox(-1.0F, -2.0F, -10.0F, 0.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0285F, 0.1278F, -0.22F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val1 = Mth.cos(ageInTicks/7)/6;
		float val2 = Mth.sin(ageInTicks/5)/7;
		float val3 = Mth.cos(ageInTicks/5)/6;
		float val4 = Mth.sin(ageInTicks/6)/6;
		animateTentacleY(headLeft,val1);
		animateTentacleY(headRight,-val1);
		animateTumor(headTumors,val4);
		animateTentacleY(upperFamg,val3);
		animateTentacleY(RLowerFang,val2);
		animateTentacleY(upperFang,-val2);
		animateTentacleX(lowerFang,-val4);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}