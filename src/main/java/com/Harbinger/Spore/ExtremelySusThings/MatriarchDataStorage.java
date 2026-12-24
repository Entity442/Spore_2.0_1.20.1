package com.Harbinger.Spore.ExtremelySusThings;

import com.Harbinger.Spore.Sentities.Matriarch.Matriarch;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.*;

public class MatriarchDataStorage extends SavedData {
    public static final List<Matriarch> MATRIARCH_LIST = new ArrayList<>();
    public static final RandomSource random = RandomSource.create();
    public static final String NAME = "matriarch_world_data";
    protected static final Map<UUID, NeocortexSynapse> synapses = new HashMap<>();
    protected static final Map<UUID, NeocortexNeuron> neurons = new HashMap<>();
    protected static final Map<UUID, MatriarchExperimentingEnvironment> experimentingEnvironmentMap = new HashMap<>();
    protected static final Map<UUID, Decision> decisions = new HashMap<>();
    protected static final Map<UUID, PlayerTracker> playerTracker = new HashMap<>();
    protected static final Map<UUID, AreaOfInterest> interestAreas = new HashMap<>();
    protected static boolean globalCull = false;
    private static final Object neuronCreationLock = new Object();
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
    public void clearData(){
        synapses.clear();
        neurons.clear();
        experimentingEnvironmentMap.clear();
        decisions.clear();
        clearPlayerData();
        interestAreas.clear();
        MATRIARCH_LIST.clear();
    }
    public void clearPlayerData(){
        List<PlayerTracker> trackerList = new ArrayList<>();
        for (PlayerTracker tracker : getPlayer()){
            tracker.clearData();
            trackerList.add(tracker);
        }
        for (PlayerTracker tracker : trackerList){
            playerTracker.put(tracker.getUuid(),tracker);
        }
    }
    public static void addMatriarch(Matriarch matriarch){
        MATRIARCH_LIST.add(matriarch);
    }
    public static void removeMatriarch(Matriarch matriarch){
        MATRIARCH_LIST.remove(matriarch);
    }
    public void setGlobalCull(boolean value){
        globalCull = value;
        setDirty();
    }
    public boolean getGlobalCull(){
        return globalCull;
    }

    public static Collection<Decision> getDecisions() {
        return decisions.values();
    }

    public static Collection<PlayerTracker> getPlayer() {
        return playerTracker.values();
    }
    public static Map<UUID,PlayerTracker> getPlayerTracker(){
        return playerTracker;
    }

    public static Collection<MatriarchExperimentingEnvironment> getExperimentingEnvironmentMap() {
        return experimentingEnvironmentMap.values();
    }

    public static Collection<NeocortexSynapse> getSynapticRequests() {
        return synapses.values();
    }
    public static Collection<AreaOfInterest> getAreas() {
        return interestAreas.values();
    }
    public static Collection<NeocortexNeuron> getNeurologicRequests() {
        return neurons.values();
    }
    public static NeocortexSynapse getRandomSynapse(){
        if (synapses.isEmpty()){
            return null;
        }
        List<Map.Entry<UUID, NeocortexSynapse>> entries = new ArrayList<>(synapses.entrySet());
        Map.Entry<UUID, NeocortexSynapse> randomEntry = entries.get(random.nextInt(entries.size()));
        return randomEntry.getValue();
    }

    public static NeocortexSynapse getSynapse(UUID uuid){
        return synapses.get(uuid);
    }

    public static NeocortexNeuron getNeuron(UUID uuid){
        return neurons.get(uuid);
    }
    public void addDecision(Decision request) {
        decisions.put(request.getUuid(), request);
        setDirty();
    }
    public void addPlayerTracker(PlayerTracker request) {
        playerTracker.put(request.getUuid(), request);
        setDirty();
    }
    public void addArea(AreaOfInterest request) {
        interestAreas.put(request.getUuid(), request);
        setDirty();
    }
    public void removeArea(AreaOfInterest request) {
        interestAreas.remove(request.getUuid());
        setDirty();
    }
    public void addSynapse(NeocortexSynapse request) {
        synapses.put(request.getUuid(), request);
        setDirty();
    }

