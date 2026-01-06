package com.lunary;

import com.lunary.registry.ModParticles;
import net.fabricmc.api.ModInitializer;

import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Lunary implements ModInitializer {
	public static final String MOD_ID = "lunary";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModParticles.register();
	}

	public static Identifier id(String id) {
		return Identifier.of(MOD_ID, id);
	}
}