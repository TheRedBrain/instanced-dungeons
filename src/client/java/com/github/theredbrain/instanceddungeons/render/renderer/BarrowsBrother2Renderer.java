package com.github.theredbrain.instanceddungeons.render.renderer;

import com.github.theredbrain.instanceddungeons.InstancedDungeons;
import com.github.theredbrain.instanceddungeons.entity.mob.BarrowsBrother2Entity;
import com.github.theredbrain.instanceddungeons.render.animation.BarrowsBrother2Animator;
import mod.azure.azurelib.common.render.entity.AzEntityRenderer;
import mod.azure.azurelib.common.render.entity.AzEntityRendererConfig;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.util.Identifier;

public class BarrowsBrother2Renderer extends AzEntityRenderer<BarrowsBrother2Entity> {
	private static final Identifier GEO = Identifier.of(
			InstancedDungeons.MOD_ID,
			"geo/entity/barrows_brother_2.geo.json"
	);

	private static final Identifier TEX = Identifier.of(
			InstancedDungeons.MOD_ID,
			"textures/entity/barrows_brother_2.png"
	);

	public BarrowsBrother2Renderer(EntityRendererFactory.Context context) {
		super(
				AzEntityRendererConfig.<BarrowsBrother2Entity>builder(GEO, TEX)
						.setAnimatorProvider(BarrowsBrother2Animator::new).build(),
				context
		);
	}
}