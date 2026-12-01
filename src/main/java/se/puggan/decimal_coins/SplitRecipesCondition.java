package se.puggan.decimal_coins;

import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.MapCodec;
import net.minecraftforge.common.crafting.conditions.ICondition;
import net.minecraftforge.fml.ModList;

/** Recipe condition "decimal_coins:split_recipes": the split_recipes setting (see {@link SplitRecipes}). */
public record SplitRecipesCondition() implements ICondition {
    public static final MapCodec<SplitRecipesCondition> CODEC = MapCodec.unit(new SplitRecipesCondition());

    @Override
    public boolean test(IContext context, DynamicOps<?> ops) {
        return CommonConfig.splitRecipes().enabled(ModList.get().isLoaded(SplitRecipes.POLYMORPH));
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}
