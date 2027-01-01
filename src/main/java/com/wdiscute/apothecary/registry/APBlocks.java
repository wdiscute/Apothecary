package com.wdiscute.apothecary.registry;

import com.wdiscute.apothecary.Apothecary;
import com.wdiscute.apothecary.blocks.FlowerBlockItem;
import com.wdiscute.apothecary.blocks.duskplume.DuskplumeBlock;
import com.wdiscute.apothecary.blocks.moonbell.MoonbellBlock;
import com.wdiscute.apothecary.blocks.snowpuff.SnowpuffBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public interface APBlocks
{
    DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Apothecary.MOD_ID);

    DeferredBlock<DuskplumeBlock> DUSKPLUME = registerFlower("duskplume", () -> new DuskplumeBlock(BlockBehaviour.Properties.of()));
    DeferredBlock<MoonbellBlock> MOONBELL = registerFlower("moonbell", () -> new MoonbellBlock(BlockBehaviour.Properties.of()));
    DeferredBlock<SnowpuffBlock> SNOWPUFF = registerFlower("snowpuff", () -> new SnowpuffBlock(BlockBehaviour.Properties.of()));

    private static <T extends Block> DeferredBlock<T> registerFlower(String name, Supplier<T> block)
    {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        APItems.ITEMS.register(name, () -> new FlowerBlockItem(toReturn.get(), new Item.Properties()));
        return toReturn;
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block)
    {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        APItems.ITEMS.register(name, () -> new BlockItem(toReturn.get(), new Item.Properties()));
        return toReturn;
    }

    static void register(IEventBus eventBus)
    {
        BLOCKS.register(eventBus);
    }
}
