package net.kokoricraft.solcitospe.client.screens;

import net.kokoricraft.solcitospe.client.utils.Utils;
import net.kokoricraft.solcitospe.network.CoinPayload;
import net.kokoricraft.solcitospe.screens.CashRegisterScreenHandler;
import net.kokoricraft.solcitospe.interfaces.ICoinHolder;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.network.packet.c2s.common.CustomPayloadC2SPacket;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class CashRegisterScreen extends HandledScreen<CashRegisterScreenHandler> {

    public CashRegisterScreen(CashRegisterScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
        this.backgroundWidth = 176;
        this.backgroundHeight = 166;
    }

    @Override
    protected void init() {
        super.init();

    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        int panelBg = 0xFF2B2B2B;
        int panelBorder = 0xFF9E9E9E;
        int slotBg = 0xFF3B3B3B;
        int slotBorder = 0xFF8A8A8A;
        int screenBg = 0xFF202020;
        int arrowUpColor = 0xFFA0FFA0;
        int arrowDownColor = 0xFFFFA0A0;
        int numberColor = 0xFFFFFFFF;

        int topX = this.x - 10;
        int topY = this.y - 6;
        int topWidth = this.backgroundWidth + 20;
        int topHeight = 74;
        context.fill(topX, topY, topX + topWidth, topY + topHeight, panelBg);
        context.drawBorder(topX, topY, topWidth, topHeight, panelBorder);

        int invX = this.x + 8 - 1;
        int invY = this.y + 84 - 1;
        int invBgLeft = invX - 1;
        int invBgTop = invY - 1;
        int invBgWidth = 9 * 18 + 2;
        int invBgHeight = (3 * 18) + 4 + 18 + 2;
        context.fill(invBgLeft, invBgTop, invBgLeft + invBgWidth, invBgTop + invBgHeight, panelBg);
        context.drawBorder(invBgLeft, invBgTop, invBgWidth, invBgHeight, panelBorder);

        int slotSize = 18;
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                int sx = invX + col * slotSize;
                int sy = invY + row * slotSize;
                context.fill(sx, sy, sx + 18, sy + 18, slotBg);
                context.drawBorder(sx, sy, 18, 18, slotBorder);
            }
        }

        int hotbarY = invY + (58);
        for (int i = 0; i < 9; i++) {
            int sx = invX + i * slotSize;
            int sy = hotbarY;
            context.fill(sx, sy, sx + 18, sy + 18, slotBg);
            context.drawBorder(sx, sy, 18, 18, slotBorder);
        }

        int optionCount = 4;
        int optionWidth = 52;
        int optionHeight = 62;
        int spacing = 4;
        int totalOptionsWidth = optionCount * optionWidth + (optionCount - 1) * spacing;
        int startOx = topX + (topWidth - totalOptionsWidth) / 2;
        int startOy = topY + (topHeight - optionHeight) / 2;

        ICoinHolder coins = null;
        if (MinecraftClient.getInstance().player != null) {
            coins = (ICoinHolder) MinecraftClient.getInstance().player;
        }

        for (int i = 0; i < optionCount; i++) {
            int ox = startOx + i * (optionWidth + spacing);
            int oy = startOy;

            context.fill(ox, oy, ox + optionWidth, oy + optionHeight, panelBg);
            context.drawBorder(ox, oy, optionWidth, optionHeight, panelBorder);

            int screenW = 40;
            int screenH = 16;
            int screenX = ox + (optionWidth - screenW) / 2;
            int screenY = oy + (optionHeight - screenH) / 2;
            context.fill(screenX, screenY, screenX + screenW, screenY + screenH, screenBg);
            context.drawBorder(screenX, screenY, screenW, screenH, slotBorder);

            String num = "0";
            if (coins != null) {
                int amount = coins.getCoin(i);
                if (amount > 999) {
                    num = "+999";
                } else {
                    num = Integer.toString(coins.getCoin(i));
                }
            }

            int textWidth = this.textRenderer.getWidth(num);
            int textHeight = 8;
            int textX = screenX + (screenW - textWidth - 12) / 2 + 12;
            int textY = screenY + (screenH - textHeight) / 2;

            Identifier coinTexture = Identifier.of("solcitospe", "textures/gui/coin_%s.png".formatted(i));
            int iconX = textX - 12;
            int iconY = textY - 2;
            context.drawTexture(coinTexture, iconX, iconY, 0, 0, 12, 12, 12, 12);

            context.drawText(this.textRenderer, num, textX, textY, numberColor, false);

            String up = "↑";
            int upX = ox + (optionWidth - this.textRenderer.getWidth(up)) / 2;
            int upY = oy + 4;

            boolean hoverUp = mouseX >= ox && mouseX <= ox + optionWidth &&
                    mouseY >= oy && mouseY <= oy + (optionHeight / 3);

            if (hoverUp) {
                Utils.fillGradient(context, ox + 2, oy + 2, ox + optionWidth - 2,oy + (optionHeight / 3) - 2, 0xA6cbffc7, 0x00ffffff, "vertical");
                Utils.outlineGradient(context, ox, oy, ox + optionWidth, oy + (optionHeight / 2), 0xff2afe31, 0x00ffffff, "vertical");
            }

            context.drawText(this.textRenderer, up, upX, upY, arrowUpColor, false);

            String down = "↓";
            int downX = ox + (optionWidth - this.textRenderer.getWidth(down)) / 2;
            int downY = oy + optionHeight - 12;

            boolean hoverDown = mouseX >= ox && mouseX <= ox + optionWidth &&
                    mouseY >= oy + optionHeight - (optionHeight / 3) && mouseY <= oy + optionHeight;

            if (hoverDown) {
                Utils.fillGradient(context, ox + 2, (oy + optionHeight) - (optionHeight / 3), ox + optionWidth - 2,oy + optionHeight - 2, 0x00ffffff, 0xA6ffc7c7, "vertical");
                Utils.outlineGradient(context, ox, oy + (optionHeight / 3), ox + optionWidth, oy + optionHeight, 0x00ffffff, 0xfffe2a2a, "vertical");
            }

            context.drawText(this.textRenderer, down, downX, downY, arrowDownColor, false);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int optionCount = 4;
        int optionWidth = 52;
        int optionHeight = 62;
        int spacing = 4;

        int topX = this.x - 10;
        int topY = this.y - 6;
        int topWidth = this.backgroundWidth + 20;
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
        MinecraftClient.getInstance().getNetworkHandler().sendPacket(new CustomPayloadC2SPacket(new CoinPayload(optionId, !up, type)));
        MinecraftClient.getInstance().player.playSound(
                SoundEvents.UI_BUTTON_CLICK.value(),
                0.2f, 3.0f
        );
    }

    @Override
    protected void drawForeground(DrawContext context, int mouseX, int mouseY) {
        int titleX = (this.backgroundWidth - this.textRenderer.getWidth(this.title)) / 2;
        context.drawText(this.textRenderer, this.title, titleX, -16, 0xFFFFFF, false);

        context.drawText(this.textRenderer, this.playerInventoryTitle, 8, this.backgroundHeight - 96 + 2, 0xFFFFFF, false);
    }
}
