package com.github.theredbrain.instanceddungeons.render.renderer;

import com.github.theredbrain.instanceddungeons.InstancedDungeons;
import com.github.theredbrain.instanceddungeons.entity.mob.BarrowsBrother1Entity;
import com.github.theredbrain.instanceddungeons.render.animation.BarrowsBrother1Animator;
import mod.azure.azurelib.common.render.entity.AzEntityRenderer;
import mod.azure.azurelib.common.render.entity.AzEntityRendererConfig;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.util.Identifier;

public class BarrowsBrother1Renderer extends AzEntityRenderer<BarrowsBrother1Entity> {
	private static final Identifier GEO = Identifier.of(
			InstancedDungeons.MOD_ID,
			"geo/entity/barrows_brother_1.geo.json"
	);

	private static final Identifier TEX = Identifier.of(
			InstancedDungeons.MOD_ID,
			"textures/entity/barrows_brother_1.png"
	);

	public BarrowsBrother1Renderer(EntityRendererFactory.Context context) {
		super(
				AzEntityRendererConfig.<BarrowsBrother1Entity>builder(GEO, TEX)
						.setAnimatorProvider(BarrowsBrother1Animator::new).build(),
				context
		);
	}
}