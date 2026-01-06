package com.lunary;

import com.lunary.particle.PlaneParticle;
import com.lunary.registry.ModParticles;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.client.particle.EndRodParticle;

public class LunaryClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ParticleFactoryRegistry.getInstance().register(ModParticles.PLANE_PARTICLE, PlaneParticle.Factory::new);
	}
}