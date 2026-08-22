package com.Harbinger.Spore.sEvents;

import com.Harbinger.Spore.Core.Seffects;
import com.Harbinger.Spore.Core.Sentities;
import com.Harbinger.Spore.ExtremelySusThings.MatriarchDataStorage;
import com.Harbinger.Spore.ExtremelySusThings.Utilities;
import com.Harbinger.Spore.Sentities.Matriarch.Matriarch;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.MatriarchExperimentingEnvironment;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.NeocortexNeuron;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.NeocortexSynapse;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeuralNetworks.LowerNetworkManager;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeuralNetworks.LowerNeuralNetwork;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeuralNetworks.NetworkDecision;
import com.Harbinger.Spore.Sentities.Organoids.Verwa;
import com.Harbinger.Spore.Spore;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.*;

@Mod.EventBusSubscriber
public class MatriarchEventsReader {
    public static final TagKey<EntityType<?>> INFECTED = TagKey.create(Registries.ENTITY_TYPE, new ResourceLocation("spore:fungus_entities"));
    static int tick = 0;
    private static final Map<UUID, List<UUID>> environmentDecisions = new HashMap<>();
    private static final Map<UUID, UUID> entityDecisionMap = new HashMap<>();
    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            tick++;
            MatriarchDataStorage.tickTesting();
            LowerNetworkManager.tickDecision();
            if (tick % 40 == 0){
                MatriarchDataStorage.tickNeurons();
                MatriarchDataStorage.tickSynapses();
            }
        }
    }
    @SubscribeEvent
    public static void EffectReader(MobEffectEvent.Applicable event){
        MobEffectInstance instance = event.getEffectInstance();
        MatriarchExperimentingEnvironment environment = isExperimentingArea(event.getEntity().getOnPos());
        if (environment != null){
            MobEffect effect = instance.getEffect();
            if (effect.isBeneficial() && event.getEntity().getType().is(INFECTED)){
                environment.rewardSupportMobs();
                rewardEnvironmentDecisions(environment.getUuid(), 0.7f);
            }
            if (!effect.isBeneficial() && Utilities.TARGET_SELECTOR.Test(event.getEntity())){
                environment.rewardToxicMobs();
                if (Math.random() < 0.2){
                    if (effect.equals(Seffects.CORROSION.get())){
                        environment.setEffectIds("spore:corrosives");
                    }
                    if (effect.equals(Seffects.MARKER.get())){
                        environment.setEffectIds("spore:localization");
                    }
                    if (effect.equals(MobEffects.POISON)){
                        environment.setEffectIds("spore:toxicity");
                    }
                }
                rewardEnvironmentDecisions(environment.getUuid(), 0.6f);
            }
        }
    }

    @SubscribeEvent
    public static void ProjectileReader(ProjectileImpactEvent event) {
        Entity living = event.getEntity();
        if (living == null){
            return;
        }
        MatriarchExperimentingEnvironment environment = isExperimentingArea(event.getEntity().getOnPos());
        if (environment != null && living.getType().is(INFECTED)){
            environment.rewardRangedMobs();
            if (Math.random() < 0.5){
                environment.setEffectIds("spore:ballistic");
            }
            rewardEnvironmentDecisions(environment.getUuid(), 0.65f);
        }
    }

    @SubscribeEvent
    public static void DamageReader(LivingDamageEvent event) {
        MatriarchExperimentingEnvironment environment = isExperimentingArea(event.getEntity().getOnPos());
        if (environment != null){
            Entity attacker = event.getSource().getEntity();
            LivingEntity victim = event.getEntity();

            if (event.getSource().is(DamageTypes.ON_FIRE) && Utilities.TARGET_SELECTOR.Test(victim)){
                environment.rewardFireMobs();
                rewardEnvironmentDecisions(environment.getUuid(), 0.8f);
            }

            if (attacker instanceof LivingEntity living && living.getType().is(INFECTED)){
                float effectiveness = 0.15f + (event.getAmount() * 0.05f);
                environment.rewardMob(living, effectiveness);
                rewardMobDecision(living, effectiveness);

                if (wearsArmor(victim)){
                    environment.setEffectIds("spore:grinding");
                } else if (victim.getArmorValue() > 10){
                    environment.setEffectIds("spore:laceration");
                }
            }
            if (victim.getType().is(INFECTED)){
                float ineffectiveness = 0.1f;
                environment.punishMob(victim, ineffectiveness);
                punishMobDecision(victim, ineffectiveness);
                if (event.getAmount() > 10 && Math.random() < 0.2){
                    environment.setEffectIds("spore:rejuvenation");
                }
            }
        }
    }
    public static boolean wearsArmor(LivingEntity living){
        for (ItemStack slot : living.getArmorSlots()){
            if (slot.getItem() instanceof ArmorItem){
                return true;
            }
        }
        return false;
    }
    @SubscribeEvent
    public static void DeathReader(LivingDeathEvent event) {
        MatriarchExperimentingEnvironment environment = isExperimentingArea(event.getEntity().getOnPos());
        LivingEntity victim = event.getEntity();
        if (environment != null){
            Entity attacker = event.getSource().getEntity();
            if (attacker instanceof LivingEntity living && living.getType().is(INFECTED) &&
                    Objects.equals(victim.getEncodeId(), environment.getEntityIds())){

                environment.rewardMob(living, 1f);
                rewardMobDecision(living, 1f);

                if (Math.random() < 0.2){
                    environment.rewardUnusualMobs();
                    rewardEnvironmentDecisions(environment.getUuid(), 0.9f);
                }
                environment.lowerSampleSize();

                completeEnvironmentDecisions(environment.getUuid(), true, 1f);
            }

            if (victim.getType().is(INFECTED)){
                float ineffectiveness = 0.5f;
                environment.punishMob(victim, ineffectiveness);
                punishMobDecision(victim, ineffectiveness);
            }
        }
    }
    public static MatriarchExperimentingEnvironment isExperimentingArea(BlockPos pos){
        Collection<MatriarchExperimentingEnvironment> environments = MatriarchDataStorage.getExperimentingEnvironmentMap();
        if (environments.isEmpty()){
            return null;
        }else {
            for (MatriarchExperimentingEnvironment environment : environments){
                int x = Math.abs(pos.getX()) - Math.abs(environment.getBlockPos().getX());
                int z = Math.abs(pos.getZ()) - Math.abs(environment.getBlockPos().getZ());
                if (Math.abs(x) <= 48 && Math.abs(z) <= 48){
                    return environment;
                }
            }
        }

        return null;
    }

    public static void rewardEnvironmentDecisions(UUID environmentId, float effectiveness) {
        List<UUID> decisionIds = environmentDecisions.get(environmentId);
        if (decisionIds != null) {
            for (UUID decisionId : decisionIds) {
                LowerNetworkManager.rewardDecision(decisionId, effectiveness);
            }
        }
    }

    public static void completeEnvironmentDecisions(UUID environmentId, boolean success, float effectiveness) {
        List<UUID> decisionIds = environmentDecisions.remove(environmentId);
        if (decisionIds != null) {
            for (UUID decisionId : decisionIds) {
                if (success) {
                    LowerNetworkManager.rewardDecision(decisionId, effectiveness);
                } else {
                    LowerNetworkManager.punishDecision(decisionId, effectiveness);
                }
            }
        }
    }

    public static void rewardMobDecision(LivingEntity mob, float effectiveness) {
        if (mob == null) return;

        // Find decision for this mob
        UUID mobId = mob.getUUID();
        for (Map.Entry<UUID, UUID> entry : entityDecisionMap.entrySet()) {
            if (entry.getKey().equals(mobId)) {
                LowerNetworkManager.rewardDecision(entry.getValue(), effectiveness);
                entityDecisionMap.remove(entry.getKey());
                break;
            }
        }
    }

    public static void punishMobDecision(LivingEntity mob, float ineffectiveness) {
        if (mob == null) return;

        UUID mobId = mob.getUUID();
        for (Map.Entry<UUID, UUID> entry : entityDecisionMap.entrySet()) {
            if (entry.getKey().equals(mobId)) {
                LowerNetworkManager.punishDecision(entry.getValue(), ineffectiveness);
                entityDecisionMap.remove(entry.getKey());
                break;
            }
        }
    }
    @SubscribeEvent
    public static void Command(RegisterCommandsEvent event){
        event.getDispatcher().register(Commands.literal(Spore.MODID+":read_matriarch")
                .executes(arguments -> {
                    Entity entity = arguments.getSource().getEntity();
                    if (entity instanceof Player player){
                        for(NeocortexNeuron neuron : MatriarchDataStorage.getNeurologicRequests()){
                            player.displayClientMessage(Component.literal("U"),false);
                            player.displayClientMessage(Component.literal(neuron.getUuid().toString()),false);
                            player.displayClientMessage(Component.literal(neuron.getPriority()+" Priority"),false);
                            player.displayClientMessage(Component.literal(neuron.getLife()+" Life"),false);
                        }
                        for(NeocortexSynapse neuron : MatriarchDataStorage.getSynapticRequests()){
                            player.displayClientMessage(Component.literal("00000000000000000000000000000"),false);
                            player.displayClientMessage(Component.literal(neuron.getUuid().toString()),false);
                            player.displayClientMessage(Component.literal("Horde size "+neuron.getHordeSize()),false);
                            player.displayClientMessage(Component.literal("entity Id "+neuron.getEntityId()),false);
                            player.displayClientMessage(Component.literal("Main Parent "+neuron.getPrimariParent()),false);
                            player.displayClientMessage(Component.literal("Second Parent "+neuron.getSecondaryParent()),false);
                            for(String s : neuron.getEffectiveMobs()){
                                player.displayClientMessage(Component.literal(s),false);
                            }
                            player.displayClientMessage(Component.literal("____________"),false);
                            for(String s : neuron.getEffectiveOrganoids()){
                                player.displayClientMessage(Component.literal(s),false);
                            }
                            player.displayClientMessage(Component.literal("____________"),false);
                            for(String s : neuron.getEffectiveAttributes()){
                                player.displayClientMessage(Component.literal(s),false);
                            }
                        }
                        player.displayClientMessage(Component.literal("........................................"),false);
                        player.displayClientMessage(Component.literal(MatriarchDataStorage.getNeurologicRequests().size()+" Neurons"),false);
                        player.displayClientMessage(Component.literal(MatriarchDataStorage.getSynapticRequests().size()+" Synapses"),false);

                    }
                    return 1;
                }).requires(s -> s.hasPermission(1)));

        event.getDispatcher().register(Commands.literal(Spore.MODID+":lobotomize")
                .executes(arguments -> {
                    MatriarchDataStorage.clearData();
                    return 1;
                }).requires(s -> s.hasPermission(1)));
        event.getDispatcher().register(Commands.literal(Spore.MODID+":matriarch")
                .executes(arguments -> {
                    Entity entity = arguments.getSource().getEntity();
                    if (!(entity instanceof Player player)){
                        return 1;
                    }
                    Level level = entity.level();
                    List<Matriarch> matriarches = level.getEntitiesOfClass(Matriarch.class,player.getBoundingBox().inflate(64));
                    for (Matriarch matriarch : matriarches){
                        player.displayClientMessage(Component.literal("........................................"),false);
                        player.displayClientMessage(Component.literal("Targets "+matriarch.getTarget()),false);
                    }
                    return 1;
                }).requires(s -> s.hasPermission(1)));
        event.getDispatcher().register(Commands.literal(Spore.MODID+":learn")
                .executes(arguments -> {
                    Entity entity = arguments.getSource().getEntity();
                    if (!(entity instanceof Player player)){
                        return 1;
                    }
                    Level level = entity.level();
                    if (level instanceof ServerLevel serverLevel){
                        List<LivingEntity> matriarches = serverLevel.getEntitiesOfClass(LivingEntity.class,player.getBoundingBox().inflate(32));
                        if (matriarches.isEmpty()){
                            player.displayClientMessage(Component.literal("No Entities "),false);
                        }else {
                            for (LivingEntity living : matriarches){
                                if (Utilities.TARGET_SELECTOR.Test(living)){
                                    MatriarchDataStorage dataStorage = MatriarchDataStorage.getDataLocation(serverLevel);
                                    if (dataStorage.isDataForMobRecorded(living.getEncodeId(),null)){
                                        NetworkDecision decision = LowerNetworkManager.processEntity(living.getEncodeId(), LowerNeuralNetwork.NetworkType.MOB);
                                        if (decision == null){
                                            player.displayClientMessage(Component.literal("Decision was NULL "),false);
                                        }else {
                                            NeocortexSynapse synapse = MatriarchDataStorage.getSynapse(decision.getSynapseId());
                                            player.displayClientMessage(Component.literal("Loaded Synapse "+synapse.getUuid()),false);
                                            int amountOfMobs = synapse.getHordeSize();
                                            player.displayClientMessage(Component.literal("Horde Size "+amountOfMobs),false);
                                            for (int e = 0;e<player.getRandom().nextInt(amountOfMobs);e++){
                                                String[] mobs = decision.getSelectedData();
                                                BlockPos blockPos = living.blockPosition();
                                                if (blockPos.equals(BlockPos.ZERO)) {
                                                    player.displayClientMessage(Component.literal("Position was NULL "),false);
                                                    return 1;
                                                }
                                                int i = Integer.parseInt(mobs[1]);
                                                Verwa verwa = new Verwa(Sentities.VERVA.get(), serverLevel);
                                                verwa.setStoredMob(mobs[0]);
                                                verwa.setStoredVar(i);
                                                verwa.randomTeleport(blockPos.getX(), blockPos.getY(), blockPos.getZ(),false);
                                                serverLevel.addFreshEntity(verwa);
                                            }
                                        }
                                    }else {
                                        if (dataStorage.isTestingAreaAround(living.getEncodeId())){
                                            player.displayClientMessage(Component.literal("Test running"),false);
                                        }else {
                                            MatriarchExperimentingEnvironment environment = new MatriarchExperimentingEnvironment(serverLevel.dimension(),living.blockPosition(),living.getEncodeId());
                                            player.displayClientMessage(Component.literal("Data missing starting test "),false);
                                            dataStorage.addNewExperimentArea(environment);
                                        }
                                    }
                                    break;
                                }
                            }
                        }
                    }
                    return 1;
                }).requires(s -> s.hasPermission(1)));
    }
}
