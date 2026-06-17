package com.themarneilx.pyroaxe;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertEquals;

import net.minecraft.SharedConstants;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.entity.Entity;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class PyroAxeSoundsTest {
	@BeforeAll
	static void bootstrapMinecraft() {
		SharedConstants.tryDetectVersion();
		Bootstrap.bootStrap();
	}

	@Test
	void usesRecoveredLegacyHitSounds() {
		assertSame(SoundEvents.ANVIL_LAND, PyroAxeSounds.LEGACY_ANVIL_LAND);
		assertSame(SoundEvents.ANVIL_BREAK, PyroAxeSounds.LEGACY_ANVIL_BREAK);
		assertSame(SoundEvents.ZOMBIE_BREAK_WOODEN_DOOR, PyroAxeSounds.DOOR_BREAK);
	}

	@Test
	void usesZeroPitchForLegacyAnvilLandSound() {
		assertEquals(0.0F, PyroAxeSounds.LEGACY_ANVIL_LAND_PITCH, 0.0001F);
	}

	@Test
	void usesZeroPitchForLegacyAnvilBreakSound() {
		assertEquals(0.0F, PyroAxeSounds.LEGACY_ANVIL_BREAK_PITCH, 0.0001F);
	}

	@Test
	void exposesTargetLocationHitSoundPlayback() throws NoSuchMethodException {
		PyroAxeSounds.class.getDeclaredMethod("playLegacyHitSoundsAt", ServerLevel.class, Entity.class);
	}
}
