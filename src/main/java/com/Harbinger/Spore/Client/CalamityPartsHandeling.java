package com.Harbinger.Spore.Client;

import com.Harbinger.Spore.Client.Models.*;
import com.Harbinger.Spore.Client.Models.MatriarchBits.MatriarchFaceModel;
import com.Harbinger.Spore.Client.Models.MatriarchBits.MatriarchSegment1;
import com.Harbinger.Spore.Client.Models.MatriarchBits.MatriarchSegment2;
import com.Harbinger.Spore.Client.Models.MatriarchBits.MatriarchSegment3;
import com.Harbinger.Spore.Spore;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import java.util.ArrayList;
import java.util.List;

@OnlyIn(Dist.CLIENT)
public class CalamityPartsHandeling {
    private static final SiegerModel<?> siegerModel = new SiegerModel<>();
    private static final GazenbrecherModel<?> gazenModel = new GazenbrecherModel<>();
    private static final HindieModel<?> hindieModel = new HindieModel<>();
    private static final HowitzerModel<?> howiModel = new HowitzerModel<>();
    private static final hohlfresserHeadModel<?> worm_headModel = new hohlfresserHeadModel<>();
    private static final HohlfresserSeg1Model<?> worm_seg1Model = new HohlfresserSeg1Model<>();
    private static final HohlfresserSeg2Model<?> worm_seg2Model = new HohlfresserSeg2Model<>();
    private static final HohlfresserSeg3Model<?> worm_seg3Model = new HohlfresserSeg3Model<>();
    private static final hohlfresserTailModel<?> worm_tailModel = new hohlfresserTailModel<>();
    private static final GrakensenkerModel<?> grakensenkerModel = new GrakensenkerModel<>();
    private static final StahlmorderModel<?> stahlmorderModel = new StahlmorderModel<>();
    private static final LeviathanModel<?> leviathanModel = new LeviathanModel<>();
    private static final LeviathanMiddleSegment<?> leviathanSegModel = new LeviathanMiddleSegment<>();
    private static final LeviathanTailModel<?> leviathanTailModel = new LeviathanTailModel<>();
    private static final hohlfresserHeadModelAdapted<?> worm_ada_headModel = new hohlfresserHeadModelAdapted<>();
    private static final adaptedwormsegment1<?> worm_ada_seg1Model = new adaptedwormsegment1<>();
    private static final adaptedwormsegment2<?> worm_ada_seg2Model = new adaptedwormsegment2<>();
    private static final adaptedwormsegment3<?> worm_ada_seg3Model = new adaptedwormsegment3<>();
    private static final adaptedwormtail<?> worm_ada_tailModel = new adaptedwormtail<>();
    private static final FungalDragonBodyModel<?> dragon = new FungalDragonBodyModel<>();
    private static final MatriarchSegment1<?> matriarchSegment1 = new MatriarchSegment1<>();
    private static final MatriarchSegment2<?> matriarchSegment2 = new MatriarchSegment2<>();
    private static final MatriarchSegment3<?> matriarchSegment3 = new MatriarchSegment3<>();
    private static final MatriarchFaceModel<?> face = new MatriarchFaceModel<>();
    private static final ResourceLocation DEFAULT_SIEGER = new ResourceLocation(Spore.MODID,"textures/entity/sieger.png");
    private static final ResourceLocation ADAPTED_SIEGER = new ResourceLocation(Spore.MODID,"textures/entity/war_sieger.png");
    private static final ResourceLocation DEFAULT_GAZEN = new ResourceLocation(Spore.MODID,"textures/entity/gazen.png");
    private static final ResourceLocation ADAPTED_GAZEN = new ResourceLocation(Spore.MODID,"textures/entity/burned_gazen.png");
    private static final ResourceLocation DEFAULT_HINDEN = new ResourceLocation(Spore.MODID,"textures/entity/hindie.png");
    private static final ResourceLocation ADAPTED_HINDEN = new ResourceLocation(Spore.MODID,"textures/entity/hindie_adapted.png");
    private static final ResourceLocation DEFAULT_HOWI = new ResourceLocation(Spore.MODID,"textures/entity/howitzer.png");
    private static final ResourceLocation ADAPTED_HOWI  = new ResourceLocation(Spore.MODID,"textures/entity/nuclear_howitzer.png");
    private static final ResourceLocation HOHLHEAD  = new ResourceLocation(Spore.MODID,"textures/entity/hohl_head.png");
    private static final ResourceLocation HOHL_SEG  = new ResourceLocation(Spore.MODID,"textures/entity/hohl/hohl_seg1.png");
    private static final ResourceLocation HOHL_SHARP_SEG  = new ResourceLocation(Spore.MODID,"textures/entity/hohl/hohl_seg2.png");
    private static final ResourceLocation HOHL_ORGAN_SEG  = new ResourceLocation(Spore.MODID,"textures/entity/hohl/hohl_seg3.png");
    private static final ResourceLocation HOHL_ADAPTED =  new ResourceLocation(Spore.MODID, "textures/entity/hohl/hohl_head_adapted.png");
    private static final ResourceLocation HOHL_SEG1_ADA =  new ResourceLocation(Spore.MODID, "textures/entity/hohl/adaptedwormsegment1.png");
    private static final ResourceLocation HOHL_SEG2_ADA =  new ResourceLocation(Spore.MODID, "textures/entity/hohl/adaptedwormsegment2.png");
    private static final ResourceLocation HOHL_SEG3_ADA =  new ResourceLocation(Spore.MODID, "textures/entity/hohl/adaptedwormsegment3.png");
    private static final ResourceLocation GRAKEN  = new ResourceLocation(Spore.MODID,"textures/entity/graken.png");
    private static final ResourceLocation STAHL  = new ResourceLocation(Spore.MODID,"textures/entity/stalh.png");
    private static final ResourceLocation LEVIATHAN  = new ResourceLocation(Spore.MODID,"textures/entity/leviathan.png");
    private static final ResourceLocation LEVIATHAN_TAIL  = new ResourceLocation(Spore.MODID,"textures/entity/leviathan_tail.png");
    private static final ResourceLocation VERFALL  = new ResourceLocation(Spore.MODID,"textures/entity/dragon/verfalldrache_wings_down.png");
    private static final ResourceLocation MATRIARCH_MIDDLE = new ResourceLocation(Spore.MODID, "textures/entity/matriarch/matriarch_seg_1.png");
    private static final ResourceLocation MATRIARCH_FACE = new ResourceLocation(Spore.MODID, "textures/entity/matriarch/matriarch_face.png");
    public record Part(int id, List<ModelPart> parts,float x, float y,float z,float xRot, float yRot,float zRot, ResourceLocation location,ResourceLocation adapted_location){}

