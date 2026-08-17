package net.nexarys.solecitospe.mixin;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.InventoryMenu;
import net.nexarys.solecitospe.Solecitospe;
import net.nexarys.solecitospe.client.render.CoinsListRender;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InventoryScreen.class)
public abstract class InventoryScreenMixin extends EffectRenderingInventoryScreen<InventoryMenu> {

    public InventoryScreenMixin(InventoryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }

    @Inject(method = "renderLabels", at = @At("HEAD"))
    private void drawCoinIcon(GuiGraphics graphics, int mouseX, int mouseY, CallbackInfo ci) {
        ResourceLocation identifier = new ResourceLocation(Solecitospe.MODID, "textures/gui/bag.png");

        int iconSize = 16;
        int x = this.imageWidth - iconSize - 4;
        int y = 4;

        graphics.blit(identifier, x, y, 0, 0, iconSize, iconSize, iconSize, iconSize);

        int mouseRelX = mouseX - this.leftPos;
        int mouseRelY = mouseY - this.topPos;

        if (mouseRelX >= x && mouseRelX <= x + iconSize && mouseRelY >= y && mouseRelY <= y + iconSize) {
            CoinsListRender.render(graphics, mouseRelX, mouseRelY);
        }
    }
}
