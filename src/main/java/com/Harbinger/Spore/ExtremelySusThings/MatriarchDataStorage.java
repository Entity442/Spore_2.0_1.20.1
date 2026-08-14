package com.Harbinger.Spore.ExtremelySusThings;

import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.NeocortexNeuron;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.NeocortexSynapse;
import com.Harbinger.Spore.Spore;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class MatriarchDataStorage extends SavedData {
    public static final String NAME = Spore.MODID +"_matriarch_world_data";
    protected static final Map<UUID, NeocortexSynapse> synapses = new HashMap<>();
    protected static final Map<UUID, NeocortexNeuron> neurons = new HashMap<>();

    public MatriarchDataStorage() {
        super();
    }

    public static MatriarchDataStorage getDataLocation(ServerLevel level){
        return level.getDataStorage().get(MatriarchDataStorage::load,NAME);
    }

    public static MatriarchDataStorage get(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(
                MatriarchDataStorage::load,
                MatriarchDataStorage::new,
                NAME
        );
    }
    public static Collection<NeocortexSynapse> getSynapticRequests() {
        return synapses.values();
    }
    public static Collection<NeocortexNeuron> getNeurologicRequests() {
        return neurons.values();
    }
    public static NeocortexSynapse getSynapse(UUID uuid){
        return synapses.get(uuid);
    }
    public static NeocortexNeuron getNeuron(UUID uuid){
        return neurons.get(uuid);
    }
    public void addSynapse(NeocortexSynapse request) {
        synapses.put(request.getUuid(), request);
        setDirty();
    }

    public void removeSynapse(UUID id) {
        synapses.remove(id);
        setDirty();
    }

    public void addNeuron(NeocortexNeuron request) {
        neurons.put(request.getUuid(), request);
        setDirty();
    }

    public void removeNeuron(UUID id) {
        neurons.remove(id);
        setDirty();
    }
    public static MatriarchDataStorage load(CompoundTag tag){
        MatriarchDataStorage data = new MatriarchDataStorage();
        if (tag.contains("Synapses", 9)) { // 9 = ListTag
            var list = tag.getList("Synapses", 10);
            for (int i = 0; i < list.size(); i++) {
                CompoundTag entry = list.getCompound(i);
                NeocortexSynapse request = NeocortexSynapse.deserializeNBT(entry);
                synapses.put(request.getUuid(), request);
            }
        }
        if (tag.contains("Neurons", 9)) { // 9 = ListTag
            var list = tag.getList("Neurons", 10);
            for (int i = 0; i < list.size(); i++) {
                CompoundTag entry = list.getCompound(i);
                NeocortexNeuron request = NeocortexNeuron.deserializeNBT(entry);
                neurons.put(request.getUuid(), request);
            }
        }
        return data;
    }

    @Override
    public CompoundTag save(CompoundTag compoundTag) {
        var listTag = new net.minecraft.nbt.ListTag();
        for (NeocortexSynapse request : synapses.values()) {
            listTag.add(request.serializeNBT());
        }
        compoundTag.put("Synapses", listTag);
        for (NeocortexNeuron request : neurons.values()) {
            listTag.add(request.serializeNBT());
        }
        compoundTag.put("Neurons", listTag);
        return compoundTag;
    }
}