    public static final Part SIEGER_BODY = new Part(0,List.of(siegerModel.mainbody,siegerModel.mainbody2),0,0,0,0,0,0,DEFAULT_SIEGER,ADAPTED_SIEGER);
    public static final Part SIEGER_JAW = new Part(1,List.of(siegerModel.jaw),-1f,-0.5f,0,-30,0,0,DEFAULT_SIEGER,ADAPTED_SIEGER);
    public static final Part SIEGER_RIGHT_LEG = new Part(2,List.of(siegerModel.RightLegJointY),0,-0.5f,2f,0,0,0,DEFAULT_SIEGER,ADAPTED_SIEGER);
    public static final Part SIEGER_LEFT_LEG = new Part(3,List.of(siegerModel.LeftLegJointY),0,-0.5f,-2f,0,0,0,DEFAULT_SIEGER,ADAPTED_SIEGER);
    public static final Part SIEGER_BACK_RIGHT_LEG = new Part(4,List.of(siegerModel.BackRightLeg),4f,0,-1f,0,0,0,DEFAULT_SIEGER,ADAPTED_SIEGER);
    public static final Part SIEGER_BACK_LEFT_LEG = new Part(5,List.of(siegerModel.BackLeftLeg),4f,0,1f,0,0,0,DEFAULT_SIEGER,ADAPTED_SIEGER);
    public static final Part SIEGER_TAIL = new Part(6,List.of(siegerModel.tail),1.5f,-3f,0,-90,90,0,DEFAULT_SIEGER,ADAPTED_SIEGER);

    public static final Part GAZEN_TAIL = new Part(7,List.of(gazenModel.Segment4),2,0,1f,0,30,90,DEFAULT_GAZEN,ADAPTED_GAZEN);
    public static final Part GAZEN_HEAD = new Part(8,List.of(gazenModel.TopJaw,gazenModel.RightJaw,gazenModel.LeftJaw),1f,0.75f,0,-90,0,0,DEFAULT_GAZEN,ADAPTED_GAZEN);
    public static final Part GAZEN_RIGHT_LEG = new Part(9,List.of(gazenModel.RightLeg),0,0.25f,1.25f,0,0,0,DEFAULT_GAZEN,ADAPTED_GAZEN);
    public static final Part GAZEN_LEFT_LEG = new Part(10,List.of(gazenModel.LeftLeg),0,0.75f,-1.25f,0,0,0,DEFAULT_GAZEN,ADAPTED_GAZEN);
    public static final Part LICKER = new Part(11,List.of(gazenModel.Licker1),-1f,0,0,0,0,0,DEFAULT_GAZEN,ADAPTED_GAZEN);

