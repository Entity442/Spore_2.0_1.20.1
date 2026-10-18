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
    private UUID PrimaryParent;
    private UUID SecondaryParent;
    private boolean calamityTier = false;
    private final List<String> EffectiveOrganoids = new ArrayList<>();
    private final List<String> EffectiveMobs = new ArrayList<>();
    private final List<String> EffectiveAttributes = new ArrayList<>();
    public NeocortexSynapse(int hordeSize, UUID playerUUID, String entityId, UUID primariParent, UUID secondaryParent, UUID uuid) {
        this.hordeSize = hordeSize;
        this.playerUUID = playerUUID;
        this.entityId = entityId;
        this.PrimaryParent = primariParent;
        this.SecondaryParent = secondaryParent;
        this.uuid = uuid;
    }
    public NeocortexSynapse(int hordeSize, UUID playerUUID, String entityId) {
        this.hordeSize = hordeSize;
        this.playerUUID = playerUUID;
        this.entityId = entityId;
        this.PrimaryParent = null;
        this.SecondaryParent = null;
        this.uuid = UUID.randomUUID();
    }
    public void setPrimaryParent(UUID uuid){
        PrimaryParent = uuid;
    }
    public void setSecondaryParent(UUID uuid){
        SecondaryParent = uuid;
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
        return MatriarchDataStorage.getNeuron(PrimaryParent);
    }
    public NeocortexNeuron getSecondaryParent(){
        return MatriarchDataStorage.getNeuron(SecondaryParent);
    }
    public UUID getPrimariParentUUID(){
        return PrimaryParent;
    }
    public UUID getSecondaryParentUUID(){
        return SecondaryParent;
    }
    public boolean calamityTier(){
        return calamityTier;
    }
    public void setCalamityTier(boolean val){
        calamityTier = val;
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
        return getPrimariParent() == null || getSecondaryParent() == null;
    }

    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putInt("HordeSize", hordeSize);
        tag.putUUID("SynapseId", uuid);

        if (entityId != null) {
            tag.putString("EntityId", entityId);
        }
        if (playerUUID != null) {
            tag.putUUID("PlayedUUID", playerUUID);
        }
        if (PrimaryParent != null) {
            tag.putUUID("PrimaryParent", PrimaryParent);
        }
        if (SecondaryParent != null) {
            tag.putUUID("SecondaryParent", SecondaryParent);
        }
        tag.putBoolean("Calamity",calamityTier);
        ListTag mobData = new ListTag();
        for (String string : EffectiveMobs) {
            CompoundTag mobTag = new CompoundTag();
            mobTag.putString("mobs", string);
            mobData.add(mobTag);
        }
        tag.put("mobData", mobData);

        ListTag organoidData = new ListTag();
        for (String string : EffectiveOrganoids) {
            CompoundTag organoidTag = new CompoundTag();
            organoidTag.putString("organoid", string);
            organoidData.add(organoidTag);
        }
        tag.put("organoidData", organoidData);

        ListTag attributeData = new ListTag();
        for (String string : EffectiveAttributes) {
            CompoundTag attributeTag = new CompoundTag();
            attributeTag.putString("attributes", string);
            attributeData.add(attributeTag);
        }
        tag.put("attributeData", attributeData);

        return tag;
    }

    public static NeocortexSynapse deserializeNBT(CompoundTag tag) {
        int size = tag.getInt("HordeSize");
        UUID uuid1 = tag.getUUID("SynapseId");

        String entityId = tag.contains("EntityId") ? tag.getString("EntityId") : null;
        UUID playedId = tag.contains("PlayedUUID") ? tag.getUUID("PlayedUUID") : null;
        UUID primaryParent =tag.contains("PrimaryParent") ? tag.getUUID("PrimaryParent") : null;
        UUID secondaryParent =tag.contains("SecondaryParent") ? tag.getUUID("SecondaryParent") : null;
        NeocortexSynapse synapse = new NeocortexSynapse(size, playedId, entityId, primaryParent, secondaryParent, uuid1);
        synapse.setCalamityTier(tag.getBoolean("Calamity"));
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
        synapse.setEffectiveOrganoids(organoidDataStorage);

        ListTag attributeData = tag.getList("attributeData", 10);
        List<String> attributeDataStorage = new ArrayList<>();
        for (int i = 0; i < attributeData.size(); i++) {
            CompoundTag c = attributeData.getCompound(i);
            attributeDataStorage.add(c.getString("attributes"));
        }
        synapse.setEffectiveAttributes(attributeDataStorage);

        return synapse;
    }
}
