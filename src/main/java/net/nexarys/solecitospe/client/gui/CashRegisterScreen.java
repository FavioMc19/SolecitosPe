package net.nexarys.solecitospe.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Inventory;
import net.nexarys.solecitospe.Solecitospe;
import net.nexarys.solecitospe.client.util.RenderUtils;
import net.nexarys.solecitospe.interfaces.ICoinHolder;
import net.nexarys.solecitospe.menu.CashRegisterMenu;
import net.nexarys.solecitospe.network.CoinPacket;
import net.nexarys.solecitospe.network.ModMessages;

public class CashRegisterScreen extends AbstractContainerScreen<CashRegisterMenu> {

    public CashRegisterScreen(CashRegisterMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
        this.renderTooltip(graphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int panelBg = 0xFF2B2B2B;
        int panelBorder = 0xFF9E9E9E;
        int slotBg = 0xFF3B3B3B;
        int slotBorder = 0xFF8A8A8A;
        int screenBg = 0xFF202020;
        int arrowUpColor = 0xFFA0FFA0;
        int arrowDownColor = 0xFFFFA0A0;
        int numberColor = 0xFFFFFFFF;

        int topX = this.leftPos - 10;
        int topY = this.topPos - 6;
        int topWidth = this.imageWidth + 20;
        int topHeight = 74;
        graphics.fill(topX, topY, topX + topWidth, topY + topHeight, panelBg);
        RenderUtils.drawBorder(graphics, topX, topY, topWidth, topHeight, panelBorder);

        int invX = this.leftPos + 8 - 1;
        int invY = this.topPos + 84 - 1;
        int invBgLeft = invX - 1;
        int invBgTop = invY - 1;
        int invBgWidth = 9 * 18 + 2;
        int invBgHeight = (3 * 18) + 4 + 18 + 2;
        graphics.fill(invBgLeft, invBgTop, invBgLeft + invBgWidth, invBgTop + invBgHeight, panelBg);
        RenderUtils.drawBorder(graphics, invBgLeft, invBgTop, invBgWidth, invBgHeight, panelBorder);

        int slotSize = 18;
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                int sx = invX + col * slotSize;
                int sy = invY + row * slotSize;
                graphics.fill(sx, sy, sx + 18, sy + 18, slotBg);
                RenderUtils.drawBorder(graphics, sx, sy, 18, 18, slotBorder);
            }
        }

        int hotbarY = invY + 58;
        for (int i = 0; i < 9; i++) {
            int sx = invX + i * slotSize;
            int sy = hotbarY;
            graphics.fill(sx, sy, sx + 18, sy + 18, slotBg);
            RenderUtils.drawBorder(graphics, sx, sy, 18, 18, slotBorder);
        }

        int optionCount = 4;
        int optionWidth = 52;
        int optionHeight = 62;
        int spacing = 4;
        int totalOptionsWidth = optionCount * optionWidth + (optionCount - 1) * spacing;
        int startOx = topX + (topWidth - totalOptionsWidth) / 2;
        int startOy = topY + (topHeight - optionHeight) / 2;

        ICoinHolder coins = null;
        if (Minecraft.getInstance().player != null) {
            coins = (ICoinHolder) Minecraft.getInstance().player;
        }