    public static final Part HINDEN_FRONT = new Part(12,List.of(hindieModel.FrontSection),-3.5f,-4f,0,-45,0,0,DEFAULT_HINDEN,ADAPTED_HINDEN);
    public static final Part HINDEN_BACK = new Part(13,List.of(hindieModel.BackSectionSection),3.5f,-4f,0,45,0,0,DEFAULT_HINDEN,ADAPTED_HINDEN);
    public static final Part MAW = new Part(14,List.of(hindieModel.Maw),0,-4,0,180,0,0,DEFAULT_HINDEN,ADAPTED_HINDEN);
    public static final Part RIGHT_CANNON = new Part(15,List.of(hindieModel.RightCannon),0.3f,0,0f,0,0,0,DEFAULT_HINDEN,ADAPTED_HINDEN);
    public static final Part LEFT_CANNON = new Part(16,List.of(hindieModel.LeftCannon),0.3f,0,6f,0,0,0,DEFAULT_HINDEN,ADAPTED_HINDEN);

    public static final Part HOWI_CANNON1 = new Part(17,List.of(howiModel.Cannon3),-0.75f,0.5f,1,0,0,0,DEFAULT_HOWI,ADAPTED_HOWI);
    public static final Part HOWI_CANNON2 = new Part(18,List.of(howiModel.Cannon6),-0.75f,0.5f,1,0,0,0,DEFAULT_HOWI,ADAPTED_HOWI);
    public static final Part HOWI_CANNON3 = new Part(19,List.of(howiModel.Cannon9),-0.75f,0.5f,1,0,0,0,DEFAULT_HOWI,ADAPTED_HOWI);
    public static final Part HOWI_LEFT_LEG = new Part(20,List.of(howiModel.LeftLeg),0,1,1.5f,90,0,90,DEFAULT_HOWI,ADAPTED_HOWI);
    public static final Part HOWI_RIGHT_LEG = new Part(21,List.of(howiModel.RightLeg),0.5f,-0.5f,-2.5f,90,0,90,DEFAULT_HOWI,ADAPTED_HOWI);
    public static final Part HOWI_LEFT_ARM = new Part(22,List.of(howiModel.LeftArm),-3.5f,0,3.5f,0,0,90,DEFAULT_HOWI,ADAPTED_HOWI);
    public static final Part HOWI_RIGHT_ARM = new Part(23,List.of(howiModel.RightArm),3.5f,0,-2f,0,0,90,DEFAULT_HOWI,ADAPTED_HOWI);
    public static final Part HOWI_SACK = new Part(24,List.of(howiModel.Tumor7),0,0,0,0,0,0,DEFAULT_HOWI,ADAPTED_HOWI);

    public static final Part HOHL_JAW = new Part(25,List.of(worm_headModel.TrueHead),-3.5f,0,0,-90,0,0,HOHLHEAD,HOHLHEAD);
    public static final Part HOHL_HEAD = new Part(26,List.of(worm_headModel.Middle),2.25f,0,0,-90,0,0,HOHLHEAD,HOHLHEAD);
    public static final Part HOHL_SEG1 = new Part(27,List.of(worm_seg1Model.hohl_seg),0,0.5f,0,0,0,0,HOHL_SEG,HOHL_SEG);
    public static final Part HOHL_SEG2 = new Part(28,List.of(worm_seg2Model.hohl_seg),0,0.5f,0,0,0,0,HOHL_SHARP_SEG,HOHL_SHARP_SEG);
    public static final Part HOHL_SEG3 = new Part(29,List.of(worm_seg3Model.hohl_seg),0,0.5f,0,0,0,0,HOHL_ORGAN_SEG,HOHL_ORGAN_SEG);
    public static final Part HOHL_TAIL = new Part(30,List.of(worm_tailModel.tail),0,0,0.5f,0,0,0,HOHL_SEG,HOHL_SEG);

