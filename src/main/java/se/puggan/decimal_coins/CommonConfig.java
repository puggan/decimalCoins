package se.puggan.decimal_coins;

import net.minecraftforge.common.ForgeConfigSpec;

/**
 * Settings read at startup, before any world loads (config/decimal_coins-common.toml): the split recipes are loaded
 * with the world's data packs, before the server config is available.
 */
public class CommonConfig {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.EnumValue<SplitRecipes> SPLIT_RECIPES;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        SPLIT_RECIPES = builder.comment(SplitRecipes.COMMENT).defineEnum("split_recipes", SplitRecipes.IF_POLYMORPH);
        SPEC = builder.build();
    }

    public static SplitRecipes splitRecipes() {
        return SPEC.isLoaded() ? SPLIT_RECIPES.get() : SPLIT_RECIPES.getDefault();
    }
}
