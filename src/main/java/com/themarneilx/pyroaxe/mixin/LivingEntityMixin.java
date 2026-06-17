package com.themarneilx.pyroaxe.mixin;

import com.themarneilx.pyroaxe.PyroAxeItems;
import com.themarneilx.pyroaxe.PyroAxeRules;
import com.themarneilx.pyroaxe.PyroAxeSounds;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
	@Unique
	private boolean pyroaxe$playHitSounds;

	@ModifyVariable(method = "actuallyHurt", at = @At("HEAD"), argsOnly = true, ordinal = 0)
	private float pyroaxe$multiplyPyroAxeDamage(float amount, ServerLevel level, DamageSource source) {
		boolean markedWeapon = PyroAxeItems.isPyroAxe(source.getWeaponItem());
		boolean shouldBoost = PyroAxeRules.shouldBoostDamage(markedWeapon);
		pyroaxe$playHitSounds = PyroAxeRules.shouldPlayHitSounds(markedWeapon);

		return PyroAxeRules.applyDamageMultiplier(amount, shouldBoost);
	}

	@Inject(method = "actuallyHurt", at = @At("RETURN"))
	private void pyroaxe$playHitSounds(ServerLevel level, DamageSource source, float amount, CallbackInfo callbackInfo) {
		if (!pyroaxe$playHitSounds) {
			return;
		}

		Entity attacker = source.getEntity();
		if (attacker instanceof ServerPlayer player) {
			PyroAxeSounds.playLegacyHitSoundsTo(player);
		}

		pyroaxe$playHitSounds = false;
	}
}
