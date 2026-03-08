package com.github.theredbrain.instanceddungeons;

import com.github.theredbrain.instanceddungeons.registry.EntityRegistry;
import com.github.theredbrain.instanceddungeons.render.entity.BarrowsBrother1EntityRenderer;
import com.github.theredbrain.instanceddungeons.render.entity.BarrowsBrother2EntityRenderer;
import com.github.theredbrain.instanceddungeons.render.entity.BarrowsBrother3EntityRenderer;
import com.github.theredbrain.instanceddungeons.render.entity.BarrowsBrother4EntityRenderer;
import com.github.theredbrain.instanceddungeons.render.entity.BarrowsBrother5EntityRenderer;
import com.github.theredbrain.instanceddungeons.render.entity.BarrowsBrother6EntityRenderer;
import com.github.theredbrain.instanceddungeons.render.entity.model.EntityModelLayers;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class InstancedDungeonsClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		EntityModelLayers.registerModelLayers();
		this.registerEntityRenderer();
	}

	private void registerEntityRenderer() {
		EntityRendererRegistry.register(EntityRegistry.BARROWS_BROTHER_1_ENTITY, BarrowsBrother1EntityRenderer::new);
		EntityRendererRegistry.register(EntityRegistry.BARROWS_BROTHER_2_ENTITY, BarrowsBrother2EntityRenderer::new);
		EntityRendererRegistry.register(EntityRegistry.BARROWS_BROTHER_3_ENTITY, BarrowsBrother3EntityRenderer::new);
		EntityRendererRegistry.register(EntityRegistry.BARROWS_BROTHER_4_ENTITY, BarrowsBrother4EntityRenderer::new);
		EntityRendererRegistry.register(EntityRegistry.BARROWS_BROTHER_5_ENTITY, BarrowsBrother5EntityRenderer::new);
		EntityRendererRegistry.register(EntityRegistry.BARROWS_BROTHER_6_ENTITY, BarrowsBrother6EntityRenderer::new);
	}
}