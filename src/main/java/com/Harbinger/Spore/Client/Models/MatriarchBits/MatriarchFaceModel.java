package com.Harbinger.Spore.Client.Models.MatriarchBits;// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.Harbinger.Spore.Client.Models.TentacledModel;
import com.Harbinger.Spore.Sentities.Matriarch.Matriarch;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class MatriarchFaceModel<T extends LivingEntity> extends EntityModel<T> implements TentacledModel {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart body;
	private final ModelPart toothMount;
	private final ModelPart shape;
	private final ModelPart rib2;
	private final ModelPart rib;
	private final ModelPart crown;
	private final ModelPart spike3;
	private final ModelPart spike2;
	private final ModelPart rib4;
	private final ModelPart rib3;
	private final ModelPart spike;
	private final ModelPart skeleton;
	private final ModelPart head;
	private final ModelPart sBody;
	private final ModelPart left_arm;
	private final ModelPart right_arm;
	private final ModelPart left_leg;
	private final ModelPart right_leg;
	private final ModelPart arch;
	private final ModelPart arch2;
	private final ModelPart Connector;
	private final ModelPart bottomJaw;
	private final ModelPart bottomJaw2;
	private final ModelPart teeth2;
	private final ModelPart fangs2;
	private final ModelPart teeth;
	private final ModelPart fangs;
	private final ModelPart angleJoint;
	private final ModelPart rightJaw;
	private final ModelPart rightJaw2;
	private final ModelPart teeth4;
	private final ModelPart eyeSocket;
	private final ModelPart Eye;
	private final ModelPart Pupil;
	private final ModelPart Eye2;
	private final ModelPart Pupil2;
	private final ModelPart Eye3;
	private final ModelPart Pupil3;
	private final ModelPart body3;
	private final ModelPart body2;
	private final ModelPart body4;
	private final ModelPart body5;
	private final ModelPart growth;
	private final ModelPart growth2;
	private final ModelPart Brain6;
	private final ModelPart Tumor4;
	private final ModelPart Tumor5;
	private final ModelPart Tumor6;
	private final ModelPart Brain7;
	private final ModelPart Brain8;
	private final ModelPart Brain9;
	private final ModelPart teeth3;
	private final ModelPart Tumor;
	private final ModelPart Tumor2;
	private final ModelPart Tumor3;
	private final ModelPart Brain1;
	private final ModelPart Brain2;
	private final ModelPart Brain3;
	private final ModelPart Brain4;
	private final ModelPart Brain5;
	private final ModelPart angleJoint2;
	private final ModelPart leftJaw;
	private final ModelPart leftJaw2;
	private final ModelPart teeth9;
	private final ModelPart Tumor10;
	private final ModelPart Tumor11;
	private final ModelPart Tumor12;
	private final ModelPart Brain15;
	private final ModelPart Brain16;
	private final ModelPart Brain17;
	private final ModelPart Brain18;
	private final ModelPart teeth10;
	private final ModelPart eyeSocket2;
	private final ModelPart Eye4;
	private final ModelPart Pupil4;
	private final ModelPart Eye5;
	private final ModelPart Pupil5;
	private final ModelPart Eye6;
	private final ModelPart Pupil6;
	private final ModelPart body6;
	private final ModelPart body7;
	private final ModelPart body8;
	private final ModelPart body9;
	private final ModelPart growth3;
	private final ModelPart growth4;
	private final ModelPart growth5;
	private final ModelPart Eye7;
	private final ModelPart Pupil7;
	private final ModelPart Eye8;
	private final ModelPart Pupil8;
	private final ModelPart body10;
	private final ModelPart Tumor7;
	private final ModelPart Tumor8;
	private final ModelPart Tumor9;
	private final ModelPart Brain10;
	private final ModelPart Brain11;
	private final ModelPart Brain12;
	private final ModelPart Brain13;
	private final ModelPart Brain14;
	private final ModelPart angleJoint3;
	private final ModelPart rightJawTop;
	private final ModelPart eyeSocket3;
	private final ModelPart Eye10;
	private final ModelPart Pupil10;
	private final ModelPart Eye11;
	private final ModelPart Pupil11;
	private final ModelPart body11;
	private final ModelPart body12;
	private final ModelPart body13;
	private final ModelPart body14;
	private final ModelPart growth6;
	private final ModelPart rightJawTop2;
	private final ModelPart teeth6;
	private final ModelPart Eye18;
	private final ModelPart Pupil18;
	private final ModelPart Eye19;
	private final ModelPart Pupil19;
	private final ModelPart Eye20;
	private final ModelPart Pupil20;
	private final ModelPart Eye21;
	private final ModelPart Pupil21;
	private final ModelPart Brain25;
	private final ModelPart Brain26;
	private final ModelPart Brain27;
	private final ModelPart Tumor13;
	private final ModelPart Eye9;
	private final ModelPart Pupil9;
	private final ModelPart Eye12;
	private final ModelPart Pupil12;
	private final ModelPart Eye13;
	private final ModelPart Pupil13;
	private final ModelPart Eye14;
	private final ModelPart Pupil14;
	private final ModelPart Eye15;
	private final ModelPart Pupil15;
	private final ModelPart Eye16;
	private final ModelPart Pupil16;
	private final ModelPart Eye17;
	private final ModelPart Pupil17;
	private final ModelPart Brain19;
	private final ModelPart Brain20;
	private final ModelPart Brain21;
	private final ModelPart Brain22;
	private final ModelPart Brain23;
	private final ModelPart Brain24;
	private final ModelPart teeth5;
	private final ModelPart angleJoint4;
	private final ModelPart leftJawTop;
	private final ModelPart leftJawTop2;
	private final ModelPart teeth8;
	private final ModelPart eyeSocket4;
	private final ModelPart Eye22;
	private final ModelPart Pupil22;
	private final ModelPart Eye24;
	private final ModelPart Pupil24;
	private final ModelPart body15;
	private final ModelPart body16;
	private final ModelPart body17;
	private final ModelPart body18;
	private final ModelPart growth7;
	private final ModelPart growth8;
	private final ModelPart growth9;
	private final ModelPart Eye25;
	private final ModelPart Pupil25;
	private final ModelPart Eye26;
	private final ModelPart Pupil26;
	private final ModelPart body19;
	private final ModelPart Brain33;
	private final ModelPart Brain34;
	private final ModelPart Brain35;
	private final ModelPart Brain36;
	private final ModelPart Brain37;
	private final ModelPart Eye31;
	private final ModelPart Pupil31;
	private final ModelPart Eye32;
	private final ModelPart Pupil32;
	private final ModelPart Eye33;
	private final ModelPart Pupil33;
	private final ModelPart Eye35;
	private final ModelPart Pupil35;
	private final ModelPart teeth7;
	private final ModelPart Eye23;
	private final ModelPart Pupil23;
	private final ModelPart Eye27;
	private final ModelPart Pupil27;
	private final ModelPart Eye28;
	private final ModelPart Pupil28;
	private final ModelPart Eye29;
	private final ModelPart Pupil29;
	private final ModelPart Eye30;
	private final ModelPart Pupil30;
	private final ModelPart Brain28;
	private final ModelPart Brain29;
	private final ModelPart Brain30;
	private final ModelPart Brain31;
	private final ModelPart Brain32;
	int opening = 0;
	public MatriarchFaceModel() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.body = root.getChild("body");
		this.toothMount = this.body.getChild("toothMount");
		this.shape = this.body.getChild("shape");
		this.rib2 = this.shape.getChild("rib2");
		this.rib = this.shape.getChild("rib");
		this.crown = this.shape.getChild("crown");
		this.spike3 = this.crown.getChild("spike3");
		this.spike2 = this.crown.getChild("spike2");
		this.rib4 = this.crown.getChild("rib4");
		this.rib3 = this.crown.getChild("rib3");
		this.spike = this.crown.getChild("spike");
		this.skeleton = this.spike.getChild("skeleton");
		this.head = this.skeleton.getChild("head");
		this.sBody = this.skeleton.getChild("sBody");
		this.left_arm = this.skeleton.getChild("left_arm");
		this.right_arm = this.skeleton.getChild("right_arm");
		this.left_leg = this.skeleton.getChild("left_leg");
		this.right_leg = this.skeleton.getChild("right_leg");
		this.arch = this.body.getChild("arch");
		this.arch2 = this.body.getChild("arch2");
		this.Connector = this.body.getChild("Connector");
		this.bottomJaw = this.body.getChild("bottomJaw");
		this.bottomJaw2 = this.bottomJaw.getChild("bottomJaw2");
		this.teeth2 = this.bottomJaw2.getChild("teeth2");
		this.fangs2 = this.bottomJaw2.getChild("fangs2");
		this.teeth = this.bottomJaw.getChild("teeth");
		this.fangs = this.bottomJaw.getChild("fangs");
		this.angleJoint = this.body.getChild("angleJoint");
		this.rightJaw = this.angleJoint.getChild("rightJaw");
		this.rightJaw2 = this.rightJaw.getChild("rightJaw2");
		this.teeth4 = this.rightJaw2.getChild("teeth4");
		this.eyeSocket = this.rightJaw2.getChild("eyeSocket");
		this.Eye = this.eyeSocket.getChild("Eye");
		this.Pupil = this.Eye.getChild("Pupil");
		this.Eye2 = this.eyeSocket.getChild("Eye2");
		this.Pupil2 = this.Eye2.getChild("Pupil2");
		this.Eye3 = this.eyeSocket.getChild("Eye3");
		this.Pupil3 = this.Eye3.getChild("Pupil3");
		this.body3 = this.eyeSocket.getChild("body3");
		this.body2 = this.eyeSocket.getChild("body2");
		this.body4 = this.eyeSocket.getChild("body4");
		this.body5 = this.eyeSocket.getChild("body5");
		this.growth = this.eyeSocket.getChild("growth");
		this.growth2 = this.eyeSocket.getChild("growth2");
		this.Brain6 = this.rightJaw2.getChild("Brain6");
		this.Tumor4 = this.rightJaw2.getChild("Tumor4");
		this.Tumor5 = this.rightJaw2.getChild("Tumor5");
		this.Tumor6 = this.rightJaw2.getChild("Tumor6");
		this.Brain7 = this.rightJaw2.getChild("Brain7");
		this.Brain8 = this.rightJaw2.getChild("Brain8");
		this.Brain9 = this.rightJaw2.getChild("Brain9");
		this.teeth3 = this.rightJaw.getChild("teeth3");
		this.Tumor = this.rightJaw.getChild("Tumor");
		this.Tumor2 = this.rightJaw.getChild("Tumor2");
		this.Tumor3 = this.rightJaw.getChild("Tumor3");
		this.Brain1 = this.rightJaw.getChild("Brain1");
		this.Brain2 = this.rightJaw.getChild("Brain2");
		this.Brain3 = this.rightJaw.getChild("Brain3");
		this.Brain4 = this.rightJaw.getChild("Brain4");
		this.Brain5 = this.rightJaw.getChild("Brain5");
		this.angleJoint2 = this.body.getChild("angleJoint2");
		this.leftJaw = this.angleJoint2.getChild("leftJaw");
		this.leftJaw2 = this.leftJaw.getChild("leftJaw2");
		this.teeth9 = this.leftJaw2.getChild("teeth9");
		this.Tumor10 = this.leftJaw2.getChild("Tumor10");
		this.Tumor11 = this.leftJaw2.getChild("Tumor11");
		this.Tumor12 = this.leftJaw2.getChild("Tumor12");
		this.Brain15 = this.leftJaw2.getChild("Brain15");
		this.Brain16 = this.leftJaw2.getChild("Brain16");
		this.Brain17 = this.leftJaw2.getChild("Brain17");
		this.Brain18 = this.leftJaw2.getChild("Brain18");
		this.teeth10 = this.leftJaw.getChild("teeth10");
		this.eyeSocket2 = this.leftJaw.getChild("eyeSocket2");
		this.Eye4 = this.eyeSocket2.getChild("Eye4");
		this.Pupil4 = this.Eye4.getChild("Pupil4");
		this.Eye5 = this.eyeSocket2.getChild("Eye5");
		this.Pupil5 = this.Eye5.getChild("Pupil5");
		this.Eye6 = this.eyeSocket2.getChild("Eye6");
		this.Pupil6 = this.Eye6.getChild("Pupil6");
		this.body6 = this.eyeSocket2.getChild("body6");
		this.body7 = this.eyeSocket2.getChild("body7");
		this.body8 = this.eyeSocket2.getChild("body8");
		this.body9 = this.eyeSocket2.getChild("body9");
		this.growth3 = this.eyeSocket2.getChild("growth3");
		this.growth4 = this.eyeSocket2.getChild("growth4");
		this.growth5 = this.eyeSocket2.getChild("growth5");
		this.Eye7 = this.eyeSocket2.getChild("Eye7");
		this.Pupil7 = this.Eye7.getChild("Pupil7");
		this.Eye8 = this.eyeSocket2.getChild("Eye8");
		this.Pupil8 = this.Eye8.getChild("Pupil8");
		this.body10 = this.eyeSocket2.getChild("body10");
		this.Tumor7 = this.leftJaw.getChild("Tumor7");
		this.Tumor8 = this.leftJaw.getChild("Tumor8");
		this.Tumor9 = this.leftJaw.getChild("Tumor9");
		this.Brain10 = this.leftJaw.getChild("Brain10");
		this.Brain11 = this.leftJaw.getChild("Brain11");
		this.Brain12 = this.leftJaw.getChild("Brain12");
		this.Brain13 = this.leftJaw.getChild("Brain13");
		this.Brain14 = this.leftJaw.getChild("Brain14");
		this.angleJoint3 = this.body.getChild("angleJoint3");
		this.rightJawTop = this.angleJoint3.getChild("rightJawTop");
		this.eyeSocket3 = this.rightJawTop.getChild("eyeSocket3");
		this.Eye10 = this.eyeSocket3.getChild("Eye10");
		this.Pupil10 = this.Eye10.getChild("Pupil10");
		this.Eye11 = this.eyeSocket3.getChild("Eye11");
		this.Pupil11 = this.Eye11.getChild("Pupil11");
		this.body11 = this.eyeSocket3.getChild("body11");
		this.body12 = this.eyeSocket3.getChild("body12");
		this.body13 = this.eyeSocket3.getChild("body13");
		this.body14 = this.eyeSocket3.getChild("body14");
		this.growth6 = this.eyeSocket3.getChild("growth6");
		this.rightJawTop2 = this.rightJawTop.getChild("rightJawTop2");
		this.teeth6 = this.rightJawTop2.getChild("teeth6");
		this.Eye18 = this.rightJawTop2.getChild("Eye18");
		this.Pupil18 = this.Eye18.getChild("Pupil18");
		this.Eye19 = this.rightJawTop2.getChild("Eye19");
		this.Pupil19 = this.Eye19.getChild("Pupil19");
		this.Eye20 = this.rightJawTop2.getChild("Eye20");
		this.Pupil20 = this.Eye20.getChild("Pupil20");
		this.Eye21 = this.rightJawTop2.getChild("Eye21");
		this.Pupil21 = this.Eye21.getChild("Pupil21");
		this.Brain25 = this.rightJawTop2.getChild("Brain25");
		this.Brain26 = this.rightJawTop2.getChild("Brain26");
		this.Brain27 = this.rightJawTop2.getChild("Brain27");
		this.Tumor13 = this.rightJawTop2.getChild("Tumor13");
		this.Eye9 = this.rightJawTop.getChild("Eye9");
		this.Pupil9 = this.Eye9.getChild("Pupil9");
		this.Eye12 = this.rightJawTop.getChild("Eye12");
		this.Pupil12 = this.Eye12.getChild("Pupil12");
		this.Eye13 = this.rightJawTop.getChild("Eye13");
		this.Pupil13 = this.Eye13.getChild("Pupil13");
		this.Eye14 = this.rightJawTop.getChild("Eye14");
		this.Pupil14 = this.Eye14.getChild("Pupil14");
		this.Eye15 = this.rightJawTop.getChild("Eye15");
		this.Pupil15 = this.Eye15.getChild("Pupil15");
		this.Eye16 = this.rightJawTop.getChild("Eye16");
		this.Pupil16 = this.Eye16.getChild("Pupil16");
		this.Eye17 = this.rightJawTop.getChild("Eye17");
		this.Pupil17 = this.Eye17.getChild("Pupil17");
		this.Brain19 = this.rightJawTop.getChild("Brain19");
		this.Brain20 = this.rightJawTop.getChild("Brain20");
		this.Brain21 = this.rightJawTop.getChild("Brain21");
		this.Brain22 = this.rightJawTop.getChild("Brain22");
		this.Brain23 = this.rightJawTop.getChild("Brain23");
		this.Brain24 = this.rightJawTop.getChild("Brain24");
		this.teeth5 = this.rightJawTop.getChild("teeth5");
		this.angleJoint4 = this.body.getChild("angleJoint4");
		this.leftJawTop = this.angleJoint4.getChild("leftJawTop");
		this.leftJawTop2 = this.leftJawTop.getChild("leftJawTop2");
		this.teeth8 = this.leftJawTop2.getChild("teeth8");
		this.eyeSocket4 = this.leftJawTop2.getChild("eyeSocket4");
		this.Eye22 = this.eyeSocket4.getChild("Eye22");
		this.Pupil22 = this.Eye22.getChild("Pupil22");
		this.Eye24 = this.eyeSocket4.getChild("Eye24");
		this.Pupil24 = this.Eye24.getChild("Pupil24");
		this.body15 = this.eyeSocket4.getChild("body15");
		this.body16 = this.eyeSocket4.getChild("body16");
		this.body17 = this.eyeSocket4.getChild("body17");
		this.body18 = this.eyeSocket4.getChild("body18");
		this.growth7 = this.eyeSocket4.getChild("growth7");
		this.growth8 = this.eyeSocket4.getChild("growth8");
		this.growth9 = this.eyeSocket4.getChild("growth9");
		this.Eye25 = this.eyeSocket4.getChild("Eye25");
		this.Pupil25 = this.Eye25.getChild("Pupil25");
		this.Eye26 = this.eyeSocket4.getChild("Eye26");
		this.Pupil26 = this.Eye26.getChild("Pupil26");
		this.body19 = this.eyeSocket4.getChild("body19");
		this.Brain33 = this.leftJawTop2.getChild("Brain33");
		this.Brain34 = this.leftJawTop2.getChild("Brain34");
		this.Brain35 = this.leftJawTop2.getChild("Brain35");
		this.Brain36 = this.leftJawTop2.getChild("Brain36");
		this.Brain37 = this.leftJawTop2.getChild("Brain37");
		this.Eye31 = this.leftJawTop2.getChild("Eye31");
		this.Pupil31 = this.Eye31.getChild("Pupil31");
		this.Eye32 = this.leftJawTop2.getChild("Eye32");
		this.Pupil32 = this.Eye32.getChild("Pupil32");
		this.Eye33 = this.leftJawTop2.getChild("Eye33");
		this.Pupil33 = this.Eye33.getChild("Pupil33");
		this.Eye35 = this.leftJawTop2.getChild("Eye35");
		this.Pupil35 = this.Eye35.getChild("Pupil35");
		this.teeth7 = this.leftJawTop.getChild("teeth7");
		this.Eye23 = this.leftJawTop.getChild("Eye23");
		this.Pupil23 = this.Eye23.getChild("Pupil23");
		this.Eye27 = this.leftJawTop.getChild("Eye27");
		this.Pupil27 = this.Eye27.getChild("Pupil27");
		this.Eye28 = this.leftJawTop.getChild("Eye28");
		this.Pupil28 = this.Eye28.getChild("Pupil28");
		this.Eye29 = this.leftJawTop.getChild("Eye29");
		this.Pupil29 = this.Eye29.getChild("Pupil29");
		this.Eye30 = this.leftJawTop.getChild("Eye30");
		this.Pupil30 = this.Eye30.getChild("Pupil30");
		this.Brain28 = this.leftJawTop.getChild("Brain28");
		this.Brain29 = this.leftJawTop.getChild("Brain29");
		this.Brain30 = this.leftJawTop.getChild("Brain30");
		this.Brain31 = this.leftJawTop.getChild("Brain31");
		this.Brain32 = this.leftJawTop.getChild("Brain32");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -24.0F, 0.0F, 0.0F, 3.1416F, -3.1416F));

		PartDefinition toothMount = body.addOrReplaceChild("toothMount", CubeListBuilder.create().texOffs(-29, 44).mirror().addBox(-84.0F, -41.0F, -15.0F, 13.0F, 0.0F, 30.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(-29, 7).addBox(-12.0F, -41.0F, -15.0F, 13.0F, 0.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(31.0F, 6.0F, 29.0F, 0.0F, -0.6981F, 0.0F));

		PartDefinition cube_r1 = toothMount.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(-29, 44).addBox(-14.0F, 0.0F, -15.0F, 13.0F, 0.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.0F, -47.0F, 27.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r2 = toothMount.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(-29, 44).addBox(-14.0F, 0.0F, -15.0F, 13.0F, 0.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-28.0F, -37.0F, 35.0F, 0.0F, -1.1781F, 0.0F));

		PartDefinition cube_r3 = toothMount.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(-29, 7).addBox(-14.0F, 0.0F, -15.0F, 13.0F, 0.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -36.0F, -13.0F, 0.0F, 0.1745F, 0.0F));

		PartDefinition cube_r4 = toothMount.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(-29, 7).addBox(-14.0F, 0.0F, -15.0F, 13.0F, 0.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, -36.0F, 19.0F, 0.0F, -0.6109F, 0.0F));

		PartDefinition cube_r5 = toothMount.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(-29, 7).addBox(-14.0F, 0.0F, -15.0F, 13.0F, 0.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-43.0F, -48.0F, -48.0F, 0.0F, 1.6144F, 0.0F));

		PartDefinition cube_r6 = toothMount.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(-29, 7).addBox(-14.0F, 0.0F, -15.0F, 13.0F, 0.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-48.0F, -32.0F, -41.0F, 0.0F, 1.6581F, 0.0F));

		PartDefinition cube_r7 = toothMount.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(-29, 38).addBox(-14.0F, 0.0F, -15.0F, 13.0F, 0.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-60.0F, -41.0F, -41.0F, 0.0F, 1.9199F, 0.0F));

		PartDefinition cube_r8 = toothMount.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(-29, 38).addBox(-14.0F, 0.0F, -15.0F, 13.0F, 0.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0F, -46.0F, -23.0F, 0.0F, 0.829F, 0.0F));

		PartDefinition cube_r9 = toothMount.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(-29, 7).addBox(-14.0F, 0.0F, -15.0F, 13.0F, 0.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.0F, -41.0F, -35.0F, 0.0F, 0.829F, 0.0F));

		PartDefinition cube_r10 = toothMount.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(-29, 7).mirror().addBox(1.0F, 0.0F, -15.0F, 13.0F, 0.0F, 30.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-75.0F, -35.0F, 19.0F, 0.0436F, 0.6981F, 0.0F));

		PartDefinition cube_r11 = toothMount.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(-29, 7).mirror().addBox(1.0F, 0.0F, -15.0F, 13.0F, 0.0F, 30.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-70.0F, -40.0F, 23.0F, -0.2618F, 0.6981F, 0.0F));

		PartDefinition cube_r12 = toothMount.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(-29, 38).mirror().addBox(1.0F, 0.0F, -15.0F, 13.0F, 0.0F, 30.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-70.0F, -50.0F, 23.0F, 0.0436F, 0.6981F, 0.0F));

		PartDefinition cube_r13 = toothMount.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(-29, 38).mirror().addBox(1.0F, 0.0F, -15.0F, 13.0F, 0.0F, 30.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-79.0F, -33.0F, -20.0F, 0.0F, -0.48F, 0.0F));

		PartDefinition cube_r14 = toothMount.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(-29, 44).mirror().addBox(1.0F, 0.0F, -15.0F, 13.0F, 0.0F, 30.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-81.0F, -47.0F, -21.0F, 0.0F, -0.6545F, 0.0F));

		PartDefinition cube_r15 = toothMount.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(-29, 38).addBox(-14.0F, 0.0F, -15.0F, 13.0F, 0.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-45.0F, -41.0F, 39.0F, 0.0F, -1.6581F, 0.0F));

		PartDefinition shape = body.addOrReplaceChild("shape", CubeListBuilder.create().texOffs(0, 0).addBox(-48.0F, -64.0F, -48.0F, 96.0F, 72.0F, 96.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-19.0F, -20.0F, -41.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 48.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r16 = shape.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(362, 877).addBox(-4.0F, 5.0F, -11.0F, 18.0F, 30.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, -62.0F, 43.0F, 0.2006F, -1.0584F, -0.2645F));

		PartDefinition cube_r17 = shape.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(351, 877).addBox(-15.0F, -11.0F, -11.0F, 29.0F, 46.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.0F, -34.0F, 43.0F, 0.1007F, -0.2368F, -0.1128F));

		PartDefinition cube_r18 = shape.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(343, 863).addBox(-9.0F, -11.0F, -13.0F, 14.0F, 46.0F, 31.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(48.0F, -34.0F, 16.0F, 0.4498F, -0.2368F, -0.1128F));

		PartDefinition cube_r19 = shape.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(344, 873).addBox(-25.0F, -41.0F, -1.0F, 39.0F, 41.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.0F, 0.0F, -50.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r20 = shape.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(332, 856).addBox(-14.0F, -42.0F, -12.0F, 15.0F, 42.0F, 40.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-49.0F, -13.0F, -25.0F, 0.5736F, 0.0747F, 0.2808F));

		PartDefinition cube_r21 = shape.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(335, 867).addBox(-14.0F, -42.0F, -1.0F, 15.0F, 42.0F, 29.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-49.0F, 0.0F, -25.0F, 0.2284F, 0.298F, 0.0681F));

		PartDefinition cube_r22 = shape.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(345, 880).addBox(-28.0F, -23.0F, -7.0F, 28.0F, 23.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -55.0F, -48.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r23 = shape.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(0, 426).addBox(-33.0F, -32.0F, -7.0F, 64.0F, 32.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -61.0F, -41.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r24 = shape.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(336, 881).addBox(-9.0F, -24.0F, -8.0F, 16.0F, 24.0F, 28.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(50.0F, -56.0F, 0.0F, -0.2182F, 0.0F, 0.3927F));

		PartDefinition cube_r25 = shape.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(160, 256).addBox(-9.0F, -32.0F, -33.0F, 16.0F, 32.0F, 64.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(41.0F, -61.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition cube_r26 = shape.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(384, 116).addBox(-31.0F, -32.0F, -9.0F, 64.0F, 32.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -61.0F, 41.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r27 = shape.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(0, 256).addBox(-7.0F, -32.0F, -31.0F, 16.0F, 32.0F, 64.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-41.0F, -61.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition cube_r28 = shape.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(576, 0).addBox(-16.0F, -32.0F, -18.0F, 32.0F, 32.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(38.0F, -62.0F, 38.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r29 = shape.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(576, 64).addBox(-16.0F, -32.0F, -18.0F, 32.0F, 32.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(38.0F, -62.0F, -36.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r30 = shape.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(576, 0).addBox(-16.0F, -32.0F, -18.0F, 32.0F, 32.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-37.0F, -62.0F, 39.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r31 = shape.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(538, 390).addBox(-16.0F, -32.0F, -18.0F, 32.0F, 32.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-37.0F, -62.0F, -35.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition rib2 = shape.addOrReplaceChild("rib2", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.809F, -14.4991F, -41.6957F, -2.1097F, -1.0199F, -0.9007F));

		PartDefinition rib_r1 = rib2.addOrReplaceChild("rib_r1", CubeListBuilder.create().texOffs(28, 215).addBox(-13.0F, -1.0F, -3.0F, 16.0F, 7.0F, 7.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(-30.691F, -6.5009F, 5.4957F, -0.3434F, 0.4981F, -0.4535F));

		PartDefinition rib_r2 = rib2.addOrReplaceChild("rib_r2", CubeListBuilder.create().texOffs(28, 215).addBox(-13.0F, -1.0F, -3.0F, 16.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.191F, -8.0009F, -0.3043F, -0.0704F, 0.3352F, -0.1051F));

		PartDefinition rib_r3 = rib2.addOrReplaceChild("rib_r3", CubeListBuilder.create().texOffs(28, 215).addBox(-16.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-1.191F, -2.5009F, -0.3043F, 0.0F, 0.0F, 0.3054F));

		PartDefinition rib = shape.addOrReplaceChild("rib", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.809F, -0.4991F, -38.6957F, 0.2933F, -0.4926F, -0.5994F));

		PartDefinition rib_r4 = rib.addOrReplaceChild("rib_r4", CubeListBuilder.create().texOffs(28, 215).addBox(-13.0F, -1.0F, -3.0F, 16.0F, 7.0F, 7.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(-30.691F, -6.5009F, 5.4957F, -0.3434F, 0.4981F, -0.4535F));

		PartDefinition rib_r5 = rib.addOrReplaceChild("rib_r5", CubeListBuilder.create().texOffs(28, 215).addBox(-13.0F, -1.0F, -3.0F, 16.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.191F, -8.0009F, -0.3043F, -0.0704F, 0.3352F, -0.1051F));

		PartDefinition rib_r6 = rib.addOrReplaceChild("rib_r6", CubeListBuilder.create().texOffs(28, 215).addBox(-16.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-1.191F, -2.5009F, -0.3043F, 0.0F, 0.0F, 0.3054F));

		PartDefinition crown = shape.addOrReplaceChild("crown", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r32 = crown.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(572, 914).addBox(-17.0F, -20.0F, -1.0F, 22.0F, 26.0F, 51.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(43.0F, -32.0F, 32.0F, -0.6863F, -0.4176F, -2.0305F));

		PartDefinition cube_r33 = crown.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(572, 914).addBox(-17.0F, -20.0F, -1.0F, 22.0F, 26.0F, 51.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(35.0F, -30.0F, 49.0F, 1.0862F, -0.638F, 2.1332F));

		PartDefinition cube_r34 = crown.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(572, 914).addBox(-17.0F, -20.0F, -1.0F, 22.0F, 26.0F, 51.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(39.0F, -37.0F, 33.0F, -0.7617F, -0.2143F, -1.7902F));

		PartDefinition cube_r35 = crown.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(572, 914).addBox(-17.0F, -20.0F, -1.0F, 22.0F, 26.0F, 51.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(31.0F, -22.0F, 48.0F, 1.345F, 0.1231F, 1.4468F));

		PartDefinition cube_r36 = crown.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(572, 914).addBox(-17.0F, -20.0F, -1.0F, 22.0F, 26.0F, 51.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(41.0F, -22.0F, 36.0F, 0.1853F, 0.5909F, 0.2596F));

		PartDefinition spike3 = crown.addOrReplaceChild("spike3", CubeListBuilder.create().texOffs(150, 194).addBox(-5.0139F, -71.3697F, -4.7119F, 0.0F, 16.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(148, 221).addBox(-6.5139F, -55.3697F, -2.7119F, 3.0F, 16.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(129, 217).addBox(-5.0139F, -55.3697F, -4.7119F, 0.0F, 16.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(129, 224).addBox(-8.5139F, -55.3697F, -1.2119F, 7.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(148, 221).addBox(-6.5139F, -39.3697F, -2.7119F, 3.0F, 16.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(129, 217).addBox(-5.0139F, -39.3697F, -4.7119F, 0.0F, 16.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(129, 224).addBox(-8.5139F, -39.3697F, -1.2119F, 7.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(148, 221).addBox(-6.5139F, -23.3697F, -2.7119F, 3.0F, 16.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(129, 217).addBox(-5.0139F, -23.3697F, -4.7119F, 0.0F, 16.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(35.0F, -19.0F, 22.0F, -0.8219F, 0.725F, 0.5873F));

		PartDefinition cube_r37 = spike3.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(150, 194).addBox(0.0F, -16.0F, -3.5F, 0.0F, 16.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0139F, -55.3697F, -1.2119F, 0.0F, 1.5272F, 0.0F));

		PartDefinition spike2 = crown.addOrReplaceChild("spike2", CubeListBuilder.create().texOffs(150, 194).addBox(-5.0139F, -71.3697F, -4.7119F, 0.0F, 16.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(148, 221).addBox(-6.5139F, -55.3697F, -2.7119F, 3.0F, 16.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(129, 217).addBox(-5.0139F, -55.3697F, -4.7119F, 0.0F, 16.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(129, 224).addBox(-8.5139F, -55.3697F, -1.2119F, 7.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(148, 221).addBox(-6.5139F, -39.3697F, -2.7119F, 3.0F, 16.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(129, 217).addBox(-5.0139F, -39.3697F, -4.7119F, 0.0F, 16.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(129, 224).addBox(-8.5139F, -39.3697F, -1.2119F, 7.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(148, 221).addBox(-6.5139F, -23.3697F, -2.7119F, 3.0F, 16.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(129, 217).addBox(-5.0139F, -23.3697F, -4.7119F, 0.0F, 16.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(35.0F, -13.0F, 22.0F, -1.3063F, 0.6597F, 0.5121F));

		PartDefinition cube_r38 = spike2.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(150, 194).addBox(0.0F, -16.0F, -3.5F, 0.0F, 16.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0139F, -55.3697F, -1.2119F, 0.0F, 1.5272F, 0.0F));

		PartDefinition rib4 = crown.addOrReplaceChild("rib4", CubeListBuilder.create(), PartPose.offsetAndRotation(32.191F, -11.4991F, 35.3043F, -0.966F, 1.0019F, -2.9684F));

		PartDefinition rib_r7 = rib4.addOrReplaceChild("rib_r7", CubeListBuilder.create().texOffs(28, 215).addBox(-13.0F, -1.0F, -3.0F, 16.0F, 7.0F, 7.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(-30.691F, -6.5009F, 5.4957F, -0.3434F, 0.4981F, -0.4535F));

		PartDefinition rib_r8 = rib4.addOrReplaceChild("rib_r8", CubeListBuilder.create().texOffs(28, 215).addBox(-13.0F, -1.0F, -3.0F, 16.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.191F, -8.0009F, -0.3043F, -0.0704F, 0.3352F, -0.1051F));

		PartDefinition rib_r9 = rib4.addOrReplaceChild("rib_r9", CubeListBuilder.create().texOffs(28, 215).addBox(-16.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-1.191F, -2.5009F, -0.3043F, 0.0F, 0.0F, 0.3054F));

		PartDefinition rib3 = crown.addOrReplaceChild("rib3", CubeListBuilder.create(), PartPose.offsetAndRotation(45.191F, -25.4991F, 17.3043F, -2.8493F, 0.5376F, -2.8994F));

		PartDefinition rib_r10 = rib3.addOrReplaceChild("rib_r10", CubeListBuilder.create().texOffs(28, 215).addBox(-13.0F, -1.0F, -3.0F, 16.0F, 7.0F, 7.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(-30.691F, -6.5009F, 5.4957F, -0.3434F, 0.4981F, -0.4535F));

		PartDefinition rib_r11 = rib3.addOrReplaceChild("rib_r11", CubeListBuilder.create().texOffs(28, 215).addBox(-13.0F, -1.0F, -3.0F, 16.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.191F, -8.0009F, -0.3043F, -0.0704F, 0.3352F, -0.1051F));

		PartDefinition rib_r12 = rib3.addOrReplaceChild("rib_r12", CubeListBuilder.create().texOffs(28, 215).addBox(-16.0F, -2.0F, -4.0F, 19.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-1.191F, -2.5009F, -0.3043F, 0.0F, 0.0F, 0.3054F));

		PartDefinition spike = crown.addOrReplaceChild("spike", CubeListBuilder.create().texOffs(150, 194).addBox(0.0F, -95.0F, -3.5F, 0.0F, 16.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(148, 221).addBox(-1.5F, -79.0F, -1.5F, 3.0F, 16.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(129, 217).addBox(0.0F, -79.0F, -3.5F, 0.0F, 16.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(129, 224).addBox(-3.5F, -79.0F, 0.0F, 7.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(148, 221).addBox(-1.5F, -63.0F, -1.5F, 3.0F, 16.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(129, 217).addBox(0.0F, -63.0F, -3.5F, 0.0F, 16.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(129, 224).addBox(-3.5F, -63.0F, 0.0F, 7.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(148, 221).addBox(-1.5F, -47.0F, -1.5F, 3.0F, 16.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(129, 217).addBox(0.0F, -47.0F, -3.5F, 0.0F, 16.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(129, 224).addBox(-3.5F, -47.0F, 0.0F, 7.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(148, 221).addBox(-1.5F, -31.0F, -1.5F, 3.0F, 16.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(129, 217).addBox(0.0F, -31.0F, -3.5F, 0.0F, 16.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(129, 224).addBox(-3.5F, -31.0F, 0.0F, 7.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(148, 221).addBox(-1.5F, -16.0F, -1.5F, 3.0F, 16.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(129, 217).addBox(0.0F, -16.0F, -3.5F, 0.0F, 16.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(129, 224).addBox(-3.5F, -16.0F, 0.0F, 7.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(129, 217).addBox(0.0F, -79.0F, -3.5F, 0.0F, 16.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(129, 224).addBox(-3.5F, -79.0F, 0.0F, 7.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(41.0F, -24.0F, 42.0F, -0.9846F, 0.7198F, 0.6119F));

		PartDefinition cube_r39 = spike.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(150, 194).addBox(0.0F, -16.0F, -3.5F, 0.0F, 16.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -79.0F, 0.0F, 0.0F, 1.5272F, 0.0F));

		PartDefinition skeleton = spike.addOrReplaceChild("skeleton", CubeListBuilder.create(), PartPose.offset(-2.0F, -56.0F, -1.0F));

		PartDefinition head = skeleton.addOrReplaceChild("head", CubeListBuilder.create().texOffs(224, 208).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -12.0F, 0.0F, -2.0334F, -0.9521F, 0.3859F));

		PartDefinition sBody = skeleton.addOrReplaceChild("sBody", CubeListBuilder.create().texOffs(240, 224).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -12.0F, 0.0F, 0.1309F, 0.0F, 0.0F));

		PartDefinition left_arm = skeleton.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(264, 224).mirror().addBox(-1.0F, -2.0F, -1.0F, 2.0F, 12.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(7.0F, -10.0F, 0.0F, -0.48F, 0.0F, 0.0F));

		PartDefinition right_arm = skeleton.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(264, 224).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 12.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -10.0F, 0.0F, 0.48F, 0.0F, 0.0F));

		PartDefinition left_leg = skeleton.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(224, 224).mirror().addBox(-1.0F, 0.0F, 0.0F, 2.0F, 12.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3054F));

		PartDefinition right_leg = skeleton.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(224, 224).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 12.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.2182F));

		PartDefinition arch = body.addOrReplaceChild("arch", CubeListBuilder.create(), PartPose.offsetAndRotation(-65.505F, -38.5112F, 4.809F, 0.0F, -1.5708F, -1.0036F));

		PartDefinition cube_r40 = arch.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(1, 897).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.0F, 28.0F, 59.0F, 0.0F, -0.4363F, -1.2654F));

		PartDefinition cube_r41 = arch.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(1, 897).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.0F, 13.0F, 37.0F, 0.0F, -0.48F, -1.2654F));

		PartDefinition cube_r42 = arch.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(0, 895).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 29.0F, 62.0F, 0.0898F, -0.361F, -1.9911F));

		PartDefinition cube_r43 = arch.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(0, 895).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 14.0F, 37.0F, 0.0898F, -0.361F, -1.9911F));

		PartDefinition cube_r44 = arch.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(0, 895).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 6.0F, 6.0F, 0.0844F, -0.1002F, -1.9677F));

		PartDefinition cube_r45 = arch.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(1, 897).addBox(-30.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-22.0F, 0.0F, 6.0F, 0.0F, -0.1309F, -1.2654F));

		PartDefinition plane_r1 = arch.addOrReplaceChild("plane_r1", CubeListBuilder.create().texOffs(184, 824).addBox(0.0F, -25.8474F, -5.4995F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.75F, 11.2783F, 74.4721F, -0.8999F, 0.2128F, 0.1339F));

		PartDefinition Ridge_r1 = arch.addOrReplaceChild("Ridge_r1", CubeListBuilder.create().texOffs(54, 878).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.75F, 11.2783F, 74.4721F, -0.6381F, 0.2128F, 0.1339F));

		PartDefinition plane_r2 = arch.addOrReplaceChild("plane_r2", CubeListBuilder.create().texOffs(186, 856).addBox(0.0F, -27.8474F, -5.4995F, 0.0F, 32.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.75F, -1.7217F, 52.4721F, -0.457F, 0.173F, 0.1329F));

		PartDefinition Ridge_r2 = arch.addOrReplaceChild("Ridge_r2", CubeListBuilder.create().texOffs(54, 878).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.75F, -1.7217F, 52.4721F, -0.1952F, 0.173F, 0.1329F));

		PartDefinition plane_r3 = arch.addOrReplaceChild("plane_r3", CubeListBuilder.create().texOffs(190, 890).addBox(0.0F, -25.8474F, -5.4995F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.75F, -10.7217F, 30.4721F, -0.48F, 0.0F, 0.1309F));

		PartDefinition Ridge_r3 = arch.addOrReplaceChild("Ridge_r3", CubeListBuilder.create().texOffs(54, 878).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.75F, -10.7217F, 30.4721F, -0.2182F, 0.0F, 0.1309F));

		PartDefinition plane_r4 = arch.addOrReplaceChild("plane_r4", CubeListBuilder.create().texOffs(184, 824).addBox(0.0F, -27.8474F, -5.4995F, 0.0F, 32.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, -14.2217F, 8.4721F, -0.3491F, 0.0F, -0.1745F));

		PartDefinition Ridge_r4 = arch.addOrReplaceChild("Ridge_r4", CubeListBuilder.create().texOffs(54, 878).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, -15.2217F, 8.4721F, -0.0873F, 0.0F, -0.1745F));

		PartDefinition Base_r1 = arch.addOrReplaceChild("Base_r1", CubeListBuilder.create().texOffs(0, 847).addBox(-12.0F, 0.0F, -3.0F, 23.0F, 29.0F, 39.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, 11.7967F, 68.8776F, -0.7854F, 0.0F, 0.0F));

		PartDefinition Base_r2 = arch.addOrReplaceChild("Base_r2", CubeListBuilder.create().texOffs(0, 847).addBox(-11.0F, 0.0F, -3.0F, 21.0F, 29.0F, 39.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -5.2033F, 33.8776F, -0.3927F, 0.0F, 0.0F));

		PartDefinition Base_r3 = arch.addOrReplaceChild("Base_r3", CubeListBuilder.create().texOffs(0, 847).addBox(-12.0F, 0.0F, -4.0F, 23.0F, 25.0F, 33.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -12.2033F, 3.8776F, -0.2182F, 0.0F, 0.0F));

		PartDefinition Base_r4 = arch.addOrReplaceChild("Base_r4", CubeListBuilder.create().texOffs(0, 847).addBox(-20.0F, -7.0F, -1.0F, 27.0F, 18.0F, 56.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.0F, 87.0F, 68.0F, 1.2654F, 0.0F, 0.0F));

		PartDefinition arch2 = body.addOrReplaceChild("arch2", CubeListBuilder.create(), PartPose.offsetAndRotation(65.505F, -38.5112F, 4.809F, 0.0F, 1.5708F, 1.0036F));

		PartDefinition cube_r46 = arch2.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(1, 897).addBox(-6.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.0F, 28.0F, 59.0F, 0.0F, 0.4363F, 1.2654F));

		PartDefinition cube_r47 = arch2.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(1, 897).addBox(-6.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.0F, 13.0F, 37.0F, 0.0F, 0.48F, 1.2654F));

		PartDefinition cube_r48 = arch2.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(1, 897).addBox(-6.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 29.0F, 62.0F, 0.0898F, 0.361F, 1.9911F));

		PartDefinition cube_r49 = arch2.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(1, 897).addBox(-6.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 14.0F, 37.0F, 0.0898F, 0.361F, 1.9911F));

		PartDefinition cube_r50 = arch2.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(1, 897).addBox(-6.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 6.0F, 6.0F, 0.0844F, 0.1002F, 1.9677F));

		PartDefinition cube_r51 = arch2.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(1, 897).addBox(-6.0F, -2.0F, -3.0F, 36.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(22.0F, 0.0F, 6.0F, 0.0F, 0.1309F, 1.2654F));

		PartDefinition plane_r5 = arch2.addOrReplaceChild("plane_r5", CubeListBuilder.create().texOffs(184, 824).addBox(0.0F, -25.8474F, -5.4995F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.75F, 17.2783F, 79.4721F, -0.9287F, 0.0035F, -0.1308F));

		PartDefinition Ridge_r5 = arch2.addOrReplaceChild("Ridge_r5", CubeListBuilder.create().texOffs(59, 867).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.75F, 17.2783F, 79.4721F, -0.6669F, 0.0035F, -0.1308F));

		PartDefinition plane_r6 = arch2.addOrReplaceChild("plane_r6", CubeListBuilder.create().texOffs(186, 856).addBox(0.0F, -27.8474F, -5.4995F, 0.0F, 32.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.75F, 1.2783F, 58.4721F, -0.457F, -0.173F, -0.1329F));

		PartDefinition Ridge_r6 = arch2.addOrReplaceChild("Ridge_r6", CubeListBuilder.create().texOffs(59, 867).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.75F, 1.2783F, 58.4721F, -0.1952F, -0.173F, -0.1329F));

		PartDefinition plane_r7 = arch2.addOrReplaceChild("plane_r7", CubeListBuilder.create().texOffs(190, 890).addBox(0.0F, -25.8474F, -5.4995F, 0.0F, 30.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.75F, -7.7217F, 35.4721F, -0.48F, 0.0F, -0.1309F));

		PartDefinition Ridge_r7 = arch2.addOrReplaceChild("Ridge_r7", CubeListBuilder.create().texOffs(59, 867).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.75F, -7.7217F, 35.4721F, -0.2182F, 0.0F, -0.1309F));

		PartDefinition plane_r8 = arch2.addOrReplaceChild("plane_r8", CubeListBuilder.create().texOffs(186, 856).addBox(0.0F, -27.8474F, -5.4995F, 0.0F, 32.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.5F, -14.2217F, 8.4721F, -0.3491F, 0.0F, 0.0F));

		PartDefinition Ridge_r8 = arch2.addOrReplaceChild("Ridge_r8", CubeListBuilder.create().texOffs(59, 867).addBox(-2.0F, 2.0868F, -6.9792F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.5F, -15.2217F, 8.4721F, -0.0873F, 0.0F, 0.0F));

		PartDefinition Base_r5 = arch2.addOrReplaceChild("Base_r5", CubeListBuilder.create().texOffs(0, 847).addBox(-11.0F, 0.0F, -3.0F, 23.0F, 29.0F, 39.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, 11.7967F, 68.8776F, -0.7854F, 0.0F, 0.0F));

		PartDefinition Base_r6 = arch2.addOrReplaceChild("Base_r6", CubeListBuilder.create().texOffs(19, 854).addBox(-10.0F, 0.0F, -3.0F, 21.0F, 29.0F, 39.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, -5.2033F, 33.8776F, -0.3927F, 0.0F, 0.0F));

		PartDefinition Base_r7 = arch2.addOrReplaceChild("Base_r7", CubeListBuilder.create().texOffs(0, 847).addBox(-11.0F, 0.0F, -4.0F, 23.0F, 25.0F, 33.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, -12.2033F, 3.8776F, -0.2182F, 0.0F, 0.0F));

		PartDefinition Base_r8 = arch2.addOrReplaceChild("Base_r8", CubeListBuilder.create().texOffs(0, 847).addBox(-7.0F, -7.0F, -1.0F, 27.0F, 18.0F, 56.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.0F, 87.0F, 68.0F, 1.2654F, 0.0F, 0.0F));

		PartDefinition Connector = body.addOrReplaceChild("Connector", CubeListBuilder.create(), PartPose.offset(0.0F, 64.0F, 0.0F));

		PartDefinition cube_r52 = Connector.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(277, 852).addBox(-32.0F, -16.0F, -27.0F, 56.0F, 32.0F, 56.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7124F, 2.9572F, 10.3224F, 0.2568F, 0.777F, 0.1904F));

		PartDefinition cube_r53 = Connector.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(277, 852).addBox(-32.0F, -16.0F, -24.0F, 56.0F, 32.0F, 56.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2876F, 1.9572F, -19.3224F, -0.2568F, 0.777F, -0.1904F));

		PartDefinition bottomJaw = body.addOrReplaceChild("bottomJaw", CubeListBuilder.create().texOffs(0, 586).addBox(-17.0F, -80.0F, -9.0F, 32.0F, 80.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -38.0F, -60.0F));

		PartDefinition cube_r54 = bottomJaw.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(328, 894).addBox(0.0F, -9.0F, -15.0F, 29.0F, 25.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.0F, -34.0F, 1.0F, -0.5938F, -0.1074F, 0.8815F));

		PartDefinition cube_r55 = bottomJaw.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(328, 894).addBox(0.0F, -9.0F, -15.0F, 29.0F, 25.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -54.0F, -8.0F, -0.3432F, -0.6707F, 0.5106F));

		PartDefinition cube_r56 = bottomJaw.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(146, 778).addBox(0.0F, -9.0F, -15.0F, 29.0F, 12.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -72.0F, 2.0F, -0.3432F, -0.6707F, 0.5106F));

		PartDefinition cube_r57 = bottomJaw.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(670, 718).addBox(-29.0F, -9.0F, -15.0F, 29.0F, 29.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -5.0F, 2.0F, 0.1502F, 0.7286F, 0.2347F));

		PartDefinition cube_r58 = bottomJaw.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(361, 890).addBox(-29.0F, -12.0F, -15.0F, 21.0F, 31.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -37.0F, -7.0F, -0.0758F, 0.7385F, -0.118F));

		PartDefinition cube_r59 = bottomJaw.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(448, 164).addBox(-31.0F, -32.0F, -15.0F, 30.0F, 55.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -37.0F, 2.0F, 0.0F, 0.6981F, 0.0F));

		PartDefinition cube_r60 = bottomJaw.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(538, 454).addBox(-29.0F, -9.0F, -15.0F, 29.0F, 12.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -72.0F, 2.0F, -0.3432F, 0.6707F, -0.5106F));

		PartDefinition cube_r61 = bottomJaw.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(738, 117).addBox(0.0F, -9.0F, -15.0F, 29.0F, 30.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -5.0F, 2.0F, 0.1502F, -0.7286F, -0.2347F));

		PartDefinition cube_r62 = bottomJaw.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(708, 424).addBox(1.0F, -32.0F, -15.0F, 30.0F, 55.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -37.0F, 2.0F, 0.0F, -0.6981F, 0.0F));

		PartDefinition bottomJaw2 = bottomJaw.addOrReplaceChild("bottomJaw2", CubeListBuilder.create().texOffs(96, 565).addBox(-17.0F, -80.0F, -9.0F, 32.0F, 83.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -80.0F, 0.0F, -0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r63 = bottomJaw2.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(224, 778).addBox(0.0F, -9.0F, -15.0F, 29.0F, 12.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -72.0F, 2.0F, -0.3432F, -0.6707F, 0.5106F));

		PartDefinition cube_r64 = bottomJaw2.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(345, 872).addBox(-31.0F, 0.0F, -15.0F, 20.0F, 23.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(34.0F, -2.0F, 16.0F, -0.5106F, -0.3289F, 1.2731F));

		PartDefinition cube_r65 = bottomJaw2.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(345, 872).addBox(-31.0F, 0.0F, -15.0F, 20.0F, 23.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.0F, 11.0F, 3.0F, 0.4493F, -0.3289F, 1.2731F));

		PartDefinition cube_r66 = bottomJaw2.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(340, 867).addBox(-31.0F, 0.0F, -15.0F, 20.0F, 20.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -31.0F, -23.0F, 0.7367F, 0.6825F, 1.1138F));

		PartDefinition cube_r67 = bottomJaw2.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(345, 872).addBox(-31.0F, 0.0F, -15.0F, 20.0F, 23.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -37.0F, -12.0F, 0.0F, 0.829F, 0.0F));

		PartDefinition cube_r68 = bottomJaw2.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(704, 0).addBox(-31.0F, -32.0F, -15.0F, 30.0F, 55.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -37.0F, 2.0F, 0.0F, 0.6981F, 0.0F));

		PartDefinition cube_r69 = bottomJaw2.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(448, 231).addBox(-29.0F, -9.0F, -15.0F, 29.0F, 14.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -5.0F, 2.0F, 0.1502F, 0.7286F, 0.2347F));

		PartDefinition cube_r70 = bottomJaw2.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(532, 757).addBox(-29.0F, -9.0F, -15.0F, 29.0F, 12.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -72.0F, 2.0F, -0.3432F, 0.6707F, -0.5106F));

		PartDefinition cube_r71 = bottomJaw2.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(68, 766).addBox(0.0F, -9.0F, -15.0F, 29.0F, 14.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -5.0F, 2.0F, 0.1502F, -0.7286F, -0.2347F));

		PartDefinition cube_r72 = bottomJaw2.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(335, 862).addBox(6.0F, -28.0F, -15.0F, 25.0F, 27.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -42.0F, -14.0F, -0.2795F, -0.6485F, 0.4436F));

		PartDefinition cube_r73 = bottomJaw2.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(708, 490).addBox(1.0F, -32.0F, -15.0F, 30.0F, 55.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -37.0F, 2.0F, 0.0F, -0.6981F, 0.0F));

		PartDefinition cube_r74 = bottomJaw2.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(256, 453).addBox(-7.9F, -8.0F, -15.0F, 16.0F, 16.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, -80.0F, 7.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition teeth2 = bottomJaw2.addOrReplaceChild("teeth2", CubeListBuilder.create(), PartPose.offset(0.0F, -11.0F, 0.0F));

		PartDefinition cube_r75 = teeth2.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(292, 816).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -46.0F, 3.0F, -1.5399F, 1.5091F, -1.6017F));

		PartDefinition cube_r76 = teeth2.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(292, 816).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.0F, -1.0F, 5.0F, -1.5399F, 1.5091F, -1.6017F));

		PartDefinition cube_r77 = teeth2.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(292, 816).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.0F, -31.0F, 9.0F, -0.2326F, 1.3001F, -0.2862F));

		PartDefinition cube_r78 = teeth2.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(256, 845).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0F, -72.0F, 2.0F, -0.0574F, 0.013F, -0.0473F));

		PartDefinition cube_r79 = teeth2.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(258, 880).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, -66.0F, 2.0F, -0.0522F, -0.4019F, 0.367F));

		PartDefinition cube_r80 = teeth2.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(256, 845).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0F, -66.0F, 2.0F, -0.0522F, 0.4019F, -0.367F));

		PartDefinition cube_r81 = teeth2.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(292, 848).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-31.0F, -50.0F, 14.0F, 0.6391F, 0.8364F, 0.7637F));

		PartDefinition cube_r82 = teeth2.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(292, 816).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.0F, -9.0F, 9.0F, -0.9355F, 1.4942F, -0.9959F));

		PartDefinition cube_r83 = teeth2.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(292, 816).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.0F, -31.0F, 9.0F, -2.9379F, 1.2613F, -3.0091F));

		PartDefinition cube_r84 = teeth2.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(292, 832).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-33.0F, -31.0F, 13.0F, -0.1325F, 1.0853F, -0.1791F));

		PartDefinition cube_r85 = teeth2.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(294, 880).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(32.0F, -9.0F, 16.0F, 0.0F, -0.9599F, 0.0F));

		PartDefinition cube_r86 = teeth2.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(294, 864).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(33.0F, -30.0F, 13.0F, 0.0339F, -1.0896F, -0.0087F));

		PartDefinition cube_r87 = teeth2.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(294, 880).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(33.0F, -50.0F, 17.0F, 0.7106F, -0.7818F, -0.8624F));

		PartDefinition cube_r88 = teeth2.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(292, 848).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-33.0F, -10.0F, 12.0F, 0.0F, 0.9599F, 0.0F));

		PartDefinition fangs2 = bottomJaw2.addOrReplaceChild("fangs2", CubeListBuilder.create(), PartPose.offset(0.0F, -2.0F, 0.0F));

		PartDefinition cube_r89 = fangs2.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(21, 32).addBox(1.0F, -35.0F, -1.0F, 0.0F, 35.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -11.0F, 8.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r90 = fangs2.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(21, 32).addBox(1.0F, -35.0F, -1.0F, 0.0F, 35.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -32.0F, 8.0F, 0.0F, 0.0F, -0.3054F));

		PartDefinition cube_r91 = fangs2.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(21, 32).addBox(1.0F, -35.0F, -1.0F, 0.0F, 35.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -28.0F, 8.0F, 0.0F, 0.0F, 0.1745F));

		PartDefinition cube_r92 = fangs2.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(21, 32).addBox(1.0F, -35.0F, -1.0F, 0.0F, 35.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, -16.0F, 8.0F, 0.0F, 0.0F, -0.1309F));

		PartDefinition cube_r93 = fangs2.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(21, 32).addBox(1.0F, -35.0F, -1.0F, 0.0F, 35.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, 0.0F, 8.0F, 0.0F, 0.0F, 0.1309F));

		PartDefinition teeth = bottomJaw.addOrReplaceChild("teeth", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r94 = teeth.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(292, 816).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.0F, -3.0F, 7.0F, -2.9809F, 1.1754F, -3.0549F));

		PartDefinition cube_r95 = teeth.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(292, 816).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.0F, -27.0F, 5.0F, -2.9809F, 1.1754F, -3.0549F));

		PartDefinition cube_r96 = teeth.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(292, 816).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.0F, -51.0F, 5.0F, -2.9809F, 1.1754F, -3.0549F));

		PartDefinition cube_r97 = teeth.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(292, 816).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.0F, -3.0F, 7.0F, -0.2756F, 1.3424F, -0.3306F));

		PartDefinition cube_r98 = teeth.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(292, 816).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(22.0F, -28.0F, 9.0F, -0.2756F, 1.3424F, -0.3306F));

		PartDefinition cube_r99 = teeth.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(292, 816).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, -57.0F, 3.0F, -1.5399F, 1.5091F, -1.6017F));

		PartDefinition cube_r100 = teeth.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(292, 832).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-31.0F, -50.0F, 14.0F, -0.1141F, 0.9987F, -0.1578F));

		PartDefinition cube_r101 = teeth.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(292, 848).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-33.0F, -27.0F, 13.0F, -0.1325F, 1.0853F, -0.1791F));

		PartDefinition cube_r102 = teeth.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(294, 864).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(32.0F, -5.0F, 16.0F, 0.2431F, -0.9386F, -0.2982F));

		PartDefinition cube_r103 = teeth.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(294, 880).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(33.0F, -30.0F, 13.0F, -0.1325F, -1.0853F, 0.1791F));

		PartDefinition cube_r104 = teeth.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(294, 864).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(35.0F, -50.0F, 13.0F, 0.0902F, -1.0003F, -0.0847F));

		PartDefinition cube_r105 = teeth.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(292, 848).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-32.0F, -5.0F, 16.0F, 0.0F, 0.9599F, 0.0F));

		PartDefinition fangs = bottomJaw.addOrReplaceChild("fangs", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r106 = fangs.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(21, 32).addBox(1.0F, -35.0F, -1.0F, 0.0F, 35.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, 0.0F, 8.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r107 = fangs.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(21, 32).addBox(1.0F, -35.0F, -1.0F, 0.0F, 35.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -41.0F, 8.0F, 0.0F, 0.0F, -0.3054F));

		PartDefinition cube_r108 = fangs.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(21, 32).addBox(1.0F, -35.0F, -1.0F, 0.0F, 35.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, -39.0F, 8.0F, 0.0F, 0.0F, 0.1745F));

		PartDefinition cube_r109 = fangs.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(21, 32).addBox(1.0F, -35.0F, -1.0F, 0.0F, 35.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, -16.0F, 8.0F, 0.0F, 0.0F, -0.1309F));

		PartDefinition cube_r110 = fangs.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(21, 32).addBox(1.0F, -35.0F, -1.0F, 0.0F, 35.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, 0.0F, 8.0F, 0.0F, 0.0F, 0.1309F));

		PartDefinition angleJoint = body.addOrReplaceChild("angleJoint", CubeListBuilder.create(), PartPose.offsetAndRotation(56.0F, -46.0F, -19.0F, 0.0F, 0.2182F, 0.0F));

		PartDefinition rightJaw = angleJoint.addOrReplaceChild("rightJaw", CubeListBuilder.create().texOffs(438, 256).addBox(-9.0F, -72.0F, -16.0F, 16.0F, 80.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r111 = rightJaw.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(343, 883).addBox(-9.0F, -76.0F, -7.0F, 15.0F, 27.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, 8.0F, -14.0F, 0.0941F, 0.4352F, 0.0188F));

		PartDefinition cube_r112 = rightJaw.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(626, 264).addBox(-9.0F, -79.0F, -13.0F, 15.0F, 79.0F, 23.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 8.0F, -14.0F, 0.1377F, 0.4352F, 0.0188F));

		PartDefinition cube_r113 = rightJaw.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(536, 480).addBox(-17.0F, -80.0F, -20.0F, 14.0F, 80.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, 8.0F, 15.0F, -0.2502F, -0.4858F, 0.0394F));

		PartDefinition cube_r114 = rightJaw.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(345, 859).addBox(-17.0F, -63.0F, -22.0F, 16.0F, 43.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.0F, 8.0F, 6.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition rightJaw2 = rightJaw.addOrReplaceChild("rightJaw2", CubeListBuilder.create().texOffs(442, 368).addBox(-9.0F, -79.0F, -16.0F, 16.0F, 80.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -73.0F, 0.0F, 0.0F, 0.0F, -0.4363F));

		PartDefinition cube_r115 = rightJaw2.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(234, 678).addBox(-17.0F, -80.0F, -22.0F, 12.0F, 73.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, 1.0F, 37.0F, 0.1187F, -0.2103F, -0.0016F));

		PartDefinition cube_r116 = rightJaw2.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(96, 664).addBox(-17.0F, -80.0F, -22.0F, 13.0F, 80.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.0F, 1.0F, -17.0F, -0.2706F, 0.2527F, -0.0692F));

		PartDefinition cube_r117 = rightJaw2.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(394, 699).addBox(-16.0F, -17.0F, -16.0F, 13.0F, 32.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, -78.0F, 5.0F, -0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r118 = rightJaw2.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(337, 877).addBox(-9.0F, -15.0F, -17.0F, 8.0F, 24.0F, 25.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.0F, -58.0F, 6.0F, 0.48F, 0.0873F, 0.0F));

		PartDefinition teeth4 = rightJaw2.addOrReplaceChild("teeth4", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0F, -16.0F, 4.0F, 0.0F, -1.6144F, 0.0F));

		PartDefinition cube_r119 = teeth4.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(292, 848).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -72.0F, 4.0F, 0.0157F, 0.2242F, 0.2824F));

		PartDefinition cube_r120 = teeth4.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(292, 848).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.0F, -55.0F, 9.0F, 0.0157F, 0.2242F, 0.2824F));

		PartDefinition cube_r121 = teeth4.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(292, 832).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-24.0F, -31.0F, 10.0F, -0.1512F, 0.3171F, 0.1716F));

		PartDefinition cube_r122 = teeth4.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(292, 816).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.0F, -25.0F, 9.0F, -0.2326F, 1.3001F, -0.2862F));

		PartDefinition cube_r123 = teeth4.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(256, 845).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.0F, -12.0F, 7.0F, -0.2184F, -0.194F, 1.2549F));

		PartDefinition cube_r124 = teeth4.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(294, 864).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.0F, -30.0F, 4.0F, -0.139F, -0.6827F, -0.1094F));

		PartDefinition cube_r125 = teeth4.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(294, 864).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.0F, -58.0F, 7.0F, 0.1101F, -0.0407F, -0.2015F));

		PartDefinition cube_r126 = teeth4.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(292, 848).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-29.0F, -5.0F, 9.0F, 0.0F, 0.9599F, 0.0F));

		PartDefinition eyeSocket = rightJaw2.addOrReplaceChild("eyeSocket", CubeListBuilder.create(), PartPose.offset(0.0F, -37.0F, 0.0F));

		PartDefinition Eye = eyeSocket.addOrReplaceChild("Eye", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0076F, 1.8257F, 3.0F, -1.7864F, -1.023F, 1.5092F));

		PartDefinition Pupil = Eye.addOrReplaceChild("Pupil", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye2 = eyeSocket.addOrReplaceChild("Eye2", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0076F, 9.8257F, -2.0F, 0.0F, -2.0508F, 0.0F));

		PartDefinition Pupil2 = Eye2.addOrReplaceChild("Pupil2", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye3 = eyeSocket.addOrReplaceChild("Eye3", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.0076F, 12.8257F, 6.0F, 0.0F, -1.5708F, 0.0F));

		PartDefinition Pupil3 = Eye3.addOrReplaceChild("Pupil3", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition body3 = eyeSocket.addOrReplaceChild("body3", CubeListBuilder.create(), PartPose.offsetAndRotation(13.7849F, 9.3445F, -11.0471F, -2.1263F, 0.5788F, -0.1599F));

		PartDefinition Leg_r1 = body3.addOrReplaceChild("Leg_r1", CubeListBuilder.create().texOffs(364, 220).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -2.0F, 0.0F, -3.115F, 1.2391F, -2.5994F));

		PartDefinition Arm_r1 = body3.addOrReplaceChild("Arm_r1", CubeListBuilder.create().texOffs(364, 220).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2365F, -3.5182F, -24.1001F, 0.7023F, -0.9708F, 2.6879F));

		PartDefinition Arm_r2 = body3.addOrReplaceChild("Arm_r2", CubeListBuilder.create().texOffs(364, 220).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2365F, -5.5182F, 2.9F, -0.2039F, 0.5312F, -2.8169F));

		PartDefinition Arm_r3 = body3.addOrReplaceChild("Arm_r3", CubeListBuilder.create().texOffs(364, 220).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, -0.3072F, 0.0497F, -1.4177F));

		PartDefinition TorsoBase_r1 = body3.addOrReplaceChild("TorsoBase_r1", CubeListBuilder.create().texOffs(364, 220).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.224F, 0.1534F, 0.7207F, 0.576F));

		PartDefinition TorsoTop_r1 = body3.addOrReplaceChild("TorsoTop_r1", CubeListBuilder.create().texOffs(364, 220).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r1 = body3.addOrReplaceChild("Jaw_r1", CubeListBuilder.create().texOffs(364, 220).addBox(-1.0795F, -7.709F, -3.6711F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.2967F, -0.2349F, 1.3339F));

		PartDefinition Head_r1 = body3.addOrReplaceChild("Head_r1", CubeListBuilder.create().texOffs(364, 220).addBox(-7.6287F, -6.9637F, -2.8756F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.3585F, 0.0676F, 1.1151F));

		PartDefinition body2 = eyeSocket.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(6.7849F, -6.6555F, -0.0471F, -2.8592F, -0.182F, -1.1043F));

		PartDefinition Leg_r2 = body2.addOrReplaceChild("Leg_r2", CubeListBuilder.create().texOffs(364, 220).addBox(-1.1032F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -2.0F, 0.0F, -3.115F, 1.2391F, -2.5994F));

		PartDefinition Arm_r4 = body2.addOrReplaceChild("Arm_r4", CubeListBuilder.create().texOffs(364, 220).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2366F, -3.5182F, -24.1001F, 0.7023F, -0.9708F, 2.6879F));

		PartDefinition Arm_r5 = body2.addOrReplaceChild("Arm_r5", CubeListBuilder.create().texOffs(364, 220).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2366F, -5.5182F, 2.9F, -0.2039F, 0.5312F, -2.8169F));

		PartDefinition Arm_r6 = body2.addOrReplaceChild("Arm_r6", CubeListBuilder.create().texOffs(364, 220).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, -0.3072F, 0.0497F, -1.4177F));

		PartDefinition TorsoBase_r2 = body2.addOrReplaceChild("TorsoBase_r2", CubeListBuilder.create().texOffs(364, 220).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.224F, 0.1534F, 0.7207F, 0.576F));

		PartDefinition TorsoTop_r2 = body2.addOrReplaceChild("TorsoTop_r2", CubeListBuilder.create().texOffs(364, 220).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r2 = body2.addOrReplaceChild("Jaw_r2", CubeListBuilder.create().texOffs(364, 220).addBox(-1.0795F, -7.709F, -3.6711F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.2967F, -0.2349F, 1.3339F));

		PartDefinition Head_r2 = body2.addOrReplaceChild("Head_r2", CubeListBuilder.create().texOffs(364, 220).addBox(-7.6287F, -6.9637F, -2.8756F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.3585F, 0.0676F, 1.1151F));

		PartDefinition body4 = eyeSocket.addOrReplaceChild("body4", CubeListBuilder.create(), PartPose.offsetAndRotation(10.7849F, 9.3445F, 1.9529F, -0.3844F, 1.2957F, -1.6193F));

		PartDefinition Leg_r3 = body4.addOrReplaceChild("Leg_r3", CubeListBuilder.create().texOffs(364, 220).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -2.0F, 0.0F, -3.115F, 1.2391F, -2.5994F));

		PartDefinition Arm_r7 = body4.addOrReplaceChild("Arm_r7", CubeListBuilder.create().texOffs(364, 220).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2365F, -5.5182F, 2.9F, -0.2039F, 0.5312F, -2.8169F));

		PartDefinition Arm_r8 = body4.addOrReplaceChild("Arm_r8", CubeListBuilder.create().texOffs(364, 220).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, -0.3072F, 0.0497F, -1.4177F));

		PartDefinition TorsoBase_r3 = body4.addOrReplaceChild("TorsoBase_r3", CubeListBuilder.create().texOffs(364, 220).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.224F, 0.1534F, 0.7207F, 0.576F));

		PartDefinition TorsoTop_r3 = body4.addOrReplaceChild("TorsoTop_r3", CubeListBuilder.create().texOffs(364, 220).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r3 = body4.addOrReplaceChild("Jaw_r3", CubeListBuilder.create().texOffs(364, 220).addBox(-1.0795F, -7.709F, -3.6711F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.2967F, -0.2349F, 1.3339F));

		PartDefinition Head_r3 = body4.addOrReplaceChild("Head_r3", CubeListBuilder.create().texOffs(364, 220).addBox(-7.6287F, -6.9637F, -2.8756F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.3585F, 0.0676F, 1.1151F));

		PartDefinition body5 = eyeSocket.addOrReplaceChild("body5", CubeListBuilder.create(), PartPose.offsetAndRotation(10.7849F, 14.3445F, 16.9529F, 1.6069F, -0.9197F, -2.6522F));

		PartDefinition Leg_r4 = body5.addOrReplaceChild("Leg_r4", CubeListBuilder.create().texOffs(360, 207).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -2.0F, 0.0F, -3.115F, 1.2391F, -2.5994F));

		PartDefinition Arm_r9 = body5.addOrReplaceChild("Arm_r9", CubeListBuilder.create().texOffs(360, 207).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2365F, -5.5182F, 2.9F, -0.2039F, 0.5312F, -2.8169F));

		PartDefinition Arm_r10 = body5.addOrReplaceChild("Arm_r10", CubeListBuilder.create().texOffs(360, 207).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, -0.3072F, 0.0497F, -1.4177F));

		PartDefinition TorsoBase_r4 = body5.addOrReplaceChild("TorsoBase_r4", CubeListBuilder.create().texOffs(360, 207).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.224F, 0.1534F, 0.7207F, 0.576F));

		PartDefinition TorsoTop_r4 = body5.addOrReplaceChild("TorsoTop_r4", CubeListBuilder.create().texOffs(360, 207).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r4 = body5.addOrReplaceChild("Jaw_r4", CubeListBuilder.create().texOffs(360, 207).addBox(-1.0795F, -7.709F, -3.6711F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.2967F, -0.2349F, 1.3339F));

		PartDefinition Head_r4 = body5.addOrReplaceChild("Head_r4", CubeListBuilder.create().texOffs(360, 207).addBox(-7.6287F, -6.9637F, -2.8756F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.3585F, 0.0676F, 1.1151F));

		PartDefinition growth = eyeSocket.addOrReplaceChild("growth", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r127 = growth.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(276, 816).addBox(0.3277F, -5.3243F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.5F, 30.75F, 2.25F, 0.0F, 0.0F, 1.5708F));

		PartDefinition cube_r128 = growth.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(276, 816).addBox(0.3277F, -5.3243F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(37.5F, 50.75F, 2.25F, 0.0F, 0.0F, 1.5708F));

		PartDefinition cube_r129 = growth.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(356, 230).addBox(-2.0217F, -3.0743F, -2.0F, 27.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(25.5F, 32.75F, 2.25F, 0.0F, 0.0F, 0.9599F));

		PartDefinition cube_r130 = growth.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(353, 227).addBox(-9.0F, -2.0F, -1.0F, 27.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.0F, 22.0F, 0.0F, 0.0F, 0.0F, 0.5672F));

		PartDefinition growth2 = eyeSocket.addOrReplaceChild("growth2", CubeListBuilder.create(), PartPose.offsetAndRotation(4.8188F, 12.7443F, -7.5622F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r131 = growth2.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(355, 229).addBox(-2.0217F, -2.0743F, -2.0F, 27.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(34.9312F, 33.0057F, -0.6878F, 0.0F, 0.0F, 1.309F));

		PartDefinition cube_r132 = growth2.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(276, 816).addBox(-2.0217F, -3.0743F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(41.6812F, 52.0057F, -0.1878F, 0.0F, 0.0F, 0.9599F));

		PartDefinition cube_r133 = growth2.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(276, 816).addBox(-2.0217F, -3.0743F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.6812F, 13.0057F, -0.1878F, 0.0F, 0.0F, 0.9599F));

		PartDefinition cube_r134 = growth2.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(354, 228).addBox(-2.0217F, -3.0743F, -3.0F, 27.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.6812F, 13.0057F, -0.1878F, 0.0F, 0.0F, 0.9599F));

		PartDefinition cube_r135 = growth2.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(353, 227).addBox(-9.0F, -2.0F, -1.0F, 27.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.1812F, 2.2557F, -2.4378F, 0.0F, 0.0F, 0.5672F));

		PartDefinition Brain6 = rightJaw2.addOrReplaceChild("Brain6", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.599F, -35.3588F, -4.3342F, 0.0F, 0.0F, -1.4835F));

		PartDefinition Center_r1 = Brain6.addOrReplaceChild("Center_r1", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Tumor4 = rightJaw2.addOrReplaceChild("Tumor4", CubeListBuilder.create(), PartPose.offset(0.6431F, -21.5625F, 2.668F));

		PartDefinition Tumor_r1 = Tumor4.addOrReplaceChild("Tumor_r1", CubeListBuilder.create().texOffs(0, 976).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8864F, 0.152F, -2.2267F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r2 = Tumor4.addOrReplaceChild("Tumor_r2", CubeListBuilder.create().texOffs(0, 976).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0977F, 3.5239F, 4.0648F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor5 = rightJaw2.addOrReplaceChild("Tumor5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.6431F, -66.5625F, 2.668F, 0.3927F, 0.0F, 0.0F));

		PartDefinition Tumor_r3 = Tumor5.addOrReplaceChild("Tumor_r3", CubeListBuilder.create().texOffs(0, 976).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8864F, 0.152F, -2.2267F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r4 = Tumor5.addOrReplaceChild("Tumor_r4", CubeListBuilder.create().texOffs(0, 976).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0977F, 3.5239F, 4.0648F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor6 = rightJaw2.addOrReplaceChild("Tumor6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.6431F, -44.5625F, 2.668F, -1.0472F, 0.0F, 0.0F));

		PartDefinition Tumor_r5 = Tumor6.addOrReplaceChild("Tumor_r5", CubeListBuilder.create().texOffs(0, 976).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8864F, 0.152F, -2.2267F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r6 = Tumor6.addOrReplaceChild("Tumor_r6", CubeListBuilder.create().texOffs(0, 976).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0977F, 3.5239F, 4.0648F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Brain7 = rightJaw2.addOrReplaceChild("Brain7", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.599F, -48.3588F, 16.6658F, 0.0F, 1.0908F, -1.4835F));

		PartDefinition Center_r2 = Brain7.addOrReplaceChild("Center_r2", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain8 = rightJaw2.addOrReplaceChild("Brain8", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.599F, -58.3588F, 15.6658F, 3.1416F, -1.5272F, 1.6581F));

		PartDefinition Center_r3 = Brain8.addOrReplaceChild("Center_r3", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain9 = rightJaw2.addOrReplaceChild("Brain9", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.599F, -27.3588F, -8.3342F, 0.0F, 0.8727F, -1.4835F));

		PartDefinition Center_r4 = Brain9.addOrReplaceChild("Center_r4", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition teeth3 = rightJaw.addOrReplaceChild("teeth3", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0F, 8.0F, 4.0F, 0.0F, -1.6144F, 0.0F));

		PartDefinition cube_r136 = teeth3.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(292, 832).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-35.0F, -55.0F, 12.0F, -0.1141F, 0.9987F, -0.1578F));

		PartDefinition cube_r137 = teeth3.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(292, 848).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-31.0F, -27.0F, 8.0F, -0.4982F, 1.0163F, -0.5987F));

		PartDefinition cube_r138 = teeth3.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(294, 864).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.0F, -12.0F, 7.0F, -0.0015F, -0.2911F, 0.4047F));

		PartDefinition cube_r139 = teeth3.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(292, 816).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.0F, -56.0F, 10.0F, -0.6062F, 1.4624F, -0.6653F));

		PartDefinition cube_r140 = teeth3.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(292, 816).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.0F, -11.0F, 12.0F, -3.0268F, 1.0025F, -3.1065F));

		PartDefinition cube_r141 = teeth3.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(292, 816).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.0F, -28.0F, 9.0F, -0.2756F, 1.3424F, -0.3306F));

		PartDefinition cube_r142 = teeth3.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(294, 864).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.0F, -30.0F, 8.0F, -0.139F, -0.6827F, -0.1094F));

		PartDefinition cube_r143 = teeth3.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(294, 880).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(26.0F, -58.0F, 7.0F, -0.3075F, -0.9711F, 0.3897F));

		PartDefinition cube_r144 = teeth3.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(292, 848).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-29.0F, -5.0F, 9.0F, 0.0F, 0.9599F, 0.0F));

		PartDefinition Tumor = rightJaw.addOrReplaceChild("Tumor", CubeListBuilder.create(), PartPose.offset(-2.4183F, -9.5346F, -4.741F));

		PartDefinition Tumor_r7 = Tumor.addOrReplaceChild("Tumor_r7", CubeListBuilder.create().texOffs(0, 976).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8864F, 0.152F, -2.2267F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r8 = Tumor.addOrReplaceChild("Tumor_r8", CubeListBuilder.create().texOffs(0, 976).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0977F, 3.5239F, 4.0648F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor2 = rightJaw.addOrReplaceChild("Tumor2", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.4183F, -54.5346F, -4.741F, 0.3927F, 0.0F, 0.0F));

		PartDefinition Tumor_r9 = Tumor2.addOrReplaceChild("Tumor_r9", CubeListBuilder.create().texOffs(0, 976).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8864F, 0.152F, -2.2267F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r10 = Tumor2.addOrReplaceChild("Tumor_r10", CubeListBuilder.create().texOffs(0, 976).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0977F, 3.5239F, 4.0648F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor3 = rightJaw.addOrReplaceChild("Tumor3", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.4183F, -32.5346F, -4.741F, -1.0472F, 0.0F, 0.0F));

		PartDefinition Tumor_r11 = Tumor3.addOrReplaceChild("Tumor_r11", CubeListBuilder.create().texOffs(0, 976).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8864F, 0.152F, -2.2267F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r12 = Tumor3.addOrReplaceChild("Tumor_r12", CubeListBuilder.create().texOffs(0, 976).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0977F, 3.5239F, 4.0648F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Brain1 = rightJaw.addOrReplaceChild("Brain1", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.599F, -18.3588F, -10.3342F, 0.0F, 0.0F, -1.4835F));

		PartDefinition Center_r5 = Brain1.addOrReplaceChild("Center_r5", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain2 = rightJaw.addOrReplaceChild("Brain2", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.599F, -31.3588F, 15.6658F, 0.2182F, 0.0F, -1.4835F));

		PartDefinition Center_r6 = Brain2.addOrReplaceChild("Center_r6", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain3 = rightJaw.addOrReplaceChild("Brain3", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.599F, -42.3588F, 6.6658F, 0.0F, -0.6981F, -1.4835F));

		PartDefinition Center_r7 = Brain3.addOrReplaceChild("Center_r7", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain4 = rightJaw.addOrReplaceChild("Brain4", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.599F, -57.3588F, 19.6658F, 1.036F, -0.9507F, -2.4251F));

		PartDefinition Center_r8 = Brain4.addOrReplaceChild("Center_r8", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain5 = rightJaw.addOrReplaceChild("Brain5", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.599F, -44.3588F, 16.6658F, 0.5026F, -0.8966F, -1.8892F));

		PartDefinition Center_r9 = Brain5.addOrReplaceChild("Center_r9", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition angleJoint2 = body.addOrReplaceChild("angleJoint2", CubeListBuilder.create(), PartPose.offsetAndRotation(-52.0F, -46.0F, -19.0F, -3.1111F, 0.6102F, -3.0883F));

		PartDefinition leftJaw = angleJoint2.addOrReplaceChild("leftJaw", CubeListBuilder.create().texOffs(0, 474).addBox(-9.0F, -72.0F, -16.0F, 16.0F, 80.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r145 = leftJaw.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(292, 816).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.0F, -6.0F, 10.0F, -0.0617F, 0.0416F, -0.0644F));

		PartDefinition cube_r146 = leftJaw.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(292, 816).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.0F, -43.0F, 24.0F, -0.0617F, 0.0416F, -0.0644F));

		PartDefinition cube_r147 = leftJaw.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(524, 654).addBox(-9.0F, -79.0F, -13.0F, 15.0F, 79.0F, 23.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 8.0F, -14.0F, 0.1377F, 0.4352F, 0.0188F));

		PartDefinition cube_r148 = leftJaw.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(538, 280).addBox(-17.0F, -80.0F, -20.0F, 14.0F, 80.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, 8.0F, 15.0F, -0.2502F, -0.4858F, 0.0394F));

		PartDefinition cube_r149 = leftJaw.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(369, 884).addBox(-17.0F, -30.0F, -22.0F, 16.0F, 22.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.0F, 8.0F, 6.0F, -0.2618F, 0.0F, 0.0F));

		PartDefinition leftJaw2 = leftJaw.addOrReplaceChild("leftJaw2", CubeListBuilder.create().texOffs(480, 0).addBox(-9.0F, -79.0F, -16.0F, 16.0F, 80.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -73.0F, 0.0F, 0.0F, 0.0F, -0.3491F));

		PartDefinition cube_r150 = leftJaw2.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(292, 816).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -44.0F, 20.0F, -0.0617F, 0.0416F, -0.0644F));

		PartDefinition cube_r151 = leftJaw2.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(292, 816).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0F, -18.0F, 22.0F, -0.0617F, 0.0416F, -0.0644F));

		PartDefinition cube_r152 = leftJaw2.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(0, 682).addBox(-17.0F, -80.0F, -22.0F, 12.0F, 73.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.75F, 1.0F, 37.0F, 0.1187F, -0.2103F, -0.0016F));

		PartDefinition cube_r153 = leftJaw2.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(670, 558).addBox(-17.0F, -80.0F, -22.0F, 13.0F, 80.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.0F, 1.0F, -17.0F, -0.2706F, 0.2527F, -0.0692F));

		PartDefinition cube_r154 = leftJaw2.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(702, 264).addBox(-16.0F, -17.0F, -16.0F, 13.0F, 32.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, -78.0F, 5.0F, -0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r155 = leftJaw2.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(348, 859).addBox(-17.0F, -24.0F, -22.0F, 16.0F, 40.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.0F, -24.0F, 9.0F, 0.4778F, 0.0948F, 0.1963F));

		PartDefinition cube_r156 = leftJaw2.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(348, 859).addBox(-17.0F, -17.0F, -22.0F, 16.0F, 33.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.0F, -62.0F, 9.0F, 0.5132F, -0.1091F, -0.2568F));

		PartDefinition teeth9 = leftJaw2.addOrReplaceChild("teeth9", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0F, -16.0F, 4.0F, 0.0F, -1.6144F, 0.0F));

		PartDefinition cube_r157 = teeth9.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(292, 848).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -72.0F, 4.0F, 0.0157F, 0.2242F, 0.2824F));

		PartDefinition cube_r158 = teeth9.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(292, 848).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.0F, -55.0F, 9.0F, 0.0157F, 0.2242F, 0.2824F));

		PartDefinition cube_r159 = teeth9.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(292, 832).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-24.0F, -31.0F, 10.0F, -0.1512F, 0.3171F, 0.1716F));

		PartDefinition cube_r160 = teeth9.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(258, 880).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.0F, -12.0F, 7.0F, -0.2184F, -0.194F, 1.2549F));

		PartDefinition cube_r161 = teeth9.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(294, 864).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.0F, -30.0F, 4.0F, -0.139F, -0.6827F, -0.1094F));

		PartDefinition cube_r162 = teeth9.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(294, 880).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.0F, -58.0F, 7.0F, 0.1101F, -0.0407F, -0.2015F));

		PartDefinition cube_r163 = teeth9.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(292, 848).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-29.0F, -5.0F, 9.0F, 0.0F, 0.9599F, 0.0F));

		PartDefinition Tumor10 = leftJaw2.addOrReplaceChild("Tumor10", CubeListBuilder.create(), PartPose.offset(1.0811F, -23.5992F, 1.0976F));

		PartDefinition Tumor_r13 = Tumor10.addOrReplaceChild("Tumor_r13", CubeListBuilder.create().texOffs(0, 976).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8864F, 0.152F, -2.2267F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r14 = Tumor10.addOrReplaceChild("Tumor_r14", CubeListBuilder.create().texOffs(0, 976).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0977F, 3.5239F, 4.0648F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor11 = leftJaw2.addOrReplaceChild("Tumor11", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0811F, -68.5992F, 1.0976F, 0.3927F, 0.0F, 0.0F));

		PartDefinition Tumor_r15 = Tumor11.addOrReplaceChild("Tumor_r15", CubeListBuilder.create().texOffs(0, 976).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8864F, 0.152F, -2.2267F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r16 = Tumor11.addOrReplaceChild("Tumor_r16", CubeListBuilder.create().texOffs(0, 976).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0977F, 3.5239F, 4.0648F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor12 = leftJaw2.addOrReplaceChild("Tumor12", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0811F, -46.5992F, 1.0976F, -1.0472F, 0.0F, 0.0F));

		PartDefinition Tumor_r17 = Tumor12.addOrReplaceChild("Tumor_r17", CubeListBuilder.create().texOffs(0, 976).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8864F, 0.152F, -2.2267F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r18 = Tumor12.addOrReplaceChild("Tumor_r18", CubeListBuilder.create().texOffs(0, 976).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0977F, 3.5239F, 4.0648F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Brain15 = leftJaw2.addOrReplaceChild("Brain15", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.599F, -35.3588F, 14.6658F, 0.2041F, -1.1264F, -1.6683F));

		PartDefinition Center_r10 = Brain15.addOrReplaceChild("Center_r10", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain16 = leftJaw2.addOrReplaceChild("Brain16", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.599F, -51.3588F, 12.6658F, 0.0962F, -0.4346F, -1.5241F));

		PartDefinition Center_r11 = Brain16.addOrReplaceChild("Center_r11", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain17 = leftJaw2.addOrReplaceChild("Brain17", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.599F, -63.3588F, 12.6658F, -0.0762F, -0.478F, -1.5289F));

		PartDefinition Center_r12 = Brain17.addOrReplaceChild("Center_r12", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain18 = leftJaw2.addOrReplaceChild("Brain18", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.599F, -32.3588F, -8.3342F, 2.9684F, -1.0406F, 1.8079F));

		PartDefinition Center_r13 = Brain18.addOrReplaceChild("Center_r13", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition teeth10 = leftJaw.addOrReplaceChild("teeth10", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0F, 8.0F, 4.0F, 0.0F, -1.6144F, 0.0F));

		PartDefinition cube_r164 = teeth10.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(292, 832).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-35.0F, -55.0F, 12.0F, -0.1141F, 0.9987F, -0.1578F));

		PartDefinition cube_r165 = teeth10.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(292, 848).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-31.0F, -27.0F, 8.0F, -0.4982F, 1.0163F, -0.5987F));

		PartDefinition cube_r166 = teeth10.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(293, 880).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.0F, -12.0F, 7.0F, -0.0015F, -0.2911F, 0.4047F));

		PartDefinition cube_r167 = teeth10.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(293, 864).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.0F, -30.0F, 8.0F, -0.139F, -0.6827F, -0.1094F));

		PartDefinition cube_r168 = teeth10.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(293, 880).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(26.0F, -58.0F, 7.0F, -0.3075F, -0.9711F, 0.3897F));

		PartDefinition cube_r169 = teeth10.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(292, 832).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-29.0F, -5.0F, 9.0F, 0.0F, 0.9599F, 0.0F));

		PartDefinition eyeSocket2 = leftJaw.addOrReplaceChild("eyeSocket2", CubeListBuilder.create(), PartPose.offset(1.0F, -53.0F, 0.0F));

		PartDefinition Eye4 = eyeSocket2.addOrReplaceChild("Eye4", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0076F, 1.8257F, 3.0F, -1.7864F, -1.023F, 1.5092F));

		PartDefinition Pupil4 = Eye4.addOrReplaceChild("Pupil4", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye5 = eyeSocket2.addOrReplaceChild("Eye5", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0076F, 9.8257F, -2.0F, 0.0F, -2.0508F, 0.0F));

		PartDefinition Pupil5 = Eye5.addOrReplaceChild("Pupil5", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye6 = eyeSocket2.addOrReplaceChild("Eye6", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.0076F, 12.8257F, 6.0F, 0.0F, -1.5708F, 0.0F));

		PartDefinition Pupil6 = Eye6.addOrReplaceChild("Pupil6", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition body6 = eyeSocket2.addOrReplaceChild("body6", CubeListBuilder.create(), PartPose.offsetAndRotation(13.7849F, 9.3445F, -11.0471F, -2.1263F, 0.5788F, -0.1599F));

		PartDefinition Leg_r5 = body6.addOrReplaceChild("Leg_r5", CubeListBuilder.create().texOffs(364, 220).addBox(-1.1032F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -2.0F, 0.0F, -3.115F, 1.2391F, -2.5994F));

		PartDefinition Arm_r11 = body6.addOrReplaceChild("Arm_r11", CubeListBuilder.create().texOffs(364, 220).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2366F, -3.5182F, -24.1001F, 0.7023F, -0.9708F, 2.6879F));

		PartDefinition Arm_r12 = body6.addOrReplaceChild("Arm_r12", CubeListBuilder.create().texOffs(364, 220).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2366F, -5.5182F, 2.9F, -0.2039F, 0.5312F, -2.8169F));

		PartDefinition Arm_r13 = body6.addOrReplaceChild("Arm_r13", CubeListBuilder.create().texOffs(364, 220).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, -0.3072F, 0.0497F, -1.4177F));

		PartDefinition TorsoBase_r5 = body6.addOrReplaceChild("TorsoBase_r5", CubeListBuilder.create().texOffs(364, 220).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.224F, 0.1534F, 0.7207F, 0.576F));

		PartDefinition TorsoTop_r5 = body6.addOrReplaceChild("TorsoTop_r5", CubeListBuilder.create().texOffs(364, 220).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r5 = body6.addOrReplaceChild("Jaw_r5", CubeListBuilder.create().texOffs(364, 220).addBox(-1.0795F, -7.709F, -3.6711F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.2967F, -0.2349F, 1.3339F));

		PartDefinition Head_r5 = body6.addOrReplaceChild("Head_r5", CubeListBuilder.create().texOffs(364, 220).addBox(-7.6287F, -6.9637F, -2.8756F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.3585F, 0.0676F, 1.1151F));

		PartDefinition body7 = eyeSocket2.addOrReplaceChild("body7", CubeListBuilder.create(), PartPose.offsetAndRotation(6.7849F, -6.6555F, -0.0471F, -2.8592F, -0.182F, -1.1043F));

		PartDefinition Leg_r6 = body7.addOrReplaceChild("Leg_r6", CubeListBuilder.create().texOffs(364, 220).addBox(-1.1032F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -2.0F, 0.0F, -3.115F, 1.2391F, -2.5994F));

		PartDefinition Arm_r14 = body7.addOrReplaceChild("Arm_r14", CubeListBuilder.create().texOffs(364, 220).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2366F, -3.5182F, -24.1001F, 0.7023F, -0.9708F, 2.6879F));

		PartDefinition Arm_r15 = body7.addOrReplaceChild("Arm_r15", CubeListBuilder.create().texOffs(364, 220).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2366F, -5.5182F, 2.9F, -0.2039F, 0.5312F, -2.8169F));

		PartDefinition Arm_r16 = body7.addOrReplaceChild("Arm_r16", CubeListBuilder.create().texOffs(364, 220).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, -0.3072F, 0.0497F, -1.4177F));

		PartDefinition TorsoBase_r6 = body7.addOrReplaceChild("TorsoBase_r6", CubeListBuilder.create().texOffs(364, 220).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.224F, 0.1534F, 0.7207F, 0.576F));

		PartDefinition TorsoTop_r6 = body7.addOrReplaceChild("TorsoTop_r6", CubeListBuilder.create().texOffs(364, 220).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r6 = body7.addOrReplaceChild("Jaw_r6", CubeListBuilder.create().texOffs(364, 220).addBox(-1.0795F, -7.709F, -3.6711F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.2967F, -0.2349F, 1.3339F));

		PartDefinition Head_r6 = body7.addOrReplaceChild("Head_r6", CubeListBuilder.create().texOffs(364, 220).addBox(-7.6287F, -6.9637F, -2.8756F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.3585F, 0.0676F, 1.1151F));

		PartDefinition body8 = eyeSocket2.addOrReplaceChild("body8", CubeListBuilder.create(), PartPose.offsetAndRotation(10.7849F, 9.3445F, 1.9529F, -0.3844F, 1.2957F, -1.6193F));

		PartDefinition Leg_r7 = body8.addOrReplaceChild("Leg_r7", CubeListBuilder.create().texOffs(364, 220).addBox(-1.1032F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -2.0F, 0.0F, -3.115F, 1.2391F, -2.5994F));

		PartDefinition Arm_r17 = body8.addOrReplaceChild("Arm_r17", CubeListBuilder.create().texOffs(364, 220).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2366F, -5.5182F, 2.9F, -0.2039F, 0.5312F, -2.8169F));

		PartDefinition Arm_r18 = body8.addOrReplaceChild("Arm_r18", CubeListBuilder.create().texOffs(364, 220).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, -0.3072F, 0.0497F, -1.4177F));

		PartDefinition TorsoBase_r7 = body8.addOrReplaceChild("TorsoBase_r7", CubeListBuilder.create().texOffs(364, 220).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.224F, 0.1534F, 0.7207F, 0.576F));

		PartDefinition TorsoTop_r7 = body8.addOrReplaceChild("TorsoTop_r7", CubeListBuilder.create().texOffs(364, 220).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r7 = body8.addOrReplaceChild("Jaw_r7", CubeListBuilder.create().texOffs(364, 220).addBox(-1.0795F, -7.709F, -3.6711F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.2967F, -0.2349F, 1.3339F));

		PartDefinition Head_r7 = body8.addOrReplaceChild("Head_r7", CubeListBuilder.create().texOffs(364, 220).addBox(-7.6287F, -6.9637F, -2.8756F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.3585F, 0.0676F, 1.1151F));

		PartDefinition body9 = eyeSocket2.addOrReplaceChild("body9", CubeListBuilder.create(), PartPose.offsetAndRotation(10.7849F, 14.3445F, 16.9529F, 1.6069F, -0.9197F, -2.6522F));

		PartDefinition Leg_r8 = body9.addOrReplaceChild("Leg_r8", CubeListBuilder.create().texOffs(360, 207).addBox(-1.1032F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -2.0F, 0.0F, -3.115F, 1.2391F, -2.5994F));

		PartDefinition Arm_r19 = body9.addOrReplaceChild("Arm_r19", CubeListBuilder.create().texOffs(360, 207).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2366F, -5.5182F, 2.9F, -0.2039F, 0.5312F, -2.8169F));

		PartDefinition Arm_r20 = body9.addOrReplaceChild("Arm_r20", CubeListBuilder.create().texOffs(360, 207).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, -0.3072F, 0.0497F, -1.4177F));

		PartDefinition TorsoBase_r8 = body9.addOrReplaceChild("TorsoBase_r8", CubeListBuilder.create().texOffs(360, 207).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.224F, 0.1534F, 0.7207F, 0.576F));

		PartDefinition TorsoTop_r8 = body9.addOrReplaceChild("TorsoTop_r8", CubeListBuilder.create().texOffs(360, 207).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r8 = body9.addOrReplaceChild("Jaw_r8", CubeListBuilder.create().texOffs(360, 207).addBox(-1.0795F, -7.709F, -3.6711F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.2967F, -0.2349F, 1.3339F));

		PartDefinition Head_r8 = body9.addOrReplaceChild("Head_r8", CubeListBuilder.create().texOffs(360, 207).addBox(-7.6287F, -6.9637F, -2.8756F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.3585F, 0.0676F, 1.1151F));

		PartDefinition growth3 = eyeSocket2.addOrReplaceChild("growth3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r170 = growth3.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(276, 816).addBox(0.3277F, -5.3243F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.5F, 30.75F, 2.25F, 0.0F, 0.0F, 1.5708F));

		PartDefinition cube_r171 = growth3.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(276, 816).addBox(0.3277F, -5.3243F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(37.5F, 50.75F, 2.25F, 0.0F, 0.0F, 1.5708F));

		PartDefinition cube_r172 = growth3.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(356, 230).addBox(-2.0217F, -3.0743F, -2.0F, 27.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(25.5F, 32.75F, 2.25F, 0.0F, 0.0F, 0.9599F));

		PartDefinition cube_r173 = growth3.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(353, 227).addBox(-9.0F, -2.0F, -1.0F, 27.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.0F, 22.0F, 0.0F, 0.0F, 0.0F, 0.5672F));

		PartDefinition growth4 = eyeSocket2.addOrReplaceChild("growth4", CubeListBuilder.create(), PartPose.offsetAndRotation(4.8188F, 12.7443F, -7.5622F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r174 = growth4.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(355, 229).addBox(-2.0217F, -2.0743F, -2.0F, 27.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(34.9312F, 33.0057F, -0.6878F, 0.0F, 0.0F, 1.309F));

		PartDefinition cube_r175 = growth4.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(276, 816).addBox(-2.0217F, -3.0743F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(41.6812F, 52.0057F, -0.1878F, 0.0F, 0.0F, 0.9599F));

		PartDefinition cube_r176 = growth4.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(276, 816).addBox(-2.0217F, -3.0743F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.6812F, 13.0057F, -0.1878F, 0.0F, 0.0F, 0.9599F));

		PartDefinition cube_r177 = growth4.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(354, 228).addBox(-2.0217F, -3.0743F, -3.0F, 27.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.6812F, 13.0057F, -0.1878F, 0.0F, 0.0F, 0.9599F));

		PartDefinition cube_r178 = growth4.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(353, 227).addBox(-9.0F, -2.0F, -1.0F, 27.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.1812F, 2.2557F, -2.4378F, 0.0F, 0.0F, 0.5672F));

		PartDefinition growth5 = eyeSocket2.addOrReplaceChild("growth5", CubeListBuilder.create(), PartPose.offsetAndRotation(4.8188F, -8.2557F, -5.5622F, -1.1751F, 0.1209F, 0.0503F));

		PartDefinition cube_r179 = growth5.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(355, 229).addBox(-2.0217F, -2.0743F, -2.0F, 27.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.9312F, 36.0057F, -0.6878F, 0.0F, 0.0F, 2.3126F));

		PartDefinition cube_r180 = growth5.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(276, 816).addBox(-2.0217F, -3.0743F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6812F, 52.0057F, -0.1878F, 0.0F, 0.0F, 2.138F));

		PartDefinition cube_r181 = growth5.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(276, 816).addBox(-2.0217F, -3.0743F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.6812F, 13.0057F, -0.1878F, 0.0F, 0.0F, 1.789F));

		PartDefinition cube_r182 = growth5.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(354, 228).addBox(-2.0217F, -3.0743F, -3.0F, 27.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.6812F, 13.0057F, -0.1878F, 0.0F, 0.0F, 1.3526F));

		PartDefinition cube_r183 = growth5.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(353, 227).addBox(-9.0F, -2.0F, -1.0F, 27.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.1812F, 2.2557F, -2.4378F, 0.0F, 0.0F, 0.5672F));

		PartDefinition Eye7 = eyeSocket2.addOrReplaceChild("Eye7", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.0076F, -8.1743F, 6.0F, 0.0F, -1.5708F, -0.3927F));

		PartDefinition Pupil7 = Eye7.addOrReplaceChild("Pupil7", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye8 = eyeSocket2.addOrReplaceChild("Eye8", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.0076F, -11.1743F, -1.0F, -1.5708F, -1.1781F, 1.0472F));

		PartDefinition Pupil8 = Eye8.addOrReplaceChild("Pupil8", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition body10 = eyeSocket2.addOrReplaceChild("body10", CubeListBuilder.create(), PartPose.offsetAndRotation(6.7849F, -17.6555F, -0.0471F, 0.2028F, 0.7124F, -2.3147F));

		PartDefinition Leg_r9 = body10.addOrReplaceChild("Leg_r9", CubeListBuilder.create().texOffs(360, 207).addBox(-1.1032F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -2.0F, 0.0F, -3.115F, 1.2391F, -2.5994F));

		PartDefinition Arm_r21 = body10.addOrReplaceChild("Arm_r21", CubeListBuilder.create().texOffs(360, 207).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2366F, -5.5182F, 2.9F, -0.2039F, 0.5312F, -2.8169F));

		PartDefinition Arm_r22 = body10.addOrReplaceChild("Arm_r22", CubeListBuilder.create().texOffs(360, 207).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, -0.3072F, 0.0497F, -1.4177F));

		PartDefinition TorsoBase_r9 = body10.addOrReplaceChild("TorsoBase_r9", CubeListBuilder.create().texOffs(360, 207).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 0.224F, 0.1534F, 0.7207F, 0.576F));

		PartDefinition TorsoTop_r9 = body10.addOrReplaceChild("TorsoTop_r9", CubeListBuilder.create().texOffs(360, 207).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r9 = body10.addOrReplaceChild("Jaw_r9", CubeListBuilder.create().texOffs(360, 207).addBox(-1.0795F, -7.709F, -3.6711F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.2967F, -0.2349F, 1.3339F));

		PartDefinition Head_r9 = body10.addOrReplaceChild("Head_r9", CubeListBuilder.create().texOffs(360, 207).addBox(-7.6287F, -6.9637F, -2.8756F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.3585F, 0.0676F, 1.1151F));

		PartDefinition Tumor7 = leftJaw.addOrReplaceChild("Tumor7", CubeListBuilder.create(), PartPose.offset(0.3335F, -8.814F, -2.926F));

		PartDefinition Tumor_r19 = Tumor7.addOrReplaceChild("Tumor_r19", CubeListBuilder.create().texOffs(0, 976).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8864F, 0.152F, -2.2267F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r20 = Tumor7.addOrReplaceChild("Tumor_r20", CubeListBuilder.create().texOffs(0, 976).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0977F, 3.5239F, 4.0648F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor8 = leftJaw.addOrReplaceChild("Tumor8", CubeListBuilder.create(), PartPose.offsetAndRotation(0.3335F, -53.814F, -2.926F, 0.3927F, 0.0F, 0.0F));

		PartDefinition Tumor_r21 = Tumor8.addOrReplaceChild("Tumor_r21", CubeListBuilder.create().texOffs(0, 976).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8864F, 0.152F, -2.2267F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r22 = Tumor8.addOrReplaceChild("Tumor_r22", CubeListBuilder.create().texOffs(0, 976).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0977F, 3.5239F, 4.0648F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Tumor9 = leftJaw.addOrReplaceChild("Tumor9", CubeListBuilder.create(), PartPose.offsetAndRotation(0.3335F, -31.814F, -2.926F, -1.0472F, 0.0F, 0.0F));

		PartDefinition Tumor_r23 = Tumor9.addOrReplaceChild("Tumor_r23", CubeListBuilder.create().texOffs(0, 976).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8864F, 0.152F, -2.2267F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r24 = Tumor9.addOrReplaceChild("Tumor_r24", CubeListBuilder.create().texOffs(0, 976).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0977F, 3.5239F, 4.0648F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Brain10 = leftJaw.addOrReplaceChild("Brain10", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.599F, -18.3588F, -10.3342F, 0.0F, 0.0F, -1.4835F));

		PartDefinition Center_r14 = Brain10.addOrReplaceChild("Center_r14", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain11 = leftJaw.addOrReplaceChild("Brain11", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.599F, -43.3588F, 4.6658F, 0.0F, -0.7854F, -1.4835F));

		PartDefinition Center_r15 = Brain11.addOrReplaceChild("Center_r15", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain12 = leftJaw.addOrReplaceChild("Brain12", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.599F, -48.3588F, 14.6658F, 0.0F, 1.2217F, -1.4835F));

		PartDefinition Center_r16 = Brain12.addOrReplaceChild("Center_r16", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain13 = leftJaw.addOrReplaceChild("Brain13", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.599F, -59.3588F, -10.3342F, 0.0F, -0.9599F, -1.4835F));

		PartDefinition Center_r17 = Brain13.addOrReplaceChild("Center_r17", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain14 = leftJaw.addOrReplaceChild("Brain14", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.599F, -29.3588F, 14.6658F, 0.2041F, -1.1264F, -1.6683F));

		PartDefinition Center_r18 = Brain14.addOrReplaceChild("Center_r18", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition angleJoint3 = body.addOrReplaceChild("angleJoint3", CubeListBuilder.create(), PartPose.offsetAndRotation(34.0F, -46.0F, 44.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition rightJawTop = angleJoint3.addOrReplaceChild("rightJawTop", CubeListBuilder.create().texOffs(320, 256).addBox(-9.0F, -72.0F, -27.0F, 16.0F, 80.0F, 43.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r184 = rightJawTop.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(600, 654).addBox(-17.0F, -80.0F, -23.0F, 12.0F, 80.0F, 23.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.0F, 7.0F, -19.0F, 0.1745F, 0.48F, 0.0F));

		PartDefinition cube_r185 = rightJawTop.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(442, 592).addBox(-17.0F, -80.0F, -6.0F, 14.0F, 80.0F, 27.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 8.0F, 16.0F, -0.0873F, -0.48F, 0.0F));

		PartDefinition cube_r186 = rightJawTop.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(339, 871).addBox(-17.0F, -39.0F, -30.0F, 16.0F, 35.0F, 33.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.0F, 8.0F, 6.0F, -0.1719F, -0.0302F, -0.1719F));

		PartDefinition eyeSocket3 = rightJawTop.addOrReplaceChild("eyeSocket3", CubeListBuilder.create(), PartPose.offset(1.0F, -59.0F, -10.0F));

		PartDefinition Eye10 = eyeSocket3.addOrReplaceChild("Eye10", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0076F, 9.8257F, -2.0F, 0.0F, -2.0508F, 0.0F));

		PartDefinition Pupil10 = Eye10.addOrReplaceChild("Pupil10", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye11 = eyeSocket3.addOrReplaceChild("Eye11", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.0076F, 12.8257F, 6.0F, 0.0F, -1.5708F, 0.0F));

		PartDefinition Pupil11 = Eye11.addOrReplaceChild("Pupil11", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition body11 = eyeSocket3.addOrReplaceChild("body11", CubeListBuilder.create(), PartPose.offsetAndRotation(13.7849F, 9.3445F, -11.0471F, -2.1263F, 0.5788F, -0.1599F));

		PartDefinition Leg_r10 = body11.addOrReplaceChild("Leg_r10", CubeListBuilder.create().texOffs(364, 220).addBox(-1.1032F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -2.0F, 0.0F, -3.115F, 1.2391F, -2.5994F));

		PartDefinition Arm_r23 = body11.addOrReplaceChild("Arm_r23", CubeListBuilder.create().texOffs(364, 220).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.2366F, -3.5182F, -13.1F, 0.7023F, -0.9708F, 2.6879F));

		PartDefinition Arm_r24 = body11.addOrReplaceChild("Arm_r24", CubeListBuilder.create().texOffs(364, 220).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2366F, -5.5182F, 2.9F, -0.2039F, 0.5312F, -2.8169F));

		PartDefinition Arm_r25 = body11.addOrReplaceChild("Arm_r25", CubeListBuilder.create().texOffs(364, 220).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, -0.3072F, 0.0497F, -1.4177F));

		PartDefinition TorsoBase_r10 = body11.addOrReplaceChild("TorsoBase_r10", CubeListBuilder.create().texOffs(364, 220).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.224F, 0.1534F, 0.7207F, 0.576F));

		PartDefinition TorsoTop_r10 = body11.addOrReplaceChild("TorsoTop_r10", CubeListBuilder.create().texOffs(364, 220).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r10 = body11.addOrReplaceChild("Jaw_r10", CubeListBuilder.create().texOffs(364, 220).addBox(-1.0795F, -7.709F, -3.6711F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.2967F, -0.2349F, 1.3339F));

		PartDefinition Head_r10 = body11.addOrReplaceChild("Head_r10", CubeListBuilder.create().texOffs(364, 220).addBox(-7.6287F, -6.9637F, -2.8756F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.3585F, 0.0676F, 1.1151F));

		PartDefinition body12 = eyeSocket3.addOrReplaceChild("body12", CubeListBuilder.create(), PartPose.offsetAndRotation(6.7849F, -6.6555F, -0.0471F, -2.8592F, -0.182F, -1.1043F));

		PartDefinition Leg_r11 = body12.addOrReplaceChild("Leg_r11", CubeListBuilder.create().texOffs(364, 220).addBox(-1.1032F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -4.0F, 0.0F, -3.115F, 1.2391F, -2.5994F));

		PartDefinition Arm_r26 = body12.addOrReplaceChild("Arm_r26", CubeListBuilder.create().texOffs(364, 220).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2366F, -3.5182F, -24.1F, 0.7023F, -0.9708F, 2.6879F));

		PartDefinition Arm_r27 = body12.addOrReplaceChild("Arm_r27", CubeListBuilder.create().texOffs(364, 220).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2366F, -5.5182F, 2.8999F, -0.2039F, 0.5312F, -2.8169F));

		PartDefinition Arm_r28 = body12.addOrReplaceChild("Arm_r28", CubeListBuilder.create().texOffs(364, 220).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, -0.3072F, 0.0497F, -1.4177F));

		PartDefinition TorsoBase_r11 = body12.addOrReplaceChild("TorsoBase_r11", CubeListBuilder.create().texOffs(364, 220).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.224F, 0.1534F, 0.7207F, 0.576F));

		PartDefinition TorsoTop_r11 = body12.addOrReplaceChild("TorsoTop_r11", CubeListBuilder.create().texOffs(364, 220).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r11 = body12.addOrReplaceChild("Jaw_r11", CubeListBuilder.create().texOffs(364, 220).addBox(-1.0795F, -7.709F, -3.6711F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.2967F, -0.2349F, 1.3339F));

		PartDefinition Head_r11 = body12.addOrReplaceChild("Head_r11", CubeListBuilder.create().texOffs(364, 220).addBox(-7.6287F, -6.9637F, -2.8756F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.3585F, 0.0676F, 1.1151F));

		PartDefinition body13 = eyeSocket3.addOrReplaceChild("body13", CubeListBuilder.create(), PartPose.offsetAndRotation(10.7849F, 9.3445F, 1.9529F, -0.3844F, 1.2957F, -1.6193F));

		PartDefinition Leg_r12 = body13.addOrReplaceChild("Leg_r12", CubeListBuilder.create().texOffs(364, 220).addBox(-1.1032F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -2.0F, 0.0F, -3.115F, 1.2391F, -2.5994F));

		PartDefinition Arm_r29 = body13.addOrReplaceChild("Arm_r29", CubeListBuilder.create().texOffs(364, 220).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2366F, -5.5182F, 2.8999F, -0.2039F, 0.5312F, -2.8169F));

		PartDefinition Arm_r30 = body13.addOrReplaceChild("Arm_r30", CubeListBuilder.create().texOffs(364, 220).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, -0.3072F, 0.0497F, -1.4177F));

		PartDefinition TorsoBase_r12 = body13.addOrReplaceChild("TorsoBase_r12", CubeListBuilder.create().texOffs(364, 220).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.224F, 0.1534F, 0.7207F, 0.576F));

		PartDefinition TorsoTop_r12 = body13.addOrReplaceChild("TorsoTop_r12", CubeListBuilder.create().texOffs(364, 220).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r12 = body13.addOrReplaceChild("Jaw_r12", CubeListBuilder.create().texOffs(364, 220).addBox(-1.0795F, -7.709F, -3.6711F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.2967F, -0.2349F, 1.3339F));

		PartDefinition Head_r12 = body13.addOrReplaceChild("Head_r12", CubeListBuilder.create().texOffs(364, 220).addBox(-7.6287F, -6.9637F, -2.8756F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.3585F, 0.0676F, 1.1151F));

		PartDefinition body14 = eyeSocket3.addOrReplaceChild("body14", CubeListBuilder.create(), PartPose.offsetAndRotation(10.7849F, 14.3445F, 16.9529F, 1.6069F, -0.9197F, -2.6522F));

		PartDefinition Leg_r13 = body14.addOrReplaceChild("Leg_r13", CubeListBuilder.create().texOffs(360, 207).addBox(-1.1032F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -2.0F, 0.0F, -3.115F, 1.2391F, -2.5994F));

		PartDefinition Arm_r31 = body14.addOrReplaceChild("Arm_r31", CubeListBuilder.create().texOffs(360, 207).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2366F, -5.5182F, 2.8999F, -0.2039F, 0.5312F, -2.8169F));

		PartDefinition Arm_r32 = body14.addOrReplaceChild("Arm_r32", CubeListBuilder.create().texOffs(360, 207).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, -0.3072F, 0.0497F, -1.4177F));

		PartDefinition TorsoBase_r13 = body14.addOrReplaceChild("TorsoBase_r13", CubeListBuilder.create().texOffs(360, 207).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.224F, 0.1534F, 0.7207F, 0.576F));

		PartDefinition TorsoTop_r13 = body14.addOrReplaceChild("TorsoTop_r13", CubeListBuilder.create().texOffs(360, 207).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r13 = body14.addOrReplaceChild("Jaw_r13", CubeListBuilder.create().texOffs(360, 207).addBox(-1.0795F, -7.709F, -3.6711F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.2967F, -0.2349F, 1.3339F));

		PartDefinition Head_r13 = body14.addOrReplaceChild("Head_r13", CubeListBuilder.create().texOffs(360, 207).addBox(-7.6287F, -6.9637F, -2.8756F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.3585F, 0.0676F, 1.1151F));

		PartDefinition growth6 = eyeSocket3.addOrReplaceChild("growth6", CubeListBuilder.create(), PartPose.offsetAndRotation(8.0F, 4.0F, 3.0F, 0.1532F, -0.9792F, -0.3464F));

		PartDefinition cube_r187 = growth6.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(276, 816).addBox(0.3277F, -5.3243F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.5F, 11.8223F, 3.906F, 0.0F, 0.0F, 1.5708F));

		PartDefinition cube_r188 = growth6.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(276, 816).addBox(0.3277F, -5.3242F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(37.5F, 31.8223F, 3.906F, 0.0F, 0.0F, 1.5708F));

		PartDefinition cube_r189 = growth6.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(356, 230).addBox(-2.0217F, -3.0743F, -2.0F, 27.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(25.5F, 13.8223F, 3.906F, 0.0F, 0.0F, 0.9599F));

		PartDefinition cube_r190 = growth6.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(353, 227).addBox(-9.0F, -2.0F, -1.0F, 27.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.0F, 3.0723F, 1.656F, 0.0F, 0.0F, 0.5672F));

		PartDefinition rightJawTop2 = rightJawTop.addOrReplaceChild("rightJawTop2", CubeListBuilder.create().texOffs(384, 0).addBox(-9.0F, -79.0F, -16.0F, 16.0F, 84.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -73.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition cube_r191 = rightJawTop2.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(350, 498).addBox(-16.0F, -80.0F, -22.0F, 14.0F, 80.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 1.0F, -27.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r192 = rightJawTop2.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(166, 678).addBox(-16.0F, -80.0F, -10.0F, 14.0F, 80.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 1.0F, 25.0F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r193 = rightJawTop2.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(704, 67).addBox(-16.0F, -14.0F, -11.0F, 14.0F, 26.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, -81.0F, -1.0F, -0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r194 = rightJawTop2.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(350, 886).addBox(-17.0F, -11.0F, -22.0F, 16.0F, 20.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.0F, -45.0F, 6.0F, -1.3205F, -0.0959F, -0.4062F));

		PartDefinition cube_r195 = rightJawTop2.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(350, 886).addBox(-17.0F, -11.0F, -22.0F, 16.0F, 20.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.0F, -45.0F, 6.0F, 0.3669F, -0.1274F, -0.2783F));

		PartDefinition cube_r196 = rightJawTop2.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(340, 876).addBox(-17.0F, -19.0F, -22.0F, 16.0F, 28.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.0F, -15.0F, 6.0F, -0.4185F, -0.1274F, -0.2783F));

		PartDefinition teeth6 = rightJawTop2.addOrReplaceChild("teeth6", CubeListBuilder.create(), PartPose.offsetAndRotation(16.0F, -15.0F, -3.0F, 0.0F, -1.5708F, 0.0F));

		PartDefinition cube_r197 = teeth6.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(292, 848).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-21.0F, -50.0F, 17.0F, -0.0501F, 0.036F, 0.5919F));

		PartDefinition cube_r198 = teeth6.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(292, 848).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-31.0F, -27.0F, 13.0F, -0.1328F, -0.0617F, 0.6446F));

		PartDefinition cube_r199 = teeth6.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(294, 864).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(32.0F, -5.0F, 16.0F, 0.1438F, -0.1224F, -0.1185F));

		PartDefinition cube_r200 = teeth6.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(294, 880).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(27.0F, -37.0F, 13.0F, 0.0486F, -0.1767F, -0.5481F));

		PartDefinition cube_r201 = teeth6.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(256, 845).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -74.0F, 17.0F, 0.0619F, -0.0176F, -0.4466F));

		PartDefinition cube_r202 = teeth6.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(294, 880).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.0F, -58.0F, 17.0F, 0.0619F, -0.0176F, -0.4466F));

		PartDefinition cube_r203 = teeth6.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(292, 848).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-32.0F, -5.0F, 16.0F, 0.0F, 0.3491F, 0.0F));

		PartDefinition Eye18 = rightJawTop2.addOrReplaceChild("Eye18", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.8187F, -28.0879F, 13.3137F, 1.1456F, 1.2002F, 1.1944F));

		PartDefinition Pupil18 = Eye18.addOrReplaceChild("Pupil18", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye19 = rightJawTop2.addOrReplaceChild("Eye19", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.8187F, -61.0879F, -5.6863F, -1.6353F, 0.828F, -1.6184F));

		PartDefinition Pupil19 = Eye19.addOrReplaceChild("Pupil19", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye20 = rightJawTop2.addOrReplaceChild("Eye20", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8187F, -66.0879F, 4.3137F, 1.6151F, 0.1744F, 1.5785F));

		PartDefinition Pupil20 = Eye20.addOrReplaceChild("Pupil20", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye21 = rightJawTop2.addOrReplaceChild("Eye21", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.8187F, -72.0879F, -5.6863F, 1.6978F, 1.2191F, 1.6901F));

		PartDefinition Pupil21 = Eye21.addOrReplaceChild("Pupil21", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Brain25 = rightJawTop2.addOrReplaceChild("Brain25", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.4253F, -43.2723F, -7.0205F, 0.2041F, -1.1264F, -1.6683F));

		PartDefinition Center_r19 = Brain25.addOrReplaceChild("Center_r19", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain26 = rightJawTop2.addOrReplaceChild("Brain26", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.4253F, -40.2723F, 5.9795F, 1.5708F, -1.4835F, -3.0543F));

		PartDefinition Center_r20 = Brain26.addOrReplaceChild("Center_r20", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain27 = rightJawTop2.addOrReplaceChild("Brain27", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.4253F, -56.2723F, 6.9795F, 2.9989F, -0.9114F, 1.7712F));

		PartDefinition Center_r21 = Brain27.addOrReplaceChild("Center_r21", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Tumor13 = rightJawTop2.addOrReplaceChild("Tumor13", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3569F, -23.5625F, -10.332F, 0.3927F, 0.0F, 0.0F));

		PartDefinition Tumor_r25 = Tumor13.addOrReplaceChild("Tumor_r25", CubeListBuilder.create().texOffs(0, 976).addBox(-5.5F, -5.5F, -7.5F, 13.0F, 13.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8864F, 0.152F, -2.2267F, -0.2384F, -0.1248F, 1.1897F));

		PartDefinition Tumor_r26 = Tumor13.addOrReplaceChild("Tumor_r26", CubeListBuilder.create().texOffs(0, 976).addBox(-10.0F, -10.0F, -5.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0977F, 3.5239F, 4.0648F, 0.2359F, 0.422F, 0.5307F));

		PartDefinition Eye9 = rightJawTop.addOrReplaceChild("Eye9", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.9924F, -4.1743F, 7.0F, 1.1456F, 1.2002F, 1.1944F));

		PartDefinition Pupil9 = Eye9.addOrReplaceChild("Pupil9", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye12 = rightJawTop.addOrReplaceChild("Eye12", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.9924F, -47.1743F, -17.0F, -1.6353F, 0.828F, -1.6184F));

		PartDefinition Pupil12 = Eye12.addOrReplaceChild("Pupil12", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye13 = rightJawTop.addOrReplaceChild("Eye13", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.9924F, -52.1743F, -7.0F, 1.6151F, 0.1744F, 1.5785F));

		PartDefinition Pupil13 = Eye13.addOrReplaceChild("Pupil13", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye14 = rightJawTop.addOrReplaceChild("Eye14", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.9924F, -58.1743F, -17.0F, 1.6978F, 1.2191F, 1.6901F));

		PartDefinition Pupil14 = Eye14.addOrReplaceChild("Pupil14", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye15 = rightJawTop.addOrReplaceChild("Eye15", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.9924F, -33.1743F, -4.0F, 1.6978F, 1.2191F, 1.6901F));

		PartDefinition Pupil15 = Eye15.addOrReplaceChild("Pupil15", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye16 = rightJawTop.addOrReplaceChild("Eye16", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.9924F, -19.1743F, 8.0F, -1.8723F, 1.2191F, -1.6901F));

		PartDefinition Pupil16 = Eye16.addOrReplaceChild("Pupil16", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye17 = rightJawTop.addOrReplaceChild("Eye17", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.9924F, -9.1743F, -8.0F, -1.3964F, -0.0872F, -1.567F));

		PartDefinition Pupil17 = Eye17.addOrReplaceChild("Pupil17", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Brain19 = rightJawTop.addOrReplaceChild("Brain19", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.599F, -29.3588F, -18.3342F, 0.2041F, -1.1264F, -1.6683F));

		PartDefinition Center_r22 = Brain19.addOrReplaceChild("Center_r22", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain20 = rightJawTop.addOrReplaceChild("Brain20", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.599F, -18.3588F, -8.3342F, 0.1034F, -0.5648F, -1.539F));

		PartDefinition Center_r23 = Brain20.addOrReplaceChild("Center_r23", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain21 = rightJawTop.addOrReplaceChild("Brain21", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.599F, -42.3588F, -4.3342F, 2.9989F, -0.9114F, 1.7712F));

		PartDefinition Center_r24 = Brain21.addOrReplaceChild("Center_r24", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain22 = rightJawTop.addOrReplaceChild("Brain22", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.599F, -31.3588F, 7.6658F, 0.1064F, -0.6082F, -1.5445F));

		PartDefinition Center_r25 = Brain22.addOrReplaceChild("Center_r25", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain23 = rightJawTop.addOrReplaceChild("Brain23", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.599F, -50.3588F, 6.6658F, -0.1635F, -0.478F, -1.5289F));

		PartDefinition Center_r26 = Brain23.addOrReplaceChild("Center_r26", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain24 = rightJawTop.addOrReplaceChild("Brain24", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.599F, -59.3588F, -2.3342F, 0.2041F, -1.1264F, -1.6683F));

		PartDefinition Center_r27 = Brain24.addOrReplaceChild("Center_r27", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition teeth5 = rightJawTop.addOrReplaceChild("teeth5", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.0F, 8.0F, 11.0F, 0.0F, -1.5272F, 0.0F));

		PartDefinition cube_r204 = teeth5.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(292, 848).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-50.0F, -44.0F, 6.0F, 0.6235F, 0.8807F, 0.3775F));

		PartDefinition cube_r205 = teeth5.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(294, 880).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.0F, -12.0F, 13.0F, 0.3428F, -0.2638F, -0.0484F));

		PartDefinition cube_r206 = teeth5.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(294, 864).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.0F, -38.0F, 15.0F, 0.3539F, -0.6945F, -0.3351F));

		PartDefinition cube_r207 = teeth5.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(294, 880).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(26.0F, -58.0F, 20.0F, 0.746F, -0.6954F, -0.5247F));

		PartDefinition cube_r208 = teeth5.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(292, 848).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-43.0F, -21.0F, 5.0F, 0.2618F, 0.3491F, 0.0F));

		PartDefinition angleJoint4 = body.addOrReplaceChild("angleJoint4", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.0F, -46.0F, 46.0F, -3.1416F, -0.8727F, 3.1416F));

		PartDefinition leftJawTop = angleJoint4.addOrReplaceChild("leftJawTop", CubeListBuilder.create().texOffs(332, 379).addBox(-9.0F, -72.0F, -23.0F, 16.0F, 80.0F, 39.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r209 = leftJawTop.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(534, 164).addBox(-11.0F, -80.0F, -22.0F, 10.0F, 84.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 8.0F, 20.0F, -0.2361F, -0.3673F, 0.0983F));

		PartDefinition cube_r210 = leftJawTop.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(624, 454).addBox(-11.0F, -80.0F, -22.0F, 10.0F, 72.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, 8.0F, -17.0F, 0.1904F, 0.1974F, 0.0336F));

		PartDefinition cube_r211 = leftJawTop.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(345, 877).addBox(-17.0F, -23.0F, -25.0F, 16.0F, 35.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.0F, -34.0F, 6.0F, 1.2928F, 0.2302F, 0.4247F));

		PartDefinition cube_r212 = leftJawTop.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(345, 877).addBox(-17.0F, -23.0F, -25.0F, 16.0F, 35.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.0F, -46.0F, 6.0F, -0.4378F, 0.0791F, -0.037F));

		PartDefinition leftJawTop2 = leftJawTop.addOrReplaceChild("leftJawTop2", CubeListBuilder.create().texOffs(160, 453).addBox(-9.0F, -79.0F, -16.0F, 16.0F, 80.0F, 32.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.0F, -73.0F, 0.0F, 0.0F, 0.0F, -0.3491F));

		PartDefinition cube_r213 = leftJawTop2.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(256, 498).addBox(-17.0F, -80.0F, -22.0F, 15.0F, 80.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 1.0F, -29.0F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r214 = leftJawTop2.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(442, 480).addBox(-17.0F, -80.0F, -22.0F, 15.0F, 80.0F, 32.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(8.0F, -3.0F, 37.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r215 = leftJawTop2.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(302, 678).addBox(-17.0F, -20.0F, -17.0F, 13.0F, 38.0F, 33.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(8.0F, -79.0F, 3.0F, -0.9163F, 0.0F, 0.0F));

		PartDefinition cube_r216 = leftJawTop2.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(361, 879).addBox(-17.0F, -21.0F, -22.0F, 13.0F, 21.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.0F, 3.0F, -9.0F, -0.2182F, 0.0F, 0.0F));

		PartDefinition teeth8 = leftJawTop2.addOrReplaceChild("teeth8", CubeListBuilder.create(), PartPose.offsetAndRotation(13.0F, -18.0F, 12.0F, -0.3927F, -1.5272F, 0.0F));

		PartDefinition cube_r217 = teeth8.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(292, 848).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.0F, -74.0F, -15.0F, 0.3145F, -0.2196F, 0.3988F));

		PartDefinition cube_r218 = teeth8.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(292, 832).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-30.0F, -59.0F, -10.0F, 0.3145F, -0.2196F, 0.3988F));

		PartDefinition cube_r219 = teeth8.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(292, 848).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-46.0F, -29.0F, 3.0F, 0.3684F, -0.1016F, 0.0658F));

		PartDefinition cube_r220 = teeth8.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(294, 880).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(26.0F, -12.0F, 7.0F, 0.3428F, -0.2638F, -0.0484F));

		PartDefinition cube_r221 = teeth8.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(294, 880).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.0F, -31.0F, -1.0F, 0.3539F, -0.6945F, -0.3351F));

		PartDefinition cube_r222 = teeth8.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(292, 832).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-52.0F, -13.0F, 11.0F, 0.2618F, 0.3491F, 0.0F));

		PartDefinition eyeSocket4 = leftJawTop2.addOrReplaceChild("eyeSocket4", CubeListBuilder.create(), PartPose.offset(0.0F, -54.0F, -2.0F));

		PartDefinition Eye22 = eyeSocket4.addOrReplaceChild("Eye22", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0076F, 1.8257F, 3.0F, -1.7864F, -1.023F, 1.5092F));

		PartDefinition Pupil22 = Eye22.addOrReplaceChild("Pupil22", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye24 = eyeSocket4.addOrReplaceChild("Eye24", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.0076F, 9.8257F, 1.0F, 0.0F, -1.5708F, 0.0F));

		PartDefinition Pupil24 = Eye24.addOrReplaceChild("Pupil24", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition body15 = eyeSocket4.addOrReplaceChild("body15", CubeListBuilder.create(), PartPose.offsetAndRotation(13.7849F, 9.3445F, -11.0471F, -2.1263F, 0.5788F, -0.1599F));

		PartDefinition Leg_r14 = body15.addOrReplaceChild("Leg_r14", CubeListBuilder.create().texOffs(364, 220).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -2.0F, 0.0F, -3.115F, 1.2391F, -2.5994F));

		PartDefinition Arm_r33 = body15.addOrReplaceChild("Arm_r33", CubeListBuilder.create().texOffs(364, 220).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2366F, -3.5182F, -24.1F, 0.7023F, -0.9708F, 2.6879F));

		PartDefinition Arm_r34 = body15.addOrReplaceChild("Arm_r34", CubeListBuilder.create().texOffs(364, 220).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2366F, -5.5182F, 2.8999F, -0.2039F, 0.5312F, -2.8169F));

		PartDefinition Arm_r35 = body15.addOrReplaceChild("Arm_r35", CubeListBuilder.create().texOffs(364, 220).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, -0.3072F, 0.0497F, -1.4177F));

		PartDefinition TorsoBase_r14 = body15.addOrReplaceChild("TorsoBase_r14", CubeListBuilder.create().texOffs(364, 220).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.224F, 0.1534F, 0.7207F, 0.576F));

		PartDefinition TorsoTop_r14 = body15.addOrReplaceChild("TorsoTop_r14", CubeListBuilder.create().texOffs(364, 220).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r14 = body15.addOrReplaceChild("Jaw_r14", CubeListBuilder.create().texOffs(364, 220).addBox(-1.0795F, -7.709F, -3.6711F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.2967F, -0.2349F, 1.3339F));

		PartDefinition Head_r14 = body15.addOrReplaceChild("Head_r14", CubeListBuilder.create().texOffs(364, 220).addBox(-7.6287F, -6.9637F, -2.8756F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.3585F, 0.0676F, 1.1151F));

		PartDefinition body16 = eyeSocket4.addOrReplaceChild("body16", CubeListBuilder.create(), PartPose.offsetAndRotation(6.7849F, -6.6555F, -0.0471F, -2.8592F, -0.182F, -1.1043F));

		PartDefinition Leg_r15 = body16.addOrReplaceChild("Leg_r15", CubeListBuilder.create().texOffs(364, 220).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -2.0F, 0.0F, -3.115F, 1.2391F, -2.5994F));

		PartDefinition Arm_r36 = body16.addOrReplaceChild("Arm_r36", CubeListBuilder.create().texOffs(364, 220).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2365F, -3.5182F, -24.1F, 0.7023F, -0.9708F, 2.6879F));

		PartDefinition Arm_r37 = body16.addOrReplaceChild("Arm_r37", CubeListBuilder.create().texOffs(364, 220).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2365F, -5.5182F, 2.8999F, -0.2039F, 0.5312F, -2.8169F));

		PartDefinition Arm_r38 = body16.addOrReplaceChild("Arm_r38", CubeListBuilder.create().texOffs(364, 220).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, -0.3072F, 0.0497F, -1.4177F));

		PartDefinition TorsoBase_r15 = body16.addOrReplaceChild("TorsoBase_r15", CubeListBuilder.create().texOffs(364, 220).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.224F, 0.1534F, 0.7207F, 0.576F));

		PartDefinition TorsoTop_r15 = body16.addOrReplaceChild("TorsoTop_r15", CubeListBuilder.create().texOffs(364, 220).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r15 = body16.addOrReplaceChild("Jaw_r15", CubeListBuilder.create().texOffs(364, 220).addBox(-1.0795F, -7.709F, -3.6711F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.2967F, -0.2349F, 1.3339F));

		PartDefinition Head_r15 = body16.addOrReplaceChild("Head_r15", CubeListBuilder.create().texOffs(364, 220).addBox(-7.6287F, -6.9637F, -2.8756F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.3585F, 0.0676F, 1.1151F));

		PartDefinition body17 = eyeSocket4.addOrReplaceChild("body17", CubeListBuilder.create(), PartPose.offsetAndRotation(10.7849F, 9.3445F, 1.9529F, -0.3844F, 1.2957F, -1.6193F));

		PartDefinition Leg_r16 = body17.addOrReplaceChild("Leg_r16", CubeListBuilder.create().texOffs(364, 220).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -2.0F, 0.0F, -3.115F, 1.2391F, -2.5994F));

		PartDefinition Arm_r39 = body17.addOrReplaceChild("Arm_r39", CubeListBuilder.create().texOffs(364, 220).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2366F, -5.5182F, 2.8999F, -0.2039F, 0.5312F, -2.8169F));

		PartDefinition Arm_r40 = body17.addOrReplaceChild("Arm_r40", CubeListBuilder.create().texOffs(364, 220).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, -0.3072F, 0.0497F, -1.4177F));

		PartDefinition TorsoBase_r16 = body17.addOrReplaceChild("TorsoBase_r16", CubeListBuilder.create().texOffs(364, 220).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.224F, 0.1534F, 0.7207F, 0.576F));

		PartDefinition TorsoTop_r16 = body17.addOrReplaceChild("TorsoTop_r16", CubeListBuilder.create().texOffs(364, 220).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r16 = body17.addOrReplaceChild("Jaw_r16", CubeListBuilder.create().texOffs(364, 220).addBox(-1.0795F, -7.709F, -3.6711F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.2967F, -0.2349F, 1.3339F));

		PartDefinition Head_r16 = body17.addOrReplaceChild("Head_r16", CubeListBuilder.create().texOffs(364, 220).addBox(-7.6287F, -6.9637F, -2.8756F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.3585F, 0.0676F, 1.1151F));

		PartDefinition body18 = eyeSocket4.addOrReplaceChild("body18", CubeListBuilder.create(), PartPose.offsetAndRotation(10.7849F, 14.3445F, 16.9529F, 1.6069F, -0.9197F, -2.6522F));

		PartDefinition Leg_r17 = body18.addOrReplaceChild("Leg_r17", CubeListBuilder.create().texOffs(360, 207).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -2.0F, 0.0F, -3.115F, 1.2391F, -2.5994F));

		PartDefinition Arm_r41 = body18.addOrReplaceChild("Arm_r41", CubeListBuilder.create().texOffs(360, 207).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2366F, -5.5182F, 2.8999F, -0.2039F, 0.5312F, -2.8169F));

		PartDefinition Arm_r42 = body18.addOrReplaceChild("Arm_r42", CubeListBuilder.create().texOffs(360, 207).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, -0.3072F, 0.0497F, -1.4177F));

		PartDefinition TorsoBase_r17 = body18.addOrReplaceChild("TorsoBase_r17", CubeListBuilder.create().texOffs(360, 207).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 3.224F, 0.1534F, 0.7207F, 0.576F));

		PartDefinition TorsoTop_r17 = body18.addOrReplaceChild("TorsoTop_r17", CubeListBuilder.create().texOffs(360, 207).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r17 = body18.addOrReplaceChild("Jaw_r17", CubeListBuilder.create().texOffs(360, 207).addBox(-1.0795F, -7.709F, -3.6711F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.2967F, -0.2349F, 1.3339F));

		PartDefinition Head_r17 = body18.addOrReplaceChild("Head_r17", CubeListBuilder.create().texOffs(360, 207).addBox(-7.6287F, -6.9637F, -2.8756F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.3585F, 0.0676F, 1.1151F));

		PartDefinition growth7 = eyeSocket4.addOrReplaceChild("growth7", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r223 = growth7.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(276, 816).addBox(0.3277F, -5.3243F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.5F, 30.75F, 2.25F, 0.0F, 0.0F, 1.5708F));

		PartDefinition cube_r224 = growth7.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(276, 816).addBox(0.3277F, -5.3243F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(37.5F, 50.75F, 2.25F, 0.0F, 0.0F, 1.5708F));

		PartDefinition cube_r225 = growth7.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(356, 230).addBox(-2.0217F, -3.0743F, -2.0F, 27.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(25.5F, 32.75F, 2.25F, 0.0F, 0.0F, 0.9599F));

		PartDefinition cube_r226 = growth7.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(353, 227).addBox(-9.0F, -2.0F, -1.0F, 27.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.0F, 22.0F, 0.0F, 0.0F, 0.0F, 0.5672F));

		PartDefinition growth8 = eyeSocket4.addOrReplaceChild("growth8", CubeListBuilder.create(), PartPose.offsetAndRotation(4.8188F, -4.2557F, 10.4378F, 0.829F, 0.0F, 0.0F));

		PartDefinition cube_r227 = growth8.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(355, 229).addBox(-2.0217F, -2.0743F, -2.0F, 27.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(34.9312F, 33.0057F, -0.6878F, 0.0F, 0.0F, 1.309F));

		PartDefinition cube_r228 = growth8.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(276, 816).addBox(-2.0217F, -3.0743F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(41.6812F, 52.0057F, -0.1878F, 0.0F, 0.0F, 0.9599F));

		PartDefinition cube_r229 = growth8.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(276, 816).addBox(-2.0217F, -3.0743F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.6812F, 13.0057F, -0.1878F, 0.0F, 0.0F, 0.9599F));

		PartDefinition cube_r230 = growth8.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(354, 228).addBox(-2.0217F, -3.0743F, -3.0F, 27.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.6812F, 13.0057F, -0.1878F, 0.0F, 0.0F, 0.9599F));

		PartDefinition cube_r231 = growth8.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(353, 227).addBox(-9.0F, -2.0F, -1.0F, 27.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.1812F, 2.2557F, -2.4378F, 0.0F, 0.0F, 0.5672F));

		PartDefinition growth9 = eyeSocket4.addOrReplaceChild("growth9", CubeListBuilder.create(), PartPose.offsetAndRotation(4.8188F, -8.2557F, -5.5622F, -1.1751F, 0.1209F, 0.0503F));

		PartDefinition cube_r232 = growth9.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(355, 229).addBox(-2.0217F, -2.0743F, -2.0F, 27.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.9312F, 36.0057F, -0.6878F, 0.0F, 0.0F, 2.3126F));

		PartDefinition cube_r233 = growth9.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(276, 816).addBox(-2.0217F, -3.0743F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6812F, 52.0057F, -0.1878F, 0.0F, 0.0F, 2.138F));

		PartDefinition cube_r234 = growth9.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(276, 816).addBox(-2.0217F, -3.0743F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.6812F, 13.0057F, -0.1878F, 0.0F, 0.0F, 1.789F));

		PartDefinition cube_r235 = growth9.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(354, 228).addBox(-2.0217F, -3.0743F, -3.0F, 27.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.6812F, 13.0057F, -0.1878F, 0.0F, 0.0F, 1.3526F));

		PartDefinition cube_r236 = growth9.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(353, 227).addBox(-9.0F, -2.0F, -1.0F, 27.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.1812F, 2.2557F, -2.4378F, 0.0F, 0.0F, 0.5672F));

		PartDefinition Eye25 = eyeSocket4.addOrReplaceChild("Eye25", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.0076F, -8.1743F, 6.0F, 0.0F, -1.5708F, -0.3927F));

		PartDefinition Pupil25 = Eye25.addOrReplaceChild("Pupil25", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye26 = eyeSocket4.addOrReplaceChild("Eye26", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.0076F, -11.1743F, -1.0F, -1.5708F, -1.1781F, 1.0472F));

		PartDefinition Pupil26 = Eye26.addOrReplaceChild("Pupil26", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition body19 = eyeSocket4.addOrReplaceChild("body19", CubeListBuilder.create(), PartPose.offsetAndRotation(6.7849F, -17.6555F, -0.0471F, 0.2028F, 0.7124F, -2.3147F));

		PartDefinition Leg_r18 = body19.addOrReplaceChild("Leg_r18", CubeListBuilder.create().texOffs(360, 207).addBox(-1.1031F, -0.7548F, -1.27F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -2.0F, 0.0F, -3.115F, 1.2391F, -2.5994F));

		PartDefinition Arm_r43 = body19.addOrReplaceChild("Arm_r43", CubeListBuilder.create().texOffs(360, 207).addBox(-0.5219F, -0.4371F, -1.7124F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2365F, -5.5182F, 2.8999F, -0.2039F, 0.5312F, -2.8169F));

		PartDefinition Arm_r44 = body19.addOrReplaceChild("Arm_r44", CubeListBuilder.create().texOffs(360, 207).addBox(-0.6482F, -1.3468F, -1.4118F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7503F, -2.9185F, 12.3653F, -0.3072F, 0.0497F, -1.4177F));

		PartDefinition TorsoBase_r18 = body19.addOrReplaceChild("TorsoBase_r18", CubeListBuilder.create().texOffs(360, 207).addBox(-3.25F, -1.0F, -3.5F, 6.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0912F, -1.28F, 0.224F, 0.1534F, 0.7207F, 0.576F));

		PartDefinition TorsoTop_r18 = body19.addOrReplaceChild("TorsoTop_r18", CubeListBuilder.create().texOffs(360, 207).addBox(-6.0F, -3.5F, -4.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.06F, -0.5945F, 5.1262F, 0.0177F, 0.4775F, 0.2877F));

		PartDefinition Jaw_r18 = body19.addOrReplaceChild("Jaw_r18", CubeListBuilder.create().texOffs(360, 207).addBox(-1.0795F, -7.709F, -3.6711F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.2967F, -0.2349F, 1.3339F));

		PartDefinition Head_r18 = body19.addOrReplaceChild("Head_r18", CubeListBuilder.create().texOffs(360, 207).addBox(-7.6287F, -6.9637F, -2.8756F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.06F, -2.5945F, 7.1262F, 0.3585F, 0.0676F, 1.1151F));

		PartDefinition Brain33 = leftJawTop2.addOrReplaceChild("Brain33", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.361F, -63.8006F, 15.5281F, 0.1034F, -0.5648F, -1.539F));

		PartDefinition Center_r28 = Brain33.addOrReplaceChild("Center_r28", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain34 = leftJawTop2.addOrReplaceChild("Brain34", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.361F, -26.8006F, 11.5281F, 0.1034F, -0.5648F, -1.539F));

		PartDefinition Center_r29 = Brain34.addOrReplaceChild("Center_r29", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain35 = leftJawTop2.addOrReplaceChild("Brain35", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.361F, -35.8006F, -17.4719F, 2.0333F, -1.4733F, 2.7644F));

		PartDefinition Center_r30 = Brain35.addOrReplaceChild("Center_r30", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain36 = leftJawTop2.addOrReplaceChild("Brain36", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.361F, -47.8006F, -3.4719F, 2.0333F, -1.4733F, 2.7644F));

		PartDefinition Center_r31 = Brain36.addOrReplaceChild("Center_r31", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain37 = leftJawTop2.addOrReplaceChild("Brain37", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.361F, -33.8006F, -3.4719F, 0.1034F, -0.5648F, -1.539F));

		PartDefinition Center_r32 = Brain37.addOrReplaceChild("Center_r32", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Eye31 = leftJawTop2.addOrReplaceChild("Eye31", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.7544F, -22.6162F, -20.1377F, -1.2815F, 1.0196F, -1.2995F));

		PartDefinition Pupil31 = Eye31.addOrReplaceChild("Pupil31", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye32 = leftJawTop2.addOrReplaceChild("Eye32", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.7544F, -61.6162F, 0.8623F, -1.3423F, 0.8508F, -1.3747F));

		PartDefinition Pupil32 = Eye32.addOrReplaceChild("Pupil32", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye33 = leftJawTop2.addOrReplaceChild("Eye33", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.7544F, -43.6162F, 12.8623F, -1.2334F, 1.1026F, -1.2444F));

		PartDefinition Pupil33 = Eye33.addOrReplaceChild("Pupil33", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye35 = leftJawTop2.addOrReplaceChild("Eye35", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.7544F, -15.6162F, 0.8623F, -1.4141F, 0.2931F, -1.5022F));

		PartDefinition Pupil35 = Eye35.addOrReplaceChild("Pupil35", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition teeth7 = leftJawTop.addOrReplaceChild("teeth7", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0F, 8.0F, 12.0F, -0.3927F, -1.5272F, 0.0F));

		PartDefinition cube_r237 = teeth7.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(292, 848).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-56.0F, -44.0F, -13.0F, 0.6235F, 0.8807F, 0.3775F));

		PartDefinition cube_r238 = teeth7.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(294, 880).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.0F, -12.0F, 7.0F, 0.3428F, -0.2638F, -0.0484F));

		PartDefinition cube_r239 = teeth7.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(294, 880).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.0F, -31.0F, -1.0F, 0.3539F, -0.6945F, -0.3351F));

		PartDefinition cube_r240 = teeth7.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(294, 864).addBox(-1.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(26.0F, -58.0F, -8.0F, 0.746F, -0.6954F, -0.5247F));

		PartDefinition cube_r241 = teeth7.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(292, 832).addBox(-15.0F, -16.0F, -1.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-51.0F, -13.0F, 1.0F, 0.2618F, 0.3491F, 0.0F));

		PartDefinition Eye23 = leftJawTop.addOrReplaceChild("Eye23", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.9924F, -12.1743F, 5.0F, -1.4141F, 0.2931F, -1.5022F));

		PartDefinition Pupil23 = Eye23.addOrReplaceChild("Pupil23", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye27 = leftJawTop.addOrReplaceChild("Eye27", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.9924F, -39.1743F, 14.0F, 1.1456F, 1.2002F, 1.1944F));

		PartDefinition Pupil27 = Eye27.addOrReplaceChild("Pupil27", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye28 = leftJawTop.addOrReplaceChild("Eye28", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.9924F, -35.1743F, -18.0F, -1.2334F, 1.1026F, -1.2444F));

		PartDefinition Pupil28 = Eye28.addOrReplaceChild("Pupil28", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye29 = leftJawTop.addOrReplaceChild("Eye29", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.9924F, -53.1743F, 5.0F, -1.3423F, 0.8508F, -1.3747F));

		PartDefinition Pupil29 = Eye29.addOrReplaceChild("Pupil29", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Eye30 = leftJawTop.addOrReplaceChild("Eye30", CubeListBuilder.create().texOffs(298, 209).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.9924F, -14.1743F, -16.0F, -1.2815F, 1.0196F, -1.2995F));

		PartDefinition Pupil30 = Eye30.addOrReplaceChild("Pupil30", CubeListBuilder.create().texOffs(306, 203).addBox(-2.5F, -2.5F, 1.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 0.0F, -4.25F));

		PartDefinition Brain28 = leftJawTop.addOrReplaceChild("Brain28", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.599F, -25.3588F, 0.6658F, 0.1034F, -0.5648F, -1.539F));

		PartDefinition Center_r33 = Brain28.addOrReplaceChild("Center_r33", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain29 = leftJawTop.addOrReplaceChild("Brain29", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.599F, -39.3588F, 0.6658F, 2.0333F, -1.4733F, 2.7644F));

		PartDefinition Center_r34 = Brain29.addOrReplaceChild("Center_r34", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain30 = leftJawTop.addOrReplaceChild("Brain30", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.599F, -54.3588F, -13.3342F, 2.0333F, -1.4733F, 2.7644F));

		PartDefinition Center_r35 = Brain30.addOrReplaceChild("Center_r35", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain31 = leftJawTop.addOrReplaceChild("Brain31", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.599F, -18.3588F, 15.6658F, 0.1034F, -0.5648F, -1.539F));

		PartDefinition Center_r36 = Brain31.addOrReplaceChild("Center_r36", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Brain32 = leftJawTop.addOrReplaceChild("Brain32", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.599F, -55.3588F, 19.6658F, 0.1034F, -0.5648F, -1.539F));

		PartDefinition Center_r37 = Brain32.addOrReplaceChild("Center_r37", CubeListBuilder.create().texOffs(112, 978).addBox(-4.0F, -3.0F, -4.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.9876F, -1.3679F, 0.0F, 0.0F, -0.3491F, 0.0F));

		return LayerDefinition.create(meshdefinition, 1024, 1024);
	}
	private void AnimateBrain(ModelPart part , float v){
		part.xScale = 1 + Mth.sin(v/8)/8;
		part.yScale = 1 + Mth.cos(v/8)/7;
		part.zScale = 1 + Mth.sin(v/8)/8;
	}
	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float mawOpening = opening * 0.01f;
		float secondOp = mawOpening * 0.25f;
		if (entity instanceof Matriarch matriarch && matriarch.getTargetSync() != -1){
			if (opening < 80){
				opening++;
			}
		}else {
			if (opening > 0){
				opening--;
			}
		}
		float smallMovement1 = Mth.cos(ageInTicks/10)/16;
		float smallMovement2 = Mth.sin(ageInTicks/10)/15;
		float smallMovement3 = Mth.cos(ageInTicks/10)/14;
		float smallMovement4 = Mth.sin(ageInTicks/10)/13;
		animateTentacleX(bottomJaw,mawOpening+smallMovement1);
		animateTentacleX(bottomJaw2,secondOp+smallMovement2);
		animateTentacleZ(rightJaw,mawOpening+smallMovement3);
		animateTentacleZ(rightJaw2,secondOp+smallMovement4);
		animateTentacleZ(leftJaw,mawOpening+smallMovement1);
		animateTentacleZ(leftJaw2,secondOp+smallMovement2);
		animateTentacleZ(rightJawTop,mawOpening+smallMovement3);
		animateTentacleZ(rightJawTop2,secondOp+smallMovement4);
		animateTentacleZ(leftJawTop,mawOpening+smallMovement1);
		animateTentacleZ(leftJawTop2,secondOp+smallMovement2);
		AnimateBrain(Brain1,ageInTicks);
		AnimateBrain(Brain2,-ageInTicks);
		AnimateBrain(Brain3,ageInTicks);
		AnimateBrain(Brain4,ageInTicks);
		AnimateBrain(Brain5,-ageInTicks);
		AnimateBrain(Brain6,-ageInTicks);
		AnimateBrain(Brain7,-ageInTicks);
		AnimateBrain(Brain8,ageInTicks);
		AnimateBrain(Brain9,ageInTicks);
		AnimateBrain(Brain10,-ageInTicks);
		AnimateBrain(Brain11,ageInTicks);
		AnimateBrain(Brain12,-ageInTicks);
		AnimateBrain(Brain13,ageInTicks);
		AnimateBrain(Brain14,ageInTicks);
		AnimateBrain(Brain15,-ageInTicks);
		AnimateBrain(Brain16,ageInTicks);
		AnimateBrain(Brain17,-ageInTicks);
		AnimateBrain(Brain18,ageInTicks);
		AnimateBrain(Brain19,ageInTicks);
		AnimateBrain(Brain20,-ageInTicks);
		AnimateBrain(Brain21,ageInTicks);
		AnimateBrain(Brain22,-ageInTicks);
		AnimateBrain(Brain23,ageInTicks);
		AnimateBrain(Brain24,ageInTicks);
		AnimateBrain(Brain25,-ageInTicks);
		AnimateBrain(Brain26,ageInTicks);
		AnimateBrain(Brain27,ageInTicks);
		AnimateBrain(Brain28,-ageInTicks);
		AnimateBrain(Brain29,ageInTicks);
		AnimateBrain(Brain30,ageInTicks);
		AnimateBrain(Brain31,-ageInTicks);
		AnimateBrain(Brain32,ageInTicks);
		AnimateBrain(Brain33,-ageInTicks);
		AnimateBrain(Brain34,ageInTicks);
		AnimateBrain(Brain35,ageInTicks);
		AnimateBrain(Brain36,-ageInTicks);
		AnimateBrain(Brain37,ageInTicks);

		float val1 = Mth.cos(ageInTicks/7)/10;
		float val2 = Mth.sin(ageInTicks/8)/10;
		float val3 = Mth.cos(ageInTicks/6)/10;
		float val4 = Mth.sin(ageInTicks/5)/10;

		animateTumor(Tumor,val1);
		animateTumor(Tumor2,val2);
		animateTumor(Tumor3,-val3);
		animateTumor(Tumor4,val4);
		animateTumor(Tumor5,-val1);
		animateTumor(Tumor6,val2);
		animateTumor(Tumor7,val3);
		animateTumor(Tumor8,-val4);
		animateTumor(Tumor9,val1);
		animateTumor(Tumor10,val2);
		animateTumor(Tumor11,-val3);
		animateTumor(Tumor12,val4);
		animateTumor(Tumor13,val1);

		animateTentacleX(Eye,val1);
		animateTentacleY(Eye2,val2);
		animateTentacleZ(Eye3,val3);
		animateTentacleY(Eye4,-val4);
		animateTentacleZ(Eye5,val1);
		animateTentacleY(Eye6,-val2);
		animateTentacleZ(Eye7,val3);
		animateTentacleY(Eye8,val4);
		animateTentacleX(Eye9,-val1);
		animateTentacleY(Eye10,val2);
		animateTentacleZ(Eye11,val3);
		animateTentacleY(Eye12,-val4);
		animateTentacleX(Eye13,val1);
		animateTentacleZ(Eye14,val2);
		animateTentacleX(Eye15,-val3);
		animateTentacleZ(Eye16,val4);
		animateTentacleX(Eye17,-val1);
		animateTentacleY(Eye18,val2);
		animateTentacleZ(Eye19,-val3);
		animateTentacleY(Eye30,val4);
		animateTentacleX(Eye20,val1);
		animateTentacleY(Eye21,val2);
		animateTentacleZ(Eye22,-val3);
		animateTentacleY(Eye23,-val4);
		animateTentacleX(Eye24,val1);
		animateTentacleZ(Eye25,val2);
		animateTentacleX(Eye26,-val3);
		animateTentacleY(Eye27,-val4);
		animateTentacleZ(Eye28,val1);
		animateTentacleY(Eye29,val2);
		animateTentacleX(Eye31,-val3);
		animateTentacleZ(Eye32,val4);
		animateTentacleX(Eye35,val1);
		animateTentacleZ(Eye33,-val2);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}