        for (int i = 0; i < optionCount; i++) {
            int ox = startOx + i * (optionWidth + spacing);
            int oy = startOy;

            graphics.fill(ox, oy, ox + optionWidth, oy + optionHeight, panelBg);
            RenderUtils.drawBorder(graphics, ox, oy, optionWidth, optionHeight, panelBorder);

            int screenW = 44;
            int screenH = 16;
            int screenX = ox + (optionWidth - screenW) / 2;
            int screenY = oy + (optionHeight - screenH) / 2;
            graphics.fill(screenX, screenY, screenX + screenW, screenY + screenH, screenBg);
            RenderUtils.drawBorder(graphics, screenX, screenY, screenW, screenH, slotBorder);

            String num = "0";
            if (coins != null) {
                num = RenderUtils.formatCoinAmount(coins.getCoin(i));
            }

            int coinIconWidth = 10;
            int spacingBetweenIconAndText = 2;
            int textWidth = this.font.width(num);
            int totalContentWidth = coinIconWidth + spacingBetweenIconAndText + textWidth;
            int contentStartX = screenX + (screenW - totalContentWidth) / 2;

            ResourceLocation coinTexture = new ResourceLocation(Solecitospe.MODID, "textures/gui/coin_" + i + ".png");
            int iconX = contentStartX;
            int iconY = screenY + (screenH - 10) / 2;
            graphics.blit(coinTexture, iconX, iconY, 0, 0, 10, 10, 10, 10);

            int textX = iconX + coinIconWidth + spacingBetweenIconAndText;
            int textY = screenY + (screenH - 8) / 2;

            graphics.drawString(this.font, num, textX, textY, numberColor, false);

            String up = "↑";
            int upX = ox + (optionWidth - this.font.width(up)) / 2;
            int upY = oy + 4;

            boolean hoverUp = mouseX >= ox && mouseX <= ox + optionWidth &&
                    mouseY >= oy && mouseY <= oy + (optionHeight / 3);

            if (hoverUp) {
                RenderUtils.fillGradient(graphics, ox + 2, oy + 2, ox + optionWidth - 2, oy + (optionHeight / 3) - 2, 0xA6cbffc7, 0x00ffffff, "vertical");
                RenderUtils.outlineGradient(graphics, ox, oy, ox + optionWidth, oy + (optionHeight / 2), 0xff2afe31, 0x00ffffff, "vertical");
            }

            graphics.drawString(this.font, up, upX, upY, arrowUpColor, false);

            String down = "↓";
            int downX = ox + (optionWidth - this.font.width(down)) / 2;
            int downY = oy + optionHeight - 12;

            boolean hoverDown = mouseX >= ox && mouseX <= ox + optionWidth &&
                    mouseY >= oy + optionHeight - (optionHeight / 3) && mouseY <= oy + optionHeight;

            if (hoverDown) {
                RenderUtils.fillGradient(graphics, ox + 2, (oy + optionHeight) - (optionHeight / 3), ox + optionWidth - 2, oy + optionHeight - 2, 0x00ffffff, 0xA6ffc7c7, "vertical");
                RenderUtils.outlineGradient(graphics, ox, oy + (optionHeight / 3), ox + optionWidth, oy + optionHeight, 0x00ffffff, 0xfffe2a2a, "vertical");
            }

            graphics.drawString(this.font, down, downX, downY, arrowDownColor, false);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int optionCount = 4;
        int optionWidth = 52;
        int optionHeight = 62;
        int spacing = 4;

        int topX = this.leftPos - 10;
        int topY = this.topPos - 6;
        int topWidth = this.imageWidth + 20;
        int topHeight = 74;

        int totalOptionsWidth = optionCount * optionWidth + (optionCount - 1) * spacing;
        int startOx = topX + (topWidth - totalOptionsWidth) / 2;
        int startOy = topY + (topHeight - optionHeight) / 2;
        boolean shift = Screen.hasShiftDown();

        for (int i = 0; i < optionCount; i++) {
            int ox = startOx + i * (optionWidth + spacing);
            int oy = startOy;

            boolean hoverUp = mouseX >= ox && mouseX <= ox + optionWidth &&
                    mouseY >= oy && mouseY <= oy + (optionHeight / 3);

            int type = shift ? (button == 0 ? 3 : 4) : (button == 0 ? 1 : 2);

            if (hoverUp) {
                onArrowClicked(i, true, type);
                return true;
            }

            boolean hoverDown = mouseX >= ox && mouseX <= ox + optionWidth &&
                    mouseY >= oy + optionHeight - (optionHeight / 3) && mouseY <= oy + optionHeight;

            if (hoverDown) {
                onArrowClicked(i, false, type);
                return true;
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    private void onArrowClicked(int optionId, boolean up, int type) {
        ModMessages.sendToServer(new CoinPacket(optionId, !up, type));
        if (Minecraft.getInstance().player != null) {
            Minecraft.getInstance().player.playSound(
                    SoundEvents.UI_BUTTON_CLICK.get(),
                    0.2f, 3.0f
            );
        }
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        int titleX = (this.imageWidth - this.font.width(this.title)) / 2;
        graphics.drawString(this.font, this.title, titleX, -16, 0xFFFFFF, false);

        graphics.drawString(this.font, this.playerInventoryTitle, 8, this.imageHeight - 96 + 2, 0xFFFFFF, false);
    }
}
