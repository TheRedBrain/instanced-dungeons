package com.github.theredbrain.instanceddungeons.render.renderer;

import com.github.theredbrain.instanceddungeons.InstancedDungeons;
import com.github.theredbrain.instanceddungeons.entity.mob.BarrowsBrother5Entity;
import com.github.theredbrain.instanceddungeons.render.animation.BarrowsBrother5Animator;
import mod.azure.azurelib.common.render.entity.AzEntityRenderer;
import mod.azure.azurelib.common.render.entity.AzEntityRendererConfig;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.util.Identifier;

public class BarrowsBrother5Renderer extends AzEntityRenderer<BarrowsBrother5Entity> {
	private static final Identifier GEO = Identifier.of(
			InstancedDungeons.MOD_ID,
			"geo/entity/barrows_brother_5.geo.json"
	);

	private static final Identifier TEX = Identifier.of(
			InstancedDungeons.MOD_ID,
			"textures/entity/barrows_brother_5.png"
	);

	public BarrowsBrother5Renderer(EntityRendererFactory.Context context) {
		super(
				AzEntityRendererConfig.<BarrowsBrother5Entity>builder(GEO, TEX)
						.setAnimatorProvider(BarrowsBrother5Animator::new).build(),
				context
		);
	}
}