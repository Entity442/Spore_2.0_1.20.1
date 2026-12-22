package com.Harbinger.Spore.ExtremelySusThings;

import com.Harbinger.Spore.ExtremelySusThings.Package.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

import java.util.concurrent.atomic.AtomicInteger;

public class SporePacketHandler {
    private static final String PROTOCOL_VERSION = "1";
    public static final SimpleChannel INSTANCE = NetworkRegistry.newSimpleChannel(
            new ResourceLocation("spore", "main"),
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );

    private static final AtomicInteger packetId = new AtomicInteger(0);

    public static void registerPackets() {
        INSTANCE.messageBuilder(RequestAdvancementPacket.class, packetId.getAndIncrement())
                .encoder(RequestAdvancementPacket::encode)
                .decoder(RequestAdvancementPacket::new)
                .consumerMainThread(RequestAdvancementPacket::handle)
                .add();
        INSTANCE.messageBuilder(SporeGunFirePacket.class, packetId.getAndIncrement())
                .encoder(SporeGunFirePacket::encode)
                .decoder(SporeGunFirePacket::new)
                .consumerMainThread(SporeGunFirePacket::handle)
                .add();

        INSTANCE.messageBuilder(SyncAdvancementPacket.class, packetId.getAndIncrement())
                .encoder(SyncAdvancementPacket::encode)
                .decoder(SyncAdvancementPacket::new)
                .consumerMainThread(SyncAdvancementPacket::handle)
                .add();
        INSTANCE.messageBuilder(AdvancementGivingPackage.class, packetId.getAndIncrement())
                .encoder(AdvancementGivingPackage::encode)
                .decoder(AdvancementGivingPackage::new)
                .consumerMainThread(AdvancementGivingPackage::handle)
                .add();
        INSTANCE.messageBuilder(OpenGraftingScreenPacket.class, packetId.getAndIncrement())
                .encoder(OpenGraftingScreenPacket::encode)
                .decoder(OpenGraftingScreenPacket::new)
                .consumerMainThread(OpenGraftingScreenPacket::handle)
                .add();
        INSTANCE.messageBuilder(OpenSurgeryScreenPacket.class, packetId.getAndIncrement())
                .encoder(OpenSurgeryScreenPacket::encode)
                .decoder(OpenSurgeryScreenPacket::new)
                .consumerMainThread(OpenSurgeryScreenPacket::handle)
                .add();
        INSTANCE.messageBuilder(SporeGunFireSyncPacket.class, packetId.getAndIncrement())
                .encoder(SporeGunFireSyncPacket::encode)
                .decoder(SporeGunFireSyncPacket::new)
                .consumerMainThread(SporeGunFireSyncPacket::handle)
                .add();
        INSTANCE.messageBuilder(SongInitializingPacket.class, packetId.getAndIncrement())
                .encoder(SongInitializingPacket::encode)
                .decoder(SongInitializingPacket::new)
                .consumerMainThread(SongInitializingPacket::handle)
                .add();
        INSTANCE.messageBuilder(MatriarchSongInitializingPacket.class, packetId.getAndIncrement())
                .encoder(MatriarchSongInitializingPacket::encode)
                .decoder(MatriarchSongInitializingPacket::new)
                .consumerMainThread(MatriarchSongInitializingPacket::handle)
                .add();
        INSTANCE.messageBuilder(SpecterJumpscarePacket.class, packetId.getAndIncrement())
                .encoder(SpecterJumpscarePacket::encode)
                .decoder(SpecterJumpscarePacket::new)
                .consumerMainThread(SpecterJumpscarePacket::handle)
                .add();
        INSTANCE.messageBuilder(MatriarchSyncTentaclesPackage.class, packetId.getAndIncrement())
                .encoder(MatriarchSyncTentaclesPackage::encode)
                .decoder(MatriarchSyncTentaclesPackage::new)
                .consumerMainThread(MatriarchSyncTentaclesPackage::handle)
                .add();
        INSTANCE.messageBuilder(MatriarchElectricityPackage.class, packetId.getAndIncrement())
                .encoder(MatriarchElectricityPackage::encode)
                .decoder(MatriarchElectricityPackage::new)
                .consumerMainThread(MatriarchElectricityPackage::handle)
                .add();
    }
    public static <T> void sendToServer(T packet) {
        INSTANCE.sendToServer(packet);
    }

    public static <T> void sendToClient(T packet, ServerPlayer player) {
        INSTANCE.send(PacketDistributor.PLAYER.with(() -> player), packet);
    }
}