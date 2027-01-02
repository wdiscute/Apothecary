package com.wdiscute.apothecary.registry;

import com.wdiscute.apothecary.APColors;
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

    DeferredBlock<DuskplumeBlock> PURPLE_DUSKPLUME = registerFlower("purple_duskplume", () -> new DuskplumeBlock(BlockBehaviour.Properties.of(), 0, APColors.PURPLE_DUSKPLUME));
    DeferredBlock<DuskplumeBlock> RED_DUSKPLUME = registerFlower("red_duskplume", () -> new DuskplumeBlock(BlockBehaviour.Properties.of(), 0, APColors.RED_DUSKPLUME));
    DeferredBlock<DuskplumeBlock> BLUE_DUSKPLUME = registerFlower("blue_duskplume", () -> new DuskplumeBlock(BlockBehaviour.Properties.of(), 0, APColors.BLUE_DUSKPLUME));

    DeferredBlock<MoonbellBlock> BLUE_MOONBELL = registerFlower("blue_moonbell", () -> new MoonbellBlock(BlockBehaviour.Properties.of(), 10, APColors.BLUE_MOONBELL));
    DeferredBlock<MoonbellBlock> YELLOW_MOONBELL = registerFlower("yellow_moonbell", () -> new MoonbellBlock(BlockBehaviour.Properties.of(), 10, APColors.YELLOW_MOONBELL));
    DeferredBlock<MoonbellBlock> PINK_MOONBELL = registerFlower("pink_moonbell", () -> new MoonbellBlock(BlockBehaviour.Properties.of(), 10, APColors.PINK_MOONBELL));

    DeferredBlock<SnowpuffBlock> WHITE_SNOWPUFF = registerFlower("white_snowpuff", () -> new SnowpuffBlock(BlockBehaviour.Properties.of(), 0, APColors.WHITE_SNOWPUFF));
    DeferredBlock<SnowpuffBlock> YELLOW_SNOWPUFF = registerFlower("yellow_snowpuff", () -> new SnowpuffBlock(BlockBehaviour.Properties.of(), 0, APColors.YELLOW_SNOWPUFF));
    DeferredBlock<SnowpuffBlock> GRAY_SNOWPUFF = registerFlower("gray_snowpuff", () -> new SnowpuffBlock(BlockBehaviour.Properties.of(), 0, APColors.GRAY_SNOWPUFF));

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
