package com.multiarmor.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class MultiArmorConfig {
    public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.IntValue maxArmorSets;
    public static final ModConfigSpec.IntValue defaultArmorSets;
    public static final ModConfigSpec.BooleanValue allowAttributeStacking;
    public static final ModConfigSpec.BooleanValue allowDuplicateArmor;
    public static final ModConfigSpec.BooleanValue syncEveryTick;

    static {
        BUILDER.push("GeneralSettings");
        
        maxArmorSets = BUILDER.comment("Maximum number of armor sets allowed.")
                .defineInRange("maxArmorSets", 10, 1, 100);
        
        defaultArmorSets = BUILDER.comment("Default number of armor sets given to players.")
                .defineInRange("defaultArmorSets", 2, 1, 100);
                
        allowAttributeStacking = BUILDER.comment("Allow stats from multiple armor sets to stack.")
                .define("allowAttributeStacking", true);
                
        allowDuplicateArmor = BUILDER.comment("Allow equipping the exact same armor piece multiple times.")
                .define("allowDuplicateArmor", true);
                
        syncEveryTick = BUILDER.comment("Force sync armor data every tick (Not recommended for TPS).")
                .define("syncEveryTick", false);

        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
