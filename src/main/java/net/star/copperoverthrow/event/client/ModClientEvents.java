package net.star.copperoverthrow.event.client;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.event.client.draw.GogglesOverlayLayeredDrawEvent;
import net.star.copperoverthrow.event.client.draw.MonocleOverlayLayeredDrawEvent;
import net.star.copperoverthrow.item.armor.client.model.HologramMonocleModel;
import net.star.copperoverthrow.util.SpyglassArmpose;
import net.star.copperoverthrow.item.ModItems;
import net.star.copperoverthrow.item.armor.client.ArmorClientExtension;
import net.star.copperoverthrow.item.armor.client.model.CopperExoskeletonModel;
import net.star.copperoverthrow.item.armor.client.model.CrashHelmetModel;
import net.star.copperoverthrow.item.armor.client.model.GlowingGogglesModel;
import net.star.copperoverthrow.item.armor.client.provider.SimpleModelProvider;
import net.star.copperoverthrow.util.ModKeymappings;

@EventBusSubscriber(modid = CopperOverthrow.MOD_ID, value = Dist.CLIENT)
public class ModClientEvents {

    @SubscribeEvent
    public static void onRegisterClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerItem(new ArmorClientExtension(new SimpleModelProvider(CrashHelmetModel::createBodyLayer, CrashHelmetModel::new)), ModItems.CRASH_HELMET);
        event.registerItem(new ArmorClientExtension(new SimpleModelProvider(GlowingGogglesModel::createBodyLayer, GlowingGogglesModel::new)), ModItems.COPPER_GLOWING_GOGGLES);
        event.registerItem(new ArmorClientExtension(new SimpleModelProvider(CopperExoskeletonModel::createBodyLayer, CopperExoskeletonModel::new)), ModItems.COPPER_EXOSKELETON);
        event.registerItem(new ArmorClientExtension(new SimpleModelProvider(HologramMonocleModel::createBodyLayer, HologramMonocleModel::new)), ModItems.HOLOGRAM_MONOCLE);

        event.registerItem(SpyglassArmpose.INSTANCE, ModItems.COPPER_SEXTANT.get());
        event.registerItem(SpyglassArmpose.INSTANCE, ModItems.COPPER_LONG_RULER.get());
        event.registerItem(SpyglassArmpose.INSTANCE, ModItems.COPPER_COPY_HAND.get());
    }

    @SubscribeEvent
    public static void onRegisterKeyBind(RegisterKeyMappingsEvent event){
        event.register(ModKeymappings.PRESS_R.get());
        event.register(ModKeymappings.PRESS_CTRL_Z.get());
    }


    @SubscribeEvent
    public static void registerGuiLayers(RegisterGuiLayersEvent event) {
        event.registerBelow(
                VanillaGuiLayers.CAMERA_OVERLAYS,
                ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "goggles_overlay"),
                new GogglesOverlayLayeredDrawEvent()
        );

        event.registerBelow(
                VanillaGuiLayers.CAMERA_OVERLAYS,
                ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "monocle_overlay"),
                new MonocleOverlayLayeredDrawEvent()
        );
    }
}
