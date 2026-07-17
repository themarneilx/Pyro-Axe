package com.themarneilx.pyroaxe;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.phys.Vec3;

public final class PyroAxeEffects {
	public static final double COMMAND_LIGHTNING_VIEW_DISTANCE = 64.0D;

	private static final double COMMAND_LIGHTNING_VIEW_DISTANCE_SQUARED =
			COMMAND_LIGHTNING_VIEW_DISTANCE * COMMAND_LIGHTNING_VIEW_DISTANCE;
	private static final AtomicInteger NEXT_FAKE_LIGHTNING_ID = new AtomicInteger(Integer.MAX_VALUE);

	private PyroAxeEffects() {
	}

	public static void playCommandLightning(ServerPlayer player) {
		ServerLevel level = player.level();
		ClientboundAddEntityPacket packet = createCommandLightningPacket(
				NEXT_FAKE_LIGHTNING_ID.getAndDecrement(),
				UUID.randomUUID(),
				player.getX(),
				player.getY(),
				player.getZ()
		);

		for (ServerPlayer viewer : level.getPlayers(viewer -> isWithinCommandLightningViewDistance(viewer.distanceToSqr(player)))) {
			viewer.connection.send(packet);
		}
	}

	static ClientboundAddEntityPacket createCommandLightningPacket(int entityId, UUID uuid, double x, double y, double z) {
		return new ClientboundAddEntityPacket(
				entityId,
				uuid,
				x,
				y,
				z,
				0.0F,
				0.0F,
				EntityTypes.LIGHTNING_BOLT,
				0,
				Vec3.ZERO,
				0.0D
		);
	}

	static boolean isWithinCommandLightningViewDistance(double distanceSquared) {
		return distanceSquared <= COMMAND_LIGHTNING_VIEW_DISTANCE_SQUARED;
	}
}
