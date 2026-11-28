package com.Harbinger.Spore.Client.Models;

import com.Harbinger.Spore.Sentities.Organoids.Proto;
import com.Harbinger.Spore.Spore;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;


public class DormantHivemind<T extends Proto> extends EntityModel<T> implements TentacledModel{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(Spore.MODID, "dormanthivemind"), "main");
	private final ModelPart DormantHivemind;
	private final ModelPart Base;
	private final ModelPart BaseTumors;
	private final ModelPart BaseTumorClump1;
	private final ModelPart BaseTumorClump2;
	private final ModelPart BaseTumorClump3;
	private final ModelPart BaseTumorClump4;
	private final ModelPart BaseTumorClump5;
	private final ModelPart BaseTumorClump6;
	private final ModelPart BaseTumorClump7;
	private final ModelPart BaseTumorClump8;
	private final ModelPart BaseTumorClump9;
	private final ModelPart BaseTumorClump10;
	private final ModelPart BaseTumorClump11;
	private final ModelPart BaseTumorClump12;
	private final ModelPart BaseCorpses;
	private final ModelPart RightBaseCorpses;
	private final ModelPart BaseBody1;
	private final ModelPart BaseBody2;
	private final ModelPart BaseBody3;
	private final ModelPart BaseBody4;
	private final ModelPart BaseBody5;
	private final ModelPart BaseBody6;
	private final ModelPart BaseBody7;
	private final ModelPart BaseBody8;
	private final ModelPart BaseBody9;
	private final ModelPart MiddleBaseCorpses;
	private final ModelPart BaseBody19;
	private final ModelPart BaseBody20;
	private final ModelPart BaseBody21;
	private final ModelPart BaseBody22;
	private final ModelPart BaseBody23;
	private final ModelPart BaseBody24;
	private final ModelPart BaseBody25;
	private final ModelPart BaseBody26;
	private final ModelPart BaseBody27;
	private final ModelPart LeftBaseCorpses;
	private final ModelPart BaseBody10;
	private final ModelPart BaseBody11;
	private final ModelPart BaseBody12;
	private final ModelPart BaseBody13;
	private final ModelPart BaseBody14;
	private final ModelPart BaseBody15;
	private final ModelPart BaseBody16;
	private final ModelPart BaseBody17;
	private final ModelPart BaseBody18;
	private final ModelPart MainBody;
	private final ModelPart BiomassClusters1;
	private final ModelPart BiomassCluster1;
	private final ModelPart BiomassCluster2;
	private final ModelPart BiomassCluster3;
	private final ModelPart BiomassCluster4;
	private final ModelPart BiomassCluster5;
	private final ModelPart BiomassCluster6;
	private final ModelPart BiomassCluster7;
	private final ModelPart BiomassCluster8;
	private final ModelPart BrainClusters1;
	private final ModelPart Brains;
	private final ModelPart FrontBrains;
	private final ModelPart Brain11;
	private final ModelPart FrontBrains2;
	private final ModelPart Brain6;
	private final ModelPart Brain8;
	private final ModelPart Brain9;
	private final ModelPart Brain10;
	private final ModelPart Brain12;
	private final ModelPart Brains2;
	private final ModelPart FrontBrains3;
	private final ModelPart Brain13;
	private final ModelPart Brain16;
	private final ModelPart Brain17;
	private final ModelPart Brain22;
	private final ModelPart FrontBrains4;
	private final ModelPart Brain29;
	private final ModelPart Brain30;
	private final ModelPart Brain32;
	private final ModelPart Brain33;
	private final ModelPart Brain34;
	private final ModelPart Brain35;
	private final ModelPart Brains3;
	private final ModelPart FrontBrains5;
	private final ModelPart Brain37;
	private final ModelPart Brain39;
	private final ModelPart Brain43;
	private final ModelPart FrontBrains6;
	private final ModelPart Brain49;
	private final ModelPart Brain51;
	private final ModelPart Brain52;
	private final ModelPart Brain53;
	private final ModelPart Brains4;
	private final ModelPart FrontBrains7;
	private final ModelPart Brain58;
	private final ModelPart Brain59;
	private final ModelPart Brain61;
	private final ModelPart FrontBrains8;
	private final ModelPart Brain65;
	private final ModelPart Brain68;
	private final ModelPart Brain69;
	private final ModelPart Brain70;
	private final ModelPart BodyCorpse1;
	private final ModelPart BodyCorpse2;
	private final ModelPart WhiteTendrilStart4;
	private final ModelPart WhiteTendril11;
	private final ModelPart WhiteTendril12;
	private final ModelPart WhiteTendril13;
	private final ModelPart WhiteTendrilStart5;
	private final ModelPart WhiteTendril14;
	private final ModelPart WhiteTendril15;
	private final ModelPart WhiteTendril16;
	private final ModelPart VigilEye1;
	private final ModelPart Pupil1;
	private final ModelPart MainBody2;
	private final ModelPart BiomassClusters2;
	private final ModelPart BiomassCluster9;
	private final ModelPart BiomassCluster10;
	private final ModelPart BiomassCluster11;
	private final ModelPart BrainClusters2;
	private final ModelPart Brains5;
	private final ModelPart FrontBrains9;
	private final ModelPart Brain3;
	private final ModelPart Brain4;
	private final ModelPart FrontBrains10;
	private final ModelPart Brain7;
	private final ModelPart Brains6;
	private final ModelPart FrontBrains11;
	private final ModelPart Brain21;
	private final ModelPart Brain23;
	private final ModelPart Brain24;
	private final ModelPart Brain25;
	private final ModelPart FrontBrains12;
	private final ModelPart Brain28;
	private final ModelPart Brain31;
	private final ModelPart Brain36;
	private final ModelPart Brain38;
	private final ModelPart Brain41;
	private final ModelPart Brains7;
	private final ModelPart FrontBrains13;
	private final ModelPart Brain44;
	private final ModelPart FrontBrains14;
	private final ModelPart Brain54;
	private final ModelPart Brain56;
	private final ModelPart Brain62;
	private final ModelPart Brains8;
	private final ModelPart FrontBrains15;
	private final ModelPart Brain75;
	private final ModelPart FrontBrains16;
	private final ModelPart Brain79;
	private final ModelPart Brain80;
	private final ModelPart BodyCorpse3;
	private final ModelPart BodyCorpse4;
	private final ModelPart WhiteTendrilStart6;
	private final ModelPart WhiteTendril17;
	private final ModelPart WhiteTendril18;
	private final ModelPart WhiteTendril19;
	private final ModelPart WhiteTendrilStart;
	private final ModelPart WhiteTendril2;
	private final ModelPart WhiteTendril3;
	private final ModelPart WhiteTendril4;
	private final ModelPart VigilEye2;
	private final ModelPart Pupil2;
	private final ModelPart MainBody3;
	private final ModelPart BiomassClusters3;
	private final ModelPart BiomassCluster12;
	private final ModelPart BiomassCluster13;
	private final ModelPart BrainClusters3;
	private final ModelPart Brains9;
	private final ModelPart FrontBrains17;
	private final ModelPart FrontBrains18;
	private final ModelPart Brain19;
	private final ModelPart Brain26;
	private final ModelPart Brains10;
	private final ModelPart FrontBrains19;
	private final ModelPart Brain27;
	private final ModelPart Brain42;
	private final ModelPart Brain45;
	private final ModelPart FrontBrains20;
	private final ModelPart Brain64;
	private final ModelPart Brains11;
	private final ModelPart FrontBrains21;
	private final ModelPart Brain74;
	private final ModelPart FrontBrains22;
	private final ModelPart Brain76;
	private final ModelPart Brain78;
	private final ModelPart Brain81;
	private final ModelPart Brains12;
	private final ModelPart FrontBrains23;
	private final ModelPart Brain82;
	private final ModelPart FrontBrains24;
	private final ModelPart Brain84;
	private final ModelPart Brain85;
	private final ModelPart BodyCorpse5;
	private final ModelPart BodyCorpse6;
	private final ModelPart FungalBloom;
	private final ModelPart WhiteTendrilStart7;
	private final ModelPart WhiteTendril20;
	private final ModelPart WhiteTendril21;
	private final ModelPart WhiteTendril22;
	private final ModelPart BodyProtection;
	private final ModelPart JawHinge1;
	private final ModelPart Jaw1;
	private final ModelPart jawTumor;
	private final ModelPart Jaw11;
	private final ModelPart jawTumor2;
	private final ModelPart JawHinge2;
	private final ModelPart Jaw2;
	private final ModelPart jawTumor3;
	private final ModelPart Jaw3;
	private final ModelPart jawTumor4;
	private final ModelPart JawHinge3;
	private final ModelPart Jaw4;
	private final ModelPart jawTumor5;
	private final ModelPart Jaw5;
	private final ModelPart jawTumor6;
	private final ModelPart JawHinge4;
	private final ModelPart Jaw6;
	private final ModelPart jawTumor7;
	private final ModelPart Jaw7;
	private final ModelPart jawTumor8;
	private final ModelPart JawHinge5;
	private final ModelPart Jaw8;
	private final ModelPart jawTumor9;
	private final ModelPart Jaw9;
	private final ModelPart jawTumor10;
	private final ModelPart DisabledCoolingSystem;
	private final ModelPart RightHinge;
	private final ModelPart MiddleHinge;
	private final ModelPart UpperHinge;
	private final ModelPart LeftHinge;
	private final ModelPart LeftLowerMemebrane;
	private final ModelPart LeftMiddleHinge;
	private final ModelPart LeftMiddleMemebrane;
	private final ModelPart LeftTopHinge;
	private final ModelPart LeftTopMemebrane;

	public DormantHivemind() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.DormantHivemind = root.getChild("DormantHivemind");
		this.Base = this.DormantHivemind.getChild("Base");
		this.BaseTumors = this.Base.getChild("BaseTumors");
		this.BaseTumorClump1 = this.BaseTumors.getChild("BaseTumorClump1");
		this.BaseTumorClump2 = this.BaseTumors.getChild("BaseTumorClump2");
		this.BaseTumorClump3 = this.BaseTumors.getChild("BaseTumorClump3");
		this.BaseTumorClump4 = this.BaseTumors.getChild("BaseTumorClump4");
		this.BaseTumorClump5 = this.BaseTumors.getChild("BaseTumorClump5");
		this.BaseTumorClump6 = this.BaseTumors.getChild("BaseTumorClump6");
		this.BaseTumorClump7 = this.BaseTumors.getChild("BaseTumorClump7");
		this.BaseTumorClump8 = this.BaseTumors.getChild("BaseTumorClump8");
		this.BaseTumorClump9 = this.BaseTumors.getChild("BaseTumorClump9");
		this.BaseTumorClump10 = this.BaseTumors.getChild("BaseTumorClump10");
		this.BaseTumorClump11 = this.BaseTumors.getChild("BaseTumorClump11");
		this.BaseTumorClump12 = this.BaseTumors.getChild("BaseTumorClump12");
		this.BaseCorpses = this.Base.getChild("BaseCorpses");
		this.RightBaseCorpses = this.BaseCorpses.getChild("RightBaseCorpses");
		this.BaseBody1 = this.RightBaseCorpses.getChild("BaseBody1");
		this.BaseBody2 = this.RightBaseCorpses.getChild("BaseBody2");
		this.BaseBody3 = this.RightBaseCorpses.getChild("BaseBody3");
		this.BaseBody4 = this.RightBaseCorpses.getChild("BaseBody4");
		this.BaseBody5 = this.RightBaseCorpses.getChild("BaseBody5");
		this.BaseBody6 = this.RightBaseCorpses.getChild("BaseBody6");
		this.BaseBody7 = this.RightBaseCorpses.getChild("BaseBody7");
		this.BaseBody8 = this.RightBaseCorpses.getChild("BaseBody8");
		this.BaseBody9 = this.RightBaseCorpses.getChild("BaseBody9");
		this.MiddleBaseCorpses = this.BaseCorpses.getChild("MiddleBaseCorpses");
		this.BaseBody19 = this.MiddleBaseCorpses.getChild("BaseBody19");
		this.BaseBody20 = this.MiddleBaseCorpses.getChild("BaseBody20");
		this.BaseBody21 = this.MiddleBaseCorpses.getChild("BaseBody21");
		this.BaseBody22 = this.MiddleBaseCorpses.getChild("BaseBody22");
		this.BaseBody23 = this.MiddleBaseCorpses.getChild("BaseBody23");
		this.BaseBody24 = this.MiddleBaseCorpses.getChild("BaseBody24");
		this.BaseBody25 = this.MiddleBaseCorpses.getChild("BaseBody25");
		this.BaseBody26 = this.MiddleBaseCorpses.getChild("BaseBody26");
		this.BaseBody27 = this.MiddleBaseCorpses.getChild("BaseBody27");
		this.LeftBaseCorpses = this.BaseCorpses.getChild("LeftBaseCorpses");
		this.BaseBody10 = this.LeftBaseCorpses.getChild("BaseBody10");
		this.BaseBody11 = this.LeftBaseCorpses.getChild("BaseBody11");
		this.BaseBody12 = this.LeftBaseCorpses.getChild("BaseBody12");
		this.BaseBody13 = this.LeftBaseCorpses.getChild("BaseBody13");
		this.BaseBody14 = this.LeftBaseCorpses.getChild("BaseBody14");
		this.BaseBody15 = this.LeftBaseCorpses.getChild("BaseBody15");
		this.BaseBody16 = this.LeftBaseCorpses.getChild("BaseBody16");
		this.BaseBody17 = this.LeftBaseCorpses.getChild("BaseBody17");
		this.BaseBody18 = this.LeftBaseCorpses.getChild("BaseBody18");
		this.MainBody = this.DormantHivemind.getChild("MainBody");
		this.BiomassClusters1 = this.MainBody.getChild("BiomassClusters1");
		this.BiomassCluster1 = this.BiomassClusters1.getChild("BiomassCluster1");
		this.BiomassCluster2 = this.BiomassClusters1.getChild("BiomassCluster2");
		this.BiomassCluster3 = this.BiomassClusters1.getChild("BiomassCluster3");
		this.BiomassCluster4 = this.BiomassClusters1.getChild("BiomassCluster4");
		this.BiomassCluster5 = this.BiomassClusters1.getChild("BiomassCluster5");
		this.BiomassCluster6 = this.BiomassClusters1.getChild("BiomassCluster6");
		this.BiomassCluster7 = this.BiomassClusters1.getChild("BiomassCluster7");
		this.BiomassCluster8 = this.BiomassClusters1.getChild("BiomassCluster8");
		this.BrainClusters1 = this.MainBody.getChild("BrainClusters1");
		this.Brains = this.BrainClusters1.getChild("Brains");
		this.FrontBrains = this.Brains.getChild("FrontBrains");
		this.Brain11 = this.FrontBrains.getChild("Brain11");
		this.FrontBrains2 = this.Brains.getChild("FrontBrains2");
		this.Brain6 = this.FrontBrains2.getChild("Brain6");
		this.Brain8 = this.FrontBrains2.getChild("Brain8");
		this.Brain9 = this.FrontBrains2.getChild("Brain9");
		this.Brain10 = this.FrontBrains2.getChild("Brain10");
		this.Brain12 = this.FrontBrains2.getChild("Brain12");
		this.Brains2 = this.BrainClusters1.getChild("Brains2");
		this.FrontBrains3 = this.Brains2.getChild("FrontBrains3");
		this.Brain13 = this.FrontBrains3.getChild("Brain13");
		this.Brain16 = this.FrontBrains3.getChild("Brain16");
		this.Brain17 = this.FrontBrains3.getChild("Brain17");
		this.Brain22 = this.FrontBrains3.getChild("Brain22");
		this.FrontBrains4 = this.Brains2.getChild("FrontBrains4");
		this.Brain29 = this.FrontBrains4.getChild("Brain29");
		this.Brain30 = this.FrontBrains4.getChild("Brain30");
		this.Brain32 = this.FrontBrains4.getChild("Brain32");
		this.Brain33 = this.FrontBrains4.getChild("Brain33");
		this.Brain34 = this.FrontBrains4.getChild("Brain34");
		this.Brain35 = this.FrontBrains4.getChild("Brain35");
		this.Brains3 = this.BrainClusters1.getChild("Brains3");
		this.FrontBrains5 = this.Brains3.getChild("FrontBrains5");
		this.Brain37 = this.FrontBrains5.getChild("Brain37");
		this.Brain39 = this.FrontBrains5.getChild("Brain39");
		this.Brain43 = this.FrontBrains5.getChild("Brain43");
		this.FrontBrains6 = this.Brains3.getChild("FrontBrains6");
		this.Brain49 = this.FrontBrains6.getChild("Brain49");
		this.Brain51 = this.FrontBrains6.getChild("Brain51");
		this.Brain52 = this.FrontBrains6.getChild("Brain52");
		this.Brain53 = this.FrontBrains6.getChild("Brain53");
		this.Brains4 = this.BrainClusters1.getChild("Brains4");
		this.FrontBrains7 = this.Brains4.getChild("FrontBrains7");
		this.Brain58 = this.FrontBrains7.getChild("Brain58");
		this.Brain59 = this.FrontBrains7.getChild("Brain59");
		this.Brain61 = this.FrontBrains7.getChild("Brain61");
		this.FrontBrains8 = this.Brains4.getChild("FrontBrains8");
		this.Brain65 = this.FrontBrains8.getChild("Brain65");
		this.Brain68 = this.FrontBrains8.getChild("Brain68");
		this.Brain69 = this.FrontBrains8.getChild("Brain69");
		this.Brain70 = this.FrontBrains8.getChild("Brain70");
		this.BodyCorpse1 = this.MainBody.getChild("BodyCorpse1");
		this.BodyCorpse2 = this.MainBody.getChild("BodyCorpse2");
		this.WhiteTendrilStart4 = this.MainBody.getChild("WhiteTendrilStart4");
		this.WhiteTendril11 = this.WhiteTendrilStart4.getChild("WhiteTendril11");
		this.WhiteTendril12 = this.WhiteTendril11.getChild("WhiteTendril12");
		this.WhiteTendril13 = this.WhiteTendril12.getChild("WhiteTendril13");
		this.WhiteTendrilStart5 = this.MainBody.getChild("WhiteTendrilStart5");
		this.WhiteTendril14 = this.WhiteTendrilStart5.getChild("WhiteTendril14");
		this.WhiteTendril15 = this.WhiteTendril14.getChild("WhiteTendril15");
		this.WhiteTendril16 = this.WhiteTendril15.getChild("WhiteTendril16");
		this.VigilEye1 = this.MainBody.getChild("VigilEye1");
		this.Pupil1 = this.VigilEye1.getChild("Pupil1");
		this.MainBody2 = this.MainBody.getChild("MainBody2");
		this.BiomassClusters2 = this.MainBody2.getChild("BiomassClusters2");
		this.BiomassCluster9 = this.BiomassClusters2.getChild("BiomassCluster9");
		this.BiomassCluster10 = this.BiomassClusters2.getChild("BiomassCluster10");
		this.BiomassCluster11 = this.BiomassClusters2.getChild("BiomassCluster11");
		this.BrainClusters2 = this.MainBody2.getChild("BrainClusters2");
		this.Brains5 = this.BrainClusters2.getChild("Brains5");
		this.FrontBrains9 = this.Brains5.getChild("FrontBrains9");
		this.Brain3 = this.FrontBrains9.getChild("Brain3");
		this.Brain4 = this.FrontBrains9.getChild("Brain4");
		this.FrontBrains10 = this.Brains5.getChild("FrontBrains10");
		this.Brain7 = this.FrontBrains10.getChild("Brain7");
		this.Brains6 = this.BrainClusters2.getChild("Brains6");
		this.FrontBrains11 = this.Brains6.getChild("FrontBrains11");
		this.Brain21 = this.FrontBrains11.getChild("Brain21");
		this.Brain23 = this.FrontBrains11.getChild("Brain23");
		this.Brain24 = this.FrontBrains11.getChild("Brain24");
		this.Brain25 = this.FrontBrains11.getChild("Brain25");
		this.FrontBrains12 = this.Brains6.getChild("FrontBrains12");
		this.Brain28 = this.FrontBrains12.getChild("Brain28");
		this.Brain31 = this.FrontBrains12.getChild("Brain31");
		this.Brain36 = this.FrontBrains12.getChild("Brain36");
		this.Brain38 = this.FrontBrains12.getChild("Brain38");
		this.Brain41 = this.FrontBrains12.getChild("Brain41");
		this.Brains7 = this.BrainClusters2.getChild("Brains7");
		this.FrontBrains13 = this.Brains7.getChild("FrontBrains13");
		this.Brain44 = this.FrontBrains13.getChild("Brain44");
		this.FrontBrains14 = this.Brains7.getChild("FrontBrains14");
		this.Brain54 = this.FrontBrains14.getChild("Brain54");
		this.Brain56 = this.FrontBrains14.getChild("Brain56");
		this.Brain62 = this.FrontBrains14.getChild("Brain62");
		this.Brains8 = this.BrainClusters2.getChild("Brains8");
		this.FrontBrains15 = this.Brains8.getChild("FrontBrains15");
		this.Brain75 = this.FrontBrains15.getChild("Brain75");
		this.FrontBrains16 = this.Brains8.getChild("FrontBrains16");
		this.Brain79 = this.FrontBrains16.getChild("Brain79");
		this.Brain80 = this.FrontBrains16.getChild("Brain80");
		this.BodyCorpse3 = this.MainBody2.getChild("BodyCorpse3");
		this.BodyCorpse4 = this.MainBody2.getChild("BodyCorpse4");
		this.WhiteTendrilStart6 = this.MainBody2.getChild("WhiteTendrilStart6");
		this.WhiteTendril17 = this.WhiteTendrilStart6.getChild("WhiteTendril17");
		this.WhiteTendril18 = this.WhiteTendril17.getChild("WhiteTendril18");
		this.WhiteTendril19 = this.WhiteTendril18.getChild("WhiteTendril19");
		this.WhiteTendrilStart = this.MainBody2.getChild("WhiteTendrilStart");
		this.WhiteTendril2 = this.WhiteTendrilStart.getChild("WhiteTendril2");
		this.WhiteTendril3 = this.WhiteTendril2.getChild("WhiteTendril3");
		this.WhiteTendril4 = this.WhiteTendril3.getChild("WhiteTendril4");
		this.VigilEye2 = this.MainBody2.getChild("VigilEye2");
		this.Pupil2 = this.VigilEye2.getChild("Pupil2");
		this.MainBody3 = this.MainBody2.getChild("MainBody3");
		this.BiomassClusters3 = this.MainBody3.getChild("BiomassClusters3");
		this.BiomassCluster12 = this.BiomassClusters3.getChild("BiomassCluster12");
		this.BiomassCluster13 = this.BiomassClusters3.getChild("BiomassCluster13");
		this.BrainClusters3 = this.MainBody3.getChild("BrainClusters3");
		this.Brains9 = this.BrainClusters3.getChild("Brains9");
		this.FrontBrains17 = this.Brains9.getChild("FrontBrains17");
		this.FrontBrains18 = this.Brains9.getChild("FrontBrains18");
		this.Brain19 = this.FrontBrains18.getChild("Brain19");
		this.Brain26 = this.FrontBrains18.getChild("Brain26");
		this.Brains10 = this.BrainClusters3.getChild("Brains10");
		this.FrontBrains19 = this.Brains10.getChild("FrontBrains19");
		this.Brain27 = this.FrontBrains19.getChild("Brain27");
		this.Brain42 = this.FrontBrains19.getChild("Brain42");
		this.Brain45 = this.FrontBrains19.getChild("Brain45");
		this.FrontBrains20 = this.Brains10.getChild("FrontBrains20");
		this.Brain64 = this.FrontBrains20.getChild("Brain64");
		this.Brains11 = this.BrainClusters3.getChild("Brains11");
		this.FrontBrains21 = this.Brains11.getChild("FrontBrains21");
		this.Brain74 = this.FrontBrains21.getChild("Brain74");
		this.FrontBrains22 = this.Brains11.getChild("FrontBrains22");
		this.Brain76 = this.FrontBrains22.getChild("Brain76");
		this.Brain78 = this.FrontBrains22.getChild("Brain78");
		this.Brain81 = this.FrontBrains22.getChild("Brain81");
		this.Brains12 = this.BrainClusters3.getChild("Brains12");
		this.FrontBrains23 = this.Brains12.getChild("FrontBrains23");
		this.Brain82 = this.FrontBrains23.getChild("Brain82");
		this.FrontBrains24 = this.Brains12.getChild("FrontBrains24");
		this.Brain84 = this.FrontBrains24.getChild("Brain84");
		this.Brain85 = this.FrontBrains24.getChild("Brain85");
		this.BodyCorpse5 = this.MainBody3.getChild("BodyCorpse5");
		this.BodyCorpse6 = this.MainBody3.getChild("BodyCorpse6");
		this.FungalBloom = this.MainBody3.getChild("FungalBloom");
		this.WhiteTendrilStart7 = this.MainBody3.getChild("WhiteTendrilStart7");
		this.WhiteTendril20 = this.WhiteTendrilStart7.getChild("WhiteTendril20");
		this.WhiteTendril21 = this.WhiteTendril20.getChild("WhiteTendril21");
		this.WhiteTendril22 = this.WhiteTendril21.getChild("WhiteTendril22");
		this.BodyProtection = this.DormantHivemind.getChild("BodyProtection");
		this.JawHinge1 = this.BodyProtection.getChild("JawHinge1");
		this.Jaw1 = this.JawHinge1.getChild("Jaw1");
		this.jawTumor = this.Jaw1.getChild("jawTumor");
		this.Jaw11 = this.Jaw1.getChild("Jaw11");
		this.jawTumor2 = this.Jaw11.getChild("jawTumor2");
		this.JawHinge2 = this.BodyProtection.getChild("JawHinge2");
		this.Jaw2 = this.JawHinge2.getChild("Jaw2");
		this.jawTumor3 = this.Jaw2.getChild("jawTumor3");
		this.Jaw3 = this.Jaw2.getChild("Jaw3");
		this.jawTumor4 = this.Jaw3.getChild("jawTumor4");
		this.JawHinge3 = this.BodyProtection.getChild("JawHinge3");
		this.Jaw4 = this.JawHinge3.getChild("Jaw4");
		this.jawTumor5 = this.Jaw4.getChild("jawTumor5");
		this.Jaw5 = this.Jaw4.getChild("Jaw5");
		this.jawTumor6 = this.Jaw5.getChild("jawTumor6");
		this.JawHinge4 = this.BodyProtection.getChild("JawHinge4");
		this.Jaw6 = this.JawHinge4.getChild("Jaw6");
		this.jawTumor7 = this.Jaw6.getChild("jawTumor7");
		this.Jaw7 = this.Jaw6.getChild("Jaw7");
		this.jawTumor8 = this.Jaw7.getChild("jawTumor8");
		this.JawHinge5 = this.BodyProtection.getChild("JawHinge5");
		this.Jaw8 = this.JawHinge5.getChild("Jaw8");
		this.jawTumor9 = this.Jaw8.getChild("jawTumor9");
		this.Jaw9 = this.Jaw8.getChild("Jaw9");
		this.jawTumor10 = this.Jaw9.getChild("jawTumor10");
		this.DisabledCoolingSystem = this.DormantHivemind.getChild("DisabledCoolingSystem");
		this.RightHinge = this.DisabledCoolingSystem.getChild("RightHinge");
		this.MiddleHinge = this.RightHinge.getChild("MiddleHinge");
		this.UpperHinge = this.MiddleHinge.getChild("UpperHinge");
		this.LeftHinge = this.DisabledCoolingSystem.getChild("LeftHinge");
		this.LeftLowerMemebrane = this.LeftHinge.getChild("LeftLowerMemebrane");
		this.LeftMiddleHinge = this.LeftHinge.getChild("LeftMiddleHinge");
		this.LeftMiddleMemebrane = this.LeftMiddleHinge.getChild("LeftMiddleMemebrane");
		this.LeftTopHinge = this.LeftMiddleHinge.getChild("LeftTopHinge");
		this.LeftTopMemebrane = this.LeftTopHinge.getChild("LeftTopMemebrane");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition DormantHivemind = partdefinition.addOrReplaceChild("DormantHivemind", CubeListBuilder.create(), PartPose.offset(-0.0961F, -1.0201F, 1.836F));

		PartDefinition Base = DormantHivemind.addOrReplaceChild("Base", CubeListBuilder.create(), PartPose.offset(0.0961F, 25.0201F, -1.836F));

		PartDefinition MyceliumVeins_r1 = Base.addOrReplaceChild("MyceliumVeins_r1", CubeListBuilder.create().texOffs(-114, 698).addBox(-57.0F, 0.0F, -56.0F, 111.0F, 0.0F, 114.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, -3.1416F, 0.0F, 3.1416F));

		PartDefinition BaseTumors = Base.addOrReplaceChild("BaseTumors", CubeListBuilder.create(), PartPose.offset(0.9044F, -2.5239F, 0.068F));

		PartDefinition BaseTumorClump1 = BaseTumors.addOrReplaceChild("BaseTumorClump1", CubeListBuilder.create(), PartPose.offset(-12.0068F, 0.0F, -10.1329F));

		PartDefinition Tumor_r1 = BaseTumorClump1.addOrReplaceChild("Tumor_r1", CubeListBuilder.create().texOffs(282, 86).addBox(-7.0F, -7.0F, -7.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8487F, -0.4298F, -11.1853F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor_r2 = BaseTumorClump1.addOrReplaceChild("Tumor_r2", CubeListBuilder.create().texOffs(392, 340).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.891F, -0.1042F, 9.3564F, 0.2065F, -0.2714F, 1.1548F));

		PartDefinition Tumor_r3 = BaseTumorClump1.addOrReplaceChild("Tumor_r3", CubeListBuilder.create().texOffs(390, 69).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.891F, -1.1042F, 1.3564F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r4 = BaseTumorClump1.addOrReplaceChild("Tumor_r4", CubeListBuilder.create().texOffs(112, 325).addBox(-6.5F, -6.5F, -6.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.9442F, 1.4862F, -6.3007F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r5 = BaseTumorClump1.addOrReplaceChild("Tumor_r5", CubeListBuilder.create().texOffs(220, 32).addBox(-7.5F, -7.5F, -7.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.6864F, 0.152F, 6.7733F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition BaseTumorClump2 = BaseTumors.addOrReplaceChild("BaseTumorClump2", CubeListBuilder.create(), PartPose.offset(-15.073F, 0.0F, 11.1503F));

		PartDefinition Tumor_r6 = BaseTumorClump2.addOrReplaceChild("Tumor_r6", CubeListBuilder.create().texOffs(120, 297).addBox(-7.0F, -7.0F, -7.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9925F, -0.4298F, -8.9538F, 1.9356F, 1.0624F, 1.8928F));

		PartDefinition Tumor_r7 = BaseTumorClump2.addOrReplaceChild("Tumor_r7", CubeListBuilder.create().texOffs(96, 399).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9572F, -0.1042F, 9.0732F, 1.354F, 0.295F, 1.1706F));

		PartDefinition Tumor_r8 = BaseTumorClump2.addOrReplaceChild("Tumor_r8", CubeListBuilder.create().texOffs(394, 285).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.9572F, -1.1042F, 1.0732F, 0.9633F, 0.32F, 1.3264F));

		PartDefinition Tumor_r9 = BaseTumorClump2.addOrReplaceChild("Tumor_r9", CubeListBuilder.create().texOffs(164, 325).addBox(-6.5F, -6.5F, -6.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.722F, 1.4862F, -5.587F, 0.9633F, 0.32F, 1.3264F));

		PartDefinition Tumor_r10 = BaseTumorClump2.addOrReplaceChild("Tumor_r10", CubeListBuilder.create().texOffs(220, 62).addBox(-7.5F, -7.5F, -7.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.1849F, 0.152F, 4.3945F, 1.9356F, 1.0624F, 1.8928F));

		PartDefinition BaseTumorClump3 = BaseTumors.addOrReplaceChild("BaseTumorClump3", CubeListBuilder.create(), PartPose.offset(9.3631F, 0.0F, 11.4999F));

		PartDefinition Tumor_r11 = BaseTumorClump3.addOrReplaceChild("Tumor_r11", CubeListBuilder.create().texOffs(176, 297).addBox(-7.0F, -7.0F, -7.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.6739F, -0.4298F, -5.1625F, -1.6651F, -1.089F, 1.6544F));

		PartDefinition Tumor_r12 = BaseTumorClump3.addOrReplaceChild("Tumor_r12", CubeListBuilder.create().texOffs(184, 399).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5211F, -0.1042F, 7.7237F, -1.9926F, -0.2045F, 2.0219F));

		PartDefinition Tumor_r13 = BaseTumorClump3.addOrReplaceChild("Tumor_r13", CubeListBuilder.create().texOffs(140, 399).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5211F, -1.1042F, -1.2763F, -2.3974F, -0.2603F, 1.8781F));

		PartDefinition Tumor_r14 = BaseTumorClump3.addOrReplaceChild("Tumor_r14", CubeListBuilder.create().texOffs(216, 325).addBox(-6.5F, -6.5F, -6.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.9972F, 1.4862F, -5.5458F, -2.3974F, -0.2603F, 1.8781F));

		PartDefinition Tumor_r15 = BaseTumorClump3.addOrReplaceChild("Tumor_r15", CubeListBuilder.create().texOffs(124, 237).addBox(-7.5F, -7.5F, -7.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7188F, 0.152F, 4.2609F, -1.6651F, -1.089F, 1.6544F));

		PartDefinition BaseTumorClump4 = BaseTumors.addOrReplaceChild("BaseTumorClump4", CubeListBuilder.create(), PartPose.offset(9.9685F, 0.0F, -10.5019F));

		PartDefinition Tumor_r16 = BaseTumorClump4.addOrReplaceChild("Tumor_r16", CubeListBuilder.create().texOffs(232, 297).addBox(-7.0F, -7.0F, -7.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9412F, -0.4298F, -5.4094F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Tumor_r17 = BaseTumorClump4.addOrReplaceChild("Tumor_r17", CubeListBuilder.create().texOffs(272, 399).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0843F, -0.1042F, 7.7254F, -2.7723F, 0.1977F, 2.0248F));

		PartDefinition Tumor_r18 = BaseTumorClump4.addOrReplaceChild("Tumor_r18", CubeListBuilder.create().texOffs(228, 399).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9157F, -1.1042F, 3.7254F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r19 = BaseTumorClump4.addOrReplaceChild("Tumor_r19", CubeListBuilder.create().texOffs(268, 325).addBox(-6.5F, -6.5F, -6.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2212F, 1.4862F, -5.8448F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r20 = BaseTumorClump4.addOrReplaceChild("Tumor_r20", CubeListBuilder.create().texOffs(184, 237).addBox(-7.5F, -7.5F, -7.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5514F, 0.152F, -0.1967F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition BaseTumorClump5 = BaseTumors.addOrReplaceChild("BaseTumorClump5", CubeListBuilder.create(), PartPose.offset(2.9685F, 0.0F, 34.4981F));

		PartDefinition Tumor_r21 = BaseTumorClump5.addOrReplaceChild("Tumor_r21", CubeListBuilder.create().texOffs(304, 230).addBox(-7.0F, -7.0F, -7.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9412F, -0.4298F, -5.4094F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Tumor_r22 = BaseTumorClump5.addOrReplaceChild("Tumor_r22", CubeListBuilder.create().texOffs(360, 399).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0843F, -0.1042F, 7.7254F, -2.7723F, 0.1977F, 2.0248F));

		PartDefinition Tumor_r23 = BaseTumorClump5.addOrReplaceChild("Tumor_r23", CubeListBuilder.create().texOffs(316, 399).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9157F, -1.1042F, 3.7254F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r24 = BaseTumorClump5.addOrReplaceChild("Tumor_r24", CubeListBuilder.create().texOffs(320, 325).addBox(-6.5F, -6.5F, -6.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2212F, 1.4862F, -5.8448F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r25 = BaseTumorClump5.addOrReplaceChild("Tumor_r25", CubeListBuilder.create().texOffs(64, 209).addBox(-7.5F, -7.5F, -7.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5514F, 0.152F, -0.1967F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition BaseTumorClump6 = BaseTumors.addOrReplaceChild("BaseTumorClump6", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0315F, 0.0F, -33.5019F, 0.0F, -0.3054F, 0.0F));

		PartDefinition Tumor_r26 = BaseTumorClump6.addOrReplaceChild("Tumor_r26", CubeListBuilder.create().texOffs(270, 153).addBox(-7.0F, -7.0F, -7.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9412F, -0.4298F, -5.4094F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Tumor_r27 = BaseTumorClump6.addOrReplaceChild("Tumor_r27", CubeListBuilder.create().texOffs(0, 401).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0843F, -0.1042F, 7.7254F, -2.7723F, 0.1977F, 2.0248F));

		PartDefinition Tumor_r28 = BaseTumorClump6.addOrReplaceChild("Tumor_r28", CubeListBuilder.create().texOffs(388, 47).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9157F, -1.1042F, 3.7254F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r29 = BaseTumorClump6.addOrReplaceChild("Tumor_r29", CubeListBuilder.create().texOffs(326, 153).addBox(-6.5F, -6.5F, -6.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2212F, 1.4862F, -5.8448F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r30 = BaseTumorClump6.addOrReplaceChild("Tumor_r30", CubeListBuilder.create().texOffs(244, 267).addBox(-7.5F, -7.5F, -7.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5514F, 0.152F, -0.1967F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition BaseTumorClump7 = BaseTumors.addOrReplaceChild("BaseTumorClump7", CubeListBuilder.create(), PartPose.offsetAndRotation(-33.0315F, 0.0F, -1.5019F, 0.0F, -1.9635F, 0.0F));

		PartDefinition Tumor_r31 = BaseTumorClump7.addOrReplaceChild("Tumor_r31", CubeListBuilder.create().texOffs(288, 297).addBox(-7.0F, -7.0F, -7.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9412F, -0.4298F, -5.4094F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Tumor_r32 = BaseTumorClump7.addOrReplaceChild("Tumor_r32", CubeListBuilder.create().texOffs(404, 399).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0843F, -0.1042F, 7.7254F, -2.7723F, 0.1977F, 2.0248F));

		PartDefinition Tumor_r33 = BaseTumorClump7.addOrReplaceChild("Tumor_r33", CubeListBuilder.create().texOffs(44, 401).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9157F, -1.1042F, 3.7254F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r34 = BaseTumorClump7.addOrReplaceChild("Tumor_r34", CubeListBuilder.create().texOffs(0, 327).addBox(-6.5F, -6.5F, -6.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2212F, 1.4862F, -5.8448F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r35 = BaseTumorClump7.addOrReplaceChild("Tumor_r35", CubeListBuilder.create().texOffs(64, 239).addBox(-7.5F, -7.5F, -7.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5514F, 0.152F, -0.1967F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition BaseTumorClump8 = BaseTumors.addOrReplaceChild("BaseTumorClump8", CubeListBuilder.create(), PartPose.offsetAndRotation(31.9685F, 0.0F, 1.4981F, 0.0F, -1.5708F, 0.0F));

		PartDefinition Tumor_r36 = BaseTumorClump8.addOrReplaceChild("Tumor_r36", CubeListBuilder.create().texOffs(0, 299).addBox(-7.0F, -7.0F, -7.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9412F, -0.4298F, -5.4094F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Tumor_r37 = BaseTumorClump8.addOrReplaceChild("Tumor_r37", CubeListBuilder.create().texOffs(408, 212).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0843F, -0.1042F, 7.7254F, -2.7723F, 0.1977F, 2.0248F));

		PartDefinition Tumor_r38 = BaseTumorClump8.addOrReplaceChild("Tumor_r38", CubeListBuilder.create().texOffs(408, 0).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9157F, -1.1042F, 3.7254F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r39 = BaseTumorClump8.addOrReplaceChild("Tumor_r39", CubeListBuilder.create().texOffs(52, 327).addBox(-6.5F, -6.5F, -6.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2212F, 1.4862F, -5.8448F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r40 = BaseTumorClump8.addOrReplaceChild("Tumor_r40", CubeListBuilder.create().texOffs(0, 240).addBox(-7.5F, -7.5F, -7.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5514F, 0.152F, -0.1967F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition BaseTumorClump9 = BaseTumors.addOrReplaceChild("BaseTumorClump9", CubeListBuilder.create(), PartPose.offsetAndRotation(23.9685F, 0.0F, -23.5019F, 0.0F, -0.829F, 0.0F));

		PartDefinition Tumor_r41 = BaseTumorClump9.addOrReplaceChild("Tumor_r41", CubeListBuilder.create().texOffs(280, 30).addBox(-7.0F, -7.0F, -7.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9412F, -0.4298F, -5.4094F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Tumor_r42 = BaseTumorClump9.addOrReplaceChild("Tumor_r42", CubeListBuilder.create().texOffs(416, 256).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0843F, -0.1042F, 7.7254F, -2.7723F, 0.1977F, 2.0248F));

		PartDefinition Tumor_r43 = BaseTumorClump9.addOrReplaceChild("Tumor_r43", CubeListBuilder.create().texOffs(416, 234).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9157F, -1.1042F, 3.7254F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r44 = BaseTumorClump9.addOrReplaceChild("Tumor_r44", CubeListBuilder.create().texOffs(328, 114).addBox(-6.5F, -6.5F, -6.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2212F, 1.4862F, -5.8448F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r45 = BaseTumorClump9.addOrReplaceChild("Tumor_r45", CubeListBuilder.create().texOffs(244, 0).addBox(-7.5F, -7.5F, -7.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5514F, 0.152F, -0.1967F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition BaseTumorClump10 = BaseTumors.addOrReplaceChild("BaseTumorClump10", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.0315F, 0.0F, -21.5019F, 0.0F, 0.9163F, 0.0F));

		PartDefinition Tumor_r46 = BaseTumorClump10.addOrReplaceChild("Tumor_r46", CubeListBuilder.create().texOffs(280, 58).addBox(-7.0F, -7.0F, -7.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9412F, -0.4298F, -5.4094F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Tumor_r47 = BaseTumorClump10.addOrReplaceChild("Tumor_r47", CubeListBuilder.create().texOffs(88, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0843F, -0.1042F, 7.7254F, -2.7723F, 0.1977F, 2.0248F));

		PartDefinition Tumor_r48 = BaseTumorClump10.addOrReplaceChild("Tumor_r48", CubeListBuilder.create().texOffs(420, 307).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9157F, -1.1042F, 3.7254F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r49 = BaseTumorClump10.addOrReplaceChild("Tumor_r49", CubeListBuilder.create().texOffs(336, 28).addBox(-6.5F, -6.5F, -6.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2212F, 1.4862F, -5.8448F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r50 = BaseTumorClump10.addOrReplaceChild("Tumor_r50", CubeListBuilder.create().texOffs(244, 237).addBox(-7.5F, -7.5F, -7.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5514F, 0.152F, -0.1967F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition BaseTumorClump11 = BaseTumors.addOrReplaceChild("BaseTumorClump11", CubeListBuilder.create(), PartPose.offsetAndRotation(-24.0315F, 0.0F, 19.4981F, 0.0F, 2.4435F, 0.0F));

		PartDefinition Tumor_r51 = BaseTumorClump11.addOrReplaceChild("Tumor_r51", CubeListBuilder.create().texOffs(56, 299).addBox(-7.0F, -7.0F, -7.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9412F, -0.4298F, -5.4094F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Tumor_r52 = BaseTumorClump11.addOrReplaceChild("Tumor_r52", CubeListBuilder.create().texOffs(220, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0843F, -0.1042F, 7.7254F, -2.7723F, 0.1977F, 2.0248F));

		PartDefinition Tumor_r53 = BaseTumorClump11.addOrReplaceChild("Tumor_r53", CubeListBuilder.create().texOffs(132, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9157F, -1.1042F, 3.7254F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r54 = BaseTumorClump11.addOrReplaceChild("Tumor_r54", CubeListBuilder.create().texOffs(336, 54).addBox(-6.5F, -6.5F, -6.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2212F, 1.4862F, -5.8448F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r55 = BaseTumorClump11.addOrReplaceChild("Tumor_r55", CubeListBuilder.create().texOffs(60, 269).addBox(-7.5F, -7.5F, -7.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5514F, 0.152F, -0.1967F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition BaseTumorClump12 = BaseTumors.addOrReplaceChild("BaseTumorClump12", CubeListBuilder.create(), PartPose.offsetAndRotation(25.9685F, 0.0F, 22.4981F, 0.0F, -2.2253F, 0.0F));

		PartDefinition Tumor_r56 = BaseTumorClump12.addOrReplaceChild("Tumor_r56", CubeListBuilder.create().texOffs(304, 0).addBox(-7.0F, -7.0F, -7.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9412F, -0.4298F, -5.4094F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Tumor_r57 = BaseTumorClump12.addOrReplaceChild("Tumor_r57", CubeListBuilder.create().texOffs(264, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0843F, -0.1042F, 7.7254F, -2.7723F, 0.1977F, 2.0248F));

		PartDefinition Tumor_r58 = BaseTumorClump12.addOrReplaceChild("Tumor_r58", CubeListBuilder.create().texOffs(176, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9157F, -1.1042F, 3.7254F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r59 = BaseTumorClump12.addOrReplaceChild("Tumor_r59", CubeListBuilder.create().texOffs(338, 80).addBox(-6.5F, -6.5F, -6.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2212F, 1.4862F, -5.8448F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r60 = BaseTumorClump12.addOrReplaceChild("Tumor_r60", CubeListBuilder.create().texOffs(256, 200).addBox(-7.5F, -7.5F, -7.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5514F, 0.152F, -0.1967F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition BaseCorpses = Base.addOrReplaceChild("BaseCorpses", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.0871F, -9.2768F, 9.5782F, -1.265F, -0.3117F, 1.7185F));

		PartDefinition RightBaseCorpses = BaseCorpses.addOrReplaceChild("RightBaseCorpses", CubeListBuilder.create(), PartPose.offset(0.0F, -11.0F, -2.0F));

		PartDefinition BaseBody1 = RightBaseCorpses.addOrReplaceChild("BaseBody1", CubeListBuilder.create(), PartPose.offset(1.3371F, 7.5267F, 7.8792F));

		PartDefinition Leg_r1 = BaseBody1.addOrReplaceChild("Leg_r1", CubeListBuilder.create().texOffs(420, 329).addBox(-1.3621F, -0.8419F, -1.4136F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4096F, -3.5211F, -3.0704F, -0.2978F, -0.1848F, -0.5394F));

		PartDefinition Leg_r2 = BaseBody1.addOrReplaceChild("Leg_r2", CubeListBuilder.create().texOffs(14, 671).addBox(-1.2758F, -0.3457F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5286F, -3.3013F, 1.75F, 0.211F, 0.056F, -0.2559F));

		PartDefinition Arm_r1 = BaseBody1.addOrReplaceChild("Arm_r1", CubeListBuilder.create().texOffs(314, 114).addBox(-0.836F, -1.3941F, -1.8523F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2286F, -14.7844F, -3.5737F, -0.7665F, -0.1875F, 0.2367F));

		PartDefinition Head_r1 = BaseBody1.addOrReplaceChild("Head_r1", CubeListBuilder.create().texOffs(390, 91).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.167F, -16.9397F, 2.5094F, 1.8953F, -1.1912F, -2.0859F));

		PartDefinition TorsoTop_r1 = BaseBody1.addOrReplaceChild("TorsoTop_r1", CubeListBuilder.create().texOffs(214, 590).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, -0.2921F, 0.0905F, 0.2921F));

		PartDefinition TorsoBase_r1 = BaseBody1.addOrReplaceChild("TorsoBase_r1", CubeListBuilder.create().texOffs(62, 664).addBox(-2.5F, -4.0F, -3.25F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -5.0F, -0.5F, 0.0F, 0.0F, 0.3927F));

		PartDefinition BaseBody2 = RightBaseCorpses.addOrReplaceChild("BaseBody2", CubeListBuilder.create().texOffs(394, 307).addBox(-6.0F, -3.0F, -4.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0871F, -17.4733F, 1.8792F, 1.8012F, -1.223F, -1.5377F));

		PartDefinition Leg_r3 = BaseBody2.addOrReplaceChild("Leg_r3", CubeListBuilder.create().texOffs(416, 278).addBox(-4.0F, -1.5F, -1.5F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3241F, 0.8525F, -2.1658F, 0.0088F, 0.4082F, 0.6342F));

		PartDefinition Head_r2 = BaseBody2.addOrReplaceChild("Head_r2", CubeListBuilder.create().texOffs(436, 347).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.365F, 1.0059F, 4.1978F, -0.1344F, 0.0263F, 0.1684F));

		PartDefinition Arm_r2 = BaseBody2.addOrReplaceChild("Arm_r2", CubeListBuilder.create().texOffs(598, 215).addBox(-1.5F, -1.5F, -8.5F, 3.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.6785F, -2.7301F, 5.7825F, -0.2187F, -0.6429F, 0.1325F));

		PartDefinition TorsoTop_r2 = BaseBody2.addOrReplaceChild("TorsoTop_r2", CubeListBuilder.create().texOffs(596, 592).addBox(-3.75F, -1.25F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, -1.5F, 7.0F, -0.0699F, 0.2698F, 0.4077F));

		PartDefinition BaseBody3 = RightBaseCorpses.addOrReplaceChild("BaseBody3", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0254F, -11.8901F, -22.488F, 0.246F, 0.1514F, -0.7905F));

		PartDefinition TorsoBase_r2 = BaseBody3.addOrReplaceChild("TorsoBase_r2", CubeListBuilder.create().texOffs(304, 577).addBox(-3.0F, -2.5F, -4.0F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6797F, 3.274F, 1.5314F, 0.2616F, 0.0113F, -1.0893F));

		PartDefinition TorsoTop_r3 = BaseBody3.addOrReplaceChild("TorsoTop_r3", CubeListBuilder.create().texOffs(668, 105).addBox(-8.8585F, -2.3037F, -4.0213F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1368F, -0.3406F, -2.4406F));

		PartDefinition TorsoTop_r4 = BaseBody3.addOrReplaceChild("TorsoTop_r4", CubeListBuilder.create().texOffs(544, 327).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r3 = BaseBody3.addOrReplaceChild("Head_r3", CubeListBuilder.create().texOffs(468, 95).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.6455F, 0.4072F, -0.0777F));

		PartDefinition BaseBody4 = RightBaseCorpses.addOrReplaceChild("BaseBody4", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0871F, -18.8026F, -12.4784F, -1.5904F, 1.1755F, 2.4139F));

		PartDefinition Leg_r4 = BaseBody4.addOrReplaceChild("Leg_r4", CubeListBuilder.create().texOffs(0, 577).addBox(-0.336F, -1.8936F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8845F, -2.5592F, -4.5018F, -0.8843F, 0.9235F, 0.0354F));

		PartDefinition TorsoBase_r3 = BaseBody4.addOrReplaceChild("TorsoBase_r3", CubeListBuilder.create().texOffs(438, 296).addBox(-4.0F, -4.0F, -2.75F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8042F, -0.1988F, -4.3066F, -0.4485F, 0.4285F, 0.1972F));

		PartDefinition Arm_r3 = BaseBody4.addOrReplaceChild("Arm_r3", CubeListBuilder.create().texOffs(652, 259).addBox(-1.081F, -1.1697F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, 0.9938F, 2.204F, 2.3868F, 0.3569F, 1.7879F));

		PartDefinition Arm_r4 = BaseBody4.addOrReplaceChild("Arm_r4", CubeListBuilder.create().texOffs(562, 100).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7504F, -0.4173F, 4.1598F, -0.8274F, 0.6507F, 0.0884F));

		PartDefinition TorsoBottom_r1 = BaseBody4.addOrReplaceChild("TorsoBottom_r1", CubeListBuilder.create().texOffs(50, 591).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition BaseBody5 = RightBaseCorpses.addOrReplaceChild("BaseBody5", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0871F, -6.6441F, 3.5216F, 2.5273F, -0.2143F, -1.6131F));

		PartDefinition Leg_r5 = BaseBody5.addOrReplaceChild("Leg_r5", CubeListBuilder.create().texOffs(358, 577).addBox(-0.336F, -8.6064F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8845F, 4.5592F, -3.5018F, 0.234F, -0.5178F, 1.4767F));

		PartDefinition Leg_r6 = BaseBody5.addOrReplaceChild("Leg_r6", CubeListBuilder.create().texOffs(332, 577).addBox(-0.336F, 0.3936F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8845F, 4.5592F, -3.5018F, 1.4744F, -0.2937F, 1.281F));

		PartDefinition TorsoBase_r4 = BaseBody5.addOrReplaceChild("TorsoBase_r4", CubeListBuilder.create().texOffs(598, 172).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, -2.2954F, 0.9443F, 0.4081F, -0.0114F));

		PartDefinition Arm_r5 = BaseBody5.addOrReplaceChild("Arm_r5", CubeListBuilder.create().texOffs(306, 652).addBox(-1.081F, -2.3302F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, -0.9938F, 2.204F, 0.4749F, -0.0861F, 0.0821F));

		PartDefinition Arm_r6 = BaseBody5.addOrReplaceChild("Arm_r6", CubeListBuilder.create().texOffs(284, 652).addBox(-3.0019F, -1.0747F, -6.8877F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2454F, -2.6507F, 4.0053F, 0.5679F, 0.5824F, -0.2421F));

		PartDefinition TorsoTop_r5 = BaseBody5.addOrReplaceChild("TorsoTop_r5", CubeListBuilder.create().texOffs(580, 463).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r4 = BaseBody5.addOrReplaceChild("Head_r4", CubeListBuilder.create().texOffs(528, 357).addBox(-4.5F, -4.75F, -4.5F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, 7.46F, 1.4988F, 0.6701F, -0.0532F));

		PartDefinition BaseBody6 = RightBaseCorpses.addOrReplaceChild("BaseBody6", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0871F, 12.3559F, 17.5216F, -0.259F, -0.1579F, 1.7716F));

		PartDefinition Arm_r7 = BaseBody6.addOrReplaceChild("Arm_r7", CubeListBuilder.create().texOffs(42, 653).addBox(-1.081F, -2.3303F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, -0.9938F, 2.204F, 1.6609F, -0.5587F, -1.5066F));

		PartDefinition TorsoBase_r5 = BaseBody6.addOrReplaceChild("TorsoBase_r5", CubeListBuilder.create().texOffs(598, 227).addBox(-3.5F, -2.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, -2.2954F, 0.4741F, 0.461F, -0.0476F));

		PartDefinition TorsoTop_r6 = BaseBody6.addOrReplaceChild("TorsoTop_r6", CubeListBuilder.create().texOffs(104, 591).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r5 = BaseBody6.addOrReplaceChild("Head_r5", CubeListBuilder.create().texOffs(472, 46).addBox(-4.5F, -4.75F, -4.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, 7.4599F, 1.2101F, -0.0972F, 0.2852F));

		PartDefinition BaseBody7 = RightBaseCorpses.addOrReplaceChild("BaseBody7", CubeListBuilder.create(), PartPose.offsetAndRotation(5.1659F, 2.9142F, 17.703F, -2.6349F, -0.5289F, -0.8158F));

		PartDefinition Leg_r7 = BaseBody7.addOrReplaceChild("Leg_r7", CubeListBuilder.create().texOffs(578, 0).addBox(-1.5F, -1.0F, -5.0F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.8159F, 2.3674F, -1.5033F, -2.5447F, 0.613F, -1.6654F));

		PartDefinition TorsoBase_r6 = BaseBody7.addOrReplaceChild("TorsoBase_r6", CubeListBuilder.create().texOffs(598, 334).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.96F, 1.6167F, 3.4316F, -0.9443F, 0.4081F, 0.0114F));

		PartDefinition Arm_r8 = BaseBody7.addOrReplaceChild("Arm_r8", CubeListBuilder.create().texOffs(640, 653).addBox(-1.919F, -2.3302F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.3317F, -2.1134F, -1.0678F, -0.4749F, -0.0861F, -0.0821F));

		PartDefinition Arm_r9 = BaseBody7.addOrReplaceChild("Arm_r9", CubeListBuilder.create().texOffs(652, 194).addBox(-4.9496F, -0.9033F, -8.8252F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3079F, -3.3228F, -3.853F, -0.9353F, 0.8543F, -0.1475F));

		PartDefinition TorsoTop_r7 = BaseBody7.addOrReplaceChild("TorsoTop_r7", CubeListBuilder.create().texOffs(132, 591).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8747F, -1.1196F, -0.8638F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition BaseBody8 = RightBaseCorpses.addOrReplaceChild("BaseBody8", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0871F, -24.4188F, -24.3657F, 1.8305F, -0.9271F, -1.474F));

		PartDefinition Leg_r8 = BaseBody8.addOrReplaceChild("Leg_r8", CubeListBuilder.create().texOffs(54, 578).addBox(-0.6458F, -1.7975F, -5.4265F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2884F, 5.4707F, 4.3625F, -0.6333F, -0.2284F, 0.6041F));

		PartDefinition TorsoBase_r7 = BaseBody8.addOrReplaceChild("TorsoBase_r7", CubeListBuilder.create().texOffs(598, 379).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8347F, 2.7363F, 2.2954F, -0.9443F, 0.4081F, 0.0114F));

		PartDefinition Arm_r10 = BaseBody8.addOrReplaceChild("Arm_r10", CubeListBuilder.create().texOffs(654, 287).addBox(-1.919F, -2.3303F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.457F, -0.9938F, -2.204F, -1.1287F, -0.1787F, -0.013F));

		PartDefinition TorsoTop_r8 = BaseBody8.addOrReplaceChild("TorsoTop_r8", CubeListBuilder.create().texOffs(160, 591).addBox(-3.1785F, -2.7821F, -4.1303F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, -0.4348F, -0.2187F, 0.0357F));

		PartDefinition BaseBody9 = RightBaseCorpses.addOrReplaceChild("BaseBody9", CubeListBuilder.create(), PartPose.offsetAndRotation(3.0871F, 29.4321F, 19.8272F, 1.743F, -0.3863F, -1.9861F));

		PartDefinition Leg_r9 = BaseBody9.addOrReplaceChild("Leg_r9", CubeListBuilder.create().texOffs(590, 253).addBox(-0.6458F, -1.2025F, -5.4265F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2884F, -5.4707F, 4.3625F, 0.6333F, -0.2284F, -0.6041F));

		PartDefinition TorsoBase_r8 = BaseBody9.addOrReplaceChild("TorsoBase_r8", CubeListBuilder.create().texOffs(252, 92).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8347F, -2.7363F, 2.2954F, 0.9443F, 0.4081F, -0.0114F));

		PartDefinition Arm_r11 = BaseBody9.addOrReplaceChild("Arm_r11", CubeListBuilder.create().texOffs(614, 654).addBox(-1.919F, -0.6697F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.457F, 0.9938F, -2.204F, 1.1287F, -0.1787F, 0.013F));

		PartDefinition TorsoBottom_r2 = BaseBody9.addOrReplaceChild("TorsoBottom_r2", CubeListBuilder.create().texOffs(592, 26).addBox(-3.1785F, -1.2179F, -4.1303F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.4348F, -0.2187F, -0.0357F));

		PartDefinition MiddleBaseCorpses = BaseCorpses.addOrReplaceChild("MiddleBaseCorpses", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.0F, 4.0F, -15.0F, -0.303F, 0.0393F, 0.1249F));

		PartDefinition BaseBody19 = MiddleBaseCorpses.addOrReplaceChild("BaseBody19", CubeListBuilder.create(), PartPose.offset(9.3371F, 10.5267F, 40.8792F));

		PartDefinition Leg_r10 = BaseBody19.addOrReplaceChild("Leg_r10", CubeListBuilder.create().texOffs(438, 543).addBox(-1.3621F, -0.8419F, -1.4136F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4096F, -3.5211F, -3.0704F, -0.2978F, -0.1848F, -0.5394F));

		PartDefinition Leg_r11 = BaseBody19.addOrReplaceChild("Leg_r11", CubeListBuilder.create().texOffs(648, 670).addBox(-1.2758F, -0.3457F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5286F, -3.3014F, 1.75F, 0.211F, 0.056F, -0.2559F));

		PartDefinition Arm_r12 = BaseBody19.addOrReplaceChild("Arm_r12", CubeListBuilder.create().texOffs(558, 315).addBox(-0.836F, -1.3941F, -1.8523F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2286F, -14.7844F, -3.5737F, -0.7665F, -0.1875F, 0.2367F));

		PartDefinition Head_r6 = BaseBody19.addOrReplaceChild("Head_r6", CubeListBuilder.create().texOffs(504, 32).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.167F, -16.9397F, 2.5094F, 1.8953F, -1.1912F, -2.0859F));

		PartDefinition TorsoTop_r9 = BaseBody19.addOrReplaceChild("TorsoTop_r9", CubeListBuilder.create().texOffs(190, 579).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, -0.2921F, 0.0905F, 0.2921F));

		PartDefinition TorsoBase_r9 = BaseBody19.addOrReplaceChild("TorsoBase_r9", CubeListBuilder.create().texOffs(154, 658).addBox(-2.5F, -4.0F, -3.25F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -5.0F, -0.5F, 0.0F, 0.0F, 0.3927F));

		PartDefinition BaseBody20 = MiddleBaseCorpses.addOrReplaceChild("BaseBody20", CubeListBuilder.create().texOffs(590, 602).addBox(-6.0F, -3.0F, -4.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.0871F, -28.4733F, -4.1208F, 1.8012F, -1.223F, -1.5377F));

		PartDefinition Leg_r12 = BaseBody20.addOrReplaceChild("Leg_r12", CubeListBuilder.create().texOffs(174, 669).addBox(-4.0F, -1.5F, -1.5F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3241F, 0.8525F, -2.1658F, 0.0088F, 0.4082F, 0.6342F));

		PartDefinition Head_r7 = BaseBody20.addOrReplaceChild("Head_r7", CubeListBuilder.create().texOffs(504, 47).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.365F, 1.0059F, 4.1978F, -0.1344F, 0.0263F, 0.1684F));

		PartDefinition Arm_r13 = BaseBody20.addOrReplaceChild("Arm_r13", CubeListBuilder.create().texOffs(598, 309).addBox(-1.5F, -1.5F, -8.5F, 3.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.6785F, -2.7301F, 5.7825F, -0.2187F, -0.6429F, 0.1325F));

		PartDefinition TorsoTop_r10 = BaseBody20.addOrReplaceChild("TorsoTop_r10", CubeListBuilder.create().texOffs(592, 483).addBox(-3.75F, -1.25F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, -1.5F, 7.0F, -0.0699F, 0.2698F, 0.4077F));

		PartDefinition BaseBody21 = MiddleBaseCorpses.addOrReplaceChild("BaseBody21", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.0254F, -11.8901F, -25.4879F, 0.246F, 0.1514F, -0.7905F));

		PartDefinition TorsoBase_r10 = BaseBody21.addOrReplaceChild("TorsoBase_r10", CubeListBuilder.create().texOffs(214, 579).addBox(-3.0F, -2.5F, -4.0F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6797F, 3.274F, 1.5314F, 0.2616F, 0.0113F, -1.0893F));

		PartDefinition TorsoTop_r11 = BaseBody21.addOrReplaceChild("TorsoTop_r11", CubeListBuilder.create().texOffs(646, 120).addBox(-8.8585F, -2.3037F, -4.0213F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1368F, -0.3406F, -2.4406F));

		PartDefinition TorsoTop_r12 = BaseBody21.addOrReplaceChild("TorsoTop_r12", CubeListBuilder.create().texOffs(328, 140).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r8 = BaseBody21.addOrReplaceChild("Head_r8", CubeListBuilder.create().texOffs(316, 213).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.6455F, 0.4072F, -0.0777F));

		PartDefinition BaseBody22 = MiddleBaseCorpses.addOrReplaceChild("BaseBody22", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.9129F, -3.8027F, -36.4784F, -1.5904F, 1.1755F, 2.4139F));

		PartDefinition Leg_r13 = BaseBody22.addOrReplaceChild("Leg_r13", CubeListBuilder.create().texOffs(520, 579).addBox(-0.336F, -1.8936F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8845F, -2.5592F, -4.5018F, -0.8843F, 0.9235F, 0.0354F));

		PartDefinition TorsoBase_r11 = BaseBody22.addOrReplaceChild("TorsoBase_r11", CubeListBuilder.create().texOffs(24, 603).addBox(-4.0F, -4.0F, -2.75F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8042F, -0.1988F, -4.3066F, -0.4485F, 0.4285F, 0.1972F));

		PartDefinition Arm_r14 = BaseBody22.addOrReplaceChild("Arm_r14", CubeListBuilder.create().texOffs(174, 658).addBox(-1.081F, -1.1698F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, 0.9938F, 2.204F, 2.3868F, 0.3569F, 1.7879F));

		PartDefinition Arm_r15 = BaseBody22.addOrReplaceChild("Arm_r15", CubeListBuilder.create().texOffs(670, 117).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7504F, -0.4172F, 4.1598F, -0.8274F, 0.6507F, 0.0884F));

		PartDefinition TorsoBottom_r3 = BaseBody22.addOrReplaceChild("TorsoBottom_r3", CubeListBuilder.create().texOffs(512, 592).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition BaseBody23 = MiddleBaseCorpses.addOrReplaceChild("BaseBody23", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.9129F, 33.3559F, 5.5216F, 2.5273F, -0.2143F, -1.6131F));

		PartDefinition Leg_r14 = BaseBody23.addOrReplaceChild("Leg_r14", CubeListBuilder.create().texOffs(572, 579).addBox(-0.336F, -8.6064F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8845F, 4.5592F, -3.5018F, 0.234F, -0.5178F, 1.4767F));

		PartDefinition Leg_r15 = BaseBody23.addOrReplaceChild("Leg_r15", CubeListBuilder.create().texOffs(546, 579).addBox(-0.336F, 0.3936F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8845F, 4.5592F, -3.5018F, 1.4744F, -0.2937F, 1.281F));

		PartDefinition TorsoBase_r12 = BaseBody23.addOrReplaceChild("TorsoBase_r12", CubeListBuilder.create().texOffs(296, 603).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, -2.2954F, 0.9443F, 0.4081F, -0.0114F));

		PartDefinition Arm_r16 = BaseBody23.addOrReplaceChild("Arm_r16", CubeListBuilder.create().texOffs(658, 454).addBox(-1.081F, -2.3302F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, -0.9938F, 2.204F, 0.4749F, -0.0861F, 0.0821F));

		PartDefinition Arm_r17 = BaseBody23.addOrReplaceChild("Arm_r17", CubeListBuilder.create().texOffs(658, 443).addBox(-3.0019F, -1.0747F, -6.8878F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2454F, -2.6507F, 4.0053F, 0.5679F, 0.5824F, -0.2421F));

		PartDefinition TorsoTop_r13 = BaseBody23.addOrReplaceChild("TorsoTop_r13", CubeListBuilder.create().texOffs(540, 592).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r9 = BaseBody23.addOrReplaceChild("Head_r9", CubeListBuilder.create().texOffs(536, 418).addBox(-4.5F, -4.75F, -4.5F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, 7.46F, 1.4988F, 0.6701F, -0.0532F));

		PartDefinition BaseBody24 = MiddleBaseCorpses.addOrReplaceChild("BaseBody24", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0871F, 12.3559F, 25.5216F, -0.259F, -0.1579F, 1.7716F));

		PartDefinition Arm_r18 = BaseBody24.addOrReplaceChild("Arm_r18", CubeListBuilder.create().texOffs(660, 0).addBox(-1.081F, -2.3303F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.457F, -0.9938F, 2.204F, 1.6609F, -0.5587F, -1.5066F));

		PartDefinition TorsoBase_r13 = BaseBody24.addOrReplaceChild("TorsoBase_r13", CubeListBuilder.create().texOffs(604, 0).addBox(-3.5F, -2.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, -2.2954F, 0.4741F, 0.461F, -0.0476F));

		PartDefinition TorsoTop_r14 = BaseBody24.addOrReplaceChild("TorsoTop_r14", CubeListBuilder.create().texOffs(568, 592).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r10 = BaseBody24.addOrReplaceChild("Head_r10", CubeListBuilder.create().texOffs(476, 494).addBox(-4.5F, -4.75F, -4.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, 7.4599F, 1.2101F, -0.0972F, 0.2852F));

		PartDefinition BaseBody25 = MiddleBaseCorpses.addOrReplaceChild("BaseBody25", CubeListBuilder.create(), PartPose.offsetAndRotation(1.1659F, 21.9142F, 22.703F, -2.6349F, -0.5289F, -0.8158F));

		PartDefinition Leg_r16 = BaseBody25.addOrReplaceChild("Leg_r16", CubeListBuilder.create().texOffs(254, 577).addBox(-1.5F, -1.0F, -5.0F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.8159F, 2.3674F, -1.5033F, -2.5447F, 0.613F, -1.6654F));

		PartDefinition TorsoBase_r14 = BaseBody25.addOrReplaceChild("TorsoBase_r14", CubeListBuilder.create().texOffs(604, 202).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.96F, 1.6167F, 3.4316F, -0.9443F, 0.4081F, 0.0114F));

		PartDefinition Arm_r19 = BaseBody25.addOrReplaceChild("Arm_r19", CubeListBuilder.create().texOffs(660, 234).addBox(-1.919F, -2.3302F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.3317F, -2.1134F, -1.0678F, -0.4749F, -0.0861F, -0.0821F));

		PartDefinition Arm_r20 = BaseBody25.addOrReplaceChild("Arm_r20", CubeListBuilder.create().texOffs(660, 162).addBox(-4.9496F, -0.9033F, -8.8252F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3079F, -3.3228F, -3.853F, -0.9353F, 0.8543F, -0.1475F));

		PartDefinition TorsoTop_r15 = BaseBody25.addOrReplaceChild("TorsoTop_r15", CubeListBuilder.create().texOffs(596, 113).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8747F, -1.1196F, -0.8638F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition BaseBody26 = MiddleBaseCorpses.addOrReplaceChild("BaseBody26", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0871F, -24.4188F, -31.3657F, 1.8305F, -0.9271F, -1.474F));

		PartDefinition Leg_r17 = BaseBody26.addOrReplaceChild("Leg_r17", CubeListBuilder.create().texOffs(566, 487).addBox(-0.6458F, -1.7975F, -5.4265F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2884F, 5.4707F, 4.3625F, -0.6333F, -0.2284F, 0.6041F));

		PartDefinition TorsoBase_r15 = BaseBody26.addOrReplaceChild("TorsoBase_r15", CubeListBuilder.create().texOffs(592, 641).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8347F, 2.7363F, 2.2954F, -0.9443F, 0.4081F, 0.0114F));

		PartDefinition Arm_r21 = BaseBody26.addOrReplaceChild("Arm_r21", CubeListBuilder.create().texOffs(660, 411).addBox(-1.919F, -2.3303F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.4569F, -0.9938F, -2.204F, -1.1287F, -0.1787F, -0.013F));

		PartDefinition TorsoTop_r16 = BaseBody26.addOrReplaceChild("TorsoTop_r16", CubeListBuilder.create().texOffs(596, 123).addBox(-3.1785F, -2.7821F, -4.1303F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, -0.4348F, -0.2187F, 0.0357F));

		PartDefinition BaseBody27 = MiddleBaseCorpses.addOrReplaceChild("BaseBody27", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.9129F, 34.4321F, 23.8272F, 1.743F, -0.3863F, -1.9861F));

		PartDefinition Leg_r18 = BaseBody27.addOrReplaceChild("Leg_r18", CubeListBuilder.create().texOffs(580, 100).addBox(-0.6458F, -1.2025F, -5.4265F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2884F, -5.4707F, 4.3625F, 0.6333F, -0.2284F, -0.6041F));

		PartDefinition TorsoBase_r16 = BaseBody27.addOrReplaceChild("TorsoBase_r16", CubeListBuilder.create().texOffs(604, 266).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8347F, -2.7364F, 2.2954F, 0.9443F, 0.4081F, -0.0114F));

		PartDefinition Arm_r22 = BaseBody27.addOrReplaceChild("Arm_r22", CubeListBuilder.create().texOffs(116, 661).addBox(-1.919F, -0.6698F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.4569F, 0.9938F, -2.204F, 1.1287F, -0.1787F, 0.013F));

		PartDefinition TorsoBottom_r4 = BaseBody27.addOrReplaceChild("TorsoBottom_r4", CubeListBuilder.create().texOffs(590, 561).addBox(-3.1785F, -1.2179F, -4.1303F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.4348F, -0.2187F, -0.0357F));

		PartDefinition LeftBaseCorpses = BaseCorpses.addOrReplaceChild("LeftBaseCorpses", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.0F, 18.0F, -28.0F, 3.0665F, 0.4455F, 0.3943F));

		PartDefinition BaseBody10 = LeftBaseCorpses.addOrReplaceChild("BaseBody10", CubeListBuilder.create(), PartPose.offset(1.3371F, 7.5267F, 7.8793F));

		PartDefinition Leg_r19 = BaseBody10.addOrReplaceChild("Leg_r19", CubeListBuilder.create().texOffs(420, 362).addBox(-1.3621F, -0.8419F, -1.4136F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4096F, -3.5211F, -3.0704F, -0.2978F, -0.1848F, -0.5394F));

		PartDefinition Leg_r20 = BaseBody10.addOrReplaceChild("Leg_r20", CubeListBuilder.create().texOffs(538, 556).addBox(-1.2758F, -0.3457F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5286F, -3.3013F, 1.75F, 0.211F, 0.056F, -0.2559F));

		PartDefinition Arm_r23 = BaseBody10.addOrReplaceChild("Arm_r23", CubeListBuilder.create().texOffs(412, 130).addBox(-0.836F, -1.3941F, -1.8523F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2286F, -14.7844F, -3.5737F, -0.7665F, -0.1875F, 0.2367F));

		PartDefinition Head_r11 = BaseBody10.addOrReplaceChild("Head_r11", CubeListBuilder.create().texOffs(0, 504).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.167F, -16.9397F, 2.5094F, 1.8953F, -1.1912F, -2.0859F));

		PartDefinition TorsoTop_r17 = BaseBody10.addOrReplaceChild("TorsoTop_r17", CubeListBuilder.create().texOffs(80, 578).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, -0.2921F, 0.0905F, 0.2921F));

		PartDefinition TorsoBase_r17 = BaseBody10.addOrReplaceChild("TorsoBase_r17", CubeListBuilder.create().texOffs(446, 655).addBox(-2.5F, -4.0F, -3.25F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -5.0F, -0.5F, 0.0F, 0.0F, 0.3927F));

		PartDefinition BaseBody11 = LeftBaseCorpses.addOrReplaceChild("BaseBody11", CubeListBuilder.create().texOffs(344, 316).addBox(-6.0F, -3.0F, -4.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0871F, -17.4733F, 1.8792F, 1.8012F, -1.223F, -1.5377F));

		PartDefinition Leg_r21 = BaseBody11.addOrReplaceChild("Leg_r21", CubeListBuilder.create().texOffs(668, 111).addBox(-4.0F, -1.5F, -1.5F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3241F, 0.8525F, -2.1658F, 0.0088F, 0.4082F, 0.6342F));

		PartDefinition Head_r12 = BaseBody11.addOrReplaceChild("Head_r12", CubeListBuilder.create().texOffs(32, 504).addBox(-4.0F, -3.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.365F, 1.0059F, 4.1978F, -0.1344F, 0.0263F, 0.1684F));

		PartDefinition Arm_r24 = BaseBody11.addOrReplaceChild("Arm_r24", CubeListBuilder.create().texOffs(244, 124).addBox(-1.5F, -1.5F, -8.5F, 3.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.6785F, -2.7301F, 5.7825F, -0.2187F, -0.6429F, 0.1325F));

		PartDefinition TorsoTop_r18 = BaseBody11.addOrReplaceChild("TorsoTop_r18", CubeListBuilder.create().texOffs(592, 36).addBox(-3.75F, -1.25F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, -1.5F, 7.0F, -0.0699F, 0.2698F, 0.4077F));

		PartDefinition BaseBody12 = LeftBaseCorpses.addOrReplaceChild("BaseBody12", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0254F, -11.8901F, -22.4879F, 0.246F, 0.1514F, -0.7905F));

		PartDefinition TorsoBase_r18 = BaseBody12.addOrReplaceChild("TorsoBase_r18", CubeListBuilder.create().texOffs(26, 577).addBox(-3.0F, -2.5F, -4.0F, 6.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6797F, 3.274F, 1.5314F, 0.2616F, 0.0113F, -1.0893F));

		PartDefinition TorsoTop_r19 = BaseBody12.addOrReplaceChild("TorsoTop_r19", CubeListBuilder.create().texOffs(434, 85).addBox(-8.8585F, -2.3037F, -4.0213F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0048F, -1.187F, -1.0061F, 1.1368F, -0.3406F, -2.4406F));

		PartDefinition TorsoTop_r20 = BaseBody12.addOrReplaceChild("TorsoTop_r20", CubeListBuilder.create().texOffs(544, 340).addBox(-10.0F, -2.75F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.0283F, -0.1085F, -0.4234F));

		PartDefinition Head_r13 = BaseBody12.addOrReplaceChild("Head_r13", CubeListBuilder.create().texOffs(480, 445).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2039F, -3.3286F, 2.3866F, 0.6455F, 0.4072F, -0.0777F));

		PartDefinition BaseBody13 = LeftBaseCorpses.addOrReplaceChild("BaseBody13", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.9129F, -5.8026F, -6.4784F, -1.5904F, 1.1755F, 2.4139F));

		PartDefinition Leg_r22 = BaseBody13.addOrReplaceChild("Leg_r22", CubeListBuilder.create().texOffs(584, 13).addBox(-0.336F, -1.8936F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8845F, -2.5592F, -4.5018F, -0.8843F, 0.9235F, 0.0354F));

		PartDefinition TorsoBase_r19 = BaseBody13.addOrReplaceChild("TorsoBase_r19", CubeListBuilder.create().texOffs(270, 602).addBox(-4.0F, -4.0F, -2.75F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8042F, -0.1988F, -4.3066F, -0.4485F, 0.4285F, 0.1972F));

		PartDefinition Arm_r25 = BaseBody13.addOrReplaceChild("Arm_r25", CubeListBuilder.create().texOffs(656, 88).addBox(-1.081F, -1.1698F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, 0.9938F, 2.204F, 2.3868F, 0.3569F, 1.7879F));

		PartDefinition Arm_r26 = BaseBody13.addOrReplaceChild("Arm_r26", CubeListBuilder.create().texOffs(548, 473).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7504F, -0.4172F, 4.1598F, -0.8274F, 0.6507F, 0.0884F));

		PartDefinition TorsoBottom_r5 = BaseBody13.addOrReplaceChild("TorsoBottom_r5", CubeListBuilder.create().texOffs(592, 46).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition BaseBody14 = LeftBaseCorpses.addOrReplaceChild("BaseBody14", CubeListBuilder.create(), PartPose.offsetAndRotation(5.0871F, -3.644F, 17.5216F, 2.5273F, -0.2143F, -1.6131F));

		PartDefinition Leg_r23 = BaseBody14.addOrReplaceChild("Leg_r23", CubeListBuilder.create().texOffs(164, 578).addBox(-0.336F, -8.6064F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8845F, 4.5592F, -3.5018F, 0.234F, -0.5178F, 1.4767F));

		PartDefinition Leg_r24 = BaseBody14.addOrReplaceChild("Leg_r24", CubeListBuilder.create().texOffs(104, 578).addBox(-0.336F, 0.3936F, -8.7798F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8845F, 4.5592F, -3.5018F, 1.4744F, -0.2937F, 1.281F));

		PartDefinition TorsoBase_r20 = BaseBody14.addOrReplaceChild("TorsoBase_r20", CubeListBuilder.create().texOffs(602, 343).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, -2.2954F, 0.9443F, 0.4081F, -0.0114F));

		PartDefinition Arm_r27 = BaseBody14.addOrReplaceChild("Arm_r27", CubeListBuilder.create().texOffs(328, 656).addBox(-1.081F, -2.3303F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.457F, -0.9938F, 2.204F, 0.4749F, -0.0861F, 0.0821F));

		PartDefinition Arm_r28 = BaseBody14.addOrReplaceChild("Arm_r28", CubeListBuilder.create().texOffs(656, 223).addBox(-3.0019F, -1.0747F, -6.8878F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2454F, -2.6507F, 4.0053F, 0.5679F, 0.5824F, -0.2421F));

		PartDefinition TorsoTop_r21 = BaseBody14.addOrReplaceChild("TorsoTop_r21", CubeListBuilder.create().texOffs(270, 592).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r14 = BaseBody14.addOrReplaceChild("Head_r14", CubeListBuilder.create().texOffs(536, 403).addBox(-4.5F, -4.75F, -4.5F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, 7.46F, 1.4988F, 0.6701F, -0.0532F));

		PartDefinition BaseBody15 = LeftBaseCorpses.addOrReplaceChild("BaseBody15", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0871F, 12.3559F, 17.5216F, -0.259F, -0.1579F, 1.7716F));

		PartDefinition Arm_r29 = BaseBody15.addOrReplaceChild("Arm_r29", CubeListBuilder.create().texOffs(388, 656).addBox(-1.081F, -2.3302F, -7.0335F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4569F, -0.9938F, 2.204F, 1.6609F, -0.5587F, -1.5066F));

		PartDefinition TorsoBase_r21 = BaseBody15.addOrReplaceChild("TorsoBase_r21", CubeListBuilder.create().texOffs(602, 352).addBox(-3.5F, -2.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8347F, 2.7363F, -2.2954F, 0.4741F, 0.461F, -0.0476F));

		PartDefinition TorsoTop_r22 = BaseBody15.addOrReplaceChild("TorsoTop_r22", CubeListBuilder.create().texOffs(592, 389).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4996F, 0.27F, 0.1446F));

		PartDefinition Head_r15 = BaseBody15.addOrReplaceChild("Head_r15", CubeListBuilder.create().texOffs(488, 0).addBox(-4.5F, -4.75F, -4.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1049F, -3.9697F, 7.46F, 1.2101F, -0.0972F, 0.2852F));

		PartDefinition BaseBody16 = LeftBaseCorpses.addOrReplaceChild("BaseBody16", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8341F, 19.9142F, 17.703F, -2.6349F, -0.5289F, -0.8158F));

		PartDefinition Leg_r25 = BaseBody16.addOrReplaceChild("Leg_r25", CubeListBuilder.create().texOffs(578, 202).addBox(-1.5F, -1.0F, -5.0F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.8159F, 2.3674F, -1.5033F, -2.5447F, 0.613F, -1.6654F));

		PartDefinition TorsoBase_r22 = BaseBody16.addOrReplaceChild("TorsoBase_r22", CubeListBuilder.create().texOffs(512, 602).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.96F, 1.6167F, 3.4316F, -0.9443F, 0.4081F, 0.0114F));

		PartDefinition Arm_r30 = BaseBody16.addOrReplaceChild("Arm_r30", CubeListBuilder.create().texOffs(196, 664).addBox(-1.919F, -2.3302F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.3317F, -2.1134F, -1.0678F, -0.4749F, -0.0861F, -0.0821F));

		PartDefinition Arm_r31 = BaseBody16.addOrReplaceChild("Arm_r31", CubeListBuilder.create().texOffs(482, 656).addBox(-4.9496F, -0.9033F, -8.8252F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3079F, -3.3228F, -3.853F, -0.9353F, 0.8543F, -0.1475F));

		PartDefinition TorsoTop_r23 = BaseBody16.addOrReplaceChild("TorsoTop_r23", CubeListBuilder.create().texOffs(592, 399).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8747F, -1.1196F, -0.8638F, -0.4996F, 0.27F, -0.1446F));

		PartDefinition BaseBody17 = LeftBaseCorpses.addOrReplaceChild("BaseBody17", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0871F, -24.4188F, -24.3657F, 1.8305F, -0.9271F, -1.474F));

		PartDefinition Leg_r26 = BaseBody17.addOrReplaceChild("Leg_r26", CubeListBuilder.create().texOffs(578, 268).addBox(-0.6458F, -1.7975F, -5.4265F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2884F, 5.4707F, 4.3625F, -0.6333F, -0.2284F, 0.6041F));

		PartDefinition TorsoBase_r23 = BaseBody17.addOrReplaceChild("TorsoBase_r23", CubeListBuilder.create().texOffs(538, 602).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8347F, 2.7363F, 2.2954F, -0.9443F, 0.4081F, 0.0114F));

		PartDefinition Arm_r32 = BaseBody17.addOrReplaceChild("Arm_r32", CubeListBuilder.create().texOffs(350, 657).addBox(-1.919F, -2.3303F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.4569F, -0.9938F, -2.204F, -1.1287F, -0.1787F, -0.013F));

		PartDefinition TorsoTop_r24 = BaseBody17.addOrReplaceChild("TorsoTop_r24", CubeListBuilder.create().texOffs(592, 409).addBox(-3.1785F, -2.7821F, -4.1303F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, -0.4348F, -0.2187F, 0.0357F));

		PartDefinition BaseBody18 = LeftBaseCorpses.addOrReplaceChild("BaseBody18", CubeListBuilder.create(), PartPose.offsetAndRotation(3.0871F, 29.4321F, 19.8272F, 1.743F, -0.3863F, -1.9861F));

		PartDefinition Leg_r27 = BaseBody18.addOrReplaceChild("Leg_r27", CubeListBuilder.create().texOffs(578, 281).addBox(-0.6458F, -1.2025F, -5.4265F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2884F, -5.4707F, 4.3625F, 0.6333F, -0.2284F, -0.6041F));

		PartDefinition TorsoBase_r24 = BaseBody18.addOrReplaceChild("TorsoBase_r24", CubeListBuilder.create().texOffs(564, 602).addBox(-3.5F, -1.5F, -3.0F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8347F, -2.7364F, 2.2954F, 0.9443F, 0.4081F, -0.0114F));

		PartDefinition Arm_r33 = BaseBody18.addOrReplaceChild("Arm_r33", CubeListBuilder.create().texOffs(658, 70).addBox(-1.919F, -0.6698F, -0.9665F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.4569F, 0.9938F, -2.204F, 1.1287F, -0.1787F, 0.013F));

		PartDefinition TorsoBottom_r6 = BaseBody18.addOrReplaceChild("TorsoBottom_r6", CubeListBuilder.create().texOffs(592, 473).addBox(-3.1785F, -1.2179F, -4.1303F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.4348F, -0.2187F, -0.0357F));

		PartDefinition MainBody = DormantHivemind.addOrReplaceChild("MainBody", CubeListBuilder.create(), PartPose.offset(-0.0961F, 19.9799F, -3.164F));

		PartDefinition Biomass_r1 = MainBody.addOrReplaceChild("Biomass_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-14.0F, -20.5F, -12.5F, 28.0F, 41.0F, 25.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1923F, -15.4599F, 1.828F, -0.0873F, 0.0F, 0.0F));

		PartDefinition BiomassClusters1 = MainBody.addOrReplaceChild("BiomassClusters1", CubeListBuilder.create(), PartPose.offset(0.5291F, -16.9795F, 1.562F));

		PartDefinition BiomassCluster1 = BiomassClusters1.addOrReplaceChild("BiomassCluster1", CubeListBuilder.create().texOffs(142, 141).addBox(-8.0F, -8.0F, -8.0F, 16.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.125F, 7.125F, -8.125F, 0.4413F, 0.7258F, 0.7445F));

		PartDefinition Tumor_r61 = BiomassCluster1.addOrReplaceChild("Tumor_r61", CubeListBuilder.create().texOffs(308, 421).addBox(-7.5F, -8.5F, -23.5F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(488, 292).addBox(-3.5F, -4.5F, -6.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5079F, 4.8039F, 8.1044F, 0.3596F, 0.4257F, 0.6019F));

		PartDefinition Tumor_r62 = BiomassCluster1.addOrReplaceChild("Tumor_r62", CubeListBuilder.create().texOffs(334, 179).addBox(-9.0F, 1.0F, 4.0F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(152, 351).addBox(-18.0F, 6.0F, -6.0F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(488, 220).addBox(-20.0F, -5.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.2955F, -0.2659F, -2.0864F, 0.6773F, -0.1099F, 0.4105F));

		PartDefinition Tumor_r63 = BiomassCluster1.addOrReplaceChild("Tumor_r63", CubeListBuilder.create().texOffs(104, 351).addBox(-20.4002F, -21.2043F, 2.0475F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.2224F, 11.5735F, 3.4418F, 1.0472F, 0.2182F, 0.0F));

		PartDefinition BiomassCluster2 = BiomassClusters1.addOrReplaceChild("BiomassCluster2", CubeListBuilder.create().texOffs(148, 104).addBox(-8.0F, -8.0F, -8.0F, 16.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.875F, 7.125F, 10.875F, 0.2045F, -0.3452F, -0.3907F));

		PartDefinition Tumor_r64 = BiomassCluster2.addOrReplaceChild("Tumor_r64", CubeListBuilder.create().texOffs(348, 421).addBox(-7.5F, -8.5F, -23.5F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(144, 489).addBox(-3.5F, -4.5F, -6.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5079F, 4.8039F, 8.1044F, 0.3596F, 0.4257F, 0.6019F));

		PartDefinition Tumor_r65 = BiomassCluster2.addOrReplaceChild("Tumor_r65", CubeListBuilder.create().texOffs(428, 111).addBox(-9.0F, 1.0F, 4.0F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(248, 351).addBox(-18.0F, 6.0F, -6.0F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(488, 308).addBox(-20.0F, -5.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.2955F, -0.2659F, -2.0864F, 0.6773F, -0.1099F, 0.4105F));

		PartDefinition Tumor_r66 = BiomassCluster2.addOrReplaceChild("Tumor_r66", CubeListBuilder.create().texOffs(200, 351).addBox(-20.4002F, -21.2043F, 2.0474F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.2224F, 11.5735F, 3.4418F, 1.0472F, 0.2182F, 0.0F));

		PartDefinition BiomassCluster3 = BiomassClusters1.addOrReplaceChild("BiomassCluster3", CubeListBuilder.create().texOffs(156, 37).addBox(-8.0F, -8.0F, -8.0F, 16.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.125F, 5.125F, 8.875F, 0.0931F, 0.5231F, 0.0131F));

		PartDefinition Tumor_r67 = BiomassCluster3.addOrReplaceChild("Tumor_r67", CubeListBuilder.create().texOffs(388, 421).addBox(-7.5F, -8.5F, -23.5F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(208, 489).addBox(-3.5F, -4.5F, -6.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5079F, 4.8039F, 8.1044F, 0.3596F, 0.4257F, 0.6019F));

		PartDefinition Tumor_r68 = BiomassCluster3.addOrReplaceChild("Tumor_r68", CubeListBuilder.create().texOffs(434, 22).addBox(-9.0F, 1.0F, 4.0F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(344, 351).addBox(-18.0F, 6.0F, -6.0F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(176, 489).addBox(-20.0F, -5.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.2955F, -0.2659F, -2.0864F, 0.6773F, -0.1099F, 0.4105F));

		PartDefinition Tumor_r69 = BiomassCluster3.addOrReplaceChild("Tumor_r69", CubeListBuilder.create().texOffs(296, 351).addBox(-20.4002F, -21.2043F, 2.0474F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.2224F, 11.5735F, 3.4418F, 1.0472F, 0.2182F, 0.0F));

		PartDefinition BiomassCluster4 = BiomassClusters1.addOrReplaceChild("BiomassCluster4", CubeListBuilder.create().texOffs(156, 69).addBox(-8.0F, -8.0F, -8.0F, 16.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.125F, -6.875F, 4.875F, 0.1116F, 0.2972F, 0.083F));

		PartDefinition Tumor_r70 = BiomassCluster4.addOrReplaceChild("Tumor_r70", CubeListBuilder.create().texOffs(0, 423).addBox(-7.5F, -8.5F, -23.5F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(336, 503).addBox(-3.5F, -4.5F, -6.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5079F, 4.8039F, 8.1044F, 0.3596F, 0.4257F, 0.6019F));

		PartDefinition Tumor_r71 = BiomassCluster4.addOrReplaceChild("Tumor_r71", CubeListBuilder.create().texOffs(434, 67).addBox(-9.0F, 1.0F, 4.0F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(48, 353).addBox(-18.0F, 6.0F, -6.0F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(240, 489).addBox(-20.0F, -5.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.2955F, -0.2659F, -2.0864F, 0.6773F, -0.1099F, 0.4105F));

		PartDefinition Tumor_r72 = BiomassCluster4.addOrReplaceChild("Tumor_r72", CubeListBuilder.create().texOffs(0, 353).addBox(-20.4002F, -21.2043F, 2.0474F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.2224F, 11.5735F, 3.4418F, 1.0472F, 0.2182F, 0.0F));

		PartDefinition BiomassCluster5 = BiomassClusters1.addOrReplaceChild("BiomassCluster5", CubeListBuilder.create().texOffs(142, 173).addBox(-8.0F, -8.0F, -8.0F, 16.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.875F, -4.875F, 9.875F, 0.0809F, -0.0856F, -0.0404F));

		PartDefinition Tumor_r73 = BiomassCluster5.addOrReplaceChild("Tumor_r73", CubeListBuilder.create().texOffs(40, 423).addBox(-7.5F, -8.5F, -23.5F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(490, 127).addBox(-3.5F, -4.5F, -6.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5079F, 4.8039F, 8.1044F, 0.3596F, 0.4257F, 0.6019F));

		PartDefinition Tumor_r74 = BiomassCluster5.addOrReplaceChild("Tumor_r74", CubeListBuilder.create().texOffs(436, 329).addBox(-9.0F, 1.0F, 4.0F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(360, 213).addBox(-18.0F, 6.0F, -6.0F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(490, 111).addBox(-20.0F, -5.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.2955F, -0.2659F, -2.0864F, 0.6773F, -0.1099F, 0.4105F));

		PartDefinition Tumor_r75 = BiomassCluster5.addOrReplaceChild("Tumor_r75", CubeListBuilder.create().texOffs(360, 0).addBox(-20.4002F, -21.2043F, 2.0474F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.2224F, 11.5735F, 3.4418F, 1.0472F, 0.2182F, 0.0F));

		PartDefinition BiomassCluster6 = BiomassClusters1.addOrReplaceChild("BiomassCluster6", CubeListBuilder.create().texOffs(0, 176).addBox(-8.0F, -8.0F, -8.0F, 16.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.875F, -7.875F, -9.125F, 0.1014F, -0.6507F, -0.095F));

		PartDefinition Tumor_r76 = BiomassCluster6.addOrReplaceChild("Tumor_r76", CubeListBuilder.create().texOffs(426, 130).addBox(-7.5F, -8.5F, -23.5F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(492, 159).addBox(-3.5F, -4.5F, -6.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5079F, 4.8039F, 8.1044F, 0.3596F, 0.4257F, 0.6019F));

		PartDefinition Tumor_r77 = BiomassCluster6.addOrReplaceChild("Tumor_r77", CubeListBuilder.create().texOffs(438, 278).addBox(-9.0F, 1.0F, 4.0F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(368, 261).addBox(-18.0F, 6.0F, -6.0F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(490, 143).addBox(-20.0F, -5.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.2955F, -0.2659F, -2.0864F, 0.6773F, -0.1099F, 0.4105F));

		PartDefinition Tumor_r78 = BiomassCluster6.addOrReplaceChild("Tumor_r78", CubeListBuilder.create().texOffs(368, 237).addBox(-20.4002F, -21.2043F, 2.0475F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.2224F, 11.5735F, 3.4418F, 1.0472F, 0.2182F, 0.0F));

		PartDefinition BiomassCluster7 = BiomassClusters1.addOrReplaceChild("BiomassCluster7", CubeListBuilder.create().texOffs(64, 177).addBox(-8.0F, -8.0F, -8.0F, 16.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.875F, 6.125F, -9.125F, 2.1219F, 1.1864F, 2.597F));

		PartDefinition Tumor_r79 = BiomassCluster7.addOrReplaceChild("Tumor_r79", CubeListBuilder.create().texOffs(426, 150).addBox(-7.5F, -8.5F, -23.5F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(494, 16).addBox(-3.5F, -4.5F, -6.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5079F, 4.8039F, 8.1044F, 0.3596F, 0.4257F, 0.6019F));

		PartDefinition Tumor_r80 = BiomassCluster7.addOrReplaceChild("Tumor_r80", CubeListBuilder.create().texOffs(144, 443).addBox(-9.0F, 1.0F, 4.0F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(96, 375).addBox(-18.0F, 6.0F, -6.0F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(492, 175).addBox(-20.0F, -5.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.2955F, -0.2659F, -2.0864F, 0.6773F, -0.1099F, 0.4105F));

		PartDefinition Tumor_r81 = BiomassCluster7.addOrReplaceChild("Tumor_r81", CubeListBuilder.create().texOffs(372, 316).addBox(-20.4002F, -21.2043F, 2.0475F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.2224F, 11.5735F, 3.4418F, 1.0472F, 0.2182F, 0.0F));

		PartDefinition BiomassCluster8 = BiomassClusters1.addOrReplaceChild("BiomassCluster8", CubeListBuilder.create().texOffs(180, 0).addBox(-8.0F, -8.0F, -8.0F, 16.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.125F, -5.875F, -8.125F, 0.3282F, -0.1329F, 0.3956F));

		PartDefinition Tumor_r82 = BiomassCluster8.addOrReplaceChild("Tumor_r82", CubeListBuilder.create().texOffs(428, 91).addBox(-7.5F, -8.5F, -23.5F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(494, 78).addBox(-3.5F, -4.5F, -6.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5079F, 4.8039F, 8.1044F, 0.3596F, 0.4257F, 0.6019F));

		PartDefinition Tumor_r83 = BiomassCluster8.addOrReplaceChild("Tumor_r83", CubeListBuilder.create().texOffs(180, 443).addBox(-9.0F, 1.0F, 4.0F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(192, 375).addBox(-18.0F, 6.0F, -6.0F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(494, 62).addBox(-20.0F, -5.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.2955F, -0.2659F, -2.0864F, 0.6773F, -0.1099F, 0.4105F));

		PartDefinition Tumor_r84 = BiomassCluster8.addOrReplaceChild("Tumor_r84", CubeListBuilder.create().texOffs(144, 375).addBox(-20.4002F, -21.2043F, 2.0475F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.2224F, 11.5735F, 3.4418F, 1.0472F, 0.2182F, 0.0F));

		PartDefinition BrainClusters1 = MainBody.addOrReplaceChild("BrainClusters1", CubeListBuilder.create(), PartPose.offset(1.3009F, -16.1709F, 2.2627F));

		PartDefinition Brains = BrainClusters1.addOrReplaceChild("Brains", CubeListBuilder.create(), PartPose.offsetAndRotation(20.25F, -1.5F, -1.25F, -1.3963F, 0.0F, 1.3963F));

		PartDefinition FrontBrains = Brains.addOrReplaceChild("FrontBrains", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2708F, -8.6449F, 4.9101F, 0.0873F, 0.0F, 0.0F));

		PartDefinition Brain11 = FrontBrains.addOrReplaceChild("Brain11", CubeListBuilder.create().texOffs(550, 0).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(596, 611).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(22, 612).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-1.3004F, -3.888F, -1.8759F, 1.4111F, -0.122F, -0.0483F));

		PartDefinition FrontBrains2 = Brains.addOrReplaceChild("FrontBrains2", CubeListBuilder.create(), PartPose.offset(-0.2708F, 8.6449F, 1.0899F));

		PartDefinition Brain6 = FrontBrains2.addOrReplaceChild("Brain6", CubeListBuilder.create().texOffs(166, 550).addBox(-2.6667F, -5.0F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(612, 236).addBox(0.8333F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(292, 612).addBox(-3.6667F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-8.2852F, 3.2074F, -1.3386F, 1.3526F, 0.0F, -0.1309F));

		PartDefinition Brain8 = FrontBrains2.addOrReplaceChild("Brain8", CubeListBuilder.create().texOffs(550, 203).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(438, 612).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(72, 613).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-0.7589F, -1.2382F, -1.5334F, 1.4111F, -0.122F, -0.0483F));

		PartDefinition Brain9 = FrontBrains2.addOrReplaceChild("Brain9", CubeListBuilder.create().texOffs(112, 565).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(640, 597).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(234, 613).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(7.8355F, 2.5346F, -1.8309F, 1.4699F, -0.3751F, -0.193F));

		PartDefinition Brain10 = FrontBrains2.addOrReplaceChild("Brain10", CubeListBuilder.create().texOffs(392, 362).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(222, 552).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(314, 613).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(8.0169F, -8.2053F, -0.7833F, 1.5231F, -0.0299F, 0.1016F));

		PartDefinition Brain12 = FrontBrains2.addOrReplaceChild("Brain12", CubeListBuilder.create().texOffs(550, 276).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(336, 613).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(44, 614).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-5.8528F, -7.9146F, -0.5413F, 1.1843F, 0.173F, 0.0156F));

		PartDefinition Brains2 = BrainClusters1.addOrReplaceChild("Brains2", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.75F, -1.5F, 2.75F, 1.7395F, -0.045F, 1.6543F));

		PartDefinition FrontBrains3 = Brains2.addOrReplaceChild("FrontBrains3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2708F, -8.6449F, 4.9101F, 0.0873F, 0.0F, 0.0F));

		PartDefinition Brain13 = FrontBrains3.addOrReplaceChild("Brain13", CubeListBuilder.create().texOffs(550, 289).addBox(-2.6667F, -5.0F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(614, 82).addBox(0.8333F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(94, 614).addBox(-3.6667F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-8.8268F, 0.5576F, -1.6811F, 1.3526F, 0.0F, -0.1309F));

		PartDefinition Brain16 = FrontBrains3.addOrReplaceChild("Brain16", CubeListBuilder.create().texOffs(0, 551).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(116, 614).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(138, 614).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(7.294F, -0.1152F, -2.1734F, 1.4699F, -0.3751F, -0.193F));

		PartDefinition Brain17 = FrontBrains3.addOrReplaceChild("Brain17", CubeListBuilder.create().texOffs(28, 551).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(616, 249).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(460, 617).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(3.4754F, -10.8551F, -1.1258F, 1.5231F, -0.0299F, 0.1016F));

		PartDefinition Brain22 = FrontBrains3.addOrReplaceChild("Brain22", CubeListBuilder.create().texOffs(260, 551).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 618).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(212, 618).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-12.3943F, -4.5644F, -0.8838F, 1.1133F, 0.5723F, -0.1751F));

		PartDefinition FrontBrains4 = Brains2.addOrReplaceChild("FrontBrains4", CubeListBuilder.create(), PartPose.offset(-0.2708F, 8.6449F, 1.0899F));

		PartDefinition Brain29 = FrontBrains4.addOrReplaceChild("Brain29", CubeListBuilder.create().texOffs(288, 551).addBox(-2.6667F, -5.0F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(358, 618).addBox(0.8333F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(404, 618).addBox(-3.6667F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-8.2852F, 3.2074F, -1.3386F, 1.3526F, 0.0F, -0.1309F));

		PartDefinition Brain30 = FrontBrains4.addOrReplaceChild("Brain30", CubeListBuilder.create().texOffs(316, 551).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(518, 618).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(540, 618).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.4941F, 5.8741F, -3.803F, 1.3413F, 0.088F, 0.0878F));

		PartDefinition Brain32 = FrontBrains4.addOrReplaceChild("Brain32", CubeListBuilder.create().texOffs(344, 551).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(618, 558).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(618, 602).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(7.8355F, 2.5346F, -1.8309F, 1.4699F, -0.3751F, -0.193F));

		PartDefinition Brain33 = FrontBrains4.addOrReplaceChild("Brain33", CubeListBuilder.create().texOffs(372, 551).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(618, 615).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(380, 619).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(4.0169F, -8.2053F, -3.7833F, 1.5231F, -0.0299F, 0.1016F));

		PartDefinition Brain34 = FrontBrains4.addOrReplaceChild("Brain34", CubeListBuilder.create().texOffs(90, 552).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(620, 23).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(620, 36).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-5.8528F, -7.9146F, -0.5413F, 1.1843F, 0.173F, 0.0156F));

		PartDefinition Brain35 = FrontBrains4.addOrReplaceChild("Brain35", CubeListBuilder.create().texOffs(552, 110).addBox(-2.6667F, -5.0F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(160, 620).addBox(0.8333F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(182, 620).addBox(-3.6667F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-15.2852F, 3.2074F, 5.6614F, 1.3526F, 0.0F, -0.1309F));

		PartDefinition Brains3 = BrainClusters1.addOrReplaceChild("Brains3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.25F, 1.5F, 19.75F, -2.9293F, -0.045F, 1.6543F));

		PartDefinition FrontBrains5 = Brains3.addOrReplaceChild("FrontBrains5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2708F, -8.6449F, 4.9101F, 0.0873F, 0.0F, 0.0F));

		PartDefinition Brain37 = FrontBrains5.addOrReplaceChild("Brain37", CubeListBuilder.create().texOffs(118, 552).addBox(-2.6667F, -5.0F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(620, 321).addBox(0.8333F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(620, 361).addBox(-3.6667F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-8.8268F, 0.5576F, -1.6812F, 1.3526F, 0.0F, -0.1309F));

		PartDefinition Brain39 = FrontBrains5.addOrReplaceChild("Brain39", CubeListBuilder.create().texOffs(552, 123).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(620, 388).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(620, 401).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-1.3004F, -3.888F, -1.8759F, 1.4111F, -0.122F, -0.0483F));

		PartDefinition Brain43 = FrontBrains5.addOrReplaceChild("Brain43", CubeListBuilder.create().texOffs(552, 136).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(620, 473).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(620, 486).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-12.3943F, -4.5644F, -0.8838F, 1.1133F, 0.5723F, -0.1751F));

		PartDefinition FrontBrains6 = Brains3.addOrReplaceChild("FrontBrains6", CubeListBuilder.create(), PartPose.offset(-0.2708F, 8.6449F, 1.0899F));

		PartDefinition Brain49 = FrontBrains6.addOrReplaceChild("Brain49", CubeListBuilder.create().texOffs(194, 552).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(620, 499).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(620, 512).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-0.7589F, -1.2382F, -1.5334F, 1.4111F, -0.122F, -0.0483F));

		PartDefinition Brain51 = FrontBrains6.addOrReplaceChild("Brain51", CubeListBuilder.create().texOffs(554, 149).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(620, 525).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(620, 571).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(4.0169F, -8.2053F, -0.7833F, 1.5231F, -0.0299F, 0.1016F));

		PartDefinition Brain52 = FrontBrains6.addOrReplaceChild("Brain52", CubeListBuilder.create().texOffs(554, 162).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(622, 49).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(622, 62).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-5.8528F, -7.9146F, -0.5413F, 1.1843F, 0.173F, 0.0156F));

		PartDefinition Brain53 = FrontBrains6.addOrReplaceChild("Brain53", CubeListBuilder.create().texOffs(554, 175).addBox(-2.6667F, -5.0F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(622, 133).addBox(0.8333F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(622, 146).addBox(-3.6667F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-15.2852F, 3.2074F, 5.6614F, 1.3526F, 0.0F, -0.1309F));

		PartDefinition Brains4 = BrainClusters1.addOrReplaceChild("Brains4", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.75F, 1.5F, -21.25F, 0.0814F, -0.045F, 1.6543F));

		PartDefinition FrontBrains7 = Brains4.addOrReplaceChild("FrontBrains7", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2708F, -8.6449F, 4.9101F, 0.0873F, 0.0F, 0.0F));

		PartDefinition Brain58 = FrontBrains7.addOrReplaceChild("Brain58", CubeListBuilder.create().texOffs(554, 216).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(622, 159).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(622, 211).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(7.294F, -0.1152F, -2.1734F, 1.4699F, -0.3751F, -0.193F));

		PartDefinition Brain59 = FrontBrains7.addOrReplaceChild("Brain59", CubeListBuilder.create().texOffs(554, 229).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(622, 308).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(624, 113).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(3.4754F, -10.8551F, -1.1258F, 1.5231F, -0.0299F, 0.1016F));

		PartDefinition Brain61 = FrontBrains7.addOrReplaceChild("Brain61", CubeListBuilder.create().texOffs(174, 565).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(640, 610).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(618, 641).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-12.3943F, -4.5644F, -0.8838F, 1.1133F, 0.5723F, -0.1751F));

		PartDefinition FrontBrains8 = Brains4.addOrReplaceChild("FrontBrains8", CubeListBuilder.create(), PartPose.offset(-0.2708F, 8.6449F, 1.0899F));

		PartDefinition Brain65 = FrontBrains8.addOrReplaceChild("Brain65", CubeListBuilder.create().texOffs(554, 372).addBox(-2.6667F, -5.0F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(624, 172).addBox(0.8333F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(624, 185).addBox(-3.6667F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-8.2852F, 1.2074F, 1.6614F, 1.3526F, 0.0F, -0.1309F));

		PartDefinition Brain68 = FrontBrains8.addOrReplaceChild("Brain68", CubeListBuilder.create().texOffs(554, 385).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(256, 624).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(624, 374).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(7.8355F, 2.5346F, -1.8309F, 1.4699F, -0.3751F, -0.193F));

		PartDefinition Brain69 = FrontBrains8.addOrReplaceChild("Brain69", CubeListBuilder.create().texOffs(554, 500).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(624, 414).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(624, 427).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(4.0169F, -8.2053F, -0.7833F, 1.5231F, -0.0299F, 0.1016F));

		PartDefinition Brain70 = FrontBrains8.addOrReplaceChild("Brain70", CubeListBuilder.create().texOffs(510, 554).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(624, 440).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(482, 624).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-5.8528F, -7.9146F, -0.5413F, 1.1843F, 0.173F, 0.0156F));

		PartDefinition BodyCorpse1 = MainBody.addOrReplaceChild("BodyCorpse1", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.1294F, -29.5497F, -15.6889F, 0.3587F, 1.0075F, -0.7171F));

		PartDefinition Leg_r28 = BodyCorpse1.addOrReplaceChild("Leg_r28", CubeListBuilder.create().texOffs(460, 264).addBox(-1.5F, -4.75F, 0.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4366F, 9.2068F, 1.7609F, 0.3488F, 0.0149F, -0.041F));

		PartDefinition Leg_r29 = BodyCorpse1.addOrReplaceChild("Leg_r29", CubeListBuilder.create().texOffs(284, 230).addBox(-1.7242F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.523F, 5.0385F, -2.4364F, -0.218F, -0.0094F, -0.0426F));

		PartDefinition Arm_r34 = BodyCorpse1.addOrReplaceChild("Arm_r34", CubeListBuilder.create().texOffs(480, 568).addBox(-2.164F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2343F, -6.4446F, 2.8873F, 0.7665F, -0.1875F, -0.2367F));

		PartDefinition Head_r16 = BodyCorpse1.addOrReplaceChild("Head_r16", CubeListBuilder.create().texOffs(224, 505).addBox(-4.0F, -2.5F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9375F, -9.5286F, -3.4826F, 0.2921F, 0.0905F, 0.2751F));

		PartDefinition TorsoTop_r25 = BodyCorpse1.addOrReplaceChild("TorsoTop_r25", CubeListBuilder.create().texOffs(280, 577).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0056F, -0.6602F, -0.6864F, 0.2921F, 0.0905F, -0.2921F));

		PartDefinition TorsoBase_r25 = BodyCorpse1.addOrReplaceChild("TorsoBase_r25", CubeListBuilder.create().texOffs(520, 223).addBox(-0.5F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4944F, 3.3398F, -0.1864F, 0.0F, 0.0F, -0.3927F));

		PartDefinition BodyCorpse2 = MainBody.addOrReplaceChild("BodyCorpse2", CubeListBuilder.create(), PartPose.offsetAndRotation(19.3456F, -28.0992F, 11.9159F, 0.2808F, 0.5505F, 1.7691F));

		PartDefinition Arm_r35 = BodyCorpse2.addOrReplaceChild("Arm_r35", CubeListBuilder.create().texOffs(226, 652).addBox(-0.3011F, -1.6115F, -0.7522F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.646F, -4.1312F, -0.386F, -2.2241F, -0.6937F, -0.6672F));

		PartDefinition Arm_r36 = BodyCorpse2.addOrReplaceChild("Arm_r36", CubeListBuilder.create().texOffs(146, 552).addBox(-2.0166F, -1.7605F, -0.99F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5131F, -1.9503F, -6.5947F, -1.115F, -0.8865F, -0.2058F));

		PartDefinition TorsoBottom_r7 = BodyCorpse2.addOrReplaceChild("TorsoBottom_r7", CubeListBuilder.create().texOffs(248, 662).addBox(0.6473F, -0.2111F, -1.0111F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0681F, 2.8735F, 0.4794F, -0.452F, -1.4447F, -1.2856F));

		PartDefinition TorsoBottom_r8 = BodyCorpse2.addOrReplaceChild("TorsoBottom_r8", CubeListBuilder.create().texOffs(638, 13).addBox(-3.5F, -1.0F, -3.5F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7059F, 0.6936F, 2.4626F, -0.7071F, -0.6554F, -0.1855F));

		PartDefinition TorsoTop_r26 = BodyCorpse2.addOrReplaceChild("TorsoTop_r26", CubeListBuilder.create().texOffs(596, 182).addBox(-4.0F, -2.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2725F, -2.0046F, -1.9926F, -0.358F, -0.6554F, -0.1855F));

		PartDefinition WhiteTendrilStart4 = MainBody.addOrReplaceChild("WhiteTendrilStart4", CubeListBuilder.create(), PartPose.offsetAndRotation(-17.3816F, -18.233F, -8.6075F, 0.0F, 0.0F, -0.8727F));

		PartDefinition RootSeg_r1 = WhiteTendrilStart4.addOrReplaceChild("RootSeg_r1", CubeListBuilder.create().texOffs(1004, 0).addBox(-2.5F, -6.0F, -2.25F, 5.0F, 12.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 3.1416F, 0.0F, 0.0F));

		PartDefinition WhiteTendril11 = WhiteTendrilStart4.addOrReplaceChild("WhiteTendril11", CubeListBuilder.create().texOffs(1008, 17).addBox(-2.0F, -13.0F, -2.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, -12.0F, -0.25F, 0.0F, 0.0F, 0.48F));

		PartDefinition WhiteTendril12 = WhiteTendril11.addOrReplaceChild("WhiteTendril12", CubeListBuilder.create().texOffs(1016, 39).addBox(-1.0F, -14.0F, -1.0F, 2.0F, 16.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.5236F));

		PartDefinition WhiteTendril13 = WhiteTendril12.addOrReplaceChild("WhiteTendril13", CubeListBuilder.create().texOffs(1020, 58).addBox(-0.5F, -13.0F, -0.5F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.6109F));

		PartDefinition WhiteTendrilStart5 = MainBody.addOrReplaceChild("WhiteTendrilStart5", CubeListBuilder.create(), PartPose.offsetAndRotation(14.6184F, -13.233F, 16.3925F, -0.8779F, -0.4557F, 1.2205F));

		PartDefinition RootSeg_r2 = WhiteTendrilStart5.addOrReplaceChild("RootSeg_r2", CubeListBuilder.create().texOffs(1004, 0).addBox(-2.5F, -6.0F, -2.25F, 5.0F, 12.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 3.1416F, 0.0F, 0.0F));

		PartDefinition WhiteTendril14 = WhiteTendrilStart5.addOrReplaceChild("WhiteTendril14", CubeListBuilder.create().texOffs(1008, 17).addBox(-2.0F, -13.0F, -2.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, -12.0F, -0.25F, 0.0F, 0.0F, -0.5236F));

		PartDefinition WhiteTendril15 = WhiteTendril14.addOrReplaceChild("WhiteTendril15", CubeListBuilder.create().texOffs(1016, 39).addBox(-1.0F, -14.0F, -1.0F, 2.0F, 16.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, -0.5236F));

		PartDefinition WhiteTendril16 = WhiteTendril15.addOrReplaceChild("WhiteTendril16", CubeListBuilder.create().texOffs(1020, 58).addBox(-0.5F, -13.0F, -0.5F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, -0.3491F));

		PartDefinition VigilEye1 = MainBody.addOrReplaceChild("VigilEye1", CubeListBuilder.create().texOffs(304, 503).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.1999F, -35.1342F, -8.672F, -0.1013F, -0.3592F, 0.1946F));

		PartDefinition Pupil1 = VigilEye1.addOrReplaceChild("Pupil1", CubeListBuilder.create().texOffs(458, 85).addBox(-2.5F, -2.5F, -0.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition MainBody2 = MainBody.addOrReplaceChild("MainBody2", CubeListBuilder.create(), PartPose.offset(0.0F, -35.0F, 4.0F));

		PartDefinition Biomass_r2 = MainBody2.addOrReplaceChild("Biomass_r2", CubeListBuilder.create().texOffs(212, 101).addBox(-9.0F, -3.0F, -8.5F, 18.0F, 6.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1923F, -15.9599F, 2.828F, -0.1309F, 0.0F, 0.0F));

		PartDefinition Biomass_r3 = MainBody2.addOrReplaceChild("Biomass_r3", CubeListBuilder.create().texOffs(0, 66).addBox(-10.0F, -8.0F, -10.5F, 20.0F, 16.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1923F, -6.9599F, 0.828F, -0.1745F, 0.0F, 0.0F));

		PartDefinition BiomassClusters2 = MainBody2.addOrReplaceChild("BiomassClusters2", CubeListBuilder.create(), PartPose.offset(0.9874F, -5.5212F, 0.7703F));

		PartDefinition BiomassCluster9 = BiomassClusters2.addOrReplaceChild("BiomassCluster9", CubeListBuilder.create().texOffs(128, 205).addBox(-8.0F, -8.0F, -8.0F, 16.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6667F, 1.6667F, 5.6667F, 0.3282F, -0.1329F, 0.3956F));

		PartDefinition Tumor_r85 = BiomassCluster9.addOrReplaceChild("Tumor_r85", CubeListBuilder.create().texOffs(428, 170).addBox(-7.5F, -8.5F, -23.5F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(496, 324).addBox(-3.5F, -4.5F, -6.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5079F, 4.8039F, 8.1044F, 0.3596F, 0.4257F, 0.6019F));

		PartDefinition Tumor_r86 = BiomassCluster9.addOrReplaceChild("Tumor_r86", CubeListBuilder.create().texOffs(216, 443).addBox(-9.0F, 1.0F, 4.0F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(288, 375).addBox(-18.0F, 6.0F, -6.0F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(432, 495).addBox(-20.0F, -5.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.2955F, -0.2659F, -2.0864F, 0.6773F, -0.1099F, 0.4105F));

		PartDefinition Tumor_r87 = BiomassCluster9.addOrReplaceChild("Tumor_r87", CubeListBuilder.create().texOffs(240, 375).addBox(-20.4002F, -21.2043F, 2.0474F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.2224F, 11.5735F, 3.4418F, 1.0472F, 0.2182F, 0.0F));

		PartDefinition BiomassCluster10 = BiomassClusters2.addOrReplaceChild("BiomassCluster10", CubeListBuilder.create().texOffs(192, 205).addBox(-8.0F, -8.0F, -8.0F, 16.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.3333F, 3.6667F, -2.3333F, 2.1219F, 1.1864F, 2.597F));

		PartDefinition Tumor_r88 = BiomassCluster10.addOrReplaceChild("Tumor_r88", CubeListBuilder.create().texOffs(428, 190).addBox(-7.5F, -8.5F, -23.5F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(496, 356).addBox(-3.5F, -4.5F, -6.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5079F, 4.8039F, 8.1044F, 0.3596F, 0.4257F, 0.6019F));

		PartDefinition Tumor_r89 = BiomassCluster10.addOrReplaceChild("Tumor_r89", CubeListBuilder.create().texOffs(252, 443).addBox(-9.0F, 1.0F, 4.0F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(0, 377).addBox(-18.0F, 6.0F, -6.0F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(496, 340).addBox(-20.0F, -5.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.2955F, -0.2659F, -2.0864F, 0.6773F, -0.1099F, 0.4105F));

		PartDefinition Tumor_r90 = BiomassCluster10.addOrReplaceChild("Tumor_r90", CubeListBuilder.create().texOffs(336, 375).addBox(-20.4002F, -21.2043F, 2.0475F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.2224F, 11.5735F, 3.4418F, 1.0472F, 0.2182F, 0.0F));

		PartDefinition BiomassCluster11 = BiomassClusters2.addOrReplaceChild("BiomassCluster11", CubeListBuilder.create().texOffs(206, 136).addBox(-8.0F, -8.0F, -8.0F, 16.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6667F, -5.3333F, -3.3333F, 0.1014F, -0.6507F, -0.095F));

		PartDefinition Tumor_r91 = BiomassCluster11.addOrReplaceChild("Tumor_r91", CubeListBuilder.create().texOffs(428, 421).addBox(-7.5F, -8.5F, -23.5F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(368, 503).addBox(-3.5F, -4.5F, -6.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5079F, 4.8039F, 8.1044F, 0.3596F, 0.4257F, 0.6019F));

		PartDefinition Tumor_r92 = BiomassCluster11.addOrReplaceChild("Tumor_r92", CubeListBuilder.create().texOffs(448, 382).addBox(-9.0F, 1.0F, 4.0F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(378, 140).addBox(-18.0F, 6.0F, -6.0F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(498, 263).addBox(-20.0F, -5.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.2955F, -0.2659F, -2.0864F, 0.6773F, -0.1099F, 0.4105F));

		PartDefinition Tumor_r93 = BiomassCluster11.addOrReplaceChild("Tumor_r93", CubeListBuilder.create().texOffs(48, 377).addBox(-20.4002F, -21.2043F, 2.0474F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.2224F, 11.5735F, 3.4418F, 1.0472F, 0.2182F, 0.0F));

		PartDefinition BrainClusters2 = MainBody2.addOrReplaceChild("BrainClusters2", CubeListBuilder.create(), PartPose.offset(1.0509F, -3.1709F, 1.2627F));

		PartDefinition Brains5 = BrainClusters2.addOrReplaceChild("Brains5", CubeListBuilder.create(), PartPose.offsetAndRotation(13.5F, -1.5F, 0.75F, -1.4042F, -0.0522F, 1.6973F));

		PartDefinition FrontBrains9 = Brains5.addOrReplaceChild("FrontBrains9", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2708F, -5.6449F, 0.9101F, 0.0873F, 0.0F, 0.0F));

		PartDefinition Brain3 = FrontBrains9.addOrReplaceChild("Brain3", CubeListBuilder.create().texOffs(554, 513).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(562, 624).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(584, 624).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-0.0474F, 3.2243F, -4.1456F, 1.3413F, 0.088F, 0.0878F));

		PartDefinition Brain4 = FrontBrains9.addOrReplaceChild("Brain4", CubeListBuilder.create().texOffs(554, 526).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(22, 625).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(278, 625).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.6996F, -3.888F, 0.1241F, 1.4111F, -0.122F, -0.0483F));

		PartDefinition FrontBrains10 = Brains5.addOrReplaceChild("FrontBrains10", CubeListBuilder.create(), PartPose.offset(-0.2708F, 8.6449F, 1.0899F));

		PartDefinition Brain7 = FrontBrains10.addOrReplaceChild("Brain7", CubeListBuilder.create().texOffs(554, 539).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(426, 625).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(66, 626).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2411F, -1.2382F, -0.5334F, 1.4111F, -0.122F, -0.0483F));

		PartDefinition Brains6 = BrainClusters2.addOrReplaceChild("Brains6", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.5F, -1.5F, -0.25F, 1.7395F, -0.045F, 1.6543F));

		PartDefinition FrontBrains11 = Brains6.addOrReplaceChild("FrontBrains11", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2708F, -3.6449F, 4.9101F, 0.0873F, 0.0F, 0.0F));

		PartDefinition Brain21 = FrontBrains11.addOrReplaceChild("Brain21", CubeListBuilder.create().texOffs(554, 552).addBox(-2.6667F, -5.0F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(234, 626).addBox(0.8333F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(626, 275).addBox(-3.6667F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-8.8268F, 0.5576F, -1.6811F, 1.3526F, 0.0F, -0.1309F));

		PartDefinition Brain23 = FrontBrains11.addOrReplaceChild("Brain23", CubeListBuilder.create().texOffs(438, 555).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(300, 626).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(322, 626).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-1.3004F, -3.888F, -1.8759F, 1.4111F, -0.122F, -0.0483F));

		PartDefinition Brain24 = FrontBrains11.addOrReplaceChild("Brain24", CubeListBuilder.create().texOffs(466, 555).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(626, 584).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(44, 627).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(7.294F, -0.1152F, -2.1734F, 1.4699F, -0.3751F, -0.193F));

		PartDefinition Brain25 = FrontBrains11.addOrReplaceChild("Brain25", CubeListBuilder.create().texOffs(556, 13).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(88, 627).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(110, 627).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(3.4754F, -10.8551F, -1.1258F, 0.0395F, -0.0299F, 0.1016F));

		PartDefinition FrontBrains12 = Brains6.addOrReplaceChild("FrontBrains12", CubeListBuilder.create(), PartPose.offset(-0.2708F, 2.6449F, 3.0899F));

		PartDefinition Brain28 = FrontBrains12.addOrReplaceChild("Brain28", CubeListBuilder.create().texOffs(556, 61).addBox(-2.6667F, -5.0F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(132, 627).addBox(0.8333F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(628, 334).addBox(-3.6667F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-8.2852F, 4.2074F, -1.3386F, 1.3526F, 0.0F, -0.1309F));

		PartDefinition Brain31 = FrontBrains12.addOrReplaceChild("Brain31", CubeListBuilder.create().texOffs(556, 74).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(628, 347).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(628, 538).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.4941F, 5.8741F, -3.803F, 1.3413F, 0.088F, 0.0878F));

		PartDefinition Brain36 = FrontBrains12.addOrReplaceChild("Brain36", CubeListBuilder.create().texOffs(400, 556).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(606, 628).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(628, 628).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(7.8355F, 2.5346F, -1.8309F, 1.4699F, -0.3751F, -0.193F));

		PartDefinition Brain38 = FrontBrains12.addOrReplaceChild("Brain38", CubeListBuilder.create().texOffs(558, 302).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(630, 198).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(630, 262).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(4.0169F, -8.2053F, -4.7833F, 1.5231F, -0.0299F, 0.1016F));

		PartDefinition Brain41 = FrontBrains12.addOrReplaceChild("Brain41", CubeListBuilder.create().texOffs(558, 353).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(448, 630).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(0, 631).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-5.8528F, -7.9146F, -0.5413F, 1.1843F, 0.173F, 0.0156F));

		PartDefinition Brains7 = BrainClusters2.addOrReplaceChild("Brains7", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, 1.5F, 12.75F, -2.9293F, -0.045F, 1.6543F));

		PartDefinition FrontBrains13 = Brains7.addOrReplaceChild("FrontBrains13", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2708F, -8.6449F, 4.9101F, 0.0873F, 0.0F, 0.0F));

		PartDefinition Brain44 = FrontBrains13.addOrReplaceChild("Brain44", CubeListBuilder.create().texOffs(560, 242).addBox(-2.6667F, -5.0F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(204, 631).addBox(0.8333F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(344, 631).addBox(-3.6667F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-8.8268F, 1.5576F, -0.6812F, 1.3526F, 0.0F, -0.1309F));

		PartDefinition FrontBrains14 = Brains7.addOrReplaceChild("FrontBrains14", CubeListBuilder.create(), PartPose.offset(-0.2708F, 8.6449F, 1.0899F));

		PartDefinition Brain54 = FrontBrains14.addOrReplaceChild("Brain54", CubeListBuilder.create().texOffs(562, 87).addBox(-2.6667F, -5.0F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(402, 631).addBox(0.8333F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(504, 631).addBox(-3.6667F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-8.2852F, 3.2074F, 2.6614F, 1.3526F, 0.0F, -0.1309F));

		PartDefinition Brain56 = FrontBrains14.addOrReplaceChild("Brain56", CubeListBuilder.create().texOffs(536, 48).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(598, 321).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(598, 366).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-0.7589F, -1.2382F, -1.5334F, 1.4111F, -0.122F, -0.0483F));

		PartDefinition Brain62 = FrontBrains14.addOrReplaceChild("Brain62", CubeListBuilder.create().texOffs(510, 541).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(598, 493).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(598, 506).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(4.0169F, -8.2053F, -0.7833F, 1.5231F, -0.0299F, 0.1016F));

		PartDefinition Brains8 = BrainClusters2.addOrReplaceChild("Brains8", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.5F, 1.5F, -13.25F, 0.0814F, -0.045F, 1.6543F));

		PartDefinition FrontBrains15 = Brains8.addOrReplaceChild("FrontBrains15", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2708F, -8.6449F, 4.9101F, 0.0873F, 0.0F, 0.0F));

		PartDefinition Brain75 = FrontBrains15.addOrReplaceChild("Brain75", CubeListBuilder.create().texOffs(562, 255).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(526, 631).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(632, 288).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-12.3943F, -4.5644F, 2.1162F, 1.1133F, 0.5723F, -0.1751F));

		PartDefinition FrontBrains16 = Brains8.addOrReplaceChild("FrontBrains16", CubeListBuilder.create(), PartPose.offset(-0.2708F, 8.6449F, 1.0899F));

		PartDefinition Brain79 = FrontBrains16.addOrReplaceChild("Brain79", CubeListBuilder.create().texOffs(146, 563).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(366, 632).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(154, 633).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(4.0169F, -8.2053F, -0.7833F, 1.5231F, -0.0299F, 0.1016F));

		PartDefinition Brain80 = FrontBrains16.addOrReplaceChild("Brain80", CubeListBuilder.create().texOffs(0, 564).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(176, 633).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(634, 95).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-5.8528F, -7.9146F, -0.5413F, 1.1843F, 0.173F, 0.0156F));

		PartDefinition BodyCorpse3 = MainBody2.addOrReplaceChild("BodyCorpse3", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.3296F, -9.0787F, -1.1834F, -1.6167F, -0.1681F, 0.1746F));

		PartDefinition Leg_r30 = BodyCorpse3.addOrReplaceChild("Leg_r30", CubeListBuilder.create().texOffs(244, 520).addBox(-1.3621F, -0.8419F, -1.5864F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9811F, 3.3188F, 2.2192F, -0.0397F, -0.0241F, -0.177F));

		PartDefinition Leg_r31 = BodyCorpse3.addOrReplaceChild("Leg_r31", CubeListBuilder.create().texOffs(426, 618).addBox(-1.2758F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3509F, 3.5693F, -2.59F, -0.2132F, -0.0469F, -0.2132F));

		PartDefinition Arm_r37 = BodyCorpse3.addOrReplaceChild("Arm_r37", CubeListBuilder.create().texOffs(572, 343).addBox(-0.836F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6563F, -7.9138F, 2.7336F, 2.007F, 0.9774F, 0.5593F));

		PartDefinition TorsoTop_r27 = BodyCorpse3.addOrReplaceChild("TorsoTop_r27", CubeListBuilder.create().texOffs(582, 546).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5723F, -2.1293F, -0.84F, 0.2921F, -0.0905F, 0.2921F));

		PartDefinition TorsoBase_r26 = BodyCorpse3.addOrReplaceChild("TorsoBase_r26", CubeListBuilder.create().texOffs(570, 662).addBox(-1.75F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0723F, 1.8707F, -0.34F, 0.0411F, -0.3027F, 0.2555F));

		PartDefinition BodyCorpse4 = MainBody2.addOrReplaceChild("BodyCorpse4", CubeListBuilder.create(), PartPose.offsetAndRotation(3.0068F, -4.1832F, 16.8547F, 1.3384F, -0.2681F, -2.4514F));

		PartDefinition Arm_r38 = BodyCorpse4.addOrReplaceChild("Arm_r38", CubeListBuilder.create().texOffs(662, 593).addBox(-2.6989F, -1.3885F, -0.7522F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8535F, 3.7274F, 0.0834F, 0.6097F, 0.6937F, -0.6672F));

		PartDefinition Arm_r39 = BodyCorpse4.addOrReplaceChild("Arm_r39", CubeListBuilder.create().texOffs(482, 667).addBox(-0.9834F, -1.2395F, -0.99F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3056F, 1.5465F, -6.1253F, -2.845F, -0.717F, 2.6241F));

		PartDefinition TorsoTop_r28 = BodyCorpse4.addOrReplaceChild("TorsoTop_r28", CubeListBuilder.create().texOffs(590, 662).addBox(-3.6473F, -2.7889F, -1.0111F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.8607F, -3.2773F, 0.9489F, -0.0861F, 0.9302F, -0.937F));

		PartDefinition TorsoTop_r29 = BodyCorpse4.addOrReplaceChild("TorsoTop_r29", CubeListBuilder.create().texOffs(638, 250).addBox(-3.5F, -2.0F, -3.5F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4985F, -1.0974F, 2.9321F, 0.7071F, 0.6554F, -0.1855F));

		PartDefinition TorsoBottom_r9 = BodyCorpse4.addOrReplaceChild("TorsoBottom_r9", CubeListBuilder.create().texOffs(596, 192).addBox(-4.0F, -2.0F, -3.0F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4799F, 1.6008F, -1.5231F, 0.358F, 0.6554F, -0.1855F));

		PartDefinition WhiteTendrilStart6 = MainBody2.addOrReplaceChild("WhiteTendrilStart6", CubeListBuilder.create(), PartPose.offsetAndRotation(7.6184F, -5.233F, -11.6075F, 0.8727F, -0.3927F, 0.0F));

		PartDefinition RootSeg_r3 = WhiteTendrilStart6.addOrReplaceChild("RootSeg_r3", CubeListBuilder.create().texOffs(1004, 0).addBox(-2.5F, -6.0F, -2.25F, 5.0F, 12.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 3.1416F, 0.0F, 0.0F));

		PartDefinition WhiteTendril17 = WhiteTendrilStart6.addOrReplaceChild("WhiteTendril17", CubeListBuilder.create().texOffs(1008, 17).addBox(-2.0F, -13.0F, -2.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, -12.0F, -0.25F, -0.1745F, 0.0F, 0.0F));

		PartDefinition WhiteTendril18 = WhiteTendril17.addOrReplaceChild("WhiteTendril18", CubeListBuilder.create().texOffs(1016, 39).addBox(-1.0F, -14.0F, -1.0F, 2.0F, 16.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, -0.5236F, 0.0F, 0.0F));

		PartDefinition WhiteTendril19 = WhiteTendril18.addOrReplaceChild("WhiteTendril19", CubeListBuilder.create().texOffs(1020, 58).addBox(-0.5F, -13.0F, -0.5F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, -0.48F, 0.0F, 0.0F));

		PartDefinition WhiteTendrilStart = MainBody2.addOrReplaceChild("WhiteTendrilStart", CubeListBuilder.create(), PartPose.offsetAndRotation(14.6184F, -8.233F, 3.3925F, -0.3361F, -0.2071F, 1.0388F));

		PartDefinition RootSeg_r4 = WhiteTendrilStart.addOrReplaceChild("RootSeg_r4", CubeListBuilder.create().texOffs(1004, 0).addBox(-2.5F, -6.0F, -2.25F, 5.0F, 12.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 3.1416F, 0.0F, 0.0F));

		PartDefinition WhiteTendril2 = WhiteTendrilStart.addOrReplaceChild("WhiteTendril2", CubeListBuilder.create().texOffs(1008, 17).addBox(-2.0F, -13.0F, -2.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, -12.0F, -0.25F, 0.0F, 0.0F, -0.5672F));

		PartDefinition WhiteTendril3 = WhiteTendril2.addOrReplaceChild("WhiteTendril3", CubeListBuilder.create().texOffs(1016, 39).addBox(-1.0F, -14.0F, -1.0F, 2.0F, 16.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, -0.5672F));

		PartDefinition WhiteTendril4 = WhiteTendril3.addOrReplaceChild("WhiteTendril4", CubeListBuilder.create().texOffs(1020, 58).addBox(-0.5F, -13.0F, -0.5F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.4363F));

		PartDefinition VigilEye2 = MainBody2.addOrReplaceChild("VigilEye2", CubeListBuilder.create().texOffs(272, 503).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.8001F, -13.1342F, -9.672F, -0.3237F, 0.3323F, -0.109F));

		PartDefinition Pupil2 = VigilEye2.addOrReplaceChild("Pupil2", CubeListBuilder.create().texOffs(348, 224).addBox(-2.5F, -2.5F, -0.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition MainBody3 = MainBody2.addOrReplaceChild("MainBody3", CubeListBuilder.create(), PartPose.offset(0.0F, -18.0F, 3.0F));

		PartDefinition Biomass_r4 = MainBody3.addOrReplaceChild("Biomass_r4", CubeListBuilder.create().texOffs(538, 483).addBox(-4.5F, -6.0F, -2.5F, 9.0F, 12.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3077F, -18.9599F, -0.172F, 0.3491F, 0.0F, 0.0F));

		PartDefinition Biomass_r5 = MainBody3.addOrReplaceChild("Biomass_r5", CubeListBuilder.create().texOffs(106, 37).addBox(-6.5F, -8.0F, -6.0F, 13.0F, 16.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3077F, -6.9599F, 0.328F, 0.0436F, 0.0F, 0.0F));

		PartDefinition BiomassClusters3 = MainBody3.addOrReplaceChild("BiomassClusters3", CubeListBuilder.create(), PartPose.offset(-3.3459F, -11.3545F, -5.063F));

		PartDefinition BiomassCluster12 = BiomassClusters3.addOrReplaceChild("BiomassCluster12", CubeListBuilder.create().texOffs(206, 168).addBox(-8.0F, -8.0F, -8.0F, 16.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 6.5F, 3.5F, 0.0931F, 0.5231F, 0.0131F));

		PartDefinition Tumor_r94 = BiomassCluster12.addOrReplaceChild("Tumor_r94", CubeListBuilder.create().texOffs(432, 362).addBox(-7.5F, -8.5F, -23.5F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(500, 94).addBox(-3.5F, -4.5F, -6.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5079F, 4.8039F, 8.1044F, 0.3596F, 0.4257F, 0.6019F));

		PartDefinition Tumor_r95 = BiomassCluster12.addOrReplaceChild("Tumor_r95", CubeListBuilder.create().texOffs(448, 400).addBox(-9.0F, 1.0F, 4.0F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(380, 106).addBox(-18.0F, 6.0F, -6.0F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(400, 503).addBox(-20.0F, -5.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.2955F, -0.2659F, -2.0864F, 0.6773F, -0.1099F, 0.4105F));

		PartDefinition Tumor_r96 = BiomassCluster12.addOrReplaceChild("Tumor_r96", CubeListBuilder.create().texOffs(378, 164).addBox(-20.4002F, -21.2043F, 2.0475F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.2224F, 11.5735F, 3.4418F, 1.0472F, 0.2182F, 0.0F));

		PartDefinition BiomassCluster13 = BiomassClusters3.addOrReplaceChild("BiomassCluster13", CubeListBuilder.create().texOffs(0, 208).addBox(-8.0F, -8.0F, -8.0F, 16.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -6.5F, -3.5F, 0.4297F, 0.0013F, -0.0334F));

		PartDefinition Tumor_r97 = BiomassCluster13.addOrReplaceChild("Tumor_r97", CubeListBuilder.create().texOffs(432, 47).addBox(-7.5F, -8.5F, -23.5F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(500, 477).addBox(-3.5F, -4.5F, -6.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5079F, 4.8039F, 8.1044F, 0.3596F, 0.4257F, 0.6019F));

		PartDefinition Tumor_r98 = BiomassCluster13.addOrReplaceChild("Tumor_r98", CubeListBuilder.create().texOffs(452, 0).addBox(-9.0F, 1.0F, 4.0F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(384, 375).addBox(-18.0F, 6.0F, -6.0F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(500, 461).addBox(-20.0F, -5.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.2955F, -0.2659F, -2.0864F, 0.6773F, -0.1099F, 0.4105F));

		PartDefinition Tumor_r99 = BiomassCluster13.addOrReplaceChild("Tumor_r99", CubeListBuilder.create().texOffs(380, 188).addBox(-20.4002F, -21.2043F, 2.0475F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.2224F, 11.5735F, 3.4418F, 1.0472F, 0.2182F, 0.0F));

		PartDefinition BrainClusters3 = MainBody3.addOrReplaceChild("BrainClusters3", CubeListBuilder.create(), PartPose.offset(-1.9491F, -10.1709F, -4.7373F));

		PartDefinition Brains9 = BrainClusters3.addOrReplaceChild("Brains9", CubeListBuilder.create(), PartPose.offsetAndRotation(13.5F, -1.5F, 0.75F, -1.4042F, -0.0522F, 1.6973F));

		PartDefinition FrontBrains17 = Brains9.addOrReplaceChild("FrontBrains17", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2708F, -5.6449F, 0.9101F, 0.0873F, 0.0F, 0.0F));

		PartDefinition FrontBrains18 = Brains9.addOrReplaceChild("FrontBrains18", CubeListBuilder.create(), PartPose.offset(-0.2708F, 8.6449F, 1.0899F));

		PartDefinition Brain19 = FrontBrains18.addOrReplaceChild("Brain19", CubeListBuilder.create().texOffs(28, 564).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(634, 224).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(598, 519).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.2412F, -1.2382F, -0.5334F, 1.4111F, -0.122F, -0.0483F));

		PartDefinition Brain26 = FrontBrains18.addOrReplaceChild("Brain26", CubeListBuilder.create().texOffs(564, 48).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(636, 75).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(636, 453).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-5.8528F, -7.9146F, 2.4587F, 1.1843F, 0.173F, 0.0156F));

		PartDefinition Brains10 = BrainClusters3.addOrReplaceChild("Brains10", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.5F, -1.5F, -0.25F, 1.7395F, -0.045F, 1.6543F));

		PartDefinition FrontBrains19 = Brains10.addOrReplaceChild("FrontBrains19", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2708F, -3.6449F, 4.9101F, 0.0873F, 0.0F, 0.0F));

		PartDefinition Brain27 = FrontBrains19.addOrReplaceChild("Brain27", CubeListBuilder.create().texOffs(260, 564).addBox(-2.6667F, -5.0F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(256, 637).addBox(0.8333F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(470, 637).addBox(-3.6667F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-8.8268F, 0.5576F, -1.6811F, 1.3526F, 0.0F, -0.1309F));

		PartDefinition Brain42 = FrontBrains19.addOrReplaceChild("Brain42", CubeListBuilder.create().texOffs(288, 564).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(548, 637).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(570, 637).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-1.3004F, -3.888F, -1.8759F, 1.4111F, -0.122F, -0.0483F));

		PartDefinition Brain45 = FrontBrains19.addOrReplaceChild("Brain45", CubeListBuilder.create().texOffs(316, 564).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(638, 0).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(22, 638).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(7.294F, -0.1152F, -2.1734F, 1.4699F, -0.3751F, -0.193F));

		PartDefinition FrontBrains20 = Brains10.addOrReplaceChild("FrontBrains20", CubeListBuilder.create(), PartPose.offset(-0.2708F, 2.6449F, 3.0899F));

		PartDefinition Brain64 = FrontBrains20.addOrReplaceChild("Brain64", CubeListBuilder.create().texOffs(542, 190).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(598, 532).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(598, 571).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(7.8355F, 2.5346F, -1.8309F, 1.4699F, -0.3751F, -0.193F));

		PartDefinition Brains11 = BrainClusters3.addOrReplaceChild("Brains11", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, 1.5F, 12.75F, -2.9293F, -0.045F, 1.6543F));

		PartDefinition FrontBrains21 = Brains11.addOrReplaceChild("FrontBrains21", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2708F, -8.6449F, 4.9101F, 0.0873F, 0.0F, 0.0F));

		PartDefinition Brain74 = FrontBrains21.addOrReplaceChild("Brain74", CubeListBuilder.create().texOffs(344, 564).addBox(-2.6667F, -5.0F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(638, 237).addBox(0.8333F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(278, 638).addBox(-3.6667F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-2.8268F, 1.5576F, 3.3188F, 1.3526F, 0.0F, -0.1309F));

		PartDefinition FrontBrains22 = Brains11.addOrReplaceChild("FrontBrains22", CubeListBuilder.create(), PartPose.offset(-0.2708F, 8.6449F, 1.0899F));

		PartDefinition Brain76 = FrontBrains22.addOrReplaceChild("Brain76", CubeListBuilder.create().texOffs(372, 564).addBox(-2.6667F, -5.0F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(424, 638).addBox(0.8333F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(66, 639).addBox(-3.6667F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-1.2852F, -0.7926F, 6.6614F, 2.618F, 0.0F, -0.1309F));

		PartDefinition Brain78 = FrontBrains22.addOrReplaceChild("Brain78", CubeListBuilder.create().texOffs(542, 433).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(600, 56).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(600, 69).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(4.0169F, -8.2053F, -0.7833F, 1.5231F, -0.0299F, 0.1016F));

		PartDefinition Brain81 = FrontBrains22.addOrReplaceChild("Brain81", CubeListBuilder.create().texOffs(452, 542).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(50, 601).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(102, 601).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-5.8528F, -7.9146F, -0.5413F, 1.1843F, 0.173F, 0.0156F));

		PartDefinition Brains12 = BrainClusters3.addOrReplaceChild("Brains12", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.5F, 1.5F, -13.25F, 0.0814F, -0.045F, 1.6543F));

		PartDefinition FrontBrains23 = Brains12.addOrReplaceChild("FrontBrains23", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2708F, -8.6449F, 4.9101F, 0.0873F, 0.0F, 0.0F));

		PartDefinition Brain82 = FrontBrains23.addOrReplaceChild("Brain82", CubeListBuilder.create().texOffs(56, 565).addBox(-2.6667F, -5.0F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(226, 639).addBox(0.8333F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(300, 639).addBox(-3.6667F, -5.0F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-8.8268F, 0.5576F, -1.6812F, 1.3526F, 0.0F, -0.1309F));

		PartDefinition FrontBrains24 = Brains12.addOrReplaceChild("FrontBrains24", CubeListBuilder.create(), PartPose.offset(-0.2708F, 8.6449F, 1.0899F));

		PartDefinition Brain84 = FrontBrains24.addOrReplaceChild("Brain84", CubeListBuilder.create().texOffs(84, 565).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(322, 639).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(44, 640).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(4.0169F, -8.2053F, 3.2167F, 1.5147F, -0.5528F, 0.1296F));

		PartDefinition Brain85 = FrontBrains24.addOrReplaceChild("Brain85", CubeListBuilder.create().texOffs(410, 543).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(124, 601).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(146, 601).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-5.8528F, -7.9146F, -0.5413F, 1.1843F, 0.173F, 0.0156F));

		PartDefinition BodyCorpse5 = MainBody3.addOrReplaceChild("BodyCorpse5", CubeListBuilder.create(), PartPose.offsetAndRotation(8.6704F, -20.0787F, -17.1834F, -1.8247F, -1.0104F, -3.0824F));

		PartDefinition Leg_r32 = BodyCorpse5.addOrReplaceChild("Leg_r32", CubeListBuilder.create().texOffs(480, 542).addBox(-1.3621F, -0.8419F, -1.5864F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9811F, 3.3188F, 2.2192F, -0.0223F, -0.0407F, -0.7006F));

		PartDefinition Leg_r33 = BodyCorpse5.addOrReplaceChild("Leg_r33", CubeListBuilder.create().texOffs(332, 290).addBox(-1.2758F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3509F, 3.5693F, -2.59F, -0.2132F, -0.0469F, -0.2132F));

		PartDefinition Arm_r40 = BodyCorpse5.addOrReplaceChild("Arm_r40", CubeListBuilder.create().texOffs(242, 579).addBox(-0.836F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6563F, -7.9138F, 2.7337F, 2.007F, 0.9774F, 0.5593F));

		PartDefinition TorsoTop_r30 = BodyCorpse5.addOrReplaceChild("TorsoTop_r30", CubeListBuilder.create().texOffs(586, 294).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5723F, -2.1294F, -0.84F, 0.2921F, -0.0905F, 0.2921F));

		PartDefinition TorsoBase_r27 = BodyCorpse5.addOrReplaceChild("TorsoBase_r27", CubeListBuilder.create().texOffs(662, 604).addBox(-1.75F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0723F, 1.8706F, -0.34F, 0.0411F, -0.3027F, 0.2555F));

		PartDefinition BodyCorpse6 = MainBody3.addOrReplaceChild("BodyCorpse6", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.3296F, -24.0787F, -1.1834F, -3.0189F, 1.026F, 2.0587F));

		PartDefinition Leg_r34 = BodyCorpse6.addOrReplaceChild("Leg_r34", CubeListBuilder.create().texOffs(366, 106).addBox(-1.2758F, -0.3457F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3509F, 3.5693F, -2.59F, -0.2132F, -0.0469F, -0.2132F));

		PartDefinition Arm_r41 = BodyCorpse6.addOrReplaceChild("Arm_r41", CubeListBuilder.create().texOffs(404, 606).addBox(-0.836F, -1.3941F, -1.1477F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6563F, -7.9138F, 2.7336F, 2.007F, 0.9774F, 0.5593F));

		PartDefinition TorsoTop_r31 = BodyCorpse6.addOrReplaceChild("TorsoTop_r31", CubeListBuilder.create().texOffs(26, 588).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5723F, -2.1294F, -0.84F, 0.2921F, -0.0905F, 0.2921F));

		PartDefinition TorsoBase_r28 = BodyCorpse6.addOrReplaceChild("TorsoBase_r28", CubeListBuilder.create().texOffs(662, 635).addBox(-1.75F, -4.0F, -3.75F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0723F, 1.8706F, -0.34F, 0.0411F, -0.3027F, 0.2555F));

		PartDefinition FungalBloom = MainBody3.addOrReplaceChild("FungalBloom", CubeListBuilder.create(), PartPose.offsetAndRotation(0.039F, -25.74F, -9.6213F, 0.6918F, -0.9275F, -0.5853F));

		PartDefinition Plane2_r1 = FungalBloom.addOrReplaceChild("Plane2_r1", CubeListBuilder.create().texOffs(460, 210).addBox(-11.8501F, -13.8001F, -7.6583F, 0.0F, 12.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.2533F, 1.5803F, -7.8924F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane1_r1 = FungalBloom.addOrReplaceChild("Plane1_r1", CubeListBuilder.create().texOffs(452, 441).addBox(-0.8501F, -13.8001F, 5.3417F, 0.0F, 12.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.2533F, 1.5803F, -7.8924F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Npetal_r1 = FungalBloom.addOrReplaceChild("Npetal_r1", CubeListBuilder.create().texOffs(316, 197).addBox(-16.8501F, -0.8001F, -17.6583F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.5033F, 1.5803F, -0.3924F, -0.3927F, 0.0F, 0.0F));

		PartDefinition Spetal_r1 = FungalBloom.addOrReplaceChild("Spetal_r1", CubeListBuilder.create().texOffs(304, 274).addBox(-16.8501F, -0.8001F, 2.3417F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.5033F, 1.5803F, -0.3924F, 0.3927F, 0.0F, 0.0F));

		PartDefinition Wpetal_r1 = FungalBloom.addOrReplaceChild("Wpetal_r1", CubeListBuilder.create().texOffs(304, 258).addBox(1.1499F, -0.8001F, 0.3417F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5033F, 1.5803F, -8.3924F, 0.0F, 0.0F, -0.3927F));

		PartDefinition Epetal_r1 = FungalBloom.addOrReplaceChild("Epetal_r1", CubeListBuilder.create().texOffs(270, 181).addBox(-17.8501F, -0.8001F, 0.3417F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5033F, 1.5803F, -8.3924F, 0.0F, 0.0F, 0.3927F));

		PartDefinition WhiteTendrilStart7 = MainBody3.addOrReplaceChild("WhiteTendrilStart7", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.3816F, -17.233F, 1.3925F, -1.4399F, -0.6109F, 0.0F));

		PartDefinition RootSeg_r5 = WhiteTendrilStart7.addOrReplaceChild("RootSeg_r5", CubeListBuilder.create().texOffs(1004, 0).addBox(-2.5F, -6.0F, -2.25F, 5.0F, 12.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 3.1416F, 0.0F, 0.0F));

		PartDefinition WhiteTendril20 = WhiteTendrilStart7.addOrReplaceChild("WhiteTendril20", CubeListBuilder.create().texOffs(1008, 17).addBox(-2.0F, -13.0F, -2.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, -12.0F, -0.25F, 0.7854F, 0.0F, 0.0F));

		PartDefinition WhiteTendril21 = WhiteTendril20.addOrReplaceChild("WhiteTendril21", CubeListBuilder.create().texOffs(1016, 39).addBox(-1.0F, -14.0F, -1.0F, 2.0F, 16.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 1.1781F, 0.0F, 0.0F));

		PartDefinition WhiteTendril22 = WhiteTendril21.addOrReplaceChild("WhiteTendril22", CubeListBuilder.create().texOffs(1020, 58).addBox(-0.5F, -13.0F, -0.5F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.9599F, 0.0F, 0.0F));

		PartDefinition BodyProtection = DormantHivemind.addOrReplaceChild("BodyProtection", CubeListBuilder.create(), PartPose.offset(-1.0439F, 13.2201F, -1.006F));

		PartDefinition JawHinge1 = BodyProtection.addOrReplaceChild("JawHinge1", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.0F, 0.0F, -11.0F, 0.0F, -0.48F, 0.0F));

		PartDefinition Jaw1 = JawHinge1.addOrReplaceChild("Jaw1", CubeListBuilder.create().texOffs(818, 121).addBox(-3.0F, -34.0F, -8.0F, 7.0F, 34.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5672F));

		PartDefinition cube_r1 = Jaw1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(814, 187).addBox(-2.0F, -34.0F, -8.0F, 5.0F, 34.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5F, -6.0F, 0.134F, -0.2163F, -0.0289F));

		PartDefinition cube_r2 = Jaw1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(755, 184).addBox(-2.0F, -34.0F, -8.0F, 5.0F, 34.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 6.0F, -0.1787F, 0.2148F, -0.0385F));

		PartDefinition cube_r3 = Jaw1.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -15.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -19.0F, -5.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r4 = Jaw1.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -19.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -17.0F, 0.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r5 = Jaw1.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -19.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -15.0F, 3.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition jawTumor = Jaw1.addOrReplaceChild("jawTumor", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.987F, -18.7239F, -1.2639F, 2.9017F, 0.3501F, -1.5282F));

		PartDefinition Tumor_r100 = jawTumor.addOrReplaceChild("Tumor_r100", CubeListBuilder.create().texOffs(56, 299).addBox(-7.0F, -7.0F, -7.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9412F, -0.4298F, -5.4094F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Tumor_r101 = jawTumor.addOrReplaceChild("Tumor_r101", CubeListBuilder.create().texOffs(220, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0843F, -0.1042F, 7.7254F, -2.7723F, 0.1977F, 2.0248F));

		PartDefinition Tumor_r102 = jawTumor.addOrReplaceChild("Tumor_r102", CubeListBuilder.create().texOffs(132, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9157F, -1.1042F, 3.7254F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r103 = jawTumor.addOrReplaceChild("Tumor_r103", CubeListBuilder.create().texOffs(336, 54).addBox(-6.5F, -6.5F, -6.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2212F, 1.4862F, -5.8448F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r104 = jawTumor.addOrReplaceChild("Tumor_r104", CubeListBuilder.create().texOffs(60, 269).addBox(-7.5F, -7.5F, -7.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5514F, 0.152F, -0.1967F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Jaw11 = Jaw1.addOrReplaceChild("Jaw11", CubeListBuilder.create().texOffs(704, 233).addBox(-4.0F, -34.0F, -8.0F, 8.0F, 37.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -34.0F, 0.0F, 0.0F, 0.0F, 0.8727F));

		PartDefinition cube_r6 = Jaw11.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -19.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -17.0F, 4.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r7 = Jaw11.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -19.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -17.0F, -4.0F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r8 = Jaw11.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(746, 120).addBox(-2.0F, -39.0F, -8.0F, 5.0F, 39.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.5F, -11.0F, -0.0841F, -0.2163F, -0.0289F));

		PartDefinition cube_r9 = Jaw11.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(809, 252).addBox(-2.0F, -41.0F, -8.0F, 5.0F, 41.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.0F, 12.0F, 0.214F, 0.2148F, -0.0385F));

		PartDefinition cube_r10 = Jaw11.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(698, 83).addBox(-4.0F, -9.0F, -8.0F, 7.0F, 16.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -36.0F, 0.0F, 0.7787F, -0.1232F, 0.1856F));

		PartDefinition jawTumor2 = Jaw11.addOrReplaceChild("jawTumor2", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.987F, -16.7239F, -1.2639F, 2.9017F, 0.3501F, -1.5282F));

		PartDefinition Tumor_r105 = jawTumor2.addOrReplaceChild("Tumor_r105", CubeListBuilder.create().texOffs(56, 299).addBox(-7.0F, -7.0F, -7.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.9412F, -0.4298F, -5.4094F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Tumor_r106 = jawTumor2.addOrReplaceChild("Tumor_r106", CubeListBuilder.create().texOffs(220, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0843F, -0.1042F, 7.7254F, -2.7723F, 0.1977F, 2.0248F));

		PartDefinition Tumor_r107 = jawTumor2.addOrReplaceChild("Tumor_r107", CubeListBuilder.create().texOffs(132, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9157F, -1.1042F, 3.7254F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r108 = jawTumor2.addOrReplaceChild("Tumor_r108", CubeListBuilder.create().texOffs(336, 54).addBox(-6.5F, -6.5F, -6.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7788F, 1.4862F, -5.8448F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r109 = jawTumor2.addOrReplaceChild("Tumor_r109", CubeListBuilder.create().texOffs(60, 269).addBox(-7.5F, -7.5F, -7.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5514F, 0.152F, -0.1967F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition JawHinge2 = BodyProtection.addOrReplaceChild("JawHinge2", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.0F, 0.0F, 16.0F, 0.0F, 0.8727F, 0.0F));

		PartDefinition Jaw2 = JawHinge2.addOrReplaceChild("Jaw2", CubeListBuilder.create().texOffs(818, 121).addBox(-3.0F, -34.0F, -8.0F, 7.0F, 34.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0036F));

		PartDefinition cube_r11 = Jaw2.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(814, 187).addBox(-2.0F, -34.0F, -8.0F, 5.0F, 34.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5F, -6.0F, 0.134F, -0.2163F, -0.0289F));

		PartDefinition cube_r12 = Jaw2.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(755, 184).addBox(-2.0F, -34.0F, -8.0F, 5.0F, 34.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 6.0F, -0.1787F, 0.2148F, -0.0385F));

		PartDefinition cube_r13 = Jaw2.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -15.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -19.0F, -5.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r14 = Jaw2.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -19.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -17.0F, 0.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r15 = Jaw2.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -19.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -15.0F, 3.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition jawTumor3 = Jaw2.addOrReplaceChild("jawTumor3", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.987F, -18.7239F, -1.2639F, 2.9017F, 0.3501F, -1.5282F));

		PartDefinition Tumor_r110 = jawTumor3.addOrReplaceChild("Tumor_r110", CubeListBuilder.create().texOffs(56, 299).addBox(-7.0F, -7.0F, -7.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9412F, -0.4298F, -5.4094F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Tumor_r111 = jawTumor3.addOrReplaceChild("Tumor_r111", CubeListBuilder.create().texOffs(220, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0843F, -0.1042F, 7.7254F, -2.7723F, 0.1977F, 2.0248F));

		PartDefinition Tumor_r112 = jawTumor3.addOrReplaceChild("Tumor_r112", CubeListBuilder.create().texOffs(132, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9157F, -1.1042F, 3.7254F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r113 = jawTumor3.addOrReplaceChild("Tumor_r113", CubeListBuilder.create().texOffs(336, 54).addBox(-6.5F, -6.5F, -6.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2212F, 1.4862F, -5.8448F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r114 = jawTumor3.addOrReplaceChild("Tumor_r114", CubeListBuilder.create().texOffs(60, 269).addBox(-7.5F, -7.5F, -7.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5514F, 0.152F, -0.1967F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Jaw3 = Jaw2.addOrReplaceChild("Jaw3", CubeListBuilder.create().texOffs(704, 233).addBox(-4.0F, -34.0F, -8.0F, 8.0F, 37.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -34.0F, 0.0F, 0.0F, 0.0F, 1.0472F));

		PartDefinition cube_r16 = Jaw3.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -19.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -17.0F, 4.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r17 = Jaw3.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -19.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -17.0F, -4.0F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r18 = Jaw3.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(746, 120).addBox(-2.0F, -39.0F, -8.0F, 5.0F, 39.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.5F, -11.0F, -0.0841F, -0.2163F, -0.0289F));

		PartDefinition cube_r19 = Jaw3.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(809, 252).addBox(-2.0F, -41.0F, -8.0F, 5.0F, 41.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.0F, 12.0F, 0.214F, 0.2148F, -0.0385F));

		PartDefinition cube_r20 = Jaw3.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(698, 83).addBox(-4.0F, -9.0F, -8.0F, 7.0F, 16.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -36.0F, 0.0F, 0.7787F, -0.1232F, 0.1856F));

		PartDefinition jawTumor4 = Jaw3.addOrReplaceChild("jawTumor4", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.987F, -16.7239F, -1.2639F, 2.9017F, 0.3501F, -1.5282F));

		PartDefinition Tumor_r115 = jawTumor4.addOrReplaceChild("Tumor_r115", CubeListBuilder.create().texOffs(56, 299).addBox(-7.0F, -7.0F, -7.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.9412F, -0.4298F, -5.4094F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Tumor_r116 = jawTumor4.addOrReplaceChild("Tumor_r116", CubeListBuilder.create().texOffs(220, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0843F, -0.1042F, 7.7254F, -2.7723F, 0.1977F, 2.0248F));

		PartDefinition Tumor_r117 = jawTumor4.addOrReplaceChild("Tumor_r117", CubeListBuilder.create().texOffs(132, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9157F, -1.1042F, 3.7254F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r118 = jawTumor4.addOrReplaceChild("Tumor_r118", CubeListBuilder.create().texOffs(336, 54).addBox(-6.5F, -6.5F, -6.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7788F, 1.4862F, -5.8448F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r119 = jawTumor4.addOrReplaceChild("Tumor_r119", CubeListBuilder.create().texOffs(60, 269).addBox(-7.5F, -7.5F, -7.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5514F, 0.152F, -0.1967F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition JawHinge3 = BodyProtection.addOrReplaceChild("JawHinge3", CubeListBuilder.create(), PartPose.offsetAndRotation(6.0F, 0.0F, -25.0F, 0.0F, -1.7017F, 0.0F));

		PartDefinition Jaw4 = JawHinge3.addOrReplaceChild("Jaw4", CubeListBuilder.create().texOffs(818, 121).addBox(-3.0F, -34.0F, -8.0F, 7.0F, 34.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.6981F));

		PartDefinition cube_r21 = Jaw4.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(814, 187).addBox(-2.0F, -34.0F, -8.0F, 5.0F, 34.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5F, -6.0F, 0.134F, -0.2163F, -0.0289F));

		PartDefinition cube_r22 = Jaw4.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(755, 184).addBox(-2.0F, -34.0F, -8.0F, 5.0F, 34.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 6.0F, -0.1787F, 0.2148F, -0.0385F));

		PartDefinition cube_r23 = Jaw4.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -15.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -19.0F, -5.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r24 = Jaw4.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -19.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -17.0F, 0.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r25 = Jaw4.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -19.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -15.0F, 3.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition jawTumor5 = Jaw4.addOrReplaceChild("jawTumor5", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.987F, -18.7239F, -1.2639F, 2.9017F, 0.3501F, -1.5282F));

		PartDefinition Tumor_r120 = jawTumor5.addOrReplaceChild("Tumor_r120", CubeListBuilder.create().texOffs(56, 299).addBox(-7.0F, -7.0F, -7.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9412F, -0.4298F, -5.4094F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Tumor_r121 = jawTumor5.addOrReplaceChild("Tumor_r121", CubeListBuilder.create().texOffs(220, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0843F, -0.1042F, 7.7254F, -2.7723F, 0.1977F, 2.0248F));

		PartDefinition Tumor_r122 = jawTumor5.addOrReplaceChild("Tumor_r122", CubeListBuilder.create().texOffs(132, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9157F, -1.1042F, 3.7254F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r123 = jawTumor5.addOrReplaceChild("Tumor_r123", CubeListBuilder.create().texOffs(336, 54).addBox(-6.5F, -6.5F, -6.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2212F, 1.4862F, -5.8448F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r124 = jawTumor5.addOrReplaceChild("Tumor_r124", CubeListBuilder.create().texOffs(60, 269).addBox(-7.5F, -7.5F, -7.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5514F, 0.152F, -0.1967F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Jaw5 = Jaw4.addOrReplaceChild("Jaw5", CubeListBuilder.create().texOffs(704, 233).addBox(-4.0F, -34.0F, -8.0F, 8.0F, 37.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -34.0F, 0.0F, 0.0F, 0.0F, 0.8727F));

		PartDefinition cube_r26 = Jaw5.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -19.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -17.0F, 4.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r27 = Jaw5.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -19.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -17.0F, -4.0F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r28 = Jaw5.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(746, 120).addBox(-2.0F, -39.0F, -8.0F, 5.0F, 39.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.5F, -11.0F, -0.0841F, -0.2163F, -0.0289F));

		PartDefinition cube_r29 = Jaw5.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(809, 252).addBox(-2.0F, -41.0F, -8.0F, 5.0F, 41.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.0F, 12.0F, 0.214F, 0.2148F, -0.0385F));

		PartDefinition cube_r30 = Jaw5.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(698, 83).addBox(-4.0F, -9.0F, -8.0F, 7.0F, 16.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -36.0F, 0.0F, 0.7787F, -0.1232F, 0.1856F));

		PartDefinition jawTumor6 = Jaw5.addOrReplaceChild("jawTumor6", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.987F, -16.7239F, -1.2639F, 2.9017F, 0.3501F, -1.5282F));

		PartDefinition Tumor_r125 = jawTumor6.addOrReplaceChild("Tumor_r125", CubeListBuilder.create().texOffs(56, 299).addBox(-7.0F, -7.0F, -7.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.9412F, -0.4298F, -5.4094F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Tumor_r126 = jawTumor6.addOrReplaceChild("Tumor_r126", CubeListBuilder.create().texOffs(220, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0843F, -0.1042F, 7.7254F, -2.7723F, 0.1977F, 2.0248F));

		PartDefinition Tumor_r127 = jawTumor6.addOrReplaceChild("Tumor_r127", CubeListBuilder.create().texOffs(132, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9157F, -1.1042F, 3.7254F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r128 = jawTumor6.addOrReplaceChild("Tumor_r128", CubeListBuilder.create().texOffs(336, 54).addBox(-6.5F, -6.5F, -6.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7788F, 1.4862F, -5.8448F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r129 = jawTumor6.addOrReplaceChild("Tumor_r129", CubeListBuilder.create().texOffs(60, 269).addBox(-7.5F, -7.5F, -7.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5514F, 0.152F, -0.1967F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition JawHinge4 = BodyProtection.addOrReplaceChild("JawHinge4", CubeListBuilder.create(), PartPose.offsetAndRotation(29.0F, 0.0F, -8.0F, 0.0F, -3.0107F, 0.0F));

		PartDefinition Jaw6 = JawHinge4.addOrReplaceChild("Jaw6", CubeListBuilder.create().texOffs(818, 121).addBox(-3.0F, -34.0F, -8.0F, 7.0F, 34.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5672F));

		PartDefinition cube_r31 = Jaw6.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(814, 187).addBox(-2.0F, -34.0F, -8.0F, 5.0F, 34.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5F, -6.0F, 0.134F, -0.2163F, -0.0289F));

		PartDefinition cube_r32 = Jaw6.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(755, 184).addBox(-2.0F, -34.0F, -8.0F, 5.0F, 34.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 6.0F, -0.1787F, 0.2148F, -0.0385F));

		PartDefinition cube_r33 = Jaw6.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -15.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -19.0F, -5.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r34 = Jaw6.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -19.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -17.0F, 0.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r35 = Jaw6.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -19.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -15.0F, 3.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition jawTumor7 = Jaw6.addOrReplaceChild("jawTumor7", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.987F, -18.7239F, -1.2639F, 2.9017F, 0.3501F, -1.5282F));

		PartDefinition Tumor_r130 = jawTumor7.addOrReplaceChild("Tumor_r130", CubeListBuilder.create().texOffs(56, 299).addBox(-7.0F, -7.0F, -7.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9412F, -0.4298F, -5.4094F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Tumor_r131 = jawTumor7.addOrReplaceChild("Tumor_r131", CubeListBuilder.create().texOffs(220, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0843F, -0.1042F, 7.7254F, -2.7723F, 0.1977F, 2.0248F));

		PartDefinition Tumor_r132 = jawTumor7.addOrReplaceChild("Tumor_r132", CubeListBuilder.create().texOffs(132, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9157F, -1.1042F, 3.7254F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r133 = jawTumor7.addOrReplaceChild("Tumor_r133", CubeListBuilder.create().texOffs(336, 54).addBox(-6.5F, -6.5F, -6.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2212F, 1.4862F, -5.8448F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r134 = jawTumor7.addOrReplaceChild("Tumor_r134", CubeListBuilder.create().texOffs(60, 269).addBox(-7.5F, -7.5F, -7.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5514F, 0.152F, -0.1967F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Jaw7 = Jaw6.addOrReplaceChild("Jaw7", CubeListBuilder.create().texOffs(704, 233).addBox(-4.0F, -34.0F, -8.0F, 8.0F, 37.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -34.0F, 0.0F, 0.0F, 0.0F, 0.8727F));

		PartDefinition cube_r36 = Jaw7.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -19.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -17.0F, 4.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r37 = Jaw7.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -19.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -17.0F, -4.0F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r38 = Jaw7.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(746, 120).addBox(-2.0F, -39.0F, -8.0F, 5.0F, 39.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.5F, -11.0F, -0.0841F, -0.2163F, -0.0289F));

		PartDefinition cube_r39 = Jaw7.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(809, 252).addBox(-2.0F, -41.0F, -8.0F, 5.0F, 41.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.0F, 12.0F, 0.214F, 0.2148F, -0.0385F));

		PartDefinition cube_r40 = Jaw7.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(698, 83).addBox(-4.0F, -9.0F, -8.0F, 7.0F, 16.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -36.0F, 0.0F, 0.7787F, -0.1232F, 0.1856F));

		PartDefinition jawTumor8 = Jaw7.addOrReplaceChild("jawTumor8", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.987F, -16.7239F, -1.2639F, 2.9017F, 0.3501F, -1.5282F));

		PartDefinition Tumor_r135 = jawTumor8.addOrReplaceChild("Tumor_r135", CubeListBuilder.create().texOffs(56, 299).addBox(-7.0F, -7.0F, -7.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.9412F, -0.4298F, -5.4094F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Tumor_r136 = jawTumor8.addOrReplaceChild("Tumor_r136", CubeListBuilder.create().texOffs(220, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0843F, -0.1042F, 7.7254F, -2.7723F, 0.1977F, 2.0248F));

		PartDefinition Tumor_r137 = jawTumor8.addOrReplaceChild("Tumor_r137", CubeListBuilder.create().texOffs(132, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9157F, -1.1042F, 3.7254F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r138 = jawTumor8.addOrReplaceChild("Tumor_r138", CubeListBuilder.create().texOffs(336, 54).addBox(-6.5F, -6.5F, -6.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7788F, 1.4862F, -5.8448F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r139 = jawTumor8.addOrReplaceChild("Tumor_r139", CubeListBuilder.create().texOffs(60, 269).addBox(-7.5F, -7.5F, -7.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5514F, 0.152F, -0.1967F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition JawHinge5 = BodyProtection.addOrReplaceChild("JawHinge5", CubeListBuilder.create(), PartPose.offsetAndRotation(16.0F, 0.0F, 23.0F, 0.0F, 1.9199F, 0.0F));

		PartDefinition Jaw8 = JawHinge5.addOrReplaceChild("Jaw8", CubeListBuilder.create().texOffs(818, 121).addBox(-3.0F, -34.0F, -8.0F, 7.0F, 34.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 0.0F, 3.0F, 0.0F, 0.0F, -0.6981F));

		PartDefinition cube_r41 = Jaw8.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(814, 187).addBox(-2.0F, -34.0F, -8.0F, 5.0F, 34.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5F, -6.0F, 0.134F, -0.2163F, -0.0289F));

		PartDefinition cube_r42 = Jaw8.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(755, 184).addBox(-2.0F, -34.0F, -8.0F, 5.0F, 34.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 6.0F, -0.1787F, 0.2148F, -0.0385F));

		PartDefinition cube_r43 = Jaw8.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -15.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -19.0F, -5.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r44 = Jaw8.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -19.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -17.0F, 0.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r45 = Jaw8.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -19.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -15.0F, 3.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition jawTumor9 = Jaw8.addOrReplaceChild("jawTumor9", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.987F, -18.7239F, -1.2639F, 2.9017F, 0.3501F, -1.5282F));

		PartDefinition Tumor_r140 = jawTumor9.addOrReplaceChild("Tumor_r140", CubeListBuilder.create().texOffs(56, 299).addBox(-7.0F, -7.0F, -7.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9412F, -0.4298F, -5.4094F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Tumor_r141 = jawTumor9.addOrReplaceChild("Tumor_r141", CubeListBuilder.create().texOffs(220, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0843F, -0.1042F, 7.7254F, -2.7723F, 0.1977F, 2.0248F));

		PartDefinition Tumor_r142 = jawTumor9.addOrReplaceChild("Tumor_r142", CubeListBuilder.create().texOffs(132, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9157F, -1.1042F, 3.7254F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r143 = jawTumor9.addOrReplaceChild("Tumor_r143", CubeListBuilder.create().texOffs(336, 54).addBox(-6.5F, -6.5F, -6.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2212F, 1.4862F, -5.8448F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r144 = jawTumor9.addOrReplaceChild("Tumor_r144", CubeListBuilder.create().texOffs(60, 269).addBox(-7.5F, -7.5F, -7.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5514F, 0.152F, -0.1967F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Jaw9 = Jaw8.addOrReplaceChild("Jaw9", CubeListBuilder.create().texOffs(704, 233).addBox(-4.0F, -34.0F, -8.0F, 8.0F, 37.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -34.0F, 0.0F, 0.0F, 0.0F, 0.8727F));

		PartDefinition cube_r46 = Jaw9.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -19.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -17.0F, 4.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r47 = Jaw9.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(869, 139).addBox(-3.0F, -19.0F, 1.0F, 6.0F, 34.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -17.0F, -4.0F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r48 = Jaw9.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(746, 120).addBox(-2.0F, -39.0F, -8.0F, 5.0F, 39.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.5F, -11.0F, -0.0841F, -0.2163F, -0.0289F));

		PartDefinition cube_r49 = Jaw9.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(809, 252).addBox(-2.0F, -41.0F, -8.0F, 5.0F, 41.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.0F, 12.0F, 0.214F, 0.2148F, -0.0385F));

		PartDefinition cube_r50 = Jaw9.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(698, 83).addBox(-4.0F, -9.0F, -8.0F, 7.0F, 16.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -36.0F, 0.0F, 0.7787F, -0.1232F, 0.1856F));

		PartDefinition jawTumor10 = Jaw9.addOrReplaceChild("jawTumor10", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.987F, -16.7239F, -1.2639F, 2.9017F, 0.3501F, -1.5282F));

		PartDefinition Tumor_r145 = jawTumor10.addOrReplaceChild("Tumor_r145", CubeListBuilder.create().texOffs(56, 299).addBox(-7.0F, -7.0F, -7.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.9412F, -0.4298F, -5.4094F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition Tumor_r146 = jawTumor10.addOrReplaceChild("Tumor_r146", CubeListBuilder.create().texOffs(220, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0843F, -0.1042F, 7.7254F, -2.7723F, 0.1977F, 2.0248F));

		PartDefinition Tumor_r147 = jawTumor10.addOrReplaceChild("Tumor_r147", CubeListBuilder.create().texOffs(132, 421).addBox(-5.5F, -5.5F, -5.5F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9157F, -1.1042F, 3.7254F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r148 = jawTumor10.addOrReplaceChild("Tumor_r148", CubeListBuilder.create().texOffs(336, 54).addBox(-6.5F, -6.5F, -6.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7788F, 1.4862F, -5.8448F, 3.0654F, 0.0585F, 1.9668F));

		PartDefinition Tumor_r149 = jawTumor10.addOrReplaceChild("Tumor_r149", CubeListBuilder.create().texOffs(60, 269).addBox(-7.5F, -7.5F, -7.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5514F, 0.152F, -0.1967F, -2.8011F, -0.5704F, 2.5609F));

		PartDefinition DisabledCoolingSystem = DormantHivemind.addOrReplaceChild("DisabledCoolingSystem", CubeListBuilder.create(), PartPose.offset(2.1045F, 9.9557F, -1.3581F));

		PartDefinition RightHinge = DisabledCoolingSystem.addOrReplaceChild("RightHinge", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.9916F, 6.9356F, -1.5221F, 0.0053F, 0.0504F, -0.6394F));

		PartDefinition LowerRidge_r1 = RightHinge.addOrReplaceChild("LowerRidge_r1", CubeListBuilder.create().texOffs(432, 663).addBox(-1.5F, -6.5F, -2.0F, 3.0F, 13.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3704F, -5.1671F, -0.0976F, 0.0F, 0.0F, -0.48F));

		PartDefinition MiddleHinge = RightHinge.addOrReplaceChild("MiddleHinge", CubeListBuilder.create(), PartPose.offset(-5.1769F, -10.1871F, 0.0314F));

		PartDefinition MiddleMembrane_r1 = MiddleHinge.addOrReplaceChild("MiddleMembrane_r1", CubeListBuilder.create().texOffs(488, 195).addBox(0.0F, -11.0F, 0.0F, 0.0F, 13.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9994F, 0.357F, 1.871F, 0.0298F, 0.431F, -0.1844F));

		PartDefinition MiddleLeftRidgeTip_r1 = MiddleHinge.addOrReplaceChild("MiddleLeftRidgeTip_r1", CubeListBuilder.create().texOffs(642, 502).addBox(-0.5F, -2.01F, -2.75F, 3.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5448F, -10.343F, 14.9456F, 0.0F, 0.6981F, 0.0F));

		PartDefinition MiddleLeftRidge_r1 = MiddleHinge.addOrReplaceChild("MiddleLeftRidge_r1", CubeListBuilder.create().texOffs(60, 519).addBox(-1.5F, -2.0F, 0.0F, 3.0F, 4.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3006F, -10.343F, 1.371F, 0.0F, 0.3491F, 0.0F));

		PartDefinition MiddleRidge_r1 = MiddleHinge.addOrReplaceChild("MiddleRidge_r1", CubeListBuilder.create().texOffs(0, 664).addBox(-1.5F, -6.0F, -2.0F, 3.0F, 13.0F, 4.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.2365F, -6.6092F, -0.129F, 0.0F, 0.0F, -0.0175F));

		PartDefinition UpperHinge = MiddleHinge.addOrReplaceChild("UpperHinge", CubeListBuilder.create(), PartPose.offset(-0.0879F, -12.3052F, -0.1388F));

		PartDefinition UpperMembrane_r1 = UpperHinge.addOrReplaceChild("UpperMembrane_r1", CubeListBuilder.create().texOffs(216, 461).addBox(0.5F, -8.0F, -12.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3873F, -0.7378F, -1.7902F, -0.1281F, -0.3112F, 0.048F));

		PartDefinition UpperRightRidgeTip_r1 = UpperHinge.addOrReplaceChild("UpperRightRidgeTip_r1", CubeListBuilder.create().texOffs(642, 514).addBox(-0.5F, -2.01F, -5.25F, 3.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.6327F, -8.0378F, -14.5647F, 0.0F, -0.6981F, 0.0F));

		PartDefinition UpperRightRidge_r1 = UpperHinge.addOrReplaceChild("UpperRightRidge_r1", CubeListBuilder.create().texOffs(30, 519).addBox(-1.5F, -2.0F, -12.0F, 3.0F, 4.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5873F, -8.0378F, -0.9902F, 0.0F, -0.3491F, 0.0F));

		PartDefinition UpperRidge_r1 = UpperHinge.addOrReplaceChild("UpperRidge_r1", CubeListBuilder.create().texOffs(140, 640).addBox(-2.0F, -16.0F, -2.0F, 3.0F, 16.0F, 4.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.1778F, 0.4752F, 0.0098F, 0.0F, 0.0F, 0.2967F));

		PartDefinition LeftHinge = DisabledCoolingSystem.addOrReplaceChild("LeftHinge", CubeListBuilder.create().texOffs(128, 177).addBox(-1.317F, -19.5391F, -2.0F, 3.0F, 24.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(34.9916F, 3.0644F, 13.5221F, -0.1863F, -0.1436F, 0.852F));

		PartDefinition LowerRidgeRib3Tip_r1 = LeftHinge.addOrReplaceChild("LowerRidgeRib3Tip_r1", CubeListBuilder.create().texOffs(640, 641).addBox(-2.5F, -2.01F, -2.75F, 3.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6624F, -17.5391F, 15.0746F, 0.0F, -0.6981F, 0.0F));

		PartDefinition LowerRidgeRib3_r1 = LeftHinge.addOrReplaceChild("LowerRidgeRib3_r1", CubeListBuilder.create().texOffs(512, 191).addBox(-1.5F, -2.0F, 0.0F, 3.0F, 4.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(464, 510).addBox(-1.5F, 8.0F, 0.0F, 3.0F, 4.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.183F, -17.5391F, 1.5F, 0.0F, -0.3491F, 0.0F));

		PartDefinition LowerRidgeRib2Tip_r1 = LeftHinge.addOrReplaceChild("LowerRidgeRib2Tip_r1", CubeListBuilder.create().texOffs(508, 251).addBox(-2.5F, -2.01F, -5.25F, 3.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6624F, -10.5391F, -15.0746F, 0.0F, 0.6981F, 0.0F));

		PartDefinition LowerRidgeRib2_r1 = LeftHinge.addOrReplaceChild("LowerRidgeRib2_r1", CubeListBuilder.create().texOffs(432, 511).addBox(-1.5F, -2.0F, -12.0F, 3.0F, 4.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.183F, -10.5391F, -1.5F, 0.0F, 0.3491F, 0.0F));

		PartDefinition LeftLowerMemebrane = LeftHinge.addOrReplaceChild("LeftLowerMemebrane", CubeListBuilder.create(), PartPose.offset(-4.9227F, -7.5291F, 15.5254F));

		PartDefinition LowerRidgeFrontMembrane_r1 = LeftLowerMemebrane.addOrReplaceChild("LowerRidgeFrontMembrane_r1", CubeListBuilder.create().texOffs(356, 441).addBox(0.0F, -11.0F, 0.0F, 0.0F, 22.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.1057F, -0.01F, -14.0254F, 0.0F, -0.3491F, 0.0F));

		PartDefinition LowerRidgeFrontMembraneTip_r1 = LeftLowerMemebrane.addOrReplaceChild("LowerRidgeFrontMembraneTip_r1", CubeListBuilder.create().texOffs(288, 443).addBox(-1.0F, -11.01F, -5.25F, 0.0F, 22.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -31.0508F, 0.0F, 0.6981F, 0.0F));

		PartDefinition LowerRidgeFrontMembrane_r2 = LeftLowerMemebrane.addOrReplaceChild("LowerRidgeFrontMembrane_r2", CubeListBuilder.create().texOffs(332, 441).addBox(0.0F, -11.0F, -12.0F, 0.0F, 22.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.1057F, -0.01F, -17.0254F, 0.0F, 0.3491F, 0.0F));

		PartDefinition LeftMiddleHinge = LeftHinge.addOrReplaceChild("LeftMiddleHinge", CubeListBuilder.create().texOffs(432, 475).addBox(-1.5905F, -15.487F, -2.0F, 3.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.183F, -19.5391F, 0.0F, 0.0F, 0.0F, -0.3491F));

		PartDefinition MiddleRidgeRib2_r1 = LeftMiddleHinge.addOrReplaceChild("MiddleRidgeRib2_r1", CubeListBuilder.create().texOffs(512, 437).addBox(-1.5F, -2.0F, -12.0F, 3.0F, 4.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.0F, -1.5F, 0.0F, 0.3491F, 0.0F));

		PartDefinition LeftMiddleMemebrane = LeftMiddleHinge.addOrReplaceChild("LeftMiddleMemebrane", CubeListBuilder.create(), PartPose.offset(-4.1925F, -6.99F, -15.6758F));

		PartDefinition MiddleRidgeBackMembrane_r1 = LeftMiddleMemebrane.addOrReplaceChild("MiddleRidgeBackMembrane_r1", CubeListBuilder.create().texOffs(168, 461).addBox(-0.5F, -8.0F, 0.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.1925F, -0.01F, 17.1758F, 0.0F, -0.3491F, 0.0F));

		PartDefinition MiddleRidgeBackMembraneTip_r1 = LeftMiddleMemebrane.addOrReplaceChild("MiddleRidgeBackMembraneTip_r1", CubeListBuilder.create().texOffs(384, 577).addBox(-1.5F, -8.01F, -2.75F, 0.0F, 15.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 31.3516F, 0.0F, -0.6981F, 0.0F));

		PartDefinition LeftTopHinge = LeftMiddleHinge.addOrReplaceChild("LeftTopHinge", CubeListBuilder.create().texOffs(388, 632).addBox(-1.5F, -16.0F, -2.0F, 3.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0905F, -15.487F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition TopRidgeRib2Tip_r1 = LeftTopHinge.addOrReplaceChild("TopRidgeRib2Tip_r1", CubeListBuilder.create().texOffs(642, 22).addBox(-2.5F, -33.01F, -5.25F, 3.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7549F, 24.487F, -15.0746F, 0.0F, 0.6981F, 0.0F));

		PartDefinition TopRidgeRib2_r1 = LeftTopHinge.addOrReplaceChild("TopRidgeRib2_r1", CubeListBuilder.create().texOffs(0, 519).addBox(-1.5F, -33.0F, -12.0F, 3.0F, 4.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0905F, 24.487F, -1.5F, 0.0F, 0.3491F, 0.0F));

		PartDefinition LeftTopMemebrane = LeftTopHinge.addOrReplaceChild("LeftTopMemebrane", CubeListBuilder.create(), PartPose.offset(-4.102F, 27.497F, -15.6758F));

		PartDefinition LeftRidgeTopMemebrane_r1 = LeftTopMemebrane.addOrReplaceChild("LeftRidgeTopMemebrane_r1", CubeListBuilder.create().texOffs(192, 461).addBox(-0.5F, -43.0F, -12.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.1925F, -0.01F, 14.1758F, 0.0F, 0.3491F, 0.0F));

		return LayerDefinition.create(meshdefinition, 1024, 1024);
	}

	private void AnimateTumorBase(ModelPart part,float v){
		part.xScale = 1 + v;
		part.yScale = 1 + v;
		part.zScale = 1 + v;
	}
	private void AnimateBrain(ModelPart part , float v){
		part.xScale = 1 + v;
		part.yScale = 1 - v;
		part.zScale = 1 + v;
	}
	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		AnimateTumorBase(BaseTumorClump1, Mth.cos(ageInTicks/6)/5);
		AnimateTumorBase(BaseTumorClump2, Mth.sin(ageInTicks/7)/4);
		AnimateTumorBase(BaseTumorClump3, Mth.cos(ageInTicks/8)/6);
		AnimateTumorBase(BaseTumorClump4, Mth.sin(ageInTicks/6)/5);
		AnimateTumorBase(BaseTumorClump5, Mth.cos(ageInTicks/5)/7);
		AnimateTumorBase(BaseTumorClump6, Mth.sin(ageInTicks/6)/6);
		AnimateTumorBase(BaseTumorClump7, Mth.cos(ageInTicks/7)/4);
		AnimateTumorBase(BaseTumorClump8, Mth.sin(ageInTicks/8)/6);
		AnimateTumorBase(BaseTumorClump9, Mth.cos(ageInTicks/9)/7);
		AnimateTumorBase(BaseTumorClump10, Mth.sin(ageInTicks/5)/7);
		AnimateTumorBase(BaseTumorClump11, Mth.cos(ageInTicks/6)/6);
		AnimateTumorBase(BaseTumorClump12, Mth.sin(ageInTicks/6)/7);
		AnimateBrain(FrontBrains,Mth.sin(ageInTicks/6)/8);
		AnimateBrain(FrontBrains2,Mth.cos(ageInTicks/6)/8);
		AnimateBrain(FrontBrains3,Mth.sin(ageInTicks/8)/5);
		AnimateBrain(FrontBrains4,Mth.cos(ageInTicks/7)/7);
		AnimateBrain(FrontBrains5,Mth.sin(ageInTicks/7)/6);
		AnimateBrain(FrontBrains6,Mth.cos(ageInTicks/8)/6);
		AnimateBrain(FrontBrains7,Mth.sin(ageInTicks/7)/6);
		AnimateBrain(FrontBrains8,Mth.cos(ageInTicks/6)/6);
		AnimateBrain(FrontBrains9,Mth.sin(ageInTicks/7)/8);
		AnimateBrain(FrontBrains10,Mth.cos(ageInTicks/6)/7);
		AnimateBrain(FrontBrains11,Mth.sin(ageInTicks/8)/5);
		AnimateBrain(FrontBrains12,Mth.cos(ageInTicks/6)/7);
		AnimateBrain(FrontBrains13,Mth.sin(ageInTicks/6)/5);
		AnimateBrain(FrontBrains14,Mth.cos(ageInTicks/7)/7);
		AnimateBrain(FrontBrains15,Mth.sin(ageInTicks/6)/5);
		AnimateBrain(FrontBrains16,Mth.cos(ageInTicks/8)/8);
		AnimateBrain(FrontBrains17,Mth.sin(ageInTicks/6)/6);
		AnimateBrain(FrontBrains18,Mth.cos(ageInTicks/7)/5);
		AnimateBrain(FrontBrains19,Mth.sin(ageInTicks/6)/8);
		AnimateBrain(FrontBrains20,Mth.cos(ageInTicks/5)/6);
		AnimateBrain(FrontBrains21,Mth.sin(ageInTicks/6)/5);
		AnimateBrain(FrontBrains22,Mth.cos(ageInTicks/6)/8);
		AnimateBrain(FrontBrains23,Mth.sin(ageInTicks/6)/7);
		AnimateBrain(FrontBrains24,Mth.cos(ageInTicks/7)/6);
		animateTentacleX(WhiteTendrilStart4,Mth.cos(ageInTicks/7)/6);
		animateTentacleX(WhiteTendril11,Mth.cos(ageInTicks/7)/6);
		animateTentacleY(WhiteTendrilStart5,Mth.sin(ageInTicks/5)/6);
		animateTentacleY(WhiteTendril14,Mth.sin(ageInTicks/6)/6);
		animateTentacleX(WhiteTendrilStart6,Mth.cos(ageInTicks/7)/6);
		animateTentacleX(WhiteTendril17,Mth.cos(ageInTicks/7)/6);
		animateTentacleZ(WhiteTendrilStart,Mth.sin(ageInTicks/5)/6);
		animateTentacleZ(WhiteTendril2,Mth.sin(ageInTicks/5)/6);
		animateTentacleX(WhiteTendrilStart7,Mth.cos(ageInTicks/5)/6);
		animateTentacleX(WhiteTendril20,Mth.cos(ageInTicks/6)/6);
		float val = Mth.sin(ageInTicks/6)/12;
		animateTentacleZ(Jaw1,val);
		animateTentacleZ(Jaw2,val);
		animateTentacleZ(Jaw4,val);
		animateTentacleZ(Jaw6,val);
		animateTentacleZ(Jaw8,val);
		animateTentacleX(RightHinge,Mth.cos(ageInTicks/6)/6);
		animateTentacleX(LeftHinge,Mth.sin(ageInTicks/5)/7);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		DormantHivemind.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}