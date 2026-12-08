package dev.lumenmc.tunneldigger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.level.material.Fluids;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class SafetyStopTest {
	@BeforeAll
	static void boot() {
		SharedConstants.tryDetectVersion();
		Bootstrap.bootStrap();
	}

	@Test
	void flowingLavaIsLava() {
		assertTrue(SafetyStop.isLava(Fluids.LAVA.defaultFluidState()));
		assertTrue(SafetyStop.isLava(Fluids.FLOWING_LAVA.defaultFluidState()));
		assertFalse(SafetyStop.isLava(Fluids.FLOWING_WATER.defaultFluidState()));
		assertFalse(SafetyStop.isLava(Fluids.EMPTY.defaultFluidState()));
	}

	@Test
	void stopsOnDeathRespawnAndScreens() {
		assertNull(SafetyStop.reason(false, false, false, false));
		assertEquals("lumentunneldigger.stop.no-world", SafetyStop.reason(true, false, false, false));
		assertEquals("lumentunneldigger.stop.died", SafetyStop.reason(false, true, false, true));
		assertEquals("lumentunneldigger.stop.world-changed", SafetyStop.reason(false, false, true, false));
		assertEquals("lumentunneldigger.stop.screen", SafetyStop.reason(false, false, false, true));
	}

	@Test
	void brokenConfigIsCopied(@TempDir Path dir) throws Exception {
		Path file = Files.writeString(dir.resolve("lumentunneldigger.json"), "{broken");
		ConfigMigration.keepBroken(file);
		assertEquals("{broken", Files.readString(dir.resolve("lumentunneldigger.json.broken")));
	}
}