    public void addNewExperimentArea(MatriarchExperimentingEnvironment area){
        experimentingEnvironmentMap.put(area.getUuid(), area);
        setDirty();
    }
    public static void tickPlayerTracker() {
        for (Map.Entry<UUID, PlayerTracker> entry : playerTracker.entrySet()) {
            PlayerTracker environment = entry.getValue();
            environment.tick();
        }
    }

    public static void tickTesting() {
        List<UUID> toRemove = new ArrayList<>();
        for (Map.Entry<UUID, MatriarchExperimentingEnvironment> entry : experimentingEnvironmentMap.entrySet()) {
            MatriarchExperimentingEnvironment environment = entry.getValue();

            environment.tick();

            if (environment.shouldDie()) {
                toRemove.add(environment.getUuid());
            }
        }
        for (UUID id : toRemove) {
            experimentingEnvironmentMap.remove(id);
        }
    }

    public static void tickInterest() {
        List<UUID> toRemove = new ArrayList<>();
        for (Map.Entry<UUID, AreaOfInterest> entry : interestAreas.entrySet()) {
            AreaOfInterest environment = entry.getValue();

            environment.tick();

            if (environment.canDie()) {
                toRemove.add(environment.getUuid());
            }
        }
        for (UUID id : toRemove) {
            interestAreas.remove(id);
        }
    }

    public static void tickNeurons() {
        List<UUID> toRemove = new ArrayList<>();
        for (Map.Entry<UUID, NeocortexNeuron> entry : neurons.entrySet()) {
            NeocortexNeuron neuron = entry.getValue();

            if (neuron.shouldNeuronDie()) {
                toRemove.add(neuron.getUuid());
            }
            if (neuron.shouldNeuronHurt()){
                neuron.ageNeuron();
            }
        }
        for (UUID id : toRemove) {
            neurons.remove(id);
        }
    }
    public static void tickDecision() {
        List<UUID> toRemove = new ArrayList<>();
        for (Map.Entry<UUID, Decision> entry : decisions.entrySet()) {
            Decision decision = entry.getValue();
            decision.tick();
            if (decision.shouldEnd()) {
                toRemove.add(decision.getUuid());
            }
        }
        for (UUID id : toRemove) {
            decisions.get(id).changeNeuron();
            decisions.remove(id);
        }
    }

    public static void tickSynapses() {
        List<UUID> toRemove = new ArrayList<>();
        for (Map.Entry<UUID, NeocortexSynapse> entry : synapses.entrySet()) {
            NeocortexSynapse synapse = entry.getValue();

            if (synapse.shouldSynapseDie()) {
                toRemove.add(synapse.getUuid());
            }
        }
        for (UUID id : toRemove) {
            synapses.remove(id);
        }
    }
    public enum TYPE{
        MOB,
        ORGANOID,
        ATTRIBUTES
    }
    public static NeocortexSynapse getDataForMob(String entityId, UUID uuid){
        Collection<NeocortexNeuron> synapseCollection = getNeurologicRequests();
        if (synapseCollection.isEmpty()){
            return null;
        }
        for (NeocortexNeuron synapse : synapseCollection){
            for (int i = 0;i<4;i++){
                NeocortexSynapse neocortexSynapse = synapse.getSynapse(i);
                if (neocortexSynapse != null){
                    NeocortexNeuron neuron = neocortexSynapse.getPrimariParent();
                    if (neuron == null || !neuron.equals(synapse)){
                        continue;
                    }
                    if (neocortexSynapse.getEntityId() != null && neocortexSynapse.getEntityId().equals(entityId)){
                        return neocortexSynapse;
                    }
                    if (neocortexSynapse.getPlayerUUID() != null && neocortexSynapse.getPlayerUUID().equals(uuid)){
                        return neocortexSynapse;
                    }
                }
            }
        }
        return null;
    }
    public static String[] chooseLists(NeocortexSynapse synapse,TYPE type){
        if (type == TYPE.MOB){
            String string = getValues(synapse.getEffectiveMobs());
            if (string == null){
                return null;
            }
            return string.split("\\|");
        }
        if (type == TYPE.ORGANOID){
            String string = getValues(synapse.getEffectiveOrganoids());
            if (string == null){
                return null;
            }
            return string.split("\\|");
        }
        if (type == TYPE.ATTRIBUTES){
            String string = getValues(synapse.getEffectiveAttributes());
            if (string == null){
                return null;
            }
            return string.split("\\|");
        }
        return null;
    }

