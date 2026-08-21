package com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeuralNetworks;


import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.FloatTag;
import net.minecraft.nbt.ListTag;

import java.util.UUID;

public class NetworkDecision {
    private final UUID decisionId;
    private final LowerNeuralNetwork.NetworkType type;
    private final float output;
    private final float[] activationPattern;
    private final UUID synapseId;
    private final String entityId;
    private final UUID primaryNeuronId;
    private final UUID secondaryNeuronId;
    private final int primaryPriority;
    private final int secondaryPriority;
    private final long timestamp;
    private String[] selectedData;
    private boolean successful = false;
    private float effectiveness = 0.0f;
    private boolean resolved = false;
    private int tick;
    
    public NetworkDecision(UUID decisionId, LowerNeuralNetwork.NetworkType type, float output,
                          float[] activationPattern, UUID synapseId, String entityId,
                          UUID primaryNeuronId, UUID secondaryNeuronId,
                          int primaryPriority, int secondaryPriority, long timestamp) {
        this.decisionId = decisionId;
        this.type = type;
        this.output = output;
        this.activationPattern = activationPattern.clone();
        this.synapseId = synapseId;
        this.entityId = entityId;
        this.primaryNeuronId = primaryNeuronId;
        this.secondaryNeuronId = secondaryNeuronId;
        this.primaryPriority = primaryPriority;
        this.secondaryPriority = secondaryPriority;
        this.timestamp = timestamp;
    }
    public UUID getUUID(){
        return decisionId;
    }
    
    public void setSelectedData(String[] data) {
        this.selectedData = data;
    }
    
    public void setSuccessful(boolean successful) {
        this.successful = successful;
        this.resolved = true;
    }
    public void tickDecision(){
        tick++;
    }
    public boolean shouldDie(){return tick > 600;}
    
    public void setEffectiveness(float effectiveness) {
        this.effectiveness = effectiveness;
    }

    public UUID getDecisionId() { return decisionId; }
    public LowerNeuralNetwork.NetworkType getType() { return type; }
    public float getOutput() { return output; }
    public float[] getActivationPattern() { return activationPattern.clone(); }
    public UUID getSynapseId() { return synapseId; }
    public String getEntityId() { return entityId; }
    public UUID getPrimaryNeuronId() { return primaryNeuronId; }
    public UUID getSecondaryNeuronId() { return secondaryNeuronId; }
    public int getPrimaryPriority() { return primaryPriority; }
    public int getSecondaryPriority() { return secondaryPriority; }
    public long getTimestamp() { return timestamp; }
    public String[] getSelectedData() { return selectedData; }
    public boolean isSuccessful() { return successful; }
    public float getEffectiveness() { return effectiveness; }
    public boolean isResolved() { return resolved; }
    
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putUUID("DecisionId", decisionId);
        tag.putString("Type", type.name());
        tag.putFloat("Output", output);
        tag.putUUID("SynapseId", synapseId);
        tag.putString("EntityId", entityId != null ? entityId : "");
        
        if (primaryNeuronId != null) {
            tag.putUUID("PrimaryNeuronId", primaryNeuronId);
        }
        if (secondaryNeuronId != null) {
            tag.putUUID("SecondaryNeuronId", secondaryNeuronId);
        }
        
        tag.putInt("PrimaryPriority", primaryPriority);
        tag.putInt("SecondaryPriority", secondaryPriority);
        tag.putLong("Timestamp", timestamp);
        tag.putBoolean("Successful", successful);
        tag.putFloat("Effectiveness", effectiveness);
        tag.putBoolean("Resolved", resolved);
        
        // Save activation pattern
        ListTag patternList = new ListTag();
        for (float val : activationPattern) {
            patternList.add(FloatTag.valueOf(val));
        }
        tag.put("ActivationPattern", patternList);
        
        // Save selected data
        if (selectedData != null) {
            ListTag dataList = new ListTag();
            for (String s : selectedData) {
                CompoundTag dataTag = new CompoundTag();
                dataTag.putString("Data", s);
                dataList.add(dataTag);
            }
            tag.put("SelectedData", dataList);
        }
        
        return tag;
    }
    
    public static NetworkDecision deserializeNBT(CompoundTag tag) {
        UUID decisionId = tag.getUUID("DecisionId");
        LowerNeuralNetwork.NetworkType type = LowerNeuralNetwork.NetworkType.valueOf(tag.getString("Type"));
        float output = tag.getFloat("Output");
        UUID synapseId = tag.getUUID("SynapseId");
        String entityId = tag.getString("EntityId");
        UUID primaryNeuronId = tag.contains("PrimaryNeuronId") ? tag.getUUID("PrimaryNeuronId") : null;
        UUID secondaryNeuronId = tag.contains("SecondaryNeuronId") ? tag.getUUID("SecondaryNeuronId") : null;
        int primaryPriority = tag.getInt("PrimaryPriority");
        int secondaryPriority = tag.getInt("SecondaryPriority");
        long timestamp = tag.getLong("Timestamp");
        
        NetworkDecision decision = new NetworkDecision(
            decisionId, type, output, new float[16],
            synapseId, entityId, primaryNeuronId, secondaryNeuronId,
            primaryPriority, secondaryPriority, timestamp
        );
        
        // Load activation pattern
        ListTag patternList = tag.getList("ActivationPattern", 5);
        for (int i = 0; i < patternList.size() && i < 16; i++) {
            decision.activationPattern[i] = patternList.getFloat(i);
        }
        
        // Load selected data
        ListTag dataList = tag.getList("SelectedData", 10);
        if (!dataList.isEmpty()) {
            String[] data = new String[dataList.size()];
            for (int i = 0; i < dataList.size(); i++) {
                CompoundTag dataTag = dataList.getCompound(i);
                data[i] = dataTag.getString("Data");
            }
            decision.selectedData = data;
        }
        
        decision.successful = tag.getBoolean("Successful");
        decision.effectiveness = tag.getFloat("Effectiveness");
        decision.resolved = tag.getBoolean("Resolved");
        
        return decision;
    }
}