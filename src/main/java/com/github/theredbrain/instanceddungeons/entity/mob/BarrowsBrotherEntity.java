package com.github.theredbrain.instanceddungeons.entity.mob;

import net.minecraft.entity.EntityData;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;

public abstract class BarrowsBrotherEntity extends HostileEntity {

	public BarrowsBrotherEntity(EntityType<? extends BarrowsBrotherEntity> entityType, World world) {
		super(entityType, world);
	}

	public static DefaultAttributeContainer.Builder createBarrowsBrotherAttributes() {
		return HostileEntity.createHostileAttributes()
				.add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.23F)
				.add(EntityAttributes.GENERIC_MAX_HEALTH, 100.0)
				.add(EntityAttributes.GENERIC_FOLLOW_RANGE, 35)
				.add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 5.0);
	}

	@Nullable
	@Override
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
		Random random = world.getRandom();
		entityData = super.initialize(world, difficulty, spawnReason, entityData);
		this.setCanPickUpLoot(false);
		this.initEquipment(random, difficulty);
		Arrays.fill(this.armorDropChances, 0.0F);
		Arrays.fill(this.handDropChances, 0.0F);
		return entityData;
	}

	protected void initEquipment(Random random, LocalDifficulty localDifficulty) {
		for (EquipmentSlot equipmentSlot : EquipmentSlot.values()) {
			if (equipmentSlot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR || equipmentSlot.getType() == EquipmentSlot.Type.HAND) {
				this.equipStack(equipmentSlot, getHardCodedEquipmentForSlot(equipmentSlot));
			}
		}
	}

	public ItemStack getHardCodedEquipmentForSlot(EquipmentSlot equipmentSlot) {
		return ItemStack.EMPTY;
	}

}
