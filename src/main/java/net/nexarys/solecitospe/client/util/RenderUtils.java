package net.nexarys.solecitospe.client.util;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import org.joml.Matrix4f;

public class RenderUtils {

    public static void outlineGradient(GuiGraphics graphics, int x, int y, int x2, int y2, int colorStart, int colorEnd, String direction) {
        if ("vertical".equalsIgnoreCase(direction)) {
            fillGradient(graphics, x, y, x + 1, y2, colorStart, colorEnd, "vertical");
            fillGradient(graphics, x2 - 1, y, x2, y2, colorStart, colorEnd, "vertical");
            graphics.fill(x, y, x2, y + 1, colorStart);
            graphics.fill(x, y2 - 1, x2, y2, colorEnd);
        }
    }

    public static void fillGradient(GuiGraphics graphics, int x, int y, int x2, int y2, int colorStart, int colorEnd, String direction) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        Tesselator tesselator = Tesselator.getInstance();
        BufferBuilder buffer = tesselator.getBuilder();
        Matrix4f matrix4f = graphics.pose().last().pose();

        float a1 = (float) (colorStart >> 24 & 255) / 255.0F;
        float r1 = (float) (colorStart >> 16 & 255) / 255.0F;
        float g1 = (float) (colorStart >> 8 & 255) / 255.0F;
        float b1 = (float) (colorStart & 255) / 255.0F;

        float a2 = (float) (colorEnd >> 24 & 255) / 255.0F;
        float r2 = (float) (colorEnd >> 16 & 255) / 255.0F;
        float g2 = (float) (colorEnd >> 8 & 255) / 255.0F;
        float b2 = (float) (colorEnd & 255) / 255.0F;

        buffer.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);

        switch (direction.toLowerCase()) {
            case "horizontal" -> {
                buffer.vertex(matrix4f, (float) x, (float) y, 0).color(r1, g1, b1, a1).endVertex();
                buffer.vertex(matrix4f, (float) x, (float) y2, 0).color(r1, g1, b1, a1).endVertex();
                buffer.vertex(matrix4f, (float) x2, (float) y2, 0).color(r2, g2, b2, a2).endVertex();
                buffer.vertex(matrix4f, (float) x2, (float) y, 0).color(r2, g2, b2, a2).endVertex();
            }
            case "corner_bottom" -> {
                buffer.vertex(matrix4f, (float) x, (float) y, 0).color(r1, g1, b1, a1).endVertex();
                buffer.vertex(matrix4f, (float) x, (float) y2, 0).color(r2, g2, b2, a2).endVertex();
                buffer.vertex(matrix4f, (float) x2, (float) y2, 0).color(r2, g2, b2, a2).endVertex();
                buffer.vertex(matrix4f, (float) x2, (float) y, 0).color(r2, g2, b2, a2).endVertex();
            }
            case "corner_top" -> {
                buffer.vertex(matrix4f, (float) x, (float) y, 0).color(r2, g2, b2, a2).endVertex();
                buffer.vertex(matrix4f, (float) x, (float) y2, 0).color(r1, g1, b1, a1).endVertex();
                buffer.vertex(matrix4f, (float) x2, (float) y2, 0).color(r2, g2, b2, a2).endVertex();
                buffer.vertex(matrix4f, (float) x2, (float) y, 0).color(r2, g2, b2, a2).endVertex();
            }
            default -> {
                buffer.vertex(matrix4f, (float) x, (float) y, 0).color(r1, g1, b1, a1).endVertex();
                buffer.vertex(matrix4f, (float) x, (float) y2, 0).color(r2, g2, b2, a2).endVertex();
                buffer.vertex(matrix4f, (float) x2, (float) y2, 0).color(r2, g2, b2, a2).endVertex();
                buffer.vertex(matrix4f, (float) x2, (float) y, 0).color(r1, g1, b1, a1).endVertex();
            }
        }

        tesselator.end();
        RenderSystem.disableBlend();
    }

    public static void drawBorder(GuiGraphics graphics, int x, int y, int width, int height, int color) {
        graphics.fill(x, y, x + width, y + 1, color);
        graphics.fill(x, y + height - 1, x + width, y + height, color);
        graphics.fill(x, y + 1, x + 1, y + height - 1, color);
        graphics.fill(x + width - 1, y + 1, x + width, y + height - 1, color);
    }

    public static String formatCoinAmount(long amount) {
        if (amount < 0) return "0";
        if (amount < 10000) {
            return String.format(java.util.Locale.GERMANY, "%,d", amount);
        }

        if (amount < 1_000_000L) {
            return formatWithSuffix(amount, 1_000L, "k");
        } else if (amount < 1_000_000_000L) {
            return formatWithSuffix(amount, 1_000_000L, "m");
        } else if (amount < 1_000_000_000_000L) {
            return formatWithSuffix(amount, 1_000_000_000L, "b");
        } else {
            return formatWithSuffix(amount, 1_000_000_000_000L, "t");
        }
    }

    private static String formatWithSuffix(long amount, long unitValue, String suffix) {
        double value = (double) amount / unitValue;
        if (value < 100.0) {
            String formatted = String.format(java.util.Locale.US, "%.1f", value);
            if (formatted.endsWith(".0")) {
                formatted = formatted.substring(0, formatted.length() - 2);
            }
            return formatted + suffix;
        } else {
            return (long) value + suffix;
        }
    }
}
