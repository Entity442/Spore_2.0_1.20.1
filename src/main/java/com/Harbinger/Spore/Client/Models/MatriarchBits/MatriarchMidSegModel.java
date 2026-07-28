package com.Harbinger.Spore.Client.Models.MatriarchBits;// Made with Blockbench 5.1.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
import com.Harbinger.Spore.Sentities.Matriarch.Matriarch;
import com.Harbinger.Spore.Spore;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public class MatriarchMidSegModel<T extends Matriarch> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(Spore.MODID, "matriarchmidsegmodel"), "main");
	private final ModelPart Segment;
	private final ModelPart BackRibcageRight;
	private final ModelPart rib;
	private final ModelPart rib2;
	private final ModelPart rib3;
	private final ModelPart rib4;
	private final ModelPart rib5;
	private final ModelPart FrontSeg2CorpseDetails;
	private final ModelPart FS2Body1;
	private final ModelPart FS2Body2;
	private final ModelPart FS2Body3;
	private final ModelPart FS2Body4;
	private final ModelPart FS2Body5;
	private final ModelPart FS2Body6;
	private final ModelPart FS2Body7;
	private final ModelPart FS2Body8;
	private final ModelPart FS2Body9;
	private final ModelPart FS2Body10;
	private final ModelPart FS2Body11;
	private final ModelPart FS2Body12;
	private final ModelPart FS2Body13;
	private final ModelPart BackRibcageLeft;
	private final ModelPart rib6;
	private final ModelPart rib7;
	private final ModelPart rib8;
	private final ModelPart rib9;
	private final ModelPart rib10;
	private final ModelPart CenterCorpseDetails;
	private final ModelPart CenterBody1;
	private final ModelPart CenterBody2;
	private final ModelPart CenterBody3;
	private final ModelPart CenterBody4;
	private final ModelPart CenterBody5;
	private final ModelPart CenterBody6;
	private final ModelPart CenterBody7;
	private final ModelPart CenterBody8;
	private final ModelPart CenterBody9;
	private final ModelPart CenterBody10;
	private final ModelPart CenterBody11;
	private final ModelPart CenterBody12;
	private final ModelPart FrontRibCageRight;
	private final ModelPart rib11;
	private final ModelPart rib12;
	private final ModelPart rib13;
	private final ModelPart rib14;
	private final ModelPart rib15;
	private final ModelPart BackSeg2CorpseDetails;
	private final ModelPart FS2Body14;
	private final ModelPart FS2Body15;
	private final ModelPart FS2Body16;
	private final ModelPart FS2Body17;
	private final ModelPart FS2Body18;
	private final ModelPart FS2Body19;
	private final ModelPart FS2Body20;
	private final ModelPart FS2Body21;
	private final ModelPart FS2Body22;
	private final ModelPart FS2Body23;
	private final ModelPart FS2Body24;
	private final ModelPart FS2Body25;
	private final ModelPart FS2Body26;
	private final ModelPart FS2Body40;
	private final ModelPart FS2Body41;
	private final ModelPart FS2Body42;
	private final ModelPart FrontRibCageLeft;
	private final ModelPart rib16;
	private final ModelPart rib17;
	private final ModelPart rib18;
	private final ModelPart rib19;
	private final ModelPart rib20;
	private final ModelPart BackSeg2CorpseDetails2;
	private final ModelPart FS2Body27;
	private final ModelPart FS2Body28;
	private final ModelPart FS2Body29;
	private final ModelPart FS2Body30;
	private final ModelPart FS2Body31;
	private final ModelPart FS2Body32;
	private final ModelPart FS2Body33;
	private final ModelPart FS2Body34;
	private final ModelPart FS2Body35;
	private final ModelPart FS2Body36;
	private final ModelPart FS2Body37;
	private final ModelPart FS2Body38;
	private final ModelPart FS2Body39;
	private final ModelPart FS2Body43;
	private final ModelPart FS2Body44;
	private final ModelPart BackTumors;
	private final ModelPart Tumor;
	private final ModelPart Tumor2;
	private final ModelPart Tumor3;
	private final ModelPart Tumor4;
	private final ModelPart Tumor5;
	private final ModelPart Tumor6;
	private final ModelPart Tumor7;
	private final ModelPart Tumor8;
	private final ModelPart Tumor9;
	private final ModelPart Tumor10;
	private final ModelPart Body2;
	private final ModelPart Body3;
	private final ModelPart Body1;
	private final ModelPart Brains;
	private final ModelPart FrontBrains;
	private final ModelPart Brain1;
	private final ModelPart Brain2;
	private final ModelPart Brain11;
	private final ModelPart Brain3;
	private final ModelPart Brain4;
	private final ModelPart Brain5;
	private final ModelPart Brain19;
	private final ModelPart Brain20;
	private final ModelPart Brain26;
	private final ModelPart Brain27;
	private final ModelPart FrontBrains2;
	private final ModelPart Brain6;
	private final ModelPart Brain7;
	private final ModelPart Brain8;
	private final ModelPart Brain9;
	private final ModelPart Brain10;
	private final ModelPart Brain12;
	private final ModelPart Brain21;
	private final ModelPart Brain25;
	private final ModelPart FrontBrains3;
	private final ModelPart Brain13;
	private final ModelPart Brain14;
	private final ModelPart Brain15;
	private final ModelPart Brain16;
	private final ModelPart Brain17;
	private final ModelPart Brain18;
	private final ModelPart Brain22;
	private final ModelPart Brain23;
	private final ModelPart Brain24;
	private final ModelPart Corpses;
	private final ModelPart CenterBody13;
	private final ModelPart CenterBody14;
	private final ModelPart CenterBody15;
	private final ModelPart CenterBody16;
	private final ModelPart CenterBody17;
	private final ModelPart CenterBody18;
	private final ModelPart CenterBody19;
	private final ModelPart CenterBody20;
	private final ModelPart CenterBody21;
	private final ModelPart CenterBody22;
	private final ModelPart Corpses2;
	private final ModelPart CenterBody23;
	private final ModelPart CenterBody24;
	private final ModelPart CenterBody25;
	private final ModelPart CenterBody26;
	private final ModelPart CenterBody27;
	private final ModelPart CenterBody28;
	private final ModelPart CenterBody29;
	private final ModelPart CenterBody30;
	private final ModelPart CenterBody31;
	private final ModelPart CenterBody32;

	public MatriarchMidSegModel() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.Segment = root.getChild("Segment");
		this.BackRibcageRight = this.Segment.getChild("BackRibcageRight");
		this.rib = this.BackRibcageRight.getChild("rib");
		this.rib2 = this.BackRibcageRight.getChild("rib2");
		this.rib3 = this.BackRibcageRight.getChild("rib3");
		this.rib4 = this.BackRibcageRight.getChild("rib4");
		this.rib5 = this.BackRibcageRight.getChild("rib5");
		this.FrontSeg2CorpseDetails = this.BackRibcageRight.getChild("FrontSeg2CorpseDetails");
		this.FS2Body1 = this.FrontSeg2CorpseDetails.getChild("FS2Body1");
		this.FS2Body2 = this.FrontSeg2CorpseDetails.getChild("FS2Body2");
		this.FS2Body3 = this.FrontSeg2CorpseDetails.getChild("FS2Body3");
		this.FS2Body4 = this.FrontSeg2CorpseDetails.getChild("FS2Body4");
		this.FS2Body5 = this.FrontSeg2CorpseDetails.getChild("FS2Body5");
		this.FS2Body6 = this.FrontSeg2CorpseDetails.getChild("FS2Body6");
		this.FS2Body7 = this.FrontSeg2CorpseDetails.getChild("FS2Body7");
		this.FS2Body8 = this.FrontSeg2CorpseDetails.getChild("FS2Body8");
		this.FS2Body9 = this.FrontSeg2CorpseDetails.getChild("FS2Body9");
		this.FS2Body10 = this.FrontSeg2CorpseDetails.getChild("FS2Body10");
		this.FS2Body11 = this.FrontSeg2CorpseDetails.getChild("FS2Body11");
		this.FS2Body12 = this.FrontSeg2CorpseDetails.getChild("FS2Body12");
		this.FS2Body13 = this.FrontSeg2CorpseDetails.getChild("FS2Body13");
		this.BackRibcageLeft = this.Segment.getChild("BackRibcageLeft");
		this.rib6 = this.BackRibcageLeft.getChild("rib6");
		this.rib7 = this.BackRibcageLeft.getChild("rib7");
		this.rib8 = this.BackRibcageLeft.getChild("rib8");
		this.rib9 = this.BackRibcageLeft.getChild("rib9");
		this.rib10 = this.BackRibcageLeft.getChild("rib10");
		this.CenterCorpseDetails = this.BackRibcageLeft.getChild("CenterCorpseDetails");
		this.CenterBody1 = this.CenterCorpseDetails.getChild("CenterBody1");
		this.CenterBody2 = this.CenterCorpseDetails.getChild("CenterBody2");
		this.CenterBody3 = this.CenterCorpseDetails.getChild("CenterBody3");
		this.CenterBody4 = this.CenterCorpseDetails.getChild("CenterBody4");
		this.CenterBody5 = this.CenterCorpseDetails.getChild("CenterBody5");
		this.CenterBody6 = this.CenterCorpseDetails.getChild("CenterBody6");
		this.CenterBody7 = this.CenterCorpseDetails.getChild("CenterBody7");
		this.CenterBody8 = this.CenterCorpseDetails.getChild("CenterBody8");
		this.CenterBody9 = this.CenterCorpseDetails.getChild("CenterBody9");
		this.CenterBody10 = this.CenterCorpseDetails.getChild("CenterBody10");
		this.CenterBody11 = this.CenterCorpseDetails.getChild("CenterBody11");
		this.CenterBody12 = this.CenterCorpseDetails.getChild("CenterBody12");
		this.FrontRibCageRight = this.Segment.getChild("FrontRibCageRight");
		this.rib11 = this.FrontRibCageRight.getChild("rib11");
		this.rib12 = this.FrontRibCageRight.getChild("rib12");
		this.rib13 = this.FrontRibCageRight.getChild("rib13");
		this.rib14 = this.FrontRibCageRight.getChild("rib14");
		this.rib15 = this.FrontRibCageRight.getChild("rib15");
		this.BackSeg2CorpseDetails = this.FrontRibCageRight.getChild("BackSeg2CorpseDetails");
		this.FS2Body14 = this.BackSeg2CorpseDetails.getChild("FS2Body14");
		this.FS2Body15 = this.BackSeg2CorpseDetails.getChild("FS2Body15");
		this.FS2Body16 = this.BackSeg2CorpseDetails.getChild("FS2Body16");
		this.FS2Body17 = this.BackSeg2CorpseDetails.getChild("FS2Body17");
		this.FS2Body18 = this.BackSeg2CorpseDetails.getChild("FS2Body18");
		this.FS2Body19 = this.BackSeg2CorpseDetails.getChild("FS2Body19");
		this.FS2Body20 = this.BackSeg2CorpseDetails.getChild("FS2Body20");
		this.FS2Body21 = this.BackSeg2CorpseDetails.getChild("FS2Body21");
		this.FS2Body22 = this.BackSeg2CorpseDetails.getChild("FS2Body22");
		this.FS2Body23 = this.BackSeg2CorpseDetails.getChild("FS2Body23");
		this.FS2Body24 = this.BackSeg2CorpseDetails.getChild("FS2Body24");
		this.FS2Body25 = this.BackSeg2CorpseDetails.getChild("FS2Body25");
		this.FS2Body26 = this.BackSeg2CorpseDetails.getChild("FS2Body26");
		this.FS2Body40 = this.BackSeg2CorpseDetails.getChild("FS2Body40");
		this.FS2Body41 = this.BackSeg2CorpseDetails.getChild("FS2Body41");
		this.FS2Body42 = this.BackSeg2CorpseDetails.getChild("FS2Body42");
		this.FrontRibCageLeft = this.Segment.getChild("FrontRibCageLeft");
		this.rib16 = this.FrontRibCageLeft.getChild("rib16");
		this.rib17 = this.FrontRibCageLeft.getChild("rib17");
		this.rib18 = this.FrontRibCageLeft.getChild("rib18");
		this.rib19 = this.FrontRibCageLeft.getChild("rib19");
		this.rib20 = this.FrontRibCageLeft.getChild("rib20");
		this.BackSeg2CorpseDetails2 = this.FrontRibCageLeft.getChild("BackSeg2CorpseDetails2");
		this.FS2Body27 = this.BackSeg2CorpseDetails2.getChild("FS2Body27");
		this.FS2Body28 = this.BackSeg2CorpseDetails2.getChild("FS2Body28");
		this.FS2Body29 = this.BackSeg2CorpseDetails2.getChild("FS2Body29");
		this.FS2Body30 = this.BackSeg2CorpseDetails2.getChild("FS2Body30");
		this.FS2Body31 = this.BackSeg2CorpseDetails2.getChild("FS2Body31");
		this.FS2Body32 = this.BackSeg2CorpseDetails2.getChild("FS2Body32");
		this.FS2Body33 = this.BackSeg2CorpseDetails2.getChild("FS2Body33");
		this.FS2Body34 = this.BackSeg2CorpseDetails2.getChild("FS2Body34");
		this.FS2Body35 = this.BackSeg2CorpseDetails2.getChild("FS2Body35");
		this.FS2Body36 = this.BackSeg2CorpseDetails2.getChild("FS2Body36");
		this.FS2Body37 = this.BackSeg2CorpseDetails2.getChild("FS2Body37");
		this.FS2Body38 = this.BackSeg2CorpseDetails2.getChild("FS2Body38");
		this.FS2Body39 = this.BackSeg2CorpseDetails2.getChild("FS2Body39");
		this.FS2Body43 = this.BackSeg2CorpseDetails2.getChild("FS2Body43");
		this.FS2Body44 = this.BackSeg2CorpseDetails2.getChild("FS2Body44");
		this.BackTumors = this.Segment.getChild("BackTumors");
		this.Tumor = this.BackTumors.getChild("Tumor");
		this.Tumor2 = this.BackTumors.getChild("Tumor2");
		this.Tumor3 = this.BackTumors.getChild("Tumor3");
		this.Tumor4 = this.BackTumors.getChild("Tumor4");
		this.Tumor5 = this.BackTumors.getChild("Tumor5");
		this.Tumor6 = this.BackTumors.getChild("Tumor6");
		this.Tumor7 = this.BackTumors.getChild("Tumor7");
		this.Tumor8 = this.BackTumors.getChild("Tumor8");
		this.Tumor9 = this.BackTumors.getChild("Tumor9");
		this.Tumor10 = this.BackTumors.getChild("Tumor10");
		this.Body2 = this.Segment.getChild("Body2");
		this.Body3 = this.Segment.getChild("Body3");
		this.Body1 = this.Segment.getChild("Body1");
		this.Brains = this.Segment.getChild("Brains");
		this.FrontBrains = this.Brains.getChild("FrontBrains");
		this.Brain1 = this.FrontBrains.getChild("Brain1");
		this.Brain2 = this.FrontBrains.getChild("Brain2");
		this.Brain11 = this.FrontBrains.getChild("Brain11");
		this.Brain3 = this.FrontBrains.getChild("Brain3");
		this.Brain4 = this.FrontBrains.getChild("Brain4");
		this.Brain5 = this.FrontBrains.getChild("Brain5");
		this.Brain19 = this.FrontBrains.getChild("Brain19");
		this.Brain20 = this.FrontBrains.getChild("Brain20");
		this.Brain26 = this.FrontBrains.getChild("Brain26");
		this.Brain27 = this.FrontBrains.getChild("Brain27");
		this.FrontBrains2 = this.Brains.getChild("FrontBrains2");
		this.Brain6 = this.FrontBrains2.getChild("Brain6");
		this.Brain7 = this.FrontBrains2.getChild("Brain7");
		this.Brain8 = this.FrontBrains2.getChild("Brain8");
		this.Brain9 = this.FrontBrains2.getChild("Brain9");
		this.Brain10 = this.FrontBrains2.getChild("Brain10");
		this.Brain12 = this.FrontBrains2.getChild("Brain12");
		this.Brain21 = this.FrontBrains2.getChild("Brain21");
		this.Brain25 = this.FrontBrains2.getChild("Brain25");
		this.FrontBrains3 = this.Brains.getChild("FrontBrains3");
		this.Brain13 = this.FrontBrains3.getChild("Brain13");
		this.Brain14 = this.FrontBrains3.getChild("Brain14");
		this.Brain15 = this.FrontBrains3.getChild("Brain15");
		this.Brain16 = this.FrontBrains3.getChild("Brain16");
		this.Brain17 = this.FrontBrains3.getChild("Brain17");
		this.Brain18 = this.FrontBrains3.getChild("Brain18");
		this.Brain22 = this.FrontBrains3.getChild("Brain22");
		this.Brain23 = this.Brain22.getChild("Brain23");
		this.Brain24 = this.FrontBrains3.getChild("Brain24");
		this.Corpses = this.Segment.getChild("Corpses");
		this.CenterBody13 = this.Corpses.getChild("CenterBody13");
		this.CenterBody14 = this.Corpses.getChild("CenterBody14");
		this.CenterBody15 = this.Corpses.getChild("CenterBody15");
		this.CenterBody16 = this.Corpses.getChild("CenterBody16");
		this.CenterBody17 = this.Corpses.getChild("CenterBody17");
		this.CenterBody18 = this.Corpses.getChild("CenterBody18");
		this.CenterBody19 = this.Corpses.getChild("CenterBody19");
		this.CenterBody20 = this.Corpses.getChild("CenterBody20");
		this.CenterBody21 = this.Corpses.getChild("CenterBody21");
		this.CenterBody22 = this.Corpses.getChild("CenterBody22");
		this.Corpses2 = this.Segment.getChild("Corpses2");
		this.CenterBody23 = this.Corpses2.getChild("CenterBody23");
		this.CenterBody24 = this.Corpses2.getChild("CenterBody24");
		this.CenterBody25 = this.Corpses2.getChild("CenterBody25");
		this.CenterBody26 = this.Corpses2.getChild("CenterBody26");
		this.CenterBody27 = this.Corpses2.getChild("CenterBody27");
		this.CenterBody28 = this.Corpses2.getChild("CenterBody28");
		this.CenterBody29 = this.Corpses2.getChild("CenterBody29");
		this.CenterBody30 = this.Corpses2.getChild("CenterBody30");
		this.CenterBody31 = this.Corpses2.getChild("CenterBody31");
		this.CenterBody32 = this.Corpses2.getChild("CenterBody32");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Segment = partdefinition.addOrReplaceChild("Segment", CubeListBuilder.create().texOffs(0, 0).addBox(-23.0F, -72.0F, -1.0F, 48.0F, 72.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 24.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition cube_r1 = Segment.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(294, 125).addBox(-8.0F, -12.0F, -23.0F, 18.0F, 21.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -80.0F, 18.0F, 0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r2 = Segment.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(426, 295).addBox(-8.0F, -12.0F, -18.0F, 12.0F, 16.0F, 19.0F, new CubeDeformation(0.0F))
				.texOffs(372, 422).addBox(-38.0F, -12.0F, -18.0F, 12.0F, 16.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.0F, -74.0F, 18.0F, 0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r3 = Segment.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(422, 340).addBox(-8.0F, -12.0F, -1.0F, 12.0F, 16.0F, 19.0F, new CubeDeformation(0.0F))
				.texOffs(164, 422).addBox(-38.0F, -12.0F, -1.0F, 12.0F, 16.0F, 19.0F, new CubeDeformation(0.0F))
				.texOffs(82, 293).addBox(-26.0F, -12.0F, -1.0F, 18.0F, 21.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.0F, 0.0F, 0.0F, -0.5672F, 0.0F, 0.0F));

		PartDefinition BackRibcageRight = Segment.addOrReplaceChild("BackRibcageRight", CubeListBuilder.create(), PartPose.offsetAndRotation(-21.0F, -27.0F, 13.0F, 0.0F, -0.829F, 0.0F));

		PartDefinition cube_r4 = BackRibcageRight.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(380, 261).addBox(-5.0F, 0.0F, -1.0F, 6.0F, 8.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -39.25F, 1.0F, 0.37F, 0.4404F, 0.7382F));

		PartDefinition cube_r5 = BackRibcageRight.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(116, 338).addBox(-5.0F, 0.0F, 3.0F, 6.0F, 8.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -45.25F, 1.0F, 0.37F, 0.4404F, 0.7382F));

		PartDefinition cube_r6 = BackRibcageRight.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(310, 453).addBox(-5.0F, 0.0F, 6.0F, 6.0F, 8.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -43.25F, -2.0F, 0.5668F, 0.0234F, 1.534F));

		PartDefinition cube_r7 = BackRibcageRight.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(136, 150).addBox(-5.0F, -33.0F, -1.0F, 6.0F, 53.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -1.75F, 4.0F, 0.0F, 0.5672F, 0.0F));

		PartDefinition cube_r8 = BackRibcageRight.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(108, 449).addBox(-5.0F, -8.0F, 6.0F, 6.0F, 8.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, 25.25F, -2.0F, -0.5668F, 0.0234F, -1.534F));

		PartDefinition cube_r9 = BackRibcageRight.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(280, 45).addBox(-5.0F, -8.0F, 3.0F, 6.0F, 8.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 27.25F, 1.0F, -0.37F, 0.4404F, -0.7382F));

		PartDefinition cube_r10 = BackRibcageRight.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(378, 136).addBox(-5.0F, -8.0F, -1.0F, 6.0F, 8.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 21.25F, 1.0F, -0.37F, 0.4404F, -0.7382F));

		PartDefinition cube_r11 = BackRibcageRight.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(166, 293).addBox(-5.0F, -38.0F, -1.0F, 6.0F, 58.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, -7.0F, 0.0F, -0.6109F, 0.0F));

		PartDefinition rib = BackRibcageRight.addOrReplaceChild("rib", CubeListBuilder.create(), PartPose.offset(4.0F, 0.0F, 26.0F));

		PartDefinition cube_r12 = rib.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(486, 0).addBox(-1.0F, -5.0F, -1.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.75F, 0.0F, 4.0F, 0.0873F, 1.7453F, 0.0F));

		PartDefinition cube_r13 = rib.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(486, 0).addBox(-1.0F, -5.0F, -1.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.2217F, 0.0F));

		PartDefinition rib2 = BackRibcageRight.addOrReplaceChild("rib2", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, -20.0F, 26.0F, 0.1309F, 0.0873F, 0.1745F));

		PartDefinition cube_r14 = rib2.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(490, 4).addBox(-1.0F, -5.0F, -1.0F, 5.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.75F, 0.0F, 4.0F, 0.2182F, 1.7453F, 0.0F));

		PartDefinition cube_r15 = rib2.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(486, 0).addBox(-1.0F, -5.0F, -1.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.2217F, 0.0F));

		PartDefinition rib3 = BackRibcageRight.addOrReplaceChild("rib3", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, 18.0F, 26.0F, 0.035F, 0.2595F, 0.1355F));

		PartDefinition cube_r16 = rib3.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(491, 5).addBox(-1.0F, -5.0F, -1.0F, 5.0F, 5.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.75F, 0.0F, 4.0F, 0.0873F, 1.7453F, 0.0F));

		PartDefinition cube_r17 = rib3.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(486, 0).addBox(-1.0F, -5.0F, -1.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.2217F, 0.0F));

		PartDefinition rib4 = BackRibcageRight.addOrReplaceChild("rib4", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, -28.0F, 26.0F, 0.0F, 0.0F, -0.3054F));

		PartDefinition cube_r18 = rib4.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(486, 0).addBox(-1.0F, -5.0F, -1.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.75F, 0.0F, 3.0F, -0.0164F, 0.392F, -0.0922F));

		PartDefinition cube_r19 = rib4.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(486, 0).addBox(-1.0F, -5.0F, -1.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.2217F, 0.0F));

		PartDefinition rib5 = BackRibcageRight.addOrReplaceChild("rib5", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, 12.0F, 26.0F, 0.3927F, 0.0F, -0.0873F));

		PartDefinition cube_r20 = rib5.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(486, 0).addBox(-1.0F, -5.0F, -1.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.75F, 0.0F, 3.0F, -0.5356F, 0.867F, -0.372F));

		PartDefinition cube_r21 = rib5.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(486, 0).addBox(-1.0F, -5.0F, -1.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.2217F, 0.0F));

		PartDefinition FrontSeg2CorpseDetails = BackRibcageRight.addOrReplaceChild("FrontSeg2CorpseDetails", CubeListBuilder.create(), PartPose.offsetAndRotation(-32.75F, -19.25F, 30.0F, -0.5672F, 0.0F, 0.0F));

		PartDefinition FS2Body1 = FrontSeg2CorpseDetails.addOrReplaceChild("FS2Body1", CubeListBuilder.create(), PartPose.offsetAndRotation(40.0928F, -14.4106F, -27.1462F, 0.132F, 0.7022F, -0.7426F));

		PartDefinition Leg_r1 = FS2Body1.addOrReplaceChild("Leg_r1", CubeListBuilder.create().texOffs(731, 25).addBox(-1.1031F, -0.7548F, -1.73F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.4672F, 2.2911F, 5.6196F, -0.1597F, -0.7638F, 0.5852F));

		PartDefinition Arm_r1 = FS2Body1.addOrReplaceChild("Arm_r1", CubeListBuilder.create().texOffs(731, 25).addBox(-0.5219F, -0.4371F, -1.2876F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7693F, -3.2271F, 2.7196F, -0.0232F, -0.8265F, 0.2967F));

		PartDefinition Arm_r2 = FS2Body1.addOrReplaceChild("Arm_r2", CubeListBuilder.create().texOffs(731, 25).addBox(-0.6482F, -1.3468F, -1.5882F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.283F, -0.6274F, -6.7458F, -0.0163F, 0.2642F, 0.2753F));

		PartDefinition TorsoBase_r1 = FS2Body1.addOrReplaceChild("TorsoBase_r1", CubeListBuilder.create().texOffs(731, 25).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.376F, 1.0111F, 1.8956F, -0.1286F, -0.4614F, 0.5318F));

		PartDefinition TorsoTop_r1 = FS2Body1.addOrReplaceChild("TorsoTop_r1", CubeListBuilder.create().texOffs(731, 25).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(731, 25).addBox(-14.0F, -5.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4072F, 1.6966F, 0.4934F, -0.0177F, -0.4775F, 0.2877F));

		PartDefinition Jaw_r1 = FS2Body1.addOrReplaceChild("Jaw_r1", CubeListBuilder.create().texOffs(731, 25).addBox(-0.752F, -4.9611F, -3.8866F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7147F, -0.3831F, -2.47F, -0.1692F, -0.2135F, 0.7249F));

		PartDefinition FS2Body2 = FrontSeg2CorpseDetails.addOrReplaceChild("FS2Body2", CubeListBuilder.create(), PartPose.offset(31.0F, 22.0F, 0.0F));

		PartDefinition Leg_r2 = FS2Body2.addOrReplaceChild("Leg_r2", CubeListBuilder.create().texOffs(731, 25).addBox(-1.3621F, -0.8419F, -1.4136F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4096F, -3.5211F, -3.0704F, -0.2978F, -0.1848F, -0.5394F));

		PartDefinition Leg_r3 = FS2Body2.addOrReplaceChild("Leg_r3", CubeListBuilder.create().texOffs(731, 25).addBox(-1.2758F, -0.3457F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5286F, -3.3013F, 1.75F, 0.211F, 0.056F, -0.2559F));

		PartDefinition Arm_r3 = FS2Body2.addOrReplaceChild("Arm_r3", CubeListBuilder.create().texOffs(731, 25).addBox(-0.836F, -1.3941F, -1.8523F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2286F, -14.7844F, -3.5737F, -0.7665F, -0.1875F, 0.2367F));

		PartDefinition Head_r1 = FS2Body2.addOrReplaceChild("Head_r1", CubeListBuilder.create().texOffs(731, 25).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.167F, -16.9397F, 2.5094F, 1.8953F, -1.1912F, -2.0859F));

		PartDefinition TorsoTop_r2 = FS2Body2.addOrReplaceChild("TorsoTop_r2", CubeListBuilder.create().texOffs(731, 25).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, -0.2921F, 0.0905F, 0.2921F));

		PartDefinition TorsoBase_r2 = FS2Body2.addOrReplaceChild("TorsoBase_r2", CubeListBuilder.create().texOffs(731, 25).addBox(-2.5F, -4.0F, -3.25F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -5.0F, -0.5F, 0.0F, 0.0F, 0.3927F));

		PartDefinition FS2Body3 = FrontSeg2CorpseDetails.addOrReplaceChild("FS2Body3", CubeListBuilder.create(), PartPose.offsetAndRotation(30.6712F, -0.8876F, -16.8238F, 2.7914F, -1.1572F, 0.0281F));

		PartDefinition Leg_r4 = FS2Body3.addOrReplaceChild("Leg_r4", CubeListBuilder.create().texOffs(731, 25).addBox(-1.5F, -2.0F, -5.0F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.8159F, -2.3674F, 1.5033F, -2.5447F, 0.613F, -1.6654F));

		PartDefinition TorsoBase_r3 = FS2Body3.addOrReplaceChild("TorsoBase_r3", CubeListBuilder.create().texOffs(731, 25).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.96F, -1.6167F, -3.4316F, -0.9443F, 0.4081F, 0.0114F));

		PartDefinition Arm_r4 = FS2Body3.addOrReplaceChild("Arm_r4", CubeListBuilder.create().texOffs(731, 25).addBox(-1.081F, -0.6698F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.3317F, 2.1134F, 1.0678F, -0.4749F, -0.0861F, -0.0821F));

		PartDefinition Arm_r5 = FS2Body3.addOrReplaceChild("Arm_r5", CubeListBuilder.create().texOffs(731, 25).addBox(-1.0504F, -2.0967F, -0.1748F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3079F, 3.3228F, 3.853F, -0.6895F, 0.5305F, 0.4982F));

		PartDefinition TorsoBottom_r1 = FS2Body3.addOrReplaceChild("TorsoBottom_r1", CubeListBuilder.create().texOffs(731, 25).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8747F, 1.1196F, 0.8638F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition Head_r2 = FS2Body3.addOrReplaceChild("Head_r2", CubeListBuilder.create().texOffs(731, 25).addBox(-4.2978F, -7.59F, -3.3479F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.13F, 4.0992F, 2.9916F, -2.6335F, 0.6629F, -0.1841F));

		PartDefinition FS2Body4 = FrontSeg2CorpseDetails.addOrReplaceChild("FS2Body4", CubeListBuilder.create().texOffs(731, 25).addBox(-6.0F, -3.0F, -4.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(37.75F, -3.0F, -6.0F, 1.8012F, -1.223F, -1.5377F));

		PartDefinition Leg_r5 = FS2Body4.addOrReplaceChild("Leg_r5", CubeListBuilder.create().texOffs(731, 25).addBox(-4.0F, -1.5F, -1.5F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3241F, 0.8525F, -2.1658F, 0.0088F, 0.4082F, 0.6342F));

		PartDefinition Head_r3 = FS2Body4.addOrReplaceChild("Head_r3", CubeListBuilder.create().texOffs(731, 25).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.365F, 1.0059F, 4.1978F, -0.1344F, 0.0263F, 0.1684F));

		PartDefinition Arm_r6 = FS2Body4.addOrReplaceChild("Arm_r6", CubeListBuilder.create().texOffs(731, 25).addBox(-1.5F, -1.5F, -8.5F, 3.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.6785F, -2.7301F, 5.7825F, -0.2187F, -0.6429F, 0.1325F));

		PartDefinition TorsoTop_r3 = FS2Body4.addOrReplaceChild("TorsoTop_r3", CubeListBuilder.create().texOffs(731, 25).addBox(-3.75F, -1.25F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, -1.5F, 7.0F, -0.0699F, 0.2698F, 0.4077F));

		PartDefinition FS2Body5 = FrontSeg2CorpseDetails.addOrReplaceChild("FS2Body5", CubeListBuilder.create(), PartPose.offsetAndRotation(23.6375F, 2.5832F, -30.3672F, 0.246F, 0.1514F, -0.7905F));

		PartDefinition TorsoBase_r4 = FS2Body5.addOrReplaceChild("TorsoBase_r4", CubeListBuilder.create().texOffs(731, 25).addBox(-3.0F, -2.5F, -4.0F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6797F, 3.274F, 1.5314F, 0.2616F, 0.0113F, -1.0893F));

		PartDefinition TorsoTop_r4 = FS2Body5.addOrReplaceChild("TorsoTop_r4", CubeListBuilder.create().texOffs(731, 25).addBox(-8.8585F, -2.3037F, -4.0213F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1368F, -0.3406F, -2.4406F));

		PartDefinition TorsoTop_r5 = FS2Body5.addOrReplaceChild("TorsoTop_r5", CubeListBuilder.create().texOffs(731, 25).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r4 = FS2Body5.addOrReplaceChild("Head_r4", CubeListBuilder.create().texOffs(731, 25).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.6455F, 0.4072F, -0.0777F));

		PartDefinition FS2Body6 = FrontSeg2CorpseDetails.addOrReplaceChild("FS2Body6", CubeListBuilder.create(), PartPose.offsetAndRotation(21.75F, 10.6707F, -21.3576F, -1.5904F, 1.1755F, 2.4139F));

		PartDefinition Leg_r6 = FS2Body6.addOrReplaceChild("Leg_r6", CubeListBuilder.create().texOffs(731, 25).addBox(-0.336F, -1.8936F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8845F, -2.5592F, -4.5018F, -0.8843F, 0.9235F, 0.0354F));

		PartDefinition TorsoBase_r5 = FS2Body6.addOrReplaceChild("TorsoBase_r5", CubeListBuilder.create().texOffs(731, 25).addBox(-4.0F, -4.0F, -2.75F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8042F, -0.1988F, -4.3066F, -0.4485F, 0.4285F, 0.1972F));

		PartDefinition Arm_r7 = FS2Body6.addOrReplaceChild("Arm_r7", CubeListBuilder.create().texOffs(731, 25).addBox(-1.081F, -1.1698F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, 0.9938F, 2.204F, 2.3868F, 0.3569F, 1.7879F));

		PartDefinition Arm_r8 = FS2Body6.addOrReplaceChild("Arm_r8", CubeListBuilder.create().texOffs(731, 25).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7504F, -0.4172F, 4.1598F, -0.8274F, 0.6507F, 0.0884F));

		PartDefinition TorsoBottom_r2 = FS2Body6.addOrReplaceChild("TorsoBottom_r2", CubeListBuilder.create().texOffs(731, 25).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition FS2Body7 = FrontSeg2CorpseDetails.addOrReplaceChild("FS2Body7", CubeListBuilder.create(), PartPose.offsetAndRotation(28.75F, 9.8293F, -8.3576F, 2.5273F, -0.2143F, -1.6131F));

		PartDefinition Leg_r7 = FS2Body7.addOrReplaceChild("Leg_r7", CubeListBuilder.create().texOffs(731, 25).addBox(-0.336F, -8.6064F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8845F, 4.5592F, -3.5018F, 0.234F, -0.5178F, 1.4767F));

		PartDefinition Leg_r8 = FS2Body7.addOrReplaceChild("Leg_r8", CubeListBuilder.create().texOffs(731, 25).addBox(-0.336F, 0.3936F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8845F, 4.5592F, -3.5018F, 1.4744F, -0.2937F, 1.281F));

		PartDefinition TorsoBase_r6 = FS2Body7.addOrReplaceChild("TorsoBase_r6", CubeListBuilder.create().texOffs(731, 25).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, -2.2954F, 0.9443F, 0.4081F, -0.0114F));

		PartDefinition Arm_r9 = FS2Body7.addOrReplaceChild("Arm_r9", CubeListBuilder.create().texOffs(731, 25).addBox(-1.081F, -2.3302F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, -0.9938F, 2.204F, 0.4749F, -0.0861F, 0.0821F));

		PartDefinition Arm_r10 = FS2Body7.addOrReplaceChild("Arm_r10", CubeListBuilder.create().texOffs(731, 25).addBox(-3.0019F, -1.0747F, -6.8878F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2454F, -2.6507F, 4.0053F, 0.5679F, 0.5824F, -0.2421F));

		PartDefinition TorsoTop_r6 = FS2Body7.addOrReplaceChild("TorsoTop_r6", CubeListBuilder.create().texOffs(731, 25).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r5 = FS2Body7.addOrReplaceChild("Head_r5", CubeListBuilder.create().texOffs(731, 25).addBox(-4.5F, -4.75F, -4.5F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, 7.4599F, 1.4988F, 0.6701F, -0.0532F));

		PartDefinition FS2Body8 = FrontSeg2CorpseDetails.addOrReplaceChild("FS2Body8", CubeListBuilder.create(), PartPose.offsetAndRotation(33.75F, 26.8293F, 9.6424F, -0.259F, -0.1579F, 1.7716F));

		PartDefinition Arm_r11 = FS2Body8.addOrReplaceChild("Arm_r11", CubeListBuilder.create().texOffs(731, 25).addBox(-1.081F, -2.3302F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, -0.9938F, 2.204F, 1.6609F, -0.5587F, -1.5066F));

		PartDefinition TorsoBase_r7 = FS2Body8.addOrReplaceChild("TorsoBase_r7", CubeListBuilder.create().texOffs(731, 25).addBox(-3.5F, -2.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, -2.2954F, 0.4741F, 0.461F, -0.0476F));

		PartDefinition TorsoTop_r7 = FS2Body8.addOrReplaceChild("TorsoTop_r7", CubeListBuilder.create().texOffs(731, 25).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r6 = FS2Body8.addOrReplaceChild("Head_r6", CubeListBuilder.create().texOffs(731, 25).addBox(-4.5F, -4.75F, -4.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, 7.4599F, 1.2101F, -0.0972F, 0.2852F));

		PartDefinition FS2Body9 = FrontSeg2CorpseDetails.addOrReplaceChild("FS2Body9", CubeListBuilder.create(), PartPose.offsetAndRotation(19.75F, 27.8293F, -9.6424F, -2.669F, -1.3022F, 1.7271F));

		PartDefinition Leg_r9 = FS2Body9.addOrReplaceChild("Leg_r9", CubeListBuilder.create().texOffs(731, 25).addBox(-2.664F, -8.6064F, -1.2202F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8845F, 4.5592F, 3.5018F, -0.234F, -0.5178F, -1.4767F));

		PartDefinition Leg_r10 = FS2Body9.addOrReplaceChild("Leg_r10", CubeListBuilder.create().texOffs(731, 25).addBox(-2.664F, 0.3936F, -1.2202F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8845F, 4.5592F, 3.5018F, -1.4744F, -0.2937F, -1.281F));

		PartDefinition TorsoBase_r8 = FS2Body9.addOrReplaceChild("TorsoBase_r8", CubeListBuilder.create().texOffs(731, 25).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8347F, 2.7363F, 2.2954F, -0.9443F, 0.4081F, 0.0114F));

		PartDefinition Arm_r12 = FS2Body9.addOrReplaceChild("Arm_r12", CubeListBuilder.create().texOffs(731, 25).addBox(-1.919F, -2.3302F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.4569F, -0.9938F, -2.204F, -0.4749F, -0.0861F, -0.0821F));

		PartDefinition Arm_r13 = FS2Body9.addOrReplaceChild("Arm_r13", CubeListBuilder.create().texOffs(731, 25).addBox(0.0019F, -1.0747F, -1.1122F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2454F, -2.6507F, -4.0053F, -0.5679F, 0.5824F, 0.2421F));

		PartDefinition TorsoTop_r8 = FS2Body9.addOrReplaceChild("TorsoTop_r8", CubeListBuilder.create().texOffs(731, 25).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition Head_r7 = FS2Body9.addOrReplaceChild("Head_r7", CubeListBuilder.create().texOffs(731, 25).addBox(-3.5F, -4.75F, -2.5F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1049F, -3.9697F, -7.4599F, -1.4988F, 0.6701F, 0.0532F));

		PartDefinition FS2Body10 = FrontSeg2CorpseDetails.addOrReplaceChild("FS2Body10", CubeListBuilder.create(), PartPose.offsetAndRotation(26.8288F, 27.3876F, 5.8238F, -2.6349F, -0.5289F, -0.8158F));

		PartDefinition Leg_r11 = FS2Body10.addOrReplaceChild("Leg_r11", CubeListBuilder.create().texOffs(731, 25).addBox(-1.5F, -1.0F, -5.0F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.8159F, 2.3674F, -1.5033F, -2.5447F, 0.613F, -1.6654F));

		PartDefinition TorsoBase_r9 = FS2Body10.addOrReplaceChild("TorsoBase_r9", CubeListBuilder.create().texOffs(731, 25).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.96F, 1.6167F, 3.4316F, -0.9443F, 0.4081F, 0.0114F));

		PartDefinition Arm_r14 = FS2Body10.addOrReplaceChild("Arm_r14", CubeListBuilder.create().texOffs(731, 25).addBox(-1.919F, -2.3303F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.3317F, -2.1134F, -1.0678F, -0.4749F, -0.0861F, -0.0821F));

		PartDefinition Arm_r15 = FS2Body10.addOrReplaceChild("Arm_r15", CubeListBuilder.create().texOffs(731, 25).addBox(-4.9496F, -0.9033F, -8.8252F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3079F, -3.3228F, -3.853F, -0.9353F, 0.8543F, -0.1475F));

		PartDefinition TorsoTop_r9 = FS2Body10.addOrReplaceChild("TorsoTop_r9", CubeListBuilder.create().texOffs(731, 25).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8747F, -1.1196F, -0.8638F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition FS2Body11 = FrontSeg2CorpseDetails.addOrReplaceChild("FS2Body11", CubeListBuilder.create(), PartPose.offsetAndRotation(30.75F, -9.9455F, -32.2449F, 1.8305F, -0.9271F, -1.474F));

		PartDefinition Leg_r12 = FS2Body11.addOrReplaceChild("Leg_r12", CubeListBuilder.create().texOffs(731, 25).addBox(-0.6458F, -1.7975F, -5.4265F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2884F, 5.4707F, 4.3625F, -0.6333F, -0.2284F, 0.6041F));

		PartDefinition TorsoBase_r10 = FS2Body11.addOrReplaceChild("TorsoBase_r10", CubeListBuilder.create().texOffs(731, 25).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8347F, 2.7363F, 2.2954F, -0.9443F, 0.4081F, 0.0114F));

		PartDefinition Arm_r16 = FS2Body11.addOrReplaceChild("Arm_r16", CubeListBuilder.create().texOffs(731, 25).addBox(-1.919F, -2.3303F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.4569F, -0.9938F, -2.2041F, -1.1287F, -0.1787F, -0.013F));

		PartDefinition TorsoTop_r10 = FS2Body11.addOrReplaceChild("TorsoTop_r10", CubeListBuilder.create().texOffs(731, 25).addBox(-3.1785F, -2.7821F, -4.1303F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, -0.4348F, -0.2187F, 0.0357F));

		PartDefinition FS2Body12 = FrontSeg2CorpseDetails.addOrReplaceChild("FS2Body12", CubeListBuilder.create(), PartPose.offsetAndRotation(40.6375F, 45.2279F, 13.4909F, 1.2471F, -0.2815F, -1.1018F));

		PartDefinition TorsoBase_r11 = FS2Body12.addOrReplaceChild("TorsoBase_r11", CubeListBuilder.create().texOffs(731, 25).addBox(-3.0F, -0.5F, -4.0F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6797F, -3.274F, 1.5314F, -0.2616F, 0.0113F, 1.0893F));

		PartDefinition TorsoBottom_r3 = FS2Body12.addOrReplaceChild("TorsoBottom_r3", CubeListBuilder.create().texOffs(731, 25).addBox(-8.8585F, -0.6963F, -4.0213F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, 1.187F, -1.0061F, -0.6379F, -1.0548F, 1.7291F));

		PartDefinition TorsoBottom_r4 = FS2Body12.addOrReplaceChild("TorsoBottom_r4", CubeListBuilder.create().texOffs(731, 25).addBox(-10.0F, -2.25F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, 3.3286F, 2.3866F, -0.0283F, -0.1085F, 0.4234F));

		PartDefinition Head_r8 = FS2Body12.addOrReplaceChild("Head_r8", CubeListBuilder.create().texOffs(731, 25).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, 3.3286F, 2.3866F, -0.6455F, 0.4072F, 0.0777F));

		PartDefinition FS2Body13 = FrontSeg2CorpseDetails.addOrReplaceChild("FS2Body13", CubeListBuilder.create(), PartPose.offsetAndRotation(32.75F, 43.9055F, 11.948F, 1.743F, -0.3863F, -1.9861F));

		PartDefinition Leg_r13 = FS2Body13.addOrReplaceChild("Leg_r13", CubeListBuilder.create().texOffs(731, 25).addBox(-0.6458F, -1.2025F, -5.4265F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2884F, -5.4707F, 4.3625F, 0.6333F, -0.2284F, -0.6041F));

		PartDefinition TorsoBase_r12 = FS2Body13.addOrReplaceChild("TorsoBase_r12", CubeListBuilder.create().texOffs(731, 25).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8347F, -2.7363F, 2.2954F, 0.9443F, 0.4081F, -0.0114F));

		PartDefinition Arm_r17 = FS2Body13.addOrReplaceChild("Arm_r17", CubeListBuilder.create().texOffs(731, 25).addBox(-1.919F, -0.6698F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.4569F, 0.9938F, -2.204F, 1.1287F, -0.1787F, 0.013F));

		PartDefinition TorsoBottom_r5 = FS2Body13.addOrReplaceChild("TorsoBottom_r5", CubeListBuilder.create().texOffs(731, 25).addBox(-3.1785F, -1.2179F, -4.1303F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.4348F, -0.2187F, -0.0357F));

		PartDefinition BackRibcageLeft = Segment.addOrReplaceChild("BackRibcageLeft", CubeListBuilder.create(), PartPose.offsetAndRotation(23.0F, -27.0F, 13.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r22 = BackRibcageLeft.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(414, 170).addBox(-1.0F, 0.0F, -1.0F, 6.0F, 8.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -39.25F, 1.0F, 0.37F, -0.4404F, -0.7382F));

		PartDefinition cube_r23 = BackRibcageLeft.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(434, 422).addBox(-1.0F, 0.0F, 3.0F, 6.0F, 8.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -45.25F, 1.0F, 0.37F, -0.4404F, -0.7382F));

		PartDefinition cube_r24 = BackRibcageLeft.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(268, 454).addBox(-1.0F, 0.0F, 6.0F, 6.0F, 8.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0F, -43.25F, -2.0F, 0.5668F, -0.0234F, -1.534F));

		PartDefinition cube_r25 = BackRibcageLeft.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(0, 193).addBox(-1.0F, -33.0F, -1.0F, 6.0F, 53.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, -1.75F, 4.0F, 0.0F, -0.5672F, 0.0F));

		PartDefinition cube_r26 = BackRibcageLeft.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(226, 454).addBox(-1.0F, -8.0F, 6.0F, 6.0F, 8.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0F, 25.25F, -2.0F, -0.5668F, -0.0234F, 1.534F));

		PartDefinition cube_r27 = BackRibcageLeft.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(310, 427).addBox(-1.0F, -8.0F, 3.0F, 6.0F, 8.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 27.25F, 1.0F, -0.37F, -0.4404F, 0.7382F));

		PartDefinition cube_r28 = BackRibcageLeft.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(372, 388).addBox(-1.0F, -8.0F, -1.0F, 6.0F, 8.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 21.25F, 1.0F, -0.37F, -0.4404F, 0.7382F));

		PartDefinition cube_r29 = BackRibcageLeft.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(294, 170).addBox(-1.0F, -38.0F, -1.0F, 6.0F, 58.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, -7.0F, 0.0F, 0.6109F, 0.0F));

		PartDefinition rib6 = BackRibcageLeft.addOrReplaceChild("rib6", CubeListBuilder.create(), PartPose.offset(-4.0F, -8.0F, 26.0F));

		PartDefinition cube_r30 = rib6.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(486, 0).addBox(-4.0F, -5.0F, -1.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.75F, 0.0F, 4.0F, 0.0873F, -1.7453F, 0.0F));

		PartDefinition cube_r31 = rib6.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(486, 0).addBox(-4.0F, -5.0F, -1.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.2217F, 0.0F));

		PartDefinition rib7 = BackRibcageLeft.addOrReplaceChild("rib7", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, 4.0F, 26.0F, 0.1309F, -0.0873F, -0.1745F));

		PartDefinition cube_r32 = rib7.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(490, 4).addBox(-4.0F, -5.0F, -1.0F, 5.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.75F, 0.0F, 4.0F, 0.2182F, -1.7453F, 0.0F));

		PartDefinition cube_r33 = rib7.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(486, 0).addBox(-4.0F, -5.0F, -1.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.2217F, 0.0F));

		PartDefinition rib8 = BackRibcageLeft.addOrReplaceChild("rib8", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, 14.0F, 26.0F, 0.143F, -0.2201F, -0.5831F));

		PartDefinition cube_r34 = rib8.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(491, 5).addBox(-4.0F, -5.0F, -1.0F, 5.0F, 5.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.75F, 0.0F, 4.0F, 0.0873F, -1.7453F, 0.0F));

		PartDefinition cube_r35 = rib8.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(486, 0).addBox(-4.0F, -5.0F, -1.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.2217F, 0.0F));

		PartDefinition rib9 = BackRibcageLeft.addOrReplaceChild("rib9", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, -22.0F, 26.0F, 0.0F, 0.0F, 0.3054F));

		PartDefinition cube_r36 = rib9.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(486, 0).addBox(-4.0F, -5.0F, -1.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.75F, 0.0F, 3.0F, -0.0164F, -0.392F, 0.0922F));

		PartDefinition cube_r37 = rib9.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(486, 0).addBox(-4.0F, -5.0F, -1.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.2217F, 0.0F));

		PartDefinition rib10 = BackRibcageLeft.addOrReplaceChild("rib10", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, -32.0F, 26.0F, 0.3927F, 0.0F, 0.0873F));

		PartDefinition cube_r38 = rib10.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(486, 0).addBox(-4.0F, -5.0F, -1.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.75F, 0.0F, 3.0F, -0.5356F, -0.867F, 0.372F));

		PartDefinition cube_r39 = rib10.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(486, 0).addBox(-4.0F, -5.0F, -1.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.2217F, 0.0F));

		PartDefinition CenterCorpseDetails = BackRibcageLeft.addOrReplaceChild("CenterCorpseDetails", CubeListBuilder.create(), PartPose.offset(45.6727F, -4.25F, 17.2967F));

		PartDefinition CenterBody1 = CenterCorpseDetails.addOrReplaceChild("CenterBody1", CubeListBuilder.create(), PartPose.offset(-34.0F, 0.0F, -15.0F));

		PartDefinition Leg_r14 = CenterBody1.addOrReplaceChild("Leg_r14", CubeListBuilder.create().texOffs(730, 19).addBox(-1.5F, -4.75F, 0.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4423F, 0.867F, 2.4473F, 0.3488F, 0.0149F, -0.041F));

		PartDefinition Leg_r15 = CenterBody1.addOrReplaceChild("Leg_r15", CubeListBuilder.create().texOffs(730, 19).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.218F, -0.0094F, -0.0426F));

		PartDefinition Arm_r18 = CenterBody1.addOrReplaceChild("Arm_r18", CubeListBuilder.create().texOffs(730, 19).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r9 = CenterBody1.addOrReplaceChild("Head_r9", CubeListBuilder.create().texOffs(730, 19).addBox(-4.0F, -2.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9319F, -17.8684F, -2.7962F, 0.2921F, 0.0905F, 0.2751F));

		PartDefinition TorsoTop_r11 = CenterBody1.addOrReplaceChild("TorsoTop_r11", CubeListBuilder.create().texOffs(730, 19).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r13 = CenterBody1.addOrReplaceChild("TorsoBase_r13", CubeListBuilder.create().texOffs(730, 19).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition CenterBody2 = CenterCorpseDetails.addOrReplaceChild("CenterBody2", CubeListBuilder.create(), PartPose.offsetAndRotation(-46.0F, -36.0F, 3.0F, 0.0F, 0.0F, 1.3526F));

		PartDefinition Arm_r19 = CenterBody2.addOrReplaceChild("Arm_r19", CubeListBuilder.create().texOffs(730, 19).addBox(-0.3011F, -1.6115F, -0.7522F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8291F, -2.1266F, -2.0948F, 0.1321F, -0.6937F, -0.6672F));

		PartDefinition Arm_r20 = CenterBody2.addOrReplaceChild("Arm_r20", CubeListBuilder.create().texOffs(730, 19).addBox(-2.0166F, -1.7605F, -0.99F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.33F, 0.0543F, -8.3035F, -0.705F, -0.9349F, -0.0071F));

		PartDefinition TorsoBottom_r6 = CenterBody2.addOrReplaceChild("TorsoBottom_r6", CubeListBuilder.create().texOffs(730, 19).addBox(0.6473F, -0.2111F, -1.0111F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.885F, 4.8781F, -1.2293F, 0.4207F, -1.4447F, -1.2856F));

		PartDefinition TorsoBottom_r7 = CenterBody2.addOrReplaceChild("TorsoBottom_r7", CubeListBuilder.create().texOffs(730, 19).addBox(-3.5F, -1.0F, -3.5F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5228F, 2.6983F, 0.7538F, -0.7071F, -0.6554F, -0.1855F));

		PartDefinition TorsoTop_r12 = CenterBody2.addOrReplaceChild("TorsoTop_r12", CubeListBuilder.create().texOffs(730, 19).addBox(-4.0F, -2.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4556F, 0.0F, -3.7013F, -0.358F, -0.6554F, -0.1855F));

		PartDefinition CenterBody3 = CenterCorpseDetails.addOrReplaceChild("CenterBody3", CubeListBuilder.create(), PartPose.offsetAndRotation(-44.5056F, -4.3398F, 3.6864F, 0.2996F, -0.4159F, -0.164F));

		PartDefinition Leg_r16 = CenterBody3.addOrReplaceChild("Leg_r16", CubeListBuilder.create().texOffs(730, 19).addBox(-1.3621F, -0.8419F, -1.5864F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4032F, 4.7879F, 2.3728F, -0.0397F, -0.0241F, -0.177F));

		PartDefinition Leg_r17 = CenterBody3.addOrReplaceChild("Leg_r17", CubeListBuilder.create().texOffs(730, 19).addBox(-1.2758F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.773F, 5.0385F, -2.4364F, -0.2132F, -0.0469F, -0.2132F));

		PartDefinition Arm_r21 = CenterBody3.addOrReplaceChild("Arm_r21", CubeListBuilder.create().texOffs(730, 19).addBox(-0.836F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2342F, -6.4446F, 2.8873F, 2.007F, 0.9774F, 0.5593F));

		PartDefinition TorsoTop_r13 = CenterBody3.addOrReplaceChild("TorsoTop_r13", CubeListBuilder.create().texOffs(730, 19).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0056F, -0.6602F, -0.6864F, 0.2921F, -0.0905F, 0.2921F));

		PartDefinition TorsoBase_r14 = CenterBody3.addOrReplaceChild("TorsoBase_r14", CubeListBuilder.create().texOffs(730, 19).addBox(-1.75F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4944F, 3.3398F, -0.1864F, 0.0411F, -0.3027F, 0.2555F));

		PartDefinition CenterBody4 = CenterCorpseDetails.addOrReplaceChild("CenterBody4", CubeListBuilder.create(), PartPose.offsetAndRotation(-41.75F, -34.1707F, -4.6424F, 0.0913F, 0.6324F, 0.0871F));

		PartDefinition TorsoBase_r15 = CenterBody4.addOrReplaceChild("TorsoBase_r15", CubeListBuilder.create().texOffs(730, 19).addBox(-3.0F, -0.5F, -3.25F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8042F, 2.1988F, 3.3066F, -0.7795F, 0.461F, 0.0476F));

		PartDefinition Arm_r22 = CenterBody4.addOrReplaceChild("Arm_r22", CubeListBuilder.create().texOffs(730, 19).addBox(-1.919F, -2.3302F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.457F, -0.9938F, -2.204F, -1.0611F, -0.2558F, 0.192F));

		PartDefinition Arm_r23 = CenterBody4.addOrReplaceChild("Arm_r23", CubeListBuilder.create().texOffs(730, 19).addBox(0.0019F, -1.0747F, -1.1122F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2454F, -2.6507F, -4.0053F, -0.3089F, 0.9815F, -0.0943F));

		PartDefinition TorsoTop_r14 = CenterBody4.addOrReplaceChild("TorsoTop_r14", CubeListBuilder.create().texOffs(730, 19).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition Head_r10 = CenterBody4.addOrReplaceChild("Head_r10", CubeListBuilder.create().texOffs(730, 19).addBox(-3.5F, -4.75F, -3.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1049F, -3.9697F, -7.4599F, -1.2101F, -0.0972F, -0.2852F));

		PartDefinition CenterBody5 = CenterCorpseDetails.addOrReplaceChild("CenterBody5", CubeListBuilder.create(), PartPose.offsetAndRotation(-40.75F, -10.3293F, -3.6424F, -1.6224F, 0.9615F, 0.6928F));

		PartDefinition TorsoBase_r16 = CenterBody5.addOrReplaceChild("TorsoBase_r16", CubeListBuilder.create().texOffs(730, 19).addBox(-3.0F, -2.5F, -3.25F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8042F, -2.1988F, 3.3066F, 0.7795F, 0.461F, -0.0476F));

		PartDefinition Arm_r24 = CenterBody5.addOrReplaceChild("Arm_r24", CubeListBuilder.create().texOffs(730, 19).addBox(-1.919F, -0.6698F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.457F, 0.9938F, -2.204F, 1.0611F, -0.2558F, -0.192F));

		PartDefinition Arm_r25 = CenterBody5.addOrReplaceChild("Arm_r25", CubeListBuilder.create().texOffs(730, 19).addBox(0.0019F, -1.9253F, -1.1122F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2454F, 2.6507F, -4.0053F, 0.3089F, 0.9815F, 0.0943F));

		PartDefinition TorsoBottom_r8 = CenterBody5.addOrReplaceChild("TorsoBottom_r8", CubeListBuilder.create().texOffs(730, 19).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r11 = CenterBody5.addOrReplaceChild("Head_r11", CubeListBuilder.create().texOffs(730, 19).addBox(-3.5F, -3.25F, -3.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1049F, 3.9697F, -7.4599F, 1.2101F, -0.0972F, 0.2852F));

		PartDefinition CenterBody6 = CenterCorpseDetails.addOrReplaceChild("CenterBody6", CubeListBuilder.create(), PartPose.offsetAndRotation(-46.5F, 27.5F, 3.0F, 0.8415F, 0.2774F, 0.4652F));

		PartDefinition Arm_r26 = CenterBody6.addOrReplaceChild("Arm_r26", CubeListBuilder.create().texOffs(730, 19).addBox(-2.6989F, -1.3885F, -0.7522F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8291F, 2.1266F, -2.0948F, -0.1321F, 0.6937F, -0.6672F));

		PartDefinition Arm_r27 = CenterBody6.addOrReplaceChild("Arm_r27", CubeListBuilder.create().texOffs(730, 19).addBox(-0.9834F, -1.2395F, -0.99F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.33F, -0.0543F, -8.3035F, -2.845F, -0.717F, 2.6241F));

		PartDefinition TorsoTop_r15 = CenterBody6.addOrReplaceChild("TorsoTop_r15", CubeListBuilder.create().texOffs(730, 19).addBox(-3.6473F, -2.7889F, -1.0111F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.885F, -4.8781F, -1.2293F, -0.4207F, 1.4447F, -1.2856F));

		PartDefinition TorsoTop_r16 = CenterBody6.addOrReplaceChild("TorsoTop_r16", CubeListBuilder.create().texOffs(730, 19).addBox(-3.5F, -2.0F, -3.5F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5228F, -2.6983F, 0.7538F, 0.7071F, 0.6554F, -0.1855F));

		PartDefinition TorsoBottom_r9 = CenterBody6.addOrReplaceChild("TorsoBottom_r9", CubeListBuilder.create().texOffs(730, 19).addBox(-4.0F, -2.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4556F, 0.0F, -3.7013F, 0.358F, 0.6554F, -0.1855F));

		PartDefinition CenterBody7 = CenterCorpseDetails.addOrReplaceChild("CenterBody7", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.75F, -24.1707F, -7.6424F, 0.0572F, -0.052F, 1.0796F));

		PartDefinition TorsoBase_r17 = CenterBody7.addOrReplaceChild("TorsoBase_r17", CubeListBuilder.create().texOffs(730, 19).addBox(-3.0F, -0.5F, -3.25F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8042F, 2.1988F, 3.3066F, -0.7795F, 0.461F, 0.0476F));

		PartDefinition Arm_r28 = CenterBody7.addOrReplaceChild("Arm_r28", CubeListBuilder.create().texOffs(730, 19).addBox(-1.919F, -2.3302F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.457F, -0.9938F, -2.204F, -1.0611F, -0.2558F, 0.192F));

		PartDefinition Arm_r29 = CenterBody7.addOrReplaceChild("Arm_r29", CubeListBuilder.create().texOffs(730, 19).addBox(0.0019F, -1.0747F, -1.1122F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2454F, -2.6507F, -4.0053F, -0.3089F, 0.9815F, -0.0943F));

		PartDefinition TorsoTop_r17 = CenterBody7.addOrReplaceChild("TorsoTop_r17", CubeListBuilder.create().texOffs(730, 19).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition Head_r12 = CenterBody7.addOrReplaceChild("Head_r12", CubeListBuilder.create().texOffs(730, 19).addBox(-3.5F, -4.75F, -3.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1049F, -3.9697F, -7.4599F, -1.2101F, -0.0972F, -0.2852F));

		PartDefinition CenterBody8 = CenterCorpseDetails.addOrReplaceChild("CenterBody8", CubeListBuilder.create(), PartPose.offsetAndRotation(-44.75F, -24.1707F, 6.3576F, 0.062F, -0.4004F, 1.0584F));

		PartDefinition TorsoBase_r18 = CenterBody8.addOrReplaceChild("TorsoBase_r18", CubeListBuilder.create().texOffs(730, 19).addBox(-3.0F, -0.5F, -3.25F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8042F, 2.1988F, 3.3066F, -0.7795F, 0.461F, 0.0476F));

		PartDefinition Arm_r30 = CenterBody8.addOrReplaceChild("Arm_r30", CubeListBuilder.create().texOffs(730, 19).addBox(-1.919F, -2.3302F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.457F, -0.9938F, -2.204F, -1.0611F, -0.2558F, 0.192F));

		PartDefinition Arm_r31 = CenterBody8.addOrReplaceChild("Arm_r31", CubeListBuilder.create().texOffs(730, 19).addBox(0.0019F, -1.0747F, -1.1123F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2454F, -2.6507F, -4.0053F, -0.3089F, 0.9815F, -0.0943F));

		PartDefinition TorsoTop_r18 = CenterBody8.addOrReplaceChild("TorsoTop_r18", CubeListBuilder.create().texOffs(730, 19).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition Head_r13 = CenterBody8.addOrReplaceChild("Head_r13", CubeListBuilder.create().texOffs(730, 19).addBox(-3.5F, -4.75F, -3.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1049F, -3.9697F, -7.4599F, -1.2101F, -0.0972F, -0.2852F));

		PartDefinition CenterBody9 = CenterCorpseDetails.addOrReplaceChild("CenterBody9", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.5056F, -4.3398F, -4.3136F, 2.7431F, -0.4159F, -0.164F));

		PartDefinition Leg_r18 = CenterBody9.addOrReplaceChild("Leg_r18", CubeListBuilder.create().texOffs(730, 19).addBox(-1.3621F, -0.8419F, -1.5864F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4032F, 4.7879F, 2.3728F, -0.0397F, -0.0241F, -0.177F));

		PartDefinition Leg_r19 = CenterBody9.addOrReplaceChild("Leg_r19", CubeListBuilder.create().texOffs(730, 19).addBox(-1.2758F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.773F, 5.0385F, -2.4364F, -0.2132F, -0.0469F, -0.2132F));

		PartDefinition Arm_r32 = CenterBody9.addOrReplaceChild("Arm_r32", CubeListBuilder.create().texOffs(730, 19).addBox(-0.836F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2342F, -6.4446F, 2.8873F, 2.007F, 0.9774F, 0.5593F));

		PartDefinition TorsoTop_r19 = CenterBody9.addOrReplaceChild("TorsoTop_r19", CubeListBuilder.create().texOffs(730, 19).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0056F, -0.6602F, -0.6864F, 0.2921F, -0.0905F, 0.2921F));

		PartDefinition TorsoBase_r19 = CenterBody9.addOrReplaceChild("TorsoBase_r19", CubeListBuilder.create().texOffs(730, 19).addBox(-1.75F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4944F, 3.3398F, -0.1864F, 0.0411F, -0.3027F, 0.2555F));

		PartDefinition CenterBody10 = CenterCorpseDetails.addOrReplaceChild("CenterBody10", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.75F, 17.6707F, 6.3576F, 2.0801F, 1.1659F, -1.8712F));

		PartDefinition TorsoBase_r20 = CenterBody10.addOrReplaceChild("TorsoBase_r20", CubeListBuilder.create().texOffs(730, 19).addBox(-3.0F, -2.5F, -3.25F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8042F, -2.1988F, 3.3066F, 0.7795F, 0.461F, -0.0476F));

		PartDefinition Arm_r33 = CenterBody10.addOrReplaceChild("Arm_r33", CubeListBuilder.create().texOffs(730, 19).addBox(-1.919F, -0.6698F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.457F, 0.9938F, -2.204F, 1.0611F, -0.2558F, -0.192F));

		PartDefinition Arm_r34 = CenterBody10.addOrReplaceChild("Arm_r34", CubeListBuilder.create().texOffs(730, 19).addBox(0.0019F, -1.9253F, -1.1123F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2454F, 2.6507F, -4.0053F, 0.3089F, 0.9815F, 0.0943F));

		PartDefinition TorsoBottom_r10 = CenterBody10.addOrReplaceChild("TorsoBottom_r10", CubeListBuilder.create().texOffs(730, 19).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r14 = CenterBody10.addOrReplaceChild("Head_r14", CubeListBuilder.create().texOffs(730, 19).addBox(-3.5F, -3.25F, -3.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1049F, 3.9697F, -7.4599F, 1.2101F, -0.0972F, 0.2852F));

		PartDefinition CenterBody11 = CenterCorpseDetails.addOrReplaceChild("CenterBody11", CubeListBuilder.create(), PartPose.offsetAndRotation(-35.5F, 11.5F, -9.0F, 2.2378F, 0.2774F, 0.4652F));

		PartDefinition Arm_r35 = CenterBody11.addOrReplaceChild("Arm_r35", CubeListBuilder.create().texOffs(730, 19).addBox(-2.6989F, -1.3885F, -0.7522F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8291F, 2.1266F, -2.0948F, -0.1321F, 0.6937F, -0.6672F));

		PartDefinition Arm_r36 = CenterBody11.addOrReplaceChild("Arm_r36", CubeListBuilder.create().texOffs(730, 19).addBox(-0.9834F, -1.2395F, -0.99F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.33F, -0.0543F, -8.3035F, -2.845F, -0.717F, 2.6241F));

		PartDefinition TorsoTop_r20 = CenterBody11.addOrReplaceChild("TorsoTop_r20", CubeListBuilder.create().texOffs(730, 19).addBox(-3.6473F, -2.7889F, -1.0111F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.885F, -4.8781F, -1.2293F, -0.4207F, 1.4447F, -1.2856F));

		PartDefinition TorsoTop_r21 = CenterBody11.addOrReplaceChild("TorsoTop_r21", CubeListBuilder.create().texOffs(730, 19).addBox(-3.5F, -2.0F, -3.5F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5228F, -2.6983F, 0.7538F, 0.7071F, 0.6554F, -0.1855F));

		PartDefinition TorsoBottom_r11 = CenterBody11.addOrReplaceChild("TorsoBottom_r11", CubeListBuilder.create().texOffs(730, 19).addBox(-4.0F, -2.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4556F, 0.0F, -3.7013F, 0.358F, 0.6554F, -0.1855F));

		PartDefinition CenterBody12 = CenterCorpseDetails.addOrReplaceChild("CenterBody12", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.75F, 17.6707F, -1.6424F, -1.6224F, 0.9615F, 0.6928F));

		PartDefinition TorsoBase_r21 = CenterBody12.addOrReplaceChild("TorsoBase_r21", CubeListBuilder.create().texOffs(730, 19).addBox(-3.0F, -2.5F, -3.25F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8042F, -2.1988F, 3.3066F, 0.7795F, 0.461F, -0.0476F));

		PartDefinition Arm_r37 = CenterBody12.addOrReplaceChild("Arm_r37", CubeListBuilder.create().texOffs(730, 19).addBox(-1.919F, -0.6698F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.457F, 0.9938F, -2.204F, 1.0611F, -0.2558F, -0.192F));

		PartDefinition Arm_r38 = CenterBody12.addOrReplaceChild("Arm_r38", CubeListBuilder.create().texOffs(730, 19).addBox(0.0019F, -1.9253F, -1.1122F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2454F, 2.6507F, -4.0053F, 0.3089F, 0.9815F, 0.0943F));

		PartDefinition TorsoBottom_r12 = CenterBody12.addOrReplaceChild("TorsoBottom_r12", CubeListBuilder.create().texOffs(730, 19).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r15 = CenterBody12.addOrReplaceChild("Head_r15", CubeListBuilder.create().texOffs(730, 19).addBox(-3.5F, -3.25F, -3.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1049F, 3.9697F, -7.4599F, 1.2101F, -0.0972F, 0.2852F));

		PartDefinition FrontRibCageRight = Segment.addOrReplaceChild("FrontRibCageRight", CubeListBuilder.create(), PartPose.offsetAndRotation(-24.0F, -27.0F, -26.0F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r40 = FrontRibCageRight.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(416, 42).addBox(-5.0F, 0.0F, -25.0F, 6.0F, 8.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -39.25F, -1.0F, -0.37F, -0.4404F, 0.7382F));

		PartDefinition cube_r41 = FrontRibCageRight.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(438, 76).addBox(-5.0F, 0.0F, -21.0F, 6.0F, 8.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -45.25F, -1.0F, -0.37F, -0.4404F, 0.7382F));

		PartDefinition cube_r42 = FrontRibCageRight.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(150, 457).addBox(-5.0F, 0.0F, -21.0F, 6.0F, 8.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -43.25F, 2.0F, -0.5668F, -0.0234F, 1.534F));

		PartDefinition cube_r43 = FrontRibCageRight.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(64, 193).addBox(-5.0F, -33.0F, -25.0F, 6.0F, 53.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -1.75F, -4.0F, 0.0F, -0.5672F, 0.0F));

		PartDefinition cube_r44 = FrontRibCageRight.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(0, 456).addBox(-5.0F, -8.0F, -21.0F, 6.0F, 8.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, 25.25F, 2.0F, 0.5668F, -0.0234F, -1.534F));

		PartDefinition cube_r45 = FrontRibCageRight.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(436, 375).addBox(-5.0F, -8.0F, -21.0F, 6.0F, 8.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 27.25F, -1.0F, 0.37F, -0.4404F, -0.7382F));

		PartDefinition cube_r46 = FrontRibCageRight.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(100, 415).addBox(-5.0F, -8.0F, -25.0F, 6.0F, 8.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 21.25F, -1.0F, 0.37F, -0.4404F, -0.7382F));

		PartDefinition cube_r47 = FrontRibCageRight.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(216, 298).addBox(-5.0F, -38.0F, -18.0F, 6.0F, 58.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, 7.0F, 0.0F, 0.6109F, 0.0F));

		PartDefinition rib11 = FrontRibCageRight.addOrReplaceChild("rib11", CubeListBuilder.create(), PartPose.offset(4.0F, 0.0F, -26.0F));

		PartDefinition cube_r48 = rib11.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(486, 0).addBox(-1.0F, -5.0F, -13.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.75F, 0.0F, -4.0F, -0.0873F, -1.7453F, 0.0F));

		PartDefinition cube_r49 = rib11.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(486, 0).addBox(-1.0F, -5.0F, -13.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.2217F, 0.0F));

		PartDefinition rib12 = FrontRibCageRight.addOrReplaceChild("rib12", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, -20.0F, -26.0F, -0.1309F, -0.0873F, 0.1745F));

		PartDefinition cube_r50 = rib12.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(490, 4).addBox(-1.0F, -5.0F, -9.0F, 5.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.75F, 0.0F, -4.0F, -0.2182F, -1.7453F, 0.0F));

		PartDefinition cube_r51 = rib12.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(486, 0).addBox(-1.0F, -5.0F, -13.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.2217F, 0.0F));

		PartDefinition rib13 = FrontRibCageRight.addOrReplaceChild("rib13", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, 18.0F, -26.0F, -0.035F, -0.2595F, 0.1355F));

		PartDefinition cube_r52 = rib13.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(491, 5).addBox(-1.0F, -5.0F, -8.0F, 5.0F, 5.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.75F, 0.0F, -4.0F, -0.0873F, -1.7453F, 0.0F));

		PartDefinition cube_r53 = rib13.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(486, 0).addBox(-1.0F, -5.0F, -13.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.2217F, 0.0F));

		PartDefinition rib14 = FrontRibCageRight.addOrReplaceChild("rib14", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, -28.0F, -26.0F, 0.0F, 0.0F, -0.3054F));

		PartDefinition cube_r54 = rib14.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(486, 0).addBox(-1.0F, -5.0F, -13.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.75F, 0.0F, -3.0F, 0.0164F, -0.392F, -0.0922F));

		PartDefinition cube_r55 = rib14.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(486, 0).addBox(-1.0F, -5.0F, -13.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.2217F, 0.0F));

		PartDefinition rib15 = FrontRibCageRight.addOrReplaceChild("rib15", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, 12.0F, -26.0F, -0.3927F, 0.0F, -0.0873F));

		PartDefinition cube_r56 = rib15.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(486, 0).addBox(-1.0F, -5.0F, -13.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.75F, 0.0F, -3.0F, 0.5356F, -0.867F, -0.372F));

		PartDefinition cube_r57 = rib15.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(486, 0).addBox(-1.0F, -5.0F, -13.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.2217F, 0.0F));

		PartDefinition BackSeg2CorpseDetails = FrontRibCageRight.addOrReplaceChild("BackSeg2CorpseDetails", CubeListBuilder.create(), PartPose.offsetAndRotation(-32.75F, -19.25F, -30.0F, 0.5672F, 0.0F, 0.0F));

		PartDefinition FS2Body14 = BackSeg2CorpseDetails.addOrReplaceChild("FS2Body14", CubeListBuilder.create(), PartPose.offsetAndRotation(40.0928F, -14.4106F, 27.1462F, -0.132F, -0.7022F, -0.7426F));

		PartDefinition Leg_r20 = FS2Body14.addOrReplaceChild("Leg_r20", CubeListBuilder.create().texOffs(729, 17).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.4672F, 2.2911F, -5.6196F, 0.1597F, 0.7638F, 0.5852F));

		PartDefinition Arm_r39 = FS2Body14.addOrReplaceChild("Arm_r39", CubeListBuilder.create().texOffs(729, 17).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7693F, -3.2271F, -2.7196F, 0.0232F, 0.8265F, 0.2967F));

		PartDefinition Arm_r40 = FS2Body14.addOrReplaceChild("Arm_r40", CubeListBuilder.create().texOffs(729, 17).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.283F, -0.6274F, 6.7458F, 0.0163F, -0.2642F, 0.2753F));

		PartDefinition TorsoBase_r22 = FS2Body14.addOrReplaceChild("TorsoBase_r22", CubeListBuilder.create().texOffs(729, 17).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.376F, 1.0111F, -1.8956F, 0.1286F, 0.4614F, 0.5318F));

		PartDefinition TorsoTop_r22 = FS2Body14.addOrReplaceChild("TorsoTop_r22", CubeListBuilder.create().texOffs(729, 17).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(729, 17).addBox(-14.0F, -5.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4072F, 1.6966F, -0.4934F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r2 = FS2Body14.addOrReplaceChild("Jaw_r2", CubeListBuilder.create().texOffs(729, 17).addBox(-0.752F, -4.9611F, -4.1134F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7147F, -0.3831F, 2.47F, 0.1692F, 0.2135F, 0.7249F));

		PartDefinition FS2Body15 = BackSeg2CorpseDetails.addOrReplaceChild("FS2Body15", CubeListBuilder.create(), PartPose.offset(31.0F, 22.0F, 0.0F));

		PartDefinition Leg_r21 = FS2Body15.addOrReplaceChild("Leg_r21", CubeListBuilder.create().texOffs(729, 17).addBox(-1.3621F, -0.8419F, -1.5864F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4096F, -3.5211F, 3.0704F, 0.2978F, 0.1848F, -0.5394F));

		PartDefinition Leg_r22 = FS2Body15.addOrReplaceChild("Leg_r22", CubeListBuilder.create().texOffs(729, 17).addBox(-1.2758F, -0.3457F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5286F, -3.3013F, -1.75F, -0.211F, -0.056F, -0.2559F));

		PartDefinition Arm_r41 = FS2Body15.addOrReplaceChild("Arm_r41", CubeListBuilder.create().texOffs(729, 17).addBox(-0.836F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2286F, -14.7844F, 3.5737F, 0.7665F, 0.1875F, 0.2367F));

		PartDefinition Head_r16 = FS2Body15.addOrReplaceChild("Head_r16", CubeListBuilder.create().texOffs(729, 17).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.167F, -16.9397F, -2.5094F, -1.8953F, 1.1912F, -2.0859F));

		PartDefinition TorsoTop_r23 = FS2Body15.addOrReplaceChild("TorsoTop_r23", CubeListBuilder.create().texOffs(729, 17).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, -0.0905F, 0.2921F));

		PartDefinition TorsoBase_r23 = FS2Body15.addOrReplaceChild("TorsoBase_r23", CubeListBuilder.create().texOffs(729, 17).addBox(-2.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -5.0F, 0.5F, 0.0F, 0.0F, 0.3927F));

		PartDefinition FS2Body16 = BackSeg2CorpseDetails.addOrReplaceChild("FS2Body16", CubeListBuilder.create(), PartPose.offsetAndRotation(30.6712F, -0.8876F, 16.8238F, -2.7914F, 1.1572F, 0.0281F));

		PartDefinition Leg_r23 = FS2Body16.addOrReplaceChild("Leg_r23", CubeListBuilder.create().texOffs(729, 17).addBox(-1.5F, -2.0F, -5.0F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.8159F, -2.3674F, -1.5033F, 2.5447F, -0.613F, -1.6654F));

		PartDefinition TorsoBase_r24 = FS2Body16.addOrReplaceChild("TorsoBase_r24", CubeListBuilder.create().texOffs(729, 17).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.96F, -1.6167F, 3.4316F, 0.9443F, -0.4081F, 0.0114F));

		PartDefinition Arm_r42 = FS2Body16.addOrReplaceChild("Arm_r42", CubeListBuilder.create().texOffs(729, 17).addBox(-1.081F, -0.6698F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.3317F, 2.1134F, -1.0678F, 0.4749F, 0.0861F, -0.0821F));

		PartDefinition Arm_r43 = FS2Body16.addOrReplaceChild("Arm_r43", CubeListBuilder.create().texOffs(729, 17).addBox(-1.0504F, -2.0967F, -7.8252F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3079F, 3.3228F, -3.853F, 0.6895F, -0.5305F, 0.4982F));

		PartDefinition TorsoBottom_r13 = FS2Body16.addOrReplaceChild("TorsoBottom_r13", CubeListBuilder.create().texOffs(729, 17).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8747F, 1.1196F, -0.8638F, 0.4996F, -0.27F, -0.1446F));

		PartDefinition Head_r17 = FS2Body16.addOrReplaceChild("Head_r17", CubeListBuilder.create().texOffs(729, 17).addBox(-4.2978F, -7.59F, -3.6521F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.13F, 4.0992F, -2.9916F, 2.6335F, -0.6629F, -0.1841F));

		PartDefinition FS2Body17 = BackSeg2CorpseDetails.addOrReplaceChild("FS2Body17", CubeListBuilder.create().texOffs(729, 17).addBox(-6.0F, -3.0F, -2.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(37.75F, -3.0F, 6.0F, -1.8012F, 1.223F, -1.5377F));

		PartDefinition Leg_r24 = FS2Body17.addOrReplaceChild("Leg_r24", CubeListBuilder.create().texOffs(729, 17).addBox(-4.0F, -1.5F, -1.5F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3241F, 0.8525F, 2.1658F, -0.0088F, -0.4082F, 0.6342F));

		PartDefinition Head_r18 = FS2Body17.addOrReplaceChild("Head_r18", CubeListBuilder.create().texOffs(729, 17).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.365F, 1.0059F, -4.1978F, 0.1344F, -0.0263F, 0.1684F));

		PartDefinition Arm_r44 = FS2Body17.addOrReplaceChild("Arm_r44", CubeListBuilder.create().texOffs(729, 17).addBox(-1.5F, -1.5F, -0.5F, 3.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.6785F, -2.7301F, -5.7825F, 0.2187F, 0.6429F, 0.1325F));

		PartDefinition TorsoTop_r24 = FS2Body17.addOrReplaceChild("TorsoTop_r24", CubeListBuilder.create().texOffs(729, 17).addBox(-3.75F, -1.25F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, -1.5F, -7.0F, 0.0699F, -0.2698F, 0.4077F));

		PartDefinition FS2Body18 = BackSeg2CorpseDetails.addOrReplaceChild("FS2Body18", CubeListBuilder.create(), PartPose.offsetAndRotation(23.6375F, 2.5832F, 30.3672F, -0.246F, -0.1514F, -0.7905F));

		PartDefinition TorsoBase_r25 = FS2Body18.addOrReplaceChild("TorsoBase_r25", CubeListBuilder.create().texOffs(729, 17).addBox(-3.0F, -2.5F, -4.0F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6797F, 3.274F, -1.5314F, -0.2616F, -0.0113F, -1.0893F));

		PartDefinition TorsoTop_r25 = FS2Body18.addOrReplaceChild("TorsoTop_r25", CubeListBuilder.create().texOffs(729, 17).addBox(-8.8585F, -2.3037F, 1.0214F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, 1.0061F, -1.1368F, 0.3406F, -2.4406F));

		PartDefinition TorsoTop_r26 = FS2Body18.addOrReplaceChild("TorsoTop_r26", CubeListBuilder.create().texOffs(729, 17).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, -2.3866F, -0.0283F, 0.1085F, -0.4234F));

		PartDefinition Head_r19 = FS2Body18.addOrReplaceChild("Head_r19", CubeListBuilder.create().texOffs(729, 17).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, -2.3866F, -0.6455F, -0.4072F, -0.0777F));

		PartDefinition FS2Body19 = BackSeg2CorpseDetails.addOrReplaceChild("FS2Body19", CubeListBuilder.create(), PartPose.offsetAndRotation(21.75F, 10.6707F, 21.3576F, 1.5904F, -1.1755F, 2.4139F));

		PartDefinition Leg_r25 = FS2Body19.addOrReplaceChild("Leg_r25", CubeListBuilder.create().texOffs(729, 17).addBox(-0.336F, -1.8936F, -1.2202F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8845F, -2.5592F, 4.5018F, 0.8843F, -0.9235F, 0.0354F));

		PartDefinition TorsoBase_r26 = FS2Body19.addOrReplaceChild("TorsoBase_r26", CubeListBuilder.create().texOffs(729, 17).addBox(-4.0F, -4.0F, -3.25F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8042F, -0.1988F, 4.3066F, 0.4485F, -0.4285F, 0.1972F));

		PartDefinition Arm_r45 = FS2Body19.addOrReplaceChild("Arm_r45", CubeListBuilder.create().texOffs(729, 17).addBox(-1.081F, -1.1698F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, 0.9938F, -2.204F, -2.3868F, -0.3569F, 1.7879F));

		PartDefinition Arm_r46 = FS2Body19.addOrReplaceChild("Arm_r46", CubeListBuilder.create().texOffs(729, 17).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7504F, -0.4172F, -4.1598F, 0.8274F, -0.6507F, 0.0884F));

		PartDefinition TorsoBottom_r14 = FS2Body19.addOrReplaceChild("TorsoBottom_r14", CubeListBuilder.create().texOffs(729, 17).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.4996F, -0.27F, -0.1446F));

		PartDefinition FS2Body20 = BackSeg2CorpseDetails.addOrReplaceChild("FS2Body20", CubeListBuilder.create(), PartPose.offsetAndRotation(28.75F, 9.8293F, 8.3576F, -2.5273F, 0.2143F, -1.6131F));

		PartDefinition Leg_r26 = FS2Body20.addOrReplaceChild("Leg_r26", CubeListBuilder.create().texOffs(729, 17).addBox(-0.336F, -8.6064F, -1.2202F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8845F, 4.5592F, 3.5018F, -0.234F, 0.5178F, 1.4767F));

		PartDefinition Leg_r27 = FS2Body20.addOrReplaceChild("Leg_r27", CubeListBuilder.create().texOffs(729, 17).addBox(-0.336F, 0.3936F, -1.2202F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8845F, 4.5592F, 3.5018F, -1.4744F, 0.2937F, 1.281F));

		PartDefinition TorsoBase_r27 = FS2Body20.addOrReplaceChild("TorsoBase_r27", CubeListBuilder.create().texOffs(729, 17).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, 2.2954F, -0.9443F, -0.4081F, -0.0114F));

		PartDefinition Arm_r47 = FS2Body20.addOrReplaceChild("Arm_r47", CubeListBuilder.create().texOffs(729, 17).addBox(-1.081F, -2.3302F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, -0.9938F, -2.204F, -0.4749F, 0.0861F, 0.0821F));

		PartDefinition Arm_r48 = FS2Body20.addOrReplaceChild("Arm_r48", CubeListBuilder.create().texOffs(729, 17).addBox(-3.0019F, -1.0747F, -1.1122F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2454F, -2.6507F, -4.0053F, -0.5679F, -0.5824F, -0.2421F));

		PartDefinition TorsoTop_r27 = FS2Body20.addOrReplaceChild("TorsoTop_r27", CubeListBuilder.create().texOffs(729, 17).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, -0.4996F, -0.27F, 0.1446F));

		PartDefinition Head_r20 = FS2Body20.addOrReplaceChild("Head_r20", CubeListBuilder.create().texOffs(729, 17).addBox(-4.5F, -4.75F, -2.5F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, -7.4599F, -1.4988F, -0.6701F, -0.0532F));

		PartDefinition FS2Body21 = BackSeg2CorpseDetails.addOrReplaceChild("FS2Body21", CubeListBuilder.create(), PartPose.offsetAndRotation(33.75F, 26.8293F, -9.6424F, 0.259F, 0.1579F, 1.7716F));

		PartDefinition Arm_r49 = FS2Body21.addOrReplaceChild("Arm_r49", CubeListBuilder.create().texOffs(729, 17).addBox(-1.081F, -2.3302F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, -0.9938F, -2.204F, -1.6609F, 0.5587F, -1.5066F));

		PartDefinition TorsoBase_r28 = FS2Body21.addOrReplaceChild("TorsoBase_r28", CubeListBuilder.create().texOffs(729, 17).addBox(-3.5F, -2.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, 2.2954F, -0.4741F, -0.461F, -0.0476F));

		PartDefinition TorsoTop_r28 = FS2Body21.addOrReplaceChild("TorsoTop_r28", CubeListBuilder.create().texOffs(729, 17).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, -0.4996F, -0.27F, 0.1446F));

		PartDefinition Head_r21 = FS2Body21.addOrReplaceChild("Head_r21", CubeListBuilder.create().texOffs(729, 17).addBox(-4.5F, -4.75F, -3.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, -7.4599F, -1.2101F, 0.0972F, 0.2852F));

		PartDefinition FS2Body22 = BackSeg2CorpseDetails.addOrReplaceChild("FS2Body22", CubeListBuilder.create(), PartPose.offsetAndRotation(19.75F, 27.8293F, 9.6424F, 2.669F, 1.3022F, 1.7271F));

		PartDefinition Leg_r28 = FS2Body22.addOrReplaceChild("Leg_r28", CubeListBuilder.create().texOffs(729, 17).addBox(-2.664F, -8.6064F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8845F, 4.5592F, -3.5018F, 0.234F, 0.5178F, -1.4767F));

		PartDefinition Leg_r29 = FS2Body22.addOrReplaceChild("Leg_r29", CubeListBuilder.create().texOffs(729, 17).addBox(-2.664F, 0.3936F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8845F, 4.5592F, -3.5018F, 1.4744F, 0.2937F, -1.281F));

		PartDefinition TorsoBase_r29 = FS2Body22.addOrReplaceChild("TorsoBase_r29", CubeListBuilder.create().texOffs(729, 17).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8347F, 2.7363F, -2.2954F, 0.9443F, -0.4081F, 0.0114F));

		PartDefinition Arm_r50 = FS2Body22.addOrReplaceChild("Arm_r50", CubeListBuilder.create().texOffs(729, 17).addBox(-1.919F, -2.3302F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.4569F, -0.9938F, 2.204F, 0.4749F, 0.0861F, -0.0821F));

		PartDefinition Arm_r51 = FS2Body22.addOrReplaceChild("Arm_r51", CubeListBuilder.create().texOffs(729, 17).addBox(0.0019F, -1.0747F, -6.8878F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2454F, -2.6507F, 4.0053F, 0.5679F, -0.5824F, 0.2421F));

		PartDefinition TorsoTop_r29 = FS2Body22.addOrReplaceChild("TorsoTop_r29", CubeListBuilder.create().texOffs(729, 17).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4996F, -0.27F, -0.1446F));

		PartDefinition Head_r22 = FS2Body22.addOrReplaceChild("Head_r22", CubeListBuilder.create().texOffs(729, 17).addBox(-3.5F, -4.75F, -4.5F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1049F, -3.9697F, 7.4599F, 1.4988F, -0.6701F, 0.0532F));

		PartDefinition FS2Body23 = BackSeg2CorpseDetails.addOrReplaceChild("FS2Body23", CubeListBuilder.create(), PartPose.offsetAndRotation(26.8288F, 27.3876F, -5.8238F, 2.6349F, 0.5289F, -0.8158F));

		PartDefinition Leg_r30 = FS2Body23.addOrReplaceChild("Leg_r30", CubeListBuilder.create().texOffs(729, 17).addBox(-1.5F, -1.0F, -5.0F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.8159F, 2.3674F, 1.5033F, 2.5447F, -0.613F, -1.6654F));

		PartDefinition TorsoBase_r30 = FS2Body23.addOrReplaceChild("TorsoBase_r30", CubeListBuilder.create().texOffs(729, 17).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.96F, 1.6167F, -3.4316F, 0.9443F, -0.4081F, 0.0114F));

		PartDefinition Arm_r52 = FS2Body23.addOrReplaceChild("Arm_r52", CubeListBuilder.create().texOffs(729, 17).addBox(-1.919F, -2.3303F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.3317F, -2.1134F, 1.0678F, 0.4749F, 0.0861F, -0.0821F));

		PartDefinition Arm_r53 = FS2Body23.addOrReplaceChild("Arm_r53", CubeListBuilder.create().texOffs(729, 17).addBox(-4.9496F, -0.9033F, 0.8252F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3079F, -3.3228F, 3.853F, 0.9353F, -0.8543F, -0.1475F));

		PartDefinition TorsoTop_r30 = FS2Body23.addOrReplaceChild("TorsoTop_r30", CubeListBuilder.create().texOffs(729, 17).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8747F, -1.1196F, 0.8638F, 0.4996F, -0.27F, -0.1446F));

		PartDefinition FS2Body24 = BackSeg2CorpseDetails.addOrReplaceChild("FS2Body24", CubeListBuilder.create(), PartPose.offsetAndRotation(30.75F, -9.9455F, 32.2449F, -1.8305F, 0.9271F, -1.474F));

		PartDefinition Leg_r31 = FS2Body24.addOrReplaceChild("Leg_r31", CubeListBuilder.create().texOffs(729, 17).addBox(-0.6458F, -1.7975F, -4.5735F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2884F, 5.4707F, -4.3625F, 0.6333F, 0.2284F, 0.6041F));

		PartDefinition TorsoBase_r31 = FS2Body24.addOrReplaceChild("TorsoBase_r31", CubeListBuilder.create().texOffs(729, 17).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8347F, 2.7363F, -2.2954F, 0.9443F, -0.4081F, 0.0114F));

		PartDefinition Arm_r54 = FS2Body24.addOrReplaceChild("Arm_r54", CubeListBuilder.create().texOffs(729, 17).addBox(-1.919F, -2.3303F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.4569F, -0.9938F, 2.204F, 1.1287F, 0.1787F, -0.013F));

		PartDefinition TorsoTop_r31 = FS2Body24.addOrReplaceChild("TorsoTop_r31", CubeListBuilder.create().texOffs(729, 17).addBox(-3.1785F, -2.7821F, -1.8697F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4348F, 0.2187F, 0.0357F));

		PartDefinition FS2Body25 = BackSeg2CorpseDetails.addOrReplaceChild("FS2Body25", CubeListBuilder.create(), PartPose.offsetAndRotation(40.6375F, 45.2279F, -13.4909F, -1.2471F, 0.2815F, -1.1018F));

		PartDefinition TorsoBase_r32 = FS2Body25.addOrReplaceChild("TorsoBase_r32", CubeListBuilder.create().texOffs(729, 17).addBox(-3.0F, -0.5F, -4.0F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6797F, -3.274F, -1.5314F, 0.2616F, -0.0113F, 1.0893F));

		PartDefinition TorsoBottom_r15 = FS2Body25.addOrReplaceChild("TorsoBottom_r15", CubeListBuilder.create().texOffs(729, 17).addBox(-8.8585F, -0.6963F, 1.0213F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, 1.187F, 1.0061F, 0.6379F, 1.0548F, 1.7291F));

		PartDefinition TorsoBottom_r16 = FS2Body25.addOrReplaceChild("TorsoBottom_r16", CubeListBuilder.create().texOffs(729, 17).addBox(-10.0F, -2.25F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, 3.3286F, -2.3866F, 0.0283F, 0.1085F, 0.4234F));

		PartDefinition Head_r23 = FS2Body25.addOrReplaceChild("Head_r23", CubeListBuilder.create().texOffs(729, 17).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, 3.3286F, -2.3866F, 0.6455F, -0.4072F, 0.0777F));

		PartDefinition FS2Body26 = BackSeg2CorpseDetails.addOrReplaceChild("FS2Body26", CubeListBuilder.create(), PartPose.offsetAndRotation(32.75F, 43.9055F, -11.948F, -1.743F, 0.3863F, -1.9861F));

		PartDefinition Leg_r32 = FS2Body26.addOrReplaceChild("Leg_r32", CubeListBuilder.create().texOffs(729, 17).addBox(-0.6458F, -1.2025F, -4.5735F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2884F, -5.4707F, -4.3625F, -0.6333F, 0.2284F, -0.6041F));

		PartDefinition TorsoBase_r33 = FS2Body26.addOrReplaceChild("TorsoBase_r33", CubeListBuilder.create().texOffs(729, 17).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8347F, -2.7363F, -2.2954F, -0.9443F, -0.4081F, -0.0114F));

		PartDefinition Arm_r55 = FS2Body26.addOrReplaceChild("Arm_r55", CubeListBuilder.create().texOffs(729, 17).addBox(-1.919F, -0.6698F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.4569F, 0.9938F, 2.204F, -1.1287F, 0.1787F, 0.013F));

		PartDefinition TorsoBottom_r17 = FS2Body26.addOrReplaceChild("TorsoBottom_r17", CubeListBuilder.create().texOffs(729, 17).addBox(-3.1785F, -1.2179F, -1.8697F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.4348F, 0.2187F, -0.0357F));

		PartDefinition FS2Body40 = BackSeg2CorpseDetails.addOrReplaceChild("FS2Body40", CubeListBuilder.create(), PartPose.offsetAndRotation(25.6712F, 22.1124F, 25.8238F, -0.9045F, 1.4324F, 1.2881F));

		PartDefinition Leg_r33 = FS2Body40.addOrReplaceChild("Leg_r33", CubeListBuilder.create().texOffs(729, 17).addBox(-1.5F, -2.0F, -5.0F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.8159F, -2.3674F, -1.5033F, 2.5447F, -0.613F, -1.6654F));

		PartDefinition TorsoBase_r34 = FS2Body40.addOrReplaceChild("TorsoBase_r34", CubeListBuilder.create().texOffs(729, 17).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.96F, -1.6167F, 3.4316F, 0.9443F, -0.4081F, 0.0114F));

		PartDefinition Arm_r56 = FS2Body40.addOrReplaceChild("Arm_r56", CubeListBuilder.create().texOffs(729, 17).addBox(-1.081F, -0.6697F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.3317F, 2.1134F, -1.0678F, 0.4749F, 0.0861F, -0.0821F));

		PartDefinition Arm_r57 = FS2Body40.addOrReplaceChild("Arm_r57", CubeListBuilder.create().texOffs(729, 17).addBox(-1.0504F, -2.0967F, -7.8252F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3079F, 3.3228F, -3.853F, 0.6895F, -0.5305F, 0.4982F));

		PartDefinition TorsoBottom_r18 = FS2Body40.addOrReplaceChild("TorsoBottom_r18", CubeListBuilder.create().texOffs(729, 17).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8747F, 1.1196F, -0.8638F, 0.4996F, -0.27F, -0.1446F));

		PartDefinition Head_r24 = FS2Body40.addOrReplaceChild("Head_r24", CubeListBuilder.create().texOffs(729, 17).addBox(-4.2978F, -7.59F, -3.6521F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.13F, 4.0992F, -2.9916F, 2.6335F, -0.6629F, -0.1841F));

		PartDefinition FS2Body41 = BackSeg2CorpseDetails.addOrReplaceChild("FS2Body41", CubeListBuilder.create(), PartPose.offsetAndRotation(23.6712F, 34.1124F, 16.8238F, -0.4731F, 0.8279F, 1.979F));

		PartDefinition Leg_r34 = FS2Body41.addOrReplaceChild("Leg_r34", CubeListBuilder.create().texOffs(729, 17).addBox(-1.5F, -2.0F, -5.0F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.8159F, -2.3674F, -1.5033F, 2.5447F, -0.613F, -1.6654F));

		PartDefinition TorsoBase_r35 = FS2Body41.addOrReplaceChild("TorsoBase_r35", CubeListBuilder.create().texOffs(729, 17).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.96F, -1.6167F, 3.4316F, 0.9443F, -0.4081F, 0.0114F));

		PartDefinition Arm_r58 = FS2Body41.addOrReplaceChild("Arm_r58", CubeListBuilder.create().texOffs(729, 17).addBox(-1.081F, -0.6698F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.3317F, 2.1134F, -1.0678F, 0.4749F, 0.0861F, -0.0821F));

		PartDefinition Arm_r59 = FS2Body41.addOrReplaceChild("Arm_r59", CubeListBuilder.create().texOffs(729, 17).addBox(-1.0504F, -2.0967F, -7.8252F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3079F, 3.3228F, -3.853F, 0.6895F, -0.5305F, 0.4982F));

		PartDefinition TorsoBottom_r19 = FS2Body41.addOrReplaceChild("TorsoBottom_r19", CubeListBuilder.create().texOffs(729, 17).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8747F, 1.1196F, -0.8638F, 0.4996F, -0.27F, -0.1446F));

		PartDefinition Head_r25 = FS2Body41.addOrReplaceChild("Head_r25", CubeListBuilder.create().texOffs(729, 17).addBox(-4.2978F, -7.59F, -3.6521F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.13F, 4.0992F, -2.9916F, 2.6335F, -0.6629F, -0.1841F));

		PartDefinition FS2Body42 = BackSeg2CorpseDetails.addOrReplaceChild("FS2Body42", CubeListBuilder.create(), PartPose.offsetAndRotation(26.6712F, 47.1124F, 9.8238F, -0.4731F, 0.8279F, 1.979F));

		PartDefinition Leg_r35 = FS2Body42.addOrReplaceChild("Leg_r35", CubeListBuilder.create().texOffs(729, 17).addBox(-1.5F, -2.0F, -5.0F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.8159F, -2.3674F, -1.5033F, 2.5447F, -0.613F, -1.6654F));

		PartDefinition TorsoBase_r36 = FS2Body42.addOrReplaceChild("TorsoBase_r36", CubeListBuilder.create().texOffs(729, 17).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.96F, -1.6167F, 3.4316F, 0.9443F, -0.4081F, 0.0114F));

		PartDefinition Arm_r60 = FS2Body42.addOrReplaceChild("Arm_r60", CubeListBuilder.create().texOffs(729, 17).addBox(-1.081F, -0.6698F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.3317F, 2.1134F, -1.0678F, 0.4749F, 0.0861F, -0.0821F));

		PartDefinition Arm_r61 = FS2Body42.addOrReplaceChild("Arm_r61", CubeListBuilder.create().texOffs(729, 17).addBox(-1.0504F, -2.0967F, -7.8252F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3079F, 3.3228F, -3.853F, 0.6895F, -0.5305F, 0.4982F));

		PartDefinition TorsoBottom_r20 = FS2Body42.addOrReplaceChild("TorsoBottom_r20", CubeListBuilder.create().texOffs(729, 17).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8747F, 1.1196F, -0.8638F, 0.4996F, -0.27F, -0.1446F));

		PartDefinition Head_r26 = FS2Body42.addOrReplaceChild("Head_r26", CubeListBuilder.create().texOffs(729, 17).addBox(-4.2978F, -7.59F, -3.6521F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.13F, 4.0992F, -2.9916F, 2.6335F, -0.6629F, -0.1841F));

		PartDefinition FrontRibCageLeft = Segment.addOrReplaceChild("FrontRibCageLeft", CubeListBuilder.create(), PartPose.offsetAndRotation(25.0F, -27.0F, -24.0F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r58 = FrontRibCageLeft.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(414, 170).addBox(-1.0F, 0.0F, -25.0F, 6.0F, 8.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -39.25F, -1.0F, -0.37F, 0.4404F, -0.7382F));

		PartDefinition cube_r59 = FrontRibCageLeft.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(310, 427).addBox(-1.0F, 0.0F, -21.0F, 6.0F, 8.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -45.25F, -1.0F, -0.37F, 0.4404F, -0.7382F));

		PartDefinition cube_r60 = FrontRibCageLeft.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(313, 430).addBox(-1.0F, 0.0F, -21.0F, 6.0F, 8.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0F, -43.25F, 2.0F, -0.5668F, 0.0234F, -1.534F));

		PartDefinition cube_r61 = FrontRibCageLeft.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(0, 193).addBox(-1.0F, -33.0F, -25.0F, 6.0F, 53.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, -1.75F, -4.0F, 0.0F, 0.5672F, 0.0F));

		PartDefinition cube_r62 = FrontRibCageLeft.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(227, 454).addBox(-1.0F, -8.0F, -21.0F, 6.0F, 8.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0F, 25.25F, 2.0F, 0.5668F, 0.0234F, 1.534F));

		PartDefinition cube_r63 = FrontRibCageLeft.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(422, 178).addBox(-1.0F, -8.0F, -21.0F, 6.0F, 8.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 27.25F, -1.0F, 0.37F, 0.4404F, 0.7382F));

		PartDefinition cube_r64 = FrontRibCageLeft.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(371, 388).addBox(-1.0F, -8.0F, -25.0F, 6.0F, 8.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 21.25F, -1.0F, 0.37F, 0.4404F, 0.7382F));

		PartDefinition cube_r65 = FrontRibCageLeft.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(294, 170).addBox(-1.0F, -38.0F, -18.0F, 6.0F, 58.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, 7.0F, 0.0F, -0.6109F, 0.0F));

		PartDefinition rib16 = FrontRibCageLeft.addOrReplaceChild("rib16", CubeListBuilder.create(), PartPose.offset(-4.0F, 4.0F, -26.0F));

		PartDefinition cube_r66 = rib16.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(485, 0).addBox(-4.0F, -5.0F, -13.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.75F, 0.0F, -4.0F, -0.0873F, 1.7453F, 0.0F));

		PartDefinition cube_r67 = rib16.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(485, 0).addBox(-4.0F, -5.0F, -13.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.2217F, 0.0F));

		PartDefinition rib17 = FrontRibCageLeft.addOrReplaceChild("rib17", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, -11.0F, -26.0F, -0.1309F, 0.0873F, -0.1745F));

		PartDefinition cube_r68 = rib17.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(489, 4).addBox(-4.0F, -5.0F, -9.0F, 5.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.75F, 0.0F, -4.0F, -0.2182F, 1.7453F, 0.0F));

		PartDefinition cube_r69 = rib17.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(485, 0).addBox(-4.0F, -5.0F, -13.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.2217F, 0.0F));

		PartDefinition rib18 = FrontRibCageLeft.addOrReplaceChild("rib18", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, -23.0F, -26.0F, -0.035F, 0.2595F, -0.1355F));

		PartDefinition cube_r70 = rib18.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(491, 5).addBox(-4.0F, -5.0F, -8.0F, 5.0F, 5.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.75F, 0.0F, -4.0F, -0.0873F, 1.7453F, 0.0F));

		PartDefinition cube_r71 = rib18.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(486, 0).addBox(-4.0F, -5.0F, -13.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.2217F, 0.0F));

		PartDefinition rib19 = FrontRibCageLeft.addOrReplaceChild("rib19", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.0F, -37.0F, -23.0F, 0.0F, 0.0F, 0.3054F));

		PartDefinition cube_r72 = rib19.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(486, 0).addBox(-4.0F, -5.0F, -13.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.75F, 0.0F, -3.0F, 0.0164F, 0.392F, 0.0922F));

		PartDefinition cube_r73 = rib19.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(485, 0).addBox(-4.0F, -5.0F, -13.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.2217F, 0.0F));

		PartDefinition rib20 = FrontRibCageLeft.addOrReplaceChild("rib20", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, 23.0F, -23.0F, -0.3927F, 0.0F, 0.0873F));

		PartDefinition cube_r74 = rib20.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(486, 0).addBox(-4.0F, -5.0F, -13.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.75F, 0.0F, -3.0F, 0.5356F, 0.867F, 0.372F));

		PartDefinition cube_r75 = rib20.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(485, 0).addBox(-4.0F, -5.0F, -13.0F, 5.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.2217F, 0.0F));

		PartDefinition BackSeg2CorpseDetails2 = FrontRibCageLeft.addOrReplaceChild("BackSeg2CorpseDetails2", CubeListBuilder.create(), PartPose.offsetAndRotation(32.75F, -19.25F, -30.0F, 0.5672F, 0.0F, 0.0F));

		PartDefinition FS2Body27 = BackSeg2CorpseDetails2.addOrReplaceChild("FS2Body27", CubeListBuilder.create(), PartPose.offsetAndRotation(-40.0928F, -14.4106F, 27.1462F, -0.132F, 0.7022F, 0.7426F));

		PartDefinition Leg_r36 = FS2Body27.addOrReplaceChild("Leg_r36", CubeListBuilder.create().texOffs(729, 18).addBox(-6.8969F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.4672F, 2.2911F, -5.6196F, 0.1597F, -0.7638F, -0.5852F));

		PartDefinition Arm_r62 = FS2Body27.addOrReplaceChild("Arm_r62", CubeListBuilder.create().texOffs(729, 18).addBox(-8.4781F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.7693F, -3.2271F, -2.7196F, 0.0232F, -0.8265F, -0.2967F));

		PartDefinition Arm_r63 = FS2Body27.addOrReplaceChild("Arm_r63", CubeListBuilder.create().texOffs(729, 18).addBox(-5.3518F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.283F, -0.6274F, 6.7458F, 0.0163F, 0.2642F, -0.2753F));

		PartDefinition TorsoBase_r37 = FS2Body27.addOrReplaceChild("TorsoBase_r37", CubeListBuilder.create().texOffs(729, 18).addBox(-2.75F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.376F, 1.0111F, -1.8956F, 0.1286F, -0.4614F, -0.5318F));

		PartDefinition TorsoTop_r32 = FS2Body27.addOrReplaceChild("TorsoTop_r32", CubeListBuilder.create().texOffs(729, 18).addBox(0.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(729, 18).addBox(7.0F, -5.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4072F, 1.6966F, -0.4934F, 0.0177F, -0.4775F, -0.2877F));

		PartDefinition Jaw_r3 = FS2Body27.addOrReplaceChild("Jaw_r3", CubeListBuilder.create().texOffs(729, 18).addBox(-0.248F, -4.9611F, -4.1134F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7147F, -0.3831F, 2.47F, 0.1692F, -0.2135F, -0.7249F));

		PartDefinition FS2Body28 = BackSeg2CorpseDetails2.addOrReplaceChild("FS2Body28", CubeListBuilder.create(), PartPose.offset(-31.0F, 22.0F, 0.0F));

		PartDefinition Leg_r37 = FS2Body28.addOrReplaceChild("Leg_r37", CubeListBuilder.create().texOffs(729, 18).addBox(-1.6379F, -0.8419F, -1.5864F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4096F, -3.5211F, 3.0704F, 0.2978F, -0.1848F, 0.5394F));

		PartDefinition Leg_r38 = FS2Body28.addOrReplaceChild("Leg_r38", CubeListBuilder.create().texOffs(729, 18).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.211F, 0.056F, 0.2559F));

		PartDefinition Arm_r64 = FS2Body28.addOrReplaceChild("Arm_r64", CubeListBuilder.create().texOffs(729, 18).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r27 = FS2Body28.addOrReplaceChild("Head_r27", CubeListBuilder.create().texOffs(729, 18).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.167F, -16.9397F, -2.5094F, -1.8953F, -1.1912F, 2.0859F));

		PartDefinition TorsoTop_r33 = FS2Body28.addOrReplaceChild("TorsoTop_r33", CubeListBuilder.create().texOffs(729, 18).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r38 = FS2Body28.addOrReplaceChild("TorsoBase_r38", CubeListBuilder.create().texOffs(729, 18).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition FS2Body29 = BackSeg2CorpseDetails2.addOrReplaceChild("FS2Body29", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.6712F, -0.8876F, 16.8238F, -2.7914F, -1.1572F, -0.0281F));

		PartDefinition Leg_r39 = FS2Body29.addOrReplaceChild("Leg_r39", CubeListBuilder.create().texOffs(729, 18).addBox(-1.5F, -2.0F, -5.0F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.8159F, -2.3674F, -1.5033F, 2.5447F, 0.613F, 1.6654F));

		PartDefinition TorsoBase_r39 = FS2Body29.addOrReplaceChild("TorsoBase_r39", CubeListBuilder.create().texOffs(729, 18).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.96F, -1.6167F, 3.4316F, 0.9443F, 0.4081F, -0.0114F));

		PartDefinition Arm_r65 = FS2Body29.addOrReplaceChild("Arm_r65", CubeListBuilder.create().texOffs(729, 18).addBox(-1.919F, -0.6698F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.3317F, 2.1134F, -1.0678F, 0.4749F, -0.0861F, 0.0821F));

		PartDefinition Arm_r66 = FS2Body29.addOrReplaceChild("Arm_r66", CubeListBuilder.create().texOffs(729, 18).addBox(-1.9496F, -2.0967F, -7.8252F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3079F, 3.3228F, -3.853F, 0.6895F, 0.5305F, -0.4982F));

		PartDefinition TorsoBottom_r21 = FS2Body29.addOrReplaceChild("TorsoBottom_r21", CubeListBuilder.create().texOffs(729, 18).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8747F, 1.1196F, -0.8638F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r28 = FS2Body29.addOrReplaceChild("Head_r28", CubeListBuilder.create().texOffs(729, 18).addBox(-3.7022F, -7.59F, -3.6521F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.13F, 4.0992F, -2.9916F, 2.6335F, 0.6629F, 0.1841F));

		PartDefinition FS2Body30 = BackSeg2CorpseDetails2.addOrReplaceChild("FS2Body30", CubeListBuilder.create().texOffs(729, 18).addBox(-1.0F, -3.0F, -2.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-37.75F, -3.0F, 6.0F, -1.8012F, -1.223F, 1.5377F));

		PartDefinition Leg_r40 = FS2Body30.addOrReplaceChild("Leg_r40", CubeListBuilder.create().texOffs(729, 18).addBox(-4.0F, -1.5F, -1.5F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3241F, 0.8525F, 2.1658F, -0.0088F, 0.4082F, -0.6342F));

		PartDefinition Head_r29 = FS2Body30.addOrReplaceChild("Head_r29", CubeListBuilder.create().texOffs(729, 18).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.365F, 1.0059F, -4.1978F, 0.1344F, 0.0263F, -0.1684F));

		PartDefinition Arm_r67 = FS2Body30.addOrReplaceChild("Arm_r67", CubeListBuilder.create().texOffs(729, 18).addBox(-1.5F, -1.5F, -0.5F, 3.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.6785F, -2.7301F, -5.7825F, 0.2187F, -0.6429F, -0.1325F));

		PartDefinition TorsoTop_r34 = FS2Body30.addOrReplaceChild("TorsoTop_r34", CubeListBuilder.create().texOffs(729, 18).addBox(-4.25F, -1.25F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, -1.5F, -7.0F, 0.0699F, 0.2698F, -0.4077F));

		PartDefinition FS2Body31 = BackSeg2CorpseDetails2.addOrReplaceChild("FS2Body31", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.6375F, 2.5832F, 30.3672F, -0.246F, 0.1514F, 0.7905F));

		PartDefinition TorsoBase_r40 = FS2Body31.addOrReplaceChild("TorsoBase_r40", CubeListBuilder.create().texOffs(729, 18).addBox(-3.0F, -2.5F, -4.0F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6797F, 3.274F, -1.5314F, -0.2616F, 0.0113F, 1.0893F));

		PartDefinition TorsoTop_r35 = FS2Body31.addOrReplaceChild("TorsoTop_r35", CubeListBuilder.create().texOffs(729, 18).addBox(-0.1415F, -2.3037F, 1.0214F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0048F, -1.187F, 1.0061F, -1.1368F, -0.3406F, 2.4406F));

		PartDefinition TorsoTop_r36 = FS2Body31.addOrReplaceChild("TorsoTop_r36", CubeListBuilder.create().texOffs(729, 18).addBox(4.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.2039F, -3.3286F, -2.3866F, -0.0283F, -0.1085F, 0.4234F));

		PartDefinition Head_r30 = FS2Body31.addOrReplaceChild("Head_r30", CubeListBuilder.create().texOffs(729, 18).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.2039F, -3.3286F, -2.3866F, -0.6455F, 0.4072F, 0.0777F));

		PartDefinition FS2Body32 = BackSeg2CorpseDetails2.addOrReplaceChild("FS2Body32", CubeListBuilder.create(), PartPose.offsetAndRotation(-21.75F, 10.6707F, 21.3576F, 1.5904F, 1.1755F, -2.4139F));

		PartDefinition Leg_r41 = FS2Body32.addOrReplaceChild("Leg_r41", CubeListBuilder.create().texOffs(729, 18).addBox(-2.664F, -1.8936F, -1.2202F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8845F, -2.5592F, 4.5018F, 0.8843F, 0.9235F, -0.0354F));

		PartDefinition TorsoBase_r41 = FS2Body32.addOrReplaceChild("TorsoBase_r41", CubeListBuilder.create().texOffs(729, 18).addBox(-3.0F, -4.0F, -3.25F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8042F, -0.1988F, 4.3066F, 0.4485F, 0.4285F, -0.1972F));

		PartDefinition Arm_r68 = FS2Body32.addOrReplaceChild("Arm_r68", CubeListBuilder.create().texOffs(729, 18).addBox(-1.919F, -1.1698F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.4569F, 0.9938F, -2.204F, -2.3868F, 0.3569F, -1.7879F));

		PartDefinition Arm_r69 = FS2Body32.addOrReplaceChild("Arm_r69", CubeListBuilder.create().texOffs(729, 18).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.7504F, -0.4172F, -4.1598F, 0.8274F, 0.6507F, -0.0884F));

		PartDefinition TorsoBottom_r22 = FS2Body32.addOrReplaceChild("TorsoBottom_r22", CubeListBuilder.create().texOffs(729, 18).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition FS2Body33 = BackSeg2CorpseDetails2.addOrReplaceChild("FS2Body33", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.75F, 9.8293F, 8.3576F, -2.5273F, -0.2143F, 1.6131F));

		PartDefinition Leg_r42 = FS2Body33.addOrReplaceChild("Leg_r42", CubeListBuilder.create().texOffs(729, 18).addBox(-2.664F, -8.6064F, -1.2202F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8845F, 4.5592F, 3.5018F, -0.234F, -0.5178F, -1.4767F));

		PartDefinition Leg_r43 = FS2Body33.addOrReplaceChild("Leg_r43", CubeListBuilder.create().texOffs(729, 18).addBox(-2.664F, 0.3936F, -1.2202F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8845F, 4.5592F, 3.5018F, -1.4744F, -0.2937F, -1.281F));

		PartDefinition TorsoBase_r42 = FS2Body33.addOrReplaceChild("TorsoBase_r42", CubeListBuilder.create().texOffs(729, 18).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8347F, 2.7363F, 2.2954F, -0.9443F, 0.4081F, 0.0114F));

		PartDefinition Arm_r70 = FS2Body33.addOrReplaceChild("Arm_r70", CubeListBuilder.create().texOffs(729, 18).addBox(-1.919F, -2.3302F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.4569F, -0.9938F, -2.204F, -0.4749F, -0.0861F, -0.0821F));

		PartDefinition Arm_r71 = FS2Body33.addOrReplaceChild("Arm_r71", CubeListBuilder.create().texOffs(729, 18).addBox(0.0019F, -1.0747F, -1.1122F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2454F, -2.6507F, -4.0053F, -0.5679F, 0.5824F, 0.2421F));

		PartDefinition TorsoTop_r37 = FS2Body33.addOrReplaceChild("TorsoTop_r37", CubeListBuilder.create().texOffs(729, 18).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition Head_r31 = FS2Body33.addOrReplaceChild("Head_r31", CubeListBuilder.create().texOffs(729, 18).addBox(-3.5F, -4.75F, -2.5F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1049F, -3.9697F, -7.4599F, -1.4988F, 0.6701F, 0.0532F));

		PartDefinition FS2Body34 = BackSeg2CorpseDetails2.addOrReplaceChild("FS2Body34", CubeListBuilder.create(), PartPose.offsetAndRotation(-33.75F, 26.8293F, -9.6424F, 0.259F, -0.1579F, -1.7716F));

		PartDefinition Arm_r72 = FS2Body34.addOrReplaceChild("Arm_r72", CubeListBuilder.create().texOffs(729, 18).addBox(-1.919F, -2.3302F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.4569F, -0.9938F, -2.204F, -1.6609F, -0.5587F, 1.5066F));

		PartDefinition TorsoBase_r43 = FS2Body34.addOrReplaceChild("TorsoBase_r43", CubeListBuilder.create().texOffs(729, 18).addBox(-3.5F, -2.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8347F, 2.7363F, 2.2954F, -0.4741F, 0.461F, 0.0476F));

		PartDefinition TorsoTop_r38 = FS2Body34.addOrReplaceChild("TorsoTop_r38", CubeListBuilder.create().texOffs(729, 18).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition Head_r32 = FS2Body34.addOrReplaceChild("Head_r32", CubeListBuilder.create().texOffs(729, 18).addBox(-3.5F, -4.75F, -3.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1049F, -3.9697F, -7.4599F, -1.2101F, -0.0972F, -0.2852F));

		PartDefinition FS2Body35 = BackSeg2CorpseDetails2.addOrReplaceChild("FS2Body35", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.75F, 27.8293F, 9.6424F, 2.669F, -1.3022F, -1.7271F));

		PartDefinition Leg_r44 = FS2Body35.addOrReplaceChild("Leg_r44", CubeListBuilder.create().texOffs(729, 18).addBox(-0.336F, -8.6064F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8845F, 4.5592F, -3.5018F, 0.234F, -0.5178F, 1.4767F));

		PartDefinition Leg_r45 = FS2Body35.addOrReplaceChild("Leg_r45", CubeListBuilder.create().texOffs(729, 18).addBox(-0.336F, 0.3936F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8845F, 4.5592F, -3.5018F, 1.4744F, -0.2937F, 1.281F));

		PartDefinition TorsoBase_r44 = FS2Body35.addOrReplaceChild("TorsoBase_r44", CubeListBuilder.create().texOffs(729, 18).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, -2.2954F, 0.9443F, 0.4081F, -0.0114F));

		PartDefinition Arm_r73 = FS2Body35.addOrReplaceChild("Arm_r73", CubeListBuilder.create().texOffs(729, 18).addBox(-1.081F, -2.3302F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, -0.9938F, 2.204F, 0.4749F, -0.0861F, 0.0821F));

		PartDefinition Arm_r74 = FS2Body35.addOrReplaceChild("Arm_r74", CubeListBuilder.create().texOffs(729, 18).addBox(-3.0019F, -1.0747F, -6.8878F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2454F, -2.6507F, 4.0053F, 0.5679F, 0.5824F, -0.2421F));

		PartDefinition TorsoTop_r39 = FS2Body35.addOrReplaceChild("TorsoTop_r39", CubeListBuilder.create().texOffs(729, 18).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r33 = FS2Body35.addOrReplaceChild("Head_r33", CubeListBuilder.create().texOffs(729, 18).addBox(-4.5F, -4.75F, -4.5F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, 7.4599F, 1.4988F, 0.6701F, -0.0532F));

		PartDefinition FS2Body36 = BackSeg2CorpseDetails2.addOrReplaceChild("FS2Body36", CubeListBuilder.create(), PartPose.offsetAndRotation(-26.8288F, 27.3876F, -5.8238F, 2.6349F, -0.5289F, 0.8158F));

		PartDefinition Leg_r46 = FS2Body36.addOrReplaceChild("Leg_r46", CubeListBuilder.create().texOffs(729, 18).addBox(-1.5F, -1.0F, -5.0F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.8159F, 2.3674F, 1.5033F, 2.5447F, 0.613F, 1.6654F));

		PartDefinition TorsoBase_r45 = FS2Body36.addOrReplaceChild("TorsoBase_r45", CubeListBuilder.create().texOffs(729, 18).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.96F, 1.6167F, -3.4316F, 0.9443F, 0.4081F, -0.0114F));

		PartDefinition Arm_r75 = FS2Body36.addOrReplaceChild("Arm_r75", CubeListBuilder.create().texOffs(729, 18).addBox(-1.081F, -2.3303F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.3317F, -2.1134F, 1.0678F, 0.4749F, -0.0861F, 0.0821F));

		PartDefinition Arm_r76 = FS2Body36.addOrReplaceChild("Arm_r76", CubeListBuilder.create().texOffs(729, 18).addBox(1.9496F, -0.9033F, 0.8252F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3079F, -3.3228F, 3.853F, 0.9353F, 0.8543F, 0.1475F));

		PartDefinition TorsoTop_r40 = FS2Body36.addOrReplaceChild("TorsoTop_r40", CubeListBuilder.create().texOffs(729, 18).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8747F, -1.1196F, 0.8638F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition FS2Body37 = BackSeg2CorpseDetails2.addOrReplaceChild("FS2Body37", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.75F, -9.9455F, 32.2449F, -1.8305F, -0.9271F, 1.474F));

		PartDefinition Leg_r47 = FS2Body37.addOrReplaceChild("Leg_r47", CubeListBuilder.create().texOffs(729, 18).addBox(-2.3542F, -1.7975F, -4.5735F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2884F, 5.4707F, -4.3625F, 0.6333F, -0.2284F, -0.6041F));

		PartDefinition TorsoBase_r46 = FS2Body37.addOrReplaceChild("TorsoBase_r46", CubeListBuilder.create().texOffs(729, 18).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, -2.2954F, 0.9443F, 0.4081F, -0.0114F));

		PartDefinition Arm_r77 = FS2Body37.addOrReplaceChild("Arm_r77", CubeListBuilder.create().texOffs(729, 18).addBox(-1.081F, -2.3303F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, -0.9938F, 2.204F, 1.1287F, -0.1787F, 0.013F));

		PartDefinition TorsoTop_r41 = FS2Body37.addOrReplaceChild("TorsoTop_r41", CubeListBuilder.create().texOffs(729, 18).addBox(-4.8215F, -2.7821F, -1.8697F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4348F, -0.2187F, -0.0357F));

		PartDefinition FS2Body38 = BackSeg2CorpseDetails2.addOrReplaceChild("FS2Body38", CubeListBuilder.create(), PartPose.offsetAndRotation(-40.6375F, 45.2279F, -13.4909F, -1.2471F, -0.2815F, 1.1018F));

		PartDefinition TorsoBase_r47 = FS2Body38.addOrReplaceChild("TorsoBase_r47", CubeListBuilder.create().texOffs(729, 18).addBox(-3.0F, -0.5F, -4.0F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6797F, -3.274F, -1.5314F, 0.2616F, 0.0113F, -1.0893F));

		PartDefinition TorsoBottom_r23 = FS2Body38.addOrReplaceChild("TorsoBottom_r23", CubeListBuilder.create().texOffs(729, 18).addBox(-0.1415F, -0.6963F, 1.0213F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0048F, 1.187F, 1.0061F, 0.6379F, -1.0548F, -1.7291F));

		PartDefinition TorsoBottom_r24 = FS2Body38.addOrReplaceChild("TorsoBottom_r24", CubeListBuilder.create().texOffs(729, 18).addBox(4.0F, -2.25F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.2039F, 3.3286F, -2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r34 = FS2Body38.addOrReplaceChild("Head_r34", CubeListBuilder.create().texOffs(729, 18).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.2039F, 3.3286F, -2.3866F, 0.6455F, 0.4072F, -0.0777F));

		PartDefinition FS2Body39 = BackSeg2CorpseDetails2.addOrReplaceChild("FS2Body39", CubeListBuilder.create(), PartPose.offsetAndRotation(-32.75F, 43.9055F, -11.948F, -1.743F, -0.3863F, 1.9861F));

		PartDefinition Leg_r48 = FS2Body39.addOrReplaceChild("Leg_r48", CubeListBuilder.create().texOffs(729, 18).addBox(-2.3542F, -1.2025F, -4.5735F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2884F, -5.4707F, -4.3625F, -0.6333F, -0.2284F, 0.6041F));

		PartDefinition TorsoBase_r48 = FS2Body39.addOrReplaceChild("TorsoBase_r48", CubeListBuilder.create().texOffs(729, 18).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, -2.7363F, -2.2954F, -0.9443F, 0.4081F, 0.0114F));

		PartDefinition Arm_r78 = FS2Body39.addOrReplaceChild("Arm_r78", CubeListBuilder.create().texOffs(729, 18).addBox(-1.081F, -0.6698F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, 0.9938F, 2.204F, -1.1287F, -0.1787F, -0.013F));

		PartDefinition TorsoBottom_r25 = FS2Body39.addOrReplaceChild("TorsoBottom_r25", CubeListBuilder.create().texOffs(729, 18).addBox(-4.8215F, -1.2179F, -1.8697F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.4348F, -0.2187F, 0.0357F));

		PartDefinition FS2Body43 = BackSeg2CorpseDetails2.addOrReplaceChild("FS2Body43", CubeListBuilder.create(), PartPose.offsetAndRotation(-26.75F, 24.8293F, 23.3576F, 1.1009F, 1.2144F, -0.834F));

		PartDefinition Leg_r49 = FS2Body43.addOrReplaceChild("Leg_r49", CubeListBuilder.create().texOffs(729, 18).addBox(-2.664F, -8.6064F, -1.2202F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8845F, 4.5592F, 3.5018F, -0.234F, -0.5178F, -1.4767F));

		PartDefinition Leg_r50 = FS2Body43.addOrReplaceChild("Leg_r50", CubeListBuilder.create().texOffs(729, 18).addBox(-2.664F, 0.3936F, -1.2202F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8845F, 4.5592F, 3.5018F, -1.4744F, -0.2937F, -1.281F));

		PartDefinition TorsoBase_r49 = FS2Body43.addOrReplaceChild("TorsoBase_r49", CubeListBuilder.create().texOffs(729, 18).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8347F, 2.7363F, 2.2954F, -0.9443F, 0.4081F, 0.0114F));

		PartDefinition Arm_r79 = FS2Body43.addOrReplaceChild("Arm_r79", CubeListBuilder.create().texOffs(729, 18).addBox(-1.919F, -2.3302F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.4569F, -0.9938F, -2.204F, -0.4749F, -0.0861F, -0.0821F));

		PartDefinition Arm_r80 = FS2Body43.addOrReplaceChild("Arm_r80", CubeListBuilder.create().texOffs(729, 18).addBox(0.0019F, -1.0747F, -1.1122F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2454F, -2.6507F, -4.0053F, -0.5679F, 0.5824F, 0.2421F));

		PartDefinition TorsoTop_r42 = FS2Body43.addOrReplaceChild("TorsoTop_r42", CubeListBuilder.create().texOffs(729, 18).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition Head_r35 = FS2Body43.addOrReplaceChild("Head_r35", CubeListBuilder.create().texOffs(729, 18).addBox(-3.5F, -4.75F, -2.5F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1049F, -3.9697F, -7.46F, -1.4988F, 0.6701F, 0.0532F));

		PartDefinition FS2Body44 = BackSeg2CorpseDetails2.addOrReplaceChild("FS2Body44", CubeListBuilder.create(), PartPose.offsetAndRotation(-22.75F, 38.8293F, 9.3576F, 1.1009F, 1.2144F, -0.834F));

		PartDefinition Leg_r51 = FS2Body44.addOrReplaceChild("Leg_r51", CubeListBuilder.create().texOffs(729, 18).addBox(-2.664F, -8.6064F, -1.2202F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8845F, 4.5592F, 3.5018F, -0.234F, -0.5178F, -1.4767F));

		PartDefinition Leg_r52 = FS2Body44.addOrReplaceChild("Leg_r52", CubeListBuilder.create().texOffs(729, 18).addBox(-2.664F, 0.3936F, -1.2202F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8845F, 4.5592F, 3.5018F, -1.4744F, -0.2937F, -1.281F));

		PartDefinition TorsoBase_r50 = FS2Body44.addOrReplaceChild("TorsoBase_r50", CubeListBuilder.create().texOffs(729, 18).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8347F, 2.7363F, 2.2954F, -0.9443F, 0.4081F, 0.0114F));

		PartDefinition Arm_r81 = FS2Body44.addOrReplaceChild("Arm_r81", CubeListBuilder.create().texOffs(729, 18).addBox(-1.919F, -2.3302F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.4569F, -0.9938F, -2.204F, -0.4749F, -0.0861F, -0.0821F));

		PartDefinition Arm_r82 = FS2Body44.addOrReplaceChild("Arm_r82", CubeListBuilder.create().texOffs(729, 18).addBox(0.0019F, -1.0747F, -1.1122F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2454F, -2.6507F, -4.0053F, -0.5679F, 0.5824F, 0.2421F));

		PartDefinition TorsoTop_r43 = FS2Body44.addOrReplaceChild("TorsoTop_r43", CubeListBuilder.create().texOffs(729, 18).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition Head_r36 = FS2Body44.addOrReplaceChild("Head_r36", CubeListBuilder.create().texOffs(729, 18).addBox(-3.5F, -4.75F, -2.5F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1049F, -3.9697F, -7.4599F, -1.4988F, 0.6701F, 0.0532F));

		PartDefinition BackTumors = Segment.addOrReplaceChild("BackTumors", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Tumor = BackTumors.addOrReplaceChild("Tumor", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.4336F, -22.0F, 22.6488F, -1.7017F, 0.0F, 0.0F));

		PartDefinition Biomass_r1 = Tumor.addOrReplaceChild("Biomass_r1", CubeListBuilder.create().texOffs(768, 12).addBox(-4.5F, -4.5F, -4.5F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9926F, -2.3258F, 0.612F, 0.3699F, -0.7124F, -0.2154F));

		PartDefinition Biomass_r2 = Tumor.addOrReplaceChild("Biomass_r2", CubeListBuilder.create().texOffs(768, 12).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8902F, -2.4341F, 6.7892F, -0.1987F, 0.4755F, -0.1473F));

		PartDefinition Biomass_r3 = Tumor.addOrReplaceChild("Biomass_r3", CubeListBuilder.create().texOffs(768, 12).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2826F, -1.3864F, -0.1536F, 0.0F, -0.5236F, -0.3491F));

		PartDefinition Biomass_r4 = Tumor.addOrReplaceChild("Biomass_r4", CubeListBuilder.create().texOffs(768, 12).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2467F, -2.5148F, 7.8847F, -0.1801F, 0.3913F, -0.0164F));

		PartDefinition Tumor2 = BackTumors.addOrReplaceChild("Tumor2", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.4336F, -50.0F, 22.6488F, -1.6814F, -0.0702F, -0.5633F));

		PartDefinition Biomass_r5 = Tumor2.addOrReplaceChild("Biomass_r5", CubeListBuilder.create().texOffs(768, 12).addBox(-4.5F, -4.5F, -4.5F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9926F, -2.3258F, 0.612F, 0.3699F, -0.7124F, -0.2154F));

		PartDefinition Biomass_r6 = Tumor2.addOrReplaceChild("Biomass_r6", CubeListBuilder.create().texOffs(768, 12).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8902F, -2.4341F, 6.7892F, -0.1987F, 0.4755F, -0.1473F));

		PartDefinition Biomass_r7 = Tumor2.addOrReplaceChild("Biomass_r7", CubeListBuilder.create().texOffs(768, 12).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2826F, -1.3864F, -0.1536F, 0.0F, -0.5236F, -0.3491F));

		PartDefinition Biomass_r8 = Tumor2.addOrReplaceChild("Biomass_r8", CubeListBuilder.create().texOffs(768, 12).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2467F, -2.5148F, 7.8847F, -0.1801F, 0.3913F, -0.0164F));

		PartDefinition Tumor3 = BackTumors.addOrReplaceChild("Tumor3", CubeListBuilder.create(), PartPose.offsetAndRotation(10.5664F, -22.0F, 22.6488F, -1.687F, 0.0603F, 0.4765F));

		PartDefinition Biomass_r9 = Tumor3.addOrReplaceChild("Biomass_r9", CubeListBuilder.create().texOffs(768, 12).addBox(-4.5F, -4.5F, -4.5F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9926F, -2.3258F, 0.612F, 0.3699F, -0.7124F, -0.2154F));

		PartDefinition Biomass_r10 = Tumor3.addOrReplaceChild("Biomass_r10", CubeListBuilder.create().texOffs(768, 12).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8902F, -2.4341F, 6.7892F, -0.1987F, 0.4755F, -0.1473F));

		PartDefinition Biomass_r11 = Tumor3.addOrReplaceChild("Biomass_r11", CubeListBuilder.create().texOffs(768, 12).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2826F, -1.3864F, -0.1536F, 0.0F, -0.5236F, -0.3491F));

		PartDefinition Biomass_r12 = Tumor3.addOrReplaceChild("Biomass_r12", CubeListBuilder.create().texOffs(768, 12).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2467F, -2.5148F, 7.8847F, -0.1801F, 0.3913F, -0.0164F));

		PartDefinition Tumor4 = BackTumors.addOrReplaceChild("Tumor4", CubeListBuilder.create(), PartPose.offsetAndRotation(8.5664F, -60.0F, 22.6488F, -1.7017F, 0.0F, 0.0F));

		PartDefinition Biomass_r13 = Tumor4.addOrReplaceChild("Biomass_r13", CubeListBuilder.create().texOffs(768, 12).addBox(-4.5F, -4.5F, -4.5F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9926F, -2.3258F, 0.612F, 0.3699F, -0.7124F, -0.2154F));

		PartDefinition Biomass_r14 = Tumor4.addOrReplaceChild("Biomass_r14", CubeListBuilder.create().texOffs(768, 12).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8902F, -2.4341F, 6.7892F, -0.1987F, 0.4755F, -0.1473F));

		PartDefinition Biomass_r15 = Tumor4.addOrReplaceChild("Biomass_r15", CubeListBuilder.create().texOffs(768, 12).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2826F, -1.3864F, -0.1536F, 0.0F, -0.5236F, -0.3491F));

		PartDefinition Biomass_r16 = Tumor4.addOrReplaceChild("Biomass_r16", CubeListBuilder.create().texOffs(768, 12).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2467F, -2.5148F, 7.8847F, -0.1801F, 0.3913F, -0.0164F));

		PartDefinition Tumor5 = BackTumors.addOrReplaceChild("Tumor5", CubeListBuilder.create(), PartPose.offsetAndRotation(12.5664F, -33.0F, 22.6488F, -1.6814F, 0.0702F, 0.5633F));

		PartDefinition Biomass_r17 = Tumor5.addOrReplaceChild("Biomass_r17", CubeListBuilder.create().texOffs(768, 12).addBox(-4.5F, -4.5F, -4.5F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9926F, -2.3258F, 0.612F, 0.3699F, -0.7124F, -0.2154F));

		PartDefinition Biomass_r18 = Tumor5.addOrReplaceChild("Biomass_r18", CubeListBuilder.create().texOffs(768, 12).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8902F, -2.4341F, 6.7892F, -0.1987F, 0.4755F, -0.1473F));

		PartDefinition Biomass_r19 = Tumor5.addOrReplaceChild("Biomass_r19", CubeListBuilder.create().texOffs(768, 12).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2826F, -1.3864F, -0.1536F, 0.0F, -0.5236F, -0.3491F));

		PartDefinition Biomass_r20 = Tumor5.addOrReplaceChild("Biomass_r20", CubeListBuilder.create().texOffs(768, 12).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2467F, -2.5148F, 7.8847F, -0.1801F, 0.3913F, -0.0164F));

		PartDefinition Tumor6 = BackTumors.addOrReplaceChild("Tumor6", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.4336F, -34.0F, 22.6488F, -1.6636F, -0.0924F, -0.7811F));

		PartDefinition Biomass_r21 = Tumor6.addOrReplaceChild("Biomass_r21", CubeListBuilder.create().texOffs(768, 12).addBox(-4.5F, -4.5F, -4.5F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9926F, -2.3258F, 0.612F, 0.3699F, -0.7124F, -0.2154F));

		PartDefinition Biomass_r22 = Tumor6.addOrReplaceChild("Biomass_r22", CubeListBuilder.create().texOffs(768, 12).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8902F, -2.4341F, 6.7892F, -0.1987F, 0.4755F, -0.1473F));

		PartDefinition Biomass_r23 = Tumor6.addOrReplaceChild("Biomass_r23", CubeListBuilder.create().texOffs(768, 12).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2826F, -1.3864F, -0.1536F, 0.0F, -0.5236F, -0.3491F));

		PartDefinition Biomass_r24 = Tumor6.addOrReplaceChild("Biomass_r24", CubeListBuilder.create().texOffs(768, 12).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2467F, -2.5148F, 7.8847F, -0.1801F, 0.3913F, -0.0164F));

		PartDefinition Tumor7 = BackTumors.addOrReplaceChild("Tumor7", CubeListBuilder.create(), PartPose.offsetAndRotation(9.5664F, -44.0F, 22.6488F, -1.6713F, -0.084F, -0.6939F));

		PartDefinition Biomass_r25 = Tumor7.addOrReplaceChild("Biomass_r25", CubeListBuilder.create().texOffs(768, 12).addBox(-4.5F, -4.5F, -4.5F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9926F, -2.3258F, 0.612F, 0.3699F, -0.7124F, -0.2154F));

		PartDefinition Biomass_r26 = Tumor7.addOrReplaceChild("Biomass_r26", CubeListBuilder.create().texOffs(768, 12).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8902F, -2.4341F, 6.7892F, -0.1987F, 0.4755F, -0.1473F));

		PartDefinition Biomass_r27 = Tumor7.addOrReplaceChild("Biomass_r27", CubeListBuilder.create().texOffs(768, 12).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2826F, -1.3864F, -0.1536F, 0.0F, -0.5236F, -0.3491F));

		PartDefinition Tumor8 = BackTumors.addOrReplaceChild("Tumor8", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.4336F, -61.0F, 22.6488F, -1.7017F, 0.0F, 0.0F));

		PartDefinition Biomass_r28 = Tumor8.addOrReplaceChild("Biomass_r28", CubeListBuilder.create().texOffs(768, 12).addBox(-4.5F, -4.5F, -4.5F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9926F, -2.3258F, 0.612F, 0.3699F, -0.7124F, -0.2154F));

		PartDefinition Biomass_r29 = Tumor8.addOrReplaceChild("Biomass_r29", CubeListBuilder.create().texOffs(768, 12).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8902F, -2.4341F, 6.7892F, -0.1987F, 0.4755F, -0.1473F));

		PartDefinition Biomass_r30 = Tumor8.addOrReplaceChild("Biomass_r30", CubeListBuilder.create().texOffs(768, 12).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2826F, -1.3864F, -0.1536F, 0.0F, -0.5236F, -0.3491F));

		PartDefinition Biomass_r31 = Tumor8.addOrReplaceChild("Biomass_r31", CubeListBuilder.create().texOffs(768, 12).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2467F, -2.5148F, 7.8847F, -0.1801F, 0.3913F, -0.0164F));

		PartDefinition Tumor9 = BackTumors.addOrReplaceChild("Tumor9", CubeListBuilder.create(), PartPose.offsetAndRotation(4.5664F, -11.0F, 22.6488F, -1.4908F, 0.1037F, 2.2294F));

		PartDefinition Biomass_r32 = Tumor9.addOrReplaceChild("Biomass_r32", CubeListBuilder.create().texOffs(768, 12).addBox(-4.5F, -4.5F, -4.5F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9926F, -2.3258F, 0.612F, 0.3699F, -0.7124F, -0.2154F));

		PartDefinition Biomass_r33 = Tumor9.addOrReplaceChild("Biomass_r33", CubeListBuilder.create().texOffs(768, 12).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8902F, -2.4341F, 6.7892F, -0.1987F, 0.4755F, -0.1473F));

		PartDefinition Biomass_r34 = Tumor9.addOrReplaceChild("Biomass_r34", CubeListBuilder.create().texOffs(768, 12).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2826F, -1.3864F, -0.1536F, 0.0F, -0.5236F, -0.3491F));

		PartDefinition Biomass_r35 = Tumor9.addOrReplaceChild("Biomass_r35", CubeListBuilder.create().texOffs(768, 12).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2467F, -2.5148F, 7.8847F, -0.1801F, 0.3913F, -0.0164F));

		PartDefinition Tumor10 = BackTumors.addOrReplaceChild("Tumor10", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.4336F, -58.0F, 22.6488F, -1.7017F, 0.0F, 0.0F));

		PartDefinition Biomass_r36 = Tumor10.addOrReplaceChild("Biomass_r36", CubeListBuilder.create().texOffs(768, 12).addBox(-4.5F, -4.5F, -4.5F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9926F, -2.3258F, 0.612F, 0.3699F, -0.7124F, -0.2154F));

		PartDefinition Biomass_r37 = Tumor10.addOrReplaceChild("Biomass_r37", CubeListBuilder.create().texOffs(768, 12).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8902F, -2.4341F, 6.7892F, -0.1987F, 0.4755F, -0.1473F));

		PartDefinition Biomass_r38 = Tumor10.addOrReplaceChild("Biomass_r38", CubeListBuilder.create().texOffs(768, 12).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2826F, -1.3864F, -0.1536F, 0.0F, -0.5236F, -0.3491F));

		PartDefinition Biomass_r39 = Tumor10.addOrReplaceChild("Biomass_r39", CubeListBuilder.create().texOffs(768, 12).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2467F, -2.5148F, 7.8847F, -0.1801F, 0.3913F, -0.0164F));

		PartDefinition Body2 = Segment.addOrReplaceChild("Body2", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.0F, 3.0F, -21.5F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r76 = Body2.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(182, 375).addBox(-5.0F, -30.0F, -1.0F, 9.0F, 24.0F, 23.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.0F, -0.25F, -18.0F, 0.0F, -0.6109F, 0.0F));

		PartDefinition cube_r77 = Body2.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(116, 370).addBox(-4.0F, -30.0F, -1.0F, 12.0F, 24.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-29.0F, 0.0F, -2.0F, 0.0F, 0.1745F, 0.0F));

		PartDefinition cube_r78 = Body2.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(264, 76).addBox(-3.0F, -29.0F, -5.0F, 16.0F, 24.0F, 25.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-23.0F, 0.0F, 18.0F, 0.0F, 1.0472F, 0.0F));

		PartDefinition cube_r79 = Body2.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(0, 150).addBox(-4.0F, 1.0F, 5.0F, 28.0F, 3.0F, 40.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.0F, -8.0F, 12.0F, 0.0F, -2.3126F, 0.0F));

		PartDefinition cube_r80 = Body2.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(144, 33).addBox(-4.0F, 1.0F, 5.0F, 28.0F, 3.0F, 40.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -7.0F, 28.0F, 0.0F, 2.0508F, 0.0F));

		PartDefinition cube_r81 = Body2.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(200, 155).addBox(-4.0F, -30.0F, -1.0F, 26.0F, 25.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, 0.0F, 28.0F, 0.0F, 1.6144F, 0.0F));

		PartDefinition cube_r82 = Body2.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(306, 0).addBox(-4.0F, -29.0F, -1.0F, 17.0F, 24.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0F, 0.0F, 28.0F, 0.0F, 2.0944F, 0.0F));

		PartDefinition cube_r83 = Body2.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(378, 90).addBox(-5.0F, -29.0F, -1.0F, 9.0F, 25.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(33.0F, -0.25F, 0.0F, 0.0F, -2.4435F, 0.0F));

		PartDefinition cube_r84 = Body2.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(346, 45).addBox(-13.0F, -28.0F, -1.0F, 14.0F, 24.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(37.0F, 0.0F, 0.0F, 0.0F, -0.2618F, 0.0F));

		PartDefinition Body3 = Segment.addOrReplaceChild("Body3", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.0F, -39.0F, -13.0F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r85 = Body3.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(382, 0).addBox(-5.0F, -29.0F, -1.0F, 9.0F, 21.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.0F, 0.0F, -16.0F, 0.0F, -0.6109F, 0.0F));

		PartDefinition cube_r86 = Body3.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(246, 375).addBox(-4.0F, -30.0F, -1.0F, 12.0F, 24.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-29.0F, 0.0F, -2.0F, 0.0F, 0.1745F, 0.0F));

		PartDefinition cube_r87 = Body3.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(0, 272).addBox(-3.0F, -29.0F, -5.0F, 16.0F, 24.0F, 25.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-23.0F, 0.0F, 18.0F, 0.0F, 1.0472F, 0.0F));

		PartDefinition cube_r88 = Body3.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(200, 201).addBox(-4.0F, -30.0F, -1.0F, 26.0F, 25.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, 0.0F, 28.0F, 0.0F, 1.6144F, 0.0F));

		PartDefinition cube_r89 = Body3.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(0, 96).addBox(-7.9541F, -6.0457F, -5.9531F, 27.0F, 3.0F, 51.0F, new CubeDeformation(0.0F))
				.texOffs(144, 0).addBox(-7.9541F, -5.0457F, -5.9531F, 50.0F, 2.0F, 31.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -27.0F, 28.0F, 3.0761F, 0.6943F, 3.1076F));

		PartDefinition cube_r90 = Body3.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(40, 338).addBox(-4.0F, -29.0F, -1.0F, 17.0F, 24.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0F, 0.0F, 28.0F, 0.0F, 2.0944F, 0.0F));

		PartDefinition cube_r91 = Body3.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(380, 218).addBox(-5.0F, -29.0F, -1.0F, 9.0F, 22.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(33.0F, 0.0F, 0.0F, 0.0F, -2.4435F, 0.0F));

		PartDefinition cube_r92 = Body3.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(356, 295).addBox(-13.0F, -28.0F, -1.0F, 14.0F, 24.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(37.0F, 0.0F, 0.0F, 0.0F, -0.2618F, 0.0F));

		PartDefinition Body1 = Segment.addOrReplaceChild("Body1", CubeListBuilder.create(), PartPose.offset(-2.0F, -16.0F, -14.5F));

		PartDefinition cube_r93 = Body1.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(312, 388).addBox(-5.0F, -29.0F, -1.0F, 9.0F, 18.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.0F, 0.0F, -16.0F, 0.0F, -0.6545F, 0.0F));

		PartDefinition cube_r94 = Body1.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(356, 340).addBox(-4.0F, -33.0F, -1.0F, 12.0F, 27.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-29.0F, 0.0F, -2.0F, 0.0F, 0.1745F, 0.0F));

		PartDefinition cube_r95 = Body1.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(222, 247).addBox(-3.0F, -31.0F, -5.0F, 16.0F, 26.0F, 25.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-23.0F, 0.0F, 18.0F, 0.0F, 1.0472F, 0.0F));

		PartDefinition cube_r96 = Body1.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(128, 247).addBox(-4.0F, -30.0F, -1.0F, 26.0F, 25.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, 0.0F, 28.0F, 0.0F, 1.6144F, 0.0F));

		PartDefinition cube_r97 = Body1.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(304, 247).addBox(-4.0F, -32.0F, -1.0F, 17.0F, 27.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0F, 0.0F, 28.0F, 0.0F, 2.0944F, 0.0F));

		PartDefinition cube_r98 = Body1.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(40, 383).addBox(-5.0F, -29.0F, -1.0F, 9.0F, 18.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(33.0F, 0.0F, 0.0F, 0.0F, -2.4435F, 0.0F));

		PartDefinition cube_r99 = Body1.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(344, 170).addBox(-13.0F, -31.0F, -1.0F, 14.0F, 27.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(37.0F, 0.0F, 0.0F, 0.0F, -0.2618F, 0.0F));

		PartDefinition Brains = Segment.addOrReplaceChild("Brains", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition tissue_r1 = Brains.addOrReplaceChild("tissue_r1", CubeListBuilder.create().texOffs(0, 321).addBox(1.0F, -63.0F, -19.0F, 0.0F, 63.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, -5.0F, -10.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition tissue_r2 = Brains.addOrReplaceChild("tissue_r2", CubeListBuilder.create().texOffs(0, 321).addBox(1.0F, -63.0F, -19.0F, 0.0F, 63.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.0F, -2.0F, -10.0F, 0.0F, -0.8727F, 0.0F));

		PartDefinition FrontBrains = Brains.addOrReplaceChild("FrontBrains", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -26.0F, 0.0F, 0.0873F, 0.0F, 0.0F));

		PartDefinition Brain1 = FrontBrains.addOrReplaceChild("Brain1", CubeListBuilder.create().texOffs(120, 112).addBox(-2.6667F, -5.0F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.8333F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.6667F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-7.1974F, -28.8588F, -12.564F, 1.3526F, 0.0F, -0.1309F));

		PartDefinition Brain2 = FrontBrains.addOrReplaceChild("Brain2", CubeListBuilder.create().texOffs(120, 112).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(1.582F, -26.192F, -15.0284F, 1.3413F, 0.088F, 0.0878F));

		PartDefinition Brain11 = FrontBrains.addOrReplaceChild("Brain11", CubeListBuilder.create().texOffs(120, 112).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.329F, -33.3044F, -12.7588F, 1.4111F, -0.122F, -0.0483F));

		PartDefinition Brain3 = FrontBrains.addOrReplaceChild("Brain3", CubeListBuilder.create().texOffs(120, 112).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(8.9234F, -29.5315F, -13.0562F, 1.4699F, -0.3751F, -0.193F));

		PartDefinition Brain4 = FrontBrains.addOrReplaceChild("Brain4", CubeListBuilder.create().texOffs(120, 112).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(5.1048F, -40.2714F, -12.0087F, 1.5231F, -0.0299F, 0.1016F));

		PartDefinition Brain5 = FrontBrains.addOrReplaceChild("Brain5", CubeListBuilder.create().texOffs(120, 112).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-4.7649F, -39.9808F, -11.7667F, 1.1843F, 0.173F, 0.0156F));

		PartDefinition Brain19 = FrontBrains.addOrReplaceChild("Brain19", CubeListBuilder.create().texOffs(120, 112).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-10.7649F, -33.9808F, -11.7667F, 1.1133F, 0.5723F, -0.1751F));

		PartDefinition Brain20 = FrontBrains.addOrReplaceChild("Brain20", CubeListBuilder.create().texOffs(120, 112).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-9.7649F, -16.9808F, -9.7667F, 1.0306F, 0.7643F, -0.3079F));

		PartDefinition Brain26 = FrontBrains.addOrReplaceChild("Brain26", CubeListBuilder.create().texOffs(120, 112).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(14.9234F, -29.5315F, -5.0562F, 1.4699F, -0.3751F, -0.193F));

		PartDefinition Brain27 = FrontBrains.addOrReplaceChild("Brain27", CubeListBuilder.create().texOffs(120, 112).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(17.9234F, -15.5315F, -5.0562F, 1.4699F, -0.3751F, -0.193F));

		PartDefinition FrontBrains2 = Brains.addOrReplaceChild("FrontBrains2", CubeListBuilder.create(), PartPose.offset(0.0F, -5.0F, 0.0F));

		PartDefinition Brain6 = FrontBrains2.addOrReplaceChild("Brain6", CubeListBuilder.create().texOffs(120, 112).addBox(-2.6667F, -5.0F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.8333F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.6667F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-7.1974F, -28.8588F, -12.564F, 1.3526F, 0.0F, -0.1309F));

		PartDefinition Brain7 = FrontBrains2.addOrReplaceChild("Brain7", CubeListBuilder.create().texOffs(120, 112).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(1.582F, -26.192F, -15.0284F, 1.3413F, 0.088F, 0.0878F));

		PartDefinition Brain8 = FrontBrains2.addOrReplaceChild("Brain8", CubeListBuilder.create().texOffs(120, 112).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.329F, -33.3044F, -12.7588F, 1.4111F, -0.122F, -0.0483F));

		PartDefinition Brain9 = FrontBrains2.addOrReplaceChild("Brain9", CubeListBuilder.create().texOffs(120, 112).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(8.9234F, -29.5315F, -13.0562F, 1.4699F, -0.3751F, -0.193F));

		PartDefinition Brain10 = FrontBrains2.addOrReplaceChild("Brain10", CubeListBuilder.create().texOffs(120, 112).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(5.1048F, -40.2714F, -12.0087F, 1.5231F, -0.0299F, 0.1016F));

		PartDefinition Brain12 = FrontBrains2.addOrReplaceChild("Brain12", CubeListBuilder.create().texOffs(120, 112).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-4.7649F, -39.9808F, -11.7667F, 1.1843F, 0.173F, 0.0156F));

		PartDefinition Brain21 = FrontBrains2.addOrReplaceChild("Brain21", CubeListBuilder.create().texOffs(120, 112).addBox(-2.6667F, -5.0F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.8333F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.6667F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-14.1974F, -28.8588F, -5.564F, 1.3526F, 0.0F, -0.1309F));

		PartDefinition Brain25 = FrontBrains2.addOrReplaceChild("Brain25", CubeListBuilder.create().texOffs(120, 112).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(18.9234F, -29.5315F, -7.0562F, 1.4699F, -0.3751F, -0.193F));

		PartDefinition FrontBrains3 = Brains.addOrReplaceChild("FrontBrains3", CubeListBuilder.create(), PartPose.offset(0.0F, 17.0F, -2.0F));

		PartDefinition Brain13 = FrontBrains3.addOrReplaceChild("Brain13", CubeListBuilder.create().texOffs(120, 112).addBox(-2.6667F, -5.0F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.8333F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.6667F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-7.1974F, -28.8588F, -12.564F, 1.3526F, 0.0F, -0.1309F));

		PartDefinition Brain14 = FrontBrains3.addOrReplaceChild("Brain14", CubeListBuilder.create().texOffs(120, 112).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(1.582F, -26.192F, -15.0284F, 1.3413F, 0.088F, 0.0878F));

		PartDefinition Brain15 = FrontBrains3.addOrReplaceChild("Brain15", CubeListBuilder.create().texOffs(120, 112).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.329F, -33.3044F, -12.7588F, 1.4111F, -0.122F, -0.0483F));

		PartDefinition Brain16 = FrontBrains3.addOrReplaceChild("Brain16", CubeListBuilder.create().texOffs(120, 112).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(8.9234F, -29.5315F, -13.0562F, 1.4699F, -0.3751F, -0.193F));

		PartDefinition Brain17 = FrontBrains3.addOrReplaceChild("Brain17", CubeListBuilder.create().texOffs(120, 112).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(5.1048F, -40.2714F, -12.0087F, 1.5231F, -0.0299F, 0.1016F));

		PartDefinition Brain18 = FrontBrains3.addOrReplaceChild("Brain18", CubeListBuilder.create().texOffs(120, 112).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-4.7649F, -39.9808F, -11.7667F, 1.1843F, 0.173F, 0.0156F));

		PartDefinition Brain22 = FrontBrains3.addOrReplaceChild("Brain22", CubeListBuilder.create().texOffs(120, 112).addBox(-2.6667F, -5.0F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.8333F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.6667F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-15.1974F, -33.8588F, -4.564F, 1.3526F, 0.0F, -0.1309F));

		PartDefinition Brain23 = Brain22.addOrReplaceChild("Brain23", CubeListBuilder.create().texOffs(120, 112).addBox(-2.6667F, -5.0F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.8333F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.6667F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(8.0F, 5.0F, -8.0F, 1.3526F, 0.0F, -0.1309F));

		PartDefinition Brain24 = FrontBrains3.addOrReplaceChild("Brain24", CubeListBuilder.create().texOffs(120, 112).addBox(-2.6667F, -5.0F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(148, 112).addBox(0.8333F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
				.texOffs(148, 112).addBox(-3.6667F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(15.8026F, -28.8588F, -4.564F, 1.3526F, 0.0F, -0.1309F));

		PartDefinition Corpses = Segment.addOrReplaceChild("Corpses", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition CenterBody13 = Corpses.addOrReplaceChild("CenterBody13", CubeListBuilder.create(), PartPose.offset(-35.3273F, -31.25F, -8.7033F));

		PartDefinition Leg_r53 = CenterBody13.addOrReplaceChild("Leg_r53", CubeListBuilder.create().texOffs(732, 0).addBox(-1.5F, -4.75F, 0.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4423F, 0.867F, 2.4473F, 0.3488F, 0.0149F, -0.041F));

		PartDefinition Leg_r54 = CenterBody13.addOrReplaceChild("Leg_r54", CubeListBuilder.create().texOffs(732, 0).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5286F, -3.3013F, -1.75F, -0.218F, -0.0094F, -0.0426F));

		PartDefinition Arm_r83 = CenterBody13.addOrReplaceChild("Arm_r83", CubeListBuilder.create().texOffs(732, 0).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2286F, -14.7844F, 3.5737F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r37 = CenterBody13.addOrReplaceChild("Head_r37", CubeListBuilder.create().texOffs(732, 0).addBox(-4.0F, -2.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9319F, -17.8684F, -2.7962F, 0.2921F, 0.0905F, 0.2751F));

		PartDefinition TorsoTop_r44 = CenterBody13.addOrReplaceChild("TorsoTop_r44", CubeListBuilder.create().texOffs(732, 0).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r51 = CenterBody13.addOrReplaceChild("TorsoBase_r51", CubeListBuilder.create().texOffs(732, 0).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		PartDefinition CenterBody14 = Corpses.addOrReplaceChild("CenterBody14", CubeListBuilder.create(), PartPose.offsetAndRotation(-33.3273F, -67.25F, -5.7033F, 0.0F, 0.0F, -0.6109F));

		PartDefinition Arm_r84 = CenterBody14.addOrReplaceChild("Arm_r84", CubeListBuilder.create().texOffs(732, 0).addBox(-0.3011F, -1.6115F, -0.7522F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8291F, -2.1266F, -2.0948F, 0.1321F, -0.6937F, -0.6672F));

		PartDefinition Arm_r85 = CenterBody14.addOrReplaceChild("Arm_r85", CubeListBuilder.create().texOffs(732, 0).addBox(-2.0166F, -1.7605F, -0.99F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.33F, 0.0543F, -8.3035F, -0.705F, -0.9349F, -0.0071F));

		PartDefinition TorsoBottom_r26 = CenterBody14.addOrReplaceChild("TorsoBottom_r26", CubeListBuilder.create().texOffs(732, 0).addBox(0.6473F, -0.2111F, -1.0111F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.885F, 4.8781F, -1.2293F, 0.4207F, -1.4447F, -1.2856F));

		PartDefinition TorsoBottom_r27 = CenterBody14.addOrReplaceChild("TorsoBottom_r27", CubeListBuilder.create().texOffs(732, 0).addBox(-3.5F, -1.0F, -3.5F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5228F, 2.6983F, 0.7538F, -0.7071F, -0.6554F, -0.1855F));

		PartDefinition TorsoTop_r45 = CenterBody14.addOrReplaceChild("TorsoTop_r45", CubeListBuilder.create().texOffs(732, 0).addBox(-4.0F, -2.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4556F, 0.0F, -3.7013F, -0.358F, -0.6554F, -0.1855F));

		PartDefinition CenterBody15 = Corpses.addOrReplaceChild("CenterBody15", CubeListBuilder.create(), PartPose.offsetAndRotation(-32.8329F, -54.5898F, -19.0169F, 0.1797F, -0.1699F, 0.1304F));

		PartDefinition Leg_r55 = CenterBody15.addOrReplaceChild("Leg_r55", CubeListBuilder.create().texOffs(732, 0).addBox(-1.3621F, -0.8419F, -1.5864F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4032F, 4.788F, 2.3728F, -0.0397F, -0.0241F, -0.177F));

		PartDefinition Leg_r56 = CenterBody15.addOrReplaceChild("Leg_r56", CubeListBuilder.create().texOffs(732, 0).addBox(-1.2758F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.773F, 5.0385F, -2.4364F, -0.2132F, -0.0469F, -0.2132F));

		PartDefinition Arm_r86 = CenterBody15.addOrReplaceChild("Arm_r86", CubeListBuilder.create().texOffs(732, 0).addBox(-0.836F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2343F, -6.4446F, 2.8873F, 2.007F, 0.9774F, 0.5593F));

		PartDefinition TorsoTop_r46 = CenterBody15.addOrReplaceChild("TorsoTop_r46", CubeListBuilder.create().texOffs(732, 0).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0056F, -0.6602F, -0.6864F, 0.2921F, -0.0905F, 0.2921F));

		PartDefinition TorsoBase_r52 = CenterBody15.addOrReplaceChild("TorsoBase_r52", CubeListBuilder.create().texOffs(732, 0).addBox(-1.75F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4944F, 3.3398F, -0.1864F, 0.0411F, -0.3027F, 0.2555F));

		PartDefinition CenterBody16 = Corpses.addOrReplaceChild("CenterBody16", CubeListBuilder.create(), PartPose.offsetAndRotation(-26.0773F, -21.4207F, -0.3457F, 0.0142F, 0.8514F, -0.768F));

		PartDefinition TorsoBase_r53 = CenterBody16.addOrReplaceChild("TorsoBase_r53", CubeListBuilder.create().texOffs(732, 0).addBox(-3.0F, -0.5F, -3.25F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8042F, 2.1988F, 3.3066F, -0.7795F, 0.461F, 0.0476F));

		PartDefinition Arm_r87 = CenterBody16.addOrReplaceChild("Arm_r87", CubeListBuilder.create().texOffs(732, 0).addBox(-1.919F, -2.3302F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.457F, -0.9938F, -2.204F, -1.0611F, -0.2558F, 0.192F));

		PartDefinition Arm_r88 = CenterBody16.addOrReplaceChild("Arm_r88", CubeListBuilder.create().texOffs(732, 0).addBox(0.0019F, -1.0747F, -1.1122F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2454F, -2.6507F, -4.0053F, -0.3089F, 0.9815F, -0.0943F));

		PartDefinition TorsoTop_r47 = CenterBody16.addOrReplaceChild("TorsoTop_r47", CubeListBuilder.create().texOffs(732, 0).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition Head_r38 = CenterBody16.addOrReplaceChild("Head_r38", CubeListBuilder.create().texOffs(732, 0).addBox(-3.5F, -4.75F, -3.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1049F, -3.9697F, -7.46F, -1.2101F, -0.0972F, -0.2852F));

		PartDefinition CenterBody17 = Corpses.addOrReplaceChild("CenterBody17", CubeListBuilder.create(), PartPose.offsetAndRotation(-33.0773F, -31.5793F, -11.3457F, -0.4995F, 1.4977F, -1.2895F));

		PartDefinition TorsoBase_r54 = CenterBody17.addOrReplaceChild("TorsoBase_r54", CubeListBuilder.create().texOffs(732, 0).addBox(-3.0F, -2.5F, -3.25F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8042F, -2.1988F, 3.3066F, 0.7795F, 0.461F, -0.0476F));

		PartDefinition Arm_r89 = CenterBody17.addOrReplaceChild("Arm_r89", CubeListBuilder.create().texOffs(732, 0).addBox(-1.919F, -0.6698F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.4569F, 0.9938F, -2.204F, 1.0611F, -0.2558F, -0.192F));

		PartDefinition Arm_r90 = CenterBody17.addOrReplaceChild("Arm_r90", CubeListBuilder.create().texOffs(732, 0).addBox(0.0019F, -1.9253F, -1.1122F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2454F, 2.6507F, -4.0053F, 0.3089F, 0.9815F, 0.0943F));

		PartDefinition TorsoBottom_r28 = CenterBody17.addOrReplaceChild("TorsoBottom_r28", CubeListBuilder.create().texOffs(732, 0).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r39 = CenterBody17.addOrReplaceChild("Head_r39", CubeListBuilder.create().texOffs(732, 0).addBox(-3.5F, -3.25F, -3.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1049F, 3.9697F, -7.4599F, 1.2101F, -0.0972F, 0.2852F));

		PartDefinition CenterBody18 = Corpses.addOrReplaceChild("CenterBody18", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.8273F, -37.75F, 0.2967F, 1.1031F, 0.7566F, -0.2023F));

		PartDefinition Arm_r91 = CenterBody18.addOrReplaceChild("Arm_r91", CubeListBuilder.create().texOffs(732, 0).addBox(-2.6989F, -1.3885F, -0.7522F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8291F, 2.1266F, -2.0948F, -0.1321F, 0.6937F, -0.6672F));

		PartDefinition Arm_r92 = CenterBody18.addOrReplaceChild("Arm_r92", CubeListBuilder.create().texOffs(732, 0).addBox(-0.9834F, -1.2395F, -0.99F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.33F, -0.0543F, -8.3035F, -2.845F, -0.717F, 2.6241F));

		PartDefinition TorsoTop_r48 = CenterBody18.addOrReplaceChild("TorsoTop_r48", CubeListBuilder.create().texOffs(732, 0).addBox(-3.6473F, -2.7889F, -1.0111F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.885F, -4.8781F, -1.2293F, -0.4207F, 1.4447F, -1.2856F));

		PartDefinition TorsoTop_r49 = CenterBody18.addOrReplaceChild("TorsoTop_r49", CubeListBuilder.create().texOffs(732, 0).addBox(-3.5F, -2.0F, -3.5F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5228F, -2.6983F, 0.7538F, 0.7071F, 0.6554F, -0.1855F));

		PartDefinition TorsoBottom_r29 = CenterBody18.addOrReplaceChild("TorsoBottom_r29", CubeListBuilder.create().texOffs(732, 0).addBox(-4.0F, -2.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4556F, 0.0F, -3.7013F, 0.358F, 0.6554F, -0.1855F));

		PartDefinition CenterBody19 = Corpses.addOrReplaceChild("CenterBody19", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.8329F, -54.5898F, -0.0169F, 0.1797F, -0.1699F, 0.1304F));

		PartDefinition Leg_r57 = CenterBody19.addOrReplaceChild("Leg_r57", CubeListBuilder.create().texOffs(732, 0).addBox(-1.3621F, -0.8419F, -1.5864F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4032F, 4.788F, 2.3728F, -0.0397F, -0.0241F, -0.177F));

		PartDefinition Leg_r58 = CenterBody19.addOrReplaceChild("Leg_r58", CubeListBuilder.create().texOffs(732, 0).addBox(-1.2758F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.773F, 5.0385F, -2.4364F, -0.2132F, -0.0469F, -0.2132F));

		PartDefinition Arm_r93 = CenterBody19.addOrReplaceChild("Arm_r93", CubeListBuilder.create().texOffs(732, 0).addBox(-0.836F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2343F, -6.4446F, 2.8873F, 2.007F, 0.9774F, 0.5593F));

		PartDefinition TorsoTop_r50 = CenterBody19.addOrReplaceChild("TorsoTop_r50", CubeListBuilder.create().texOffs(732, 0).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0056F, -0.6602F, -0.6864F, 0.2921F, -0.0905F, 0.2921F));

		PartDefinition TorsoBase_r55 = CenterBody19.addOrReplaceChild("TorsoBase_r55", CubeListBuilder.create().texOffs(732, 0).addBox(-1.75F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4944F, 3.3398F, -0.1864F, 0.0411F, -0.3027F, 0.2555F));

		PartDefinition CenterBody20 = Corpses.addOrReplaceChild("CenterBody20", CubeListBuilder.create(), PartPose.offsetAndRotation(-33.8273F, -58.75F, -10.7033F, 1.1031F, 0.7566F, -0.2023F));

		PartDefinition Arm_r94 = CenterBody20.addOrReplaceChild("Arm_r94", CubeListBuilder.create().texOffs(732, 0).addBox(-2.6989F, -1.3885F, -0.7522F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8291F, 2.1266F, -2.0948F, -0.1321F, 0.6937F, -0.6672F));

		PartDefinition Arm_r95 = CenterBody20.addOrReplaceChild("Arm_r95", CubeListBuilder.create().texOffs(732, 0).addBox(-0.9834F, -1.2395F, -0.99F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.33F, -0.0543F, -8.3035F, -2.845F, -0.717F, 2.6241F));

		PartDefinition TorsoTop_r51 = CenterBody20.addOrReplaceChild("TorsoTop_r51", CubeListBuilder.create().texOffs(732, 0).addBox(-3.6473F, -2.7889F, -1.0111F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.885F, -4.8781F, -1.2293F, -0.4207F, 1.4447F, -1.2856F));

		PartDefinition TorsoTop_r52 = CenterBody20.addOrReplaceChild("TorsoTop_r52", CubeListBuilder.create().texOffs(732, 0).addBox(-3.5F, -2.0F, -3.5F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5228F, -2.6983F, 0.7538F, 0.7071F, 0.6554F, -0.1855F));

		PartDefinition TorsoBottom_r30 = CenterBody20.addOrReplaceChild("TorsoBottom_r30", CubeListBuilder.create().texOffs(732, 0).addBox(-4.0F, -2.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4556F, 0.0F, -3.7013F, 0.358F, 0.6554F, -0.1855F));

		PartDefinition CenterBody21 = Corpses.addOrReplaceChild("CenterBody21", CubeListBuilder.create(), PartPose.offsetAndRotation(-33.8273F, -13.75F, -10.7033F, 1.1031F, 0.7566F, -0.2023F));

		PartDefinition Arm_r96 = CenterBody21.addOrReplaceChild("Arm_r96", CubeListBuilder.create().texOffs(732, 0).addBox(-2.6989F, -1.3885F, -0.7522F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8291F, 2.1266F, -2.0948F, -0.1321F, 0.6937F, -0.6672F));

		PartDefinition Arm_r97 = CenterBody21.addOrReplaceChild("Arm_r97", CubeListBuilder.create().texOffs(732, 0).addBox(-0.9834F, -1.2395F, -0.99F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.33F, -0.0543F, -8.3035F, -2.845F, -0.717F, 2.6241F));

		PartDefinition TorsoTop_r53 = CenterBody21.addOrReplaceChild("TorsoTop_r53", CubeListBuilder.create().texOffs(732, 0).addBox(-3.6473F, -2.7889F, -1.0111F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.885F, -4.8781F, -1.2293F, -0.4207F, 1.4447F, -1.2856F));

		PartDefinition TorsoTop_r54 = CenterBody21.addOrReplaceChild("TorsoTop_r54", CubeListBuilder.create().texOffs(732, 0).addBox(-3.5F, -2.0F, -3.5F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5228F, -2.6983F, 0.7538F, 0.7071F, 0.6554F, -0.1855F));

		PartDefinition TorsoBottom_r31 = CenterBody21.addOrReplaceChild("TorsoBottom_r31", CubeListBuilder.create().texOffs(732, 0).addBox(-4.0F, -2.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4556F, 0.0F, -3.7013F, 0.358F, 0.6554F, -0.1855F));

		PartDefinition CenterBody22 = Corpses.addOrReplaceChild("CenterBody22", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.8329F, -8.5898F, -0.0169F, 0.2097F, 0.1656F, -0.2005F));

		PartDefinition Leg_r59 = CenterBody22.addOrReplaceChild("Leg_r59", CubeListBuilder.create().texOffs(732, 0).addBox(-1.3621F, -0.8419F, -1.5864F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4032F, 4.788F, 2.3728F, -0.0397F, -0.0241F, -0.177F));

		PartDefinition Leg_r60 = CenterBody22.addOrReplaceChild("Leg_r60", CubeListBuilder.create().texOffs(732, 0).addBox(-1.2758F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.773F, 5.0385F, -2.4364F, -0.2132F, -0.0469F, -0.2132F));

		PartDefinition Arm_r98 = CenterBody22.addOrReplaceChild("Arm_r98", CubeListBuilder.create().texOffs(732, 0).addBox(-0.836F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2343F, -6.4446F, 2.8873F, 2.007F, 0.9774F, 0.5593F));

		PartDefinition TorsoTop_r55 = CenterBody22.addOrReplaceChild("TorsoTop_r55", CubeListBuilder.create().texOffs(732, 0).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0056F, -0.6602F, -0.6864F, 0.2921F, -0.0905F, 0.2921F));

		PartDefinition TorsoBase_r56 = CenterBody22.addOrReplaceChild("TorsoBase_r56", CubeListBuilder.create().texOffs(732, 0).addBox(-1.75F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4944F, 3.3398F, -0.1864F, 0.0411F, -0.3027F, 0.2555F));

		PartDefinition Corpses2 = Segment.addOrReplaceChild("Corpses2", CubeListBuilder.create(), PartPose.offset(2.0F, 0.0F, 0.0F));

		PartDefinition CenterBody23 = Corpses2.addOrReplaceChild("CenterBody23", CubeListBuilder.create(), PartPose.offset(35.3273F, -31.25F, -8.7033F));

		PartDefinition Leg_r61 = CenterBody23.addOrReplaceChild("Leg_r61", CubeListBuilder.create().texOffs(731, 17).addBox(-1.5F, -4.75F, 0.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4423F, 0.867F, 2.4473F, 0.3488F, -0.0149F, 0.041F));

		PartDefinition Leg_r62 = CenterBody23.addOrReplaceChild("Leg_r62", CubeListBuilder.create().texOffs(731, 17).addBox(-1.2758F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5286F, -3.3013F, -1.75F, -0.218F, 0.0094F, 0.0426F));

		PartDefinition Arm_r99 = CenterBody23.addOrReplaceChild("Arm_r99", CubeListBuilder.create().texOffs(731, 17).addBox(-0.836F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2286F, -14.7844F, 3.5737F, 0.7665F, 0.1875F, 0.2367F));

		PartDefinition Head_r40 = CenterBody23.addOrReplaceChild("Head_r40", CubeListBuilder.create().texOffs(731, 17).addBox(-4.0F, -2.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9319F, -17.8684F, -2.7962F, 0.2921F, -0.0905F, -0.2751F));

		PartDefinition TorsoTop_r56 = CenterBody23.addOrReplaceChild("TorsoTop_r56", CubeListBuilder.create().texOffs(731, 17).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, 0.2921F, -0.0905F, 0.2921F));

		PartDefinition TorsoBase_r57 = CenterBody23.addOrReplaceChild("TorsoBase_r57", CubeListBuilder.create().texOffs(731, 17).addBox(-2.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -5.0F, 0.5F, 0.0F, 0.0F, 0.3927F));

		PartDefinition CenterBody24 = Corpses2.addOrReplaceChild("CenterBody24", CubeListBuilder.create(), PartPose.offsetAndRotation(33.3273F, -67.25F, -5.7033F, 0.0F, 0.0F, 0.6109F));

		PartDefinition Arm_r100 = CenterBody24.addOrReplaceChild("Arm_r100", CubeListBuilder.create().texOffs(731, 17).addBox(-2.6989F, -1.6115F, -0.7522F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8291F, -2.1266F, -2.0948F, 0.1321F, 0.6937F, 0.6672F));

		PartDefinition Arm_r101 = CenterBody24.addOrReplaceChild("Arm_r101", CubeListBuilder.create().texOffs(731, 17).addBox(-0.9834F, -1.7605F, -0.99F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.33F, 0.0543F, -8.3035F, -0.705F, 0.9349F, 0.0071F));

		PartDefinition TorsoBottom_r32 = CenterBody24.addOrReplaceChild("TorsoBottom_r32", CubeListBuilder.create().texOffs(731, 17).addBox(-3.6473F, -0.2111F, -1.0111F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.885F, 4.8781F, -1.2293F, 0.4207F, 1.4447F, 1.2856F));

		PartDefinition TorsoBottom_r33 = CenterBody24.addOrReplaceChild("TorsoBottom_r33", CubeListBuilder.create().texOffs(731, 17).addBox(-3.5F, -1.0F, -3.5F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5228F, 2.6983F, 0.7538F, -0.7071F, 0.6554F, 0.1855F));

		PartDefinition TorsoTop_r57 = CenterBody24.addOrReplaceChild("TorsoTop_r57", CubeListBuilder.create().texOffs(731, 17).addBox(-4.0F, -2.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4556F, 0.0F, -3.7013F, -0.358F, 0.6554F, 0.1855F));

		PartDefinition CenterBody25 = Corpses2.addOrReplaceChild("CenterBody25", CubeListBuilder.create(), PartPose.offsetAndRotation(32.8329F, -54.5898F, -19.0169F, 0.1797F, 0.1699F, -0.1304F));

		PartDefinition Leg_r63 = CenterBody25.addOrReplaceChild("Leg_r63", CubeListBuilder.create().texOffs(731, 17).addBox(-1.6379F, -0.8419F, -1.5864F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4032F, 4.788F, 2.3728F, -0.0397F, 0.0241F, 0.177F));

		PartDefinition Leg_r64 = CenterBody25.addOrReplaceChild("Leg_r64", CubeListBuilder.create().texOffs(731, 17).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.773F, 5.0385F, -2.4364F, -0.2132F, 0.0469F, 0.2132F));

		PartDefinition Arm_r102 = CenterBody25.addOrReplaceChild("Arm_r102", CubeListBuilder.create().texOffs(731, 17).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2343F, -6.4446F, 2.8873F, 2.007F, -0.9774F, -0.5593F));

		PartDefinition TorsoTop_r58 = CenterBody25.addOrReplaceChild("TorsoTop_r58", CubeListBuilder.create().texOffs(731, 17).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0056F, -0.6602F, -0.6864F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r58 = CenterBody25.addOrReplaceChild("TorsoBase_r58", CubeListBuilder.create().texOffs(731, 17).addBox(-1.25F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4944F, 3.3398F, -0.1864F, 0.0411F, 0.3027F, -0.2555F));

		PartDefinition CenterBody26 = Corpses2.addOrReplaceChild("CenterBody26", CubeListBuilder.create(), PartPose.offsetAndRotation(26.0773F, -21.4207F, -0.3457F, 0.0142F, -0.8514F, 0.768F));

		PartDefinition TorsoBase_r59 = CenterBody26.addOrReplaceChild("TorsoBase_r59", CubeListBuilder.create().texOffs(731, 17).addBox(-4.0F, -0.5F, -3.25F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8042F, 2.1988F, 3.3066F, -0.7795F, -0.461F, -0.0476F));

		PartDefinition Arm_r103 = CenterBody26.addOrReplaceChild("Arm_r103", CubeListBuilder.create().texOffs(731, 17).addBox(-1.081F, -2.3302F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.457F, -0.9938F, -2.204F, -1.0611F, 0.2558F, -0.192F));

		PartDefinition Arm_r104 = CenterBody26.addOrReplaceChild("Arm_r104", CubeListBuilder.create().texOffs(731, 17).addBox(-3.0019F, -1.0747F, -1.1122F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2454F, -2.6507F, -4.0053F, -0.3089F, -0.9815F, 0.0943F));

		PartDefinition TorsoTop_r59 = CenterBody26.addOrReplaceChild("TorsoTop_r59", CubeListBuilder.create().texOffs(731, 17).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, -0.4996F, -0.27F, 0.1446F));

		PartDefinition Head_r41 = CenterBody26.addOrReplaceChild("Head_r41", CubeListBuilder.create().texOffs(731, 17).addBox(-4.5F, -4.75F, -3.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, -7.46F, -1.2101F, 0.0972F, 0.2852F));

		PartDefinition CenterBody27 = Corpses2.addOrReplaceChild("CenterBody27", CubeListBuilder.create(), PartPose.offsetAndRotation(33.0773F, -31.5793F, -11.3457F, -0.4995F, -1.4977F, 1.2895F));

		PartDefinition TorsoBase_r60 = CenterBody27.addOrReplaceChild("TorsoBase_r60", CubeListBuilder.create().texOffs(731, 17).addBox(-4.0F, -2.5F, -3.25F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8042F, -2.1988F, 3.3066F, 0.7795F, -0.461F, 0.0476F));

		PartDefinition Arm_r105 = CenterBody27.addOrReplaceChild("Arm_r105", CubeListBuilder.create().texOffs(731, 17).addBox(-1.081F, -0.6698F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, 0.9938F, -2.204F, 1.0611F, 0.2558F, 0.192F));

		PartDefinition Arm_r106 = CenterBody27.addOrReplaceChild("Arm_r106", CubeListBuilder.create().texOffs(731, 17).addBox(-3.0019F, -1.9253F, -1.1122F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2454F, 2.6507F, -4.0053F, 0.3089F, -0.9815F, -0.0943F));

		PartDefinition TorsoBottom_r34 = CenterBody27.addOrReplaceChild("TorsoBottom_r34", CubeListBuilder.create().texOffs(731, 17).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.4996F, -0.27F, -0.1446F));

		PartDefinition Head_r42 = CenterBody27.addOrReplaceChild("Head_r42", CubeListBuilder.create().texOffs(731, 17).addBox(-4.5F, -3.25F, -3.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, 3.9697F, -7.4599F, 1.2101F, 0.0972F, -0.2852F));

		PartDefinition CenterBody28 = Corpses2.addOrReplaceChild("CenterBody28", CubeListBuilder.create(), PartPose.offsetAndRotation(30.8273F, -37.75F, 0.2967F, 1.1031F, -0.7566F, 0.2023F));

		PartDefinition Arm_r107 = CenterBody28.addOrReplaceChild("Arm_r107", CubeListBuilder.create().texOffs(731, 17).addBox(-0.3011F, -1.3885F, -0.7522F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8291F, 2.1266F, -2.0948F, -0.1321F, -0.6937F, 0.6672F));

		PartDefinition Arm_r108 = CenterBody28.addOrReplaceChild("Arm_r108", CubeListBuilder.create().texOffs(731, 17).addBox(-2.0166F, -1.2395F, -0.99F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.33F, -0.0543F, -8.3035F, -2.845F, 0.717F, -2.6241F));

		PartDefinition TorsoTop_r60 = CenterBody28.addOrReplaceChild("TorsoTop_r60", CubeListBuilder.create().texOffs(731, 17).addBox(0.6473F, -2.7889F, -1.0111F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.885F, -4.8781F, -1.2293F, -0.4207F, -1.4447F, 1.2856F));

		PartDefinition TorsoTop_r61 = CenterBody28.addOrReplaceChild("TorsoTop_r61", CubeListBuilder.create().texOffs(731, 17).addBox(-3.5F, -2.0F, -3.5F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5228F, -2.6983F, 0.7538F, 0.7071F, -0.6554F, 0.1855F));

		PartDefinition TorsoBottom_r35 = CenterBody28.addOrReplaceChild("TorsoBottom_r35", CubeListBuilder.create().texOffs(731, 17).addBox(-4.0F, -2.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4556F, 0.0F, -3.7013F, 0.358F, -0.6554F, 0.1855F));

		PartDefinition CenterBody29 = Corpses2.addOrReplaceChild("CenterBody29", CubeListBuilder.create(), PartPose.offsetAndRotation(34.8329F, -54.5898F, -0.0169F, 0.1797F, 0.1699F, -0.1304F));

		PartDefinition Leg_r65 = CenterBody29.addOrReplaceChild("Leg_r65", CubeListBuilder.create().texOffs(731, 17).addBox(-1.6379F, -0.8419F, -1.5864F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4032F, 4.788F, 2.3728F, -0.0397F, 0.0241F, 0.177F));

		PartDefinition Leg_r66 = CenterBody29.addOrReplaceChild("Leg_r66", CubeListBuilder.create().texOffs(731, 17).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.773F, 5.0385F, -2.4364F, -0.2132F, 0.0469F, 0.2132F));

		PartDefinition Arm_r109 = CenterBody29.addOrReplaceChild("Arm_r109", CubeListBuilder.create().texOffs(731, 17).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2343F, -6.4446F, 2.8873F, 2.007F, -0.9774F, -0.5593F));

		PartDefinition TorsoTop_r62 = CenterBody29.addOrReplaceChild("TorsoTop_r62", CubeListBuilder.create().texOffs(731, 17).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0056F, -0.6602F, -0.6864F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r61 = CenterBody29.addOrReplaceChild("TorsoBase_r61", CubeListBuilder.create().texOffs(731, 17).addBox(-1.25F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4944F, 3.3398F, -0.1864F, 0.0411F, 0.3027F, -0.2555F));

		PartDefinition CenterBody30 = Corpses2.addOrReplaceChild("CenterBody30", CubeListBuilder.create(), PartPose.offsetAndRotation(33.8273F, -58.75F, -10.7033F, 1.1031F, -0.7566F, 0.2023F));

		PartDefinition Arm_r110 = CenterBody30.addOrReplaceChild("Arm_r110", CubeListBuilder.create().texOffs(731, 17).addBox(-0.3011F, -1.3885F, -0.7522F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8291F, 2.1266F, -2.0948F, -0.1321F, -0.6937F, 0.6672F));

		PartDefinition Arm_r111 = CenterBody30.addOrReplaceChild("Arm_r111", CubeListBuilder.create().texOffs(731, 17).addBox(-2.0166F, -1.2395F, -0.99F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.33F, -0.0543F, -8.3035F, -2.845F, 0.717F, -2.6241F));

		PartDefinition TorsoTop_r63 = CenterBody30.addOrReplaceChild("TorsoTop_r63", CubeListBuilder.create().texOffs(731, 17).addBox(0.6473F, -2.7889F, -1.0111F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.885F, -4.8781F, -1.2293F, -0.4207F, -1.4447F, 1.2856F));

		PartDefinition TorsoTop_r64 = CenterBody30.addOrReplaceChild("TorsoTop_r64", CubeListBuilder.create().texOffs(731, 17).addBox(-3.5F, -2.0F, -3.5F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5228F, -2.6983F, 0.7538F, 0.7071F, -0.6554F, 0.1855F));

		PartDefinition TorsoBottom_r36 = CenterBody30.addOrReplaceChild("TorsoBottom_r36", CubeListBuilder.create().texOffs(731, 17).addBox(-4.0F, -2.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4556F, 0.0F, -3.7013F, 0.358F, -0.6554F, 0.1855F));

		PartDefinition CenterBody31 = Corpses2.addOrReplaceChild("CenterBody31", CubeListBuilder.create(), PartPose.offsetAndRotation(33.8273F, -13.75F, -10.7033F, 1.1031F, -0.7566F, 0.2023F));

		PartDefinition Arm_r112 = CenterBody31.addOrReplaceChild("Arm_r112", CubeListBuilder.create().texOffs(731, 17).addBox(-0.3011F, -1.3885F, -0.7522F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8291F, 2.1266F, -2.0948F, -0.1321F, -0.6937F, 0.6672F));

		PartDefinition Arm_r113 = CenterBody31.addOrReplaceChild("Arm_r113", CubeListBuilder.create().texOffs(731, 17).addBox(-2.0166F, -1.2395F, -0.99F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.33F, -0.0543F, -8.3035F, -2.845F, 0.717F, -2.6241F));

		PartDefinition TorsoTop_r65 = CenterBody31.addOrReplaceChild("TorsoTop_r65", CubeListBuilder.create().texOffs(731, 17).addBox(0.6473F, -2.7889F, -1.0111F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.885F, -4.8781F, -1.2293F, -0.4207F, -1.4447F, 1.2856F));

		PartDefinition TorsoTop_r66 = CenterBody31.addOrReplaceChild("TorsoTop_r66", CubeListBuilder.create().texOffs(731, 17).addBox(-3.5F, -2.0F, -3.5F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5228F, -2.6983F, 0.7538F, 0.7071F, -0.6554F, 0.1855F));

		PartDefinition TorsoBottom_r37 = CenterBody31.addOrReplaceChild("TorsoBottom_r37", CubeListBuilder.create().texOffs(731, 17).addBox(-4.0F, -2.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4556F, 0.0F, -3.7013F, 0.358F, -0.6554F, 0.1855F));

		PartDefinition CenterBody32 = Corpses2.addOrReplaceChild("CenterBody32", CubeListBuilder.create(), PartPose.offsetAndRotation(31.8329F, -8.5898F, -0.0169F, 0.2097F, -0.1656F, 0.2005F));

		PartDefinition Leg_r67 = CenterBody32.addOrReplaceChild("Leg_r67", CubeListBuilder.create().texOffs(731, 17).addBox(-1.6379F, -0.8419F, -1.5864F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4032F, 4.788F, 2.3728F, -0.0397F, 0.0241F, 0.177F));

		PartDefinition Leg_r68 = CenterBody32.addOrReplaceChild("Leg_r68", CubeListBuilder.create().texOffs(731, 17).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.773F, 5.0385F, -2.4364F, -0.2132F, 0.0469F, 0.2132F));

		PartDefinition Arm_r114 = CenterBody32.addOrReplaceChild("Arm_r114", CubeListBuilder.create().texOffs(731, 17).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2343F, -6.4446F, 2.8873F, 2.007F, -0.9774F, -0.5593F));

		PartDefinition TorsoTop_r67 = CenterBody32.addOrReplaceChild("TorsoTop_r67", CubeListBuilder.create().texOffs(731, 17).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0056F, -0.6602F, -0.6864F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r62 = CenterBody32.addOrReplaceChild("TorsoBase_r62", CubeListBuilder.create().texOffs(731, 17).addBox(-1.25F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4944F, 3.3398F, -0.1864F, 0.0411F, 0.3027F, -0.2555F));

		return LayerDefinition.create(meshdefinition, 1024, 1024);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		Segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}