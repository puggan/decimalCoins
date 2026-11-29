package se.puggan.decimal_coins;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod("decimal_coins")
public class DecimalCoins {
    public static String MOD_ID = "decimal_coins";
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, MOD_ID);

    public DecimalCoins(IEventBus modEventBus, ModContainer modContainer) {
        int[] values = {1, 5, 10, 20, 100};
        for (int value : values) {
            ITEMS.register("coin_" + value, Coin::new); // gets the registry id
        }

        ITEMS.register(modEventBus);
        modEventBus.addListener(DecimalCoins::addToCreativeTab);
        modContainer.registerConfig(ModConfig.Type.SYNCED, // SERVER before NeoForge 26.3
                ServerConfig.SPEC);

        if (FMLEnvironment.getDist() == Dist.CLIENT) {
            ClientModels.register(modEventBus);
        }
    }

    private static void addToCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            ITEMS.getEntries().forEach(item -> event.accept(item.get()));
        }
    }
}
