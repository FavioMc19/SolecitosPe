package net.kokoricraft.solcitospe.screens;

import net.kokoricraft.solcitospe.inits.GuiInit;
import net.kokoricraft.solcitospe.inits.ItemInit;
import net.kokoricraft.solcitospe.interfaces.ICoinHolder;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;

public class CashRegisterScreenHandler extends ScreenHandler {

    public CashRegisterScreenHandler(int syncId, PlayerInventory playerInventory) {
        super(GuiInit.CASH_REGISTER, syncId);

        int startX = 8;
        int startY = 84;
        int slotSize = 18;

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(playerInventory, col + row * 9 + 9,
                        startX + col * slotSize, startY + row * slotSize));
            }
        }

        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(playerInventory, col,
                    startX + col * slotSize, startY + 40 + slotSize));
        }
    }

    @Override
    public ItemStack quickMove(PlayerEntity player, int slot) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean canUse(PlayerEntity player) {
        return true;
    }

    public static void handleCoins(PlayerEntity player, int coin, boolean withdraw, int type) {
        ICoinHolder coinHolder = (ICoinHolder) player;

        int amount = switch (type) {
            case 1 -> 1;
            case 2 -> 8;
            case 3, 4 -> 64;
            default -> 1;
        };

        if (withdraw) {
            int needed = amount;

            int available = coinHolder.getCoin(coin);
            if (available > 0) {
                int take = Math.min(available, needed);
                ItemStack stack = new ItemStack(getCoinItem(coin), take);

                if (player.getInventory().insertStack(stack.copy())) {
                    coinHolder.addCoin(coin, -take);
                    needed -= take;
                } else {
                    return;
                }
            }

            for (int higher = coin + 1; higher < 4 && needed > 0; higher++) {
                int higherCoins = coinHolder.getCoin(higher);
                while (higherCoins > 0 && needed > 0) {
                    coinHolder.addCoin(higher, -1);
                    coinHolder.addCoin(higher - 1, 64);
                    higherCoins--;

                    int availableNow = coinHolder.getCoin(coin);
                    int take = Math.min(availableNow, needed);
                    ItemStack stack = new ItemStack(getCoinItem(coin), take);

                    if (player.getInventory().insertStack(stack.copy())) {
                        coinHolder.addCoin(coin, -take);
                        needed -= take;
                    } else {
                        coinHolder.addCoin(higher, 1);
                        coinHolder.addCoin(higher - 1, -64);
                        return;
                    }
                }
            }
        } else {
            int remaining = amount;

            for (int i = 0; i < player.getInventory().size() && remaining > 0; i++) {
                ItemStack stack = player.getInventory().getStack(i);
                if (stack.isOf(getCoinItem(coin))) {
                    int take = Math.min(stack.getCount(), remaining);
                    stack.decrement(take);
                    coinHolder.addCoin(coin, take);
                    remaining -= take;
                }
            }

            if (remaining > 0 && coin > 0) {
                int prevAmount = coinHolder.getCoin(coin - 1);
                while (prevAmount >= 64 && remaining > 0) {
                    coinHolder.addCoin(coin - 1, -64);
                    coinHolder.addCoin(coin, 1);
                    remaining -= 1;
                    prevAmount -= 64;
                }
            }

            if (remaining > 0 && coin > 0) {
                int invCount = 0;
                for (int i = 0; i < player.getInventory().size(); i++) {
                    ItemStack stack = player.getInventory().getStack(i);
                    if (stack.isOf(getCoinItem(coin - 1))) invCount += stack.getCount();
                }
                while (invCount >= 64 && remaining > 0) {
                    int toRemove = 64;
                    for (int i = 0; i < player.getInventory().size() && toRemove > 0; i++) {
                        ItemStack stack = player.getInventory().getStack(i);
                        if (stack.isOf(getCoinItem(coin - 1))) {
                            int remove = Math.min(stack.getCount(), toRemove);
                            stack.decrement(remove);
                            toRemove -= remove;
                        }
                    }
                    coinHolder.addCoin(coin, 1);
                    remaining -= 1;
                    invCount -= 64;
                }
            }

            for (int higher = coin + 1; higher < 4 && remaining > 0; higher++) {
                while (coinHolder.getCoin(higher) > 0 && remaining > 0) {
                    coinHolder.addCoin(higher, -1);
                    coinHolder.addCoin(higher - 1, 64);

                    int prevAmount = coinHolder.getCoin(coin - 1);
                    if (coin > 0 && prevAmount >= 64 && remaining > 0) {
                        coinHolder.addCoin(coin - 1, -64);
                        coinHolder.addCoin(coin, 1);
                        remaining -= 1;
                    }
                }
            }
        }
    }


    private static Item getCoinItem(int index) {
        return switch (index) {
            case 0 -> ItemInit.COIN_0;
            case 1 -> ItemInit.COIN_1;
            case 2 -> ItemInit.COIN_2;
            case 3 -> ItemInit.COIN_3;
            default -> throw new IllegalArgumentException("Invalid coin index: " + index);
        };
    }
}
