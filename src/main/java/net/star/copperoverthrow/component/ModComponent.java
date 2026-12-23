package net.star.copperoverthrow.component;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.star.copperoverthrow.CopperOverthrow;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;

public class ModComponent {

    public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENT_TYPES =
            DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, CopperOverthrow.MOD_ID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<List<CustomData>>> CAUGHT_BEES =
            register("caught_bees", builder -> builder.persistent(CustomData.CODEC.listOf()));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<BlockPos>> TEMPORAL_INITIAL_BLOCKPOS =
            register("temporal_initial_blockpos", builder -> builder.persistent(BlockPos.CODEC));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Direction>> TEMPORAL_DIRECTION =
            register("temporal_direction", builder -> builder.persistent(Direction.CODEC));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<List<BlockPos>>> TEMPORAL_BLOCKPOS_LIST =
            register("temporal_blockpos_list", builder -> builder.persistent(BlockPos.CODEC.listOf()));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<List<BlockPos>>> BLOCKPOS_LIST_TO_CANCEL =
            register("blockpos_list_to_delete", builder -> builder.persistent(BlockPos.CODEC.listOf()));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<List<BlockPos>>> TEMPORAL_BLOCKPOS_OFFSET_LIST =
            register("temporal_blockpos_offset_list", builder -> builder.persistent(BlockPos.CODEC.listOf()));

    public static final Codec<BlockPos> STRING_BLOCKPOS_CODEC = Codec.STRING.xmap(
            s -> BlockPos.of(Long.parseLong(s)),   // Reading back: String -> long -> BlockPos
            pos -> Long.toString(pos.asLong())     // Saving:       BlockPos -> long -> String
    );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Map<BlockPos, BlockState>>> BLOCKSTATE_MAP =
    register("blockstate_map", builder -> builder.persistent(
            Codec.unboundedMap(STRING_BLOCKPOS_CODEC, BlockState.CODEC)
            ));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Block>> TARGET_BLOCK =
            register("target_block", builder -> builder.persistent(BuiltInRegistries.BLOCK.byNameCodec())
                    .networkSynchronized(ByteBufCodecs.registry(Registries.BLOCK)));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Block>> LAST_TARGET_BLOCK =
            register("last_target_block", builder -> builder.persistent(BuiltInRegistries.BLOCK.byNameCodec())
                    .networkSynchronized(ByteBufCodecs.registry(Registries.BLOCK)));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> IS_USED =
            register("is_used", builder -> builder.persistent(Codec.INT));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> LEVEL =
            register("level", builder -> builder.persistent(Codec.INT));

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<BlockPos>> TEMPORARY_LAST_REGISTERED_BLOCK =
            register("last_registered_block", builder -> builder.persistent(BlockPos.CODEC));


    private static <T> DeferredHolder<DataComponentType<?>, DataComponentType<T>> register(String name, UnaryOperator<DataComponentType.Builder<T>> builderOperator) {
        return DATA_COMPONENT_TYPES.register(name,
                () -> builderOperator.apply(DataComponentType.builder()).build());
    }

    public static void register(IEventBus eventBus) {
        DATA_COMPONENT_TYPES.register(eventBus);
    }
}
