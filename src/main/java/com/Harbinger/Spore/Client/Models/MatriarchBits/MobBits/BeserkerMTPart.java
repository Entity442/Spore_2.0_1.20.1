package com.Harbinger.Spore.Client.Models.MatriarchBits.MobBits;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.world.entity.LivingEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.builders.*;


public class BeserkerMTPart<T extends LivingEntity> extends EntityModel<T> {
	private final ModelPart segment;
	private final ModelPart hand;
	private final ModelPart spikyparts2;
	private final ModelPart claws2;
	private final ModelPart claw;
	private final ModelPart claw2;
	private final ModelPart claw3;
	private final ModelPart claw4;
	private final ModelPart claw5;
	private final ModelPart hand2;
	private final ModelPart spikyparts;
	private final ModelPart claws;
	private final ModelPart claw6;
	private final ModelPart claw7;
	private final ModelPart claw8;
	private final ModelPart claw9;
	private final ModelPart claw10;

	public BeserkerMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.hand = this.segment.getChild("hand");
		this.spikyparts2 = this.hand.getChild("spikyparts2");
		this.claws2 = this.hand.getChild("claws2");
		this.claw = this.claws2.getChild("claw");
		this.claw2 = this.claws2.getChild("claw2");
		this.claw3 = this.claws2.getChild("claw3");
		this.claw4 = this.claws2.getChild("claw4");
		this.claw5 = this.claws2.getChild("claw5");
		this.hand2 = this.segment.getChild("hand2");
		this.spikyparts = this.hand2.getChild("spikyparts");
		this.claws = this.hand2.getChild("claws");
		this.claw6 = this.claws.getChild("claw6");
		this.claw7 = this.claws.getChild("claw7");
		this.claw8 = this.claws.getChild("claw8");
		this.claw9 = this.claws.getChild("claw9");
		this.claw10 = this.claws.getChild("claw10");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition hand = segment.addOrReplaceChild("hand", CubeListBuilder.create().texOffs(46, 0).addBox(-4.2239F, -0.401F, -4.3482F, 9.0F, 10.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7761F, 0.6919F, -0.1269F, 0.0F, 0.0F, 1.0472F));

		PartDefinition spikyparts2 = hand.addOrReplaceChild("spikyparts2", CubeListBuilder.create(), PartPose.offsetAndRotation(15.612F, 19.4505F, 7.0491F, 0.0788F, 0.0503F, -0.1332F));

		PartDefinition spikypartsback_r1 = spikyparts2.addOrReplaceChild("spikypartsback_r1", CubeListBuilder.create().texOffs(147, 35).addBox(0.0F, -2.0F, 0.5F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.258F, -19.1133F, -1.9198F, -0.089F, 0.3085F, 0.1065F));

		PartDefinition spikypartsback_r2 = spikyparts2.addOrReplaceChild("spikypartsback_r2", CubeListBuilder.create().texOffs(147, 35).addBox(0.0F, -2.0F, 0.5F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.9216F, -18.1092F, -2.1841F, -0.0867F, -0.2132F, 0.1519F));

		PartDefinition spikypartsback_r3 = spikyparts2.addOrReplaceChild("spikypartsback_r3", CubeListBuilder.create().texOffs(147, 35).addBox(0.0F, -2.0F, 0.5F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.8045F, -15.3512F, -2.4969F, -0.0848F, 0.0477F, 0.1295F));

		PartDefinition spikypartsback_r4 = spikyparts2.addOrReplaceChild("spikypartsback_r4", CubeListBuilder.create().texOffs(147, 35).addBox(0.0F, -2.0F, 0.5F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2636F, -19.4377F, -2.1976F, -0.0867F, -0.2132F, 0.1519F));

		PartDefinition spikypartsback_r5 = spikyparts2.addOrReplaceChild("spikypartsback_r5", CubeListBuilder.create().texOffs(147, 35).addBox(0.0F, -2.0F, 0.5F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.3601F, -14.6012F, -2.2811F, -0.0876F, -0.2566F, 0.1559F));

		PartDefinition spikypartsback_r6 = spikyparts2.addOrReplaceChild("spikypartsback_r6", CubeListBuilder.create().texOffs(147, 35).addBox(0.75F, -6.25F, 0.0F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.8348F, -14.9421F, -2.3792F, -0.103F, -0.6041F, 0.1922F));

