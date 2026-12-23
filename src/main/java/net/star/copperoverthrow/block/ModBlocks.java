package net.star.copperoverthrow.block;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ScaffoldingBlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.WeatheringCopper;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.block.custom.ConductBlock;
import net.star.copperoverthrow.block.custom.CopperScaffoldingBlock;
import net.star.copperoverthrow.block.custom.HologramBlock;
import net.star.copperoverthrow.block.custom.StepLadderBlock;
import net.star.copperoverthrow.item.ModItems;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(CopperOverthrow.MOD_ID);

    public record CopperBlockSet<T extends Block>(
            Map<WeatheringCopper.WeatherState, DeferredBlock<T>> unwaxed,
            Map<WeatheringCopper.WeatherState, DeferredBlock<T>> waxed
    ) {
        public DeferredBlock<T> get(WeatheringCopper.WeatherState state, boolean isWaxed) {
            return (isWaxed ? waxed : unwaxed).get(state);
        }

        public Block[] allBlocks() {
            return Stream.concat(unwaxed.values().stream(), waxed.values().stream())
                    .map(DeferredBlock::get)
                    .toArray(Block[]::new);
        }

        public void forEachOxidationStep(BiConsumer<DeferredBlock<T>, DeferredBlock<T>> consumer) {
            WeatheringCopper.WeatherState[] states = WeatheringCopper.WeatherState.values();
            for (int i = 0; i < states.length - 1; i++) {
                consumer.accept(unwaxed.get(states[i]), unwaxed.get(states[i + 1]));
            }
        }

        public void forEachWaxable(BiConsumer<DeferredBlock<T>, DeferredBlock<T>> consumer) {
            for (WeatheringCopper.WeatherState state : WeatheringCopper.WeatherState.values()) {
                consumer.accept(unwaxed.get(state), waxed.get(state));
            }
        }

    }

    public static final CopperBlockSet<CopperScaffoldingBlock> COPPER_SCAFFOLDING = registerCopperVariants(
            "copper_scaffolding",
            ModBlocks::copperScaffoldingProperties,
            CopperScaffoldingBlock::new,
            block -> new ScaffoldingBlockItem(block, new Item.Properties())
    );

    public static final DeferredBlock<ConductBlock> CONDUCT_BLOCK = registerBlock("conduct_block",
            () -> new ConductBlock(BlockBehaviour.Properties.of()
                    .replaceable()
                    .noCollission()
                    .noOcclusion()
                    .noLootTable()
                    .noTerrainParticles()
                    .air()));

    public static final DeferredBlock<StepLadderBlock> STEP_LADDER_BLOCK = registerBlock("step_ladder_block",
            () -> new StepLadderBlock(BlockBehaviour.Properties.of()
                    .instabreak()
                    .noTerrainParticles()
                    .noCollission()
                    .noOcclusion()
                    .requiresCorrectToolForDrops()
                    .isValidSpawn(Blocks::never)
                    .pushReaction(PushReaction.DESTROY)
                    .sound(SoundType.COPPER)
                    .dynamicShape()));

    public static final DeferredBlock<HologramBlock> HOLOGRAM_BLOCK = registerBlock("hologram_block",
            () -> new HologramBlock(BlockBehaviour.Properties.of()
                    .replaceable().noCollission().noOcclusion().instabreak().noTerrainParticles().dynamicShape()),
            block -> new HologramScaffoldingBlockItem(block, new Item.Properties()));

    /*
    public static final DeferredBlock<HologramBlock> HEAVY_HOLOGRAM_BLOCK = registerBlock("heavy_hologram_block",
            () -> new HologramBlock(BlockBehaviour.Properties.of()
                    .replaceable().noOcclusion().instabreak().noTerrainParticles().dynamicShape()),
            block -> new HologramScaffoldingBlockItem(block, new Item.Properties()));

    Maybe Later...
    */

    public static final DeferredBlock<HologramBlock> HOLOGRAM_BLOCK_PREVIEW = registerBlock("hologram_block_preview",
            () -> new HologramBlock(BlockBehaviour.Properties.of()
                    .replaceable().noCollission().noOcclusion().instabreak().noTerrainParticles().noLootTable()),
            block -> new HologramScaffoldingBlockItem(block, new Item.Properties()));

    public static final DeferredBlock<HologramBlock> DENSE_HOLOGRAM_BLOCK_PREVIEW = registerBlock("dense_hologram_block_preview",
            () -> new HologramBlock(BlockBehaviour.Properties.of()
                    .replaceable().noCollission().noOcclusion().instabreak().noTerrainParticles().noLootTable()),
            block -> new HologramScaffoldingBlockItem(block, new Item.Properties()));

    public static final DeferredBlock<HologramBlock> LIGHT_HOLOGRAM_BLOCK_PREVIEW = registerBlock("light_hologram_block_preview",
            () -> new HologramBlock(BlockBehaviour.Properties.of()
                    .replaceable().noCollission().noOcclusion().instabreak().noTerrainParticles().noLootTable()),
            block -> new HologramScaffoldingBlockItem(block, new Item.Properties()));


    public static final DeferredBlock<HologramBlock> DENSE_HOLOGRAM_BLOCK = registerBlock("dense_hologram_block",
            () -> new HologramBlock(BlockBehaviour.Properties.of()
                    .replaceable().noOcclusion().instabreak().noTerrainParticles().dynamicShape()),
            block -> new HologramScaffoldingBlockItem(block, new Item.Properties()));

    public static final DeferredBlock<HologramBlock> LIGHT_HOLOGRAM_BLOCK = registerBlock("light_hologram_block",
            () -> new HologramBlock(BlockBehaviour.Properties.of()
                    .replaceable().noCollission().noOcclusion().instabreak().noTerrainParticles().dynamicShape()),
            block -> new LightHologramScaffoldingBlockItem(block, new Item.Properties()));

    private static BlockBehaviour.Properties copperScaffoldingProperties(WeatheringCopper.WeatherState state) {
        BlockBehaviour.Properties props = BlockBehaviour.Properties.of()
                .strength(3f)
                .noCollission()
                .noOcclusion()
                .requiresCorrectToolForDrops()
                .isValidSpawn(Blocks::never)
                .pushReaction(PushReaction.DESTROY)
                .sound(SoundType.COPPER)
                .dynamicShape()
                .randomTicks();

        return switch (state) {
            case UNAFFECTED -> props.destroyTime(0.10f).mapColor(DyeColor.ORANGE);
            case EXPOSED -> props.destroyTime(0.20f).mapColor(DyeColor.ORANGE);
            case WEATHERED -> props.destroyTime(0.40f).mapColor(DyeColor.GREEN).speedFactor(0.95f);
            case OXIDIZED -> props.destroyTime(0.60f).mapColor(DyeColor.GREEN).speedFactor(0.90f);
        };
    }

    private static <T extends Block> CopperBlockSet<T> registerCopperVariants(
            String baseName,
            Function<WeatheringCopper.WeatherState, BlockBehaviour.Properties> propertiesFactory,
            BiFunction<BlockBehaviour.Properties, WeatheringCopper.WeatherState, T> blockFactory,
            Function<T, Item> itemFactory
    ) {
        Map<WeatheringCopper.WeatherState, DeferredBlock<T>> unwaxed = new EnumMap<>(WeatheringCopper.WeatherState.class);
        Map<WeatheringCopper.WeatherState, DeferredBlock<T>> waxed = new EnumMap<>(WeatheringCopper.WeatherState.class);

        for (WeatheringCopper.WeatherState state : WeatheringCopper.WeatherState.values()) {
            String prefix = state == WeatheringCopper.WeatherState.UNAFFECTED
                    ? ""
                    : state.name().toLowerCase(Locale.ROOT) + "_";

            String unwaxedName = prefix + baseName;
            String waxedName = "waxed_" + unwaxedName;

            unwaxed.put(state, registerBlock(
                    unwaxedName,
                    () -> blockFactory.apply(propertiesFactory.apply(state), state),
                    itemFactory
            ));

            waxed.put(state, registerBlock(
                    waxedName,
                    () -> blockFactory.apply(propertiesFactory.apply(state), state),
                    itemFactory
            ));
        }

        return new CopperBlockSet<>(
                Collections.unmodifiableMap(unwaxed),
                Collections.unmodifiableMap(waxed)
        );
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        return registerBlock(name, block, b -> new BlockItem(b, new Item.Properties()));
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(
            String name, Supplier<T> block, Function<T, Item> itemFactory) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        ModItems.ITEMS.register(name, () -> itemFactory.apply(toReturn.get()));
        return toReturn;
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}