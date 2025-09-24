package net.kokoricraft.solcitospe.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.kokoricraft.solcitospe.client.screens.CashRegisterScreen;
import net.kokoricraft.solcitospe.inits.BlockInit;
import net.kokoricraft.solcitospe.inits.GuiInit;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.render.RenderLayer;

public class SolcitospeClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        registerBlocks();
        registerGuis();
    }

    public void registerBlocks() {
        BlockRenderLayerMap.INSTANCE.putBlock(BlockInit.CASH_REGISTER, RenderLayer.getCutout());
    }

    public void registerGuis() {
        HandledScreens.register(GuiInit.CASH_REGISTER, CashRegisterScreen::new);
    }
}
