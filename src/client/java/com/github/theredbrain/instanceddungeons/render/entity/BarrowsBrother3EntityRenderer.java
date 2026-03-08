package com.github.theredbrain.instanceddungeons.render.entity;

import com.github.theredbrain.instanceddungeons.entity.mob.BarrowsBrother3Entity;
import com.github.theredbrain.instanceddungeons.render.entity.model.BarrowsBrotherModel;
import com.github.theredbrain.instanceddungeons.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class BarrowsBrother3EntityRenderer extends AbstractBarrowsBrotherRenderer<BarrowsBrother3Entity, BarrowsBrotherModel<BarrowsBrother3Entity>> {
	private static final Identifier TEXTURE = Identifier.ofVanilla("textures/entity/zombie/zombie.png");

	public BarrowsBrother3EntityRenderer(EntityRendererFactory.Context context) {
		this(context, EntityModelLayers.BARROWS_BROTHER, EntityModelLayers.BARROWS_BROTHER_INNER_ARMOR, EntityModelLayers.BARROWS_BROTHER_OUTER_ARMOR);
	}

	public BarrowsBrother3EntityRenderer(EntityRendererFactory.Context ctx, EntityModelLayer layer, EntityModelLayer legsArmorLayer, EntityModelLayer bodyArmorLayer) {
		super(
				ctx, new BarrowsBrotherModel<>(ctx.getPart(layer)), new BarrowsBrotherModel<>(ctx.getPart(legsArmorLayer)), new BarrowsBrotherModel<>(ctx.getPart(bodyArmorLayer))
		);
	}

	@Override
	public Identifier getTexture(BarrowsBrother3Entity barrowsBrother3Entity) {
		return TEXTURE;
	}
}
