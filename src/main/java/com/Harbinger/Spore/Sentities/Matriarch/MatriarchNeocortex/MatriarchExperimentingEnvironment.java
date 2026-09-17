package com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex;

import com.Harbinger.Spore.Core.MatriarchConfig;
import com.Harbinger.Spore.ExtremelySusThings.MatriarchDataStorage;
import com.Harbinger.Spore.ExtremelySusThings.Utilities;
import com.Harbinger.Spore.Sentities.VariantKeeper;
import com.Harbinger.Spore.sEvents.MatriarchEventsReader;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.server.ServerLifecycleHooks;

import java.util.*;

public class MatriarchExperimentingEnvironment {
    private final RandomSource randomSource = RandomSource.create();
    private final BlockPos blockPos;
    private final String entityIds;
    private final UUID uuid;
    private final AABB aabb;
    private final net.minecraft.resources.ResourceKey<Level> dimension;
    private final String[][] basicMobs;
    private final String[][] evolvedMobs;
    private final String[][] extremeMobs;
    private final String[][] organoidsMobs;
    private final String[][] flyingMobs;
    private final String[][] waterMobs;
    private final String[][] rangedMobs;
    private final String[][] supportMobs;
    private final String[][] debuffMobs;
    private final String[][] fireUsers;
    private final String[][] unusualUsers;
    private final Map<String[],Float> rewardMap = new HashMap<>();
    private final List<String[]> discardList = new ArrayList<>();
    private final List<String> effectIds = new ArrayList<>();
    private int totalExperiments = 0;
    private int mobsSummoned = 0;
    private int threatLevel = 0;
    private int tick;
    private boolean shouldDie = false;
    private int sampleSize = 0;

    public MatriarchExperimentingEnvironment(net.minecraft.resources.ResourceKey<Level> dimension,
                                             BlockPos blockPos, String entityIds, UUID uuid) {
        this.blockPos = blockPos;
        this.entityIds = entityIds;
        this.uuid = uuid;
        this.dimension = dimension;
        this.aabb = new AABB(blockPos.getX()-48,-64,blockPos.getZ()-48,blockPos.getX()+48,384,blockPos.getZ()+48);
        basicMobs = unpackData(MatriarchConfig.SERVER.basic.get());
        evolvedMobs = unpackData(MatriarchConfig.SERVER.advanced.get());
        extremeMobs = unpackData(MatriarchConfig.SERVER.extreme.get());
        organoidsMobs = unpackData(MatriarchConfig.SERVER.organoids.get());
        flyingMobs = unpackData(MatriarchConfig.SERVER.flying.get());
        waterMobs = unpackData(MatriarchConfig.SERVER.water_users.get());
        rangedMobs = unpackData(MatriarchConfig.SERVER.ranged_users.get());
        supportMobs = unpackData(MatriarchConfig.SERVER.support_buffs.get());
        debuffMobs = unpackData(MatriarchConfig.SERVER.support_debuffs.get());
        fireUsers = unpackData(MatriarchConfig.SERVER.fire_users.get());
        unusualUsers = unpackData(MatriarchConfig.SERVER.unusual_users.get());
    }

    public MatriarchExperimentingEnvironment(net.minecraft.resources.ResourceKey<Level> dimension,
                                             BlockPos blockPos, String entityIds) {
        this.blockPos = blockPos;
        this.entityIds = entityIds;
        this.aabb = new AABB(blockPos.getX()-48,-64,blockPos.getZ()-48,blockPos.getX()+48,384,blockPos.getZ()+48);
        this.uuid = UUID.randomUUID();
        this.dimension = dimension;
        basicMobs = unpackData(MatriarchConfig.SERVER.basic.get());
        evolvedMobs = unpackData(MatriarchConfig.SERVER.advanced.get());
        extremeMobs = unpackData(MatriarchConfig.SERVER.extreme.get());
        organoidsMobs = unpackData(MatriarchConfig.SERVER.organoids.get());
        flyingMobs = unpackData(MatriarchConfig.SERVER.flying.get());
        waterMobs = unpackData(MatriarchConfig.SERVER.water_users.get());
        rangedMobs = unpackData(MatriarchConfig.SERVER.ranged_users.get());
        supportMobs = unpackData(MatriarchConfig.SERVER.support_buffs.get());
        debuffMobs = unpackData(MatriarchConfig.SERVER.support_debuffs.get());
        fireUsers = unpackData(MatriarchConfig.SERVER.fire_users.get());
        unusualUsers = unpackData(MatriarchConfig.SERVER.unusual_users.get());
        sampleSize = getEntitiesInAABB().size();
    }

