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
    private final ResourceKey<Level> dimension;
    private static final String[][] basicMobs = unpackData(MatriarchConfig.SERVER.basic.get());
    private static final String[][] evolvedMobs = unpackData(MatriarchConfig.SERVER.advanced.get());
    private static final String[][] extremeMobs = unpackData(MatriarchConfig.SERVER.extreme.get());
    private static final String[][] organoidsMobs = unpackData(MatriarchConfig.SERVER.organoids.get());
    private static final String[][] flyingMobs = unpackData(MatriarchConfig.SERVER.flying.get());
    private static final String[][] waterMobs = unpackData(MatriarchConfig.SERVER.water_users.get());
    private static final String[][] rangedMobs = unpackData(MatriarchConfig.SERVER.ranged_users.get());
    private static final String[][] supportMobs = unpackData(MatriarchConfig.SERVER.support_buffs.get());
    private static final String[][] debuffMobs = unpackData(MatriarchConfig.SERVER.support_debuffs.get());
    private static final String[][] fireUsers = unpackData(MatriarchConfig.SERVER.fire_users.get());
    private static final String[][] unusualUsers = unpackData(MatriarchConfig.SERVER.unusual_users.get());

    private final Map<String, Float> rewardMap = new HashMap<>();

    private final Map<String, String> costLookup = new HashMap<>();
    private final List<String> attributes = new ArrayList<>();

    private int hordeSize = 2;
    private boolean changes = false;
    private int tick = 0;

    public PlayerTracker(UUID uuid, ResourceKey<Level> dimension) {
        this.uuid = uuid;
        this.dimension = dimension;
        buildCostLookup();
    }
    public void clearData(){
        rewardMap.clear();
        costLookup.clear();
        attributes.clear();
    }

    private void buildCostLookup() {
        String[][][] allLists = {
                basicMobs, evolvedMobs, extremeMobs, organoidsMobs,
                flyingMobs, waterMobs, rangedMobs, supportMobs,
                debuffMobs, fireUsers, unusualUsers
        };
        for (String[][] list : allLists) {
            for (String[] entry : list) {
                if (entry.length >= 3) {
                    costLookup.put(makeKey(entry[0], Integer.parseInt(entry[1])), entry[2]);
                }
            }
        }
    }
    public void addAttribute(String string){
        if (attributes.size() >= hordeSize) {
            attributes.remove(0);
        }
        attributes.add(string);
    }

    private static String makeKey(String id, int variant) {
        return id + "|" + variant;
    }

    private static String[] parseKey(String key) {
        int idx = key.lastIndexOf('|');
        if (idx <= 0) return null;
        return new String[]{key.substring(0, idx), key.substring(idx + 1)};
    }

    protected static String[][] unpackData(List<? extends String> rawData) {
        if (rawData == null || rawData.isEmpty()) {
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

    public boolean containsMob(LivingEntity living) {
        String id = living.getEncodeId();
        int e = living instanceof VariantKeeper keeper  && !keeper.isSkinOnly() ? keeper.getTypeVariant() : -1;
        if (id == null) {
            return false;
        }
        return readList(basicMobs, id, e)
                || readList(evolvedMobs, id, e)
                || readList(extremeMobs, id, e)
                || readList(organoidsMobs, id, e)
                || readList(unusualUsers, id, e)
                || readList(flyingMobs, id, e)
                || readList(waterMobs, id, e)
                || readList(rangedMobs, id, e)
                || readList(supportMobs, id, e)
                || readList(debuffMobs, id, e)
                || readList(fireUsers, id, e);
    }

    protected boolean readList(String[][] values, String id, int var) {
        for (String[] parts : values) {
            if (parts.length >= 3 && parts[0].equals(id) && Integer.parseInt(parts[1]) == var) {
                return true;
            }
        }
        return false;
    }

    public UUID getUuid() {
        return uuid;
    }

    public ServerLevel getDimension() {
        return ServerLifecycleHooks.getCurrentServer().getLevel(dimension);
    }

    public void tick() {
        tick++;
        if (changes) {
            uploadDataToMemory();
        }
        if (tick >= 450){
            removeHordeSize();
        }
    }

    public void uploadDataToMemory() {
        List<String> effectiveMobs = new ArrayList<>();
        List<String> effectiveOrganoids = new ArrayList<>();
        MatriarchDataStorage dataStorage = MatriarchDataStorage.getDataLocation(getDimension());
        List<String[]> values = getBestMobs();

        for (String[] strings : values) {
            if (strings.length < 2) {
                continue;
            }
            boolean regular = true;
            for (String[] organoid : organoidsMobs) {
                if (organoid.length >= 2
                        && strings[0].equals(organoid[0])
                        && strings[1].equals(organoid[1])) {
                    String cost = strings.length >= 3 ? strings[2] : "1";
                    effectiveOrganoids.add(strings[0] + "|" + strings[1] + "|" + cost);
                    regular = false;
                    break;
                }
            }
            if (regular) {
                String cost = strings.length >= 3 ? strings[2] : "1";
                effectiveMobs.add(strings[0] + "|" + strings[1] + "|" + cost);
            }
        }
        if (effectiveMobs.isEmpty()){
            return;
        }

        if (dataStorage.isDataForMobRecorded(null, getUuid())) {
            dataStorage.modifyExistingSynapse(uuid, hordeSize, effectiveMobs, effectiveOrganoids,attributes);
        } else {
            NeocortexSynapse neocortexSynapse = new NeocortexSynapse(hordeSize, uuid, null);
            neocortexSynapse.setCalamityTier(hordeSize >= 8);
            neocortexSynapse.setEffectiveMobs(effectiveMobs);
            neocortexSynapse.setEffectiveOrganoids(effectiveOrganoids);
            neocortexSynapse.setEffectiveAttributes(attributes);
            MatriarchDataStorage.InstallSynapse(getDimension(), neocortexSynapse);
        }
        changes = false;
    }

    public void rewardFlyingMobs() {
        rewardMechanicsMobs(flyingMobs);
    }

    public void rewardWaterMobs() {
        rewardMechanicsMobs(waterMobs);
    }

    public void rewardSupportMobs() {
        rewardMechanicsMobs(supportMobs);
    }

    public void rewardToxicMobs() {
        rewardMechanicsMobs(debuffMobs);
    }

    public void rewardFireMobs() {
        rewardMechanicsMobs(fireUsers);
    }

    public void rewardRangedMobs() {
        rewardMechanicsMobs(rangedMobs);
    }

    public void rewardUnusualMobs() {
        rewardMechanicsMobs(unusualUsers);
    }

    public Collection<String[]> getStoredMobs() {
        List<String[]> list = new ArrayList<>();
        for (String key : rewardMap.keySet()) {
            String[] parts = parseKey(key);
            if (parts != null) {
                list.add(parts);
            }
        }
        return list;
    }

    protected void rewardMechanicsMobs(String[][] values) {
        for (String[] strings : values) {
            if (strings.length < 2) continue;
            int variant;
            try {
                variant = Integer.parseInt(strings[1]);
            } catch (NumberFormatException e) {
                continue;
            }
            String key = makeKey(strings[0], variant);
            if (rewardMap.containsKey(key)) {
                float currentReward = rewardMap.getOrDefault(key, 0.5f);
                float newReward = Math.min(10f, currentReward + 0.1f); // cap to prevent runaway
                rewardMap.put(key, newReward);
            }
        }
        changes = true;
    }

    public void addHordeSize() {
        if (hordeSize < 10) {
            hordeSize++;
        }
        changes = true;
    }

    public void maxHorde() {
        hordeSize = 10;
        changes = true;
    }

    public void removeHordeSize() {
        if (hordeSize > 2) {
            hordeSize--;
        }
        changes = true;
    }

    public int getHordeSize() {
        return hordeSize;
    }

    public void punishMob(LivingEntity entity,float val) {
        if (entity == null) return;
        String key = compareMobToData(entity);
        if (key == null) {
            if (containsMob(entity)) {
                String id = entity.getEncodeId();
                if (id == null) return;
                int i = entity instanceof VariantKeeper keeper && !keeper.isSkinOnly() ? keeper.getTypeVariant() : -1;
                rewardMap.put(makeKey(id, i), 0.5f);
                changes = true;
            }
            return;
        }
        float currentReward = rewardMap.getOrDefault(key, 0.5f);
        float newReward = Math.max(0f, currentReward - val); // floor at 0
        rewardMap.put(key, newReward);
        changes = true;
    }

    public void rewardMob(LivingEntity entity, float effectiveness) {
        if (entity == null) return;
        String key = compareMobToData(entity);
        if (key == null) {
            if (containsMob(entity)) {
                String id = entity.getEncodeId();
                if (id == null) return;
                int i = entity instanceof VariantKeeper keeper && !keeper.isSkinOnly() ? keeper.getTypeVariant() : -1;
                rewardMap.put(makeKey(id, i), 0.5f);
                changes = true;
            }
            return;
        }
        float currentReward = rewardMap.getOrDefault(key, 0.5f);
        float newReward = Math.min(10f, currentReward + effectiveness); // cap
        rewardMap.put(key, newReward);
        changes = true;
    }

    public String compareMobToData(LivingEntity entity) {
        int var = entity instanceof VariantKeeper keeper && !keeper.isSkinOnly() ? keeper.getTypeVariant() : -1;
        String id = entity.getEncodeId();
        if (id == null) return null;
        String key = makeKey(id, var);
        return rewardMap.containsKey(key) ? key : null;
    }


    public List<String[]> getBestMobs() {
        List<String[]> result = new ArrayList<>();
        rewardMap.entrySet().stream()
                .sorted((a, b) -> Float.compare(b.getValue(), a.getValue()))
                .limit(hordeSize)
                .forEach(entry -> {
                    String[] parts = parseKey(entry.getKey());
                    if (parts == null) return;
                    String cost = costLookup.getOrDefault(entry.getKey(), "1");
                    result.add(new String[]{parts[0], parts[1], cost});
                });
        return result;
    }

    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putUUID("EnvironmentId", uuid);
        tag.putString("Dimension", dimension.location().toString());
        tag.putInt("Horde", hordeSize);
        tag.putBoolean("Changes", changes);
        tag.putInt("Tick",tick);
        ListTag rewardList = new ListTag();
        for (Map.Entry<String, Float> entry : rewardMap.entrySet()) {
            String[] key = parseKey(entry.getKey());
            if (key == null) continue;
            CompoundTag entryTag = new CompoundTag();
            entryTag.putString("MobId", key[0]);
            entryTag.putInt("Variant", Integer.parseInt(key[1]));
            entryTag.putFloat("Reward", entry.getValue());
            rewardList.add(entryTag);
        }
        tag.put("RewardMap", rewardList);
        ListTag attributeList = new ListTag();
        for (String string : attributes){
            CompoundTag entryTag = new CompoundTag();
            entryTag.putString("AttributeId", string);
            attributeList.add(entryTag);
        }
        tag.put("AttributeList", attributeList);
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
        int tick = tag.getInt("Tick");
        PlayerTracker environment = new PlayerTracker(uuid, dimKey);
        environment.hordeSize = e;
        environment.changes = changes;
        environment.tick = tick;

        ListTag rewardList = tag.getList("RewardMap", 10);
        for (int i = 0; i < rewardList.size(); i++) {
            CompoundTag entryTag = rewardList.getCompound(i);
            String mobId = entryTag.getString("MobId");
            int variant = entryTag.getInt("Variant");
            float reward = entryTag.getFloat("Reward");
            environment.rewardMap.put(makeKey(mobId, variant), reward);
        }
        ListTag attributeList = tag.getList("AttributeList", 10);
        for (int i = 0; i < attributeList.size(); i++) {
            CompoundTag entryTag = attributeList.getCompound(i);
            environment.attributes.add(entryTag.getString("AttributeId"));
        }
        return environment;
    }
}