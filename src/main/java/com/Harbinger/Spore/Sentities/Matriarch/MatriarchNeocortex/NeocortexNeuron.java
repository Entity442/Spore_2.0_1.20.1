package com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex;

import com.Harbinger.Spore.ExtremelySusThings.MatriarchDataStorage;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraftforge.server.ServerLifecycleHooks;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class NeocortexNeuron {
    private static final RandomSource randomSource = RandomSource.create();
    private final UUID uuid;
    private int life;
    private int priority;
    private final UUID[] synapses = new UUID[4];
    private final net.minecraft.resources.ResourceKey<Level> dimension;

    public NeocortexNeuron(UUID uuid, int life, int priority, net.minecraft.resources.ResourceKey<Level> dimension) {
        this.uuid = uuid;
        this.life = life;
        this.priority = priority;
        this.dimension = dimension;
    }
    public NeocortexNeuron(net.minecraft.resources.ResourceKey<Level> dimension) {
        this.dimension = dimension;
        this.uuid = UUID.randomUUID();
        this.life = 100;
        this.priority = randomSource.nextInt(1,101);
    }
    public ServerLevel getDimension() {
        return ServerLifecycleHooks.getCurrentServer().getLevel(dimension);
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
    public void rewardNeuron(){
        this.life = 100;
        this.priority++;
    }
    public void ageNeuron(){
        this.life--;
    }
    public void hurtNeuron(){
        this.priority--;
    }
    public int getPriority() {
        return priority;
    }
    public int getLife() {
        return life;
    }

    @Nullable
    public NeocortexSynapse getSynapse(int value){
        if (value > 3){
            return null;
        }
        MatriarchDataStorage matriarchDataStorage = MatriarchDataStorage.getDataLocation(getDimension());
        return matriarchDataStorage.getSynapse(synapses[value]);
    }
    public boolean shouldNeuronDie(){
        int e = MatriarchDataStorage.getNeurologicRequests().size();
        if (e < 4){
            return false;
        }
        boolean value = true;
        for (UUID uuid1 : synapses){
            if (uuid1 != null) {
                value = false;
                break;
            }
        }
        return value || life <= 0;
    }
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putUUID("NeuronId", uuid);
        tag.putInt("Life", life);
        tag.putInt("Priority", priority);
        tag.putString("Dimension", dimension.location().toString());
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
        int o = tag.getInt("Priority");
        ResourceKey<Level> dimKey = ResourceKey.create(
                Registries.DIMENSION,
                new ResourceLocation(tag.getString("Dimension"))
        );
        NeocortexNeuron neuron = new NeocortexNeuron(uuid1, i, o,dimKey);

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
