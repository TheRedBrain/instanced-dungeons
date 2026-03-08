package com.github.theredbrain.instanceddungeons.render.entity.model;

import com.github.theredbrain.instanceddungeons.entity.mob.AbstractBarrowsBrotherEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.entity.model.ArmorEntityModel;
import net.minecraft.client.render.entity.model.BipedEntityModel;

@Environment(EnvType.CLIENT)
public class BarrowsBrotherModel<T extends AbstractBarrowsBrotherEntity> extends BipedEntityModel<T> {
	public BarrowsBrotherModel(ModelPart modelPart) {
		super(modelPart);
	}

	public static TexturedModelData createBodyLayer() {
		return TexturedModelData.of(BipedEntityModel.getModelData(Dilation.NONE, 0.0F), 64, 64);
	}

	public static TexturedModelData createOuterArmorLayer() {
		return TexturedModelData.of(ArmorEntityModel.getModelData(new Dilation(1.0F)), 64, 32);
	}

	public static TexturedModelData createInnerArmorLayer() {
		return TexturedModelData.of(ArmorEntityModel.getModelData(new Dilation(0.5F)), 64, 32);
	}

}
