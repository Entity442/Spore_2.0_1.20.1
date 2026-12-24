package com.Harbinger.Spore.Client.Models;// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
import com.Harbinger.Spore.Client.Special.BlockEntityModel;
import com.Harbinger.Spore.SBlockEntities.ZoaholicBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;


public class ZoaholicModel<T extends ZoaholicBlockEntity> extends BlockEntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart slutfinder4000;
	private final ModelPart slutfinder4000base;
	private final ModelPart organicsbox;
	private final ModelPart organics;
	private final ModelPart biomass;
	private final ModelPart intestine1;
	private final ModelPart intestine2;
	private final ModelPart heart;
	private final ModelPart brain2;
	private final ModelPart brain;
	private final ModelPart zoaholicbase;
	private final ModelPart biomasstank;
	private final ModelPart pipes;
	private final ModelPart brainbox;
	private final ModelPart antenna;

	public ZoaholicModel() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.slutfinder4000 = root.getChild("slutfinder4000");
		this.slutfinder4000base = this.slutfinder4000.getChild("slutfinder4000base");
		this.organicsbox = this.slutfinder4000base.getChild("organicsbox");
		this.organics = this.organicsbox.getChild("organics");
		this.biomass = this.organics.getChild("biomass");
		this.intestine1 = this.organics.getChild("intestine1");
		this.intestine2 = this.organics.getChild("intestine2");
		this.heart = this.organics.getChild("heart");
		this.brain2 = this.organics.getChild("brain2");
		this.brain = this.organics.getChild("brain");
		this.zoaholicbase = this.slutfinder4000base.getChild("zoaholicbase");
		this.biomasstank = this.zoaholicbase.getChild("biomasstank");
		this.pipes = this.biomasstank.getChild("pipes");
		this.brainbox = this.zoaholicbase.getChild("brainbox");
		this.antenna = this.brainbox.getChild("antenna");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition slutfinder4000 = partdefinition.addOrReplaceChild("slutfinder4000", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition slutfinder4000base = slutfinder4000.addOrReplaceChild("slutfinder4000base", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition organicsbox = slutfinder4000base.addOrReplaceChild("organicsbox", CubeListBuilder.create().texOffs(0, 17).addBox(-9.0F, -10.0F, -8.0F, 10.0F, 11.0F, 16.0F, new CubeDeformation(-0.4F))
		.texOffs(50, 44).addBox(-7.9F, -10.9F, -8.0F, 9.0F, 2.0F, 16.0F, new CubeDeformation(0.0F))
		.texOffs(24, 78).addBox(-4.9F, -12.0F, 2.1F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 44).addBox(-7.9F, 0.0F, -8.0F, 9.0F, 2.0F, 16.0F, new CubeDeformation(0.0F))
		.texOffs(64, 0).addBox(-0.4F, -10.5F, -6.0F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(6.9F, -2.0F, 0.0F));

		PartDefinition cube_r1 = organicsbox.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(101, 82).addBox(-1.0F, -2.0F, -1.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -7.6F, 4.7F, 0.0216F, 0.52F, 0.3768F));

		PartDefinition cube_r2 = organicsbox.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(94, 82).addBox(-1.0F, -2.0F, -1.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.9F, -7.0F, -4.6F, 0.0F, -0.1571F, 0.0F));

		PartDefinition organics = organicsbox.addOrReplaceChild("organics", CubeListBuilder.create(), PartPose.offset(-6.9F, 2.0F, 0.0F));

		PartDefinition biomass = organics.addOrReplaceChild("biomass", CubeListBuilder.create().texOffs(0, 62).addBox(-3.0F, -2.0F, -7.0F, 8.0F, 2.0F, 14.0F, new CubeDeformation(0.0F))
		.texOffs(11, 70).addBox(0.3F, -3.0F, -6.4F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(11, 70).addBox(-2.3F, -2.4F, -3.1F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -2.0F, 0.0F));

		PartDefinition intestine1 = organics.addOrReplaceChild("intestine1", CubeListBuilder.create(), PartPose.offset(3.075F, -6.725F, -7.1F));

		PartDefinition cube_r3 = intestine1.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(92, 0).addBox(-1.0F, -2.0F, -2.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.5F, 2.2F, 5.0F, -0.7325F, 0.4589F, -0.3622F));

		PartDefinition cube_r4 = intestine1.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(92, 0).addBox(-1.0F, -2.0F, -2.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9F, 0.6F, 3.8F, -1.2999F, 0.6206F, -0.5482F));

		PartDefinition cube_r5 = intestine1.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(92, 0).addBox(-1.0F, -2.0F, -2.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.125F, -0.275F, 3.3F, -0.5236F, 0.3316F, 0.0F));

		PartDefinition cube_r6 = intestine1.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(92, 0).addBox(-1.0F, -2.0F, -2.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.375F, -0.775F, 2.2F, 0.0685F, -0.0133F, 0.1915F));

		PartDefinition cube_r7 = intestine1.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(92, 0).addBox(-1.0F, -2.0F, -2.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.2999F, 0.6206F, -0.5482F));

		PartDefinition intestine2 = organics.addOrReplaceChild("intestine2", CubeListBuilder.create(), PartPose.offset(2.375F, -4.525F, 3.4F));

		PartDefinition cube_r8 = intestine2.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(92, 0).addBox(-1.9524F, -2.4655F, 0.2105F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(1.2F, -0.8F, -0.9F, -1.4642F, 0.106F, -1.5379F));

		PartDefinition cube_r9 = intestine2.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(92, 0).addBox(-1.1748F, -1.6448F, -0.7653F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.6F, -2.0389F, 0.3381F, -1.6632F));

		PartDefinition cube_r10 = intestine2.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(92, 0).addBox(-1.2899F, -1.526F, -2.2292F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.6F, -1.2461F, 0.4875F, -1.2655F));

		PartDefinition cube_r11 = intestine2.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(92, 0).addBox(-0.113F, 0.5057F, -1.633F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.7916F, -0.102F, -2.0193F));

		PartDefinition heart = organics.addOrReplaceChild("heart", CubeListBuilder.create(), PartPose.offsetAndRotation(3.2F, -3.8F, -1.3F, -0.1869F, 0.0282F, 0.0492F));

		PartDefinition cube_r12 = heart.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(16, 86).addBox(-1.0F, -1.0F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, -0.7F, 1.5F, 0.2443F, 1.0297F, 0.0F));

		PartDefinition cube_r13 = heart.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(52, 85).addBox(-1.0F, -1.0F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8F, -1.2F, 2.8F, 0.3555F, 0.2382F, -0.1801F));

		PartDefinition cube_r14 = heart.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(92, 5).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.2F, 1.4F, -0.2175F, 0.2011F, -0.0616F));

		PartDefinition cube_r15 = heart.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(94, 74).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1F, 0.0F, 0.7F, 0.0F, -0.4014F, 0.2443F));

		PartDefinition cube_r16 = heart.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(94, 70).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8F, 0.2F, -0.3F, 0.053F, -0.1569F, -0.0083F));

		PartDefinition cube_r17 = heart.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(44, 90).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0698F, -0.1571F, -0.1047F));

		PartDefinition brain2 = organics.addOrReplaceChild("brain2", CubeListBuilder.create().texOffs(52, 88).addBox(-0.5848F, -2.1119F, -2.931F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(12, 89).addBox(-1.9848F, -2.1369F, -2.931F, 2.0F, 3.0F, 4.0F, new CubeDeformation(-0.1F))
		.texOffs(0, 89).addBox(-2.9848F, -2.1119F, -2.931F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8F, -3.8F, -2.7F, -0.0783F, -0.867F, -0.0843F));

		PartDefinition brain = organics.addOrReplaceChild("brain", CubeListBuilder.create().texOffs(52, 88).addBox(-0.5848F, -2.1119F, -2.931F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(12, 89).addBox(-1.9848F, -2.1369F, -2.931F, 2.0F, 3.0F, 4.0F, new CubeDeformation(-0.1F))
		.texOffs(0, 89).addBox(-2.9848F, -2.1119F, -2.931F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.7F, -7.8F, -4.9F, -2.945F, 1.4977F, 2.0719F));

		PartDefinition cube_r18 = brain.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(84, 94).addBox(-1.0F, -3.0F, 0.0F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6864F, -0.7377F, -0.0688F, -1.6177F, -0.6141F, 1.8562F));

		PartDefinition cube_r19 = brain.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(84, 94).addBox(-1.0F, -3.0F, 0.0F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8921F, -0.7773F, -1.4234F, -1.6907F, -0.5638F, 1.4546F));

		PartDefinition cube_r20 = brain.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(84, 94).addBox(-1.0F, -3.0F, 0.0F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2352F, -0.6783F, -1.7071F, -1.4265F, -0.4761F, 1.5814F));

		PartDefinition zoaholicbase = slutfinder4000base.addOrReplaceChild("zoaholicbase", CubeListBuilder.create().texOffs(44, 62).addBox(-6.0F, -10.0F, -2.0F, 7.0F, 10.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(52, 36).addBox(-5.5F, -10.5F, -1.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(60, 80).addBox(-5.0F, -9.0F, -3.0F, 5.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(86, 13).addBox(-5.0F, -1.0F, -3.0F, 5.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(52, 17).addBox(-6.0F, 0.0F, -2.0F, 7.0F, 3.0F, 16.0F, new CubeDeformation(0.0F))
		.texOffs(76, 89).addBox(-5.5F, -9.0F, 5.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-5.0F, 2.0F, -3.0F, 16.0F, 1.0F, 16.0F, new CubeDeformation(0.01F)), PartPose.offset(-2.0F, -3.0F, -6.0F));

		PartDefinition cube_r21 = zoaholicbase.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(38, 85).addBox(-1.0F, -2.0F, -1.0F, 5.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -9.0F, 4.0F, -0.1047F, 0.0F, -0.144F));

		PartDefinition cube_r22 = zoaholicbase.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(24, 85).addBox(-1.0F, -2.0F, -1.0F, 5.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -9.0F, 0.0F, 0.0F, 0.0F, -0.0829F));

		PartDefinition biomasstank = zoaholicbase.addOrReplaceChild("biomasstank", CubeListBuilder.create().texOffs(74, 62).addBox(-3.0F, -10.0F, -4.0F, 5.0F, 10.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(64, 89).addBox(-4.0F, -1.0F, -4.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, 0.0F, 13.0F));

		PartDefinition cube_r23 = biomasstank.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(84, 89).addBox(-2.0F, -2.0F, -2.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6F, -9.0F, -0.7F, 0.0F, -0.7854F, 0.0F));

		PartDefinition pipes = biomasstank.addOrReplaceChild("pipes", CubeListBuilder.create().texOffs(94, 62).addBox(-2.0F, -3.0F, 0.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(94, 66).addBox(-2.0F, -3.0F, -3.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(24, 90).addBox(-1.5F, -2.5F, -2.5F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(92, 9).addBox(-2.0F, 3.0F, 0.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(34, 90).addBox(-1.5F, 3.5F, -2.5F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(44, 94).addBox(-2.0F, 3.0F, -3.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, -6.5F, -4.5F));

		PartDefinition brainbox = zoaholicbase.addOrReplaceChild("brainbox", CubeListBuilder.create().texOffs(74, 77).addBox(-3.0F, -2.0F, -5.0F, 4.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(0, 78).addBox(-3.2F, -2.7F, -5.4F, 5.0F, 1.0F, 7.0F, new CubeDeformation(-0.01F))
		.texOffs(78, 36).addBox(-3.2F, 3.3F, -5.4F, 5.0F, 1.0F, 7.0F, new CubeDeformation(-0.01F)), PartPose.offset(-5.8F, -6.0F, 4.1F));

		PartDefinition cube_r24 = brainbox.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(44, 80).addBox(-3.0F, -3.0F, -4.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.9F, -0.8F, 1.0F, 0.0F, 0.0F, -0.3316F));

		PartDefinition antenna = brainbox.addOrReplaceChild("antenna", CubeListBuilder.create(), PartPose.offset(-0.925F, -3.7F, -2.625F));

		PartDefinition cube_r25 = antenna.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(94, 78).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.575F, 1.9F, -1.175F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r26 = antenna.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(72, 80).addBox(-1.0F, -6.0F, -1.0F, 1.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -0.3F, 0.0F, 0.0873F, 0.0F));

		PartDefinition cube_r27 = antenna.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(0, 86).addBox(-3.0F, -6.0F, -2.0F, 5.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, -0.7F, 0.0F, 0.0873F, 0.0F));

		PartDefinition cube_r28 = antenna.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(80, 18).addBox(-4.0F, -6.0F, -4.0F, 7.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0873F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}
	private void animateHeart(boolean isActive, boolean hasHeart, ModelPart heart, float value){
		if (hasHeart){
			heart.visible = true;
			if (isActive){
				heart.xScale =1+ Mth.sin(value/4)/6;
				heart.zScale =1+ Mth.sin(value/4)/6;
				heart.yScale =1+ Mth.cos(value/4)/6;
			}else{
				heart.resetPose();
			}
		}else{
			heart.visible = false;
		}
	}
	private void animateBrain(boolean hasBrain){
        this.brain2.visible = hasBrain;
	}
	private void animateBlood(boolean isActive,ModelPart blood,float value){
		if (isActive){
			blood.yScale =1+ Mth.sin(value/5)/2;
		}else{
			blood.resetPose();
		}
	}
	private void animateInnards(boolean isActive,boolean innard,ModelPart innards,float value){
		if (innard){
			innards.visible = true;
			if (isActive){
				innards.xScale =1+ Mth.sin(value/7)/10;
				innards.zScale =1+ Mth.sin(value/8)/10;
				innards.yScale =1+ Mth.sin(value/6)/10;
			}else{
				innards.resetPose();
			}
		}else{
			innards.visible = false;
		}
	}
	@Override
	public void setupAnim(T entity, float ageInTicks) {
		animateBrain(entity.HasBrain());
		animateBlood(entity.isActive(),biomass,ageInTicks);
		animateHeart(entity.isActive(), entity.HasHeart(), heart,ageInTicks);
		animateInnards(entity.isActive(),entity.getAmountOfInnards()>0,intestine1,ageInTicks);
		animateInnards(entity.isActive(),entity.getAmountOfInnards()>1,intestine2,-ageInTicks);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		slutfinder4000.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}