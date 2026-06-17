package com.themarneilx.pyroaxe;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;

public final class PyroAxeSounds {
	public static final SoundEvent LEGACY_ANVIL_LAND = SoundEvents.ANVIL_LAND;
	public static final SoundEvent LEGACY_ANVIL_BREAK = SoundEvents.ANVIL_BREAK;
	public static final SoundEvent DOOR_BREAK = SoundEvents.ZOMBIE_BREAK_WOODEN_DOOR;
	public static final float LEGACY_ANVIL_LAND_PITCH = 0.0F;
	public static final float LEGACY_ANVIL_BREAK_PITCH = 0.0F;
	public static final float DEFAULT_HIT_SOUND_PITCH = 1.0F;

	private PyroAxeSounds() {
	}

	public static void playLegacyHitSoundsAt(ServerLevel level, Entity target) {
		playSoundAt(level, target, LEGACY_ANVIL_LAND, LEGACY_ANVIL_LAND_PITCH);
		playSoundAt(level, target, LEGACY_ANVIL_BREAK, LEGACY_ANVIL_BREAK_PITCH);
		playSoundAt(level, target, DOOR_BREAK, DEFAULT_HIT_SOUND_PITCH);
	}

	private static void playSoundAt(ServerLevel level, Entity target, SoundEvent sound, float pitch) {
		level.playSound(null, target.getX(), target.getY(), target.getZ(), sound, SoundSource.PLAYERS, 1.0F, pitch);
	}
}
