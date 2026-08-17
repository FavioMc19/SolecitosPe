package net.nexarys.solecitospe.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.nexarys.solecitospe.init.ModBlockEntities;

public class CashRegisterBlockEntity extends BlockEntity {
    public CashRegisterBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.CASH_REGISTER.get(), pos, state);
    }
}