    public ServerLevel getDimension() {
        return ServerLifecycleHooks.getCurrentServer().getLevel(dimension);
    }

    public BlockPos getBlockPos() { return blockPos; }
    public String getEntityIds() { return entityIds; }
    public UUID getUuid() { return uuid; }
    public int getTotalExperiments() { return totalExperiments; }
    public boolean shouldDie(){return shouldDie;}
    public void setShouldDie(boolean var){shouldDie = var;}
    public void setEffectIds(String string){
        effectIds.add(string);
    }
    public void lowerSampleSize(){
        sampleSize--;
    }

    public List<String> getEffectIds(){
        return effectIds;
    }
    public void tick(){
        tick++;
        if (tick % 200 == 0){
            List<LivingEntity> entities = getEntitiesInAABB();
            if (entities.isEmpty()){
                if (sampleSize-- <= 0){
                    finishTesting();
                }
            }else {
                for (LivingEntity living : entities){
                    if (!living.isAlive()){
                        return;
                    }
                    if (noInfected(living)){
                        return;
                    }
                    Vec3 vec3 = Utilities.generatePositionAway(living.position(),8);
                    int amount = 2 + threatLevel;
                    for (int i = 0;i<amount;i++){
                        String[] mobData = getFinalValues(living);
                        if (mobData != null) {
                            summonMob(mobData, vec3);
                        }
                    }
                }
                threatLevel++;
            }
        }
    }
    public void despawnRemainingForces(){
        if (discardList.isEmpty()){
            return;
        }
        List<Entity> entities = getDimension().getEntities(null,aabb);
        for (Entity entity : entities){
            int var = -1;
            String id = entity.getEncodeId();
            if (entity instanceof VariantKeeper variantKeeper){
                var = variantKeeper.getTypeVariant();
            }
            if (id == null){
                continue;
            }
            for (String[] sampleSize : discardList){
                int variant = Integer.parseInt(sampleSize[1]);
                if (id.equals(sampleSize[0]) && var == variant){
                    entity.remove(Entity.RemovalReason.DISCARDED);
                }
            }

        }
    }
    public boolean noInfected(LivingEntity living){
        AABB aabb1 = living.getBoundingBox().inflate(6,1,6);
        List<Entity> entities = getDimension().getEntities(living,aabb1,entity -> {return entity.getType().is(MatriarchEventsReader.INFECTED);});
        return !entities.isEmpty();
    }

    public List<LivingEntity> getEntitiesInAABB() {
        List<LivingEntity> result = new ArrayList<>();
        ServerLevel level = getDimension();

        if (level == null) {
            return result;
        }

        List<Entity> entities = level.getEntities(null, aabb);

        for (Entity entity : entities) {
            if (entity instanceof LivingEntity living) {
                String entityId = living.getEncodeId();
                if (entityId != null && entityId.equals(this.entityIds)) {
                    result.add(living);
                }
            }
        }

        return result;
    }

