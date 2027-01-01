package com.wdiscute.apothecary;

import net.neoforged.neoforge.common.ModConfigSpec;

public interface APConfig
{
    //client
    ModConfigSpec.Builder BUILDER_CLIENT = new ModConfigSpec.Builder();

    ModConfigSpec SPEC = BUILDER_CLIENT.build();


    //server
    ModConfigSpec.Builder BUILDER_SERVER = new ModConfigSpec.Builder();

    ModConfigSpec SPEC_SERVER = BUILDER_SERVER.build();


    //common
    ModConfigSpec.Builder BUILDER_COMMON = new ModConfigSpec.Builder();

    ModConfigSpec SPEC_COMMON = BUILDER_COMMON.build();
}
