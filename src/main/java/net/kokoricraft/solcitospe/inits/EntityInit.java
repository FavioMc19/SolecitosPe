package net.kokoricraft.solcitospe.inits;

import net.kokoricraft.solcitospe.entity.CashRegisterBlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class EntityInit {
    public static <T extends BlockEntityType<?>> T register(String path, T blockEntityType) {
        return Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of("solcitospe", path), blockEntityType);
    }

    public static final BlockEntityType<CashRegisterBlockEntity> CASH_REGISTER = register(
            "cash_register",
            BlockEntityType.Builder.create(CashRegisterBlockEntity::new, BlockInit.CASH_REGISTER).build()
    );

    public static void initialize() {
    }
}