    public void finishTesting(){
        setShouldDie(true);
        ServerLevel level = getDimension();
        if (level == null) {
            System.err.println("Dimension is null in finishTesting!");
            return;
        }

        int reward = rewardMap.size();
        List<String[]> values = getBestMobs(Math.min(threatLevel+2, reward));
        List<String> EffectiveMobs = new ArrayList<>();
        List<String> EffectiveOrganoids = new ArrayList<>();

        for (String[] strings : values){
            if (strings.length < 3){
                return;
            }
            boolean regular = true;
            for (String[] organoid : organoidsMobs){
                if (organoid.length >= 2 && strings[0].equals(organoid[0]) && strings[1].equals(organoid[1])){
                    EffectiveOrganoids.add(strings[0]+"|"+strings[1]+"|"+ strings[2]);
                    regular = false;
                    break;
                }
            }
            if (regular){
                EffectiveMobs.add(strings[0]+"|"+strings[1]+"|"+ strings[2]);
            }
        }
        int hordeSize = 1;
        if (mobsSummoned > 0) {
            hordeSize = Math.abs(totalExperiments / mobsSummoned);
            hordeSize = Math.max(1, Math.min(7, hordeSize));
        }

        NeocortexSynapse neocortexSynapse = new NeocortexSynapse(
                Math.abs(hordeSize),
                null,
                getEntityIds());
        neocortexSynapse.setEffectiveOrganoids(EffectiveOrganoids);
        neocortexSynapse.setEffectiveMobs(EffectiveMobs);
        List<String> attributes = new ArrayList<>();
        for (int i = 0;i<threatLevel;i++){
            if (effectIds.isEmpty()){
                break;
            }else {
                attributes.add(effectIds.get(randomSource.nextInt(effectIds.size())));
            }
        }
        neocortexSynapse.setEffectiveAttributes(attributes);
        neocortexSynapse.setDangerLevel(threatLevel);
        MatriarchDataStorage.InstallSynapse(getDimension(),neocortexSynapse);
        despawnRemainingForces();
    }

    public List<String[]> findMobsInBothCategories(String[][] category1, String[][] category2) {
        List<String[]> result = new ArrayList<>();

        if (category1 == null || category2 == null) {
            return result;
        }

        Set<String> category1Set = new HashSet<>();
        for (String[] mobData : category1) {
            if (mobData.length >= 2) {
                category1Set.add(mobData[0] + "|" + mobData[1]);
            }
        }
        for (String[] mobData : category2) {
            if (mobData.length >= 2) {
                String key = mobData[0] + "|" + mobData[1];
                if (category1Set.contains(key)) {
                    result.add(mobData);
                }
            }
        }
        if (result.isEmpty()){
            int amount = category1.length;
            if (amount > 0) {
                result.add(category1[randomSource.nextInt(amount)]);
            }
        }
        return result;
    }

    public String[] getRandomMobInBothCategories(String[][] category1, String[][] category2) {
        List<String[]> mobs = findMobsInBothCategories(category1, category2);
        if (mobs.isEmpty()) {
            return null;
        }
        return mobs.get(randomSource.nextInt(mobs.size()));
    }

    public String[] getFinalValues(LivingEntity living){
        String[][] category = Math.random() < 0.5f ? getMainCategory() : organoidsMobs;

        if (category == null || category.length == 0) {
            return null;
        }
        if (Math.random() < 0.2f){
            NeocortexSynapse synapse = MatriarchDataStorage.getRandomSynapse();
            if (synapse != null){
                List<String> mobs = synapse.getEffectiveMobs();
                List<String> organ = synapse.getEffectiveOrganoids();
                if (!mobs.isEmpty() && Math.random() < 0.75){
                    String mob = mobs.get(randomSource.nextInt(mobs.size()));
                    return mob.split("\\|");
                }else {
                    if (!organ.isEmpty()){
                        String mob = organ.get(randomSource.nextInt(organ.size()));
                        return mob.split("\\|");
                    }
                }
            }
        }

        if (living.isInWater()){
            return getRandomMobInBothCategories(waterMobs, category);
        }
        if (!living.onGround() && !living.isInWater()){
            return Math.random() < 0.5f ? getRandomMobInBothCategories(flyingMobs, category) : getRandomMobInBothCategories(rangedMobs, category);
        }

        if (threatLevel > 2 && Math.random() < 0.3 && unusualUsers.length > 0){
            return unusualUsers[randomSource.nextInt(unusualUsers.length)];
        }

        double rand = Math.random();
        if (rand < 0.25f) {
            return category[randomSource.nextInt(category.length)];
        } else if (rand < 0.5f) {
            return getRandomMobInBothCategories(getMainCategory(), supportMobs);
        } else if (rand < 0.75f) {
            return getRandomMobInBothCategories(getMainCategory(), rangedMobs);
        } else {
            return getRandomMobInBothCategories(getMainCategory(), fireUsers);
        }
    }

