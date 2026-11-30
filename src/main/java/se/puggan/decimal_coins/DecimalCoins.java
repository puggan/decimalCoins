package se.puggan.decimal_coins;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DecimalCoins implements ModInitializer {
    public static String MOD_ID = "decimal_coins";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    /** The running world's coin_model, sent to each player that joins. */
    private static String coinModel = CoinModel.ARABIC;

    @Override
    public void onInitialize() {
        int[] values = {1, 5, 10, 20, 100};

        for(int value : values) {
            Identifier id = Identifier.fromNamespaceAndPath(MOD_ID, "coin_" + value);
            ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);
            Coin coin = new Coin(key);
            Registry.register(BuiltInRegistries.ITEM, key, coin);
            CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(content -> {
                content.accept(coin);
            });
        }

        ResourceConditions.register(SplitRecipesCondition.TYPE);
        FabricConfig.splitRecipes(); // writes config/decimal_coins.json with the default if it is missing

        PayloadTypeRegistry.clientboundPlay().register(CoinModelPayload.TYPE, CoinModelPayload.STREAM_CODEC);
        ServerLifecycleEvents.SERVER_STARTING.register(server -> coinModel = FabricConfig.coinModel(server));
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> sendCoinModel(handler.getPlayer()));
        // /reload also re-reads the world's coin_model and tells everyone
        ServerLifecycleEvents.END_DATA_PACK_RELOAD.register((server, resources, success) -> {
            coinModel = FabricConfig.coinModel(server);
            server.getPlayerList().getPlayers().forEach(DecimalCoins::sendCoinModel);
        });
    }

    private static void sendCoinModel(ServerPlayer player) {
        if (ServerPlayNetworking.canSend(player, CoinModelPayload.TYPE)) {
            ServerPlayNetworking.send(player, new CoinModelPayload(coinModel));
        }
    }
}
