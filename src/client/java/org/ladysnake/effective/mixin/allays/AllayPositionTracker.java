package org.ladysnake.effective.mixin.allays;

import net.minecraft.entity.passive.AllayEntity;
import net.minecraft.util.math.Vec3d;
import org.ladysnake.effective.EffectiveConfig;
import org.ladysnake.effective.mixinterface.allays.AllayPositionTrackerAccess;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

@Mixin(AllayEntity.class)
public class AllayPositionTracker implements AllayPositionTrackerAccess {
	@Unique
	private final List<Vec3d> effective$pastPositions = new ArrayList<>();

	@Inject(method = "tick", at = @At("HEAD"))
	private void effective$trackPastPositions(CallbackInfo ci) {
		if (EffectiveConfig.ALLAY_TRAILS.get() != EffectiveConfig.TrailOptions.NONE) {
			effective$updatePastPositions();
		}
	}

	@Unique
	private void effective$updatePastPositions() {
		Vec3d position = ((AllayEntity) (Object) this).getCameraPosVec(1.0f).add(0, -0.1, 0);
		if (effective$pastPositions.isEmpty()) {
			effective$pastPositions.add(position);
			return;
		}

		if (effective$pastPositions.getLast().distanceTo(position) > 0.1) {
			effective$pastPositions.add(position);
		}

		int old = effective$pastPositions.size() - 1;
		if (old <= 0) {
			return;
		}

		List<Vec3d> toRemove = new ArrayList<>();
		float eff = (float) (old * 0.12f + Math.exp(Math.max(0, old - 20) * 0.2f));
		float r = 0.1f;
		for (int i = 0; i < old; i++) {
			Vec3d cur = effective$pastPositions.get(i);
			Vec3d next = effective$pastPositions.get(i + 1);
			effective$pastPositions.set(i, cur.lerp(next, Math.min(1, r * (old - i) * (r + eff))));
			if (cur.distanceTo(next) < 0.05f) {
				toRemove.add(effective$pastPositions.get(i));
			}
		}
		effective$pastPositions.removeAll(toRemove);
	}

	@Override
	public List<Vec3d> effective$getPastPositions() {
		return effective$pastPositions;
	}
}
