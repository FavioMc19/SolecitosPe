package net.nexarys.solecitospe.init;

import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.nexarys.solecitospe.Solecitospe;
import net.nexarys.solecitospe.menu.CashRegisterMenu;

public class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(ForgeRegistries.MENU_TYPES, Solecitospe.MODID);

    public static final RegistryObject<MenuType<CashRegisterMenu>> CASH_REGISTER =
            MENUS.register("cash_register",
                    () -> IForgeMenuType.create((windowId, inv, data) -> new CashRegisterMenu(windowId, inv)));
}
