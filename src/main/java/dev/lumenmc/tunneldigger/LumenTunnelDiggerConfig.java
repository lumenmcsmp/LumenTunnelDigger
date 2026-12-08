package dev.lumenmc.tunneldigger;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import dev.lumenmc.tunneldigger.model.TunnelShape;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;

/** Settings in config/lumentunneldigger.json. Migrated once from config/auto_tunnel_digger.json (pre-0.3.0 name); field names unchanged. */
public final class LumenTunnelDiggerConfig {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("lumentunneldigger.json");
	private static LumenTunnelDiggerConfig instance;

	public TunnelShape defaultShape = TunnelShape.ONE_BY_TWO;
	public float lookSpeedDegPerTick = 10.0F;
	public int stuckTimeoutSeconds = 8;

	public static LumenTunnelDiggerConfig get() {
		if (instance == null) {
			instance = load();
		}
		return instance;
	}

	private static LumenTunnelDiggerConfig load() {
		try {
			ConfigMigration.migrate(FILE.getParent());
		} catch (IOException e) {
			LumenTunnelDiggerMod.LOGGER.warn("Could not migrate the old auto_tunnel_digger.json", e);
		}
		if (Files.exists(FILE)) {
			try {
				LumenTunnelDiggerConfig read = GSON.fromJson(Files.readString(FILE, StandardCharsets.UTF_8), LumenTunnelDiggerConfig.class);
				if (read != null) {
					read.sanitize();
					return read;
				}
			} catch (IOException | RuntimeException e) {
				LumenTunnelDiggerMod.LOGGER.warn("Could not read {}, using defaults (copy kept as .broken)", FILE, e);
				ConfigMigration.keepBroken(FILE);
			}
		}
		return new LumenTunnelDiggerConfig();
	}

	void sanitize() {
		if (!Float.isFinite(lookSpeedDegPerTick)) {
			lookSpeedDegPerTick = 10.0F;
		}
		if (defaultShape == null) {
			defaultShape = TunnelShape.ONE_BY_TWO;
		}
		lookSpeedDegPerTick = Math.max(1.0F, Math.min(90.0F, lookSpeedDegPerTick));
		stuckTimeoutSeconds = Math.max(1, Math.min(120, stuckTimeoutSeconds));
	}

	public void save() {
		try {
			Files.writeString(FILE, GSON.toJson(this), StandardCharsets.UTF_8);
		} catch (IOException e) {
			LumenTunnelDiggerMod.LOGGER.warn("Could not save {}", FILE, e);
		}
	}
}
