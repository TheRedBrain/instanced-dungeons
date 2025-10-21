package com.github.theredbrain.instanceddungeons;

import com.github.theredbrain.instanceddungeons.render.renderer.BarrowsBrother1Renderer;
import com.github.theredbrain.instanceddungeons.render.renderer.BarrowsBrother2Renderer;
import com.github.theredbrain.instanceddungeons.render.renderer.BarrowsBrother3Renderer;
import com.github.theredbrain.instanceddungeons.render.renderer.BarrowsBrother4Renderer;
import com.github.theredbrain.instanceddungeons.render.renderer.BarrowsBrother5Renderer;
import com.github.theredbrain.instanceddungeons.render.renderer.BarrowsBrother6Renderer;
import com.github.theredbrain.instanceddungeons.registry.EntityRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class InstancedDungeonsClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		this.registerEntityRenderer();
	}

	private void registerEntityRenderer() {
		EntityRendererRegistry.register(EntityRegistry.BARROWS_BROTHER_1_ENTITY, BarrowsBrother1Renderer::new);
		EntityRendererRegistry.register(EntityRegistry.BARROWS_BROTHER_2_ENTITY, BarrowsBrother2Renderer::new);
		EntityRendererRegistry.register(EntityRegistry.BARROWS_BROTHER_3_ENTITY, BarrowsBrother3Renderer::new);
		EntityRendererRegistry.register(EntityRegistry.BARROWS_BROTHER_4_ENTITY, BarrowsBrother4Renderer::new);
		EntityRendererRegistry.register(EntityRegistry.BARROWS_BROTHER_5_ENTITY, BarrowsBrother5Renderer::new);
		EntityRendererRegistry.register(EntityRegistry.BARROWS_BROTHER_6_ENTITY, BarrowsBrother6Renderer::new);
	}
}