package net.kokoricraft.solcitospe.network;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record CoinPayload(int coin, boolean withdraw, int type) implements CustomPayload {
    public static final Identifier IDENTIFIER = Identifier.of("solcitospe", "coin");
    public static final Id<CoinPayload> ID = new Id<>(IDENTIFIER);
    public static final PacketCodec<RegistryByteBuf, CoinPayload> CODEC = PacketCodec.tuple(
            PacketCodecs.INTEGER, CoinPayload::coin,
            PacketCodecs.BOOL, CoinPayload::withdraw,
            PacketCodecs.INTEGER, CoinPayload::type,
            CoinPayload::new
    );

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
