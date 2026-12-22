package org.ladysnake.effective.mixin.water;

import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import org.ladysnake.effective.EffectiveConfig;
import org.ladysnake.effective.world.SplashSpawner;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntitySplashMixin {
	@Shadow
	private World world;

	@Inject(method = "onSwimmingStart", at = @At("TAIL"))
	protected void onSwimmingStart(CallbackInfo callbackInfo) {
		if (this.world.isClient && EffectiveConfig.SPLASHES.get()) {
			SplashSpawner.trySpawnSplash((Entity) (Object) this);
		}
	}

	@Inject(method = "tick", at = @At("TAIL"))
	public void effective$lavaSplash(CallbackInfo callbackInfo) {
		Entity self = (Entity) (Object) this;
		if (this.world.isClient && EffectiveConfig.LAVA_SPLASHES.get() && !self.isOnGround() && !self.isTouchingWater() && !self.isInLava()) {
			SplashSpawner.trySpawnLavaSplash(self);
		}
	}
}