    public String[][] getMainCategory(){
        if (threatLevel <= 0){
            return basicMobs;
        }
        return Math.random() < 0.1 * threatLevel ? extremeMobs : evolvedMobs;
    }

    protected void summonMob(String[] ids, Vec3 pos) {
        if (ids == null || ids.length < 2) {
            return;
        }

        mobsSummoned++;
        String id = ids[0];
        ResourceLocation location = new ResourceLocation(id);
        int var;
        try {
            var = Integer.parseInt(ids[1]);
        } catch (NumberFormatException e) {
            var = -1;
        }
        ServerLevel serverLevel = getDimension();

        if (serverLevel == null) {
            return;
        }

        EntityType<?> type = ForgeRegistries.ENTITY_TYPES.getValue(location);
        if (type == null) {
            return;
        }

        // Find a valid spawn position using ray tracing
        Vec3 spawnPos = findValidSpawnPosition(serverLevel, pos);
        if (spawnPos == null) {
            return; // No valid position found
        }

        Entity summoned = type.create(serverLevel);
        if (!(summoned instanceof Mob mob)) {
            return;
        }

        mob.moveTo(spawnPos.x, spawnPos.y, spawnPos.z,
                serverLevel.random.nextFloat() * 360f, 0f);

        mob.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(mob.blockPosition()),
                MobSpawnType.REINFORCEMENT, null, null);

        if (var != -1 && mob instanceof VariantKeeper keeper) {
            keeper.setVariant(var);
        }

        serverLevel.addFreshEntity(mob);

