package com.github.theredbrain.instanceddungeons.entity.mob.animation;

import com.github.theredbrain.instanceddungeons.entity.mob.BarrowsBrother1Entity;
import mod.azure.azurelib.common.animation.dispatch.command.AzCommand;
import mod.azure.azurelib.common.animation.play_behavior.AzPlayBehaviors;

public class BarrowsBrother1Dispatcher {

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

	public static final AzCommand GENERIC_ATTACK_COMMAND = AzCommand.create(
			"attack_controller",
			"attack",
			AzPlayBehaviors.PLAY_ONCE
	);

	private final BarrowsBrother1Entity barrows_brother_1_entity;

	public BarrowsBrother1Dispatcher(BarrowsBrother1Entity animatable) {
		this.barrows_brother_1_entity = animatable;
	}

	public void idle() {
		IDLE_COMMAND.sendForEntity(barrows_brother_1_entity);
	}

	public void walk() {
		WALK_COMMAND.sendForEntity(barrows_brother_1_entity);
	}

	public void run() {
		RUN_COMMAND.sendForEntity(barrows_brother_1_entity);
	}

	public void death() {
		DEATH_COMMAND.sendForEntity(barrows_brother_1_entity);
	}

	public void genericAttack() {
		GENERIC_ATTACK_COMMAND.sendForEntity(barrows_brother_1_entity);
	}
}