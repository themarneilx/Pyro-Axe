package com.themarneilx.pyroaxe;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import net.minecraft.SharedConstants;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class PyroAxeEffectsTest {
	@BeforeAll
	static void bootstrapMinecraft() {
		SharedConstants.tryDetectVersion();
		Bootstrap.bootStrap();
	}

	@Test
	void commandLightningPacketSpawnsLightningOnlyOnTheClient() {
		UUID uuid = UUID.fromString("00000000-0000-0000-0000-000000000001");

		ClientboundAddEntityPacket packet = PyroAxeEffects.createCommandLightningPacket(42, uuid, 1.0D, 2.0D, 3.0D);

		assertEquals(42, packet.getId());
		assertEquals(uuid, packet.getUUID());
		assertSame(EntityTypes.LIGHTNING_BOLT, packet.getType());
		assertEquals(1.0D, packet.getX(), 0.0001D);
		assertEquals(2.0D, packet.getY(), 0.0001D);
		assertEquals(3.0D, packet.getZ(), 0.0001D);
		assertEquals(0, packet.getData());
		assertEquals(Vec3.ZERO, packet.getMovement());
	}

	@Test
	void commandLightningOnlyBroadcastsToNearbyPlayers() {
		assertTrue(PyroAxeEffects.isWithinCommandLightningViewDistance(0.0D));
		assertTrue(PyroAxeEffects.isWithinCommandLightningViewDistance(
				PyroAxeEffects.COMMAND_LIGHTNING_VIEW_DISTANCE * PyroAxeEffects.COMMAND_LIGHTNING_VIEW_DISTANCE
		));
	}
}
