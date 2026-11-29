
package com.nivex;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {

    private static final ModConfigSpec.Builder BUILDER =
            new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue ENABLED =
            BUILDER
                    .comment("Enable Nivex Client")
                    .define("enabled", true);

    static final ModConfigSpec SPEC = BUILDER.build();
}
