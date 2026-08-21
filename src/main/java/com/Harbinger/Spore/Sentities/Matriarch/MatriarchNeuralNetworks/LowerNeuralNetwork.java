package com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeuralNetworks;

import com.Harbinger.Spore.Core.MatriarchConfig;
import com.Harbinger.Spore.ExtremelySusThings.MatriarchDataStorage;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.NeocortexNeuron;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.NeocortexSynapse;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.util.RandomSource;

import java.util.*;

public class LowerNeuralNetwork {
    private static final RandomSource randomSource = RandomSource.create();

    private final UUID networkId;
    private final NetworkType type;
    private final LowerNeuron[] neurons = new LowerNeuron[16];
    private final Map<Integer, List<Integer>> connections = new HashMap<>();


    private float activationThreshold = 0.6f;
    private float learningRate = 0.1f;
    private int successfulActivations = 0;
    private int totalActivations = 0;
    private float averageSuccessRate = 0.0f;

    private final Map<UUID, NetworkDecision> activeDecisions = new HashMap<>();
    private final List<NetworkDecision> decisionHistory = new ArrayList<>();
    private static final int MAX_HISTORY = 100;

    public enum NetworkType {
        MOB,
        ORGANOID,
        ATTRIBUTE
    }

    public LowerNeuralNetwork(NetworkType type) {
        this.networkId = UUID.randomUUID();
        this.type = type;
        initializeNetwork();
        initializeConnections();
    }

    public LowerNeuralNetwork(UUID networkId, NetworkType type) {
        this.networkId = networkId;
        this.type = type;
        initializeNetwork();
        initializeConnections();
    }

    private void initializeNetwork() {
        for (int i = 0; i < 16; i++) {
            neurons[i] = new LowerNeuron(i);
        }
        neurons[0].setType(LowerNeuron.NeuronType.INPUT);
        neurons[15].setType(LowerNeuron.NeuronType.OUTPUT);
        for (int i = 1; i < 15; i++) {
            neurons[i].setType(LowerNeuron.NeuronType.HIDDEN);
        }
    }

    private void initializeConnections() {
        for (int i = 1; i < 5; i++) {
            addConnection(0, i, randomSource.nextFloat() * 2 - 1);
        }

        for (int i = 1; i < 14; i++) {
            int connections = 2 + randomSource.nextInt(2);
            for (int j = 0; j < connections; j++) {
                int target = i + 1 + randomSource.nextInt(14 - i);
                if (target < 15) {
                    addConnection(i, target, randomSource.nextFloat() * 2 - 1);
                }
            }
        }

        for (int i = 10; i < 15; i++) {
            addConnection(i, 15, randomSource.nextFloat() * 2 - 1);
        }
    }

    private void addConnection(int from, int to, float weight) {
        connections.computeIfAbsent(from, k -> new ArrayList<>()).add(to);
        neurons[from].addConnection(to, weight);
    }

    public NetworkDecision processAndDecide(float input, UUID synapseId, String entityId,
                                            NeocortexNeuron primaryNeuron, NeocortexNeuron secondaryNeuron) {
        moraleBoost();
        float output = process(input);

        NetworkDecision decision = new NetworkDecision(
                UUID.randomUUID(),
                type,
                output,
                getActivationPattern(),
                synapseId,
                entityId,
                primaryNeuron != null ? primaryNeuron.getUuid() : null,
                secondaryNeuron != null ? secondaryNeuron.getUuid() : null,
                primaryNeuron != null ? primaryNeuron.getPriority() : 0,
                secondaryNeuron != null ? secondaryNeuron.getPriority() : 0
        );

        decision.setSelectedData(selectBasedOnOutput(output, synapseId));

        activeDecisions.put(decision.getDecisionId(), decision);

        return decision;
    }
    public void moraleBoost(){
        int e = neurons.length;
        if (e > neurons.length/2){
            for (LowerNeuron neuron : neurons) {
                neuron.value = neuron.value + randomSource.nextFloat();
            }
        }
    }

