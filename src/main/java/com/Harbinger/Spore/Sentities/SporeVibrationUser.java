package com.Harbinger.Spore.Sentities;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.GameEventTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.gameevent.PositionSource;
import net.minecraft.world.level.gameevent.vibrations.VibrationSystem;
import org.jetbrains.annotations.Nullable;

public class SporeVibrationUser implements VibrationSystem.User {
    private final SporeVibrationParameters living;
    private final PositionSource positionSource;

    public SporeVibrationUser(SporeVibrationParameters living) {
        this.living = living;
        positionSource = living.getPositionSource();
    }

    @Override
    public int getListenerRadius() {
        return 20;
    }
    public boolean canTriggerAvoidVibration() {
        return true;
    }
    @Override
    public PositionSource getPositionSource() {
        return positionSource;
    }

    @Override
    public boolean canReceiveVibration(ServerLevel serverLevel, BlockPos blockPos, GameEvent gameEvent, GameEvent.Context context) {
        return true;
    }

    @Override
    public void onReceiveVibration(ServerLevel serverLevel, BlockPos blockPos, GameEvent gameEvent, @Nullable Entity entity, @Nullable Entity entity1, float v) {
        living.setTargetedLocation(serverLevel,blockPos);
    }
    public TagKey<GameEvent> getListenableEvents() {
        return GameEventTags.WARDEN_CAN_LISTEN;
    }
}
