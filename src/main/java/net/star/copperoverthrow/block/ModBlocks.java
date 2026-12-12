package net.star.copperoverthrow.block;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ScaffoldingBlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.WeatheringCopper;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.block.custom.*;
import net.star.copperoverthrow.item.ModItems;
import net.star.copperoverthrow.sound.ModSounds;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, CopperOverthrow.MOD_ID);

    public static final RegistryObject<CopperScaffoldingBlock> COPPER_SCAFFOLDING = registerBlock("copper_scaffolding",
            () -> new CopperScaffoldingBlock(
                    BlockBehaviour.Properties.of()
                            .strength(3f)
                            .noCollission()
                            .noOcclusion()
                            .requiresCorrectToolForDrops()
                            .destroyTime(0.10f)

                            .mapColor(DyeColor.ORANGE)
                            .pushReaction(PushReaction.DESTROY)
                            .sound(SoundType.COPPER)
                            .dynamicShape()
                            .randomTicks(), WeatheringCopper.WeatherState.UNAFFECTED));
    public static final RegistryObject<CopperScaffoldingBlock> EXPOSED_COPPER_SCAFFOLDING = registerBlock("exposed_copper_scaffolding",
            () -> new CopperScaffoldingBlock(BlockBehaviour.Properties.of()
                    .strength(3f)
                    .noCollission()
                    .noOcclusion()
                    .requiresCorrectToolForDrops()
                    .destroyTime(0.20f)

                    .mapColor(DyeColor.ORANGE)
                    .pushReaction(PushReaction.DESTROY)
                    .sound(SoundType.COPPER)
                    .dynamicShape()
                    .randomTicks(), WeatheringCopper.WeatherState.EXPOSED));
    public static final RegistryObject<CopperScaffoldingBlock> WEATHERED_COPPER_SCAFFOLDING = registerBlock("weathered_copper_scaffolding",
            () -> new CopperScaffoldingBlock(BlockBehaviour.Properties.of()
                    .strength(3f)
                    .noCollission()
                    .noOcclusion()
                    .requiresCorrectToolForDrops()
                    .destroyTime(0.40f)

                    .mapColor(DyeColor.GREEN)
                    .pushReaction(PushReaction.DESTROY)
                    .sound(SoundType.COPPER)
                    .dynamicShape()
                    .speedFactor(0.95f)
                    .randomTicks(), WeatheringCopper.WeatherState.WEATHERED));
    public static final RegistryObject<CopperScaffoldingBlock> OXIDIZED_COPPER_SCAFFOLDING = registerBlock("oxidized_copper_scaffolding",
            () -> new CopperScaffoldingBlock(BlockBehaviour.Properties.of()
                    .strength(3f)
                    .noCollission()
                    .noOcclusion()
                    .requiresCorrectToolForDrops()
                    .destroyTime(0.60f)

                    .mapColor(DyeColor.GREEN)
                    .pushReaction(PushReaction.DESTROY)
                    .sound(SoundType.COPPER)
                    .dynamicShape()
                    .speedFactor(0.90f)
                    .randomTicks(), WeatheringCopper.WeatherState.OXIDIZED));

    public static final RegistryObject<CopperScaffoldingBlock> WAXED_COPPER_SCAFFOLDING = registerBlock("waxed_copper_scaffolding",
            () -> new CopperScaffoldingBlock(
                    BlockBehaviour.Properties.of()
                            .strength(3f)
                            .noCollission()
                            .noOcclusion()
                            .requiresCorrectToolForDrops()
                            .destroyTime(0.10f)

                            .mapColor(DyeColor.ORANGE)
                            .pushReaction(PushReaction.DESTROY)
                            .sound(SoundType.COPPER)
                            .dynamicShape()
                            .randomTicks(), WeatheringCopper.WeatherState.UNAFFECTED));
    public static final RegistryObject<CopperScaffoldingBlock> WAXED_EXPOSED_COPPER_SCAFFOLDING = registerBlock("waxed_exposed_copper_scaffolding",
            () -> new CopperScaffoldingBlock(BlockBehaviour.Properties.of()
                    .strength(3f)
                    .noCollission()
                    .noOcclusion()
                    .requiresCorrectToolForDrops()
                    .destroyTime(0.20f)

                    .mapColor(DyeColor.ORANGE)
                    .pushReaction(PushReaction.DESTROY)
                    .sound(SoundType.COPPER)
                    .dynamicShape()
                    .randomTicks(), WeatheringCopper.WeatherState.EXPOSED));
    public static final RegistryObject<CopperScaffoldingBlock> WAXED_WEATHERED_COPPER_SCAFFOLDING = registerBlock("waxed_weathered_copper_scaffolding",
            () -> new CopperScaffoldingBlock(BlockBehaviour.Properties.of()
                    .strength(3f)
                    .noCollission()
                    .noOcclusion()
                    .requiresCorrectToolForDrops()
                    .destroyTime(0.40f)

                    .mapColor(DyeColor.GREEN)
                    .pushReaction(PushReaction.DESTROY)
                    .sound(SoundType.COPPER)
                    .dynamicShape()
                    .speedFactor(0.95f)
                    .randomTicks(), WeatheringCopper.WeatherState.WEATHERED));
    public static final RegistryObject<CopperScaffoldingBlock> WAXED_OXIDIZED_COPPER_SCAFFOLDING = registerBlock("waxed_oxidized_copper_scaffolding",
            () -> new CopperScaffoldingBlock(BlockBehaviour.Properties.of()
                    .strength(3f)
                    .noCollission()
                    .noOcclusion()
                    .requiresCorrectToolForDrops()
                    .destroyTime(0.60f)

                    .mapColor(DyeColor.GREEN)
                    .pushReaction(PushReaction.DESTROY)
                    .sound(SoundType.COPPER)
                    .dynamicShape()
                    .speedFactor(0.90f)
                    .randomTicks(), WeatheringCopper.WeatherState.OXIDIZED));

    public static final RegistryObject<ConductBlock> CONDUCT_BLOCK = registerBlock("conduct_block",
            () -> new ConductBlock(BlockBehaviour.Properties.of()
                    .replaceable()
                    .noCollission()
                    .noOcclusion()
                    .noLootTable()
                    .noParticlesOnBreak()
                    .air()));

    public static final RegistryObject<HologramBlock> HOLOGRAM_BLOCK = registerBlock("hologram_block",
            () -> new HologramBlock(BlockBehaviour.Properties.of()
                    .replaceable().noCollission().noOcclusion().instabreak().noParticlesOnBreak().dynamicShape()));
    public static final RegistryObject<HologramBlock> INVERTED_HOLOGRAM_BLOCK = registerBlock("inverted_hologram_block",
            () -> new HologramBlock(BlockBehaviour.Properties.of()
                    .replaceable().noOcclusion().instabreak().noParticlesOnBreak().dynamicShape()));

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        if (name.equals("copper_scaffolding") || name.equals("exposed_copper_scaffolding") || name.equals("weathered_copper_scaffolding") || name.equals("oxidized_copper_scaffolding")
                || name.equals("waxed_copper_scaffolding") || name.equals("waxed_exposed_copper_scaffolding") || name.equals("waxed_weathered_copper_scaffolding") || name.equals("waxed_oxidized_copper_scaffolding")) {
            ModItems.ITEMS.register(name, () -> new ScaffoldingBlockItem(block.get(), new Item.Properties()));
        } else if (name.equals("hologram_block") || name.equals("inverted_hologram_block")) {
            ModItems.ITEMS.register(name, () -> new HologramScaffoldingBlockItem(block.get(), new Item.Properties()));
        } else {
            ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        }
    }


    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }

}
