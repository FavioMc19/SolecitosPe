package net.kokoricraft.solcitospe.inits;

import net.kokoricraft.solcitospe.screens.CashRegisterScreenHandler;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;

public class GuiInit {
    public static final ScreenHandlerType<CashRegisterScreenHandler> CASH_REGISTER =
            Registry.register(
                    Registries.SCREEN_HANDLER,
                    Identifier.of("solcitospe", "cash_register"),
                    new ScreenHandlerType<>(CashRegisterScreenHandler::new, FeatureFlags.VANILLA_FEATURES)
            );

    public static void initialize() {

    }
}
