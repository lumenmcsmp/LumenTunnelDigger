package dev.leivur.autotunnel;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import dev.leivur.autotunnel.model.TunnelShape;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;

/** Settings in config/auto_tunnel_digger.json. Same file and field names as 0.1.0. */
public final class AutoTunnelConfig {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("auto_tunnel_digger.json");
	private static AutoTunnelConfig instance;

	public TunnelShape defaultShape = TunnelShape.ONE_BY_TWO;
	public float lookSpeedDegPerTick = 10.0F;
	public int stuckTimeoutSeconds = 8;

	public static AutoTunnelConfig get() {
		if (instance == null) {
			instance = load();
		}
		return instance;
	}

	private static AutoTunnelConfig load() {
		if (Files.exists(FILE)) {
			try {
				AutoTunnelConfig read = GSON.fromJson(Files.readString(FILE, StandardCharsets.UTF_8), AutoTunnelConfig.class);
				if (read != null) {
					read.sanitize();
					return read;
				}
			} catch (IOException | RuntimeException e) {
				AutoTunnelMod.LOGGER.warn("Could not read {}, using defaults", FILE, e);
			}
		}
		return new AutoTunnelConfig();
	}

	private void sanitize() {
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
			AutoTunnelMod.LOGGER.warn("Could not save {}", FILE, e);
		}
	}
}
