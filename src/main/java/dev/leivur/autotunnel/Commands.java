package dev.leivur.autotunnel;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.leivur.autotunnel.model.TunnelShape;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

/** /autotunnel (alias /at): toggle, start, stop, shape 1x2|2x2|3x3|5x5, status. */
public final class Commands {
	private Commands() {
	}

	public static void registerCommands(TunnelDigger digger) {
		register("autotunnel", digger);
		register("at", digger);
	}

	private static void register(String base, TunnelDigger digger) {
		ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
			LiteralArgumentBuilder<FabricClientCommandSource> shape = ClientCommands.literal("shape");
			for (TunnelShape s : TunnelShape.values()) {
				shape.then(ClientCommands.literal(s.label()).executes(ctx -> setShape(digger, s)));
			}
			dispatcher.register(ClientCommands.literal(base)
					.executes(ctx -> toggle(digger))
					.then(ClientCommands.literal("start").executes(ctx -> {
						digger.start();
						return 1;
					}))
					.then(ClientCommands.literal("stop").executes(ctx -> {
						stop(digger);
						return 1;
					}))
					.then(shape)
					.then(ClientCommands.literal("status").executes(ctx -> {
						ctx.getSource().sendFeedback(statusMessage(digger));
						return 1;
					})));
		});
	}

	private static void stop(TunnelDigger digger) {
		digger.stop(HudUtils.textTranslatable(ChatFormatting.GREEN, "autotunnel.stop.manual"));
	}

	private static int toggle(TunnelDigger digger) {
		if (digger.isEnabled()) {
			stop(digger);
		} else {
			digger.start();
		}
		return 1;
	}

	private static int setShape(TunnelDigger digger, TunnelShape shape) {
		digger.setShape(shape);
		HudUtils.chatMessage(HudUtils.textTranslatable(ChatFormatting.GREEN, "autotunnel.shape-set", shape.width(), shape.height()));
		return 1;
	}

	private static Component statusMessage(TunnelDigger digger) {
		TunnelShape shape = digger.getShape();
		boolean on = digger.isEnabled();
		return HudUtils.textTranslatable(on ? ChatFormatting.YELLOW : ChatFormatting.GRAY,
				on ? "autotunnel.status.running" : "autotunnel.status.idle", shape.width(), shape.height());
	}
}