    public static final Part GRAKEN_BODY = new Part(31,List.of(grakensenkerModel.body2,grakensenkerModel.FrontSeg2CorpseDetails,grakensenkerModel.CenterCorpseDetails6,grakensenkerModel.CenterCorpseDetails3),3,2f,1.5f,0,0,0,GRAKEN,GRAKEN);
    public static final Part GRAKEN_BACK_MAW = new Part(32,List.of(grakensenkerModel.head),-1.5f,-2.5f,0,0,0,0,GRAKEN,GRAKEN);
    public static final Part GRAKEN_FRONT_MAW = new Part(33,List.of(grakensenkerModel.FrontJaw),-1,0,0,0,0,0,GRAKEN,GRAKEN);
    public static final Part GRAKEN_HINGE = new Part(34,List.of(grakensenkerModel.BackBodyMouthProtection),6,-6,0,0,0,0,GRAKEN,GRAKEN);

    public static final Part STAHL_RIGHT_LEG = new Part(35,List.of(stahlmorderModel.Rightleg),0,-1.5f,-1,0,0,0,STAHL,STAHL);
    public static final Part STAHL_LEFT_LEG = new Part(36,List.of(stahlmorderModel.Leftleg),0,-1.5f,1,0,0,0,STAHL,STAHL);
    public static final Part STAHL_BLADE_ARM = new Part(37,List.of(stahlmorderModel.Evilshoulder),-1.5f,-2.5f,3.5f,30,0,0,STAHL,STAHL);
    public static final Part STAHL_ARM_ARM = new Part(38,List.of(stahlmorderModel.UpperRightarm),0,-1,-2,0,0,0,STAHL,STAHL);
    public static final Part STAHL_ARM_ARM2 = new Part(39,List.of(stahlmorderModel.LowerRightarm),0,1,-2,0,0,0,STAHL,STAHL);
    public static final Part STAHL_MOUTH = new Part(40,List.of(stahlmorderModel.Mouth),-1,0,0,0,0,0,STAHL,STAHL);

    public static final Part LEVIATHAN_BODY = new Part(41,List.of(leviathanModel.Base,leviathanModel.details,leviathanModel.acidSacks,leviathanModel.Tumors,leviathanModel.Tumors2),4,0,0,0,0,0,LEVIATHAN,LEVIATHAN);
    public static final Part LEVIATHAN_SEGMENT = new Part(42,List.of(leviathanSegModel.LeviathanAbdomen),0,0,0,0,0,0,LEVIATHAN_TAIL,LEVIATHAN_TAIL);
    public static final Part LEVI_TAIL = new Part(43,List.of(leviathanTailModel.LeviathanAbdomen),0,2,0,0,0,0,LEVIATHAN_TAIL,LEVIATHAN_TAIL);
    public static final Part LEVI_RIGHT_JAW = new Part(44,List.of(leviathanModel.RightJaw),-1,-2,-1,0,0,90,LEVIATHAN,LEVIATHAN);
    public static final Part LEVI_LEFT_JAW = new Part(45,List.of(leviathanModel.LeftJaw),-1,-2,1,0,0,90,LEVIATHAN,LEVIATHAN);

    public static final Part HOHL_ADA_JAW = new Part(46,List.of(worm_ada_headModel.TrueHead),-3.5f,0,0,-90,0,0,HOHL_ADAPTED,HOHL_ADAPTED);
    public static final Part HOHL_ADA_HEAD = new Part(47,List.of(worm_ada_headModel.Middle),2.25f,0,0,-90,0,0,HOHL_ADAPTED,HOHL_ADAPTED);
    public static final Part HOHL_ADA_SEG1 = new Part(48,List.of(worm_ada_seg1Model.hohl_seg),0,0.5f,0,0,0,0,HOHL_SEG1_ADA,HOHL_SEG1_ADA);
    public static final Part HOHL_ADA_SEG2 = new Part(49,List.of(worm_ada_seg2Model.hohl_seg),0,0.5f,0,0,0,0,HOHL_SEG2_ADA,HOHL_SEG2_ADA);
    public static final Part HOHL_ADA_SEG3 = new Part(50,List.of(worm_ada_seg3Model.hohl_seg),0,0.5f,0,0,0,0,HOHL_SEG3_ADA,HOHL_SEG3_ADA);
    public static final Part HOHL_ADA_TAIL = new Part(51,List.of(worm_ada_tailModel.tail),0,0,0.5f,0,0,0,HOHL_SEG1_ADA,HOHL_SEG1_ADA);

