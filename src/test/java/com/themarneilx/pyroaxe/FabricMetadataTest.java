package com.themarneilx.pyroaxe;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

class FabricMetadataTest {
	@Test
	void loadsInSingleplayerClientProcessForIntegratedServerCommands() throws IOException {
		try (InputStream metadata = FabricMetadataTest.class.getResourceAsStream("/fabric.mod.json")) {
			assertTrue(metadata != null, "fabric.mod.json should be present on the test classpath");

			String json = new String(metadata.readAllBytes(), StandardCharsets.UTF_8);
			assertTrue(json.contains("\"environment\": \"*\""), "mod metadata must load in singleplayer and dedicated server");
		}
	}

	@Test
	void registersPlayerDamageMixin() throws IOException {
		try (InputStream metadata = FabricMetadataTest.class.getResourceAsStream("/pyroaxe.mixins.json")) {
			assertTrue(metadata != null, "pyroaxe.mixins.json should be present on the test classpath");

			String json = new String(metadata.readAllBytes(), StandardCharsets.UTF_8);
			assertTrue(json.contains("\"LivingEntityMixin\""), "living entity damage mixin should remain registered");
			assertTrue(json.contains("\"PlayerMixin\""), "player damage mixin must cover PvP targets");
		}
	}

	@Test
	void packagesReleaseVersion102() throws IOException {
		try (InputStream metadata = FabricMetadataTest.class.getResourceAsStream("/fabric.mod.json")) {
			assertTrue(metadata != null, "fabric.mod.json should be present on the test classpath");

			String json = new String(metadata.readAllBytes(), StandardCharsets.UTF_8);
			assertTrue(json.contains("\"version\": \"1.0.2\""), "processed metadata must contain release version 1.0.2");
		}
	}

	@Test
	void targetsMinecraft262() throws IOException {
		try (InputStream metadata = FabricMetadataTest.class.getResourceAsStream("/fabric.mod.json")) {
			assertTrue(metadata != null, "fabric.mod.json should be present on the test classpath");

			String json = new String(metadata.readAllBytes(), StandardCharsets.UTF_8);
			assertTrue(json.contains("\"minecraft\": \"~26.2\""), "mod metadata must target the Minecraft 26.2 release line");
		}
	}
}
