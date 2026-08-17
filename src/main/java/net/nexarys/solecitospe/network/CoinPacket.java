package net.nexarys.solecitospe.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import net.nexarys.solecitospe.menu.CashRegisterMenu;

import java.util.function.Supplier;

public record CoinPacket(int coin, boolean withdraw, int type) {

    public static void encode(CoinPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.coin);
        buf.writeBoolean(msg.withdraw);
        buf.writeInt(msg.type);
    }

    public static CoinPacket decode(FriendlyByteBuf buf) {
        return new CoinPacket(buf.readInt(), buf.readBoolean(), buf.readInt());
    }

    public static void handle(CoinPacket msg, Supplier<NetworkEvent.Context> ctxSupplier) {
        NetworkEvent.Context ctx = ctxSupplier.get();
        ctx.enqueueWork(() -> {
            ServerPlayer player = ctx.getSender();
            if (player != null) {
                CashRegisterMenu.handleCoins(player, msg.coin(), msg.withdraw(), msg.type());
            }
        });
        ctx.setPacketHandled(true);
    }
}
