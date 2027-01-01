package com.wdiscute.apothecary.datagen;

import com.wdiscute.apothecary.Apothecary;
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

    }

    private ItemModelBuilder simpleItem(DeferredItem<? extends Item> item)
    {
        return withExistingParent(item.getId().getPath(), mcLoc("item/generated")).texture("layer0", modLoc("item/" + item.getId().getPath()));
    }
}
