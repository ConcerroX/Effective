package org.ladysnake.effective.mixin.allays;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.AllayEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.ladysnake.effective.EffectiveConfig;
import org.ladysnake.effective.cosmetics.render.TrailRenderLayer;
import org.ladysnake.effective.index.EffectiveParticles;
import org.ladysnake.effective.mixinterface.allays.AllayPositionTrackerAccess;
import org.ladysnake.effective.utils.EffectiveUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(LivingEntityRenderer.class)
public abstract class AllayTrailRenderer<T extends LivingEntity, M extends EntityModel<T>> extends EntityRenderer<T> {
	@Unique
	private static final Identifier TRAIL_TEXTURE = Identifier.of("effective", "textures/vfx/light_trail.png");
	@Unique
	private static final RenderLayer TRAIL_LAYER = TrailRenderLayer.get(TRAIL_TEXTURE);

	protected AllayTrailRenderer(EntityRendererFactory.Context ctx) {
		super(ctx);
	}

	@Inject(method = "render(Lnet/minecraft/entity/LivingEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V", at = @At("TAIL"))
	private void effective$renderAllayTrail(T entity, float yaw, float tickDelta, MatrixStack matrixStack, VertexConsumerProvider vertexConsumers, int light, CallbackInfo ci) {
		if (EffectiveConfig.ALLAY_TRAILS.get() == EffectiveConfig.TrailOptions.NONE || !(entity instanceof AllayEntity allayEntity) || allayEntity.isInvisible()) {
			return;
		}

		int color = allayEntity.getUuid().hashCode() % 2 == 0 && EffectiveConfig.GOLDEN_ALLAYS.get() ? 0xFFC200 : 0x22CFFF;

		if (EffectiveConfig.ALLAY_TRAILS.get() == EffectiveConfig.TrailOptions.BOTH || EffectiveConfig.ALLAY_TRAILS.get() == EffectiveConfig.TrailOptions.TRAIL) {
			effective$renderTrail(allayEntity, vertexConsumers, light, color);
		}

		if (EffectiveConfig.ALLAY_TRAILS.get() == EffectiveConfig.TrailOptions.BOTH || EffectiveConfig.ALLAY_TRAILS.get() == EffectiveConfig.TrailOptions.TWINKLE) {
			if ((allayEntity.getRandom().nextInt(100) + 1) <= 5 && EffectiveUtils.isGoingFast(allayEntity) && !MinecraftClient.getInstance().isPaused()) {
				float spreadDivider = 4f;
				Vec3d camPos = allayEntity.getCameraPosVec(tickDelta);
				allayEntity.getWorld().addParticle(EffectiveParticles.ALLAY_TWINKLE.setColor(color), camPos.x + allayEntity.getRandom().nextGaussian() / spreadDivider, camPos.y - 0.2f + allayEntity.getRandom().nextGaussian() / spreadDivider, camPos.z + allayEntity.getRandom().nextGaussian() / spreadDivider, 0, 0, 0);
			}
		}
	}

	@Unique
	private void effective$renderTrail(AllayEntity allay, VertexConsumerProvider vertexConsumers, int light, int color) {
		List<Vec3d> pastPos = ((AllayPositionTrackerAccess) allay).effective$getPastPositions();
		if (pastPos.size() < 2) {
			return;
		}

		Vec3d camPos = MinecraftClient.getInstance().gameRenderer.getCamera().getPos();
		int cnt = pastPos.size() - 1;
		float[] xs = new float[cnt + 1];
		float[] ys = new float[cnt + 1];
		float[] zs = new float[cnt + 1];
		for (int i = 0; i <= cnt; i++) {
			Vec3d p = pastPos.get(i);
			xs[i] = (float) (p.x - camPos.x);
			ys[i] = (float) (p.y - camPos.y);
			zs[i] = (float) (p.z - camPos.z);
		}

		var consumer = vertexConsumers.getBuffer(TRAIL_LAYER);
		float size = 0.2f;
		effective$renderTrack(consumer, xs, ys, zs, light, color, size, 1f, cnt);
		effective$renderTrack(consumer, xs, ys, zs, light, color, size / 1.5f, 1f / 1.5f, cnt);
	}

	@Unique
	private void effective$renderTrack(VertexConsumer consumer, float[] xs, float[] ys, float[] zs, int light, int color, float size, float alphaScale, int count) {
		float inc = 1f / count;
		float r = (color >> 16 & 0xFF) / 255f;
		float g = (color >> 8 & 0xFF) / 255f;
		float b = (color & 0xFF) / 255f;

		for (int i = 0; i < count; i++) {
			float f0 = i * inc;
			float f1 = (i + 1) * inc;

			float[] o0 = effective$perpendicular(xs, ys, zs, i, count, MathHelper.sqrt(f0) * size);
			float[] o1 = effective$perpendicular(xs, ys, zs, i + 1, count, MathHelper.sqrt(f1) * size);

			float a0 = alphaAt(f0, alphaScale);
			float a1 = alphaAt(f1, alphaScale);
			float z0 = zs[i];
			float z1 = zs[i + 1];

			consumer.vertex(xs[i] + o0[0], ys[i] + o0[1], z0).color(r, g, b, a0).texture(0f, f0).light(light);
			consumer.vertex(xs[i] - o0[0], ys[i] - o0[1], z0).color(r, g, b, a0).texture(1f, f0).light(light);
			consumer.vertex(xs[i + 1] - o1[0], ys[i + 1] - o1[1], z1).color(r, g, b, a1).texture(1f, f1).light(light);
			consumer.vertex(xs[i + 1] + o1[0], ys[i + 1] + o1[1], z1).color(r, g, b, a1).texture(0f, f1).light(light);
		}
	}

	@Unique
	private static float alphaAt(float f, float alphaScale) {
		return (float) Math.cbrt(Math.max(0f, alphaScale * f - 0.1f));
	}

	@Unique
	private static float[] effective$perpendicular(float[] xs, float[] ys, float[] zs, int i, int count, float width) {
		int prev = Math.max(0, i - 1);
		int next = Math.min(count, i + 1);

		float tx = xs[next] - xs[prev];
		float ty = ys[next] - ys[prev];
		float tz = zs[next] - zs[prev];
		float vx = xs[i];
		float vy = ys[i];
		float vz = zs[i];

		float sx = ty * vz - tz * vy;
		float sy = tz * vx - tx * vz;
		float len = MathHelper.sqrt(sx * sx + sy * sy);
		if (len > 1e-4f) {
			float scale = width * 0.5f / len;
			sx *= scale;
			sy *= scale;
		}
		return new float[]{sx, sy};
	}
}
