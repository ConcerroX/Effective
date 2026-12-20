package org.ladysnake.effective.cosmetics.render;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import org.ladysnake.satin.mixin.client.render.RenderLayerAccessor;

public class TrailRenderLayer extends RenderLayer {
	public TrailRenderLayer(String name, VertexFormat vertexFormat, VertexFormat.DrawMode drawMode, int expectedBufferSize, boolean hasCrumbling, boolean translucent, Runnable startAction, Runnable endAction) {
		super(name, vertexFormat, drawMode, expectedBufferSize, hasCrumbling, translucent, startAction, endAction);
	}

	public static RenderLayer get(Identifier texture) {
		MultiPhaseParameters phases = MultiPhaseParameters.builder()
			.program(POSITION_COLOR_TEXTURE_LIGHTMAP_PROGRAM)
			.texture(new Texture(texture, false, false))
			.transparency(ADDITIVE_TRANSPARENCY)
			.cull(DISABLE_CULLING)
			.lightmap(ENABLE_LIGHTMAP)
			.build(true);

		//noinspection UnstableApiUsage
		return RenderLayerAccessor.satin$of(
			"light_trail",
			VertexFormats.POSITION_COLOR_TEXTURE_LIGHT,
			VertexFormat.DrawMode.QUADS,
			786432,
			false,
			false,
			phases
		);
	}
}
