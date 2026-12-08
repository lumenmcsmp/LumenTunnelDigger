package dev.lumenmc.tunneldigger;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public final class HudUtils {
	private HudUtils() {
	}

	public static void chatMessage(Component component) {
		Minecraft mc = Minecraft.getInstance();
		if (mc.player != null) {
			mc.player.sendSystemMessage(component);
		}
	}

	public static Component textTranslatable(ChatFormatting color, String key, Object... args) {
		return Component.translatable(key, args).withStyle(color);
	}
}
