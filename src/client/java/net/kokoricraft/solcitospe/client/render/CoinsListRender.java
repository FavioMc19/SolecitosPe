package net.kokoricraft.solcitospe.client.render;

import net.kokoricraft.solcitospe.interfaces.ICoinHolder;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

public class CoinsListRender {

    public static void render(DrawContext context, int mouseX, int mouseY) {
        ICoinHolder coins = (ICoinHolder) MinecraftClient.getInstance().player;
        TextRenderer textRenderer = MinecraftClient.getInstance().textRenderer;

        int x = mouseX + 8;
        int y = mouseY - 8;


        int coinSize = 12;
        int padding = 2;

//        int width = 32;
        int height = 58;

        int bestAmount = 0;
        for (int i = 0; i < 4; i++) {
            if (coins.getCoin(i) > bestAmount) {
                bestAmount = coins.getCoin(i);
            }
        }

        int width = padding + coinSize + padding + textRenderer.getWidth(""+bestAmount) + padding + padding;

        context.fill(x, y, x + width, y + height, 0xff25002e);
        context.drawBorder(x, y, width, height, 0xffff94a4);

        for (int i = 0; i < 4; i++) {
            Identifier identifier = Identifier.of("solcitospe", "textures/gui/coin_%s.png".formatted(i));
            int coinX = x + padding;
            int coinY = (y + padding) + ((coinSize + padding) * i);
            context.drawTexture(identifier, coinX, coinY, 0, 0, coinSize, coinSize, coinSize, coinSize);

            context.drawText(textRenderer, ""+coins.getCoin(i), coinX + coinSize + padding, coinY + 2, 0xffffffff, true);
        }
        List<Text> tooltip = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            tooltip.add(Text.of("Coin " + i + ": " + coins.getCoin(i)));
        }
//        context.drawTooltip(MinecraftClient.getInstance().textRenderer, tooltip, mouseX, mouseY);
    }
}
