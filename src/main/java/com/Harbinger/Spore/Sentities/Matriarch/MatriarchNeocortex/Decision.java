package com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex;

import com.Harbinger.Spore.ExtremelySusThings.MatriarchDataStorage;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;

import java.util.*;

public class Decision {
    protected final UUID uuid;
    protected final UUID synapse;
    protected final String targetId;
    protected final Map<String[],Integer> mobs = new HashMap<>();
    protected int biomassUse = 0;
    protected int life = 30;

    public Decision(UUID uuid, UUID synapse, String targetId) {
        this.uuid = uuid;
        this.synapse = synapse;
        this.targetId = targetId;
    }
    public Decision(UUID synapse, String targetId) {
        this.synapse = synapse;
        this.targetId = targetId;
        this.uuid = UUID.randomUUID();
    }
    public String getTargetId(){
        return targetId;
    }

    public UUID getUuid(){
        return uuid;
    }
    public void addBiomass(int i){
        biomassUse= biomassUse + i;
    }
    public void removeBiomass(int i){
        biomassUse= biomassUse - i;
    }
    public int getBiomassUse(){
        return biomassUse;
    }
    public void tick(){
        life--;
    }

    public int getLife() {
        return life;
    }

    public boolean shouldEnd(){
        return life <= 0;
    }
    public void addMobs(String id,int var,int cost){
        mobs.put(new String[]{id, String.valueOf(var)},cost);
    }
    public Map<String[],Integer> getMobs(){
        return mobs;
    }
    public void changeNeuron(){
        NeocortexSynapse synapse1 = MatriarchDataStorage.getSynapse(synapse);
        NeocortexNeuron neuron = synapse1.getPrimariParent();
        if (neuron != null){
            int val = Math.min(100,getBiomassUse());
            neuron.changeNeuron(val);
            System.out.print("Changed neuron by " + val);
        }else {
            System.out.print("Failed to find neuron");
        }
    }
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putUUID("Id", uuid);
        tag.putUUID("SynapseId", synapse);
        tag.putString("Name",targetId);
        tag.putInt("Biomass", biomassUse);
        tag.putInt("Life", life);
        ListTag rewardList = new ListTag();
        for (Map.Entry<String[], Integer> entry : mobs.entrySet()) {
            String[] key = entry.getKey();
            if (key.length >= 2) {
                CompoundTag entryTag = new CompoundTag();
                entryTag.putString("MobId", key[0]);
                entryTag.putInt("Variant", Integer.parseInt(key[1]));
                entryTag.putInt("Reward", entry.getValue());
                rewardList.add(entryTag);
            }
        }
        tag.put("Mobs", rewardList);
        return tag;
    }

    public static Decision deserializeNBT(CompoundTag tag) {
        UUID uuid = tag.getUUID("Id");
        UUID synapse = tag.getUUID("SynapseId");
        String string = tag.getString("Name");
        int biomass = tag.getInt("Biomass");
        int life = tag.getInt("Life");
        Decision decision = new Decision(uuid,synapse,string);
        decision.life = life;
        decision.biomassUse = biomass;
        ListTag rewardList = tag.getList("RewardMap", 10);
        for (int i = 0; i < rewardList.size(); i++) {
            CompoundTag entryTag = rewardList.getCompound(i);
            String mobId = entryTag.getString("MobId");
            int variant = entryTag.getInt("Variant");
            int reward = entryTag.getInt("Reward");
            decision.mobs.put(new String[]{mobId, String.valueOf(variant)}, reward);
        }
        return decision;
    }
}
