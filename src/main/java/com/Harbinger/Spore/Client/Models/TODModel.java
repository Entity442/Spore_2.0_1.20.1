package com.Harbinger.Spore.Client.Models;// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
import com.Harbinger.Spore.Client.Special.BlockEntityModel;
import com.Harbinger.Spore.SBlockEntities.TodBEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class TODModel<T extends TodBEntity> extends BlockEntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart Base;
	private final ModelPart Pipes;
	private final ModelPart RuinedPipes;
	private final ModelPart RustyPipes;
	private final ModelPart Screens;
	private final ModelPart Screen;
	private final ModelPart ShatteredScreen;
	private final ModelPart ContainmentTube;
	private final ModelPart TubeStuff;
	private final ModelPart MatriarchBrain;
	private final ModelPart Powerbox;
	private final ModelPart DecayedBiomassStorage;
	private final ModelPart AntennaStructure;

	public TODModel() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.Base = root.getChild("Base");
		this.Pipes = this.Base.getChild("Pipes");
		this.RuinedPipes = this.Pipes.getChild("RuinedPipes");
		this.RustyPipes = this.Pipes.getChild("RustyPipes");
		this.Screens = this.Base.getChild("Screens");
		this.Screen = this.Screens.getChild("Screen");
		this.ShatteredScreen = this.Screens.getChild("ShatteredScreen");
		this.ContainmentTube = this.Base.getChild("ContainmentTube");
		this.TubeStuff = this.ContainmentTube.getChild("TubeStuff");
		this.MatriarchBrain = this.TubeStuff.getChild("MatriarchBrain");
		this.Powerbox = this.Base.getChild("Powerbox");
		this.DecayedBiomassStorage = this.Base.getChild("DecayedBiomassStorage");
		this.AntennaStructure = this.Base.getChild("AntennaStructure");
	}

	@Override
	public void setupAnim(T entity, float ageInTicks) {
		MatriarchBrain.visible = entity.HasBrain();
		if (entity.isActive()){
			MatriarchBrain.xScale = 1 + Mth.sin(ageInTicks/8)/12;
			MatriarchBrain.yScale = 1 + Mth.cos(ageInTicks/6)/10;
			MatriarchBrain.zScale = 1 + Mth.sin(ageInTicks/7)/11;
		}
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Base = partdefinition.addOrReplaceChild("Base", CubeListBuilder.create().texOffs(0, 0).addBox(-22.0F, -31.0F, -24.0F, 23.0F, 31.0F, 32.0F, new CubeDeformation(0.1F))
		.texOffs(76, 108).addBox(-21.0F, -33.0F, -21.9F, 16.0F, 3.0F, 29.0F, new CubeDeformation(0.0F))
		.texOffs(52, 161).addBox(0.0F, -26.0F, -19.0F, 3.0F, 26.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(164, 67).addBox(0.0F, -26.0F, 0.0F, 3.0F, 26.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 63).addBox(-47.0F, -30.0F, -24.0F, 6.0F, 30.0F, 32.0F, new CubeDeformation(0.1F))
		.texOffs(166, 96).addBox(-49.0F, -26.0F, -19.0F, 3.0F, 26.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(144, 170).addBox(-49.0F, -26.0F, 0.0F, 3.0F, 26.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(23.0F, 24.0F, 6.0F));

		PartDefinition cube_r1 = Base.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(110, 0).addBox(-1.0F, -3.0F, -26.0F, 4.0F, 7.0F, 32.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(-42.9F, -32.0F, 2.0F, 0.0F, 0.0F, 0.4363F));

		PartDefinition Pipes = Base.addOrReplaceChild("Pipes", CubeListBuilder.create(), PartPose.offset(-23.0F, 0.0F, -16.0F));

		PartDefinition RuinedPipes = Pipes.addOrReplaceChild("RuinedPipes", CubeListBuilder.create().texOffs(0, 181).addBox(0.9F, -3.6F, -2.1F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(1.7F, -34.2F, 20.6F));

		PartDefinition cube_r2 = RuinedPipes.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(182, 20).addBox(-1.0F, -4.0F, -1.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.01F))
		.texOffs(182, 12).addBox(-1.0F, -4.0F, 24.8F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(-17.275F, 0.0F, -26.9F, 0.0F, 0.0F, -1.1345F));

		PartDefinition cube_r3 = RuinedPipes.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(178, 118).addBox(-8.0F, -3.0F, -1.0F, 7.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.6F, -3.8F, -22.8F, 0.2465F, -0.4467F, -0.894F));

		PartDefinition cube_r4 = RuinedPipes.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(178, 170).addBox(-8.0F, -3.0F, -1.0F, 7.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.9F, -1.5F, 0.0F, 0.0F, 0.0F, -0.3665F));

		PartDefinition cube_r5 = RuinedPipes.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(180, 166).addBox(-2.0F, -3.0F, -1.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 0.9F, 0.0F, 0.0F, 0.0F, 0.672F));

		PartDefinition cube_r6 = RuinedPipes.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(10, 181).addBox(-1.0F, -4.0F, -1.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.3F, 0.3F, -1.1F, 0.0F, 0.0F, -1.5708F));

		PartDefinition cube_r7 = RuinedPipes.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(178, 96).addBox(-8.0F, -3.0F, -1.0F, 9.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2269F));

		PartDefinition RustyPipes = Pipes.addOrReplaceChild("RustyPipes", CubeListBuilder.create().texOffs(20, 181).addBox(-10.0F, -4.0F, -1.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(130, 180).addBox(-10.0F, -4.0F, 6.9F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(12.6F, -33.8F, -2.5F));

		PartDefinition cube_r8 = RustyPipes.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(110, 59).addBox(-13.0F, -3.0F, -1.0F, 14.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.6F, 2.4F, 11.3F, -0.1921F, 0.0108F, -0.7316F));

		PartDefinition cube_r9 = RustyPipes.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(166, 135).addBox(-10.0F, -3.0F, -1.0F, 11.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.8F, 2.4F, 4.4F, -0.2061F, 0.3673F, -0.9111F));

		PartDefinition cube_r10 = RustyPipes.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(178, 174).addBox(-10.0F, -4.0F, -1.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.4F, 1.7F, 0.2F, -0.0317F, 0.3477F, -0.0928F));

		PartDefinition cube_r11 = RustyPipes.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(180, 158).addBox(-10.0F, -4.0F, -1.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.4F, 1.7F, 8.1F, -0.0307F, 0.243F, -0.0894F));

		PartDefinition cube_r12 = RustyPipes.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(120, 176).addBox(-8.0F, -3.0F, -1.0F, 9.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.3F, -0.4F, 9.0F, 0.0F, 0.3491F, -0.384F));

		PartDefinition cube_r13 = RustyPipes.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(182, 8).addBox(-2.0F, -3.0F, -1.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(30, 181).addBox(-2.0F, -3.0F, -8.9F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.4F, 0.5F, 9.0F, 0.0F, 0.0F, 0.672F));

		PartDefinition cube_r14 = RustyPipes.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(120, 180).addBox(-1.0F, -4.0F, -1.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(182, 0).addBox(-1.0F, -4.0F, -8.9F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6F, -0.1F, 7.9F, 0.0F, 0.0F, -1.5708F));

		PartDefinition cube_r15 = RustyPipes.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(142, 59).addBox(-8.0F, -3.0F, -1.0F, 9.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.3F, -0.4F, 1.1F, 0.0F, 0.4189F, -0.384F));

		PartDefinition Screens = Base.addOrReplaceChild("Screens", CubeListBuilder.create(), PartPose.offset(-21.3F, -34.2F, 4.6F));

		PartDefinition Screen = Screens.addOrReplaceChild("Screen", CubeListBuilder.create().texOffs(166, 125).addBox(-1.0F, -6.0F, 0.0F, 10.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(11.3F, 28.2F, -29.6F));

		PartDefinition ShatteredScreen = Screens.addOrReplaceChild("ShatteredScreen", CubeListBuilder.create(), PartPose.offset(11.3F, 10.2F, -30.8F));

		PartDefinition cube_r16 = ShatteredScreen.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(182, 33).addBox(-1.0F, 0.0F, -2.0F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.7F, -1.0F, 1.625F, 0.6007F, -0.3358F, -0.2163F));

		PartDefinition cube_r17 = ShatteredScreen.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(182, 143).addBox(-1.0F, 0.0F, -1.0F, 1.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.2F, 1.1F, 1.2F, 0.749F, -0.4209F, -0.2838F));

		PartDefinition cube_r18 = ShatteredScreen.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(182, 28).addBox(-1.0F, 0.0F, -2.0F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.5F, -4.9F, 0.3F, 0.2624F, 0.1364F, 0.5006F));

		PartDefinition cube_r19 = ShatteredScreen.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(182, 143).addBox(-1.0F, 0.0F, -1.0F, 1.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.3F, -1.5F, 1.2F, 0.749F, -0.4209F, -0.2838F));

		PartDefinition cube_r20 = ShatteredScreen.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(182, 139).addBox(-1.0F, 0.0F, -2.0F, 1.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, -2.4F, 1.2F, 0.4904F, 0.3742F, 0.1928F));

		PartDefinition cube_r21 = ShatteredScreen.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(182, 33).addBox(-1.0F, 0.0F, -2.0F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.4F, -4.0F, 0.8F, 0.7837F, -0.2503F, -0.125F));

		PartDefinition cube_r22 = ShatteredScreen.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(182, 147).addBox(-1.0F, 0.0F, -2.0F, 1.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7F, -4.0F, 1.2F, 0.4695F, -0.2503F, -0.125F));

		PartDefinition cube_r23 = ShatteredScreen.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(156, 170).addBox(0.0F, -6.0F, 0.0F, 10.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2616F, 0.07F, -0.0024F));

		PartDefinition ContainmentTube = Base.addOrReplaceChild("ContainmentTube", CubeListBuilder.create().texOffs(76, 176).addBox(0.0F, 1.1F, -15.5F, 3.0F, 15.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(178, 104).addBox(3.0F, 4.0F, -15.0F, 9.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(88, 176).addBox(12.0F, 1.1F, -15.5F, 3.0F, 15.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(176, 67).addBox(0.0F, 1.1F, 8.5F, 3.0F, 15.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(178, 100).addBox(3.0F, 4.0F, 9.0F, 9.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(64, 176).addBox(12.0F, 1.1F, 8.5F, 3.0F, 15.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-39.0F, -16.1F, -5.5F));

		PartDefinition cube_r24 = ContainmentTube.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(76, 63).addBox(-4.0F, -13.9772F, -12.0726F, 22.0F, 23.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.7679F, 0.0F, 0.0F));

		PartDefinition TubeStuff = ContainmentTube.addOrReplaceChild("TubeStuff", CubeListBuilder.create(), PartPose.offset(0.0F, -1.3F, 0.0F));

		PartDefinition cube_r25 = TubeStuff.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(0, 195).addBox(-4.0F, -3.9772F, -12.0726F, 22.0F, 13.0F, 13.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.7679F, 0.0F, 0.0F));

		PartDefinition MatriarchBrain = TubeStuff.addOrReplaceChild("MatriarchBrain", CubeListBuilder.create(), PartPose.offset(6.3F, 3.4F, 1.5F));

		PartDefinition cube_r26 = MatriarchBrain.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(108, 158).addBox(-8.0F, -9.0F, -8.0F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7F, 3.1F, 1.0F, 0.2371F, -0.2371F, 0.0836F));

		PartDefinition cube_r27 = MatriarchBrain.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(36, 143).addBox(-8.0F, -9.0F, -8.0F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.7F, 0.0F, -4.0F, 0.1239F, -0.1817F, 0.0478F));

		PartDefinition cube_r28 = MatriarchBrain.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(74, 140).addBox(-8.0F, -9.0F, -8.0F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7F, 0.0F, -4.0F, 0.1087F, 0.3742F, -0.2233F));

		PartDefinition cube_r29 = MatriarchBrain.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(162, 39).addBox(-6.0F, -7.0F, -6.0F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, -3.5F, -4.9F, 0.1367F, 0.2527F, 0.5561F));

		PartDefinition cube_r30 = MatriarchBrain.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(146, 140).addBox(-8.0F, -9.0F, -8.0F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, -3.0F, -0.2F, -0.25F, -0.2589F, -0.1215F));

		PartDefinition cube_r31 = MatriarchBrain.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(72, 158).addBox(-8.0F, -9.0F, -8.0F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.7F, -3.6F, -0.2F, 0.1039F, -0.0127F, 0.1215F));

		PartDefinition cube_r32 = MatriarchBrain.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(38, 125).addBox(-8.0F, -9.0F, -8.0F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.7F, 0.0F, 1.0F, -0.0787F, -0.1341F, 0.1826F));

		PartDefinition cube_r33 = MatriarchBrain.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(164, 53).addBox(-6.0F, -7.0F, -6.0F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 2.3F, 4.5F, 0.034F, 0.0149F, -0.1213F));

		PartDefinition cube_r34 = MatriarchBrain.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(110, 140).addBox(-8.0F, -9.0F, -8.0F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7F, 0.0F, 3.0F, -0.1216F, -0.0718F, 0.1318F));

		PartDefinition cube_r35 = MatriarchBrain.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(0, 143).addBox(-8.0F, -9.0F, -8.0F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1997F, 0.3828F, -0.1988F));

		PartDefinition Powerbox = Base.addOrReplaceChild("Powerbox", CubeListBuilder.create().texOffs(64, 161).addBox(0.0F, -2.0F, -1.0F, 1.0F, 9.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(178, 108).addBox(-7.0F, -2.0F, -1.0F, 7.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -27.0F, 9.0F));

		PartDefinition cube_r36 = Powerbox.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(182, 153).addBox(-3.0F, -2.0F, -1.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.9F, 4.7F, -0.4F, 0.0798F, -0.1638F, -0.9528F));

		PartDefinition cube_r37 = Powerbox.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(182, 151).addBox(-3.0F, -2.0F, -1.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.1F, 2.5F, -0.6F, -0.1321F, -0.2632F, -0.3823F));

		PartDefinition cube_r38 = Powerbox.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(178, 122).addBox(-3.0F, -2.0F, -1.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.75F, 0.5F, -0.4F, 0.0185F, -0.2086F, -0.0892F));

		PartDefinition cube_r39 = Powerbox.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(176, 85).addBox(-7.1908F, -2.0358F, -1.3497F, 7.0F, 9.0F, 2.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(0.625F, 0.0F, 0.45F, -0.2976F, 1.0384F, -0.3489F));

		PartDefinition DecayedBiomassStorage = Base.addOrReplaceChild("DecayedBiomassStorage", CubeListBuilder.create().texOffs(0, 161).addBox(1.0F, -16.0F, -2.0F, 9.0F, 16.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(26, 161).addBox(-11.0F, -16.0F, -2.0F, 9.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-10.0F, 0.0F, 9.0F));

		PartDefinition AntennaStructure = Base.addOrReplaceChild("AntennaStructure", CubeListBuilder.create(), PartPose.offset(0.8F, -29.5F, -2.1F));

		PartDefinition cube_r40 = AntennaStructure.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(110, 39).addBox(-5.0F, -5.0F, -8.0F, 7.0F, 0.0F, 20.0F, new CubeDeformation(0.0F))
		.texOffs(144, 158).addBox(-5.0F, 0.0F, -4.0F, 7.0F, 0.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -12.5F, -12.8F, 0.0F, -1.5708F, 0.0F));

		PartDefinition cube_r41 = AntennaStructure.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(197, 126).addBox(-1.0F, -14.0F, 3.0F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -4.5F, -16.1F, 0.0F, -0.8727F, 0.0F));

		PartDefinition cube_r42 = AntennaStructure.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(100, 176).addBox(-5.0F, -3.0F, 0.0F, 5.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.5F, -14.0F, 0.0F, -0.8727F, 0.0F));

		PartDefinition cube_r43 = AntennaStructure.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(0, 125).addBox(-2.0F, -2.0F, -1.0F, 4.0F, 3.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.4F, -2.0F, -12.9F, -0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r44 = AntennaStructure.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(197, 126).addBox(-1.0F, -14.0F, 3.0F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 2.4F, -2.1F, 0.0F, -0.8727F, 0.0F));

		PartDefinition cube_r45 = AntennaStructure.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(144, 158).addBox(-5.0F, 0.0F, -4.0F, 7.0F, 0.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -10.4F, 1.2F, 0.0F, -1.4137F, 0.1571F));

		PartDefinition cube_r46 = AntennaStructure.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(100, 176).addBox(-5.0F, -3.0F, 0.0F, 5.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.8727F, 0.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}


	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		Base.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}