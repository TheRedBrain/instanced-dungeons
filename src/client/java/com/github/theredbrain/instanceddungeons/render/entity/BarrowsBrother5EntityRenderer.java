package com.github.theredbrain.instanceddungeons.render.entity;

import com.github.theredbrain.instanceddungeons.entity.mob.BarrowsBrother5Entity;
import com.github.theredbrain.instanceddungeons.render.entity.model.BarrowsBrotherModel;
import com.github.theredbrain.instanceddungeons.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class BarrowsBrother5EntityRenderer extends AbstractBarrowsBrotherRenderer<BarrowsBrother5Entity, BarrowsBrotherModel<BarrowsBrother5Entity>> {
	private static final Identifier TEXTURE = Identifier.ofVanilla("textures/entity/zombie/zombie.png");

	public BarrowsBrother5EntityRenderer(EntityRendererFactory.Context context) {
		this(context, EntityModelLayers.BARROWS_BROTHER, EntityModelLayers.BARROWS_BROTHER_INNER_ARMOR, EntityModelLayers.BARROWS_BROTHER_OUTER_ARMOR);
	}

	public BarrowsBrother5EntityRenderer(EntityRendererFactory.Context ctx, EntityModelLayer layer, EntityModelLayer legsArmorLayer, EntityModelLayer bodyArmorLayer) {
		super(
				ctx, new BarrowsBrotherModel<>(ctx.getPart(layer)), new BarrowsBrotherModel<>(ctx.getPart(legsArmorLayer)), new BarrowsBrotherModel<>(ctx.getPart(bodyArmorLayer))
		);
	}

	@Override
	public Identifier getTexture(BarrowsBrother5Entity barrowsBrother5Entity) {
		return TEXTURE;
	}
}
