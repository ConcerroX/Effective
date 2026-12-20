package org.ladysnake.effective.particle;

import net.fabricmc.fabric.api.client.particle.v1.FabricSpriteProvider;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleFactory;
import net.minecraft.client.particle.ParticleTextureSheet;
import net.minecraft.client.particle.SpriteBillboardParticle;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import org.ladysnake.effective.particle.types.AllayTwinkleParticleType;
import org.ladysnake.effective.render.particle.AdditiveParticleRenderType;

import java.util.List;

public class AllayTwinkleParticle extends SpriteBillboardParticle {
	private final List<Sprite> sprites;

	public AllayTwinkleParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, List<Sprite> sprites) {
		super(world, x, y, z, velocityX, velocityY, velocityZ);
		this.sprites = sprites;
		this.maxAge = sprites.size() * 3;
		this.scale = 0.12f;
		this.alpha = 0.9f;
		this.gravityStrength = 0f;
		this.setSprite(sprites.get(0));
	}

	@Override
	public void tick() {
		if (this.age++ >= this.maxAge) {
			this.markDead();
			return;
		}
		this.move(this.velocityX, this.velocityY, this.velocityZ);
		this.setSprite(this.sprites.get(Math.min(this.age / 3, this.sprites.size() - 1)));
	}

	@Override
	public ParticleTextureSheet getType() {
		return AdditiveParticleRenderType.ADDITIVE_PARTICLE;
	}

	public static class Factory implements ParticleFactory<SimpleParticleType> {
		private final FabricSpriteProvider spriteProvider;

		public Factory(FabricSpriteProvider spriteProvider) {
			this.spriteProvider = spriteProvider;
		}

		@Override
		public Particle createParticle(SimpleParticleType parameters, ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {
			AllayTwinkleParticle particle = new AllayTwinkleParticle(world, x, y, z, velocityX, velocityY, velocityZ, this.spriteProvider.getSprites());
			if (parameters instanceof AllayTwinkleParticleType type) {
				int color = type.color;
				particle.setColor((color >> 16 & 0xFF) / 255f, (color >> 8 & 0xFF) / 255f, (color & 0xFF) / 255f);
			}
			return particle;
		}
	}
}
