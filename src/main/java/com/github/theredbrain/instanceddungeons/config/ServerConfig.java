package com.github.theredbrain.instanceddungeons.config;

import com.github.theredbrain.instanceddungeons.InstancedDungeons;
import me.fzzyhmstrs.fzzy_config.config.Config;
import me.fzzyhmstrs.fzzy_config.validation.misc.ValidatedBoolean;

public class ServerConfig extends Config {

	public ServerConfig() {
		super(InstancedDungeons.identifier("server"));
	}

	public ValidatedBoolean enable_rpg_series_boss_equipment = new ValidatedBoolean(true);
}
