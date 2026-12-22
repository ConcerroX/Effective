package org.ladysnake.effective;

import net.minecraft.text.Text;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.TranslatableEnum;
import org.jetbrains.annotations.NotNull;

public class EffectiveConfig {
	public static final ModConfigSpec SPEC;

	public static final ModConfigSpec.BooleanValue SPLASHES;
	public static final ModConfigSpec.BooleanValue LAVA_SPLASHES;
	public static final ModConfigSpec.DoubleValue SPLASH_THRESHOLD;
	public static final ModConfigSpec.IntValue FLOWING_WATER_SPLASHING_DENSITY;
	public static final ModConfigSpec.BooleanValue CASCADES;
	public static final ModConfigSpec.DoubleValue CASCADE_CLOUD_DENSITY;
	public static final ModConfigSpec.DoubleValue CASCADE_MIST_DENSITY;
	public static final ModConfigSpec.BooleanValue SHOULD_FLOWING_WATER_SPAWN_PARTICLES_ON_FIRST_TICK;
	public static final ModConfigSpec.DoubleValue LAPIS_BLOCK_UPDATE_PARTICLE_CHANCE;
	public static final ModConfigSpec.IntValue RAIN_RIPPLE_DENSITY;
	public static final ModConfigSpec.BooleanValue GLOWING_PLANKTON;
	public static final ModConfigSpec.BooleanValue UNDERWATER_OPEN_CHEST_BUBBLES;
	public static final ModConfigSpec.EnumValue<ChestsOpenOptions> UNDERWATER_CHESTS_OPEN_RANDOMLY;
	public static final ModConfigSpec.EnumValue<GlowSquidHypnoOptions> GLOW_SQUID_HYPNOTIZE;
	public static final ModConfigSpec.EnumValue<TrailOptions> ALLAY_TRAILS;
	public static final ModConfigSpec.BooleanValue GOLDEN_ALLAYS;
	public static final ModConfigSpec.DoubleValue SCREEN_SHAKE_INTENSITY;
	public static final ModConfigSpec.BooleanValue WARDEN_SCREEN_SHAKE;
	public static final ModConfigSpec.BooleanValue SONIC_BOOM_SCREEN_SHAKE;
	public static final ModConfigSpec.BooleanValue RAVAGER_SCREEN_SHAKE;
	public static final ModConfigSpec.BooleanValue DRAGON_SCREEN_SHAKE;
	public static final ModConfigSpec.DoubleValue FIREFLY_DENSITY;
	public static final ModConfigSpec.DoubleValue CHORUS_PETAL_DENSITY;
	public static final ModConfigSpec.DoubleValue WILL_O_WISP_DENSITY;
	public static final ModConfigSpec.EnumValue<EyesInTheDarkOptions> EYES_IN_THE_DARK;
	public static final ModConfigSpec.BooleanValue IMPROVED_FIREBALLS;
	public static final ModConfigSpec.BooleanValue IMPROVED_DRAGON_FIREBALLS_AND_BREATH;
	public static final ModConfigSpec.BooleanValue IMPROVED_GLOW_SQUID_PARTICLES;
	public static final ModConfigSpec.EnumValue<TrailOptions> SPECTRAL_ARROW_TRAILS;
	public static final ModConfigSpec.DoubleValue SCULK_DUST_DENSITY;
	public static final ModConfigSpec.EnumValue<CosmeticsOptions> COSMETICS;
	public static final ModConfigSpec.BooleanValue ULTRAKILL;
	public static final ModConfigSpec.IntValue CASCADE_SOUNDS_VOLUME;
	public static final ModConfigSpec.IntValue CASCADE_SOUND_DISTANCE_BLOCKS;
	public static final ModConfigSpec.IntValue WIND_AMBIENCE_VOLUME;
	public static final ModConfigSpec.IntValue WATER_AMBIENCE_VOLUME;
	public static final ModConfigSpec.IntValue FOLIAGE_AMBIENCE_VOLUME;
	public static final ModConfigSpec.IntValue ANIMAL_AMBIENCE_VOLUME;
	public static final ModConfigSpec.BooleanValue GLOW_SQUID_DYNAMIC_LIGHTS;
	public static final ModConfigSpec.BooleanValue ALLAY_DYNAMIC_LIGHTS;
	public static final ModConfigSpec.BooleanValue FIREFLY_DYNAMIC_LIGHTS;
	public static final ModConfigSpec.DoubleValue RANDOM_BLOCK_DISPLAY_TICKS_FREQUENCY_MULTIPLIER;
	public static final ModConfigSpec.IntValue RANDOM_BLOCK_DISPLAY_TICKS_DISTANCE_CLOSE;
	public static final ModConfigSpec.IntValue RANDOM_BLOCK_DISPLAY_TICKS_DISTANCE_FAR;

