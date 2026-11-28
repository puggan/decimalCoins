package se.puggan.decimal_coins;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class Coin extends Item {
    static Item.Properties CoinProperties(ResourceKey<Item> key) {
        return new Item.Properties().stacksTo(50).setId(key);
    }

    public Coin(ResourceKey<Item> key) {
        super(CoinProperties(key));
    }
}
