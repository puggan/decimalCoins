package se.puggan.decimal_coins;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DecimalCoins implements ModInitializer {
    public static String MOD_ID = "decimal_coins";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    /** The coin items, for the client's model switch. */
    public static final List<Item> COINS = new ArrayList<>();
    /** The running world's coin_model, sent to each player that joins. */
    private static String coinModel = CoinModel.ARABIC;

    @Override
    public void onInitialize() {
        int[] values = {1, 5, 10, 20, 100};

        for(int value : values) {
            Identifier id = new Identifier(MOD_ID, "coin_" + value);
            Coin coin = new Coin();
            Registry.register(Registries.ITEM, id, coin);
            COINS.add(coin);
            ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(content -> {
                content.add(coin);
            });
        }

        ResourceConditions.register(SplitRecipesCondition.TYPE);
        FabricConfig.splitRecipes(); // writes config/decimal_coins.json with the default if it is missing

        PayloadTypeRegistry.playS2C().register(CoinModelPayload.ID, CoinModelPayload.CODEC);
        ServerLifecycleEvents.SERVER_STARTING.register(server -> coinModel = FabricConfig.coinModel(server));
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> sendCoinModel(handler.getPlayer()));
        // /reload also re-reads the world's coin_model and tells everyone
        ServerLifecycleEvents.END_DATA_PACK_RELOAD.register((server, resources, success) -> {
            coinModel = FabricConfig.coinModel(server);
            server.getPlayerManager().getPlayerList().forEach(DecimalCoins::sendCoinModel);
        });
    }

    private static void sendCoinModel(ServerPlayerEntity player) {
        if (ServerPlayNetworking.canSend(player, CoinModelPayload.ID)) {
            ServerPlayNetworking.send(player, new CoinModelPayload(coinModel));
        }
    }
}
