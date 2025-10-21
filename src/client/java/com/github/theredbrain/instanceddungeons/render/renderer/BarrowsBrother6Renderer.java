package com.github.theredbrain.instanceddungeons.render.renderer;

import com.github.theredbrain.instanceddungeons.InstancedDungeons;
import com.github.theredbrain.instanceddungeons.entity.mob.BarrowsBrother6Entity;
import com.github.theredbrain.instanceddungeons.render.animation.BarrowsBrother6Animator;
import mod.azure.azurelib.common.render.entity.AzEntityRenderer;
import mod.azure.azurelib.common.render.entity.AzEntityRendererConfig;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.util.Identifier;

public class BarrowsBrother6Renderer extends AzEntityRenderer<BarrowsBrother6Entity> {
	private static final Identifier GEO = Identifier.of(
			InstancedDungeons.MOD_ID,
			"geo/entity/barrows_brother_6.geo.json"
	);

	private static final Identifier TEX = Identifier.of(
			InstancedDungeons.MOD_ID,
			"textures/entity/barrows_brother_6.png"
	);

	public BarrowsBrother6Renderer(EntityRendererFactory.Context context) {
		super(
				AzEntityRendererConfig.<BarrowsBrother6Entity>builder(GEO, TEX)
						.setAnimatorProvider(BarrowsBrother6Animator::new).build(),
				context
		);
	}
}