package com.Harbinger.Spore.sEvents;

import com.Harbinger.Spore.Core.MatriarchConfig;
import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.Core.Seffects;
import com.Harbinger.Spore.Core.Sentities;
import com.Harbinger.Spore.ExtremelySusThings.MatriarchDataStorage;
import com.Harbinger.Spore.ExtremelySusThings.SporeSavedData;
import com.Harbinger.Spore.ExtremelySusThings.Utilities;
import com.Harbinger.Spore.Sentities.BaseEntities.*;
import com.Harbinger.Spore.Sentities.Matriarch.Matriarch;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.*;
import com.Harbinger.Spore.Sentities.Organoids.Proto;
import com.Harbinger.Spore.Sentities.Organoids.Verwa;
import com.Harbinger.Spore.Sentities.Organoids.Womb;
import com.Harbinger.Spore.Sentities.Signal;
import com.Harbinger.Spore.Sentities.Utility.Specter;
import com.Harbinger.Spore.Sentities.Utility.Vanguard;
import com.Harbinger.Spore.Sentities.VariantKeeper;
import com.Harbinger.Spore.Spore;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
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
import net.minecraft.world.phys.AABB;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.EntityLeaveLevelEvent;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.*;

@Mod.EventBusSubscriber
public class MatriarchEventsReader {
    public static final TagKey<EntityType<?>> INFECTED = TagKey.create(Registries.ENTITY_TYPE, new ResourceLocation("spore:fungus_entities"));
    private static int tick = 0;

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            tick++;
            MatriarchDataStorage.tickTesting();
            if (tick % 40 == 0){
                MatriarchDataStorage.tickNeurons();
                MatriarchDataStorage.tickSynapses();
                MatriarchDataStorage.tickDecision();
                MatriarchDataStorage.tickPlayerTracker();
                MatriarchDataStorage.tickInterest();
            }
        }
    }
    @SubscribeEvent
    public static void EffectReader(MobEffectEvent.Applicable event){
        if (MatriarchDataStorage.MATRIARCH_LIST.isEmpty()){
            return;
        }
        MobEffectInstance instance = event.getEffectInstance();
        MatriarchExperimentingEnvironment environment = isExperimentingArea(event.getEntity().getOnPos());
        MobEffect effect = instance.getEffect();
        if (environment != null){
            if (effect.isBeneficial() && event.getEntity().getType().is(INFECTED)){
                environment.rewardSupportMobs();
            }
            if (!effect.isBeneficial() && Utilities.TARGET_SELECTOR.Test(event.getEntity())){
                environment.rewardToxicMobs();
                if (Math.random() < 0.2){
                    if (effect.equals(Seffects.CORROSION.get()) && (event.getEntity().getArmorValue() > 0 || SConfig.SERVER.corrosion.get().contains(event.getEntity().getEncodeId()))){
                        environment.setEffectIds("spore:corrosives");
                    }
                    if (effect.equals(Seffects.MARKER.get())){
                        environment.setEffectIds("spore:localization");
                    }
                    if (effect.equals(MobEffects.POISON)){
                        environment.setEffectIds("spore:toxicity");
                    }
                }
            }
        }
        if (event.getEntity() instanceof ServerPlayer player){
            PlayerTracker playerTracker = tracker(player);
            if (playerTracker != null){
                playerTracker.rewardToxicMobs();
                if (effect.equals(Seffects.CORROSION.get()) && event.getEntity().getArmorValue() > 0){
                    playerTracker.addAttribute("spore:corrosives");
                }
                if (effect.equals(Seffects.MARKER.get())){
                    playerTracker.addAttribute("spore:localization");
                }
                if (effect.equals(MobEffects.POISON)){
                    playerTracker.addAttribute("spore:toxicity");
                }
            }
        }
    }
    public static PlayerTracker tracker(ServerPlayer player){
        UUID uuid = player.getUUID();
        MatriarchDataStorage dataStorage = MatriarchDataStorage.getDataLocation(player.serverLevel());
        if (MatriarchDataStorage.getPlayerTracker().containsKey(uuid)){
            return MatriarchDataStorage.getPlayerTracker().get(uuid);
        }else {
            dataStorage.addPlayerTracker(new PlayerTracker(uuid,player.serverLevel().dimension()));
        }
        return MatriarchDataStorage.getPlayerTracker().get(uuid);
    }

    @SubscribeEvent
    public static void eraseData(LevelEvent.Unload event){
        if (!(event.getLevel() instanceof ServerLevel serverLevel)){
            return;
        }
        MatriarchDataStorage storage = MatriarchDataStorage.getDataLocation(serverLevel);
        storage.clearData();
    }
    @SubscribeEvent
    public static void onEntityEnter(EntityJoinLevelEvent event) {
        Entity entity = event.getEntity();
        if (entity instanceof Infected infected){
            infected.setLinked(true);
        }
        if (entity instanceof Matriarch matriarch){
            MatriarchDataStorage.addMatriarch(matriarch);
        }
        if (Math.random() < 0.2f && entity instanceof LivingEntity living && Utilities.TARGET_SELECTOR.Test(living)){
            if (MatriarchDataStorage.MATRIARCH_LIST.isEmpty()){
                return;
            }
            if (living instanceof Player){
                return;
            }
            if (!(event.getLevel() instanceof ServerLevel serverLevel)){
                return;
            }
            MatriarchDataStorage storage = MatriarchDataStorage.getDataLocation(serverLevel);
            String id = living.getEncodeId();
            if (id == null){
                return;
            }
            if (storage.isDataForMobRecorded(id,null)){
                NeocortexSynapse synapse = MatriarchDataStorage.getDataForMob(id,null);
                if (synapse == null){
                    return;
                }
                if (synapse.calamityTier()){
                    List<Proto> SporeWorldData = SporeSavedData.getHiveminds();
                    if (SporeWorldData.isEmpty()){
                        findOrCreateAreaOfInterest(living.blockPosition(),serverLevel);
                    }else {
                        Proto proto = SporeWorldData.get(living.getRandom().nextInt(SporeWorldData.size()));
                        if (proto.getDormant()){
                            return;
                        }
                        proto.setSignal(new Signal(true,living.getOnPos()));
                    }
                }
                return;
            }
            if (storage.isTestingAreaAround(id)){
                return;
            }
            List<ServerPlayer> serverPlayers = serverLevel.players();
            boolean tooClose = false;
            for (ServerPlayer serverPlayer : serverPlayers){
                if (!serverPlayer.getAbilities().instabuild && entity.distanceTo(serverPlayer) < 40){
                    tooClose = true;
                    break;
                }
            }
            if (!tooClose){
                MatriarchExperimentingEnvironment environment = new MatriarchExperimentingEnvironment(
                        serverLevel.dimension(),
                        living.blockPosition(),
                        id
                );
                storage.addNewExperimentArea(environment);
            }
        }
    }
    @SubscribeEvent
    public static void onEntityLeave(EntityLeaveLevelEvent event){
        if (event.getEntity() instanceof Matriarch matriarch){
            MatriarchDataStorage.removeMatriarch(matriarch);
        }
    }

    @SubscribeEvent
    public static void ProjectileReader(ProjectileImpactEvent event) {
        if (MatriarchDataStorage.MATRIARCH_LIST.isEmpty()){
            return;
        }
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
        }
        if (event.getEntity() instanceof ServerPlayer player){
            PlayerTracker playerTracker = tracker(player);
            if (playerTracker != null){
                playerTracker.rewardRangedMobs();
                playerTracker.addAttribute("spore:ballistic");
            }
        }
    }
    public static void findAndRewardDecision(String victim,String id, int value,Entity entity){
        int variant = entity instanceof VariantKeeper keeper  && !keeper.isSkinOnly()  ? keeper.getTypeVariant() : -1;
        Collection<Decision> decisions = MatriarchDataStorage.getDecisions();
        if (decisions.isEmpty()){
            return;
        }
        for (Decision decision : decisions){
            if (decision.getTargetId().equals(victim)){
                String key = id + "|" + variant;
                if (decision.getMobs().containsKey(key)){
                    decision.addBiomass(value);
                }
            }
        }
    }
    public static void findAndPunishDecision(String victim,String id, int value,Entity entity){
        int variant = entity instanceof VariantKeeper keeper  && !keeper.isSkinOnly()  ? keeper.getTypeVariant() : -1;
        Collection<Decision> decisions = MatriarchDataStorage.getDecisions();
        if (decisions.isEmpty()){
            return;
        }
        for (Decision decision : decisions){
            if (decision.getTargetId().equals(victim)){
                String key = id + "|" + variant;
                if (decision.getMobs().containsKey(key)){
                    decision.removeBiomass(value);
                }
            }
        }
    }
    public static void findAndPunishDecision(String victim,String id,Entity entity){
        int variant = entity instanceof VariantKeeper keeper  && !keeper.isSkinOnly()  ? keeper.getTypeVariant() : -1;
        Collection<Decision> decisions = MatriarchDataStorage.getDecisions();
        if (decisions.isEmpty()){
            return;
        }
        for (Decision decision : decisions){
            if (decision.getTargetId().equals(victim)){
                String key = id + "|" + variant;
                if (decision.getMobs().containsKey(key)){
                    int e = Math.max(2,decision.getMobs().get(key));
                    decision.removeBiomass(e/2);
                }
            }
        }
    }

    @SubscribeEvent
    public static void DamageReader(LivingDamageEvent event) {
        if (MatriarchDataStorage.MATRIARCH_LIST.isEmpty()){
            return;
        }
        MatriarchExperimentingEnvironment environment = isExperimentingArea(event.getEntity().getOnPos());
        Entity attacker = event.getSource().getEntity();
        LivingEntity victim = event.getEntity();
        if (environment != null){

            if (event.getSource().is(DamageTypes.ON_FIRE) && Utilities.TARGET_SELECTOR.Test(victim)){
                environment.rewardFireMobs();
            }

            if (attacker instanceof LivingEntity living && living.getType().is(INFECTED)){
                float effectiveness = 0.15f + (event.getAmount() * 0.05f);
                environment.rewardMob(living, effectiveness);

                if (wearsArmor(victim)){
                    environment.setEffectIds("spore:grinding");
                } else if (victim.getArmorValue() > 10){
                    environment.setEffectIds("spore:laceration");
                }
            }
            if (victim.getType().is(INFECTED)){
                float ineffectiveness = 0.1f;
                environment.punishMob(victim, ineffectiveness);
                if (event.getAmount() > 10 && Math.random() < 0.2){
                    environment.setEffectIds("spore:rejuvenation");
                }
            }
        }
        if (attacker instanceof LivingEntity living && living.getType().is(INFECTED)){
            int reward = (int) Math.min(10,event.getAmount());
            findAndRewardDecision(victim.getEncodeId(),living.getEncodeId(),reward,living);
        }
        if (victim instanceof ServerPlayer player){
            PlayerTracker playerTracker = tracker(player);
            if (playerTracker != null){
                if (attacker instanceof LivingEntity living && living.getType().is(INFECTED)){
                    playerTracker.rewardMob(living,0.1f);
                    if (living.isInWater()){
                        playerTracker.rewardWaterMobs();
                    }
                    if (!living.isInWater() && !living.onGround()){
                        playerTracker.rewardFlyingMobs();
                    }
                    if (wearsArmor(victim)){
                        playerTracker.addAttribute("spore:grinding");
                    } else if (victim.getArmorValue() > 10){
                        playerTracker.addAttribute("spore:laceration");
                    }
                }
                if (player.isOnFire()){
                    playerTracker.rewardFireMobs();
                }
            }
        }
        if (attacker instanceof ServerPlayer player && victim.getType().is(INFECTED)){
            PlayerTracker playerTracker = tracker(player);
            if (playerTracker != null){
                playerTracker.punishMob(victim,0.15f);
                if (event.getAmount() > 10 && Math.random() < 0.2){
                    playerTracker.addAttribute("spore:rejuvenation");
                }
            }
        }
        if (attacker instanceof LivingEntity living && victim.getType().is(INFECTED)){
            findAndPunishDecision(living.getEncodeId(),victim.getEncodeId(), (int) event.getAmount(),victim);
            if (attacker instanceof ServerPlayer player && victimBuffed(victim)){
                PlayerTracker playerTracker = tracker(player);
                if (playerTracker != null){
                    playerTracker.rewardSupportMobs();
                }
            }
        }
    }
    public static boolean victimBuffed(LivingEntity living){
        Collection<MobEffectInstance> instances = living.getActiveEffects();
        if (instances.isEmpty()){
            return false;
        }
        for (MobEffectInstance instance : instances){
            if (instance.getEffect().isBeneficial()){
                return true;
            }
        }
        return false;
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
        if (MatriarchDataStorage.MATRIARCH_LIST.isEmpty()){
            return;
        }

        MatriarchExperimentingEnvironment environment = isExperimentingArea(event.getEntity().getOnPos());
        LivingEntity victim = event.getEntity();
        Entity attacker = event.getSource().getEntity();
        if (victim.level() instanceof ServerLevel serverLevel && attacker instanceof LivingEntity living && Utilities.TARGET_SELECTOR.Test(living)){
            if (victim instanceof Hyper && Math.random() < (0.1 * MatriarchConfig.SERVER.hyperAreChance.get())){
                findOrCreateAreaOfInterest(victim.blockPosition(),serverLevel);
            }
            if ((victim instanceof Vanguard || victim instanceof Specter) && Math.random() < (0.1 * MatriarchConfig.SERVER.SpecialsAreChance.get())){
                findOrCreateAreaOfInterest(victim.blockPosition(),serverLevel);
            }
            if (victim instanceof Calamity && Math.random() < (0.1 * MatriarchConfig.SERVER.CalamityAreChance.get())){
                findOrCreateAreaOfInterest(victim.blockPosition(),serverLevel);
            }
            if (victim instanceof Proto && Math.random() < (0.1 * MatriarchConfig.SERVER.ProtoAreChance.get())){
                findOrCreateAreaOfInterest(victim.blockPosition(),serverLevel);
                findOrCreateAreaOfInterest(victim.blockPosition().offset(0,0,48),serverLevel);
                findOrCreateAreaOfInterest(victim.blockPosition().offset(0,0,-48),serverLevel);
                findOrCreateAreaOfInterest(victim.blockPosition().offset(48,0,0),serverLevel);
                findOrCreateAreaOfInterest(victim.blockPosition().offset(-48,0,0),serverLevel);
                findOrCreateAreaOfInterest(victim.blockPosition().offset(48,0,48),serverLevel);
                findOrCreateAreaOfInterest(victim.blockPosition().offset(-48,0,-48),serverLevel);
                findOrCreateAreaOfInterest(victim.blockPosition().offset(48,0,-48),serverLevel);
                findOrCreateAreaOfInterest(victim.blockPosition().offset(-48,0,48),serverLevel);
            }
        }

        if (environment != null){
            if (attacker instanceof LivingEntity living && living.getType().is(INFECTED) &&
                    Objects.equals(victim.getEncodeId(), environment.getEntityIds())){

                environment.rewardMob(living, 1f);

                if (Math.random() < 0.2){
                    environment.rewardUnusualMobs();
                }
                environment.lowerSampleSize();

            }

            if (victim.getType().is(INFECTED)){
                float ineffectiveness = 0.5f;
                environment.punishMob(victim, ineffectiveness);
            }
        }
        if (attacker instanceof LivingEntity living && living.getType().is(INFECTED)){
            findAndRewardDecision(victim.getEncodeId(),living.getEncodeId(), (int) victim.getMaxHealth(),living);
        }
        if (attacker instanceof LivingEntity living && victim.getType().is(INFECTED)){
            findAndPunishDecision(living.getEncodeId(),victim.getEncodeId(),victim);
        }

        if (victim instanceof ServerPlayer player && attacker instanceof LivingEntity living && living.getType().is(INFECTED)){
            PlayerTracker playerTracker = tracker(player);
            if (playerTracker != null){
                playerTracker.rewardMob(living,2);
                playerTracker.removeHordeSize();
                playerTracker.rewardUnusualMobs();
            }
        }
        if (attacker instanceof ServerPlayer player && victim.getType().is(INFECTED)){
            PlayerTracker playerTracker = tracker(player);
            if (playerTracker != null){
                playerTracker.punishMob(victim,0.5f);
                if (victim instanceof EvolvedInfected && Math.random() < 0.1){
                    playerTracker.addHordeSize();
                }
                if (victim instanceof Hyper && Math.random() < 0.5){
                    playerTracker.addHordeSize();
                }
                if (victim instanceof Calamity){
                    playerTracker.addHordeSize();
                }
                if (victim instanceof Proto){
                    playerTracker.maxHorde();
                }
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
    public static List<String> getEntityIds(BlockPos blockPos,Level level){
        int value = 48;
        AABB aabb = new AABB(blockPos.getX()-value,blockPos.getY()-value,blockPos.getZ()-value,blockPos.getX()+value,blockPos.getY()+value,blockPos.getZ()+value);
        List<LivingEntity> entities = level.getEntitiesOfClass(LivingEntity.class,aabb);
        List<String> values = new ArrayList<>();
        for (LivingEntity living : entities){
            if (!(living instanceof Player) && Utilities.TARGET_SELECTOR.Test(living)){
                values.add(living.getEncodeId());
            }
        }
        return values;
    }
    public static List<UUID> getPlayerIds(BlockPos blockPos,Level level){
        int value = 48;
        AABB aabb = new AABB(blockPos.getX()-value,blockPos.getY()-value,blockPos.getZ()-value,blockPos.getX()+value,blockPos.getY()+value,blockPos.getZ()+value);
        List<Player> entities = level.getEntitiesOfClass(Player.class,aabb);
        List<UUID> values = new ArrayList<>();
        for (LivingEntity living : entities){
            values.add(living.getUUID());
        }
        return values;
    }

    public static void findOrCreateAreaOfInterest(BlockPos blockPos, ServerLevel level) {
        int range = 128;
        double rangeSqr = range * range;

        Collection<AreaOfInterest> interests = MatriarchDataStorage.getAreas();
        MatriarchDataStorage dataStorage = MatriarchDataStorage.getDataLocation(level);

        for (AreaOfInterest area : interests) {
            for (BlockPos pos : area.getPositionsOfInterest()) {

                if (pos.distSqr(blockPos) <= rangeSqr) {

                    if (!area.getPositionsOfInterest().contains(blockPos)) {
                        area.addPositions(blockPos);
                    }

                    for (String entityId : getEntityIds(blockPos, level)) {
                        if (!area.getEntityIDs().contains(entityId)) {
                            area.addEntity(entityId);
                        }
                    }

                    for (UUID playerId : getPlayerIds(blockPos, level)) {
                        if (!area.getPlayerIDs().contains(playerId)) {
                            area.addPlayer(playerId);
                        }
                    }

                    return;
                }
            }
        }

        AreaOfInterest areaOfInterest = new AreaOfInterest(blockPos);

        areaOfInterest.addPositions(blockPos);

        for (String entityId : getEntityIds(blockPos, level)) {
            areaOfInterest.addEntity(entityId);
        }

        for (UUID playerId : getPlayerIds(blockPos, level)) {
            areaOfInterest.addPlayer(playerId);
        }

        dataStorage.addArea(areaOfInterest);
    }



    @SubscribeEvent
    public static void Command(RegisterCommandsEvent event){
        event.getDispatcher().register(Commands.literal(Spore.MODID+":read_matriarch")
                .executes(arguments -> {
                    Entity entity = arguments.getSource().getEntity();
                    if (entity instanceof Player player){
                        player.displayClientMessage(Component.literal("........................................"),false);
                        for (NeocortexNeuron neuron : MatriarchDataStorage.getNeurologicRequests()){
                            player.displayClientMessage(Component.literal(neuron.getUuid()+" neuron with health "+ neuron.getLife()),false);
                        }
                        player.displayClientMessage(Component.literal("============================="),false);
                        for (NeocortexSynapse neuron : MatriarchDataStorage.getSynapticRequests()){
                            StringBuilder string = new StringBuilder();
                            for (String s : neuron.getEffectiveMobs()){
                                string.append(s).append(" ");
                            }
                            for (String s : neuron.getEffectiveOrganoids()){
                                string.append(s).append(" ");
                            }
                            String id = "Unknown";
                            if (neuron.getPlayerUUID() == null){
                                id = neuron.getEntityId();
                            }else {
                                Player player1 = player.level().getPlayerByUUID(neuron.getPlayerUUID());
                                if (player1 != null){
                                    id = player1.getName().getString();
                                }
                            }
                            player.displayClientMessage(Component.literal("Calamity Level "+ neuron.calamityTier()),false);
                            player.displayClientMessage(Component.literal(neuron.getUuid()+" Synapse with target "+ id + " with counters "+ string),false);
                        }
                        player.displayClientMessage(Component.literal("============================="),false);
                        for (Decision decision : MatriarchDataStorage.getDecisions()){
                            StringBuilder string = new StringBuilder();
                            for (Map.Entry<String, Integer> entry : decision.getMobs().entrySet()){
                                String values = entry.getKey();
                                string.append(values).append(" ");
                            }
                            player.displayClientMessage(Component.literal(decision.getTargetId()+" decision with biomass that was used and received "+ decision.getBiomassUse() + " and Hp "+decision.getLife()),false);
                            player.displayClientMessage(Component.literal("values "+string),false);
                        }
                        player.displayClientMessage(Component.literal("........................................"),false);
                        player.displayClientMessage(Component.literal(MatriarchDataStorage.getNeurologicRequests().size()+" Neurons"),false);
                        player.displayClientMessage(Component.literal(MatriarchDataStorage.getSynapticRequests().size()+" Synapses"),false);
                        player.displayClientMessage(Component.literal(MatriarchDataStorage.getDecisions().size()+" Decisions"),false);
                        player.displayClientMessage(Component.literal(MatriarchDataStorage.getPlayer().size()+" Players"),false);
                        player.displayClientMessage(Component.literal(MatriarchDataStorage.getAreas().size()+" Points of Interest"),false);

                    }
                    return 1;
                }).requires(s -> s.hasPermission(1)));

        event.getDispatcher().register(Commands.literal(Spore.MODID+":lobotomize")
                .executes(arguments -> {
                    Entity entity = arguments.getSource().getEntity();
                    if (!(entity instanceof ServerPlayer player)){
                        return 1;
                    }
                    MatriarchDataStorage storage = MatriarchDataStorage.getDataLocation(player.serverLevel());
                    storage.clearData();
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
        event.getDispatcher().register(Commands.literal(Spore.MODID + ":learn")
                .executes(arguments -> {
                    Entity entity = arguments.getSource().getEntity();
                    if (!(entity instanceof Player player)) {
                        return 1;
                    }

                    Level level = entity.level();
                    if (!(level instanceof ServerLevel serverLevel)) {
                        return 1;
                    }

                    // Find nearby Matriarchs
                    List<LivingEntity> matriarches = serverLevel.getEntitiesOfClass(
                            LivingEntity.class,
                            player.getBoundingBox().inflate(8)
                    );

                    if (matriarches.isEmpty()) {
                        return 1;
                    }

                    MatriarchDataStorage dataStorage = MatriarchDataStorage.getDataLocation(serverLevel);
                    boolean foundMatriarch = false;

                    for (LivingEntity living : matriarches) {
                        if (!Utilities.TARGET_SELECTOR.Test(living)) {
                            continue;
                        }

                        foundMatriarch = true;
                        String entityId = living.getEncodeId();

                        if (entityId == null || entityId.isEmpty()) {
                            player.displayClientMessage(Component.literal("§cInvalid entity ID!"), false);
                            continue;
                        }

                        // Check if data exists for this entity
                        if (dataStorage.isDataForMobRecorded(entityId, null)) {
                            NeocortexSynapse synapse = MatriarchDataStorage.getDataForMob(entityId,null);
                            if (synapse == null){
                                return 1;
                            }
                            int hordeSize = synapse.getHordeSize();
                            player.displayClientMessage(Component.literal(
                                    "§7Horde Size: §f" + hordeSize
                            ), false);



                            BlockPos basePos = living.blockPosition();
                            if (basePos.equals(BlockPos.ZERO)) {
                                player.displayClientMessage(Component.literal("§cMatriarch position is ZERO!"), false);
                                continue;
                            }
                            Decision decision = new Decision(synapse.getUuid(),entityId);
                            for (int e = 0; e < hordeSize; e++) {
                                String[] mobs = MatriarchDataStorage.chooseLists(synapse, MatriarchDataStorage.TYPE.MOB);
                                if (mobs == null || mobs.length < 2) {
                                    player.displayClientMessage(Component.literal("§cInvalid mob data from decision!"), false);
                                    continue;
                                }
                                String mobId = mobs[0];
                                int variant = Integer.parseInt(mobs[1]);
                                int cost = Integer.parseInt(mobs[2]);
                                summonVerva(mobId,variant,serverLevel,e,hordeSize,player,basePos);
                                decision.addMobs(mobId,variant,cost);
                                decision.removeBiomass(cost);
                            }
                            for (int e = 0; e < hordeSize/2; e++) {
                                String[] mobs = MatriarchDataStorage.chooseLists(synapse, MatriarchDataStorage.TYPE.ORGANOID);
                                if (mobs == null || mobs.length < 2) {
                                    player.displayClientMessage(Component.literal("§cInvalid organoid data from decision!"), false);
                                    continue;
                                }
                                String mobId = mobs[0];
                                int variant = Integer.parseInt(mobs[1]);
                                int cost = Integer.parseInt(mobs[2]);
                                summonOrganoid(mobId,variant,serverLevel,e,hordeSize,player,basePos);
                                decision.addMobs(mobId,variant,cost);
                                decision.removeBiomass(cost);
                            }
                            player.displayClientMessage(Component.literal("§cCreating Decision for neuron balancing!"), false);
                            dataStorage.addDecision(decision);
                            break;

                        } else {
                            // No data exists - check if test is running
                            if (dataStorage.isTestingAreaAround(entityId)) {
                                player.displayClientMessage(Component.literal(
                                        "§eTest already running for " + entityId
                                ), false);
                            } else {
                                MatriarchExperimentingEnvironment environment = new MatriarchExperimentingEnvironment(
                                        serverLevel.dimension(),
                                        living.blockPosition(),
                                        entityId
                                );
                                dataStorage.addNewExperimentArea(environment);
                                player.displayClientMessage(Component.literal(
                                        "§a✅ Created new test environment for " + entityId
                                ), false);
                            }
                        }
                    }

                    if (!foundMatriarch) {
                        player.displayClientMessage(Component.literal(
                                "§cNo valid Matriarchs found nearby!"
                        ), false);
                    }

                    return 1;
                })
                .requires(s -> s.hasPermission(1)));
        event.getDispatcher().register(Commands.literal(Spore.MODID + ":pregnant")
                .executes(arguments -> {
                    Entity entity = arguments.getSource().getEntity();
                    if (!(entity instanceof Player player)) {
                        return 1;
                    }

                    Level level = entity.level();
                    if (!(level instanceof ServerLevel serverLevel)) {
                        return 1;
                    }
                    MatriarchDataStorage dataStorage = MatriarchDataStorage.getDataLocation(serverLevel);
                    // Find nearby Matriarchs
                    List<LivingEntity> matriarches = serverLevel.getEntitiesOfClass(
                            LivingEntity.class,
                            player.getBoundingBox().inflate(8)
                    );

                    if (matriarches.isEmpty()) {
                        return 1;
                    }

                    boolean foundMatriarch = false;

                    for (LivingEntity living : matriarches) {
                        if (!Utilities.TARGET_SELECTOR.Test(living)) {
                            continue;
                        }

                        foundMatriarch = true;
                        String entityId = living.getEncodeId();

                        if (entityId == null || entityId.isEmpty()) {
                            player.displayClientMessage(Component.literal("§cInvalid entity ID!"), false);
                            continue;
                        }
                        if (dataStorage.isDataForMobRecorded(entityId, null)) {
                            NeocortexSynapse synapse = MatriarchDataStorage.getDataForMob(entityId,null);
                            if (synapse == null){
                                return 1;
                            }
                            int hordeSize = synapse.getHordeSize();
                            List<String> ids = new ArrayList<>();
                            Womb womb = new Womb(Sentities.RECONSTRUCTOR.get(), serverLevel);
                            for (int e = 0; e < hordeSize; e++) {
                                String[] mobs = MatriarchDataStorage.chooseLists(synapse, MatriarchDataStorage.TYPE.ATTRIBUTES);
                                if (mobs == null || mobs.length < 1) {
                                    player.displayClientMessage(Component.literal("§cInvalid mob data from decision!"), false);
                                    continue;
                                }
                                womb.addMutation(mobs[0]);
                                ids.add(mobs[0]);
                            }
                            womb.tickEmerging();
                            womb.setPos(player.getX() + 0.5, player.getY(), player.getZ() + 0.5);

                            serverLevel.addFreshEntity(womb);
                            player.displayClientMessage(Component.literal(
                                    "§7Selected Attributes: §f"
                            ), false);
                            for (String string : ids){
                                player.displayClientMessage(Component.literal("§7"+ string +" §f"),false);
                            }
                            break;

                        }
                    }

                    if (!foundMatriarch) {
                        player.displayClientMessage(Component.literal(
                                "§cNo valid Matriarchs found nearby!"
                        ), false);
                    }

                    return 1;
                })
                .requires(s -> s.hasPermission(1)));

    }

    public static void summonVerva(String mobId,int variant,ServerLevel serverLevel,int e,int hordeSize,Player player,BlockPos basePos){

        // Create the entity
        Verwa verwa = new Verwa(Sentities.VERVA.get(), serverLevel);
        verwa.setStoredMob(mobId);
        verwa.setStoredVar(variant);
        verwa.tickEmerging();

        // ✅ Spread them around the Matriarch
        double angle = 2 * Math.PI * e / hordeSize;
        double radius = 2 + player.getRandom().nextDouble() * 8;
        int xOffset = (int) (Math.cos(angle) * radius);
        int zOffset = (int) (Math.sin(angle) * radius);

        BlockPos spawnPos = basePos.offset(xOffset, 0, zOffset);
        verwa.setPos(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5);

        // Add to world
        serverLevel.addFreshEntity(verwa);
        player.displayClientMessage(Component.literal(
                "§7Selected Mob: §f" + mobId + " (Variant: " + variant + ")"
        ), false);
    }
    public static void summonOrganoid(String mobId,int variant,ServerLevel serverLevel,int e,int hordeSize,Player player,BlockPos basePos){
        EntityType<?> type = ForgeRegistries.ENTITY_TYPES.getValue(new ResourceLocation(mobId));
        if (type == null){
            return;
        }
        Entity entity = type.create(serverLevel);
        if (entity == null){
            return;
        }
        if (entity instanceof Organoid organoid){
            organoid.tickEmerging();
        }
        if (entity instanceof VariantKeeper keeper){
            keeper.setVariant(variant);
        }

        double angle = 2 * Math.PI * e / hordeSize;
        double radius = 2 + player.getRandom().nextDouble() * 4;
        int xOffset = (int) (Math.cos(angle) * radius);
        int zOffset = (int) (Math.sin(angle) * radius);

        BlockPos spawnPos = basePos.offset(xOffset, 0, zOffset);
        entity.setPos(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5);
        serverLevel.addFreshEntity(entity);
        player.displayClientMessage(Component.literal(
                "§7Selected Mob: §f" + mobId + " (Variant: " + variant + ")"
        ), false);
    }
}
