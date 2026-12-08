package dev.lumenmc.tunneldigger;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

/** Turns the camera a few degrees per tick so the vanilla hit-test raycast follows it. */
public final class RotationHelper {
	private RotationHelper() {
	}

	public static boolean smoothLookAt(LocalPlayer player, Vec3 target, float maxDegreesPerTick, float toleranceDegrees) {
		Vec3 eye = player.getEyePosition();
		double dx = target.x - eye.x;
		double dy = target.y - eye.y;
		double dz = target.z - eye.z;
		double horizontalDist = Math.sqrt(dx * dx + dz * dz);
		float desiredYaw = (float) Math.toDegrees(Mth.atan2(dz, dx)) - 90.0F;
		float desiredPitch = (float) -Math.toDegrees(Mth.atan2(dy, horizontalDist));
		return turnToward(player, desiredYaw, desiredPitch, maxDegreesPerTick, toleranceDegrees);
	}

	public static boolean smoothLookYaw(LocalPlayer player, float desiredYaw, float maxDegreesPerTick, float toleranceDegrees) {
		return turnToward(player, desiredYaw, 0.0F, maxDegreesPerTick, toleranceDegrees);
	}

	private static boolean turnToward(LocalPlayer player, float desiredYaw, float desiredPitch, float maxDegreesPerTick,
			float toleranceDegrees) {
		float currentYaw = player.getYRot();
		float currentPitch = player.getXRot();
		float yawDiff = Mth.wrapDegrees(desiredYaw - currentYaw);
		float pitchDiff = Mth.wrapDegrees(desiredPitch - currentPitch);
		player.setYRot(currentYaw + Mth.clamp(yawDiff, -maxDegreesPerTick, maxDegreesPerTick));
		player.setXRot(Mth.clamp(currentPitch + Mth.clamp(pitchDiff, -maxDegreesPerTick, maxDegreesPerTick), -90.0F, 90.0F));
		player.setYHeadRot(player.getYRot());
		return Math.abs(yawDiff) <= toleranceDegrees && Math.abs(pitchDiff) <= toleranceDegrees;
	}
}
