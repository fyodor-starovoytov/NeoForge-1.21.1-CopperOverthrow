package net.star.copperoverthrow.screen.custom;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.event.client.hologram.InitializeHologramMimic;
import net.star.copperoverthrow.item.ModItems;

public class MonocleOverlayScreen extends AbstractContainerScreen<MonocleMenu> {
    private static final ResourceLocation GUI_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "textures/gui/monocle_gui.png");

    public MonocleOverlayScreen(MonocleMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 132;
    }

    @Override
    protected void init() {
        super.init();

        this.inventoryLabelY = 10000;
        this.titleLabelY = 10000;
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        guiGraphics.blit(GUI_TEXTURE, x, y, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    public void onClose() {
        super.onClose();
        if (this.minecraft != null && this.minecraft.player != null) {


            boolean hasMonocle = this.minecraft.player.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.HOLOGRAM_MONOCLE.get());
            if (hasMonocle) {
                this.minecraft.levelRenderer.allChanged();
            }
            this.minecraft.setScreen(new InventoryScreen(this.minecraft.player));
        }

    }
}

