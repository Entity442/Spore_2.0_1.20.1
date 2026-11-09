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

public record MatriarchBodyPackage(
        int id,
        List<Vec3> vec3List
) {
    public MatriarchBodyPackage {
        vec3List = new ArrayList<>(vec3List);
    }

    public MatriarchBodyPackage(FriendlyByteBuf buffer) {
        this(
                buffer.readInt(),
                readHelpers(buffer)
        );
    }

    public void encode(FriendlyByteBuf buffer) {
        buffer.writeInt(id);

        buffer.writeVarInt(vec3List.size());

        for (Vec3 helper : vec3List) {
            buffer.writeDouble(helper.x);
            buffer.writeDouble(helper.y);
            buffer.writeDouble(helper.z);
        }
    }

    private static List<Vec3> readHelpers(FriendlyByteBuf buffer) {
        int size = buffer.readVarInt();

        if (size < 0 || size > 4096) {
            throw new IllegalArgumentException(
                    "Invalid tentacle vector count: " + size
            );
        }

        List<Vec3> list = new ArrayList<>(size);

        for (int i = 0; i < size; i++) {
            double x = buffer.readDouble();
            double y = buffer.readDouble();
            double z = buffer.readDouble();
            list.add(new Vec3(x, y, z));
        }
        return list;
    }

    public static void handle(
            MatriarchBodyPackage message,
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

            matriarch.addBodyVectors(
                    message.vec3List()
            );
        });

        context.setPacketHandled(true);
    }
}