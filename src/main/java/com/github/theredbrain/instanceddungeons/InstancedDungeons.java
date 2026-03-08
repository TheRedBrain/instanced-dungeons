package com.github.theredbrain.instanceddungeons;

import com.github.theredbrain.instanceddungeons.compat.RPGSeriesItemCompat;
import com.github.theredbrain.instanceddungeons.config.ServerConfig;
import com.github.theredbrain.instanceddungeons.registry.EntityRegistry;
import me.fzzyhmstrs.fzzy_config.api.ConfigApiJava;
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
	public static ServerConfig SERVER_CONFIG;

	public static ItemStack getHardCodedEquipmentForSlot(int brother, EquipmentSlot equipmentSlot) {
		if (SERVER_CONFIG.enable_rpg_series_boss_equipment.get()) {
			return RPGSeriesItemCompat.getHardCodedEquipmentForSlot(brother, equipmentSlot);
		}
		return ItemStack.EMPTY;
	}

	@Override
	public void onInitialize() {
		LOGGER.info("Creating new dungeon instances!");
		SERVER_CONFIG = ConfigApiJava.registerAndLoadConfig(ServerConfig::new);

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