package com.github.theredbrain.instanceddungeons.entity.mob.animation;

import com.github.theredbrain.instanceddungeons.entity.mob.BarrowsBrother1Entity;
import com.github.theredbrain.instanceddungeons.entity.mob.BarrowsBrother3Entity;
import mod.azure.azurelib.common.animation.dispatch.command.AzCommand;
import mod.azure.azurelib.common.animation.play_behavior.AzPlayBehaviors;

public class BarrowsBrother3Dispatcher {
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

private final BarrowsBrother3Entity barrows_brother_3_entity;

public BarrowsBrother3Dispatcher(BarrowsBrother3Entity animatable) {
	this.barrows_brother_3_entity = animatable;
}

public void idle() {
	IDLE_COMMAND.sendForEntity(barrows_brother_3_entity);
}

public void walk() {
	WALK_COMMAND.sendForEntity(barrows_brother_3_entity);
}

public void run() {
	RUN_COMMAND.sendForEntity(barrows_brother_3_entity);
}

public void death() {
	DEATH_COMMAND.sendForEntity(barrows_brother_3_entity);
}
}