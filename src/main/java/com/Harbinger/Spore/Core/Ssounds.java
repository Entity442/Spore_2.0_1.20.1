package com.Harbinger.Spore.Core;

import com.Harbinger.Spore.Spore;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.List;

public class Ssounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, Spore.MODID);
    public static void register(IEventBus eventBus) {SOUNDS.register(eventBus);}
    private static List<SoundEvent> defaultPlaylistCache;
    private static List<SoundEvent> postPlaylistCache;
    private static List<SoundEvent> postMatriarchPlaylistCache;

    private static RegistryObject<SoundEvent> soundRegistry(String id){
        return SOUNDS.register(id, () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(Spore.MODID, id)));
    }
    public static final RegistryObject<SoundEvent> CORRUPTED_RECORD = soundRegistry("corrupted_record");

    public static final RegistryObject<SoundEvent> FORGOTTEN_PATIENT = soundRegistry("forgotten_patient");

    public static final RegistryObject<SoundEvent> FORSAKEN_FUTURE = soundRegistry("forsaken_future");

    public static final RegistryObject<SoundEvent> NUKE = soundRegistry("nuke");

    public static final RegistryObject<SoundEvent> AREA_AMBIENT = soundRegistry("spore_area_ambient");

    public static final RegistryObject<SoundEvent> REBIRTH = soundRegistry("rebirth");

    public static final RegistryObject<SoundEvent> INF_DAMAGE = soundRegistry("inf_damage");

    public static final RegistryObject<SoundEvent> INF_GROWL = soundRegistry("inf_growl");

    public static final RegistryObject<SoundEvent> HOWLER_GROWL = soundRegistry("howler_growl");

    public static final RegistryObject<SoundEvent> INF_VILLAGER_DAMAGE = soundRegistry("inf_villager_damage");

    public static final RegistryObject<SoundEvent> INF_VILLAGER_GROWL = soundRegistry("inf_villager_growl");

    public static final RegistryObject<SoundEvent> INF_VILLAGER_DEATH = soundRegistry("inf_villager_death");

    public static final RegistryObject<SoundEvent> INF_EVOKER_DAMAGE = soundRegistry("inf_evoker_damage");

    public static final RegistryObject<SoundEvent> INF_EVOKER_GROWL = soundRegistry("inf_evoker_growl");

    public static final RegistryObject<SoundEvent> INF_EVOKER_DEATH = soundRegistry("inf_evoker_death");

    public static final RegistryObject<SoundEvent> BRAIOMIL_ATTACK = soundRegistry("braiomil_attack");

    public static final RegistryObject<SoundEvent> SIEGER_AMBIENT = soundRegistry("sieger_ambient");

    public static final RegistryObject<SoundEvent> SIEGER_BITE = soundRegistry("sieger_bite");

    public static final RegistryObject<SoundEvent> GAZEN_AMBIENT = soundRegistry("gazen_ambient");

    public static final RegistryObject<SoundEvent> HINDEN_AMBIENT = soundRegistry("hinden_ambient");

    public static final RegistryObject<SoundEvent> BRAUREI_AMBIENT = soundRegistry("braurei_ambient");

    public static final RegistryObject<SoundEvent> HINDEN_NUKE = soundRegistry("hinden_nuke");

    public static final RegistryObject<SoundEvent> SONAR = soundRegistry("sonar");

    public static final RegistryObject<SoundEvent> LANDING = soundRegistry("landing");

    public static final RegistryObject<SoundEvent> HOWITZER_AMBIENT = soundRegistry("howitzer_ambient");

    public static final RegistryObject<SoundEvent> FALLING_BOMB = soundRegistry("falling_bomb");

    public static final RegistryObject<SoundEvent> SIGNAL = soundRegistry("signal");

    public static final RegistryObject<SoundEvent> UMARMER_AMBIENT = soundRegistry("umarmer_ambient");

    public static final RegistryObject<SoundEvent> VIGIL_AMBIENT = soundRegistry("vigil_ambient");

    public static final RegistryObject<SoundEvent> WENDIGO_AMBIENT = soundRegistry("wendigo_ambient");

    public static final RegistryObject<SoundEvent> WENDIGO_SCREECH = soundRegistry("wendigo_screech");

    public static final RegistryObject<SoundEvent> WOMB_AMBIENT = soundRegistry("womb_ambient");

    public static final RegistryObject<SoundEvent> USURPER_AMBIENT = soundRegistry("usurper_ambient");

    public static final RegistryObject<SoundEvent> INQUISITOR_AMBIENT = soundRegistry("inquisitor_ambient");

    public static final RegistryObject<SoundEvent> BROT_AMBIENT = soundRegistry("brot_ambient");

    public static final RegistryObject<SoundEvent> DELUSIONER_AMBIENT = soundRegistry("delusioner_ambient");

    public static final RegistryObject<SoundEvent> DELUSIONER_CASTING = soundRegistry("delusioner_casting");

    public static final RegistryObject<SoundEvent> BIOBLOB = soundRegistry("bioblob");

    public static final RegistryObject<SoundEvent> SPIT = soundRegistry("spit");

    public static final RegistryObject<SoundEvent> MADNESS = soundRegistry("madness");

    public static final RegistryObject<SoundEvent> LIMB_SLASH = soundRegistry("limb_slash");

    public static final RegistryObject<SoundEvent> PROTO_AMBIENT = soundRegistry("proto_ambient");

    public static final RegistryObject<SoundEvent> FUNGAL_BURST = soundRegistry("fungal_burst");

    public static final RegistryObject<SoundEvent> HEART_BEAT = soundRegistry("heart_beat");

    public static final RegistryObject<SoundEvent> PUFF = soundRegistry("puff");

    public static final RegistryObject<SoundEvent> PRINTING = soundRegistry("printing");

    public static final RegistryObject<SoundEvent> GAST_AMBIENT = soundRegistry("gast_ambient");

    public static final RegistryObject<SoundEvent> SAW_SOUND = soundRegistry("saw_sound");

    public static final RegistryObject<SoundEvent> ENGINE = soundRegistry("engine");

    public static final RegistryObject<SoundEvent> SPECTER_AMBIENT = soundRegistry("specter_ambient");

    public static final RegistryObject<SoundEvent> CONSTRUCT_AMBIENT = soundRegistry("construct_ambient");

    public static final RegistryObject<SoundEvent> SCAVENGER_SCREECH = soundRegistry("scavenger_screech");

    public static final RegistryObject<SoundEvent> BROKEN_SCREAMS = soundRegistry("broken_screams");

    public static final RegistryObject<SoundEvent> HYPER_EVOLVE = soundRegistry("hyper_evolve");

    public static final RegistryObject<SoundEvent> OGRE_AMBIENT = soundRegistry("ogre_ambient");

    public static final RegistryObject<SoundEvent> CALAMITY_SPAWN = soundRegistry("calamity_spawn");

    public static final RegistryObject<SoundEvent> CALAMITY_INCOMING = soundRegistry("calamity_incoming");

    public static final RegistryObject<SoundEvent> SURGERY = soundRegistry("surgery");

    public static final RegistryObject<SoundEvent> EVOLVE_HURT = soundRegistry("evolve_hurt");

    public static final RegistryObject<SoundEvent> HEVOKER_AMBIENT = soundRegistry("hevoker_ambient");

    public static final RegistryObject<SoundEvent> HINDICATOR_AMBIENT = soundRegistry("hindicator_ambient");

    public static final RegistryObject<SoundEvent> INFECTED_WEAPON_THROW = soundRegistry("infected_weapon_throw");

    public static final RegistryObject<SoundEvent> INFECTED_WEAPON_HIT_ENTITY = soundRegistry("infected_weapon_hit_entity");

    public static final RegistryObject<SoundEvent> INFECTED_WEAPON_HIT_BLOCK = soundRegistry("infected_weapon_hit_block");

    public static final RegistryObject<SoundEvent> CDU_INSERT = soundRegistry("cdu_insert");

    public static final RegistryObject<SoundEvent> CDU_AMBIENT = soundRegistry("cdu_ambient");

    public static final RegistryObject<SoundEvent> CLEAVER_SPIN = soundRegistry("cleaver_spin");

    public static final RegistryObject<SoundEvent> INFECTED_PICKAXE = soundRegistry("infected_pickaxe");

    public static final RegistryObject<SoundEvent> REAVER_REAVE = soundRegistry("reaver_reave");

    public static final RegistryObject<SoundEvent> SABER_LEAP = soundRegistry("saber_leap");

    public static final RegistryObject<SoundEvent> SCANNER_ITEM = soundRegistry("scanner_item");

    public static final RegistryObject<SoundEvent> SCANNER_EMPTY = soundRegistry("scanner_empty");

    public static final RegistryObject<SoundEvent> SCANNER_MOB = soundRegistry("scanner_mob");

    public static final RegistryObject<SoundEvent> VIGIL_EYE_USE = soundRegistry("vigil_eye_use");

    public static final RegistryObject<SoundEvent> SYRINGE_SUCK = soundRegistry("syringe_suck");

    public static final RegistryObject<SoundEvent> SYRINGE_INJECT = soundRegistry("syringe_inject");

    public static final RegistryObject<SoundEvent> PCI_INJECT = soundRegistry("pci_inject");

    public static final RegistryObject<SoundEvent> REAGENT = soundRegistry("reagent");

    public static final RegistryObject<SoundEvent> INFECTED_GEAR_BREAK = soundRegistry("infected_gear_break");

    public static final RegistryObject<SoundEvent> INFECTED_GEAR_EQUIP = soundRegistry("infected_gear_equip");

    public static final RegistryObject<SoundEvent> SHIELD_BASH = soundRegistry("shield_bash");

    public static final RegistryObject<SoundEvent> TUMOROID_EXPLOSION = soundRegistry("tumoroid_explosion");

    public static final RegistryObject<SoundEvent> INF_VILLAGER_AMBIENT = soundRegistry("villager_ambient");

    public static final RegistryObject<SoundEvent> INF_PILLAGER_AMBIENT = soundRegistry("pillager_ambient");

    public static final RegistryObject<SoundEvent> ADVENTURER_AMBIENT = soundRegistry("adventurer_ambient");

    public static final RegistryObject<SoundEvent> TRADER_AMBIENT = soundRegistry("trader_ambient");

    public static final RegistryObject<SoundEvent> WITCH_AMBIENT = soundRegistry("witch_ambient");

    public static final RegistryObject<SoundEvent> DROWNED_AMBIENT = soundRegistry("drowned_ambient");

    public static final RegistryObject<SoundEvent> HUSK_AMBIENT = soundRegistry("husk_ambient");

    public static final RegistryObject<SoundEvent> VINDICATOR_AMBIENT = soundRegistry("vindicator_ambient");

    public static final RegistryObject<SoundEvent> SCAMPER_AMBIENT = soundRegistry("scamper_ambient");

    public static final RegistryObject<SoundEvent> ORGANOID_DAMAGE = soundRegistry("organoid_damage");

    public static final RegistryObject<SoundEvent> HYPER_DAMAGE = soundRegistry("hyper_damage");

    public static final RegistryObject<SoundEvent> CALAMITY_DAMAGE = soundRegistry("calamity_damage");

    public static final RegistryObject<SoundEvent> INEBRIATER_INJECT = soundRegistry("inebriater_inject");

    public static final RegistryObject<SoundEvent> LACERATOR_AMBIENT = soundRegistry("lacerator_ambient");

    public static final RegistryObject<SoundEvent> SAUGLING_AMBIENT = soundRegistry("saugling_ambient");

    public static final RegistryObject<SoundEvent> PLAGUED_AMBIENT = soundRegistry("plagued_ambient");

    public static final RegistryObject<SoundEvent> SAUGLING_CHEST_AMBIENT = soundRegistry("saugling_chest_ambient");

    public static final RegistryObject<SoundEvent> SAUGLING_JUMPSCARE = soundRegistry("saugling_jumpscare");

    public static final RegistryObject<SoundEvent> SCIENTIST_AMBIENT = soundRegistry("scientist_ambient");

    public static final RegistryObject<SoundEvent> SPORE_BURST = soundRegistry("spore_burst");

    public static final RegistryObject<SoundEvent> WORM_DIGGING = soundRegistry("worm_digging");

    public static final RegistryObject<SoundEvent> HOHL_AMBIENT = soundRegistry("hohl_ambient");

    public static final RegistryObject<SoundEvent> CALAMITY_DEATH = soundRegistry("calamity_death");

    public static final RegistryObject<SoundEvent> SYRINGE_RELOAD = soundRegistry("syringe_reload");

    public static final RegistryObject<SoundEvent> SYRINGE_SPIN = soundRegistry("syringe_spin");

    public static final RegistryObject<SoundEvent> SYRINGE_SHOOT = soundRegistry("syringe_shoot");

    public static final RegistryObject<SoundEvent> SYRINGE_GUN_INJECT = soundRegistry("syringe_gun_inject");

    public static final RegistryObject<SoundEvent> SCIENTIST_FUSE = soundRegistry("scientist_fuse");

    public static final RegistryObject<SoundEvent> CHEMIST_FUSE = soundRegistry("chemist_fuse");

    public static final RegistryObject<SoundEvent> EVOKER_SUCK = soundRegistry("evoker_suck");

    public static final RegistryObject<SoundEvent> HEXEN_SUCK = soundRegistry("hexen_suck");

    public static final RegistryObject<SoundEvent> HEXEN_BLOW = soundRegistry("hexen_blow");

    public static final RegistryObject<SoundEvent> SLASHER_PULL = soundRegistry("slasher_pull");

    public static final RegistryObject<SoundEvent> SLASHER_STAB = soundRegistry("slasher_stab");

    public static final RegistryObject<SoundEvent> SPECTER_CLOAK = soundRegistry("specter_cloak");

    public static final RegistryObject<SoundEvent> SPECTER_UNCLOAK = soundRegistry("specter_uncloak");

    public static final RegistryObject<SoundEvent> VANGUARD_AMBIENT = soundRegistry("vanguard_ambient");

    public static final RegistryObject<SoundEvent> VANGUARD_SLASH = soundRegistry("vanguard_slash");

    public static final RegistryObject<SoundEvent> VANGUARD_SHOOT = soundRegistry("vanguard_shoot");

    public static final RegistryObject<SoundEvent> VANGUARD_FIREWORKS = soundRegistry("vanguard_fireworks");

    public static final RegistryObject<SoundEvent> VANGUARD_GRIEF = soundRegistry("vanguard_grief");

    public static final RegistryObject<SoundEvent> VANGUARD_CALL = soundRegistry("vanguard_call");

    public static final RegistryObject<SoundEvent> VANGUARD_RAID = soundRegistry("vanguard_raid");

    public static final RegistryObject<SoundEvent> KRAKEN_GROWL = soundRegistry("kraken_growl");

    public static final RegistryObject<SoundEvent> BAIRN = soundRegistry("bairn");

    public static final RegistryObject<SoundEvent> STAHL_AMBIENT = soundRegistry("stahl_ambient");

    public static final RegistryObject<SoundEvent> STAHL_KICK = soundRegistry("stahl_kick");

    public static final RegistryObject<SoundEvent> STAHL_SLAP = soundRegistry("stahl_slap");

    public static final RegistryObject<SoundEvent> STAHL_SLASH = soundRegistry("stahl_slash");

    public static final RegistryObject<SoundEvent> PHAYRES_SCREECH = soundRegistry("phayres_screech");

    public static final RegistryObject<SoundEvent> TUMOR_SPAWN = soundRegistry("tumor_spawn");

    public static final RegistryObject<SoundEvent> OMNI_AMBIENT = soundRegistry("omni_ambient");

    public static final RegistryObject<SoundEvent> GROBER_AMBIENT = soundRegistry("grober_ambient");

    public static final RegistryObject<SoundEvent> TUMOR_AMBIENT = soundRegistry("tumor_ambient");

    public static final RegistryObject<SoundEvent> FUNGAL_BOOM = soundRegistry("fungal_boom");

    public static final RegistryObject<SoundEvent> ELECTRIC = soundRegistry("electric");

    public static final RegistryObject<SoundEvent> GROBER_SLAP = soundRegistry("grober_slap");

    public static final RegistryObject<SoundEvent> GROBER_SMASH = soundRegistry("grober_smash");

    public static final RegistryObject<SoundEvent> GROBER_KICK = soundRegistry("grober_kick");

    public static final RegistryObject<SoundEvent> GROBER_CHARGE = soundRegistry("grober_charge");

    public static final RegistryObject<SoundEvent> GROBER_CHOKE = soundRegistry("grober_choke");

    public static final RegistryObject<SoundEvent> ELECTRIC_SPARK = soundRegistry("electric_spark");

    public static final RegistryObject<SoundEvent> ELECTRIC_DISCHARGE = soundRegistry("electric_discharge");

    public static final RegistryObject<SoundEvent> LEVIATHAN_AMBIENT = soundRegistry("leviathan_ambient");

    public static final RegistryObject<SoundEvent> REAPER_AMBIENT = soundRegistry("reaper_ambient");

    public static final RegistryObject<SoundEvent> REAPER_ATTACK = soundRegistry("reaper_attack");

    public static final RegistryObject<SoundEvent> REAPER_SPIT = soundRegistry("reaper_spit");

    public static final RegistryObject<SoundEvent> REAPER_HARVEST = soundRegistry("reaper_harvest");

    public static final RegistryObject<SoundEvent> REAPER_COMPOST = soundRegistry("reaper_compost");

    public static final RegistryObject<SoundEvent> BIOGUN_NO_AMMO = soundRegistry("biogun_out_of_ammo");

    public static final RegistryObject<SoundEvent> MISTMAKER_BITE = soundRegistry("mistmaker_bite");

    public static final RegistryObject<SoundEvent> MISTMAKER_BULLET_BLOCK = soundRegistry("mistmaker_bullet_block");

    public static final RegistryObject<SoundEvent> MISTMAKER_BULLET_ENTITY = soundRegistry("mistmaker_bullet_entity");

    public static final RegistryObject<SoundEvent> MISTMAKER_DEPLOY = soundRegistry("mistmaker_deploy");

    public static final RegistryObject<SoundEvent> MISTMAKER_RETRACT = soundRegistry("mistmaker_retract");

    public static final RegistryObject<SoundEvent> MISTMAKER_SHOT = soundRegistry("mistmaker_shot");

    public static final RegistryObject<SoundEvent> BILE_BLASTER_SHOT = soundRegistry("bile_blaster_shot");

    public static final RegistryObject<SoundEvent> BILE_BLASTER_BULLET_BLOCK = soundRegistry("bile_blaster_bullet_block");

    public static final RegistryObject<SoundEvent> BILE_BLASTER_BULLET_ENTITY = soundRegistry("bile_blaster_bullet_entity");

    public static final RegistryObject<SoundEvent> ASSASSIN_SHOT = soundRegistry("assassin_shot");

    public static final RegistryObject<SoundEvent> ASSASSIN_BULLET_BLOCK = soundRegistry("assassin_bullet_block");

    public static final RegistryObject<SoundEvent> ASSASSIN_BULLET_ENTITY = soundRegistry("assassin_bullet_entity");

    public static final RegistryObject<SoundEvent> BIOGUN_RELOAD = soundRegistry("biogun_reload");

    public static final RegistryObject<SoundEvent> BIOGUN_HIT_PLAYER = soundRegistry("biogun_hit_player");

    public static final RegistryObject<SoundEvent> GORGON_SPEW = soundRegistry("gorgon_spew");

    public static final RegistryObject<SoundEvent> VERFALL_AMBIENT = soundRegistry("verfall_ambient");

    public static final RegistryObject<SoundEvent> VERFALL_TAR_HEAD_AMBIENT = soundRegistry("verfall_tar_head_ambient");

    public static final RegistryObject<SoundEvent> VERFALL_SONIC_HEAD_AMBIENT = soundRegistry("verfall_sonic_head_ambient");

    public static final RegistryObject<SoundEvent> VERFALL_FLAP = soundRegistry("verfall_flap");

    public static final RegistryObject<SoundEvent> VERFALL_ELECTRICITY_ATTACK = soundRegistry("verfall_electricity_attack");

    public static final RegistryObject<SoundEvent> VERFALL_TAR_ATTACK = soundRegistry("verfall_tar_attack");

    public static final RegistryObject<SoundEvent> VERFALL_SPECIAL_ATTACK = soundRegistry("verfall_special_attack");

    public static final RegistryObject<SoundEvent> VERFALL_NECK_REGROW = soundRegistry("verfall_neck_regrow");

    public static final RegistryObject<SoundEvent> VERFALL_HEAD_REGROW = soundRegistry("verfall_head_regrow");

    public static final RegistryObject<SoundEvent> VERFALL_ATTACK = soundRegistry("verfall_attack");

    public static final RegistryObject<SoundEvent> FIRE_EXPLOSION = soundRegistry("fire_explosion");

    public static final RegistryObject<SoundEvent> SPITTER_SPIT = soundRegistry("spitter_spit");

    public static final RegistryObject<SoundEvent> SPITTER_VOMIT = soundRegistry("spitter_vomit");

    public static final RegistryObject<SoundEvent> HOLLEN_AMBIENT = soundRegistry("hollen_ambient");

    public static final RegistryObject<SoundEvent> HOLLEN_SPIT = soundRegistry("hollen_spit");

    public static final RegistryObject<SoundEvent> HOLLEN_STAB = soundRegistry("hollen_stab");

    public static final RegistryObject<SoundEvent> TERRORISER_SHOT = soundRegistry("terroriser_shot");

    public static final RegistryObject<SoundEvent> TERRORISER_PROJECTILE = soundRegistry("terroriser_projectile");

    public static final RegistryObject<SoundEvent> CHARGER_AMBIENT = soundRegistry("charger_ambient");

    public static final RegistryObject<SoundEvent> CHARGER_EARS = soundRegistry("charger_ears");

    public static final RegistryObject<SoundEvent> CHARGER_ECO = soundRegistry("charger_eco");

    public static final RegistryObject<SoundEvent> UBER_AMBIENT = soundRegistry("uber_ambient");

    public static final RegistryObject<SoundEvent> MATRIARCH_AMBIENT = soundRegistry("matriarch_ambient");

    public static final RegistryObject<SoundEvent> MATRIARCH_OPENING = soundRegistry("matriarch_opening");

    public static final RegistryObject<SoundEvent> MATRIARCH_GRAB = soundRegistry("matriarch_grab");

    public static final RegistryObject<SoundEvent> MATRIARCH_ROAR = soundRegistry("matriarch_roar");

    public static final RegistryObject<SoundEvent> MATRIARCH_RETRACT = soundRegistry("matriarch_retract");

    public static final RegistryObject<SoundEvent> MATRIARCH_TELEGRAPH_RANGED = soundRegistry("matriarch_telegraph_ranged");

    public static final RegistryObject<SoundEvent> MATRIARCH_TELEGRAPH_MELEE = soundRegistry("matriarch_telegraph_melee");

    public static final RegistryObject<SoundEvent> MATRIARCH_SWIPE = soundRegistry("matriarch_swipe");

    public static final RegistryObject<SoundEvent> MATRIARCH_IMPACT = soundRegistry("matriarch_impact");

    public static final RegistryObject<SoundEvent> MATRIARCH_COOLING_TENTACLES = soundRegistry("matriarch_cooling_tentacles");

    public static final RegistryObject<SoundEvent> MATRIARCH_DEATH_START = soundRegistry("matriarch_death_start");

    public static final RegistryObject<SoundEvent> MATRIARCH_DEATH_FINAL = soundRegistry("matriarch_death_final");

    public static final RegistryObject<SoundEvent> CRADLE_AMBIENT = soundRegistry("cradle_ambient");

    public static final RegistryObject<SoundEvent> PTERA_AMBIENT = soundRegistry("ptera_ambient");

    public static final RegistryObject<SoundEvent> PTERA_SHOT = soundRegistry("ptera_shot");

    public static final RegistryObject<SoundEvent> BERSERKER_AMBIENT = soundRegistry("berserker_ambient");

    public static final RegistryObject<SoundEvent> BERSERKER_HIT = soundRegistry("berserker_hit");

    public static final RegistryObject<SoundEvent> BERSERKER_ECHOLOCATION = soundRegistry("berserker_echolocation");

    public static final RegistryObject<SoundEvent> BERSERKER_EARS = soundRegistry("berserker_ears");

    public static final RegistryObject<SoundEvent> WORKER_AMBIENT = soundRegistry("worker_ambient");

    public static final RegistryObject<SoundEvent> FUNGOID_HURT = soundRegistry("fungoid_hurt");

    public static final RegistryObject<SoundEvent> TGP_ACTIVE = soundRegistry("tgp_active");

    public static final RegistryObject<SoundEvent> BANE_OF_SETTLEMENT = soundRegistry("bane_of_settlement");
    public static final RegistryObject<SoundEvent> BICENTENNIAL = soundRegistry("bicentennial");
    public static final RegistryObject<SoundEvent> BROKEN_REFLECTION = soundRegistry("broken_reflection");
    public static final RegistryObject<SoundEvent> CYCLE_OF_EVOLUTION = soundRegistry("cycle_of_evolution");
    public static final RegistryObject<SoundEvent> DECAY = soundRegistry("decay");
    public static final RegistryObject<SoundEvent> DESOLATION = soundRegistry("desolation");
    public static final RegistryObject<SoundEvent> ENDLESS_FEAST = soundRegistry("endless_feast");
    public static final RegistryObject<SoundEvent> FALL_OF_MAN = soundRegistry("fall_of_man");
    public static final RegistryObject<SoundEvent> INSOLENCE = soundRegistry("insolence");
    public static final RegistryObject<SoundEvent> INSOLENCE_INTRO = soundRegistry("insolence_intro");
    public static final RegistryObject<SoundEvent> MANMADE_HORRORS = soundRegistry("manmade_horrors");
    public static final RegistryObject<SoundEvent> MENTAL_MUTILATION = soundRegistry("mental_mutilation");
    public static final RegistryObject<SoundEvent> MYCONAUT = soundRegistry("myconaut");
    public static final RegistryObject<SoundEvent> MYCONOCLAST = soundRegistry("myconoclast");
    public static final RegistryObject<SoundEvent> MYCOPHOBIA = soundRegistry("mycophobia");
    public static final RegistryObject<SoundEvent> NATURAL_OCCURANCE = soundRegistry("natural_occurance");
    public static final RegistryObject<SoundEvent> NEUROGENESIS = soundRegistry("neurogenesis");
    public static final RegistryObject<SoundEvent> NOURISHMENT = soundRegistry("nourishment");
    public static final RegistryObject<SoundEvent> ONCE_HERE = soundRegistry("once_here");
    public static final RegistryObject<SoundEvent> PROJECT_REGENESIS = soundRegistry("project_regenesis");
    public static final RegistryObject<SoundEvent> PROTOTYPE = soundRegistry("prototype");
    public static final RegistryObject<SoundEvent> RECLAIMATION = soundRegistry("reclaimation");
    public static final RegistryObject<SoundEvent> REPURPOSED = soundRegistry("repurposed");
    public static final RegistryObject<SoundEvent> RESTLESS_REACH = soundRegistry("restless_reach");
    public static final RegistryObject<SoundEvent> ROADS_ONCE_TRAVELLED = soundRegistry("roads_once_travelled");
    public static final RegistryObject<SoundEvent> ROT = soundRegistry("rot");
    public static final RegistryObject<SoundEvent> SLEEPLESS_DREAMING = soundRegistry("sleepless_dreaming");
    public static final RegistryObject<SoundEvent> SOMETHING_ONCE_GREAT = soundRegistry("something_once_great");
    public static final RegistryObject<SoundEvent> SPORE_BURST_SONG = soundRegistry("spore_burst_song");
    public static final RegistryObject<SoundEvent> START_ANEW = soundRegistry("start_anew");
    public static final RegistryObject<SoundEvent> SYNAPTIC_RELAPSE = soundRegistry("synaptic_relapse");
    public static final RegistryObject<SoundEvent> THE_SOIL_TALKS = soundRegistry("the_soil_talks");
    public static final RegistryObject<SoundEvent> THEY_AWAKEN = soundRegistry("they_awaken");
    public static final RegistryObject<SoundEvent> THEY_GROW_BELOW = soundRegistry("they_grow_below");
    public static final RegistryObject<SoundEvent> THEY_LISTEN = soundRegistry("they_listen");
    public static final RegistryObject<SoundEvent> VIRULENT_VIGIL = soundRegistry("virulent_vigil");
    public static final RegistryObject<SoundEvent> WHISPERS = soundRegistry("whispers");
    public static final RegistryObject<SoundEvent> WHAT_WE_BECOME = soundRegistry("what_we_become");
    public static final RegistryObject<SoundEvent> BIOINTEGRATION = soundRegistry("biointegration");
    public static final RegistryObject<SoundEvent> CALCIFIED = soundRegistry("calcified");
    public static final RegistryObject<SoundEvent> MEMORY = soundRegistry("memory");
    public static final RegistryObject<SoundEvent> MYCOTHERAPY = soundRegistry("mycotherapy");
    public static final RegistryObject<SoundEvent> PERSEVERE = soundRegistry("persevere");
    public static final RegistryObject<SoundEvent> THOSE_REMAINING = soundRegistry("those_remaining");
    public static final RegistryObject<SoundEvent> ABSOLUTION = soundRegistry("absolution");
    public static final RegistryObject<SoundEvent> BLACK_MOLD = soundRegistry("black_mold");
    public static final RegistryObject<SoundEvent> BREATHING_HYPHAE = soundRegistry("breathing_hyphae");
    public static final RegistryObject<SoundEvent> DEINDIVIDUATION = soundRegistry("deindividuation");
    public static final RegistryObject<SoundEvent> DOMINION = soundRegistry("dominion");
    public static final RegistryObject<SoundEvent> FINALITY = soundRegistry("finality");
    public static final RegistryObject<SoundEvent> HEAR_HER_CALL = soundRegistry("hear_her_call");
    public static final RegistryObject<SoundEvent> MALFORMATION = soundRegistry("malformation");
    public static final RegistryObject<SoundEvent> MYCOPOTHEOSIS = soundRegistry("mycophotheosis");
    public static final RegistryObject<SoundEvent> OMNIPRESENT = soundRegistry("omnipresent");
    public static final RegistryObject<SoundEvent> REASSES = soundRegistry("reasses");
    public static final RegistryObject<SoundEvent> SUSTAINABILITY = soundRegistry("sustainability");
    public static final RegistryObject<SoundEvent> SYMBIOSIS = soundRegistry("symbiosis");
    public static final RegistryObject<SoundEvent> MAKING_CLAIM = soundRegistry("making_claim");
    public static final RegistryObject<SoundEvent> REPENT = soundRegistry("repent");
    public static final RegistryObject<SoundEvent> TMR_INTRO = soundRegistry("tmr_intro");
    public static final RegistryObject<SoundEvent> TMR_PHASE_1 = soundRegistry("tmr_phase_1");
    public static final RegistryObject<SoundEvent> TMR_PHASE_2 = soundRegistry("tmr_phase_2");
    public static final RegistryObject<SoundEvent> TMR_PHASE_3 = soundRegistry("tmr_phase_3");
    public static final RegistryObject<SoundEvent> TMR_PART_1_LOOP = soundRegistry("tmr_part_1_loop");
    public static final RegistryObject<SoundEvent> TMR_PART_2_LOOP = soundRegistry("tmr_part_2_loop");
    public static final RegistryObject<SoundEvent> TMR_PART_3_LOOP = soundRegistry("tmr_part_3_loop");
    public static final RegistryObject<SoundEvent> TMR_END_LEAD = soundRegistry("tmr_end_lead");
    public static final RegistryObject<SoundEvent> TMR_FINAL_STAND = soundRegistry("tmr_final_stand");
    public static final RegistryObject<SoundEvent> TMR_DEATH = soundRegistry("tmr_death");
    public static final RegistryObject<SoundEvent> ONCE_HERE_REPRISED = soundRegistry("once_here_reprised");
    public static final RegistryObject<SoundEvent> EMINENCE_INTRO = soundRegistry("eminence_intro");
    public static final RegistryObject<SoundEvent> EMINENCE_LOOP = soundRegistry("eminence_loop");

    private Ssounds() {
    }

    public static List<SoundEvent> getDefaultPlaylist() {
        if (defaultPlaylistCache == null) {
            defaultPlaylistCache = List.of(
                    BICENTENNIAL.get(),
                    CYCLE_OF_EVOLUTION.get(),
                    DESOLATION.get(),
                    FALL_OF_MAN.get(),
                    MANMADE_HORRORS.get(),
                    MYCONOCLAST.get(),
                    NOURISHMENT.get(),
                    PROJECT_REGENESIS.get(),
                    RECLAIMATION.get(),
                    RESTLESS_REACH.get(),
                    ROADS_ONCE_TRAVELLED.get(),
                    SLEEPLESS_DREAMING.get(),
                    START_ANEW.get(),
                    THE_SOIL_TALKS.get(),
                    THEY_AWAKEN.get(),
                    THEY_GROW_BELOW.get(),
                    PERSEVERE.get(),
                    THOSE_REMAINING.get()

            );
        }
        return defaultPlaylistCache;
    }

    public static List<SoundEvent> getPostPlaylist() {
        if (postPlaylistCache == null) {
            postPlaylistCache = List.of(
                    Ssounds.BROKEN_REFLECTION.get(),
                    Ssounds.DECAY.get(),
                    Ssounds.ENDLESS_FEAST.get(),
                    Ssounds.MYCONAUT.get(),
                    Ssounds.NATURAL_OCCURANCE.get(),
                    Ssounds.NEUROGENESIS.get(),
                    Ssounds.PROTOTYPE.get(),
                    Ssounds.REPURPOSED.get(),
                    Ssounds.ROT.get(),
                    Ssounds.SPORE_BURST_SONG.get(),
                    Ssounds.SYNAPTIC_RELAPSE.get(),
                    Ssounds.THEY_LISTEN.get(),
                    Ssounds.WHAT_WE_BECOME.get(),
                    Ssounds.WHISPERS.get(),
                    Ssounds.BIOINTEGRATION.get(),
                    Ssounds.CALCIFIED.get(),
                    Ssounds.MEMORY.get(),
                    Ssounds.MYCOTHERAPY.get(),
                    Ssounds.MENTAL_MUTILATION.get()
            );
        }
        return postPlaylistCache;
    }

    public static List<SoundEvent> getMatriarchPostPlaylist() {
        if (postMatriarchPlaylistCache == null) {
            postMatriarchPlaylistCache = List.of(
                    Ssounds.ABSOLUTION.get(),
                    Ssounds.BLACK_MOLD.get(),
                    Ssounds.BREATHING_HYPHAE.get(),
                    Ssounds.DEINDIVIDUATION.get(),
                    Ssounds.DOMINION.get(),
                    Ssounds.FINALITY.get(),
                    Ssounds.HEAR_HER_CALL.get(),
                    Ssounds.MALFORMATION.get(),
                    Ssounds.MYCOPOTHEOSIS.get(),
                    Ssounds.OMNIPRESENT.get(),
                    Ssounds.REASSES.get(),
                    Ssounds.SUSTAINABILITY.get(),
                    Ssounds.SYMBIOSIS.get()
            );
        }
        return postMatriarchPlaylistCache;
    }
}
