package com.github.theredbrain.instanceddungeons.render.renderer;

import com.github.theredbrain.instanceddungeons.InstancedDungeons;
import com.github.theredbrain.instanceddungeons.entity.mob.BarrowsBrother4Entity;
import com.github.theredbrain.instanceddungeons.render.animation.BarrowsBrother4Animator;
import mod.azure.azurelib.common.render.entity.AzEntityRenderer;
import mod.azure.azurelib.common.render.entity.AzEntityRendererConfig;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.util.Identifier;

public class BarrowsBrother4Renderer extends AzEntityRenderer<BarrowsBrother4Entity> {
	private static final Identifier GEO = Identifier.of(
			InstancedDungeons.MOD_ID,
			"geo/entity/barrows_brother_4.geo.json"
	);

	private static final Identifier TEX = Identifier.of(
			InstancedDungeons.MOD_ID,
			"textures/entity/barrows_brother_4.png"
	);

	public BarrowsBrother4Renderer(EntityRendererFactory.Context context) {
		super(
				AzEntityRendererConfig.<BarrowsBrother4Entity>builder(GEO, TEX)
						.setAnimatorProvider(BarrowsBrother4Animator::new).build(),
				context
		);
	}
}