	static {
		ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

		builder.push("visuals");
		{
			builder.push("waterEffects");
			SPLASHES = builder.define("splashes", true);
			LAVA_SPLASHES = builder.define("lavaSplashes", true);
			SPLASH_THRESHOLD = builder.defineInRange("splashThreshold", 0.3, 0, 5);
			FLOWING_WATER_SPLASHING_DENSITY = builder.defineInRange("flowingWaterSplashingDensity", 50, 0, 100);
			CASCADES = builder.define("cascades", true);
			CASCADE_CLOUD_DENSITY = builder.defineInRange("cascadeCloudDensity", 2.5, 0, 5);
			CASCADE_MIST_DENSITY = builder.defineInRange("cascadeMistDensity", 1.0, 0, 5);
			SHOULD_FLOWING_WATER_SPAWN_PARTICLES_ON_FIRST_TICK = builder.define("shouldFlowingWaterSpawnParticlesOnFirstTick", true);
			LAPIS_BLOCK_UPDATE_PARTICLE_CHANCE = builder.defineInRange("lapisBlockUpdateParticleChance", 1.0, 0, 10);
			RAIN_RIPPLE_DENSITY = builder.defineInRange("rainRippleDensity", 1, 0, 10);
			GLOWING_PLANKTON = builder.define("glowingPlankton", true);
			UNDERWATER_OPEN_CHEST_BUBBLES = builder.define("underwaterOpenChestBubbles", true);
			UNDERWATER_CHESTS_OPEN_RANDOMLY = builder.defineEnum("underwaterChestsOpenRandomly", ChestsOpenOptions.ON_SOUL_SAND);
			builder.pop();

			builder.push("entityEffects");
			GLOW_SQUID_HYPNOTIZE = builder.defineEnum("glowSquidHypnotize", GlowSquidHypnoOptions.ATTRACT);
			ALLAY_TRAILS = builder.defineEnum("allayTrails", TrailOptions.BOTH);
			GOLDEN_ALLAYS = builder.define("goldenAllays", true);
			builder.pop();

			builder.push("screenShakeEffects");
			SCREEN_SHAKE_INTENSITY = builder.defineInRange("screenShakeIntensity", 1.0, 0, 5);
			WARDEN_SCREEN_SHAKE = builder.define("wardenScreenShake", true);
			SONIC_BOOM_SCREEN_SHAKE = builder.define("sonicBoomScreenShake", true);
			RAVAGER_SCREEN_SHAKE = builder.define("ravagerScreenShake", true);
			DRAGON_SCREEN_SHAKE = builder.define("dragonScreenShake", true);
			builder.pop();

			builder.push("illuminatedEffects");
			FIREFLY_DENSITY = builder.defineInRange("fireflyDensity", 1.0, 0, 10);
			CHORUS_PETAL_DENSITY = builder.defineInRange("chorusPetalDensity", 1.0, 0, 10);
			WILL_O_WISP_DENSITY = builder.defineInRange("willOWispDensity", 1.0, 0, 10);
			EYES_IN_THE_DARK = builder.defineEnum("eyesInTheDark", EyesInTheDarkOptions.HALLOWEEN);
			builder.pop();

			builder.push("improvedEffects");
			IMPROVED_FIREBALLS = builder.define("improvedFireballs", true);
			IMPROVED_DRAGON_FIREBALLS_AND_BREATH = builder.define("improvedDragonFireballsAndBreath", true);
			IMPROVED_GLOW_SQUID_PARTICLES = builder.define("improvedGlowSquidParticles", true);
			SPECTRAL_ARROW_TRAILS = builder.defineEnum("spectralArrowTrails", TrailOptions.BOTH);
			builder.pop();

			builder.push("miscellaneous");
			SCULK_DUST_DENSITY = builder.defineInRange("sculkDustDensity", 100.0, 0, 100);
			COSMETICS = builder.defineEnum("cosmetics", CosmeticsOptions.ENABLE);
			ULTRAKILL = builder.define("ultrakill", false);
			builder.pop();
		}
		builder.pop();

		builder.push("audio");
		{
			builder.push("cascadeAudio");
			CASCADE_SOUNDS_VOLUME = builder.defineInRange("cascadeSoundsVolume", 30, 0, 100);
			CASCADE_SOUND_DISTANCE_BLOCKS = builder.defineInRange("cascadeSoundDistanceBlocks", 100, 0, 400);
			builder.pop();

			builder.push("biomeAmbience");
			WIND_AMBIENCE_VOLUME = builder.defineInRange("windAmbienceVolume", 100, 0, 100);
			WATER_AMBIENCE_VOLUME = builder.defineInRange("waterAmbienceVolume", 100, 0, 100);
			FOLIAGE_AMBIENCE_VOLUME = builder.defineInRange("foliageAmbienceVolume", 100, 0, 100);
			ANIMAL_AMBIENCE_VOLUME = builder.defineInRange("animalAmbienceVolume", 100, 0, 100);
			builder.pop();
		}
		builder.pop();

		builder.push("dynamicLights");
		GLOW_SQUID_DYNAMIC_LIGHTS = builder.define("glowSquidDynamicLights", true);
		ALLAY_DYNAMIC_LIGHTS = builder.define("allayDynamicLights", true);
		FIREFLY_DYNAMIC_LIGHTS = builder.define("fireflyDynamicLights", true);
		builder.pop();

		builder.push("technical");
		RANDOM_BLOCK_DISPLAY_TICKS_FREQUENCY_MULTIPLIER = builder.defineInRange("randomBlockDisplayTicksFrequencyMultiplier", 1.0, 0, 25);
		RANDOM_BLOCK_DISPLAY_TICKS_DISTANCE_CLOSE = builder.defineInRange("randomBlockDisplayTicksDistanceClose", 16, 0, 160);
		RANDOM_BLOCK_DISPLAY_TICKS_DISTANCE_FAR = builder.defineInRange("randomBlockDisplayTicksDistanceFar", 32, 0, 320);
		builder.pop();

		SPEC = builder.build();
	}

