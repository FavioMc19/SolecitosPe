package net.kokoricraft.solcitospe.interfaces;

public interface ICoinHolder {
    int getCoin(int index);
    void setCoin(int index, int amount);
    void addCoin(int index, int amount);
}