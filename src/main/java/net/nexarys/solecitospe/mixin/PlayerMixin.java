package net.nexarys.solecitospe.mixin;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.nexarys.solecitospe.interfaces.ICoinHolder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public abstract class PlayerMixin extends LivingEntity implements ICoinHolder {
    private static final EntityDataAccessor<Integer> COIN_0 =
            SynchedEntityData.defineId(Player.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> COIN_1 =
            SynchedEntityData.defineId(Player.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> COIN_2 =
            SynchedEntityData.defineId(Player.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> COIN_3 =
            SynchedEntityData.defineId(Player.class, EntityDataSerializers.INT);

    protected PlayerMixin(EntityType<? extends LivingEntity> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void initDataTracker(CallbackInfo ci) {
        this.entityData.define(COIN_0, 0);
        this.entityData.define(COIN_1, 0);
        this.entityData.define(COIN_2, 0);
        this.entityData.define(COIN_3, 0);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("HEAD"))
    private void saveCoins(CompoundTag nbt, CallbackInfo ci) {
        CompoundTag coinTag = new CompoundTag();
        for (int i = 0; i < 4; i++) {
            coinTag.putInt("coin_" + i, getCoin(i));
        }
        nbt.put("Coins", coinTag);
    }

    @Inject(method = "readAdditionalSaveData", at = @At("HEAD"))
    private void loadCoins(CompoundTag nbt, CallbackInfo ci) {
        if (nbt.contains("Coins")) {
            CompoundTag coinTag = nbt.getCompound("Coins");
            for (int i = 0; i < 4; i++) {
                setCoin(i, coinTag.getInt("coin_" + i));
            }
        }
    }

    @Override
    public int getCoin(int index) {
        return switch (index) {
            case 0 -> this.entityData.get(COIN_0);
            case 1 -> this.entityData.get(COIN_1);
            case 2 -> this.entityData.get(COIN_2);
            case 3 -> this.entityData.get(COIN_3);
            default -> 0;
        };
    }

    @Override
    public void setCoin(int index, int amount) {
        switch (index) {
            case 0 -> this.entityData.set(COIN_0, amount);
            case 1 -> this.entityData.set(COIN_1, amount);
            case 2 -> this.entityData.set(COIN_2, amount);
            case 3 -> this.entityData.set(COIN_3, amount);
        }
    }

    @Override
    public void addCoin(int index, int amount) {
        setCoin(index, getCoin(index) + amount);
    }
}
