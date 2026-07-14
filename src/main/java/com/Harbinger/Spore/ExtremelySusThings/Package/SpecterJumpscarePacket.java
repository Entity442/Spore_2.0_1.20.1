package com.Harbinger.Spore.ExtremelySusThings.Package;

import com.Harbinger.Spore.Client.SpecificClientEvents;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;


public record SpecterJumpscarePacket(){
    public SpecterJumpscarePacket(FriendlyByteBuf buffer) {
        this();
    }
    public void encode(FriendlyByteBuf buffer) {
    }
    public static void handle(SpecterJumpscarePacket message, Supplier<NetworkEvent.Context> context) {
        context.get().enqueueWork(() -> {
            if (context.get().getDirection().getReceptionSide().isClient()) {
                SpecificClientEvents.setSpecterTicks();
            }
        });
        context.get().setPacketHandled(true);
    }
}