package se.puggan.decimal_coins;

import net.minecraft.world.item.Item;

public class Coin extends Item {
    static Item.Properties CoinProperties() {
        return new Item.Properties().stacksTo(50);
    }

    public Coin() {
        super(CoinProperties());
    }
}
