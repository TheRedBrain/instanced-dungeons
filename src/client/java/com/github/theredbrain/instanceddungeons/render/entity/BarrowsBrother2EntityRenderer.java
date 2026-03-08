package com.github.theredbrain.instanceddungeons.render.entity;

import com.github.theredbrain.instanceddungeons.entity.mob.BarrowsBrother2Entity;
import com.github.theredbrain.instanceddungeons.render.entity.model.BarrowsBrotherModel;
import com.github.theredbrain.instanceddungeons.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class BarrowsBrother2EntityRenderer extends AbstractBarrowsBrotherRenderer<BarrowsBrother2Entity, BarrowsBrotherModel<BarrowsBrother2Entity>> {
	private static final Identifier TEXTURE = Identifier.ofVanilla("textures/entity/zombie/zombie.png");

	public BarrowsBrother2EntityRenderer(EntityRendererFactory.Context context) {
		this(context, EntityModelLayers.BARROWS_BROTHER, EntityModelLayers.BARROWS_BROTHER_INNER_ARMOR, EntityModelLayers.BARROWS_BROTHER_OUTER_ARMOR);
	}

	public BarrowsBrother2EntityRenderer(EntityRendererFactory.Context ctx, EntityModelLayer layer, EntityModelLayer legsArmorLayer, EntityModelLayer bodyArmorLayer) {
		super(
				ctx, new BarrowsBrotherModel<>(ctx.getPart(layer)), new BarrowsBrotherModel<>(ctx.getPart(legsArmorLayer)), new BarrowsBrotherModel<>(ctx.getPart(bodyArmorLayer))
		);
	}

	@Override
	public Identifier getTexture(BarrowsBrother2Entity barrowsBrother2Entity) {
		return TEXTURE;
	}
}
