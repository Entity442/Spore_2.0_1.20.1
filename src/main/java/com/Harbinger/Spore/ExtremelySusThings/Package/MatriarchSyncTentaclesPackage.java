package com.Harbinger.Spore.ExtremelySusThings.Package;

import com.Harbinger.Spore.Sentities.Matriarch.Matriarch;
import com.Harbinger.Spore.Sentities.Matriarch.TentacleVectorHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public record MatriarchSyncTentaclesPackage(
        int id,
        int slot,
        List<TentacleVectorHelper> vec3List
) {
    public MatriarchSyncTentaclesPackage {
        vec3List = new ArrayList<>(vec3List);
    }

    public MatriarchSyncTentaclesPackage(FriendlyByteBuf buffer) {
        this(
                buffer.readInt(),
                buffer.readInt(),
                readHelpers(buffer)
        );
    }

    public void encode(FriendlyByteBuf buffer) {
        buffer.writeInt(id);
        buffer.writeInt(slot);

        buffer.writeVarInt(vec3List.size());

        for (TentacleVectorHelper helper : vec3List) {
            Vec3 vec = helper.vec3();
            buffer.writeDouble(vec.x);
            buffer.writeDouble(vec.y);
            buffer.writeDouble(vec.z);
            buffer.writeInt(helper.slot());
            buffer.writeInt(helper.id());
        }
    }

    private static List<TentacleVectorHelper> readHelpers(FriendlyByteBuf buffer) {
        int size = buffer.readVarInt();

        if (size < 0 || size > 4096) {
            throw new IllegalArgumentException(
                    "Invalid tentacle vector count: " + size
            );
        }

        List<TentacleVectorHelper> list = new ArrayList<>(size);

        for (int i = 0; i < size; i++) {
            double x = buffer.readDouble();
            double y = buffer.readDouble();
            double z = buffer.readDouble();
            int segSlot = buffer.readInt();
            int effectId = buffer.readInt();

            list.add(new TentacleVectorHelper(new Vec3(x, y, z), segSlot, effectId));
        }

        return list;
    }

    public static void handle(
            MatriarchSyncTentaclesPackage message,
            Supplier<NetworkEvent.Context> contextSupplier
    ) {
        NetworkEvent.Context context = contextSupplier.get();

        context.enqueueWork(() -> {
            if (!context.getDirection()
                    .getReceptionSide().isClient()) {
                return;
            }

            Minecraft minecraft = Minecraft.getInstance();

            if (minecraft.level == null) return;

            Entity entity = minecraft.level.getEntity(message.id());

            if (!(entity instanceof Matriarch matriarch)) return;

            matriarch.setClientTentacleVectors(
                    message.slot(),
                    message.vec3List()
            );
        });

        context.setPacketHandled(true);
    }
}