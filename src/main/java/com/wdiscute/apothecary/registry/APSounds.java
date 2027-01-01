package com.wdiscute.apothecary.registry;

import com.wdiscute.apothecary.Apothecary;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public interface APSounds
{
    DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, Apothecary.MOD_ID);

    private static Supplier<SoundEvent> registerSoundEvent(String name)
    {
        ResourceLocation id = Apothecary.rl(name);
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(id));
    }

    static void register(IEventBus eventBus)
    {
        SOUND_EVENTS.register(eventBus);
    }
}
