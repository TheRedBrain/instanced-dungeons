package com.github.theredbrain.instanceddungeons.entity.mob.animation;

import com.github.theredbrain.instanceddungeons.entity.mob.BarrowsBrotherEntity;
import mod.azure.azurelib.common.animation.dispatch.command.AzCommand;
import mod.azure.azurelib.common.animation.play_behavior.AzPlayBehaviors;

public class BarrowsBrotherDispatcher<T extends BarrowsBrotherEntity> {

	private static final AzCommand IDLE_COMMAND = AzCommand.create(
			"base_controller",
			"idle",
			AzPlayBehaviors.LOOP
	);

	private static final AzCommand WALK_COMMAND = AzCommand.create(
			"base_controller",
			"walking",
			AzPlayBehaviors.LOOP
	);

	private static final AzCommand RUN_COMMAND = AzCommand.create(
			"base_controller",
			"running",
			AzPlayBehaviors.LOOP
	);

	private static final AzCommand DEATH_COMMAND = AzCommand.create(
			"base_controller",
			"death",
			AzPlayBehaviors.HOLD_ON_LAST_FRAME
	);

	public static final AzCommand MELEE_ATTACK_REGULAR_COMMAND = AzCommand.create(
			"attack_controller",
			"melee_attack_regular",
			AzPlayBehaviors.PLAY_ONCE
	);

	private final T barrows_brother_entity;

	public BarrowsBrotherDispatcher(T animatable) {
		this.barrows_brother_entity = animatable;
	}

	public void idle() {
		IDLE_COMMAND.sendForEntity(barrows_brother_entity);
	}

	public void walk() {
		WALK_COMMAND.sendForEntity(barrows_brother_entity);
	}

	public void run() {
		RUN_COMMAND.sendForEntity(barrows_brother_entity);
	}

	public void death() {
		DEATH_COMMAND.sendForEntity(barrows_brother_entity);
	}

	// TODO animation seems to be backwards when compared to the BlockBench animation
	public void meleeAttackRegular() {
		MELEE_ATTACK_REGULAR_COMMAND.sendForEntity(barrows_brother_entity);
	}
}