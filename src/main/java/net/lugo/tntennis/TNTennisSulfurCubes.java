package net.lugo.tntennis;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TNTennisSulfurCubes implements ModInitializer {
	public static final String MOD_ID = "tntennis";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("TNTennis Sulfur Cubes initializing!");
	}
}