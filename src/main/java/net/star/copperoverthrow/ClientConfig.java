package net.star.copperoverthrow;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

@EventBusSubscriber(modid = CopperOverthrow.MOD_ID, value = Dist.CLIENT)
public class ClientConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue GOGGLES_GREEN_OVERLAY = BUILDER
            .comment("Whether Copper Glowing Goggles will apply green overlay when equipped. Default: TRUE")
            .translation("copperoverthrow.config.goggles_green_overlay")
            .define("gogglesOverlayBoolean", true);

    public static final ModConfigSpec.BooleanValue MONOCLE_BLUE_OVERLAY = BUILDER
            .comment("Whether Hologram Monocle will apply blue overlay when equipped. Default: FALSE")
            .translation("copperoverthrow.config.monocle_blue_overlay")
            .define("monocleOverlayBoolean", false);

    public static final ModConfigSpec.BooleanValue RENDER_TARGET_BLOCK = BUILDER
            .comment("Whether Hologram Tools should render their target Hologram Block. Default: TRUE")
            .translation("copperoverthrow.config.target_block_render")
            .define("renderTargetBlock", true);

    public static final ModConfigSpec.BooleanValue SHOULD_RENDER_CUSTOM_TOOLTIP = BUILDER
            .comment("Whether Copper Overthrow items will have custom tooltip. Default: TRUE")
            .translation("copperoverthrow.config.custom_tooltip")
            .define("customTooltip", true);

    public static final ModConfigSpec SPEC = BUILDER.build();

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        if (event.getConfig().getSpec() != SPEC || event instanceof ModConfigEvent.Unloading) {
        }

    }
}