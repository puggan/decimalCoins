package se.puggan.decimal_coins;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.object.builder.v1.client.model.FabricModelPredicateProviderRegistry;
import net.minecraft.item.Item;
import net.minecraft.util.Identifier;

/**
 * Switches the coin item models between the arabic (default), blank and roman variants, per the server's
 * coin_model. Each coin model has overrides on the "decimal_coins:theme" predicate: 0 arabic, 0.5 blank, 1 roman.
 */
public class DecimalCoinsClient implements ClientModInitializer {
    static volatile String theme = CoinModel.ARABIC;

    @Override
    public void onInitializeClient() {
        Identifier property = Identifier.of(DecimalCoins.MOD_ID, "theme");
        for (Item coin : DecimalCoins.COINS) {
            FabricModelPredicateProviderRegistry.register(coin, property, (stack, world, entity, seed) -> switch (theme) {
                case CoinModel.BLANK -> 0.5F;
                case CoinModel.ROMAN -> 1.0F;
                default -> 0.0F;
            });
        }
        ClientPlayNetworking.registerGlobalReceiver(CoinModelPayload.ID, (payload, context) -> theme = CoinModel.valid(payload.mode()));
        // Leaving a world: back to the default models
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> theme = CoinModel.ARABIC);
    }
}
