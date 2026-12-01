package se.puggan.decimal_coins;

/**
 * When to load the extra split recipes (10 into 10 one-coins, 20 into 4 five-coins, ...). They share their input
 * with the normal splits, so without a mod that lets you choose between recipes, like Polymorph, the crafting
 * table just uses one of them.
 */
public enum SplitRecipes {
    NEVER,
    ALWAYS,
    IF_POLYMORPH;

    public static final String POLYMORPH = "polymorph";
    public static final String COMMENT = "Extra split recipes (10 into 10 one-coins, 20 into 20 one-coins, 20 into 4 five-coins, "
            + "100 into 20 five-coins, 100 into 10 ten-coins). They share their input with the normal splits, so without "
            + "a mod to choose between recipes the split you get may vary. NEVER, ALWAYS, or IF_POLYMORPH (only when "
            + "Polymorph is installed).";

    public boolean enabled(boolean polymorphLoaded) {
        return this == ALWAYS || (this == IF_POLYMORPH && polymorphLoaded);
    }
}
