package se.puggan.decimal_coins;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.common.crafting.conditions.ICondition;
import net.minecraft.world.item.Item;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

// The value here should match an entry in the META-INF/mods.toml file
@Mod("decimal_coins")
public class DecimalCoins {
    public static String MOD_ID = "decimal_coins";
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MOD_ID);
    public static final DeferredRegister<MapCodec<? extends ICondition>> CONDITIONS =
            DeferredRegister.create(ForgeRegistries.Keys.CONDITION_SERIALIZERS, MOD_ID);

    public DecimalCoins() {
        int[] values = {1, 5, 10, 20, 100};
        for (int value : values) {
            ITEMS.register("coin_" + value, Coin::new);
        }

        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(modEventBus);
        CONDITIONS.register("split_recipes", () -> SplitRecipesCondition.CODEC);
        CONDITIONS.register(modEventBus);
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, CommonConfig.SPEC);
        modEventBus.addListener(DecimalCoins::addToCreativeTab);
        ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER, ServerConfig.SPEC);

        if (FMLEnvironment.dist == Dist.CLIENT) {
            ClientModels.register(modEventBus);
        }
    }

    private static void addToCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            ITEMS.getEntries().forEach(event::accept);
        }
    }
}
