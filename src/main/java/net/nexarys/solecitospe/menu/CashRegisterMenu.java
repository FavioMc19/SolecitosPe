package net.nexarys.solecitospe.menu;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.nexarys.solecitospe.init.ModItems;
import net.nexarys.solecitospe.init.ModMenuTypes;
import net.nexarys.solecitospe.interfaces.ICoinHolder;

public class CashRegisterMenu extends AbstractContainerMenu {

    public CashRegisterMenu(int syncId, Inventory playerInventory) {
        super(ModMenuTypes.CASH_REGISTER.get(), syncId);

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
    public ItemStack quickMoveStack(Player player, int slot) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }

    public static void handleCoins(Player player, int coin, boolean withdraw, int type) {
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

                if (player.getInventory().add(stack.copy())) {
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

                    if (player.getInventory().add(stack.copy())) {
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

            for (int i = 0; i < player.getInventory().getContainerSize() && remaining > 0; i++) {
                ItemStack stack = player.getInventory().getItem(i);
                if (stack.is(getCoinItem(coin))) {
                    int take = Math.min(stack.getCount(), remaining);
                    stack.shrink(take);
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
                for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
                    ItemStack stack = player.getInventory().getItem(i);
                    if (stack.is(getCoinItem(coin - 1))) invCount += stack.getCount();
                }
                while (invCount >= 64 && remaining > 0) {
                    int toRemove = 64;
                    for (int i = 0; i < player.getInventory().getContainerSize() && toRemove > 0; i++) {
                        ItemStack stack = player.getInventory().getItem(i);
                        if (stack.is(getCoinItem(coin - 1))) {
                            int remove = Math.min(stack.getCount(), toRemove);
                            stack.shrink(remove);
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
            case 0 -> ModItems.COIN_0.get();
            case 1 -> ModItems.COIN_1.get();
            case 2 -> ModItems.COIN_2.get();
            case 3 -> ModItems.COIN_3.get();
            default -> throw new IllegalArgumentException("Invalid coin index: " + index);
        };
    }
}