    public float process(float input) {
        neurons[0].setValue(input);
        neurons[0].activate();

        for (int i = 1; i < 16; i++) {
            float sum = 0;
            for (int j = 0; j < i; j++) {
                float weight = neurons[j].getWeightTo(i);
                if (weight != 0) {
                    sum += neurons[j].getValue() * weight;
                }
            }
            neurons[i].setValue(sum);
            neurons[i].activate();
        }

        return Math.max(-1, Math.min(1, neurons[15].getValue()));
    }


    private String[] selectBasedOnOutput(float output, UUID synapseId) {
        NeocortexSynapse synapse = MatriarchDataStorage.getSynapse(synapseId);
        if (synapse == null) {
            return getRandomFallback();
        }

        List<String[]> availableData = getAvailableData(synapse);

        if (availableData.isEmpty()) {
            return getRandomFallback();
        }

        availableData.sort((a, b) -> {
            int costA = a.length >= 3 ? Integer.parseInt(a[2]) : 1;
            int costB = b.length >= 3 ? Integer.parseInt(b[2]) : 1;
            return Integer.compare(costA, costB);
        });

        float normalizedOutput = (output + 1) / 2;

        int index;
        if (normalizedOutput > 0.7f) {
            index = randomSource.nextInt(Math.max(1, availableData.size() / 4));
        } else if (normalizedOutput < 0.3f) {
            index = availableData.size() - 1 - randomSource.nextInt(Math.max(1, availableData.size() / 4));
        } else {
            int start = availableData.size() / 3;
            int end = availableData.size() * 2 / 3;
            index = start + randomSource.nextInt(Math.max(1, end - start));
        }

        index = Math.max(0, Math.min(availableData.size() - 1, index));
        return availableData.get(index);
    }

    private List<String[]> getAvailableData(NeocortexSynapse synapse) {
        List<String[]> result = new ArrayList<>();

        switch (type) {
            case MOB:
                for (String mob : synapse.getEffectiveMobs()) {
                    result.add(mob.split("\\|"));
                }
                break;
            case ORGANOID:
                for (String organoid : synapse.getEffectiveOrganoids()) {
                    result.add(organoid.split("\\|"));
                }
                break;
            case ATTRIBUTE:
                for (String attribute : synapse.getEffectiveAttributes()) {
                    result.add(new String[]{attribute});
                }
                break;
        }

        return result;
    }

    public String[] getRandomFallback() {
        return switch (type) {
            case MOB -> getRandomItem(MatriarchConfig.SERVER.advanced.get());
            case ORGANOID -> getRandomItem(MatriarchConfig.SERVER.organoids.get());
            case ATTRIBUTE -> new String[]{"spore:rejuvenation"};
        };
    }
    protected String[] getRandomItem(List<? extends String> val){
        int e = randomSource.nextInt(val.size());
        return val.get(e).split("\\|");
    }

    public void rewardDecision(UUID decisionId, float effectiveness) {
        NetworkDecision decision = activeDecisions.get(decisionId);
        if (decision == null) {
            decision = decisionHistory.stream()
                    .filter(d -> d.getDecisionId().equals(decisionId))
                    .findFirst()
                    .orElse(null);
            if (decision == null) return;
        }

        learn(true, effectiveness);

        if (decision.getPrimaryNeuronId() != null) {
            NeocortexNeuron neuron = MatriarchDataStorage.getNeuron(decision.getPrimaryNeuronId());
            if (neuron != null) {
                neuron.rewardNeuron();
                if (effectiveness > 0.8f) {
                    neuron.rewardNeuron();
                }
            }
        }

        if (decision.getSecondaryNeuronId() != null) {
            NeocortexNeuron neuron = MatriarchDataStorage.getNeuron(decision.getSecondaryNeuronId());
            if (neuron != null && effectiveness > 0.5f) {
                neuron.rewardNeuron();
            }
        }
        Integer[] pattern = getActivationPattern();
        for (int i = 0;i<16;i++){
            LowerNeuron neuron = neurons[i];
            for (int e : pattern){
                if (neuron.id == e){
                    neuron.value = neuron.value+0.1f;
                }
            }
        }

        activeDecisions.remove(decisionId);
        addToHistory(decision);
    }

