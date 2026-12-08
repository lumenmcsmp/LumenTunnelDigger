package dev.lumenmc.tunneldigger;

import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;

/** When the digger must let go of the controls, and what counts as lava. */
final class SafetyStop {
	private SafetyStop() {
	}

	/** @return the translation key of the reason to stop, or null to keep digging */
	static String reason(boolean noWorld, boolean dead, boolean playerOrWorldChanged, boolean screenOpen) {
		if (noWorld) {
			return "lumentunneldigger.stop.no-world";
		}
		if (dead) {
			return "lumentunneldigger.stop.died";
		}
		if (playerOrWorldChanged) {
			return "lumentunneldigger.stop.world-changed";
		}
		return screenOpen ? "lumentunneldigger.stop.screen" : null;
	}

	/** Source and flowing lava are different fluid types. */
	static boolean isLava(FluidState fluid) {
		return fluid.getType() == Fluids.LAVA || fluid.getType() == Fluids.FLOWING_LAVA;
	}
}
