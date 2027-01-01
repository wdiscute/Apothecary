package com.wdiscute.apothecary.datagen;

import com.wdiscute.apothecary.Apothecary;
import com.wdiscute.apothecary.registry.APBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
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
        withExistingParent(APBlocks.DUSKPLUME.getId().getPath(), mcLoc("item/generated")).texture("layer0", modLoc("item/duskplume"));

        //placeholder icons
        withExistingParent(APBlocks.MOONBELL.getId().getPath(), mcLoc("item/generated")).texture("layer0", mcLoc("block/blue_orchid"));
        withExistingParent(APBlocks.SNOWPUFF.getId().getPath(), mcLoc("item/generated")).texture("layer0", mcLoc("block/white_tulip"));
    }

    private ItemModelBuilder simpleItem(DeferredItem<? extends Item> item)
    {
        return withExistingParent(item.getId().getPath(), mcLoc("item/generated")).texture("layer0", modLoc("item/" + item.getId().getPath()));
    }
}