        if (!rewardMap.containsKey(ids)) {
            rewardMap.put(ids, 0f);
            discardList.add(new String[]{ids[0], ids[1]});
        }
    }

    private Vec3 findValidSpawnPosition(ServerLevel level, Vec3 targetPos) {
        // Configuration
        final int MAX_ATTEMPTS = 20;
        final double MIN_DISTANCE = 3.0;
        final double MAX_DISTANCE = 12.0;
        final double RAY_STEP = 0.5;

        for (int attempt = 0; attempt < MAX_ATTEMPTS; attempt++) {
            // Pick a random position in a ring around the target
            double angle = level.random.nextDouble() * Math.PI * 2;
            double distance = MIN_DISTANCE + level.random.nextDouble() * (MAX_DISTANCE - MIN_DISTANCE);

            double x = targetPos.x + Math.cos(angle) * distance;
            double z = targetPos.z + Math.sin(angle) * distance;

            // Find the ground level at this position
            BlockPos checkPos = new BlockPos((int) x, (int) targetPos.y + 3, (int) z);
            Vec3 candidatePos = findGroundPosition(level, checkPos);

            if (candidatePos == null) {
                continue;
            }

            // Check if the mob can path to the target from here
            if (hasPathToTarget(level, candidatePos, targetPos)) {
                return candidatePos;
            }
        }

        // Fallback: try to spawn as close as possible with clear line of sight
        return findFallbackPosition(level, targetPos);
    }

    private Vec3 findGroundPosition(ServerLevel level, BlockPos start) {
        BlockPos.MutableBlockPos mutable = start.mutable();

        // Scan down for solid ground
        for (int y = 0; y < 8; y++) {
            mutable.setY(start.getY() - y);

            if (!level.isEmptyBlock(mutable) && level.getBlockState(mutable).isSolid()) {
                // Found ground, spawn one block above
                BlockPos above = mutable.above();
                if (level.isEmptyBlock(above) && level.isEmptyBlock(above.above())) {
                    return new Vec3(
                            mutable.getX() + 0.5,
                            above.getY(),
                            mutable.getZ() + 0.5
                    );
                }
            }
        }

        return null;
    }

    private boolean hasPathToTarget(ServerLevel level, Vec3 start, Vec3 target) {
        // First, ray trace to check for solid obstructions
        Vec3 direction = target.subtract(start).normalize();
        double totalDistance = start.distanceTo(target);
        double step = 0.5;

        int solidBlocksHit = 0;

        for (double d = step; d < totalDistance - step; d += step) {
            Vec3 checkPoint = start.add(direction.scale(d));
            BlockPos blockPos = new BlockPos(
                    (int) Math.floor(checkPoint.x),
                    (int) Math.floor(checkPoint.y),
                    (int) Math.floor(checkPoint.z)
            );

            if (!level.isEmptyBlock(blockPos) && level.getBlockState(blockPos).isSolid()) {
                solidBlocksHit++;
                // Allow small obstructions (mobs can step up 1 block)
                if (solidBlocksHit > 2) {
                    return false;
                }
            } else {
                // Reset counter on open air (allows stairs/slopes)
                solidBlocksHit = 0;
            }
        }

        return true;
    }

    private Vec3 findFallbackPosition(ServerLevel level, Vec3 targetPos) {
        int[][] offsets = {
                {1, 0}, {-1, 0}, {0, 1}, {0, -1},
                {1, 1}, {1, -1}, {-1, 1}, {-1, -1}
        };

        List<int[]> shuffled = new ArrayList<>(Arrays.asList(offsets));
        Collections.shuffle(shuffled, new Random(level.random.nextLong()));

        for (int[] offset : shuffled) {
            for (int dist = 2; dist <= 6; dist++) {
                double x = targetPos.x + offset[0] * dist;
                double z = targetPos.z + offset[1] * dist;

                BlockPos checkPos = new BlockPos((int) x, (int) targetPos.y + 2, (int) z);
                Vec3 groundPos = findGroundPosition(level, checkPos);

                if (groundPos != null && hasPathToTarget(level, groundPos, targetPos)) {
                    return groundPos;
                }
            }
        }

        return null;
    }

    public Collection<String[]> getStoredMobs(){
        return rewardMap.keySet();
    }

    public String[] compareMobToData(LivingEntity entity){
        Collection<String[]> collection = getStoredMobs();
        int var = -1;
        if (entity instanceof VariantKeeper keeper){
            var = keeper.getTypeVariant();
        }
        String id = entity.getEncodeId();
        if (id == null){
            return null;
        }
        for (String[] strings : collection){
            if (strings.length < 2) continue;
            int variant = Integer.parseInt(strings[1]);
            if (strings[0].equals(id) && var == variant){
                return strings;
            }
        }
        return null;
    }

    public void rewardSupportMobs(){
        rewardMechanicsMobs(supportMobs);
    }
    public void rewardToxicMobs(){
        rewardMechanicsMobs(debuffMobs);
    }
    public void rewardFireMobs(){
        rewardMechanicsMobs(fireUsers);
    }
    public void rewardRangedMobs(){
        rewardMechanicsMobs(rangedMobs);
    }
    public void rewardUnusualMobs(){
        rewardMechanicsMobs(unusualUsers);
    }

    protected void rewardMechanicsMobs(String[][] values){
        Collection<String[]> collection = getStoredMobs();
        for (String[] strings : values){
            if (collection.contains(strings)){
                float currentReward = rewardMap.getOrDefault(strings, 0.5f);
                float newReward = currentReward + 0.1f;
                rewardMap.put(strings, newReward);
            }
        }
    }

    public void punishMob(LivingEntity entity, float ineffectiveness) {
        if (entity == null) return;
        String[] key = compareMobToData(entity);
        if (key == null){
            return;
        }
        float currentReward = rewardMap.getOrDefault(key, 0.5f);
        float newReward = currentReward - ineffectiveness;
        rewardMap.put(key, newReward);
        totalExperiments++;
    }

    public void rewardMob(LivingEntity entity, float effectiveness) {
        if (entity == null) return;
        String[] key = compareMobToData(entity);
        if (key == null){
            return;
        }
        float currentReward = rewardMap.getOrDefault(key, 0.5f);
        float newReward = currentReward + effectiveness;
        rewardMap.put(key, newReward);
        totalExperiments++;
    }

    public List<String[]> getBestMobs(int count) {
        return rewardMap.entrySet().stream()
                .sorted((a, b) -> Float.compare(b.getValue(), a.getValue()))
                .limit(count)
                .map(Map.Entry::getKey)
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }

    // ✅ FIXED: Properly unpack data
    protected String[][] unpackData(List<? extends String> rawData){
        if (rawData == null || rawData.isEmpty()){
            return new String[0][0];
        }

        List<String[]> tempList = new ArrayList<>();
        for (String data : rawData) {
            if (data == null || data.isEmpty()) continue;
            // ✅ Fixed: Use correct delimiter "|"
            String[] parts = data.split("\\|");
            if (parts.length >= 3) {
                tempList.add(new String[]{parts[0].trim(), parts[1].trim(), parts[2].trim()});
            } else if (parts.length == 2) {
                tempList.add(new String[]{parts[0].trim(), parts[1].trim(), "1"});
            } else if (parts.length == 1) {
                tempList.add(new String[]{parts[0].trim(), "-1", "1"});
            }
        }
        return tempList.toArray(new String[0][0]);
    }

    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putUUID("EnvironmentId", uuid);
        tag.putString("EntityIds", entityIds != null ? entityIds : "");
        tag.putLong("BlockPos", blockPos.asLong());
        tag.putString("Dimension", dimension.location().toString());
        tag.putInt("TotalExperiments", totalExperiments);
        tag.putInt("Threat", threatLevel);
        tag.putBoolean("ShouldDie", shouldDie);
        tag.putInt("Sample",sampleSize);

        ListTag rewardList = new ListTag();
        for (Map.Entry<String[], Float> entry : rewardMap.entrySet()) {
            String[] key = entry.getKey();
            if (key.length >= 2) {
                CompoundTag entryTag = new CompoundTag();
                entryTag.putString("MobId", key[0]);
                entryTag.putInt("Variant", Integer.parseInt(key[1]));
                entryTag.putFloat("Reward", entry.getValue());
                rewardList.add(entryTag);
            }
        }
        tag.put("RewardMap", rewardList);
        ListTag attributes = new ListTag();
        for (String s : effectIds){
            CompoundTag entryTag = new CompoundTag();
            entryTag.putString("attribute",s);
            attributes.add(entryTag);
        }
        tag.put("Attributes",attributes);
        return tag;
    }

    public static MatriarchExperimentingEnvironment deserializeNBT(CompoundTag tag) {
        UUID uuid = tag.getUUID("EnvironmentId");
        String entityIds = tag.getString("EntityIds");
        long blockPosLong = tag.getLong("BlockPos");
        BlockPos blockPos = BlockPos.of(blockPosLong);
        ResourceKey<Level> dimKey = ResourceKey.create(
                Registries.DIMENSION,
                new ResourceLocation(tag.getString("Dimension"))
        );
        MatriarchExperimentingEnvironment environment = new MatriarchExperimentingEnvironment(dimKey, blockPos, entityIds, uuid);

        environment.totalExperiments = tag.getInt("TotalExperiments");
        int threat = tag.getInt("Threat");
        boolean shouldDie = tag.getBoolean("ShouldDie");

        ListTag rewardList = tag.getList("RewardMap", 10);
        for (int i = 0; i < rewardList.size(); i++) {
            CompoundTag entryTag = rewardList.getCompound(i);
            String mobId = entryTag.getString("MobId");
            int variant = entryTag.getInt("Variant");
            float reward = entryTag.getFloat("Reward");
            environment.rewardMap.put(new String[]{mobId, String.valueOf(variant)}, reward);
        }
        ListTag attributes = tag.getList("Attributes", 10);
        for (int i = 0; i < attributes.size(); i++) {
            CompoundTag entryTag = attributes.getCompound(i);
            String string = entryTag.getString("attribute");
            environment.setEffectIds(string);
        }
        environment.threatLevel = threat;
        environment.setShouldDie(shouldDie);
        environment.sampleSize = tag.getInt("Sample");
        return environment;
    }
}