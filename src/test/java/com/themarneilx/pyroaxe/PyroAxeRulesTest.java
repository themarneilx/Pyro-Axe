package com.themarneilx.pyroaxe;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PyroAxeRulesTest {
	@Test
	void triplesDamageWhenBoosted() {
		assertEquals(18.0F, PyroAxeRules.applyDamageMultiplier(6.0F, true));
	}

	@Test
	void keepsDamageWhenNotBoosted() {
		assertEquals(6.0F, PyroAxeRules.applyDamageMultiplier(6.0F, false));
	}

	@Test
	void usesPreCombatStyleAttackSpeed() {
		assertEquals(13.0D, PyroAxeRules.ATTACK_SPEED);
	}

	@Test
	void boostsDamageForMarkedWeaponsRegardlessOfBurningState() {
		assertEquals(true, PyroAxeRules.shouldBoostDamage(true));
		assertEquals(false, PyroAxeRules.shouldBoostDamage(false));
	}

	@Test
	void playsHitSoundsForMarkedWeaponsEvenWhenTargetIsNotBurning() {
		assertEquals(true, PyroAxeRules.shouldPlayHitSounds(true));
		assertEquals(false, PyroAxeRules.shouldPlayHitSounds(false));
	}

	@Test
	void usesRecoveredIronHillsLore() {
		assertEquals("I come from the iron hills.", PyroAxeRules.LORE);
	}
}