	public static boolean shouldGlowSquidsHypnotize() {
		GlowSquidHypnoOptions value = GLOW_SQUID_HYPNOTIZE.get();
		return value == GlowSquidHypnoOptions.ATTRACT || value == GlowSquidHypnoOptions.VISUAL;
	}

	public static boolean shouldDisplayCosmetics() {
		CosmeticsOptions value = COSMETICS.get();
		return value == CosmeticsOptions.ENABLE || value == CosmeticsOptions.FIRST_PERSON;
	}

	public enum TrailOptions implements TranslatableEnum {
		BOTH, TRAIL, TWINKLE, NONE;

		@Override
		public @NotNull Text getTranslatedName() {
			return Text.translatable("effective.configuration.enum.TrailOptions." + name());
		}
	}

	public enum ChestsOpenOptions implements TranslatableEnum {
		ON_SOUL_SAND, RANDOMLY, NEVER;

		@Override
		public @NotNull Text getTranslatedName() {
			return Text.translatable("effective.configuration.enum.ChestsOpenOptions." + name());
		}
	}

	public enum GlowSquidHypnoOptions implements TranslatableEnum {
		ATTRACT, VISUAL, NEVER;

		@Override
		public @NotNull Text getTranslatedName() {
			return Text.translatable("effective.configuration.enum.GlowSquidHypnoOptions." + name());
		}
	}

	public enum EyesInTheDarkOptions implements TranslatableEnum {
		HALLOWEEN, ALWAYS, NEVER;

		@Override
		public @NotNull Text getTranslatedName() {
			return Text.translatable("effective.configuration.enum.EyesInTheDarkOptions." + name());
		}
	}

	public enum CosmeticsOptions implements TranslatableEnum {
		ENABLE, FIRST_PERSON, DISABLE;

		@Override
		public @NotNull Text getTranslatedName() {
			return Text.translatable("effective.configuration.enum.CosmeticsOptions." + name());
		}
	}
}
