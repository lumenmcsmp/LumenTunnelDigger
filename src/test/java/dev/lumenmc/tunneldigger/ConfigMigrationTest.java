package dev.lumenmc.tunneldigger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ConfigMigrationTest {
	@Test
	void copiesOldFileOnceAndKeepsIt(@TempDir Path dir) throws IOException {
		Files.writeString(dir.resolve(ConfigMigration.OLD_NAME), "{\"stuckTimeoutSeconds\":30}");
		assertTrue(ConfigMigration.migrate(dir));
		assertEquals("{\"stuckTimeoutSeconds\":30}", Files.readString(dir.resolve(ConfigMigration.NEW_NAME)));
		assertTrue(Files.exists(dir.resolve(ConfigMigration.OLD_NAME)));
	}

	@Test
	void neverOverwritesNewFile(@TempDir Path dir) throws IOException {
		Files.writeString(dir.resolve(ConfigMigration.OLD_NAME), "old");
		Files.writeString(dir.resolve(ConfigMigration.NEW_NAME), "new");
		assertFalse(ConfigMigration.migrate(dir));
		assertEquals("new", Files.readString(dir.resolve(ConfigMigration.NEW_NAME)));
	}

	@Test
	void doesNothingWithoutOldFile(@TempDir Path dir) throws IOException {
		assertFalse(ConfigMigration.migrate(dir));
		assertFalse(Files.exists(dir.resolve(ConfigMigration.NEW_NAME)));
	}
}
