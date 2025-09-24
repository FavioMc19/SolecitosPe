package net.kokoricraft.solcitospe.inits;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ItemInit {

    public static Item COIN_0 = register("coin_0", new Item(new Item.Settings()));
    public static Item COIN_1 = register("coin_1", new Item(new Item.Settings()));
    public static Item COIN_2 = register("coin_2", new Item(new Item.Settings()));
    public static Item COIN_3 = register("coin_3", new Item(new Item.Settings()));

    public static void initialize() {
    }

    private static Item register(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of("solcitospe", name), item);
    }
}
