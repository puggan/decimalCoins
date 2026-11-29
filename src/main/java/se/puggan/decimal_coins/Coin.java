package se.puggan.decimal_coins;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class Coin extends Item {
    /** Since 1.21.2 the item properties carry the item's registry key. */
    static Item.Properties CoinProperties(ResourceKey<Item> key) {
        return new Item.Properties().setId(key).stacksTo(50);
    }

    public Coin(ResourceKey<Item> key) {
        super(CoinProperties(key));
    }
}
