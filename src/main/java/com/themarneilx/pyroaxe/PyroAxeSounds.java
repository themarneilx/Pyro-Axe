package com.themarneilx.pyroaxe;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundSoundEntityPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

public final class PyroAxeSounds {
	public static final SoundEvent LEGACY_ANVIL_LAND = SoundEvents.ANVIL_LAND;
	public static final SoundEvent LEGACY_ANVIL_BREAK = SoundEvents.ANVIL_BREAK;
	public static final SoundEvent DOOR_BREAK = SoundEvents.ZOMBIE_BREAK_WOODEN_DOOR;
	public static final float LEGACY_ANVIL_LAND_PITCH = 0.0F;
	public static final float LEGACY_ANVIL_BREAK_PITCH = 0.0F;
	public static final float DEFAULT_HIT_SOUND_PITCH = 1.0F;

	private PyroAxeSounds() {
	}

	public static void playLegacyHitSoundsTo(ServerPlayer player) {
		playSoundTo(player, LEGACY_ANVIL_LAND, LEGACY_ANVIL_LAND_PITCH);
		playSoundTo(player, LEGACY_ANVIL_BREAK, LEGACY_ANVIL_BREAK_PITCH);
		playSoundTo(player, DOOR_BREAK, DEFAULT_HIT_SOUND_PITCH);
	}

	private static void playSoundTo(ServerPlayer player, SoundEvent sound, float pitch) {
		player.connection.send(new ClientboundSoundEntityPacket(
				BuiltInRegistries.SOUND_EVENT.wrapAsHolder(sound),
				SoundSource.PLAYERS,
				player,
				1.0F,
				pitch,
				player.getRandom().nextLong()));
	}
}
