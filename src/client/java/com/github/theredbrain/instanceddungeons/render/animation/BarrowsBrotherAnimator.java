package com.github.theredbrain.instanceddungeons.render.animation;

import com.github.theredbrain.instanceddungeons.InstancedDungeons;
import com.github.theredbrain.instanceddungeons.entity.mob.BarrowsBrotherEntity;
import mod.azure.azurelib.common.animation.controller.AzAnimationController;
import mod.azure.azurelib.common.animation.controller.AzAnimationControllerContainer;
import mod.azure.azurelib.common.animation.impl.AzEntityAnimator;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;

public class BarrowsBrotherAnimator<T extends BarrowsBrotherEntity> extends AzEntityAnimator<T> {
	private static final Identifier ANIMATIONS = Identifier.of(
			InstancedDungeons.MOD_ID,
			"animations/entity/humanoid_model.animation.json"
	);

	@Override
	public void registerControllers(AzAnimationControllerContainer<T> animationControllerContainer) {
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
	public @NotNull Identifier getAnimationLocation(T animatable) {
		return ANIMATIONS;
	}
}