package com.github.theredbrain.instanceddungeons.render.renderer;

import com.github.theredbrain.instanceddungeons.InstancedDungeons;
import com.github.theredbrain.instanceddungeons.entity.mob.BarrowsBrotherEntity;
import com.github.theredbrain.instanceddungeons.render.animation.BarrowsBrotherAnimator;
import mod.azure.azurelib.common.model.AzBone;
import mod.azure.azurelib.common.render.AzRendererPipelineContext;
import mod.azure.azurelib.common.render.entity.AzEntityRenderer;
import mod.azure.azurelib.common.render.entity.AzEntityRendererConfig;
import mod.azure.azurelib.common.render.layer.AzArmorLayer;
import mod.azure.azurelib.common.render.layer.AzBlockAndItemLayer;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.UUID;

public class BarrowsBrotherRenderer<T extends BarrowsBrotherEntity> extends AzEntityRenderer<T> {
	private static final Identifier GEO = Identifier.of(
			InstancedDungeons.MOD_ID,
			"geo/entity/humanoid_model.geo.json"
	);

	public BarrowsBrotherRenderer(EntityRendererFactory.Context context, Identifier textureIdentifier) {
		super(
				AzEntityRendererConfig.<T>builder(GEO, textureIdentifier)
						.setAnimatorProvider(BarrowsBrotherAnimator::new)
						.addRenderLayer(new AzArmorLayer<>() {

							@Override
							protected @NotNull ModelPart getModelPartForBone(AzRendererPipelineContext<UUID, T> context, AzBone bone, BipedEntityModel<?> baseModel) {
								return switch (bone.getName()) {
									case "hat" -> baseModel.hat;
									case "head" -> baseModel.head;
									case "left_arm", "left_sleeve" -> baseModel.leftArm;
									case "right_arm", "right_sleeve" -> baseModel.rightArm;
									case "left_leg", "left_pants" -> baseModel.leftLeg;
									case "right_leg", "right_pants" -> baseModel.rightLeg;
									default -> baseModel.body;
								};
							}

							@Override
							protected ItemStack getArmorItemForBone(AzRendererPipelineContext<UUID, T> context, AzBone bone) {
								return switch (bone.getName()) {
									case "hat" -> context.animatable().getEquippedStack(EquipmentSlot.HEAD);
									case "jacket" -> context.animatable().getEquippedStack(EquipmentSlot.CHEST);
									case "right_leg", "left_leg" ->
											context.animatable().getEquippedStack(EquipmentSlot.LEGS);
									case "right_pants", "left_pants" ->
											context.animatable().getEquippedStack(EquipmentSlot.FEET);
									default -> null;
								};
							}
						})
						.addRenderLayer(new AzBlockAndItemLayer<>() {

							@Override
							public ItemStack itemStackForBone(AzBone bone, T animatable) {
								return switch (bone.getName()) {
									case "right_arm" -> animatable.getEquippedStack(EquipmentSlot.MAINHAND);
									case "left_arm" -> animatable.getEquippedStack(EquipmentSlot.OFFHAND);
									default -> null;
								};
							}

							@Override
							protected ModelTransformationMode getTransformTypeForStack(AzBone bone, ItemStack stack, T animatable) {
								return switch (bone.getName()) {
									case "left_arm" -> ModelTransformationMode.THIRD_PERSON_LEFT_HAND;
									case "right_arm" -> ModelTransformationMode.THIRD_PERSON_RIGHT_HAND;
									default -> ModelTransformationMode.THIRD_PERSON_RIGHT_HAND;
								};
							}

							@Override
							protected void renderItemForBone(AzRendererPipelineContext<UUID, T> context, AzBone bone, ItemStack itemStack, T animatable) {
								if (Objects.equals(bone.getName(), "right_arm")) {

								} else if (Objects.equals(bone.getName(), "left_arm")) {
									if (itemStack.isOf(Items.SHIELD)) {
//										context.poseStack().translate(-10.0D, -6.0D, -12.0D);
										context.poseStack().multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0F));
									}
//									context.poseStack().multiply(0.0D, 0.1D, -0.1D);
								}
								context.poseStack().translate(0.0D, 0.1D, -0.1D);
								super.renderItemForBone(context, bone, itemStack, animatable);
							}
						})
						.build(),
				context
		);
	}
}