    public void punishDecision(UUID decisionId, float ineffectiveness) {
        NetworkDecision decision = activeDecisions.get(decisionId);
        if (decision == null) {
            decision = decisionHistory.stream()
                    .filter(d -> d.getDecisionId().equals(decisionId))
                    .findFirst()
                    .orElse(null);
            if (decision == null) return;
        }


        learn(false, ineffectiveness);

        if (decision.getPrimaryNeuronId() != null) {
            NeocortexNeuron neuron = MatriarchDataStorage.getNeuron(decision.getPrimaryNeuronId());
            if (neuron != null) {
                neuron.hurtNeuron();
                neuron.ageNeuron();
                if (ineffectiveness > 0.7f) {
                    neuron.hurtNeuron();
                }
            }
        }

        if (decision.getSecondaryNeuronId() != null) {
            NeocortexNeuron neuron = MatriarchDataStorage.getNeuron(decision.getSecondaryNeuronId());
            if (neuron != null && ineffectiveness > 0.5f) {
                neuron.hurtNeuron();
            }
        }
        Integer[] pattern = getActivationPattern();
        for (int i = 0;i<16;i++){
            LowerNeuron neuron = neurons[i];
            for (int e : pattern){
                if (neuron.id == e){
                    neuron.value = neuron.value-0.1f;
                }
            }
        }
        activeDecisions.remove(decisionId);
        addToHistory(decision);
    }

    private void addToHistory(NetworkDecision decision) {
        decisionHistory.add(decision);
        if (decisionHistory.size() > MAX_HISTORY) {
            decisionHistory.remove(0);
        }
    }

    public void learn(boolean success, float effectiveness) {
        totalActivations++;
        if (success) {
            successfulActivations++;
            for (int i = 0; i < 16; i++) {
                for (int target : connections.getOrDefault(i, new ArrayList<>())) {
                    float currentWeight = neurons[i].getWeightTo(target);
                    float reward = learningRate * effectiveness * (1 - Math.abs(currentWeight));
                    neurons[i].updateWeight(target, currentWeight + reward);
                }
            }
            activationThreshold = Math.min(1.0f, activationThreshold + 0.01f);
        } else {
            for (int i = 0; i < 16; i++) {
                for (int target : connections.getOrDefault(i, new ArrayList<>())) {
                    float currentWeight = neurons[i].getWeightTo(target);
                    float punishment = learningRate * (1 - effectiveness) * 0.5f;
                    neurons[i].updateWeight(target, currentWeight - punishment);
                }
            }
            activationThreshold = Math.max(0.1f, activationThreshold - 0.01f);
        }

        averageSuccessRate = (float) successfulActivations / totalActivations;
        decayWeights();
    }

    private void decayWeights() {
        float decayRate = 0.001f;
        for (int i = 0; i < 16; i++) {
            for (int target : connections.getOrDefault(i, new ArrayList<>())) {
                float currentWeight = neurons[i].getWeightTo(target);
                neurons[i].updateWeight(target, currentWeight * (1 - decayRate));
            }
        }
    }

    public Integer[] getActivationPattern() {
        int positive = 0;
        for (int i = 0; i < 16; i++) {
            float value = neurons[i].getValue();
            if (value > 0){
                positive++;
            }
        }
        Integer[] val = new Integer[positive];
        for (int i = 0; i < positive; i++) {
            float value = neurons[i].getValue();
            if (value > 0){
                val[i] = neurons[i].id;
            }
        }
        return val;
    }

    public NetworkDecision getActiveDecision(UUID decisionId) {
        return activeDecisions.get(decisionId);
    }

    public Collection<NetworkDecision> getActiveDecisions() {
        return activeDecisions.values();
    }

    public List<NetworkDecision> getDecisionHistory() {
        return Collections.unmodifiableList(decisionHistory);
    }

    public UUID getNetworkId() { return networkId; }
    public NetworkType getType() { return type; }
    public float getActivationThreshold() { return activationThreshold; }
    public float getAverageSuccessRate() { return averageSuccessRate; }
    public int getTotalActivations() { return totalActivations; }
    public int getSuccessfulActivations() { return successfulActivations; }

    public static class LowerNeuron {
        private final int id;
        private float value = 0;
        private float bias = (float) (Math.random() * 2 - 1);
        private final Map<Integer, Float> weights = new HashMap<>();
        private NeuronType type = NeuronType.HIDDEN;

