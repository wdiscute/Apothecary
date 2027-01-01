package com.wdiscute.apothecary.registry;

import com.wdiscute.apothecary.Apothecary;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public interface APParticles
{
    DeferredRegister<ParticleType<?>> PARTICLE_TYPES =
            DeferredRegister.create(BuiltInRegistries.PARTICLE_TYPE, Apothecary.MOD_ID);

    Supplier<SimpleParticleType> DUSKPLUME_PETAL =
            PARTICLE_TYPES.register("duskplume_petal", () -> new SimpleParticleType(false));

    Supplier<SimpleParticleType> MOONBELL_GLOW =
            PARTICLE_TYPES.register("moonbell_glow", () -> new SimpleParticleType(false));

    Supplier<SimpleParticleType> SNOWPUFF_FLUFF =
            PARTICLE_TYPES.register("snowpuff_fluff", () -> new SimpleParticleType(false));

    static void register(IEventBus eventBus)
    {
        PARTICLE_TYPES.register(eventBus);
    }
}
