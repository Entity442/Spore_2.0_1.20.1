package com.Harbinger.Spore.Core;

import com.electronwill.nightconfig.core.file.CommentedFileConfig;
import com.electronwill.nightconfig.core.io.WritingMode;
import com.google.common.collect.Lists;
import net.minecraftforge.common.ForgeConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

import java.io.File;
import java.util.List;

public class MatriarchConfig {
    public static final Server SERVER;
    public static final ForgeConfigSpec SERVER_SPEC;

    public static class Server {


        public final ForgeConfigSpec.ConfigValue<List<? extends String>> basic;
        public final ForgeConfigSpec.ConfigValue<List<? extends String>> advanced;
        public final ForgeConfigSpec.ConfigValue<List<? extends String>> extreme;
        public final ForgeConfigSpec.ConfigValue<List<? extends String>> abnormal;
        public final ForgeConfigSpec.ConfigValue<List<? extends String>> flying;
        public final ForgeConfigSpec.ConfigValue<List<? extends String>> organoids;
        public final ForgeConfigSpec.ConfigValue<List<? extends String>> support_buffs;
        public final ForgeConfigSpec.ConfigValue<List<? extends String>> support_debuffs;
        public final ForgeConfigSpec.ConfigValue<List<? extends String>> fire_users;
        public final ForgeConfigSpec.ConfigValue<List<? extends String>> ranged_users;
        public final ForgeConfigSpec.ConfigValue<List<? extends String>> water_users;
        public final ForgeConfigSpec.ConfigValue<List<? extends String>> unusual_users;
        public final ForgeConfigSpec.ConfigValue<Integer> evo_chance_wd;
        public final ForgeConfigSpec.ConfigValue<Boolean> enchantChance_wd;
        public final ForgeConfigSpec.ConfigValue<Boolean> evolveCalamities_wd;
        public final ForgeConfigSpec.ConfigValue<Double> matriarch_armor;
        public final ForgeConfigSpec.ConfigValue<Double> matriarch_hp;
        public final ForgeConfigSpec.ConfigValue<Double> matriarch_melee_damage;
        public final ForgeConfigSpec.ConfigValue<Double> matriarch_damage_cap;
        public final ForgeConfigSpec.ConfigValue<Boolean> matriarch_casing;
        public final ForgeConfigSpec.ConfigValue<Boolean> matriarch_mental;
        public final ForgeConfigSpec.ConfigValue<List<? extends String>> matriarch_drops;
        public final ForgeConfigSpec.ConfigValue<Boolean> matriarch_battle_music;
        public final ForgeConfigSpec.ConfigValue<Boolean> matriarch_vehicles;
        public final ForgeConfigSpec.ConfigValue<Double> hyperAreChance;
        public final ForgeConfigSpec.ConfigValue<Double> CalamityAreChance;
        public final ForgeConfigSpec.ConfigValue<Double> ProtoAreChance;
        public final ForgeConfigSpec.ConfigValue<Double> SpecialsAreChance;
        public final ForgeConfigSpec.ConfigValue<Integer> protoGrow;
        public final ForgeConfigSpec.ConfigValue<Double> sinkerHp;
        public final ForgeConfigSpec.ConfigValue<Double> sinkerArmor;
        public final ForgeConfigSpec.ConfigValue<Double> sinkerDamage;
        public final ForgeConfigSpec.ConfigValue<Integer> sinkerExplosion;
        public final ForgeConfigSpec.ConfigValue<Double> blobHp;
        public final ForgeConfigSpec.ConfigValue<Double> blobArmor;
        public final ForgeConfigSpec.ConfigValue<Double> cradle_armor;
        public final ForgeConfigSpec.ConfigValue<Double> cradle_hp;
        public final ForgeConfigSpec.ConfigValue<Integer> cradleDefBiomass;
        public final ForgeConfigSpec.ConfigValue<Integer> cradleEvoBiomass;
        public final ForgeConfigSpec.ConfigValue<Integer> cradleHyperBiomass;
        public final ForgeConfigSpec.ConfigValue<Integer> cradleBiomassCost;
        public final ForgeConfigSpec.ConfigValue<Double> worker_armor;
        public final ForgeConfigSpec.ConfigValue<Double> worker_hardening_reduction;
        public final ForgeConfigSpec.ConfigValue<Double> worker_hp_small;
        public final ForgeConfigSpec.ConfigValue<Double> worker_hp_medium;
        public final ForgeConfigSpec.ConfigValue<Double> worker_hp_big;
        public final ForgeConfigSpec.ConfigValue<Double> worker_damage_small;
        public final ForgeConfigSpec.ConfigValue<Double> worker_damage_medium;
        public final ForgeConfigSpec.ConfigValue<Double> worker_damage_big;
        public Server(ForgeConfigSpec.Builder builder) {
            builder.push("The Lists for Mobs and their variants that the Matriarch will use").comment("mob:id|variant|biomass_cost");
            this.basic = builder.defineList("Basic units",
                    Lists.newArrayList("spore:inf_human|-1|1","spore:inf_husk|-1|2","spore:inf_player|-1|3",
                            "spore:inf_villager|-1|1", "spore:inf_diseased_villager|-1|2","spore:inf_wanderer|-1|3","spore:inf_witch|-1|3"
                            ,"spore:inf_pillager|0|2","spore:inf_pillager|1|2","spore:inf_hazmat|0|1","spore:inf_hazmat|1|2","spore:inf_hazmat|2|1"
                            ,"spore:bairn|-1|1","spore:inf_drowned|-1|1"), o -> o instanceof String);
            this.advanced = builder.defineList("Advanced units",
                    Lists.newArrayList("spore:knight|-1|3","spore:inf_vindicator|-1|6","spore:inf_evoker|-1|7","spore:leaper|-1|4",
                            "spore:stalker|-1|4","spore:protector|0|3","spore:protector|1|4","spore:protector|2|3","spore:protector|3|4"
                            ,"spore:protector|4|4","spore:inebriater|-1|5","spore:saugling|-1|2","spore:griefer|0|3","spore:griefer|1|4"
                            ,"spore:griefer|2|3","spore:griefer|3|3","spore:griefer|4|4","spore:braiomil|-1|3","spore:charger|-1|4"
                            ,"spore:slasher|0|3","spore:slasher|1|5","spore:slasher|2|4","spore:slasher|3|4","spore:slasher|4|5"
                            ,"spore:spitter|0|3","spore:spitter|1|3","spore:spitter|2|4","spore:spitter|3|5","spore:spitter|4|5"
                            ,"spore:thorn|0|4","spore:thorn|1|6","spore:thorn|2|5","spore:thorn|3|4","spore:thorn|4|4","spore:mephitic|-1|4"
                            ,"spore:jagd|-1|3","spore:scavenger|-1|4","spore:bloater|-1|4","spore:nuclea|-1|6","spore:scamper|-1|5"
                            ,"spore:plagued|-1|7","spore:lacerator|-1|7","spore:biobloob|-1|8","spore:gorgon|-1|5","spore:volatile|-1|8"
                            ,"spore:howler|0|6","spore:howler|1|7","spore:howler|2|7","spore:howler|3|5","spore:howler|4|6","spore:brute|-1|4"
                            ,"spore:busser|0|7","spore:busser|1|8","spore:busser|2|6","spore:busser|3|7","spore:busser|4|7","spore:chemist|0|6"
                            ,"spore:chemist|1|7","spore:chemist|2|7","spore:chemist|3|8","spore:chemist|4|7","spore:conductor|0|7","spore:conductor|1|7"
                            ,"spore:conductor|2|7","spore:conductor|3|7","spore:conductor|4|7"
                            ,"spore:gargoyle|0|5","spore:gargoyle|1|6","spore:gargoyle|2|7","spore:gargoyle|3|6","spore:gargoyle|4|7"
                            ,"spore:naiad|0|3","spore:naiad|1|4","spore:naiad|2|4","spore:naiad|3|4","spore:naiad|4|4","spore:mephitic|-1|8","spore:gorgon|-1|7"), o -> o instanceof String);
            this.extreme = builder.defineList("Extreme units",
                    Lists.newArrayList("spore:wendigo|-1|8","spore:inquisitor|-1|12","spore:hollen|-1|6","spore:grober|-1|12"
                            ,"spore:berserker|-1|16","spore:hevoker|-1|20","spore:brot|-1|8","spore:ogre|-1|10","spore:hvindicator|-1|14","spore:ptero|-1|12","spore:uber|-1|10"), o -> o instanceof String);
            this.abnormal = builder.defineList("Abnormal units",
                    Lists.newArrayList("spore:inf_contruct|-1|8","spore:vanguard|-1|12","spore:specter|-1|10","spore:reaper|-1|8"
                            ,"spore:gastgaber|-1|6"), o -> o instanceof String);
            this.flying = builder.defineList("Airborne units",
                    Lists.newArrayList("spore:scavenger|-1|4","spore:ptero|-1|12","spore:busser|0|7","spore:busser|1|8","spore:busser|2|6","spore:busser|3|7","spore:busser|4|7"
                            ,"spore:gargoyle|0|5","spore:gargoyle|1|6","spore:gargoyle|2|7","spore:gargoyle|3|6","spore:gargoyle|4|7"), o -> o instanceof String);
            this.organoids = builder.defineList("Organoid units",
                    Lists.newArrayList("spore:delusioner|0|5","spore:delusioner|1|8"
                            ,"spore:umarmed|0|1","spore:umarmed|1|2","spore:umarmed|2|2","spore:umarmed|3|2","spore:usurper|0|4","spore:usurper|1|4","spore:usurper|2|4"
                            ,"spore:braurei|0|4","spore:braurei|1|4"), o -> o instanceof String);
            this.support_buffs = builder.defineList("Support units",
                    Lists.newArrayList("spore:braurei|0|4","spore:inf_witch|-1|3","spore:inebriater|-1|5" ,"spore:howler|0|6","spore:naiad|2|4","spore:uber|-1|10"), o -> o instanceof String);
            this.support_debuffs = builder.defineList("Debuffs units",
                    Lists.newArrayList("spore:braurei|1|4","spore:inf_diseased_villager|-1|2","spore:griefer|1|4","spore:griefer|2|3","spore:griefer|3|3"
                            ,"spore:braiomil|-1|3","spore:biobloob|-1|8","spore:gargoyle|1|6","spore:gargoyle|4|7","spore:volatile|-1|8"
                            ,"spore:thorn|1|6","spore:brot|-1|8","spore:reaper|-1|8","spore:plagued|-1|7","spore:mephitic|-1|4","spore:howler|0|6","spore:howler|1|7"
                            ,"spore:howler|2|7","spore:howler|3|5","spore:howler|4|6","spore:busser|3|7","spore:gastgaber|-1|6","spore:conductor|2|7","spore:mephitic|-1|8"
                            ,"spore:mephitic|-1|8","spore:gorgon|-1|7"), o -> o instanceof String);
            this.fire_users = builder.defineList("Fire Using units",
                    Lists.newArrayList("spore:griefer|1|4","spore:chemist|0|6","spore:chemist|1|7","spore:chemist|2|7","spore:chemist|3|8","spore:chemist|4|7"
                            ,"spore:conductor|0|7","spore:conductor|1|7","spore:conductor|2|7","spore:umarmed|1|2","spore:usurper|0|4","spore:usurper|1|4"), o -> o instanceof String);
            this.water_users = builder.defineList("Water units",
                    Lists.newArrayList("spore:inf_drowned|-1|1","spore:bloater|-1|4","spore:naiad|0|3","spore:naiad|1|4","spore:naiad|2|4","spore:naiad|3|4","spore:naiad|4|4"), o -> o instanceof String);
            this.ranged_users = builder.defineList("Ranged Attack Using units",
                    Lists.newArrayList("spore:inf_pillager|0|2","spore:inf_pillager|1|2","spore:chemist|1|7","spore:chemist|2|7","spore:chemist|3|8","spore:chemist|4|7"
                            ,"spore:conductor|-1|7","spore:usurper|0|4","spore:usurper|1|4","spore:usurper|2|4","spore:spitter|0|3","spore:spitter|1|3",
                            "spore:spitter|2|4","spore:spitter|3|5","spore:spitter|4|5","spore:busser|3|7","spore:vanguard|-1|12","spore:conductor|3|7","spore:conductor|4|7"), o -> o instanceof String);
            this.unusual_users = builder.defineList("Unusual abilities units",
                    Lists.newArrayList("spore:lacerator|-1|7","spore:slasher|4|5","spore:biobloob|-1|8","spore:protector|0|3","spore:protector|1|4"
                            ,"spore:protector|2|3","spore:protector|3|4","spore:protector|4|4","spore:howler|2|7"), o -> o instanceof String);

            builder.pop();
            builder.push("Attributes");
            this.matriarch_armor = builder.comment("Default 10").defineInRange("The Armor Value of the Matriarch", 10, 1, Double.MAX_VALUE);
            this.matriarch_melee_damage = builder.comment("Default 15").defineInRange("The Default Damage Value of the Matriarch's tentacles with no modifiers", 15, 1, Double.MAX_VALUE);
            this.matriarch_hp = builder.comment("Default 750").defineInRange("The Health Value of the Matriarch", 750, 1, Double.MAX_VALUE);
            this.matriarch_damage_cap = builder.comment("Default 30").defineInRange("The Damage Cap of the Matriarch", 30, 0, Double.MAX_VALUE);
            this.matriarch_battle_music = builder.comment("Default true").define("Matriarch Battle Music ?" , true);
            builder.pop();
            builder.push("Others");
            this.matriarch_casing = builder.comment("Default true").define("Should the Matriarch generate an arena ?" , true);
            this.hyperAreChance = builder.comment("Default 25%").defineInRange("The Chance for a hyper to send a signal to the Matriarch", 25, 0, Double.MAX_VALUE);
            this.SpecialsAreChance = builder.comment("Default 30%").defineInRange("The Chance for a Specter or Vanguard to send a signal to the Matriarch", 35, 0, Double.MAX_VALUE);
            this.CalamityAreChance = builder.comment("Default 100%").defineInRange("The Chance for a Calamity to send a signal to the Matriarch", 100, 0, Double.MAX_VALUE);
            this.ProtoAreChance = builder.comment("Default 100%").defineInRange("The Chance for a Proto to send a signal to the Matriarch", 100, 0, Double.MAX_VALUE);
            this.protoGrow = builder.comment("Default 1000").defineInRange("The amount of biomass a proto needs to evolve into a Matriarch", 1000, 0, Integer.MAX_VALUE);
            this.matriarch_vehicles = builder.comment("Default true").define("Should the Matriarch Make Sinkers ?" , true);
            this.matriarch_mental = builder.comment("Default true").define("Should the Matriarch Deal Mental Damage ?" , true);
            this.matriarch_drops = builder.defineList("Matriarch Drops",
                    Lists.newArrayList("spore:mutated_fiber|100|64|350","spore:organoid_membrane|100|64|128","spore:mutated_heart|100|32|64"
                            ,"spore:armor_fragment|100|64|128","spore:cerebrum|100|32|64","spore:tendons|100|32|64","spore:matriarch_neocortex_fragment|100|8|16"
                            ,"spore:matriarch_neocortex_fragment|100|8|16","spore:fang|100|32|64","spore:tumor|100|32|64") , o -> o instanceof String);
            builder.pop();
            builder.push("Sinker");
            this.sinkerHp = builder.comment("Default 15").defineInRange("The Health Value of the Sinker", 15, 1, Double.MAX_VALUE);
            this.sinkerArmor = builder.comment("Default 5").defineInRange("The Armor Value of the Sinker", 5, 1, Double.MAX_VALUE);
            this.sinkerDamage = builder.comment("Default 10").defineInRange("The Damage Value of the Sinker", 10, 1, Double.MAX_VALUE);
            this.sinkerExplosion = builder.comment("Default 5").defineInRange("The Explosion Value of the Sinker", 5, 0, Integer.MAX_VALUE);
            builder.pop();
            builder.push("Placenta");
            this.blobHp = builder.comment("Default 10").defineInRange("The Health Value of the Placenta", 10, 1, Double.MAX_VALUE);
            this.blobArmor = builder.comment("Default 1").defineInRange("The Armor Value of the Placenta", 1, 1, Double.MAX_VALUE);
            builder.pop();
            builder.push("Cradle");
            this.cradle_hp = builder.comment("Default 80").defineInRange("The Health Value of the Cradle", 80, 1, Double.MAX_VALUE);
            this.cradle_armor = builder.comment("Default 5").defineInRange("The Armor Value of the Cradle", 5, 1, Double.MAX_VALUE);
            this.cradleDefBiomass = builder.comment("Default 5").defineInRange("The Default Amount of Biomass Harvested from Infected", 5, 0, Integer.MAX_VALUE);
            this.cradleEvoBiomass = builder.comment("Default 10").defineInRange("The Default Amount of Biomass Harvested from Evolved Infected", 10, 0, Integer.MAX_VALUE);
            this.cradleHyperBiomass = builder.comment("Default 20").defineInRange("The Default Amount of Biomass Harvested from Hyper Infected", 20, 0, Integer.MAX_VALUE);
            this.cradleBiomassCost = builder.comment("Default 20").defineInRange("The Default Amount of Biomass a Placenta need to Form", 20, 0, Integer.MAX_VALUE);
            builder.pop();
            builder.push("Fungoids");
            builder.push("Worker");
            this.worker_armor = builder.comment("Default 5").defineInRange("The General Armor value for a Worker", 5, 1, Double.MAX_VALUE);
            this.worker_hardening_reduction = builder.comment("Default 20%").defineInRange("The General Damage reduction of the keratin of a level 3 Worker", 20, 1, Double.MAX_VALUE);
            this.worker_damage_small = builder.comment("Default 5").defineInRange("The Damage value for a Worker level 1", 5, 1, Double.MAX_VALUE);
            this.worker_damage_medium = builder.comment("Default 12").defineInRange("The Damage value for a Worker level 2", 12, 1, Double.MAX_VALUE);
            this.worker_damage_big = builder.comment("Default 20").defineInRange("The Damage value for a Worker level 3", 20, 1, Double.MAX_VALUE);
            this.worker_hp_small = builder.comment("Default 35").defineInRange("The Health value for a Worker level 1", 35, 1, Double.MAX_VALUE);
            this.worker_hp_medium = builder.comment("Default 75").defineInRange("The Health value for a Worker level 2", 75, 1, Double.MAX_VALUE);
            this.worker_hp_big = builder.comment("Default 120").defineInRange("The Health value for a Worker level 3", 120, 1, Double.MAX_VALUE);
            builder.pop();
            builder.pop();
            builder.push("Hivemind World Modifier Effects");
            this.evo_chance_wd = builder.comment("Default 30").defineInRange("The Chance for Infected and Evolved to instantly evolve on spawn", 30, 0, Integer.MAX_VALUE);
            this.enchantChance_wd = builder.comment("Default true").define("Should Weapon Using Infected have them Enchanted ?" , true);
            this.evolveCalamities_wd = builder.comment("Default true").define("Should the Calamities get their Adaptations on Spawn ?" , true);
            builder.pop();
        }
    }

    static {
        Pair<Server, ForgeConfigSpec> commonSpecPair = new ForgeConfigSpec.Builder().configure(Server::new);
        SERVER = commonSpecPair.getLeft();
        SERVER_SPEC = commonSpecPair.getRight();

    }

    public static void loadConfig(ForgeConfigSpec config, String path) {
        final CommentedFileConfig file = CommentedFileConfig.builder(new File(path)).sync().autosave().writingMode(WritingMode.REPLACE).build();
        file.load();
        config.setConfig(file);
    }
}
