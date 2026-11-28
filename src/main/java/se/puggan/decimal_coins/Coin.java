package se.puggan.decimal_coins;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;

public class Coin extends Item {
    static Item.Properties CoinProperties() {
        return new Item.Properties().tab(CreativeModeTab.TAB_MISC).stacksTo(50);
    }

    public Coin() {
        super(CoinProperties());
    }
}
