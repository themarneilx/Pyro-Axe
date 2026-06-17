package com.themarneilx.pyroaxe;

import static org.junit.jupiter.api.Assertions.assertSame;

import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class PyroAxeItemsTest {
	@BeforeAll
	static void bootstrapMinecraft() {
		SharedConstants.tryDetectVersion();
		Bootstrap.bootStrap();
	}

	@Test
	void usesNetheriteAxeAsBaseItem() {
		assertSame(Items.NETHERITE_AXE, PyroAxeItems.BASE_ITEM);
	}

	@Test
	void exposesLegacyDiamondAxeBaseItem() {
		assertSame(Items.DIAMOND_AXE, PyroAxeItems.LEGACY_BASE_ITEM);
	}

	@Test
	void exposesNewNetheriteAxeBaseItem() {
		assertSame(Items.NETHERITE_AXE, PyroAxeItems.NEW_BASE_ITEM);
	}
}
