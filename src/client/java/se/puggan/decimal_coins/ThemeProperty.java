package se.puggan.decimal_coins;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.select.SelectItemModelProperty;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

/**
 * Item model property "decimal_coins:theme": the coin model theme from the server config
 * (arabic, blank or roman), sent by the server. The item model definitions in assets/decimal_coins/items select on it.
 */
public record ThemeProperty() implements SelectItemModelProperty<String> {
    public static final SelectItemModelProperty.Type<ThemeProperty, String> TYPE =
            SelectItemModelProperty.Type.create(MapCodec.unit(new ThemeProperty()), Codec.STRING);

    @Override
    public String get(ItemStack stack, @Nullable ClientLevel level, @Nullable LivingEntity entity, int seed, ItemDisplayContext displayContext) {
        return DecimalCoinsClient.theme;
    }

    @Override
    public Codec<String> valueCodec() {
        return Codec.STRING;
    }

    @Override
    public SelectItemModelProperty.Type<ThemeProperty, String> type() {
        return TYPE;
    }
}
