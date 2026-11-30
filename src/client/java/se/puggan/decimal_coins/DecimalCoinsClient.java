package se.puggan.decimal_coins;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.renderer.item.properties.select.SelectItemModelProperties;
import net.minecraft.resources.ResourceLocation;

/**
 * Switches the coin item models between the arabic (default), blank and roman variants, per the server's
 * coin_model. The item model definitions select on the "decimal_coins:theme" property, which reads {@link #theme}.
 */
public class DecimalCoinsClient implements ClientModInitializer {
    static volatile String theme = CoinModel.ARABIC;

    @Override
    public void onInitializeClient() {
        // Fabric API has no hook for select properties, so this uses the vanilla registry
        // (made accessible by decimal_coins.classtweaker)
        SelectItemModelProperties.ID_MAPPER.put(ResourceLocation.fromNamespaceAndPath(DecimalCoins.MOD_ID, "theme"), ThemeProperty.TYPE);
        ClientPlayNetworking.registerGlobalReceiver(CoinModelPayload.TYPE, (payload, context) -> theme = CoinModel.valid(payload.mode()));
        // Leaving a world: back to the default models
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> theme = CoinModel.ARABIC);
    }
}