    private static String getValues(List<String> values){
        if (values.isEmpty()){
            return null;
        }
        return values.get(random.nextInt(values.size()));
    }


    public boolean isDataForMobRecorded(String entityId, UUID uuid){
        Collection<NeocortexSynapse> synapseCollection = getSynapticRequests();
        if (synapseCollection.isEmpty()){
            return false;
        }
        for (NeocortexSynapse synapse : synapseCollection){
            if ((synapse.getEntityId() != null && synapse.getEntityId().equals(entityId)) ||
                    (synapse.getPlayerUUID() != null && synapse.getPlayerUUID().equals(uuid))){
                return true;
            }
        }
        return false;
    }
    public void modifyExistingSynapse(UUID uuid,int size,List<String> mobList,List<String> organoidList,List<String> attributes){
        Collection<NeocortexSynapse> synapseCollection = getSynapticRequests();
        if (synapseCollection.isEmpty()){
            return;
        }
        for (NeocortexSynapse synapse : synapseCollection){
            UUID playerUUID = synapse.getPlayerUUID();
            if (playerUUID != null && playerUUID.equals(uuid)){
                NeocortexSynapse neocortexSynapse = new NeocortexSynapse(size,uuid,null,synapse.getPrimariParentUUID(),synapse.getSecondaryParentUUID(),synapse.getUuid());
                neocortexSynapse.setEffectiveMobs(mobList);
                neocortexSynapse.setEffectiveOrganoids(organoidList);
                neocortexSynapse.setEffectiveAttributes(attributes);
                synapses.put(synapse.getUuid(),neocortexSynapse);
                setDirty();
                break;
            }
        }
    }
    public boolean isTestingAreaAround(String val){
        Collection<MatriarchExperimentingEnvironment> environments = getExperimentingEnvironmentMap();
        for (MatriarchExperimentingEnvironment environment : environments){
            if (environment.getEntityIds().equals(val)) {
                return true;
            }
        }
        return false;
    }

    public static void InstallSynapse(ServerLevel serverLevel, NeocortexSynapse synapse) {
        synchronized (neuronCreationLock) {
            Collection<NeocortexNeuron> neuronCollection = getNeurologicRequests();
            if (neuronCollection.size() < 4){
                for (int i = 0;i<4;i++){
                    NeocortexNeuron neuron = new NeocortexNeuron();
                    neurons.put(neuron.getUuid(),neuron);
                }
                neuronCollection = getNeurologicRequests();
            }
            MatriarchDataStorage dataStorage = MatriarchDataStorage.getDataLocation(serverLevel);
            if (dataStorage.shouldCreateNewNeuron(neuronCollection)) {
                NeocortexNeuron newNeuron = dataStorage.createAndConnectNeuron(synapse, neuronCollection);
                dataStorage.addNeuron(newNeuron);
            } else {
                NeocortexNeuron primaryNeuron = dataStorage.findOptimalPrimaryNeuron(neuronCollection);
                NeocortexNeuron secondaryNeuron = dataStorage.findOptimalSecondaryNeuron(neuronCollection, primaryNeuron);

                if (primaryNeuron != null && secondaryNeuron != null) {
                    dataStorage.connectNeuronsToSynapse(primaryNeuron, secondaryNeuron, synapse);
                } else {
                    NeocortexNeuron newNeuron = dataStorage.createAndConnectNeuron(synapse, neuronCollection);
                    dataStorage.addNeuron(newNeuron);
                }
            }
            dataStorage.addSynapse(synapse);
            dataStorage.setDirty();
        }
    }

