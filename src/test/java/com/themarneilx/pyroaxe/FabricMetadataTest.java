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
}
