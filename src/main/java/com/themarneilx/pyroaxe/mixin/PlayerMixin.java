package com.themarneilx.pyroaxe.mixin;

import com.themarneilx.pyroaxe.PyroAxeItems;
import com.themarneilx.pyroaxe.PyroAxeRules;
import com.themarneilx.pyroaxe.PyroAxeSounds;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public abstract class PlayerMixin {
	@Unique
	private boolean pyroaxe$playPlayerHitSounds;

	@ModifyVariable(method = "actuallyHurt", at = @At("HEAD"), argsOnly = true, ordinal = 0)
	private float pyroaxe$multiplyPyroAxeDamage(float amount, ServerLevel level, DamageSource source) {
		boolean markedWeapon = PyroAxeItems.isPyroAxe(source.getWeaponItem());
		boolean shouldBoost = PyroAxeRules.shouldBoostDamage(markedWeapon);
		pyroaxe$playPlayerHitSounds = PyroAxeRules.shouldPlayHitSounds(markedWeapon);

		return PyroAxeRules.applyDamageMultiplier(amount, shouldBoost);
	}

	@Inject(method = "actuallyHurt", at = @At("RETURN"))
	private void pyroaxe$playHitSounds(ServerLevel level, DamageSource source, float amount, CallbackInfo callbackInfo) {
		if (!pyroaxe$playPlayerHitSounds) {
			return;
		}

		Player target = (Player) (Object) this;
		PyroAxeSounds.playLegacyHitSoundsAt(level, target);
		pyroaxe$playPlayerHitSounds = false;
	}
}
