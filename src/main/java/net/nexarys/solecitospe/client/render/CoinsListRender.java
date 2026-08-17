package net.nexarys.solecitospe.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.nexarys.solecitospe.Solecitospe;
import net.nexarys.solecitospe.client.util.RenderUtils;
import net.nexarys.solecitospe.interfaces.ICoinHolder;

public class CoinsListRender {

    public static void render(GuiGraphics graphics, int mouseX, int mouseY) {
        if (Minecraft.getInstance().player == null) return;
        ICoinHolder coins = (ICoinHolder) Minecraft.getInstance().player;
        Font font = Minecraft.getInstance().font;

        int x = mouseX + 8;
        int y = mouseY - 8;

        int panelBg = 0xF22B2B2B;
        int panelBorder = 0xFF9E9E9E;
        int rowBg = 0xFF202020;
        int rowBorder = 0xFF5A5A5A;
        int numberColor = 0xFFFFFFFF;

        int coinSize = 12;
        int rowHeight = 15;
        int rowSpacing = 2;
        int cardPadding = 3;

        int maxTextWidth = 0;
        for (int i = 0; i < 4; i++) {
            int amount = coins.getCoin(i);
            String text = RenderUtils.formatCoinAmount(amount);
            maxTextWidth = Math.max(maxTextWidth, font.width(text));
        }

        int rowWidth = Math.max(46, coinSize + 6 + maxTextWidth + 6);
        int cardWidth = rowWidth + cardPadding * 2;
        int cardHeight = cardPadding * 2 + (rowHeight * 4) + (rowSpacing * 3);

        graphics.fill(x, y, x + cardWidth, y + cardHeight, panelBg);
        RenderUtils.drawBorder(graphics, x, y, cardWidth, cardHeight, panelBorder);

        for (int i = 0; i < 4; i++) {
            int rx = x + cardPadding;
            int ry = y + cardPadding + i * (rowHeight + rowSpacing) + 1;

            graphics.fill(rx, ry, rx + rowWidth, ry + rowHeight, rowBg);
            RenderUtils.drawBorder(graphics, rx, ry, rowWidth, rowHeight, rowBorder);

            ResourceLocation identifier = new ResourceLocation(Solecitospe.MODID, "textures/gui/coin_" + i + ".png");
            int iconX = rx + 2;
            int iconY = ry + (rowHeight - coinSize) / 2;
            graphics.blit(identifier, iconX, iconY, 0, 0, coinSize, coinSize, coinSize, coinSize);

            int amount = coins.getCoin(i);
            String num = RenderUtils.formatCoinAmount(amount);
            int textX = iconX + coinSize + 4;
            int textY = ry + (rowHeight - 8) / 2;
            graphics.drawString(font, num, textX, textY, numberColor, false);
        }
    }
}
