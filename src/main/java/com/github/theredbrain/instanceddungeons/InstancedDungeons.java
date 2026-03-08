package com.github.theredbrain.instanceddungeons;

import com.github.theredbrain.instanceddungeons.compat.ArmoryCompat;
import com.github.theredbrain.instanceddungeons.registry.EntityRegistry;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

public class InstancedDungeons implements ModInitializer {
	public static final String MOD_ID = "instanceddungeons";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final boolean isArmoryLoaded = FabricLoader.getInstance().isModLoaded("armory_rpgs");

	public static ItemStack getHardCodedEquipmentForSlot(int brother, EquipmentSlot equipmentSlot) {
		if (isArmoryLoaded) {
			return ArmoryCompat.getHardCodedEquipmentForSlot(brother, equipmentSlot);
		}
		return ItemStack.EMPTY;
	}

	@Override
	public void onInitialize() {
		LOGGER.info("Creating new dungeon instances!");

		EntityRegistry.init();

		Optional<ModContainer> modContainer = FabricLoader.getInstance().getModContainer(MOD_ID);
		if (modContainer.isPresent()) {
			ResourceManagerHelper.registerBuiltinResourcePack(identifier("barrows_brothers_overworld_entrance"), modContainer.get(), Text.translatable("resourcepack.minecrawl.barrows_brothers_overworld_entrance.name"), ResourcePackActivationType.DEFAULT_ENABLED);
//			ResourceManagerHelper.registerBuiltinResourcePack(identifier("minecrawl_resource_pack"), modContainer.get(), Text.translatable("resourcepack.minecrawl.minecrawl_resource_pack.name"), ResourcePackActivationType.DEFAULT_ENABLED);
		}
	}

	public static Identifier identifier(String path) {
		return Identifier.of(MOD_ID, path);
	}

}