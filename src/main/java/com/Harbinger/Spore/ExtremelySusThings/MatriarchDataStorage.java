package com.Harbinger.Spore.ExtremelySusThings;

import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.MatriarchExperimentingEnvironment;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.NeocortexNeuron;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.NeocortexSynapse;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.*;

public class MatriarchDataStorage extends SavedData {
    public static final String NAME = "matriarch_world_data";
    public static final int NEURON_COUNT = 128;
    protected static final Map<UUID, NeocortexSynapse> synapses = new HashMap<>();
    protected static final Map<UUID, NeocortexNeuron> neurons = new HashMap<>();

    protected static final Map<UUID, MatriarchExperimentingEnvironment> experimentingEnvironmentMap = new HashMap<>();

    public MatriarchDataStorage() {
        super();
    }

    public static MatriarchDataStorage getDataLocation(ServerLevel level){
        return level.getDataStorage().computeIfAbsent(
                MatriarchDataStorage::load,
                MatriarchDataStorage::new,
                NAME
        );
    }
    public static Collection<MatriarchExperimentingEnvironment> getExperimentingEnvironmentMap() {
        return experimentingEnvironmentMap.values();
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
    public void addNewExperimentArea(MatriarchExperimentingEnvironment area){
        experimentingEnvironmentMap.put(area.getUuid(),area);
    }
    public static void tickTesting() {
        List<UUID> toRemove = new ArrayList<>();
        for (Map.Entry<UUID, MatriarchExperimentingEnvironment> entry : experimentingEnvironmentMap.entrySet()) {
            MatriarchExperimentingEnvironment request = entry.getValue();

            if (request.shouldDie()) {
                toRemove.add(request.getUuid());
            }
        }
        for (UUID id : toRemove) {
            experimentingEnvironmentMap.remove(id);
        }
    }
    public static void tickNeurons() {
        List<UUID> toRemove = new ArrayList<>();
        for (Map.Entry<UUID, NeocortexNeuron> entry : neurons.entrySet()) {
            NeocortexNeuron request = entry.getValue();

            if (request.shouldNeuronDie()) {
                toRemove.add(request.getUuid());
            }
        }
        for (UUID id : toRemove) {
            neurons.remove(id);
        }
    }
    public static void tickSynapses() {
        List<UUID> toRemove = new ArrayList<>();
        for (Map.Entry<UUID, NeocortexSynapse> entry : synapses.entrySet()) {
            NeocortexSynapse request = entry.getValue();

            if (request.shouldSynapseDie()) {
                toRemove.add(request.getUuid());
            }
        }
        for (UUID id : toRemove) {
            synapses.remove(id);
        }
    }
    public boolean isDataForMobRecorded(String entityId,UUID uuid){
        Collection<NeocortexSynapse> synapseCollection = getSynapticRequests();
        if (synapseCollection.isEmpty()){
            return false;
        }
        boolean val = false;
        for (NeocortexSynapse synapse : synapseCollection){
            if ((synapse.getEntityId() != null && synapse.getEntityId().equals(entityId)) || (synapse.getPlayerUUID() != null && synapse.getPlayerUUID().equals(uuid))){
                val = true;
                break;
            }
        }
        return val;
    }
    public void InstallSynapse(NeocortexSynapse synapse) {
        Collection<NeocortexNeuron> neuronCollection = getNeurologicRequests();
        if (neuronCollection.size() < 4) {
            initializeBaseNeurons();
            neuronCollection = getNeurologicRequests();
        }

        if (shouldCreateNewNeuron(neuronCollection)) {
            NeocortexNeuron newNeuron = createAndConnectNeuron(synapse, neuronCollection);
            addNeuron(newNeuron);
        } else {
            NeocortexNeuron primaryNeuron = findOptimalPrimaryNeuron(neuronCollection);
            NeocortexNeuron secondaryNeuron = findOptimalSecondaryNeuron(neuronCollection, primaryNeuron);

            if (primaryNeuron != null && secondaryNeuron != null) {
                connectNeuronsToSynapse(primaryNeuron, secondaryNeuron, synapse);
            } else {
                NeocortexNeuron newNeuron = createAndConnectNeuron(synapse, neuronCollection);
                addNeuron(newNeuron);
            }
        }
        addSynapse(synapse);
        setDirty();
    }

    private boolean shouldCreateNewNeuron(Collection<NeocortexNeuron> neurons) {
        if (neurons.size() >= NEURON_COUNT) {
            return false;
        }

        int totalSynapses = 0;
        int filledSlots = 0;
        for (NeocortexNeuron neuron : neurons) {
            for (int i = 0; i < 4; i++) {
                if (neuron.getSynapse(i) != null) {
                    filledSlots++;
                }
            }
            totalSynapses += 4;
        }

        return totalSynapses > 0 && (double) filledSlots / totalSynapses > 0.7;
    }

    private NeocortexNeuron createAndConnectNeuron(NeocortexSynapse synapse, Collection<NeocortexNeuron> existingNeurons) {
        NeocortexNeuron newNeuron = new NeocortexNeuron();

        if (existingNeurons.size() >= 2) {
            NeocortexNeuron primary = findOptimalPrimaryNeuron(existingNeurons);
            NeocortexNeuron secondary = findOptimalSecondaryNeuron(existingNeurons, primary);

            if (primary != null && secondary != null) {
                connectNeuronsToSynapse(primary, secondary, synapse);
            }
        }

        return newNeuron;
    }

    private NeocortexNeuron findOptimalPrimaryNeuron(Collection<NeocortexNeuron> neurons) {
        NeocortexNeuron bestNeuron = null;
        int highestPriority = -1;
        int lowestOccupancy = 5;

        for (NeocortexNeuron neuron : neurons) {
            int occupiedSlots = 0;
            for (int i = 0; i < 4; i++) {
                if (neuron.getSynapse(i) != null) {
                    occupiedSlots++;
                }
            }

            if (occupiedSlots < 4) {
                int priority = neuron.getPriority(); // You need to add a getter for priority
                if (priority > highestPriority || (priority == highestPriority && occupiedSlots < lowestOccupancy)) {
                    highestPriority = priority;
                    lowestOccupancy = occupiedSlots;
                    bestNeuron = neuron;
                }
            }
        }

        return bestNeuron;
    }

    private NeocortexNeuron findOptimalSecondaryNeuron(Collection<NeocortexNeuron> neurons, NeocortexNeuron primaryNeuron) {
        if (primaryNeuron == null) return null;

        NeocortexNeuron bestNeuron = null;
        int highestPriority = -1;
        int lowestOccupancy = 5;

        for (NeocortexNeuron neuron : neurons) {
            if (neuron.equals(primaryNeuron)) continue;

            int occupiedSlots = 0;
            for (int i = 0; i < 4; i++) {
                if (neuron.getSynapse(i) != null) {
                    occupiedSlots++;
                }
            }

            if (occupiedSlots < 4) {
                int priority = neuron.getPriority();
                if (priority > highestPriority || (priority == highestPriority && occupiedSlots < lowestOccupancy)) {
                    highestPriority = priority;
                    lowestOccupancy = occupiedSlots;
                    bestNeuron = neuron;
                }
            }
        }

        return bestNeuron;
    }

    private void connectNeuronsToSynapse(NeocortexNeuron primary, NeocortexNeuron secondary, NeocortexSynapse synapse) {
        int primarySlot = findEmptySynapseSlot(primary);
        if (primarySlot != -1) {
            primary.setSynapses(synapse.getUuid(), primarySlot);
        }

        int secondarySlot = findEmptySynapseSlot(secondary);
        if (secondarySlot != -1) {
            secondary.setSynapses(synapse.getUuid(), secondarySlot);
        }
    }
    private int findEmptySynapseSlot(NeocortexNeuron neuron) {
        for (int i = 0; i < 4; i++) {
            if (neuron.getSynapse(i) == null) {
                return i;
            }
        }
        return -1;
    }
    public static void initializeBaseNeurons(){
        for (int i = 0;i<4;i++){
            NeocortexNeuron neuron = new NeocortexNeuron();
            neurons.put(neuron.getUuid(),neuron);
        }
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
        if (tag.contains("Neurons", 9)) { // 9 = ListTag
            var list = tag.getList("Neurons", 10);
            for (int i = 0; i < list.size(); i++) {
                CompoundTag entry = list.getCompound(i);
                NeocortexNeuron request = NeocortexNeuron.deserializeNBT(entry);
                neurons.put(request.getUuid(), request);
            }
        }
        if (tag.contains("Synapses", 9)) { // 9 = ListTag
            var list = tag.getList("Synapses", 10);
            for (int i = 0; i < list.size(); i++) {
                CompoundTag entry = list.getCompound(i);
                NeocortexSynapse request = NeocortexSynapse.deserializeNBT(entry);
                synapses.put(request.getUuid(), request);
            }
        }
        if (tag.contains("Environment", 9)) { // 9 = ListTag
            var list = tag.getList("Environment", 10);
            for (int i = 0; i < list.size(); i++) {
                CompoundTag entry = list.getCompound(i);
                MatriarchExperimentingEnvironment environment = MatriarchExperimentingEnvironment.deserializeNBT(entry);
                experimentingEnvironmentMap.put(environment.getUuid(), environment);
            }
        }
        return data;
    }

    @Override
    public CompoundTag save(CompoundTag compoundTag) {
        var listTag = new net.minecraft.nbt.ListTag();
        for (NeocortexNeuron request : neurons.values()) {
            listTag.add(request.serializeNBT());
        }
        compoundTag.put("Neurons", listTag);
        for (NeocortexSynapse request : synapses.values()) {
            listTag.add(request.serializeNBT());
        }
        compoundTag.put("Synapses", listTag);
        for (MatriarchExperimentingEnvironment request : experimentingEnvironmentMap.values()) {
            listTag.add(request.serializeNBT());
        }
        compoundTag.put("Environment", listTag);
        return compoundTag;
    }
}
