package com.github.theredbrain.instanceddungeons.render.entity.model;

import com.github.theredbrain.instanceddungeons.InstancedDungeons;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.minecraft.client.render.entity.model.EntityModelLayer;

@Environment(EnvType.CLIENT)
public class EntityModelLayers {
	public static final EntityModelLayer BARROWS_BROTHER = new EntityModelLayer(
			InstancedDungeons.identifier("barrows_brother"),
			"main"
	);
	public static final EntityModelLayer BARROWS_BROTHER_INNER_ARMOR =
			new EntityModelLayer(InstancedDungeons.identifier("barrows_brother"), "inner_armor");
	public static final EntityModelLayer BARROWS_BROTHER_OUTER_ARMOR =
			new EntityModelLayer(InstancedDungeons.identifier("barrows_brother"), "outer_armor");

	public static void registerModelLayers() {
		EntityModelLayerRegistry.registerModelLayer(BARROWS_BROTHER, BarrowsBrotherModel::createBodyLayer);
		EntityModelLayerRegistry.registerModelLayer(BARROWS_BROTHER_INNER_ARMOR, BarrowsBrotherModel::createInnerArmorLayer);
		EntityModelLayerRegistry.registerModelLayer(BARROWS_BROTHER_OUTER_ARMOR, BarrowsBrotherModel::createOuterArmorLayer);
	}
}