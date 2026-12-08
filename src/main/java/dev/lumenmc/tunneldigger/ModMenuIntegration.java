package dev.lumenmc.tunneldigger;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import dev.lumenmc.tunneldigger.gui.SettingsScreen;

/** Mod Menu is compile only: without it installed this entrypoint is simply never called. */
public final class ModMenuIntegration implements ModMenuApi {
	@Override
	public ConfigScreenFactory<?> getModConfigScreenFactory() {
		return SettingsScreen::create;
	}
}
