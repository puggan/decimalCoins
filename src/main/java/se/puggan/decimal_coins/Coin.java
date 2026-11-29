package se.puggan.decimal_coins;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class Coin extends Item {
    /** Since 1.21.2 the item properties carry the item's registry key. */
    static Item.Properties CoinProperties(Identifier id) {
        return new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id)).stacksTo(50);
    }

    public Coin(Identifier id) {
        super(CoinProperties(id));
    }
}
