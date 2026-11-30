package se.puggan.decimal_coins;

import com.mojang.serialization.MapCodec;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceCondition;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditionType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.RegistryOps;
import org.jetbrains.annotations.Nullable;

/** Recipe condition "decimal_coins:split_recipes": the split_recipes setting (see {@link SplitRecipes}). */
public record SplitRecipesCondition() implements ResourceCondition {
    public static final ResourceConditionType<SplitRecipesCondition> TYPE = ResourceConditionType.create(
            ResourceLocation.fromNamespaceAndPath(DecimalCoins.MOD_ID, "split_recipes"), MapCodec.unit(new SplitRecipesCondition()));

    @Override
    public ResourceConditionType<?> getType() {
        return TYPE;
    }

    @Override
    public boolean test(@Nullable RegistryOps.RegistryInfoLookup registryInfo) {
        return FabricConfig.splitRecipes().enabled(FabricLoader.getInstance().isModLoaded(SplitRecipes.POLYMORPH));
    }
}
