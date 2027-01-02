package com.wdiscute.apothecary.registry;

import com.mojang.serialization.MapCodec;
import com.wdiscute.apothecary.Apothecary;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public interface APParticles
{
    DeferredRegister<ParticleType<?>> PARTICLE_TYPES =
            DeferredRegister.create(BuiltInRegistries.PARTICLE_TYPE, Apothecary.MOD_ID);

    Supplier<ParticleType<ColorParticleOption>> DUSKPLUME_PETAL = registerColored("duskplume_petal");

    Supplier<ParticleType<ColorParticleOption>> MOONBELL_GLOW = registerColored("moonbell_glow");

    Supplier<ParticleType<ColorParticleOption>> SNOWPUFF_FLUFF = registerColored("snowpuff_fluff");

    private static Supplier<ParticleType<ColorParticleOption>> registerColored(String name)
    {
        return PARTICLE_TYPES.register(name, () -> new ParticleType<>(false)
        {
            @Override
            public MapCodec<ColorParticleOption> codec()
            {
                return ColorParticleOption.codec(this);
            }

            @Override
            public StreamCodec<? super RegistryFriendlyByteBuf, ColorParticleOption> streamCodec()
            {
                return ColorParticleOption.streamCodec(this);
            }
        });
    }

    static void register(IEventBus eventBus)
    {
        PARTICLE_TYPES.register(eventBus);
    }
}
