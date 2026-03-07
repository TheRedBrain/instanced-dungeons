package com.github.theredbrain.instanceddungeons.registry;

import com.github.theredbrain.instanceddungeons.InstancedDungeons;
import com.github.theredbrain.instanceddungeons.entity.mob.BarrowsBrother1Entity;
import com.github.theredbrain.instanceddungeons.entity.mob.BarrowsBrother2Entity;
import com.github.theredbrain.instanceddungeons.entity.mob.BarrowsBrother3Entity;
import com.github.theredbrain.instanceddungeons.entity.mob.BarrowsBrother4Entity;
import com.github.theredbrain.instanceddungeons.entity.mob.BarrowsBrother5Entity;
import com.github.theredbrain.instanceddungeons.entity.mob.BarrowsBrother6Entity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class EntityRegistry {

	public static final EntityType<BarrowsBrother1Entity> BARROWS_BROTHER_1_ENTITY = Registry.register(Registries.ENTITY_TYPE,
			InstancedDungeons.identifier("barrows_brother_1"),
			EntityType.Builder.create(BarrowsBrother1Entity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.95F).build());

	public static final EntityType<BarrowsBrother2Entity> BARROWS_BROTHER_2_ENTITY = Registry.register(Registries.ENTITY_TYPE,
			InstancedDungeons.identifier("barrows_brother_2"),
			EntityType.Builder.create(BarrowsBrother2Entity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.95F).build());

	public static final EntityType<BarrowsBrother3Entity> BARROWS_BROTHER_3_ENTITY = Registry.register(Registries.ENTITY_TYPE,
			InstancedDungeons.identifier("barrows_brother_3"),
			EntityType.Builder.create(BarrowsBrother3Entity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.95F).build());

	public static final EntityType<BarrowsBrother4Entity> BARROWS_BROTHER_4_ENTITY = Registry.register(Registries.ENTITY_TYPE,
			InstancedDungeons.identifier("barrows_brother_4"),
			EntityType.Builder.create(BarrowsBrother4Entity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.95F).build());

	public static final EntityType<BarrowsBrother5Entity> BARROWS_BROTHER_5_ENTITY = Registry.register(Registries.ENTITY_TYPE,
			InstancedDungeons.identifier("barrows_brother_5"),
			EntityType.Builder.create(BarrowsBrother5Entity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.95F).build());

	public static final EntityType<BarrowsBrother6Entity> BARROWS_BROTHER_6_ENTITY = Registry.register(Registries.ENTITY_TYPE,
			InstancedDungeons.identifier("barrows_brother_6"),
			EntityType.Builder.create(BarrowsBrother6Entity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.95F).build());

	public static void init() {
		registerEntityAttributes();
	}

	public static void registerEntityAttributes() {
		FabricDefaultAttributeRegistry.register(EntityRegistry.BARROWS_BROTHER_1_ENTITY, BarrowsBrother1Entity.createBarrowsBrother1Attributes());
		FabricDefaultAttributeRegistry.register(EntityRegistry.BARROWS_BROTHER_2_ENTITY, BarrowsBrother2Entity.createBarrowsBrother2Attributes());
		FabricDefaultAttributeRegistry.register(EntityRegistry.BARROWS_BROTHER_3_ENTITY, BarrowsBrother3Entity.createBarrowsBrother3Attributes());
		FabricDefaultAttributeRegistry.register(EntityRegistry.BARROWS_BROTHER_4_ENTITY, BarrowsBrother4Entity.createBarrowsBrother4Attributes());
		FabricDefaultAttributeRegistry.register(EntityRegistry.BARROWS_BROTHER_5_ENTITY, BarrowsBrother5Entity.createBarrowsBrother5Attributes());
		FabricDefaultAttributeRegistry.register(EntityRegistry.BARROWS_BROTHER_6_ENTITY, BarrowsBrother6Entity.createBarrowsBrother6Attributes());
	}
}
