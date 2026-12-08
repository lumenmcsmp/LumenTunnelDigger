package dev.lumenmc.tunneldigger;

import dev.lumenmc.tunneldigger.model.TunnelShape;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/** Drives the real attack and forward keys each tick, so vanilla handles tool speed, reach and swing. */
public final class TunnelDigger {
	private static final float AIM_TOLERANCE_DEG = 3.0F;

	private boolean enabled;
	private TunnelShape shape = LumenTunnelDiggerConfig.get().defaultShape;
	private Direction forward = Direction.NORTH;
	private BlockPos currentTarget;
	private LocalPlayer startPlayer;
	private Level startLevel;
	private int stuckTicks;

	public boolean isEnabled() {
		return enabled;
	}

	public TunnelShape getShape() {
		return shape;
	}

	public void setShape(TunnelShape shape) {
		this.shape = shape;
	}

	public boolean start() {
		LocalPlayer player = Minecraft.getInstance().player;
		if (player == null) {
			return false;
		}
		startPlayer = player;
		startLevel = Minecraft.getInstance().level;
		forward = Direction.fromYRot(player.getYRot());
		currentTarget = null;
		stuckTicks = 0;
		enabled = true;
		HudUtils.chatMessage(HudUtils.textTranslatable(ChatFormatting.GREEN, "lumentunneldigger.start",
				shape.width(), shape.height(), forward.getName()));
		return true;
	}

	public void stop(Component reason) {
		if (enabled && reason != null) {
			HudUtils.chatMessage(reason);
		}
		enabled = false;
		currentTarget = null;
		startPlayer = null;
		startLevel = null;
		releaseKeys();
	}

	private void releaseKeys() {
		Options options = Minecraft.getInstance().options;
		options.keyAttack.setDown(false);
		options.keyUp.setDown(false);
	}

	public void tick() {
		if (!enabled) {
			return;
		}
		Minecraft mc = Minecraft.getInstance();
		LocalPlayer player = mc.player;
		boolean noWorld = player == null || mc.level == null;
		String reason = SafetyStop.reason(noWorld, !noWorld && !player.isAlive(),
				!noWorld && (player != startPlayer || mc.level != startLevel), mc.gui.screen() != null);
		if (reason != null) {
			stop(HudUtils.textTranslatable(ChatFormatting.RED, reason));
			return;
		}
		Options options = mc.options;
		Direction right = forward.getClockWise();
		BlockPos feet = player.blockPosition();
		BlockPos target = null;
		boolean lavaAhead = false;

		// The whole cross-section is checked for lava before anything is mined.
		for (TunnelShape.Cell cell : shape.cells()) {
			BlockPos pos = feet.relative(forward, 1).relative(right, cell.lateral()).above(cell.vertical());
			BlockState state = mc.level.getBlockState(pos);
			if (!state.getFluidState().isEmpty()) {
				lavaAhead |= SafetyStop.isLava(state.getFluidState());
			} else if (!state.isAir() && target == null) {
				target = pos;
			}
		}

		if (lavaAhead) {
			stop(HudUtils.textTranslatable(ChatFormatting.RED, "lumentunneldigger.stop.lava"));
		} else if (target != null) {
			mineTarget(player, options, target);
		} else {
			advance(player, options, feet);
		}
	}

	private void mineTarget(LocalPlayer player, Options options, BlockPos target) {
		options.keyUp.setDown(false);
		if (!target.equals(currentTarget)) {
			currentTarget = target;
			stuckTicks = 0;
		}
		boolean aimed = RotationHelper.smoothLookAt(player, Vec3.atCenterOf(target),
				LumenTunnelDiggerConfig.get().lookSpeedDegPerTick, AIM_TOLERANCE_DEG);
		if (aimed) {
			options.keyAttack.setDown(true);
			stuckTicks++;
			if (stuckTicks > LumenTunnelDiggerConfig.get().stuckTimeoutSeconds * 20) {
				stop(HudUtils.textTranslatable(ChatFormatting.RED, "lumentunneldigger.stop.stuck"));
			}
		} else {
			options.keyAttack.setDown(false);
		}
	}

	private void advance(LocalPlayer player, Options options, BlockPos feet) {
		options.keyAttack.setDown(false);
		currentTarget = null;
		stuckTicks = 0;
		BlockState belowAhead = Minecraft.getInstance().level.getBlockState(feet.relative(forward, 1).below());
		if (belowAhead.isAir()) {
			stop(HudUtils.textTranslatable(ChatFormatting.RED, "lumentunneldigger.stop.no-floor"));
		} else if (SafetyStop.isLava(belowAhead.getFluidState())) {
			stop(HudUtils.textTranslatable(ChatFormatting.RED, "lumentunneldigger.stop.lava-floor"));
		} else {
			boolean aimed = RotationHelper.smoothLookYaw(player, forward.toYRot(),
					LumenTunnelDiggerConfig.get().lookSpeedDegPerTick, AIM_TOLERANCE_DEG);
			options.keyUp.setDown(aimed);
		}
	}
}
