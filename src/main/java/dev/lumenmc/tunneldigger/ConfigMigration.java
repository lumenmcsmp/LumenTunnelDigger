package dev.lumenmc.tunneldigger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** One-time copy of the pre-rename config. The old file is never deleted. */
final class ConfigMigration {
	static final String OLD_NAME = "auto_tunnel_digger.json";
	static final String NEW_NAME = "lumentunneldigger.json";

	private ConfigMigration() {
	}

	/** Copies the old file to the new name if the old exists and the new does not. Returns true if it copied. */
	static boolean migrate(Path configDir) throws IOException {
		Path old = configDir.resolve(OLD_NAME);
		Path fresh = configDir.resolve(NEW_NAME);
		if (Files.exists(old) && !Files.exists(fresh)) {
			Files.copy(old, fresh);
			return true;
		}
		return false;
	}
}
