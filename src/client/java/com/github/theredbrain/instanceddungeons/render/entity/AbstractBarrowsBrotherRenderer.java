package com.github.theredbrain.instanceddungeons.render.entity;

import com.github.theredbrain.instanceddungeons.entity.mob.AbstractBarrowsBrotherEntity;
import com.github.theredbrain.instanceddungeons.render.entity.model.BarrowsBrotherModel;
import com.github.theredbrain.instanceddungeons.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.BipedEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.util.Identifier;

public abstract class AbstractBarrowsBrotherRenderer<T extends AbstractBarrowsBrotherEntity, M extends BarrowsBrotherModel<T>> extends BipedEntityRenderer<T, M> {
	private static final Identifier TEXTURE = Identifier.ofVanilla("textures/entity/zombie/zombie.png");

	public AbstractBarrowsBrotherRenderer(EntityRendererFactory.Context context, M bodyModel, M legsArmorModel, M bodyArmorModel) {
		super(context, bodyModel, 0.5F);
		this.addFeature(new ArmorFeatureRenderer<>(this, legsArmorModel, bodyArmorModel, context.getModelManager()));
	}

	@Override
	public Identifier getTexture(T entity) {
		return TEXTURE;
	}

}