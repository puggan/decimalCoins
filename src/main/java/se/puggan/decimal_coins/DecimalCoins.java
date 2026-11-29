package se.puggan.decimal_coins;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public class DecimalCoins implements ModInitializer {
    public static String MOD_ID = "decimal_coins";

    @Override
    public void onInitialize() {
        int[] values = {1, 5, 10, 20, 100};

        for(int value : values) {
            ResourceLocation id = ResourceLocation.fromNamespaceAndPath(MOD_ID, "coin_" + value);
            ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);
            Coin coin = new Coin(key);
            Registry.register(BuiltInRegistries.ITEM, key, coin);
            ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(content -> {
                content.accept(coin);
            });
        }
    }
}
