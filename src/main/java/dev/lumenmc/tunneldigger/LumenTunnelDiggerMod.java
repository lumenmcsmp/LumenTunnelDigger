package dev.lumenmc.tunneldigger;

import com.mojang.blaze3d.platform.InputConstants;
import dev.lumenmc.tunneldigger.gui.SettingsScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LumenTunnelDiggerMod implements ClientModInitializer {
	public static final Logger LOGGER = LoggerFactory.getLogger("lumentunneldigger");
	public static final TunnelDigger DIGGER = new TunnelDigger();

	private final KeyMapping.Category category = KeyMapping.Category.register(Identifier.parse("lumentunneldigger:lumentunneldigger"));
	private final KeyMapping toggleKey = new KeyMapping("key.lumentunneldigger.toggle", InputConstants.Type.KEYBOARD,
			InputConstants.UNKNOWN.getValue(), category);
	private final KeyMapping configKey = new KeyMapping("key.lumentunneldigger.config", InputConstants.Type.KEYBOARD,
			InputConstants.UNKNOWN.getValue(), category);

	@Override
	public void onInitializeClient() {
		KeyMappingHelper.registerKeyMapping(toggleKey);
		KeyMappingHelper.registerKeyMapping(configKey);
		Commands.registerCommands(DIGGER);
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (toggleKey.consumeClick()) {
				if (DIGGER.isEnabled()) {
					DIGGER.stop(HudUtils.textTranslatable(ChatFormatting.GREEN, "lumentunneldigger.stop.manual"));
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
		LOGGER.info("Lumen Tunnel Digger initialized.");
	}
}