		PartDefinition spikypartsback_r7 = spikyparts2.addOrReplaceChild("spikypartsback_r7", CubeListBuilder.create().texOffs(147, 35).addBox(0.0F, -2.0F, 0.5F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.8348F, -14.9421F, -2.3792F, -0.0848F, 0.0477F, 0.1295F));

		PartDefinition spines_r1 = spikyparts2.addOrReplaceChild("spines_r1", CubeListBuilder.create().texOffs(120, 78).addBox(-11.5F, 14.5F, 0.0F, 5.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.2961F, -36.2839F, -4.483F, -0.0848F, -0.0393F, 0.1369F));

		PartDefinition spikyparts_r1 = spikyparts2.addOrReplaceChild("spikyparts_r1", CubeListBuilder.create().texOffs(147, 30).addBox(0.0F, -2.0F, -3.0F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.5602F, -14.3498F, -10.8482F, -0.086F, -0.1697F, 0.1481F));

		PartDefinition spikyparts_r2 = spikyparts2.addOrReplaceChild("spikyparts_r2", CubeListBuilder.create().texOffs(147, 30).addBox(1.0146F, -2.1327F, -3.056F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.4994F, -15.1679F, -11.0837F, -0.0933F, -0.4304F, 0.1726F));

		PartDefinition spikyparts_r3 = spikyparts2.addOrReplaceChild("spikyparts_r3", CubeListBuilder.create().texOffs(147, 30).addBox(0.5877F, -1.3257F, -2.8886F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.3971F, -15.7464F, -10.8813F, -0.0851F, 0.0912F, 0.1258F));

		PartDefinition spikyparts_r4 = spikyparts2.addOrReplaceChild("spikyparts_r4", CubeListBuilder.create().texOffs(147, 30).addBox(1.5604F, -2.2597F, -2.1353F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5041F, -20.0305F, -11.8726F, -0.0953F, -0.4739F, 0.1771F));

		PartDefinition spikyparts_r5 = spikyparts2.addOrReplaceChild("spikyparts_r5", CubeListBuilder.create().texOffs(147, 30).addBox(1.1807F, -0.6514F, -3.1926F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.7438F, -20.5477F, -10.4189F, -0.0876F, -0.2566F, 0.1559F));

		PartDefinition spikyparts_r6 = spikyparts2.addOrReplaceChild("spikyparts_r6", CubeListBuilder.create().texOffs(147, 30).addBox(-1.0F, -2.0F, -3.0F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.7843F, -20.0023F, -10.2619F, -0.0867F, -0.2132F, 0.1519F));

		PartDefinition spikyparts_r7 = spikyparts2.addOrReplaceChild("spikyparts_r7", CubeListBuilder.create().texOffs(147, 30).addBox(0.0F, -2.0F, -3.0F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.8461F, -19.9692F, -10.6213F, -0.0903F, 0.352F, 0.1024F));

		PartDefinition claws2 = hand.addOrReplaceChild("claws2", CubeListBuilder.create(), PartPose.offsetAndRotation(15.612F, 19.4505F, 7.0491F, 0.0788F, 0.0503F, -0.1332F));

		PartDefinition claw = claws2.addOrReplaceChild("claw", CubeListBuilder.create(), PartPose.offset(-16.9682F, -14.0455F, -3.161F));

		PartDefinition claw_r1 = claw.addOrReplaceChild("claw_r1", CubeListBuilder.create().texOffs(130, 16).addBox(-3.0F, -0.5F, 0.0F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0891F, 0.0626F, -0.2216F));

		PartDefinition claw2 = claws2.addOrReplaceChild("claw2", CubeListBuilder.create(), PartPose.offset(-16.7959F, -14.3146F, -6.5709F));

		PartDefinition claw_r2 = claw2.addOrReplaceChild("claw_r2", CubeListBuilder.create().texOffs(130, 16).addBox(-3.0F, -0.5F, 0.0F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0657F, -0.0954F, -0.0342F));

		PartDefinition claw3 = claws2.addOrReplaceChild("claw3", CubeListBuilder.create(), PartPose.offset(-16.6161F, -14.5956F, -10.1304F));

		PartDefinition claw_r3 = claw3.addOrReplaceChild("claw_r3", CubeListBuilder.create().texOffs(130, 16).addBox(-3.0F, -0.5F, 0.0F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0669F, -0.153F, -0.2058F));

		PartDefinition claw4 = claws2.addOrReplaceChild("claw4", CubeListBuilder.create(), PartPose.offset(-9.9384F, -13.2481F, -4.8775F));

