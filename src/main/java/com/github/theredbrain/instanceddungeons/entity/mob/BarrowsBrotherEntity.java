package com.github.theredbrain.instanceddungeons.entity.mob;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.world.World;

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

}