        public LowerNeuron(int id) {
            this.id = id;
        }
        public int getId(){return id;}

        public enum NeuronType { INPUT, HIDDEN, OUTPUT }

        public void setType(NeuronType type) { this.type = type; }
        public void setValue(float value) { this.value = value; }
        public float getValue() { return value; }

        public void activate() {
            if (type == NeuronType.INPUT) {
                this.value = 1 / (1 + (float) Math.exp(-value));
            } else {
                this.value = (float) Math.tanh(value + bias);
            }
        }

        public void addConnection(int target, float weight) { weights.put(target, weight); }
        public float getWeightTo(int target) { return weights.getOrDefault(target, 0f); }
        public void updateWeight(int target, float newWeight) { weights.put(target, newWeight); }
        public Map<Integer, Float> getWeights() { return weights; }
    }

    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putUUID("NetworkId", networkId);
        tag.putString("Type", type.name());
        tag.putFloat("ActivationThreshold", activationThreshold);
        tag.putFloat("LearningRate", learningRate);
        tag.putInt("SuccessfulActivations", successfulActivations);
        tag.putInt("TotalActivations", totalActivations);
        tag.putFloat("AverageSuccessRate", averageSuccessRate);

        ListTag neuronList = new ListTag();
        for (int i = 0; i < 16; i++) {
            CompoundTag neuronTag = new CompoundTag();
            neuronTag.putInt("Index", i);
            neuronTag.putFloat("Value", neurons[i].getValue());
            neuronTag.putFloat("Bias", neurons[i].bias);
            neuronTag.putString("Type", neurons[i].type.name());

            CompoundTag weightsTag = new CompoundTag();
            for (Map.Entry<Integer, Float> entry : neurons[i].getWeights().entrySet()) {
                weightsTag.putFloat(String.valueOf(entry.getKey()), entry.getValue());
            }
            neuronTag.put("Weights", weightsTag);
            neuronList.add(neuronTag);
        }
        tag.put("Neurons", neuronList);

        // Save decision history
        ListTag historyList = new ListTag();
        for (NetworkDecision decision : decisionHistory) {
            historyList.add(decision.serializeNBT());
        }
        tag.put("DecisionHistory", historyList);

        return tag;
    }

    public static LowerNeuralNetwork deserializeNBT(CompoundTag tag) {
        UUID networkId = tag.getUUID("NetworkId");
        NetworkType type = NetworkType.valueOf(tag.getString("Type"));

        LowerNeuralNetwork network = new LowerNeuralNetwork(networkId, type);
        network.activationThreshold = tag.getFloat("ActivationThreshold");
        network.learningRate = tag.getFloat("LearningRate");
        network.successfulActivations = tag.getInt("SuccessfulActivations");
        network.totalActivations = tag.getInt("TotalActivations");
        network.averageSuccessRate = tag.getFloat("AverageSuccessRate");

        ListTag neuronList = tag.getList("Neurons", 10);
        for (int i = 0; i < neuronList.size(); i++) {
            CompoundTag neuronTag = neuronList.getCompound(i);
            int index = neuronTag.getInt("Index");

            network.neurons[index].setValue(neuronTag.getFloat("Value"));
            network.neurons[index].bias = neuronTag.getFloat("Bias");
            network.neurons[index].setType(LowerNeuron.NeuronType.valueOf(neuronTag.getString("Type")));

            CompoundTag weightsTag = neuronTag.getCompound("Weights");
            for (String key : weightsTag.getAllKeys()) {
                int target = Integer.parseInt(key);
                float weight = weightsTag.getFloat(key);
                network.neurons[index].addConnection(target, weight);
            }
        }

        network.connections.clear();
        for (int i = 0; i < 16; i++) {
            Map<Integer, Float> weights = network.neurons[i].getWeights();
            if (!weights.isEmpty()) {
                network.connections.put(i, new ArrayList<>(weights.keySet()));
            }
        }

        ListTag historyList = tag.getList("DecisionHistory", 10);
        for (int i = 0; i < historyList.size(); i++) {
            CompoundTag decisionTag = historyList.getCompound(i);
            NetworkDecision decision = NetworkDecision.deserializeNBT(decisionTag);
            network.decisionHistory.add(decision);
        }

        return network;
    }
}