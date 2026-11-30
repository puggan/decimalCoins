package se.puggan.decimal_coins;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

/** Server to client: the world's coin_model setting. */
public record CoinModelPayload(String mode) implements CustomPayload {
    public static final CustomPayload.Id<CoinModelPayload> ID = new CustomPayload.Id<>(Identifier.of(DecimalCoins.MOD_ID, "coin_model"));
    public static final PacketCodec<ByteBuf, CoinModelPayload> CODEC =
            PacketCodec.tuple(PacketCodecs.STRING, CoinModelPayload::mode, CoinModelPayload::new);

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
