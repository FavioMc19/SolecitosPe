package net.kokoricraft.solcitospe.client.utils;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import org.joml.Matrix4f;

public class Utils {
    public static void outlineGradient(DrawContext context, int x, int y, int x2, int y2, int colorStart, int colorEnd, String direction) {
        switch (direction.toLowerCase()) {
            case "vertical" -> {
                fillGradient(context, x, y, x + 1, y2, colorStart, colorEnd, "vertical");
                fillGradient(context, x2 - 1, y, x2, y2, colorStart, colorEnd, "vertical");
                context.fill(x, y, x2, y + 1, colorStart);
                context.fill(x, y2 - 1, x2, y2, colorEnd);
            }
        }
    }

    public static void fillGradient(DrawContext context, int x, int y, int x2, int y2, int colorStart, int colorEnd, String direction) {
        VertexConsumer vertexConsumer = context.getVertexConsumers().getBuffer(RenderLayer.getGui());
        Matrix4f matrix4f = context.getMatrices().peek().getPositionMatrix();

        switch (direction.toLowerCase()) {
            case "horizontal":
                vertexConsumer.vertex(matrix4f, (float) x, (float) y, 0).color(colorStart);
                vertexConsumer.vertex(matrix4f, (float) x, (float) y2, 0).color(colorStart);
                vertexConsumer.vertex(matrix4f, (float) x2, (float) y2, 0).color(colorEnd);
                vertexConsumer.vertex(matrix4f, (float) x2, (float) y, 0).color(colorEnd);
                break;

            case "corner_bottom":
                vertexConsumer.vertex(matrix4f, (float) x, (float) y, 0).color(colorStart);
                vertexConsumer.vertex(matrix4f, (float) x, (float) y2, 0).color(colorEnd);
                vertexConsumer.vertex(matrix4f, (float) x2, (float) y2, 0).color(colorEnd);
                vertexConsumer.vertex(matrix4f, (float) x2, (float) y, 0).color(colorEnd);
                break;

            case "corner_top":
                vertexConsumer.vertex(matrix4f, (float) x, (float) y, 0).color(colorEnd);
                vertexConsumer.vertex(matrix4f, (float) x, (float) y2, 0).color(colorStart);
                vertexConsumer.vertex(matrix4f, (float) x2, (float) y2, 0).color(colorEnd);
                vertexConsumer.vertex(matrix4f, (float) x2, (float) y, 0).color(colorEnd);
                break;

            case "vertical":
            default:
                vertexConsumer.vertex(matrix4f, (float) x, (float) y, 0).color(colorStart);
                vertexConsumer.vertex(matrix4f, (float) x, (float) y2, 0).color(colorEnd);
                vertexConsumer.vertex(matrix4f, (float) x2, (float) y2, 0).color(colorEnd);
                vertexConsumer.vertex(matrix4f, (float) x2, (float) y, 0).color(colorStart);
        }

        context.draw();
    }
}
