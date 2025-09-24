package net.kokoricraft.solcitospe.client.mixins;

import net.kokoricraft.solcitospe.client.render.CoinsListRender;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.AbstractInventoryScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.screen.recipebook.RecipeBookProvider;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InventoryScreen.class)
public abstract class InventoryScreenMixin extends AbstractInventoryScreen<PlayerScreenHandler> implements RecipeBookProvider {
    public InventoryScreenMixin(PlayerScreenHandler screenHandler, PlayerInventory playerInventory, Text text) {
        super(screenHandler, playerInventory, text);
    }

    @Inject(method = "drawForeground", at = @At("HEAD"))
    private void drawCoinIcon(DrawContext context, int mouseX, int mouseY, CallbackInfo ci) {
        Identifier identifier = Identifier.of("solcitospe", "textures/gui/bag.png");

        int iconSize = 16;

        int x = this.backgroundWidth - iconSize - 4;
        int y = 4;

        context.drawTexture(identifier, x, y, 0, 0, iconSize, iconSize, iconSize, iconSize);

        int mouseRelX = mouseX - this.x;
        int mouseRelY = mouseY - this.y;

        if (mouseRelX >= x && mouseRelX <= x + iconSize && mouseRelY >= y && mouseRelY <= y + iconSize) {
            CoinsListRender.render(context, mouseRelX, mouseRelY);
        }
    }
}
