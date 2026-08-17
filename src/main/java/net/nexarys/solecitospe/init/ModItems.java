package net.nexarys.solecitospe.init;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.nexarys.solecitospe.Solecitospe;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Solecitospe.MODID);

    public static final RegistryObject<Item> COIN_0 = ITEMS.register("coin_0",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> COIN_1 = ITEMS.register("coin_1",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> COIN_2 = ITEMS.register("coin_2",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> COIN_3 = ITEMS.register("coin_3",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> CASH_REGISTER = ITEMS.register("cash_register",
            () -> new BlockItem(ModBlocks.CASH_REGISTER.get(), new Item.Properties()));
}
