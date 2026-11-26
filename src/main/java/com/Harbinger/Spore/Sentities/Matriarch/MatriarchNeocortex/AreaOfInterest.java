package com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class AreaOfInterest {
    private final UUID uuid;
    private final BlockPos initialPosition;
    private final List<BlockPos> positionsOfInterest = new ArrayList<>();
    private final List<String> entityIDs = new ArrayList<>();
    private final List<UUID> playerIDs = new ArrayList<>();
    private final int maxLife;
    private int life = 0;

    public AreaOfInterest(UUID uuid, BlockPos initialPosition, int maxLife) {
        this.uuid = uuid;
        this.initialPosition = initialPosition;
        this.maxLife = maxLife;
    }
    public AreaOfInterest(BlockPos initialPosition) {
        this.initialPosition = initialPosition;
        this.maxLife = 1200;
        this.uuid = UUID.randomUUID();
    }
    public void addPositions(BlockPos pos){
        positionsOfInterest.add(pos);
        life = 0;
    }
    public void addEntity(String val){
        entityIDs.add(val);
        life = 0;
    }
    public void addPlayer(UUID uuid){
        playerIDs.add(uuid);
        life = 0;
    }
    public boolean canDie(){
        return life >= maxLife;
    }

    public void tick(){
        if (life < maxLife){
            life++;
        }
    }
    public List<BlockPos> getPositionsOfInterest(){
        return positionsOfInterest;
    }
    public List<String> getEntityIDs(){
        return entityIDs;
    }
    public List<UUID> getPlayerIDs(){
        return playerIDs;
    }
    public UUID getUuid(){return uuid;}
    public BlockPos position(){return initialPosition;}


    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putUUID("UUID", uuid);
        tag.putLong("InitialPosition", initialPosition.asLong());
        tag.putInt("MaxLife", maxLife);
        tag.putInt("Life", life);

        ListTag positionsTag = new ListTag();
        for (BlockPos pos : positionsOfInterest) {
            positionsTag.add(LongTag.valueOf(pos.asLong()));
        }
        tag.put("PositionsOfInterest", positionsTag);

        ListTag entitiesTag = new ListTag();
        for (String id : entityIDs) {
            entitiesTag.add(StringTag.valueOf(id));
        }
        tag.put("EntityIDs", entitiesTag);

        ListTag playersTag = new ListTag();
        for (UUID player : playerIDs) {
            playersTag.add(StringTag.valueOf(player.toString()));
        }
        tag.put("PlayerIDs", playersTag);
        return tag;
    }

    public static AreaOfInterest deserializeNBT(CompoundTag tag) {
        UUID uuid = tag.getUUID("UUID");
        BlockPos initialPosition = BlockPos.of(tag.getLong("InitialPosition"));
        int maxLife = tag.getInt("MaxLife");
        AreaOfInterest area = new AreaOfInterest(
                uuid,
                initialPosition,
                maxLife
        );
        area.life = tag.getInt("Life");

        ListTag positionsTag = tag.getList(
                "PositionsOfInterest",
                Tag.TAG_LONG
        );

        for (Tag value : positionsTag) {
            LongTag posTag = (LongTag) value;
            area.positionsOfInterest.add(BlockPos.of(posTag.getAsLong()));
        }

        ListTag entitiesTag = tag.getList(
                "EntityIDs",
                Tag.TAG_STRING
        );

        for (int i = 0; i < entitiesTag.size(); i++) {
            area.entityIDs.add(entitiesTag.getString(i));
        }

        ListTag playersTag = tag.getList(
                "PlayerIDs",
                Tag.TAG_STRING
        );

        for (int i = 0; i < playersTag.size(); i++) {
            area.playerIDs.add(
                    UUID.fromString(playersTag.getString(i))
            );
        }
        return area;
    }

}
