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

public record MatriarchElectricityPackage(int id, Vec3 start,Vec3 end) {

    public MatriarchElectricityPackage(FriendlyByteBuf buffer) {
        this(
                buffer.readInt(),
                new Vec3(buffer.readDouble(), buffer.readDouble(), buffer.readDouble()),
                new Vec3(buffer.readDouble(), buffer.readDouble(), buffer.readDouble())
        );
    }

    public void encode(FriendlyByteBuf buffer) {
        buffer.writeInt(id);
        buffer.writeDouble(start.x);
        buffer.writeDouble(start.y);
        buffer.writeDouble(start.z);
        buffer.writeDouble(end.x);
        buffer.writeDouble(end.y);
        buffer.writeDouble(end.z);    }



    public static void handle(
            MatriarchElectricityPackage message,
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

            matriarch.addSpark(message.start,message.end);
        });

        context.setPacketHandled(true);
    }
}