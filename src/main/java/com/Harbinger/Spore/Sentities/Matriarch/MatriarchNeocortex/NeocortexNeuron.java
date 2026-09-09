package com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex;

import com.Harbinger.Spore.ExtremelySusThings.MatriarchDataStorage;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class NeocortexNeuron {
    private final UUID uuid;
    private int life;
    private final UUID[] synapses = new UUID[4];

    public NeocortexNeuron(UUID uuid, int life) {
        this.uuid = uuid;
        this.life = life;
    }
    public NeocortexNeuron() {
        this.uuid = UUID.randomUUID();
        this.life = 100;
    }

    public void setSynapses(UUID uuid, int val){
        if (val > 3){
            return;
        }
        synapses[val] = uuid;
    }
    public UUID getUuid(){
        return uuid;
    }

    public void ageNeuron(){
        this.life--;
    }
    public void changeNeuron(int e){
        this.life = life+e;
    }
    public int getLife() {
        return life;
    }

    @Nullable
    public NeocortexSynapse getSynapse(int value){
        if (value > 3){
            return null;
        }
        return MatriarchDataStorage.getSynapse(synapses[value]);
    }
    public boolean shouldNeuronDie(){
        return life <= 0;
    }
    public boolean shouldNeuronHurt(){
        boolean value = true;
        for (UUID uuid1 : synapses){
            if (uuid1 != null) {
                value = false;
                break;
            }
        }
        return value;
    }
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putUUID("NeuronId", uuid);
        tag.putInt("Life", life);
        ListTag synapseIds = new ListTag();
        for (UUID uuid1 : synapses) {
            CompoundTag synapse = new CompoundTag();
            if (uuid1 != null) {
                synapse.putUUID("synapses", uuid1);
            } else {
                synapse.putBoolean("empty", true);
            }
            synapseIds.add(synapse);
        }
        tag.put("synapseIds", synapseIds);

        return tag;
    }

    public static NeocortexNeuron deserializeNBT(CompoundTag tag) {
        UUID uuid1 = tag.getUUID("NeuronId");
        int i = tag.getInt("Life");
        NeocortexNeuron neuron = new NeocortexNeuron(uuid1, i);

        ListTag synapseList = tag.getList("synapseIds", 10);
        for (int e = 0; e < synapseList.size() && e < 4; e++) {
            CompoundTag c = synapseList.getCompound(e);
            if (c.contains("synapses")) {
                neuron.setSynapses(c.getUUID("synapses"), e);
            }
        }

        return neuron;
    }
}
