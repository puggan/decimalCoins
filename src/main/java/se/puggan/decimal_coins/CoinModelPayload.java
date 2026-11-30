package se.puggan.decimal_coins;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

/** Server to client: the world's coin_model setting. */
public record CoinModelPayload(String mode) implements CustomPacketPayload {
    public static final Type<CoinModelPayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(DecimalCoins.MOD_ID, "coin_model"));
    public static final StreamCodec<RegistryFriendlyByteBuf, CoinModelPayload> STREAM_CODEC =
            ByteBufCodecs.STRING_UTF8.map(CoinModelPayload::new, CoinModelPayload::mode).cast();

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
