package com.wdiscute.apothecary.registry;

import com.wdiscute.apothecary.Apothecary;
import com.wdiscute.apothecary.blocks.duskplume.DuskplumeBlockEntity;
import com.wdiscute.apothecary.blocks.moonbell.MoonbellBlockEntity;
import com.wdiscute.apothecary.blocks.snowpuff.SnowpuffBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public interface APBlockEntities
{
    DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, Apothecary.MOD_ID);

    Supplier<BlockEntityType<DuskplumeBlockEntity>> DUSKPLUME = BLOCK_ENTITIES.register("duskplume",
            () -> BlockEntityType.Builder.of(DuskplumeBlockEntity::new, APBlocks.DUSKPLUME.get()).build(null));

    Supplier<BlockEntityType<MoonbellBlockEntity>> MOONBELL = BLOCK_ENTITIES.register("moonbell",
            () -> BlockEntityType.Builder.of(MoonbellBlockEntity::new, APBlocks.MOONBELL.get()).build(null));

    Supplier<BlockEntityType<SnowpuffBlockEntity>> SNOWPUFF = BLOCK_ENTITIES.register("snowpuff",
            () -> BlockEntityType.Builder.of(SnowpuffBlockEntity::new, APBlocks.SNOWPUFF.get()).build(null));

    static void register(IEventBus eventBus)
    {
        BLOCK_ENTITIES.register(eventBus);
    }
}