    public static final Part VERFALL_BODY = new Part(52,List.of(dragon.body),-1,-2,0,0,0,0,VERFALL,VERFALL);
    public static final Part VERFALL_RIGHT_WING = new Part(53,List.of(dragon.RightWing),-1,-2,-3.5f,0,0,0,VERFALL,VERFALL);
    public static final Part VERFALL_LEFT_WING = new Part(54,List.of(dragon.LeftWing),-1,-2,3.5f,0,0,0,VERFALL,VERFALL);
    public static final Part VERFALL_RIGHT_LEG = new Part(55,List.of(dragon.RightBackLeg),4.5f,-1,-1.5f,0,0,0,VERFALL,VERFALL);
    public static final Part VERFALL_LEFT_LEG = new Part(56,List.of(dragon.LeftBackLeg),4.5f,-1,1.5f,0,0,0,VERFALL,VERFALL);

    public static final Part MATRIARCH_SEG1 = new Part(57,List.of(matriarchSegment1.body),0,0,0,0,0,0,MATRIARCH_MIDDLE,MATRIARCH_MIDDLE);
    public static final Part MATRIARCH_SEG2 = new Part(58,List.of(matriarchSegment2.body),0,0,0,0,0,0,MATRIARCH_MIDDLE,MATRIARCH_MIDDLE);
    public static final Part MATRIARCH_SEG3 = new Part(59,List.of(matriarchSegment3.body),0,0,0,0,0,0,MATRIARCH_MIDDLE,MATRIARCH_MIDDLE);
    public static final Part MATRIARCH_HEAD = new Part(60,List.of(face.body),0,0,0,0,0,0,MATRIARCH_FACE,MATRIARCH_FACE);
    public static Part getPart(int value){
        return getParts.stream().filter(p -> p.id == value).findFirst().orElse(SIEGER_BODY);
    }

    public static final List<Part> getParts = new ArrayList<>(){{
        add(SIEGER_BODY);
        add(SIEGER_JAW);
        add(SIEGER_RIGHT_LEG);
        add(SIEGER_LEFT_LEG);
        add(SIEGER_BACK_RIGHT_LEG);
        add(SIEGER_BACK_LEFT_LEG);
        add(SIEGER_TAIL);

        add(GAZEN_TAIL);
        add(GAZEN_HEAD);
        add(GAZEN_RIGHT_LEG);
        add(GAZEN_LEFT_LEG);
        add(LICKER);

        add(HINDEN_FRONT);
        add(HINDEN_BACK);
        add(MAW);
        add(RIGHT_CANNON);
        add(LEFT_CANNON);

        add(HOWI_CANNON1);
        add(HOWI_CANNON2);
        add(HOWI_CANNON3);
        add(HOWI_LEFT_LEG);
        add(HOWI_RIGHT_LEG);
        add(HOWI_LEFT_ARM);
        add(HOWI_RIGHT_ARM);
        add(HOWI_SACK);

        add(HOHL_JAW);
        add(HOHL_HEAD);
        add(HOHL_SEG1);
        add(HOHL_SEG2);
        add(HOHL_SEG3);
        add(HOHL_TAIL);

        add(GRAKEN_BODY);
        add(GRAKEN_BACK_MAW);
        add(GRAKEN_FRONT_MAW);
        add(GRAKEN_HINGE);

        add(STAHL_RIGHT_LEG);
        add(STAHL_LEFT_LEG);
        add(STAHL_BLADE_ARM);
        add(STAHL_ARM_ARM);
        add(STAHL_ARM_ARM2);
        add(STAHL_MOUTH);

        add(LEVIATHAN_BODY);
        add(LEVIATHAN_SEGMENT);
        add(LEVI_TAIL);
        add(LEVI_RIGHT_JAW);
        add(LEVI_LEFT_JAW);

        add(HOHL_ADA_JAW);
        add(HOHL_ADA_HEAD);
        add(HOHL_ADA_SEG1);
        add(HOHL_ADA_SEG2);
        add(HOHL_ADA_SEG3);
        add(HOHL_ADA_TAIL);

        add(VERFALL_BODY);
        add(VERFALL_RIGHT_WING);
        add(VERFALL_LEFT_WING);
        add(VERFALL_RIGHT_LEG);
        add(VERFALL_LEFT_LEG);

        add(MATRIARCH_SEG1);
        add(MATRIARCH_SEG2);
        add(MATRIARCH_SEG3);
        add(MATRIARCH_HEAD);
    }};
}
