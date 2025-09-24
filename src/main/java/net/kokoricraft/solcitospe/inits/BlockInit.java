package net.kokoricraft.solcitospe.inits;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.kokoricraft.solcitospe.blocks.CashRegisterBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class BlockInit {

    public static final Block CASH_REGISTER = new CashRegisterBlock(Block.Settings.create());

    public static void registerBlocks() {
        Registry.register(Registries.BLOCK, Identifier.of("solcitospe", "cash_register"), CASH_REGISTER);

        Registry.register(Registries.ITEM, Identifier.of("solcitospe", "cash_register"),
                new BlockItem(CASH_REGISTER, new Item.Settings()));

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.add(CASH_REGISTER);
        });
    }
}
