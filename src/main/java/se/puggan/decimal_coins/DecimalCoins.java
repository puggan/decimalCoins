package se.puggan.decimal_coins;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.common.crafting.conditions.ICondition;
import net.minecraft.world.item.Item;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.bus.BusGroup;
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

    public DecimalCoins(FMLJavaModLoadingContext context) {
        int[] values = {1, 5, 10, 20, 100};
        for (int value : values) {
            String name = "coin_" + value;
            ITEMS.register(name, () -> new Coin(ITEMS.key(name)));
        }

        BusGroup modBusGroup = context.getModBusGroup();
        ITEMS.register(modBusGroup);
        CONDITIONS.register("split_recipes", () -> SplitRecipesCondition.CODEC);
        CONDITIONS.register(modBusGroup);
        context.registerConfig(ModConfig.Type.COMMON, CommonConfig.SPEC);
        BuildCreativeModeTabContentsEvent.BUS.addListener(DecimalCoins::addToCreativeTab);
        context.registerConfig(ModConfig.Type.SERVER, ServerConfig.SPEC);

        if (FMLEnvironment.dist == Dist.CLIENT) {
            ClientModels.register(modBusGroup);
        }
    }

    private static void addToCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            ITEMS.getEntries().forEach(event::accept);
        }
    }
}
