package com.github.theredbrain.instanceddungeons.render.animation;

import com.github.theredbrain.instanceddungeons.InstancedDungeons;
import com.github.theredbrain.instanceddungeons.entity.mob.BarrowsBrother6Entity;
import mod.azure.azurelib.common.animation.controller.AzAnimationController;
import mod.azure.azurelib.common.animation.controller.AzAnimationControllerContainer;
import mod.azure.azurelib.common.animation.impl.AzEntityAnimator;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;

public class BarrowsBrother6Animator extends AzEntityAnimator<BarrowsBrother6Entity> {
	private static final Identifier ANIMATIONS = Identifier.of(
			InstancedDungeons.MOD_ID,
			"animations/entity/barrows_brother_6.animation.json"
	);

	@Override
	public void registerControllers(AzAnimationControllerContainer<BarrowsBrother6Entity> animationControllerContainer) {
		animationControllerContainer.add(
				AzAnimationController.builder(this, "base_controller")
						.build()
		);
		animationControllerContainer.add(
				AzAnimationController.builder(this, "attack_controller")
						.build()
		);
	}

	@Override
	public @NotNull Identifier getAnimationLocation(BarrowsBrother6Entity animatable) {
		return ANIMATIONS;
	}
}