		PartDefinition claw_r4 = claw4.addOrReplaceChild("claw_r4", CubeListBuilder.create().texOffs(122, 16).addBox(0.0F, -1.5F, 0.0F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0702F, -0.1249F, 0.1436F));

		PartDefinition claw5 = claws2.addOrReplaceChild("claw5", CubeListBuilder.create(), PartPose.offset(-9.7875F, -13.4839F, -7.8644F));

		PartDefinition claw_r5 = claw5.addOrReplaceChild("claw_r5", CubeListBuilder.create().texOffs(122, 16).addBox(0.0F, -1.5F, 0.0F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.233F, 0.1543F, 0.0036F));

		PartDefinition hand2 = segment.addOrReplaceChild("hand2", CubeListBuilder.create().texOffs(44, 34).addBox(-4.2611F, -0.6378F, -3.8585F, 9.0F, 12.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2611F, -0.0713F, -0.6166F, 0.0F, 0.0F, -1.2217F));

		PartDefinition spikyparts = hand2.addOrReplaceChild("spikyparts", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.7444F, 20.5689F, 8.6792F, 0.0894F, 0.0272F, 0.1398F));

		PartDefinition spikyparts_r8 = spikyparts.addOrReplaceChild("spikyparts_r8", CubeListBuilder.create().texOffs(147, 30).addBox(0.0F, -2.0F, -1.5F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.2487F, -17.1795F, -12.303F, -0.09F, -0.3435F, -0.1098F));

		PartDefinition spikyparts_r9 = spikyparts.addOrReplaceChild("spikyparts_r9", CubeListBuilder.create().texOffs(147, 30).addBox(17.8695F, -4.635F, 4.534F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.3671F, -16.2205F, -11.367F, -0.0903F, 0.352F, -0.1714F));

		PartDefinition spikyparts_r10 = spikyparts.addOrReplaceChild("spikyparts_r10", CubeListBuilder.create().texOffs(147, 30).addBox(0.2115F, -2.0846F, -2.5263F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.3534F, -21.9871F, -10.7323F, -0.0867F, -0.2132F, -0.1218F));

		PartDefinition spikyparts_r11 = spikyparts.addOrReplaceChild("spikyparts_r11", CubeListBuilder.create().texOffs(147, 30).addBox(0.2538F, -2.0846F, -2.5365F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.3429F, -21.5579F, -10.6829F, -0.0876F, -0.2566F, -0.1179F));

		PartDefinition spikyparts_r12 = spikyparts.addOrReplaceChild("spikyparts_r12", CubeListBuilder.create().texOffs(147, 30).addBox(1.9124F, -2.8012F, -1.95F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.7241F, -20.3027F, -12.1754F, -0.0953F, -0.4739F, -0.0966F));

		PartDefinition spikyparts_r13 = spikyparts.addOrReplaceChild("spikyparts_r13", CubeListBuilder.create().texOffs(147, 30).addBox(-1.25F, -3.0F, -3.5F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.1908F, -15.805F, -10.3131F, -0.086F, -0.1697F, -0.1257F));

		PartDefinition spikyparts_r14 = spikyparts.addOrReplaceChild("spikyparts_r14", CubeListBuilder.create().texOffs(147, 30).addBox(19.0637F, -1.3984F, -0.277F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8302F, -12.5467F, -11.6271F, -0.0851F, 0.0912F, -0.148F));

		PartDefinition spikyparts_r15 = spikyparts.addOrReplaceChild("spikyparts_r15", CubeListBuilder.create().texOffs(147, 30).addBox(19.2425F, -2.385F, -5.4101F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.6606F, -11.151F, -11.8295F, -0.086F, -0.1697F, -0.1257F));

		PartDefinition spikyparts_r16 = spikyparts.addOrReplaceChild("spikyparts_r16", CubeListBuilder.create().texOffs(147, 30).addBox(19.2425F, -3.3851F, -5.4101F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7213F, -11.9691F, -11.594F, -0.086F, -0.1697F, -0.1257F));

		PartDefinition spines_r2 = spikyparts.addOrReplaceChild("spines_r2", CubeListBuilder.create().texOffs(118, 47).addBox(2.5F, 12.5F, 0.25F, 5.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.3356F, -36.2894F, -4.483F, -0.0848F, -0.0393F, -0.1369F));

		PartDefinition spikypartsback_r8 = spikyparts.addOrReplaceChild("spikypartsback_r8", CubeListBuilder.create().texOffs(147, 35).addBox(0.0F, -2.0F, 0.5F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.0332F, -14.3287F, -2.3332F, -0.09F, -0.3435F, -0.1098F));

		PartDefinition spikypartsback_r9 = spikyparts.addOrReplaceChild("spikypartsback_r9", CubeListBuilder.create().texOffs(147, 35).addBox(0.0F, -2.0F, 0.5F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.3754F, -20.7759F, -1.7732F, -0.0851F, 0.0912F, -0.148F));

		PartDefinition spikypartsback_r10 = spikyparts.addOrReplaceChild("spikypartsback_r10", CubeListBuilder.create().texOffs(147, 35).addBox(0.0F, -2.0F, 0.5F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6686F, -12.9491F, -2.6306F, -0.0851F, 0.0912F, -0.148F));

		PartDefinition spikypartsback_r11 = spikyparts.addOrReplaceChild("spikypartsback_r11", CubeListBuilder.create().texOffs(147, 35).addBox(0.0F, -2.0F, 0.5F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.7465F, -14.3789F, -2.4184F, -0.0876F, -0.2566F, -0.1179F));

		PartDefinition spikypartsback_r12 = spikyparts.addOrReplaceChild("spikypartsback_r12", CubeListBuilder.create().texOffs(147, 35).addBox(0.0F, -2.0F, 0.5F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.3811F, -20.4772F, -1.909F, -0.0878F, 0.2651F, -0.1633F));

		PartDefinition spikypartsback_r13 = spikyparts.addOrReplaceChild("spikypartsback_r13", CubeListBuilder.create().texOffs(147, 35).addBox(0.0F, -2.0F, 0.5F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.1014F, -17.032F, -2.2528F, -0.0855F, 0.1346F, -0.1517F));

		PartDefinition spikypartsback_r14 = spikyparts.addOrReplaceChild("spikypartsback_r14", CubeListBuilder.create().texOffs(147, 35).addBox(1.5F, -1.25F, 0.5F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.1793F, -18.4618F, -2.0406F, -0.0867F, -0.2132F, -0.1218F));

		PartDefinition claws = hand2.addOrReplaceChild("claws", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.7444F, 20.5689F, 8.6792F, 0.0894F, 0.0272F, 0.1398F));

		PartDefinition claw6 = claws.addOrReplaceChild("claw6", CubeListBuilder.create(), PartPose.offset(10.1352F, -12.9808F, -8.1391F));

		PartDefinition claw_r6 = claw6.addOrReplaceChild("claw_r6", CubeListBuilder.create().texOffs(130, 16).addBox(-3.0F, -1.5F, 0.0F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1089F, -0.1676F, -0.1244F));

		PartDefinition claw7 = claws.addOrReplaceChild("claw7", CubeListBuilder.create(), PartPose.offset(10.0537F, -12.713F, -5.1522F));

		PartDefinition claw_r7 = claw7.addOrReplaceChild("claw_r7", CubeListBuilder.create().texOffs(130, 16).addBox(-3.0F, -1.5F, 0.0F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1296F, -0.1743F, -0.2531F));

		PartDefinition claw8 = claws.addOrReplaceChild("claw8", CubeListBuilder.create(), PartPose.offset(17.1188F, -14.1138F, -9.8557F));

		PartDefinition claw_r8 = claw8.addOrReplaceChild("claw_r8", CubeListBuilder.create().texOffs(122, 16).addBox(0.0F, -0.5F, 0.0F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.096F, 0.0191F, 0.033F));

		PartDefinition claw9 = claws.addOrReplaceChild("claw9", CubeListBuilder.create(), PartPose.offset(17.0216F, -13.7947F, -6.2961F));

		PartDefinition claw_r9 = claw9.addOrReplaceChild("claw_r9", CubeListBuilder.create().texOffs(122, 16).addBox(0.0F, -0.5F, 0.0F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0848F, 0.0477F, -0.1443F));

		PartDefinition claw10 = claws.addOrReplaceChild("claw10", CubeListBuilder.create(), PartPose.offset(16.9285F, -13.489F, -2.8862F));

		PartDefinition claw_r10 = claw10.addOrReplaceChild("claw_r10", CubeListBuilder.create().texOffs(122, 16).addBox(0.0F, -0.5F, 0.0F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0461F, -0.0915F, 0.12F));

		return LayerDefinition.create(meshdefinition, 256, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}