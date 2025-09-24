package net.kokoricraft.solcitospe;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.kokoricraft.solcitospe.inits.BlockInit;
import net.kokoricraft.solcitospe.inits.EntityInit;
import net.kokoricraft.solcitospe.inits.GuiInit;
import net.kokoricraft.solcitospe.inits.ItemInit;
import net.kokoricraft.solcitospe.network.CoinPayload;
import net.kokoricraft.solcitospe.screens.CashRegisterScreenHandler;

public class Solcitospe implements ModInitializer {

    @Override
    public void onInitialize() {
        BlockInit.registerBlocks();
        EntityInit.initialize();
        GuiInit.initialize();
        ItemInit.initialize();

        PayloadTypeRegistry.playC2S().register(CoinPayload.ID, CoinPayload.CODEC);
        registerPackets();
    }

    private void registerPackets() {
        ServerPlayNetworking.registerGlobalReceiver(CoinPayload.ID, (payload, context) -> {
            context.server().execute(() -> {
                CashRegisterScreenHandler.handleCoins(context.player(), payload.coin(), payload.withdraw(), payload.type());
            });
        });
    }
}
