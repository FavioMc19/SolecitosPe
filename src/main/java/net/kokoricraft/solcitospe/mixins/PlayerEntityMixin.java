package net.kokoricraft.solcitospe.mixins;

import net.kokoricraft.solcitospe.interfaces.ICoinHolder;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin extends LivingEntity implements ICoinHolder{
    private static final TrackedData<Integer> COIN_0 =
            DataTracker.registerData(PlayerEntity.class, TrackedDataHandlerRegistry.INTEGER);
    private static final TrackedData<Integer> COIN_1 =
            DataTracker.registerData(PlayerEntity.class, TrackedDataHandlerRegistry.INTEGER);
    private static final TrackedData<Integer> COIN_2 =
            DataTracker.registerData(PlayerEntity.class, TrackedDataHandlerRegistry.INTEGER);
    private static final TrackedData<Integer> COIN_3 =
            DataTracker.registerData(PlayerEntity.class, TrackedDataHandlerRegistry.INTEGER);

    protected PlayerEntityMixin(EntityType<? extends LivingEntity> entityType, World world) {
        super(entityType, world);
    }

    @Inject(method = "initDataTracker", at = @At("HEAD"))
    private void initDataTracker(DataTracker.Builder builder, CallbackInfo ci) {
        builder.add(COIN_0, 0);
        builder.add(COIN_1, 0);
        builder.add(COIN_2, 0);
        builder.add(COIN_3, 0);
    }

    @Inject(method = "writeCustomDataToNbt", at = @At("HEAD"))
    private void saveCoins(NbtCompound nbt, CallbackInfo ci) {
        NbtCompound coinTag = new NbtCompound();
        for (int i = 0; i < 4; i++) {
            coinTag.putInt("coin_" + i, getCoin(i));
        }
        nbt.put("Coins", coinTag);
    }

    @Inject(method = "readCustomDataFromNbt", at = @At("HEAD"))
    private void loadCoins(NbtCompound nbt, CallbackInfo ci) {
        if (nbt.contains("Coins")) {
            NbtCompound coinTag = nbt.getCompound("Coins");
            for (int i = 0; i < 4; i++) {
                setCoin(i, coinTag.getInt("coin_" + i));
            }
        }
    }

    @Override
    public int getCoin(int index) {
        return switch (index) {
            case 0 -> getDataTracker().get(COIN_0);
            case 1 -> getDataTracker().get(COIN_1);
            case 2 -> getDataTracker().get(COIN_2);
            case 3 -> getDataTracker().get(COIN_3);
            default -> 0;
        };
    }

    @Override
    public void setCoin(int index, int amount) {
        switch (index) {
            case 0 -> this.getDataTracker().set(COIN_0, amount);
            case 1 -> this.getDataTracker().set(COIN_1, amount);
            case 2 -> this.getDataTracker().set(COIN_2, amount);
            case 3 -> this.getDataTracker().set(COIN_3, amount);
        }
    }

    @Override
    public void addCoin(int index, int amount) {
        setCoin(index, getCoin(index) + amount);
    }
}
