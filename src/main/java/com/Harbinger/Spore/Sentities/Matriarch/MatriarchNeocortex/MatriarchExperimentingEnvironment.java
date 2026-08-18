package com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex;

import com.Harbinger.Spore.Core.MatriarchConfig;
import com.Harbinger.Spore.ExtremelySusThings.MatriarchDataStorage;
import com.Harbinger.Spore.Sentities.VariantKeeper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraftforge.server.ServerLifecycleHooks;

import java.util.*;

public class MatriarchExperimentingEnvironment {
    private final RandomSource randomSource = RandomSource.create();
    private final BlockPos blockPos;
    private final String entityIds;
    private final UUID uuid;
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
    private int totalExperiments = 0;
    private int mobsSummoned = 0;
    private int threatLevel = 0;
    public MatriarchExperimentingEnvironment(net.minecraft.resources.ResourceKey<Level> dimension,
                                                         BlockPos blockPos, String entityIds, UUID uuid) {
        this.blockPos = blockPos;
        this.entityIds = entityIds;
        this.uuid = uuid;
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
    }
    public MatriarchExperimentingEnvironment(net.minecraft.resources.ResourceKey<Level> dimension,
                                                         BlockPos blockPos, String entityIds) {
        this.blockPos = blockPos;
        this.entityIds = entityIds;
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
    }
    public ServerLevel getDimension() {
        return ServerLifecycleHooks.getCurrentServer().getLevel(dimension);
    }
    public BlockPos getBlockPos() { return blockPos; }
    public String getEntityIds() { return entityIds; }
    public UUID getUuid() { return uuid; }
    public int getTotalExperiments() { return totalExperiments; }

    public void tick(){

    }
    public void finishTesting(){
        MatriarchDataStorage dataStorage = MatriarchDataStorage.getDataLocation(getDimension());
        int reward = rewardMap.size();
        List<String[]> values = getBestMobs(Math.min(reward, 6));
        List<String> EffectiveMobs = new ArrayList<>();
        List<String> EffectiveOrganoids = new ArrayList<>();
        for (String[] strings : values){
            if (strings.length <4){
                System.out.print("Error in creating Matriarch Synapse");
                return;
            }
            boolean regular = true;
            for (String[] organoid : organoidsMobs){
                if (Arrays.equals(strings, organoid)){
                    EffectiveOrganoids.add(strings[0]+"|"+strings[1]+"|"+strings[2]+"|");
                    regular = false;
                }
            }
            if (regular){
                EffectiveMobs.add(strings[0]+"|"+strings[1]+"|"+strings[2]+"|");
            }
        }
        NeocortexSynapse neocortexSynapse = new NeocortexSynapse(Math.abs(totalExperiments/mobsSummoned),null,getEntityIds());
        neocortexSynapse.setEffectiveOrganoids(EffectiveOrganoids);
        neocortexSynapse.setEffectiveMobs(EffectiveMobs);
        dataStorage.InstallSynapse(neocortexSynapse);
    }
    protected void summonMob(){
        mobsSummoned++;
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
            int variant =  Integer.parseUnsignedInt(strings[1]);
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

    protected String[][] unpackData(List<? extends String> rawData){
        if (rawData.isEmpty()){
            return new String[][]{};
        }
        int size = rawData.size();
        String[][] val =  new String[3][size];
        for (int i = 0;i<size;i++){
            String[] str = rawData.get(i).split("//|");
            val[i] = str;
        }
        return val;
    }


    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putUUID("EnvironmentId", uuid);
        tag.putString("EntityIds", entityIds != null ? entityIds : "");
        tag.putLong("BlockPos", blockPos.asLong());
        tag.putString("Dimension", dimension.location().toString());
        tag.putInt("TotalExperiments", totalExperiments);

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
        MatriarchExperimentingEnvironment environment = new MatriarchExperimentingEnvironment(dimKey,blockPos, entityIds, uuid);

        environment.totalExperiments = tag.getInt("TotalExperiments");

        ListTag rewardList = tag.getList("RewardMap", 10);
        for (int i = 0; i < rewardList.size(); i++) {
            CompoundTag entryTag = rewardList.getCompound(i);
            String mobId = entryTag.getString("MobId");
            int variant = entryTag.getInt("Variant");
            float reward = entryTag.getFloat("Reward");
            environment.rewardMap.put(new String[]{mobId, String.valueOf(variant)}, reward);
        }
        return environment;
    }
}
