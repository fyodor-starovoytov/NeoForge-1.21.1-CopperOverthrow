
package net.star.copperoverthrow.event.gui;
/*
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderTooltipEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.item.ModItems;
import net.star.copperoverthrow.networking.packet.OpenMonocleMenuPayload;
import net.star.copperoverthrow.screen.custom.MonocleOverlayScreen;

@EventBusSubscriber(modid = CopperOverthrow.MOD_ID)
public class ScreenEvents {
    private static final int BUTTON_WIDTH = 6;
    private static final int BUTTON_HEIGHT = 6;
    public static int Y;
    public static int X;
    private static final ResourceLocation BUTTON_BASE_TEXTURE = ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "textures/gui/monocle_button_base.png");
    private static final ResourceLocation BUTTON_HOVERED_TEXTURE = ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "textures/gui/monocle_button_hovered.png");


    @SubscribeEvent
    public static void onContainerScreenRender(ScreenEvent.Render.Post event){
        if (event.getScreen() instanceof AbstractContainerScreen<?> containerScreen && !(event.getScreen() instanceof MonocleOverlayScreen)){
            Slot slot = containerScreen.getSlotUnderMouse();
            if (slot == null) return;
            if (!slot.getItem().is(ModItems.HOLOGRAM_MONOCLE)) return;

            X = containerScreen.getGuiLeft() + slot.x + 9;
            Y = containerScreen.getGuiTop() + slot.y + 1;
            boolean hovered = isMouseOver(event.getMouseX(), event.getMouseY(), X, Y, BUTTON_WIDTH, BUTTON_HEIGHT);

            GuiGraphics guiGraphics = event.getGuiGraphics();
            renderButton(guiGraphics, hovered);
            renderButtonTooltip(guiGraphics, hovered);

        }
    }

    private static void renderButton(GuiGraphics guiGraphics, boolean hovered){
        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate(0, 0, 400.0F);

        ResourceLocation BUTTON_TEXTURE = hovered ? BUTTON_HOVERED_TEXTURE : BUTTON_BASE_TEXTURE;
        guiGraphics.blit(BUTTON_TEXTURE, X, Y, 0, 0, BUTTON_WIDTH, BUTTON_HEIGHT, BUTTON_WIDTH, BUTTON_HEIGHT);

        guiGraphics.pose().popPose();
    }

    private static void renderButtonTooltip(GuiGraphics guiGraphics, boolean hovered){
        if (hovered && !CopperOverthrow.CURIOS_LOADED) {
            guiGraphics.pose().pushPose();
            guiGraphics.pose().translate(0, 0, 600.0F);
            guiGraphics.renderTooltip(Minecraft.getInstance().font, Component.translatable("gui.tooltip.monocle_button"), X, Y);
            guiGraphics.pose().popPose();
        }
    }

    private static boolean isMouseOver(double mouseX, double mouseY, int x, int y, int width, int height) {
        return mouseX >= x && mouseX < x + width
                && mouseY >= y && mouseY < y + height;
    }

    @SubscribeEvent
    public static void cancelTooltipRender(RenderTooltipEvent.Pre event) {
        if (Minecraft.getInstance().screen instanceof MonocleOverlayScreen) {
            event.setCanceled(true);
        }

        ItemStack stack = event.getItemStack();
        if (!stack.is(ModItems.HOLOGRAM_MONOCLE)) return;

        if (isMouseOver(event.getX(), event.getY(), X, Y, BUTTON_WIDTH, BUTTON_HEIGHT)) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void renderCustomScreenEvent(ScreenEvent.MouseButtonPressed.Pre event) {
        if (event.getButton() != 0) return;
        if (!(event.getScreen() instanceof AbstractContainerScreen<?> containerScreen)) return;

        if (isMouseOver(event.getMouseX(), event.getMouseY(), X, Y, BUTTON_WIDTH, BUTTON_HEIGHT)) {
            Slot slot = containerScreen.getSlotUnderMouse();
            System.out.println("SLOT UNDER MOUSE: " + slot);

            if (slot != null){
                System.out.println(slot.getItem() + " ");
                System.out.println(slot != null && slot.getItem().is(ModItems.HOLOGRAM_MONOCLE.get()));
            }

            if (slot != null && slot.getItem().is(ModItems.HOLOGRAM_MONOCLE.get())) {
                PacketDistributor.sendToServer(new OpenMonocleMenuPayload(slot.getContainerSlot()));
                event.setCanceled(true);
            }
        }
    }
}
*/