    private boolean shouldCreateNewNeuron(Collection<NeocortexNeuron> neurons) {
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
        int lowestOccupancy = 5;

        for (NeocortexNeuron neuron : neurons) {
            int occupiedSlots = 0;
            for (int i = 0; i < 4; i++) {
                if (neuron.getSynapse(i) != null) {
                    occupiedSlots++;
                }
            }

            if (occupiedSlots < 4) {
                if (occupiedSlots < lowestOccupancy) {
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
                if (occupiedSlots < lowestOccupancy) {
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
            synapse.setPrimaryParent(primary.getUuid());
            primary.setSynapses(synapse.getUuid(), primarySlot);
        }

        int secondarySlot = findEmptySynapseSlot(secondary);
        if (secondarySlot != -1) {
            synapse.setSecondaryParent(secondary.getUuid());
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


    public void addNeuron(NeocortexNeuron request) {
        neurons.put(request.getUuid(), request);
        setDirty();
    }

    public static MatriarchDataStorage load(CompoundTag tag){
        MatriarchDataStorage data = new MatriarchDataStorage();

        if (tag.contains("Neurons", 9)) {
            var list = tag.getList("Neurons", 10);
            for (int i = 0; i < list.size(); i++) {
                CompoundTag entry = list.getCompound(i);
                NeocortexNeuron neuron = NeocortexNeuron.deserializeNBT(entry);
                neurons.put(neuron.getUuid(), neuron);
            }
        }

        if (tag.contains("Synapses", 9)) {
            var list = tag.getList("Synapses", 10);
            for (int i = 0; i < list.size(); i++) {
                CompoundTag entry = list.getCompound(i);
                NeocortexSynapse synapse = NeocortexSynapse.deserializeNBT(entry);
                synapses.put(synapse.getUuid(), synapse);
            }
        }

        if (tag.contains("Environment", 9)) {
            var list = tag.getList("Environment", 10);
            for (int i = 0; i < list.size(); i++) {
                CompoundTag entry = list.getCompound(i);
                MatriarchExperimentingEnvironment environment = MatriarchExperimentingEnvironment.deserializeNBT(entry);
                experimentingEnvironmentMap.put(environment.getUuid(), environment);
            }
        }
        if (tag.contains("Decisions", 9)) {
            var list = tag.getList("Decisions", 10);
            for (int i = 0; i < list.size(); i++) {
                CompoundTag entry = list.getCompound(i);
                Decision synapse = Decision.deserializeNBT(entry);
                decisions.put(synapse.getUuid(), synapse);
            }
        }
        if (tag.contains("PlayerTracker", 9)) {
            var list = tag.getList("PlayerTracker", 10);
            for (int i = 0; i < list.size(); i++) {
                CompoundTag entry = list.getCompound(i);
                PlayerTracker synapse = PlayerTracker.deserializeNBT(entry);
                playerTracker.put(synapse.getUuid(), synapse);
            }
        }
        if (tag.contains("AreaOfInterest", 9)) {
            var list = tag.getList("AreaOfInterest", 10);
            for (int i = 0; i < list.size(); i++) {
                CompoundTag entry = list.getCompound(i);
                AreaOfInterest synapse = AreaOfInterest.deserializeNBT(entry);
                interestAreas.put(synapse.getUuid(), synapse);
            }
        }
        if (tag.contains("globalCull")){
            globalCull = tag.getBoolean("globalCull");
        }
        return data;
    }

    @Override
    public CompoundTag save(CompoundTag compoundTag) {
        var neuronList = new net.minecraft.nbt.ListTag();
        for (NeocortexNeuron neuron : neurons.values()) {
            neuronList.add(neuron.serializeNBT());
        }
        compoundTag.put("Neurons", neuronList);

        var synapseList = new net.minecraft.nbt.ListTag();
        for (NeocortexSynapse synapse : synapses.values()) {
            synapseList.add(synapse.serializeNBT());
        }
        compoundTag.put("Synapses", synapseList);

        var environmentList = new net.minecraft.nbt.ListTag();
        for (MatriarchExperimentingEnvironment environment : experimentingEnvironmentMap.values()) {
            environmentList.add(environment.serializeNBT());
        }
        compoundTag.put("Environment", environmentList);

        var decision = new net.minecraft.nbt.ListTag();
        for (Decision decision1 : decisions.values()) {
            decision.add(decision1.serializeNBT());
        }
        compoundTag.put("Decisions", decision);

        var tracker = new net.minecraft.nbt.ListTag();
        for (PlayerTracker tracker1 : playerTracker.values()) {
            tracker.add(tracker1.serializeNBT());
        }
        compoundTag.put("PlayerTracker", tracker);

        var interest = new net.minecraft.nbt.ListTag();
        for (AreaOfInterest area : interestAreas.values()) {
            interest.add(area.serializeNBT());
        }
        compoundTag.put("AreaOfInterest", interest);
        compoundTag.putBoolean("globalCull",globalCull);
        return compoundTag;
    }
}