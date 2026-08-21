package com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeuralNetworks;

import com.Harbinger.Spore.ExtremelySusThings.MatriarchDataStorage;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.NeocortexNeuron;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.NeocortexSynapse;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;

import java.util.*;

public class LowerNetworkManager {
    private static final Map<UUID, LowerNeuralNetwork> networks = new HashMap<>();
    private static final Map<UUID, NetworkDecision> allDecisions = new HashMap<>();
    
    public LowerNetworkManager() {
        initializeDefaultNetworks();
    }
    
    private void initializeDefaultNetworks() {
        createNetworkIfMissing(LowerNeuralNetwork.NetworkType.MOB);
        createNetworkIfMissing(LowerNeuralNetwork.NetworkType.ORGANOID);
        createNetworkIfMissing(LowerNeuralNetwork.NetworkType.ATTRIBUTE);
    }
    public static void tickDecision() {
        List<UUID> toRemove = new ArrayList<>();
        for (Map.Entry<UUID, NetworkDecision> entry : allDecisions.entrySet()) {
            NetworkDecision neuron = entry.getValue();
            neuron.tickDecision();

            if (neuron.shouldDie()) {
                toRemove.add(neuron.getUUID());
            }
        }
        for (UUID id : toRemove) {
            allDecisions.remove(id);
        }
    }
    public static LowerNeuralNetwork getNetwork(LowerNeuralNetwork.NetworkType type) {
        for (LowerNeuralNetwork network : networks.values()) {
            if (network.getType() == type) {
                return network;
            }
        }
        return createNetworkIfMissing(type);
    }
    
    private static LowerNeuralNetwork createNetworkIfMissing(LowerNeuralNetwork.NetworkType type) {
        for (LowerNeuralNetwork network : networks.values()) {
            if (network.getType() == type) {
                return network;
            }
        }
        
        LowerNeuralNetwork network = new LowerNeuralNetwork(type);
        networks.put(network.getNetworkId(), network);
        return network;
    }

    public static NeocortexSynapse findSynapseByEntity(String entityId) {
        Collection<NeocortexNeuron> neurons = MatriarchDataStorage.getNeurologicRequests();
        for (NeocortexNeuron neuron : neurons) {
            for (int i = 0; i < 4; i++) {
                NeocortexSynapse synapse = neuron.getSynapse(i);
                if (synapse != null && entityId.equals(synapse.getEntityId())) {
                    return synapse;
                }
            }
        }
        return null;
    }

    public static NetworkDecision processEntity(String entityId, LowerNeuralNetwork.NetworkType type) {
        NeocortexSynapse synapse = findSynapseByEntity(entityId);
        if (synapse == null) {
            return null;
        }
        
        return processSynapse(synapse, entityId, type);
    }

    public static NetworkDecision processSynapse(NeocortexSynapse synapse, String entityId,
                                         LowerNeuralNetwork.NetworkType type) {
        if (synapse == null) {
            return null;
        }

        NeocortexNeuron primary = synapse.getPrimariParent();
        NeocortexNeuron secondary = synapse.getSecondaryParent();

        float input = primary != null ? (float) primary.getPriority() / 100f : 0.5f;

        LowerNeuralNetwork network = getNetwork(type);

        return network.processAndDecide(
            input, 
            synapse.getUuid(), 
            entityId,
            primary,
            secondary
        );
    }

    public Map<LowerNeuralNetwork.NetworkType, NetworkDecision> processAllNetworks(NeocortexSynapse synapse, String entityId) {
        Map<LowerNeuralNetwork.NetworkType, NetworkDecision> decisions = new HashMap<>();
        
        for (LowerNeuralNetwork.NetworkType type : LowerNeuralNetwork.NetworkType.values()) {
            NetworkDecision decision = processSynapse(synapse, entityId, type);
            if (decision != null) {
                decisions.put(type, decision);
                allDecisions.put(decision.getDecisionId(), decision);
            }
        }
        
        return decisions;
    }

    public static void rewardDecision(UUID decisionId, float effectiveness) {
        NetworkDecision decision = allDecisions.get(decisionId);
        if (decision == null) {
            for (LowerNeuralNetwork network : networks.values()) {
                NetworkDecision netDecision = network.getActiveDecision(decisionId);
                if (netDecision != null) {
                    decision = netDecision;
                    break;
                }
            }
        }
        
        if (decision == null) return;

        LowerNeuralNetwork network = getNetwork(decision.getType());
        network.rewardDecision(decisionId, effectiveness);

        allDecisions.put(decisionId, decision);
    }
    

    public static void punishDecision(UUID decisionId, float ineffectiveness) {
        NetworkDecision decision = allDecisions.get(decisionId);
        if (decision == null) {
            for (LowerNeuralNetwork network : networks.values()) {
                NetworkDecision netDecision = network.getActiveDecision(decisionId);
                if (netDecision != null) {
                    decision = netDecision;
                    break;
                }
            }
        }
        
        if (decision == null) return;
        
        LowerNeuralNetwork network = getNetwork(decision.getType());
        network.punishDecision(decisionId, ineffectiveness);
        
        allDecisions.put(decisionId, decision);
    }

    
    public static NetworkDecision getDecision(UUID decisionId) {
        return allDecisions.get(decisionId);
    }
    
    public Collection<NetworkDecision> getAllActiveDecisions() {
        List<NetworkDecision> all = new ArrayList<>();
        for (LowerNeuralNetwork network : networks.values()) {
            all.addAll(network.getActiveDecisions());
        }
        return all;
    }
    
    public String getNetworkSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Lower Neural Networks Summary ===\n");
        for (LowerNeuralNetwork network : networks.values()) {
            sb.append(String.format(
                "%s: Success Rate: %.2f%%, Active Decisions: %d, Activations: %d\n",
                network.getType().name(),
                network.getAverageSuccessRate() * 100,
                network.getActiveDecisions().size(),
                network.getTotalActivations()
            ));
        }
        return sb.toString();
    }

    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        ListTag networkList = new ListTag();
        for (LowerNeuralNetwork network : networks.values()) {
            networkList.add(network.serializeNBT());
        }
        tag.put("Networks", networkList);
        return tag;
    }
    
    public static LowerNetworkManager deserializeNBT(CompoundTag tag) {
        LowerNetworkManager manager = new LowerNetworkManager();
        manager.networks.clear();
        
        ListTag networkList = tag.getList("Networks", 10);
        for (int i = 0; i < networkList.size(); i++) {
            CompoundTag networkTag = networkList.getCompound(i);
            LowerNeuralNetwork network = LowerNeuralNetwork.deserializeNBT(networkTag);
            manager.networks.put(network.getNetworkId(), network);
        }

        for (LowerNeuralNetwork network : manager.networks.values()) {
            for (NetworkDecision decision : network.getDecisionHistory()) {
                manager.allDecisions.put(decision.getDecisionId(), decision);
            }
        }
        
        return manager;
    }
}