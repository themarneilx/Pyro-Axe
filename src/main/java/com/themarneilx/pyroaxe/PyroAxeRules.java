package com.themarneilx.pyroaxe;

public final class PyroAxeRules {
	public static final String ITEM_NAME = "Pyro Axe";
	public static final String LORE = "I come from the iron hills.";
	public static final double ATTACK_SPEED = 13.0D;
	public static final double ATTACK_DAMAGE = 8.0D;
	public static final float DAMAGE_MULTIPLIER = 3.0F;

	private PyroAxeRules() {
	}

	public static float applyDamageMultiplier(float damage, boolean boosted) {
		if (!boosted) {
			return damage;
		}

		return damage * DAMAGE_MULTIPLIER;
	}

	public static boolean shouldBoostDamage(boolean markedWeapon) {
		return markedWeapon;
	}

	public static boolean shouldPlayHitSounds(boolean markedWeapon) {
		return markedWeapon;
	}
}
