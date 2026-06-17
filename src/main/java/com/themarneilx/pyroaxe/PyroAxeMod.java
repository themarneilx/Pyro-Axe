package com.themarneilx.pyroaxe;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.exceptions.CommandSyntaxException;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class PyroAxeMod implements ModInitializer {
	public static final String MOD_ID = "pyroaxe";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> dispatcher.register(
				Commands.literal("pyroaxe")
						.requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
						.executes(context -> givePyroAxe(context.getSource(), PyroAxeItems.createNew(context.getSource().registryAccess())))
						.then(Commands.literal("legacy")
								.executes(context -> givePyroAxe(context.getSource(), PyroAxeItems.createLegacy(context.getSource().registryAccess()))))
						.then(Commands.literal("new")
								.executes(context -> givePyroAxe(context.getSource(), PyroAxeItems.createNew(context.getSource().registryAccess()))))
		));

		LOGGER.info("PyroAxe initialized.");
	}

	private static int givePyroAxe(CommandSourceStack source, ItemStack pyroAxe) throws CommandSyntaxException {
		ServerPlayer player = source.getPlayerOrException();

		if (!player.addItem(pyroAxe)) {
			player.drop(pyroAxe, false);
		}

		PyroAxeEffects.playCommandLightning(player);
		source.sendSuccess(() -> Component.literal("Given Pyro Axe."), false);
		return Command.SINGLE_SUCCESS;
	}
}
