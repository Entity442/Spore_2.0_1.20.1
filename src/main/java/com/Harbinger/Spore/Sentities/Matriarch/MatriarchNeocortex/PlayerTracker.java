package com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex;

import com.Harbinger.Spore.Core.MatriarchConfig;
import com.Harbinger.Spore.ExtremelySusThings.MatriarchDataStorage;
import com.Harbinger.Spore.Sentities.VariantKeeper;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraftforge.server.ServerLifecycleHooks;

import java.util.*;

public class PlayerTracker {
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
    private int hordeSize = 1;
    private boolean changes = false;

    public PlayerTracker(UUID uuid, net.minecraft.resources.ResourceKey<Level> dimension) {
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
    protected String[][] unpackData(List<? extends String> rawData){
        if (rawData == null || rawData.isEmpty()){
            return new String[0][0];
        }

        List<String[]> tempList = new ArrayList<>();
        for (String data : rawData) {
            if (data == null || data.isEmpty()) continue;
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
    public boolean containsMob(LivingEntity living){
        String id = living.getEncodeId();
        int e = living instanceof VariantKeeper keeper ? keeper.getTypeVariant() : -1;
        if (id == null){
            return false;
        }
        if (readList(basicMobs,id,e)){
            return true;
        }else if (readList(evolvedMobs,id,e)){
            return true;
        }else if (readList(extremeMobs,id,e)){
            return true;
        }else if (readList(organoidsMobs,id,e)){
            return true;
        }else return readList(unusualUsers, id, e);
    }

    protected boolean readList(String[][] values ,String id,int var){
        for (String[] parts : values){
            if (parts.length >= 3 && parts[0].equals(id) && Integer.parseInt(parts[1]) == var){
                return true;
            }
        }
        return false;
    }
    public UUID getUuid(){
        return uuid;
    }
    public ServerLevel getDimension() {
        return ServerLifecycleHooks.getCurrentServer().getLevel(dimension);
    }

    public void tick(){
        if (changes){
            uploadDataToMemory();
        }
    }
    public void uploadDataToMemory(){
        List<String> EffectiveMobs = new ArrayList<>();
        List<String> EffectiveOrganoids = new ArrayList<>();
        MatriarchDataStorage dataStorage = MatriarchDataStorage.getDataLocation(getDimension());
        List<String[]> values = getBestMobs();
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
        if (dataStorage.isDataForMobRecorded(null,getUuid())){
            dataStorage.modifyExistingSynapse(uuid,hordeSize,EffectiveMobs,EffectiveOrganoids);
        }else {
            NeocortexSynapse neocortexSynapse = new NeocortexSynapse(hordeSize,uuid,null);
            neocortexSynapse.setEffectiveMobs(EffectiveMobs);
            neocortexSynapse.setEffectiveOrganoids(EffectiveOrganoids);
            MatriarchDataStorage.InstallSynapse(getDimension(),neocortexSynapse);
        }
        changes = false;
    }
    public void rewardFlyingMobs(){
        rewardMechanicsMobs(flyingMobs);
    }
    public void rewardWaterMobs(){
        rewardMechanicsMobs(waterMobs);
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
    public Collection<String[]> getStoredMobs(){
        return rewardMap.keySet();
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
        changes = true;
    }
    public void addHordeSize(){
        if (hordeSize < 10){
            hordeSize++;
        }
        changes = true;
    }
    public void maxHorde(){
        hordeSize = 10;
        changes = true;
    }
    public void removeHordeSize(){
        if (hordeSize > 2){
            hordeSize--;
        }
        changes = true;
    }
    public int getHordeSize(){
        return hordeSize;
    }
    public void punishMob(LivingEntity entity) {
        if (entity == null) return;
        String[] key = compareMobToData(entity);
        if (key == null){
            String id = entity.getEncodeId();
            int i = entity instanceof VariantKeeper keeper ? keeper.getTypeVariant() : -1;
            if (id == null){
                return;
            }
            rewardMap.put(new String[]{id,String.valueOf(i)},0.5f);
            return;
        }
        float currentReward = rewardMap.getOrDefault(key, 0.5f);
        float newReward = currentReward - 0.25f;
        rewardMap.put(key, newReward);
        changes = true;
    }
    public void rewardMob(LivingEntity entity, float effectiveness) {
        if (entity == null) return;
        String[] key = compareMobToData(entity);
        if (key == null){
            String id = entity.getEncodeId();
            int i = entity instanceof VariantKeeper keeper ? keeper.getTypeVariant() : -1;
            if (id == null){
                return;
            }
            rewardMap.put(new String[]{id,String.valueOf(i)},0.5f);
            return;
        }
        float currentReward = rewardMap.getOrDefault(key, 0.5f);
        float newReward = currentReward + effectiveness;
        rewardMap.put(key, newReward);
        changes = true;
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
    public List<String[]> getBestMobs() {
        return rewardMap.entrySet().stream()
                .sorted((a, b) -> Float.compare(b.getValue(), a.getValue()))
                .limit(hordeSize)
                .map(Map.Entry::getKey)
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putUUID("EnvironmentId", uuid);
        tag.putString("Dimension", dimension.location().toString());
        tag.putInt("Horde",hordeSize);
        tag.putBoolean("Changes",changes);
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

    public static PlayerTracker deserializeNBT(CompoundTag tag) {
        UUID uuid = tag.getUUID("EnvironmentId");
        ResourceKey<Level> dimKey = ResourceKey.create(
                Registries.DIMENSION,
                new ResourceLocation(tag.getString("Dimension"))
        );
        int e = tag.getInt("Horde");
        boolean changes = tag.getBoolean("Changes");
        PlayerTracker environment = new PlayerTracker(uuid,dimKey);
        environment.hordeSize = e;
        environment.changes = changes;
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
