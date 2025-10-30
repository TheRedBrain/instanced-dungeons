package com.github.theredbrain.instanceddungeons;

import com.github.theredbrain.instanceddungeons.registry.EntityRegistry;
import com.github.theredbrain.instanceddungeons.render.renderer.BarrowsBrotherRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.util.Identifier;

public class InstancedDungeonsClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		this.registerEntityRenderer();
	}

	private void registerEntityRenderer() {
		EntityRendererRegistry.register(EntityRegistry.BARROWS_BROTHER_1_ENTITY, ctx -> new BarrowsBrotherRenderer<>(
				ctx, Identifier.of(
				InstancedDungeons.MOD_ID,
				"textures/entity/barrows_brother_1.png"
		)));
		EntityRendererRegistry.register(EntityRegistry.BARROWS_BROTHER_2_ENTITY, ctx -> new BarrowsBrotherRenderer<>(
				ctx, Identifier.of(
				InstancedDungeons.MOD_ID,
				"textures/entity/barrows_brother_2.png"
		)));
		EntityRendererRegistry.register(EntityRegistry.BARROWS_BROTHER_3_ENTITY, ctx -> new BarrowsBrotherRenderer<>(
				ctx, Identifier.of(
				InstancedDungeons.MOD_ID,
				"textures/entity/barrows_brother_3.png"
		)));
		EntityRendererRegistry.register(EntityRegistry.BARROWS_BROTHER_4_ENTITY, ctx -> new BarrowsBrotherRenderer<>(
				ctx, Identifier.of(
				InstancedDungeons.MOD_ID,
				"textures/entity/barrows_brother_4.png"
		)));
		EntityRendererRegistry.register(EntityRegistry.BARROWS_BROTHER_5_ENTITY, ctx -> new BarrowsBrotherRenderer<>(
				ctx, Identifier.of(
				InstancedDungeons.MOD_ID,
				"textures/entity/barrows_brother_5.png"
		)));
		EntityRendererRegistry.register(EntityRegistry.BARROWS_BROTHER_6_ENTITY, ctx -> new BarrowsBrotherRenderer<>(
				ctx, Identifier.of(
				InstancedDungeons.MOD_ID,
				"textures/entity/barrows_brother_6.png"
		)));
	}
}