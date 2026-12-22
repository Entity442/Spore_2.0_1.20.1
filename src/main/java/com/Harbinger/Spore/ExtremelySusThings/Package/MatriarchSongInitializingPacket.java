package com.Harbinger.Spore.ExtremelySusThings.Package;

import com.Harbinger.Spore.Client.MusicManager.MatriarchMusicHandler;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public record MatriarchSongInitializingPacket(boolean val,boolean far, double health,int ticks) {

    public MatriarchSongInitializingPacket(FriendlyByteBuf buffer) {
        this(buffer.readBoolean(),buffer.readBoolean(),buffer.readDouble(),buffer.readInt());
    }
    public void encode(FriendlyByteBuf buffer) {
        buffer.writeBoolean(val());
        buffer.writeBoolean(far());
        buffer.writeDouble(health());
        buffer.writeInt(ticks());
    }
    public static void handle(MatriarchSongInitializingPacket message, Supplier<NetworkEvent.Context> context) {
        context.get().enqueueWork(() -> {
            if (context.get().getDirection().getReceptionSide().isClient()) {
                MatriarchMusicHandler.handler(message.health(), message.far, message.val,message.ticks);
                System.out.print("Song_Package_Sent");
            }
        });
        context.get().setPacketHandled(true);
    }
}