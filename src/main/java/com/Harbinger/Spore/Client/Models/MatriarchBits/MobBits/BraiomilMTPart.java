package com.Harbinger.Spore.Client.Models.MatriarchBits.MobBits;// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.builders.*;

public class BraiomilMTPart<T extends LivingEntity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart segment;
	private final ModelPart lungs4;
	private final ModelPart lungs2;
	private final ModelPart tongueM;
	private final ModelPart tongue;
	private final ModelPart tongueM2;
	private final ModelPart tongue2;
	private final ModelPart tongueM3;
	private final ModelPart tongue3;

	public BraiomilMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.lungs4 = this.segment.getChild("lungs4");
		this.lungs2 = this.segment.getChild("lungs2");
		this.tongueM = this.segment.getChild("tongueM");
		this.tongue = this.tongueM.getChild("tongue");
		this.tongueM2 = this.tongue.getChild("tongueM2");
		this.tongue2 = this.tongueM2.getChild("tongue2");
		this.tongueM3 = this.tongue2.getChild("tongueM3");
		this.tongue3 = this.tongueM3.getChild("tongue3");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition lungs4 = segment.addOrReplaceChild("lungs4", CubeListBuilder.create().texOffs(37, 59).mirror().addBox(-2.0F, 1.0F, -1.0F, 6.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(26, 47).mirror().addBox(-1.5F, 1.5F, 1.0F, 5.0F, 10.0F, 2.0F, new CubeDeformation(0.2F)).mirror(false), PartPose.offsetAndRotation(4.25F, -6.0F, 4.0F, 0.1122F, 1.1001F, 0.0922F));

		PartDefinition cube_r1 = lungs4.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(56, 55).addBox(-6.0F, -19.0F, 1.0F, 7.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.25F, 27.0F, 0.0F, 0.0F, 0.0F, 0.3491F));

		PartDefinition cube_r2 = lungs4.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(80, 0).addBox(0.0F, -24.0F, -5.0F, 7.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.25F, 27.0F, 0.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition lungs2 = segment.addOrReplaceChild("lungs2", CubeListBuilder.create().texOffs(37, 59).addBox(-4.0F, 1.0F, -1.0F, 6.0F, 11.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(26, 47).addBox(-3.5F, 1.5F, 1.0F, 5.0F, 10.0F, 2.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-4.25F, -6.0F, 4.0F, 0.1432F, -1.1933F, -0.1092F));

		PartDefinition cube_r3 = lungs2.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(56, 55).addBox(-3.0F, -20.0F, 1.0F, 5.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.25F, 27.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition tongueM = segment.addOrReplaceChild("tongueM", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, -3.0F, -1.0F, 0.0F, 1.1345F, 0.0F));

		PartDefinition tongue = tongueM.addOrReplaceChild("tongue", CubeListBuilder.create().texOffs(0, 25).addBox(-2.0F, -0.5F, -6.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.9599F, 0.0F, 0.0F));

		PartDefinition tongueM2 = tongue.addOrReplaceChild("tongueM2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -6.0F));

		PartDefinition tongue2 = tongueM2.addOrReplaceChild("tongue2", CubeListBuilder.create().texOffs(39, 11).addBox(-1.5F, -0.5F, -6.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.6109F, 0.0F, 0.0F));

		PartDefinition tongueM3 = tongue2.addOrReplaceChild("tongueM3", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -6.0F));

		PartDefinition tongue3 = tongueM3.addOrReplaceChild("tongue3", CubeListBuilder.create().texOffs(42, 0).addBox(-1.0F, -0.5F, -6.0F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.5236F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}
	void animateLungs(ModelPart part,float val){
		part.zScale = (1F  + val);
		part.yScale = (1F + val);
		part.xScale = (1F -  val);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.tongueM.xRot = (Mth.sin(ageInTicks/6)/6);
		this.tongueM2.xRot = tongueM.xRot;
		this.tongueM3.xRot = tongueM.xRot;
		float val = Mth.sin(ageInTicks/10)/10;
		animateLungs(lungs2,val);
		animateLungs(lungs4,val);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}