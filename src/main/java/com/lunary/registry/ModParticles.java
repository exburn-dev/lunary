package com.lunary.registry;

import com.lunary.Lunary;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class ModParticles {

    public static final SimpleParticleType PLANE_PARTICLE = registerSimple("plane_particle", false);

    private static SimpleParticleType registerSimple(String name, boolean alwaysSpawn) {
        return Registry.register(Registries.PARTICLE_TYPE, Lunary.id(name), FabricParticleTypes.simple(alwaysSpawn));
    }

    public static void register() {

    }
}
