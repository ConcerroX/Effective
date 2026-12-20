package org.ladysnake.effective.particle.types;

import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.SimpleParticleType;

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
