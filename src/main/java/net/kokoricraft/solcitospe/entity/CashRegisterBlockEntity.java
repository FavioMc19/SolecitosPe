package net.kokoricraft.solcitospe.entity;

import net.kokoricraft.solcitospe.inits.EntityInit;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;

public class CashRegisterBlockEntity extends BlockEntity {
    public CashRegisterBlockEntity(BlockPos pos, BlockState state) {
        super(EntityInit.CASH_REGISTER, pos, state);
    }
}
