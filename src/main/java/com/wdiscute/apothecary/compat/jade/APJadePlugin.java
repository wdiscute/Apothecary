package com.wdiscute.apothecary.compat.jade;

import com.wdiscute.apothecary.blocks.AbstractFlowerBlock;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin
public class APJadePlugin implements IWailaPlugin
{
    @Override
    public void registerClient(IWailaClientRegistration registration)
    {
        registration.registerBlockComponent(new APJadeFlowerProvider(), AbstractFlowerBlock.class);
    }
}
