package com.wdiscute.apothecary.datagen;

import com.wdiscute.apothecary.Apothecary;
import com.wdiscute.apothecary.registry.APBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;

public class DGAPItemModelProvider extends ItemModelProvider
{
    public DGAPItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper)
    {
        super(output, Apothecary.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels()
    {
        flower(APBlocks.PURPLE_DUSKPLUME, modLoc("item/purple_duskplume"));
        flower(APBlocks.RED_DUSKPLUME, modLoc("item/red_duskplume"));
        flower(APBlocks.BLUE_DUSKPLUME, modLoc("item/blue_duskplume"));

        //placeholder icons
        flower(APBlocks.BLUE_MOONBELL, mcLoc("block/blue_orchid"));
        flower(APBlocks.YELLOW_MOONBELL, mcLoc("block/orange_tulip"));
        flower(APBlocks.PINK_MOONBELL, mcLoc("block/pink_tulip"));
        flower(APBlocks.WHITE_SNOWPUFF, mcLoc("block/white_tulip"));
        flower(APBlocks.YELLOW_SNOWPUFF, mcLoc("block/dandelion"));
        flower(APBlocks.GRAY_SNOWPUFF, mcLoc("block/azure_bluet"));
    }

    private void flower(DeferredBlock<?> block, ResourceLocation icon)
    {
        withExistingParent(block.getId().getPath(), mcLoc("item/generated")).texture("layer0", icon);
    }

    private ItemModelBuilder simpleItem(DeferredItem<? extends Item> item)
    {
        return withExistingParent(item.getId().getPath(), mcLoc("item/generated")).texture("layer0", modLoc("item/" + item.getId().getPath()));
    }
}
