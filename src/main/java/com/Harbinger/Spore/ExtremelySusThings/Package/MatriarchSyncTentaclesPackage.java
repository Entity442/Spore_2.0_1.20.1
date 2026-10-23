
package com.Harbinger.Spore.ExtremelySusThings.Package;

import com.Harbinger.Spore.Sentities.Matriarch.Matriarch;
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
        List<Vec3> vec3List
) {
    public MatriarchSyncTentaclesPackage {
        vec3List = new ArrayList<>(vec3List);
    }

    public MatriarchSyncTentaclesPackage(FriendlyByteBuf buffer) {
        this(
                buffer.readInt(),
                buffer.readInt(),
                readVectors(buffer)
        );
    }

    public void encode(FriendlyByteBuf buffer) {
        buffer.writeInt(id);
        buffer.writeInt(slot);

        buffer.writeVarInt(vec3List.size());

        for (Vec3 vec : vec3List) {
            buffer.writeDouble(vec.x);
            buffer.writeDouble(vec.y);
            buffer.writeDouble(vec.z);
        }
    }

    private static List<Vec3> readVectors(FriendlyByteBuf buffer) {
        int size = buffer.readVarInt();

        if (size < 0 || size > 4096) {
            throw new IllegalArgumentException(
                    "Invalid tentacle vector count: " + size
            );
        }

        List<Vec3> vectors = new ArrayList<>(size);

        for (int i = 0; i < size; i++) {
            double x = buffer.readDouble();
            double y = buffer.readDouble();
            double z = buffer.readDouble();

            vectors.add(new Vec3(x, y, z));
        }

        return vectors;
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
