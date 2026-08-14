package com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex;

import com.Harbinger.Spore.ExtremelySusThings.MatriarchDataStorage;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class NeocortexSynapse {
    private final int hordeSize;
    private int dangerLevel;
    private final UUID playerUUID;
    private final String entityId;
    private final UUID uuid;
    private final UUID PrimariParent;
    private final UUID SecondaryParent;
    private final List<String> EffectiveOrganoids = new ArrayList<>();
    private final List<String> EffectiveMobs = new ArrayList<>();
    private final List<String> EffectiveAttributes = new ArrayList<>();

    public NeocortexSynapse(int hordeSize, UUID playerUUID, String entityId, UUID primariParent, UUID secondaryParent, UUID uuid) {
        this.hordeSize = hordeSize;
        this.playerUUID = playerUUID;
        this.entityId = entityId;
        this.PrimariParent = primariParent;
        this.SecondaryParent = secondaryParent;
        this.uuid = uuid;
    }
    public NeocortexSynapse(int hordeSize, UUID playerUUID, String entityId, UUID primariParent, UUID secondaryParent) {
        this.hordeSize = hordeSize;
        this.playerUUID = playerUUID;
        this.entityId = entityId;
        this.PrimariParent = primariParent;
        this.SecondaryParent = secondaryParent;
        this.uuid = UUID.randomUUID();
    }

    public List<String> getEffectiveOrganoids(){
        return EffectiveOrganoids;
    }
    public List<String> getEffectiveMobs(){
        return EffectiveMobs;
    }
    public List<String> getEffectiveAttributes(){
        return EffectiveAttributes;
    }
    public void setEffectiveOrganoids(List<String> val){
        EffectiveOrganoids.clear();
        EffectiveOrganoids.addAll(val);
    }
    public void setEffectiveMobs(List<String> val){
        EffectiveMobs.clear();
        EffectiveMobs.addAll(val);
    }
    public void setEffectiveAttributes(List<String> val){
        EffectiveAttributes.clear();
        EffectiveAttributes.addAll(val);
    }
    public UUID getUuid(){
        return uuid;
    }
    public UUID getPlayerUUID(){
        return playerUUID;
    }
    public String getEntityId(){
        return entityId;
    }
    public NeocortexNeuron getPrimariParent(){
        return MatriarchDataStorage.getNeuron(PrimariParent);
    }
    public NeocortexNeuron getSecondaryParent(){
        return MatriarchDataStorage.getNeuron(SecondaryParent);
    }
    public int getHordeSize(){
        return hordeSize;
    }
    public void setDangerLevel(int i){
        dangerLevel = i;
    }
    public int getDangerLevel(){
        return dangerLevel;
    }
    public boolean shouldSynapseDie(){
        return getPrimariParent() == null || getSecondaryParent() == null || (entityId == null && playerUUID == null);
    }

    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putInt("HordeSize",hordeSize);
        tag.putUUID("SynapseId", uuid);
        if (entityId != null){
            tag.putString("EntityId", entityId);
        }
        if (playerUUID != null){
            tag.putUUID("PlayedUUID", playerUUID);
        }
        tag.putUUID("PrimaryParent",PrimariParent);
        tag.putUUID("SecondaryParent",SecondaryParent);
        ListTag mobData = new ListTag();
        ListTag organoidData = new ListTag();
        ListTag attributeData = new ListTag();
        CompoundTag mobTag = new CompoundTag();
        for (String string : EffectiveMobs){
            mobTag.putString("mobs",string);
        }
        mobData.add(mobTag);
        CompoundTag organoid = new CompoundTag();
        for (String string : EffectiveOrganoids){
            organoid.putString("organoid",string);
        }
        organoidData.add(organoid);
        CompoundTag attributes = new CompoundTag();
        for (String string : EffectiveAttributes){
            attributes.putString("attributes",string);
        }
        attributeData.add(attributes);
        tag.put("mobData",mobData);
        tag.put("organoidData",organoidData);
        tag.put("attributeData",attributeData);
        return tag;
    }
    public static NeocortexSynapse deserializeNBT(CompoundTag tag) {
        int size = tag.getInt("HordeSize");
        UUID uuid1 = tag.getUUID("SynapseId");
        String entityId = tag.contains("EntityId") ? null : tag.getString("EntityId");
        UUID playedId = tag.contains("PlayedUUID") ? null : tag.getUUID("PlayedUUID");
        UUID primaryParent = tag.getUUID("PrimaryParent");
        UUID secondaryParent = tag.getUUID("SecondaryParent");
        NeocortexSynapse synapse = new NeocortexSynapse(size,playedId,entityId,primaryParent,secondaryParent,uuid1);
        ListTag mobData = tag.getList("mobData", 10);
        List<String> mobDataStorage = new ArrayList<>();
        for (int i = 0; i < mobData.size(); i++) {
            CompoundTag c = mobData.getCompound(i);
            mobDataStorage.add(c.getString("mobs"));
        }
        synapse.setEffectiveMobs(mobDataStorage);
        ListTag organoidData = tag.getList("organoidData", 10);
        List<String> organoidDataStorage = new ArrayList<>();
        for (int i = 0; i < organoidData.size(); i++) {
            CompoundTag c = organoidData.getCompound(i);
            organoidDataStorage.add(c.getString("organoid"));
        }
        synapse.setEffectiveMobs(organoidDataStorage);
        ListTag attributeData = tag.getList("attributeData", 10);
        List<String> attributeDataStorage = new ArrayList<>();
        for (int i = 0; i < attributeData.size(); i++) {
            CompoundTag c = attributeData.getCompound(i);
            attributeDataStorage.add(c.getString("attributes"));
        }
        synapse.setEffectiveMobs(attributeDataStorage);
        return synapse;
    }
}
