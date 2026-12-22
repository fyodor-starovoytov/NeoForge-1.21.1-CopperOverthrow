package net.star.copperoverthrow;

import net.neoforged.neoforge.common.ModConfigSpec;

public class CommonConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.IntValue HANDSAW_USE_TIME = BUILDER
            .comment("The Handsaw use duration in ticks")
            .translation("copperoverthrow.config.handsaw_use")
            .defineInRange("HandSawUse", 80, 1, 999);

    public static final ModConfigSpec.IntValue HANDSAW_MAX_DESTROYED_BLOCKS = BUILDER
            .comment("Maximum of possible blocks broken at a time, having larger action may affect the frame rate")
            .translation("copperoverthrow.config.handsaw_max")
            .defineInRange("HandSawMax", 128, 1, 999);
    public static final ModConfigSpec.IntValue MEASURE_MAX_DISTANCE = BUILDER
            .comment("Maximum distance a measure creates hologram blocks")
            .translation("copperoverthrow.config.measure_max_distance")
            .defineInRange("MeasureMaxDistance", 100, 1, 999);

    public static final ModConfigSpec.DoubleValue CRASH_HELMET_HEAD_IMPACT_RESISTANCE = BUILDER
            .comment("Crash Helmets' Head Impact Resistance Percentage")
            .translation("copperoverthrow.config.crash_helmet_head_impact_resistance")
            .defineInRange("CrashHelmetHeadImpactResistance", 1.0, 0.0, 1.0);

    public static final ModConfigSpec.DoubleValue EXOSKELETON_BLOCK_BREAK_SPEED = BUILDER
            .comment("Copper Exoskeleton's Added Block Break Speed")
            .translation("copperoverthrow.config.exoskeleton_breaking_speed")
            .defineInRange("ExoskeletonBreakingSpeed", 0.3, 0.0, 1.0);

    public static final ModConfigSpec.IntValue EXOSKELETON_REACH = BUILDER
            .comment("Copper Exoskeleton's added block reach amount")
            .translation("copperoverthrow.config.exoskeleton_reach")
            .defineInRange("ExoskeletonReach", 3, 0, 10);

    public static final ModConfigSpec.DoubleValue STEPPER_BOOTS_STEP_HEIGHT = BUILDER
            .comment("Stepper Boots' added Step Height amount. 0.6 is vanilla Step Height (0.6 + x)")
            .translation("copperoverthrow.config.stepper_boots_step_height")
            .defineInRange("StepperBootsStepHeight", 0.5, 0.0, 3.0);

    public static final ModConfigSpec.DoubleValue STEPPER_BOOTS_SAFE_FALL_DISTANCE = BUILDER
            .comment("Stepper Boots' added Safe Distance amount. 3.0 is vanilla Safe Fall (3.0 + x)")
            .translation("copperoverthrow.config.stepper_boots_safe_fall_distance")
            .defineInRange("stepperBootsSafeFallDistance", 3.0, 0.0, 999.0);

    public static final ModConfigSpec.DoubleValue STEPPER_LEGGINGS_SPEED_BOOST = BUILDER
            .comment("Stepper Leggings' added Movement Speed (0.020 equals 20%)")
            .translation("copperoverthrow.config.stepper_leggings_speed")
            .defineInRange("stepperLeggingsSpeedBoost", 0.020, 0.000, 1.000);

    public static final ModConfigSpec.DoubleValue STEPPER_LEGGINGS_WATER_MOBILITY = BUILDER
            .comment("Stepper Leggings' added Water Mobility Efficiency (0.5 equals 50% of water resistance penalty mitigated")
            .translation("copperoverthrow.config.stepper_leggings_water")
            .defineInRange("stepperLeggingsWaterMobility", 0.5, 0.0, 1.0);

    public static final ModConfigSpec.BooleanValue GOGGLES_BLINDING = BUILDER
            .comment("Whether Glowing Goggles should blind the wearer in the light. Default: TRUE")
            .translation("copperoverthrow.config.blinding")
            .define("gogglesBlinding", true);

    public static final ModConfigSpec.BooleanValue CTRL_Z_SHOULD_CANCEL_PLACED_BLOCKS = BUILDER
            .comment("Whether Ctrl Z Arrow should cancel placed blocks by hand. Default: TRUE")
            .translation("copperoverthrow.config.ctrl_z_placed_blocks")
            .define("ctrlZShouldCancelPlacedBlocks", true);

    public static final ModConfigSpec.BooleanValue CTRL_Z_SHOULD_CANCEL_PLACED_BLOCKS_BY_HOLOGRAM_TOOLS = BUILDER
            .comment("Whether Ctrl Z Arrow should cancel placed blocks by hologram tools. Default: TRUE")
            .translation("copperoverthrow.config.ctrl_z_placed_blocks_by_hologram_tools")
            .define("ctrlZShouldCancelPlacedBlocksByHologramTools", true);

    public static final ModConfigSpec.BooleanValue CTRL_Z_SHOULD_CANCEL_BROKEN_BLOCKS = BUILDER
            .comment("Whether Ctrl Z Arrow should cancel broken blocks by hand. Default: TRUE")
            .translation("copperoverthrow.config.ctrl_z_broken_blocks")
            .define("ctrlZShouldCancelBrokenBlocks", true);

    public static final ModConfigSpec SPEC = BUILDER.build();
}
