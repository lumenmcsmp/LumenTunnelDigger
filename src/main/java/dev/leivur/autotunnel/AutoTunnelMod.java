package dev.leivur.autotunnel;

import com.mojang.blaze3d.platform.InputConstants;
import dev.leivur.autotunnel.gui.SettingsScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AutoTunnelMod implements ClientModInitializer {
	public static final Logger LOGGER = LoggerFactory.getLogger("auto_tunnel_digger");
	public static final TunnelDigger DIGGER = new TunnelDigger();

	private final KeyMapping.Category category = KeyMapping.Category.register(Identifier.parse("auto_tunnel_digger:auto_tunnel_digger"));
	private final KeyMapping toggleKey = new KeyMapping("key.auto_tunnel_digger.toggle", InputConstants.Type.KEYBOARD,
			InputConstants.KEY_PERIOD, category);
	private final KeyMapping configKey = new KeyMapping("key.auto_tunnel_digger.config", InputConstants.Type.KEYBOARD,
			InputConstants.KEY_COMMA, category);

	@Override
	public void onInitializeClient() {
		KeyMappingHelper.registerKeyMapping(toggleKey);
		KeyMappingHelper.registerKeyMapping(configKey);
		Commands.registerCommands(DIGGER);
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (toggleKey.consumeClick()) {
				if (DIGGER.isEnabled()) {
					DIGGER.stop(HudUtils.textTranslatable(ChatFormatting.GREEN, "autotunnel.stop.manual"));
				} else {
					DIGGER.start();
				}
			}
			while (configKey.consumeClick()) {
				if (client.gui.screen() == null) {
					SettingsScreen.open();
				}
			}
			DIGGER.tick();
		});
		LOGGER.info("Auto Tunnel Digger initialized.");
	}
}
