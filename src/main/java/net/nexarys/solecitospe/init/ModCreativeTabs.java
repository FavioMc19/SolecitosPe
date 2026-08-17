package net.nexarys.solecitospe.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.nexarys.solecitospe.Solecitospe;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Solecitospe.MODID);

    public static final RegistryObject<CreativeModeTab> SOLECITOSPE_TAB =
            CREATIVE_MODE_TABS.register("solecitospe_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.solecitospe_tab"))
                    .icon(() -> ModItems.COIN_0.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(ModBlocks.CASH_REGISTER.get());
                        output.accept(ModItems.COIN_0.get());
                        output.accept(ModItems.COIN_1.get());
                        output.accept(ModItems.COIN_2.get());
                        output.accept(ModItems.COIN_3.get());
                    }).build());
}
