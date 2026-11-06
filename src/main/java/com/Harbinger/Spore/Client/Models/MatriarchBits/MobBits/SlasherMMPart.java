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

public class SlasherMMPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart segment;
	private final ModelPart Marm;
	private final ModelPart MarmJoint;
	private final ModelPart MArm2;
	private final ModelPart MarmJoint2;
	private final ModelPart clump;
	private final ModelPart tumors;
	private final ModelPart spikes;
	private final ModelPart thorn2;
	private final ModelPart thorn3;
	private final ModelPart thorn4;
	private final ModelPart thorn5;
	private final ModelPart thorn6;
	private final ModelPart thorn7;
	private final ModelPart thorn8;
	private final ModelPart thorn9;
	private final ModelPart thorn10;
	private final ModelPart thorn11;
	private final ModelPart thorn12;

	public SlasherMMPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.Marm = this.segment.getChild("Marm");
		this.MarmJoint = this.Marm.getChild("MarmJoint");
		this.MArm2 = this.MarmJoint.getChild("MArm2");
		this.MarmJoint2 = this.MArm2.getChild("MarmJoint2");
		this.clump = this.MarmJoint2.getChild("clump");
		this.tumors = this.clump.getChild("tumors");
		this.spikes = this.clump.getChild("spikes");
		this.thorn2 = this.spikes.getChild("thorn2");
		this.thorn3 = this.spikes.getChild("thorn3");
		this.thorn4 = this.spikes.getChild("thorn4");
		this.thorn5 = this.spikes.getChild("thorn5");
		this.thorn6 = this.spikes.getChild("thorn6");
		this.thorn7 = this.spikes.getChild("thorn7");
		this.thorn8 = this.spikes.getChild("thorn8");
		this.thorn9 = this.spikes.getChild("thorn9");
		this.thorn10 = this.spikes.getChild("thorn10");
		this.thorn11 = this.spikes.getChild("thorn11");
		this.thorn12 = this.spikes.getChild("thorn12");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition Marm = segment.addOrReplaceChild("Marm", CubeListBuilder.create(), PartPose.offsetAndRotation(5.0F, -2.0F, 0.0F, 0.293F, 1.4424F, 2.0023F));

		PartDefinition MarmJoint = Marm.addOrReplaceChild("MarmJoint", CubeListBuilder.create().texOffs(58, 8).addBox(-2.0F, -3.0F, -1.75F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(50, 47).addBox(-1.5F, -14.0F, -1.0F, 3.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, -1.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition MArm2 = MarmJoint.addOrReplaceChild("MArm2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -14.0F, 1.0F, -0.5672F, 0.0F, 0.0F));

		PartDefinition MarmJoint2 = MArm2.addOrReplaceChild("MarmJoint2", CubeListBuilder.create().texOffs(17, 18).addBox(-1.5F, -1.5F, -13.0F, 3.0F, 3.0F, 13.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0436F, 0.0F, 0.0F));

		PartDefinition clump = MarmJoint2.addOrReplaceChild("clump", CubeListBuilder.create().texOffs(0, 16).addBox(-2.5F, -2.5F, -5.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -13.0F));

		PartDefinition tumors = clump.addOrReplaceChild("tumors", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -2.5F));

		PartDefinition cube_r1 = tumors.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(21, 75).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, 1.0F, -0.5672F, -1.2217F, -0.5236F));

		PartDefinition cube_r2 = tumors.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(21, 75).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 1.0F, 1.0F, 0.6545F, -0.6109F, -0.5672F));

		PartDefinition cube_r3 = tumors.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(20, 74).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.9599F, 0.3054F, 0.5236F));

		PartDefinition cube_r4 = tumors.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(22, 76).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.5672F, -0.48F, 0.6545F));

		PartDefinition spikes = clump.addOrReplaceChild("spikes", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition thorn2 = spikes.addOrReplaceChild("thorn2", CubeListBuilder.create().texOffs(0, 16).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -2.5F));

		PartDefinition cube_r5 = thorn2.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(3, 17).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r6 = thorn2.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(3, 17).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition thorn3 = spikes.addOrReplaceChild("thorn3", CubeListBuilder.create().texOffs(0, 16).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -1.0F, -2.5F, 0.48F, 0.3054F, -0.5236F));

		PartDefinition cube_r7 = thorn3.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(3, 17).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r8 = thorn3.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(3, 17).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition thorn4 = spikes.addOrReplaceChild("thorn4", CubeListBuilder.create().texOffs(0, 16).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 0.0F, -2.5F, 0.5672F, -0.8727F, 1.7453F));

		PartDefinition cube_r9 = thorn4.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(3, 17).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r10 = thorn4.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(3, 17).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition thorn5 = spikes.addOrReplaceChild("thorn5", CubeListBuilder.create().texOffs(0, 16).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -5.5F, 1.309F, -0.4363F, 0.48F));

		PartDefinition cube_r11 = thorn5.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(3, 17).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r12 = thorn5.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(3, 17).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition thorn6 = spikes.addOrReplaceChild("thorn6", CubeListBuilder.create().texOffs(0, 16).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.5F, -0.3054F, 0.3927F, 2.618F));

		PartDefinition cube_r13 = thorn6.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(3, 17).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r14 = thorn6.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(3, 17).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition thorn7 = spikes.addOrReplaceChild("thorn7", CubeListBuilder.create().texOffs(0, 16).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, -2.5F, -0.2618F, -0.6545F, -1.9635F));

		PartDefinition cube_r15 = thorn7.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(3, 17).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r16 = thorn7.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(3, 17).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition thorn8 = spikes.addOrReplaceChild("thorn8", CubeListBuilder.create().texOffs(0, 16).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, -2.5F, 0.6109F, -0.4363F, -1.7453F));

		PartDefinition cube_r17 = thorn8.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(3, 17).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r18 = thorn8.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(3, 17).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition thorn9 = spikes.addOrReplaceChild("thorn9", CubeListBuilder.create().texOffs(0, 16).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.5F, 0.2182F, 0.0F, 0.9163F));

		PartDefinition cube_r19 = thorn9.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(3, 17).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r20 = thorn9.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(3, 17).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition thorn10 = spikes.addOrReplaceChild("thorn10", CubeListBuilder.create().texOffs(0, 16).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -4.5F, 1.9635F, 0.3054F, -0.2618F));

		PartDefinition cube_r21 = thorn10.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(3, 17).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r22 = thorn10.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(3, 17).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition thorn11 = spikes.addOrReplaceChild("thorn11", CubeListBuilder.create().texOffs(0, 16).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -4.5F, 1.0472F, 0.0F, -0.3054F));

		PartDefinition cube_r23 = thorn11.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(3, 17).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r24 = thorn11.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(3, 17).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition thorn12 = spikes.addOrReplaceChild("thorn12", CubeListBuilder.create().texOffs(0, 16).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 1.0F, -3.5F, 0.6981F, 0.1745F, 2.1817F));

		PartDefinition cube_r25 = thorn12.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(3, 17).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r26 = thorn12.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(3, 17).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}
	public void animateSpikes(ModelPart part,float val){
		part.yScale = 1 + Mth.sin(val/6)/6;
	}
	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val = Mth.cos(ageInTicks/4)/4;
		animateTentacleX(Marm,val);
		animateTentacleX(MArm2,-val);
		animateSpikes(thorn2,ageInTicks);
		animateSpikes(thorn3,-ageInTicks);
		animateSpikes(thorn4,ageInTicks);
		animateSpikes(thorn5,-ageInTicks);
		animateSpikes(thorn6,ageInTicks);
		animateSpikes(thorn7,-ageInTicks);
		animateSpikes(thorn8,ageInTicks);
		animateSpikes(thorn9,-ageInTicks);
		animateSpikes(thorn10,ageInTicks);
		animateSpikes(thorn11,-ageInTicks);
		animateSpikes(thorn12,ageInTicks);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}