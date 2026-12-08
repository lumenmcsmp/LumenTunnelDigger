package dev.lumenmc.tunneldigger.gui;

import dev.lumenmc.tunneldigger.LumenTunnelDiggerConfig;
import dev.lumenmc.tunneldigger.LumenTunnelDiggerMod;
import dev.lumenmc.tunneldigger.model.TunnelShape;
import dev.lumenmc.ui.config.ConfigBuilder;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** The one settings screen, from Mod Menu or from its key. Built with LumenUI's ConfigBuilder. */
public final class SettingsScreen {
	private SettingsScreen() {
	}

	public static void open() {
		Minecraft mc = Minecraft.getInstance();
		mc.setScreenAndShow(create(mc.gui.screen()));
	}

	public static Screen create(Screen parent) {
		LumenTunnelDiggerConfig c = LumenTunnelDiggerConfig.get();
		return ConfigBuilder.create(Component.translatable("lumentunneldigger.config.title"))
				.onSave(() -> {
					c.save();
					LumenTunnelDiggerMod.DIGGER.setShape(c.defaultShape);
				})
				.choice(Component.translatable("lumentunneldigger.config.shape"), List.of(TunnelShape.values()),
						() -> c.defaultShape, v -> c.defaultShape = v, TunnelShape.ONE_BY_TWO,
						s -> Component.literal(s.label()))
				.decimal(Component.translatable("lumentunneldigger.config.look-speed"), () -> c.lookSpeedDegPerTick,
						v -> c.lookSpeedDegPerTick = (float) v, 10.0, 1.0, 90.0)
				.integer(Component.translatable("lumentunneldigger.config.stuck-timeout"), () -> c.stuckTimeoutSeconds,
						v -> c.stuckTimeoutSeconds = v, 8, 1, 120)
				.build(parent);
	}
}
