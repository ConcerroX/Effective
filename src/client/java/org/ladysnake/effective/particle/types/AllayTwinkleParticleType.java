package org.ladysnake.effective.particle.types;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.SimpleParticleType;

@Environment(EnvType.CLIENT)
public class AllayTwinkleParticleType extends SimpleParticleType {
	public int color;

	public AllayTwinkleParticleType(boolean alwaysShow) {
		super(alwaysShow);
	}

	public ParticleEffect setColor(int color) {
		this.color = color;
		return this;
	}
}
