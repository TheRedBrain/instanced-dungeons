package com.github.theredbrain.instanceddungeons.compat;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

import java.util.Optional;

public class RPGSeriesItemCompat {

	public static ItemStack getHardCodedEquipmentForSlot(int brother, EquipmentSlot equipmentSlot) {
		if (brother == 1) {
			switch (equipmentSlot) {
				case HEAD:
					return getItemFromIdentifierString("armory_rpgs:astral_robe_head");
				case CHEST:
					return getItemFromIdentifierString("armory_rpgs:astral_robe_chest");
				case LEGS:
					return getItemFromIdentifierString("armory_rpgs:astral_robe_legs");
				case FEET:
					return getItemFromIdentifierString("armory_rpgs:astral_robe_feet");
				case MAINHAND:
					return getItemFromIdentifierString("wizards:staff_netherite_arcane");
				case OFFHAND:
					return ItemStack.EMPTY;
				default:
					return ItemStack.EMPTY;
			}
		} else if (brother == 2) {
			switch (equipmentSlot) {
				case HEAD:
					return getItemFromIdentifierString("armory_rpgs:avatar_robe_head");
				case CHEST:
					return getItemFromIdentifierString("armory_rpgs:avatar_robe_chest");
				case LEGS:
					return getItemFromIdentifierString("armory_rpgs:avatar_robe_legs");
				case FEET:
					return getItemFromIdentifierString("armory_rpgs:avatar_robe_feet");
				case MAINHAND:
					return getItemFromIdentifierString("paladins:netherite_holy_staff");
				case OFFHAND:
					return ItemStack.EMPTY;
				default:
					return ItemStack.EMPTY;
			}
		} else if (brother == 3) {
			switch (equipmentSlot) {
				case HEAD:
					return getItemFromIdentifierString("armory_rpgs:deathmantle_armor_head");
				case CHEST:
					return getItemFromIdentifierString("armory_rpgs:deathmantle_armor_chest");
				case LEGS:
					return getItemFromIdentifierString("armory_rpgs:deathmantle_armor_legs");
				case FEET:
					return getItemFromIdentifierString("armory_rpgs:deathmantle_armor_feet");
				case MAINHAND:
					return getItemFromIdentifierString("rogues:netherite_dagger");
				case OFFHAND:
					return getItemFromIdentifierString("rogues:netherite_dagger");
				default:
					return ItemStack.EMPTY;
			}
		} else if (brother == 4) {
			switch (equipmentSlot) {
				case HEAD:
					return getItemFromIdentifierString("armory_rpgs:destroyer_armor_head");
				case CHEST:
					return getItemFromIdentifierString("armory_rpgs:destroyer_armor_chest");
				case LEGS:
					return getItemFromIdentifierString("armory_rpgs:destroyer_armor_legs");
				case FEET:
					return getItemFromIdentifierString("armory_rpgs:destroyer_armor_feet");
				case MAINHAND:
					return getItemFromIdentifierString("rogues:netherite_double_axe");
				case OFFHAND:
					return ItemStack.EMPTY;
				default:
					return ItemStack.EMPTY;
			}
		} else if (brother == 5) {
			switch (equipmentSlot) {
				case HEAD:
					return getItemFromIdentifierString("armory_rpgs:glacier_robe_head");
				case CHEST:
					return getItemFromIdentifierString("armory_rpgs:glacier_robe_chest");
				case LEGS:
					return getItemFromIdentifierString("armory_rpgs:glacier_robe_legs");
				case FEET:
					return getItemFromIdentifierString("armory_rpgs:glacier_robe_feet");
				case MAINHAND:
					return getItemFromIdentifierString("wizards:staff_netherite_frost");
				case OFFHAND:
					return ItemStack.EMPTY;
				default:
					return ItemStack.EMPTY;
			}
		} else if (brother == 6) {
			switch (equipmentSlot) {
				case HEAD:
					return getItemFromIdentifierString("armory_rpgs:justicar_armor_head");
				case CHEST:
					return getItemFromIdentifierString("armory_rpgs:justicar_armor_chest");
				case LEGS:
					return getItemFromIdentifierString("armory_rpgs:justicar_armor_legs");
				case FEET:
					return getItemFromIdentifierString("armory_rpgs:justicar_armor_feet");
				case MAINHAND:
					return getItemFromIdentifierString("paladins:netherite_mace");
				case OFFHAND:
					return getItemFromIdentifierString("paladins:netherite_kite_shield");
				default:
					return ItemStack.EMPTY;
			}
		} else if (brother == 7) {
			switch (equipmentSlot) {
				case HEAD:
					return getItemFromIdentifierString("armory_rpgs:scarlet_robe_head");
				case CHEST:
					return getItemFromIdentifierString("armory_rpgs:scarlet_robe_chest");
				case LEGS:
					return getItemFromIdentifierString("armory_rpgs:scarlet_robe_legs");
				case FEET:
					return getItemFromIdentifierString("armory_rpgs:scarlet_robe_feet");
				case MAINHAND:
					return getItemFromIdentifierString("wizards:staff_netherite_fire");
				case OFFHAND:
					return ItemStack.EMPTY;
				default:
					return ItemStack.EMPTY;
			}
		} else if (brother == 8) {
			switch (equipmentSlot) {
				case HEAD:
					return getItemFromIdentifierString("armory_rpgs:strider_armor_head");
				case CHEST:
					return getItemFromIdentifierString("armory_rpgs:strider_armor_chest");
				case LEGS:
					return getItemFromIdentifierString("armory_rpgs:strider_armor_legs");
				case FEET:
					return getItemFromIdentifierString("armory_rpgs:strider_armor_feet");
				case MAINHAND:
					return getItemFromIdentifierString("archers:netherite_heavy_crossbow");
				case OFFHAND:
					return ItemStack.EMPTY;
				default:
					return ItemStack.EMPTY;
			}
		}
		return ItemStack.EMPTY;
	}

	private static ItemStack getItemFromIdentifierString(String identifierString) {
		Optional<RegistryEntry.Reference<Item>> optionalItemReference = Registries.ITEM.getEntry(Identifier.tryParse(identifierString));
		if (optionalItemReference.isPresent()) {
			return optionalItemReference.get().value().getDefaultStack();
		}
		return ItemStack.EMPTY;
	}

}
