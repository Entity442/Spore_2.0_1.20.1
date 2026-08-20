package com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex;

import com.Harbinger.Spore.ExtremelySusThings.MatriarchDataStorage;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraftforge.server.ServerLifecycleHooks;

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
    private final net.minecraft.resources.ResourceKey<Level> dimension;
    public NeocortexSynapse(int hordeSize, UUID playerUUID, String entityId, UUID primariParent, UUID secondaryParent, UUID uuid, net.minecraft.resources.ResourceKey<Level> dimension) {
        this.hordeSize = hordeSize;
        this.playerUUID = playerUUID;
        this.entityId = entityId;
        this.PrimariParent = primariParent;
        this.SecondaryParent = secondaryParent;
        this.uuid = uuid;
        this.dimension = dimension;
    }
    public NeocortexSynapse(int hordeSize, UUID playerUUID, String entityId, net.minecraft.resources.ResourceKey<Level> dimension) {
        this.hordeSize = hordeSize;
        this.playerUUID = playerUUID;
        this.entityId = entityId;
        this.dimension = dimension;
        this.PrimariParent = null;
        this.SecondaryParent = null;
        this.uuid = UUID.randomUUID();
    }
    public ServerLevel getDimension() {
        return ServerLifecycleHooks.getCurrentServer().getLevel(dimension);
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
        MatriarchDataStorage matriarchDataStorage = MatriarchDataStorage.getDataLocation(getDimension());
        return matriarchDataStorage.getNeuron(PrimariParent);
    }
    public NeocortexNeuron getSecondaryParent(){
        MatriarchDataStorage matriarchDataStorage = MatriarchDataStorage.getDataLocation(getDimension());
        return matriarchDataStorage.getNeuron(SecondaryParent);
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
        tag.putUUID("PrimaryParent", PrimariParent);
        tag.putUUID("SecondaryParent", SecondaryParent);
        tag.putString("Dimension", dimension.location().toString());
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
        UUID primaryParent = tag.getUUID("PrimaryParent");
        UUID secondaryParent = tag.getUUID("SecondaryParent");
        ResourceKey<Level> dimKey = ResourceKey.create(
                Registries.DIMENSION,
                new ResourceLocation(tag.getString("Dimension"))
        );
        NeocortexSynapse synapse = new NeocortexSynapse(size, playedId, entityId, primaryParent, secondaryParent, uuid1,dimKey);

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
