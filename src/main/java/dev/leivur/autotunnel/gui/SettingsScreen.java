package dev.leivur.autotunnel.gui;

import dev.leivur.autotunnel.AutoTunnelConfig;
import dev.leivur.autotunnel.AutoTunnelMod;
import dev.leivur.autotunnel.model.TunnelShape;
import dev.leivur.ui.config.ConfigBuilder;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** The one settings screen, from Mod Menu or from its key. Built with LeivurUI's ConfigBuilder. */
public final class SettingsScreen {
	private SettingsScreen() {
	}

	public static void open() {
		Minecraft mc = Minecraft.getInstance();
		mc.setScreenAndShow(create(mc.gui.screen()));
	}

	public static Screen create(Screen parent) {
		AutoTunnelConfig c = AutoTunnelConfig.get();
		return ConfigBuilder.create(Component.translatable("autotunnel.config.title"))
				.onSave(() -> {
					c.save();
					AutoTunnelMod.DIGGER.setShape(c.defaultShape);
				})
				.choice(Component.translatable("autotunnel.config.shape"), List.of(TunnelShape.values()),
						() -> c.defaultShape, v -> c.defaultShape = v, TunnelShape.ONE_BY_TWO,
						s -> Component.literal(s.label()))
				.decimal(Component.translatable("autotunnel.config.look-speed"), () -> c.lookSpeedDegPerTick,
						v -> c.lookSpeedDegPerTick = (float) v, 10.0, 1.0, 90.0)
				.integer(Component.translatable("autotunnel.config.stuck-timeout"), () -> c.stuckTimeoutSeconds,
						v -> c.stuckTimeoutSeconds = v, 8, 1, 120)
				.build(parent);
	}
}
