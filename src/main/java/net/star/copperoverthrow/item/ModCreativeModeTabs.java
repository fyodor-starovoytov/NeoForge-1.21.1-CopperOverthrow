package net.star.copperoverthrow.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.WeatheringCopper;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.block.ModBlocks;

import java.util.function.Supplier;

public class ModCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CopperOverthrow.MOD_ID);


    public static final Supplier<CreativeModeTab> COPPEROVERTHROW_ITEMS_TAB = CREATIVE_MODE_TAB.register("copperoverthrow_items_tab",
            () -> CreativeModeTab.builder()

                    .icon(() -> new ItemStack(ModItems.COPPER_SEXTANT.get()))
                    .title(Component.translatable("creativetab.copperoverthrow.copperoverthrow_items"))
                    .displayItems((itemDisplayParameters, output) -> {

                        output.accept(ModItems.COPPER_CHISEL);
                        output.accept(ModItems.COPPER_TROWEL);
                        output.accept(ModItems.COPPER_ERASER);
                        output.accept(ModItems.COPPER_COPY_HAND);
                        output.accept(ModItems.COPPER_LONG_RULER);
                        output.accept(ModItems.COPPER_SEXTANT);
                        output.accept(ModItems.COPPER_FILL_BUCKET);

                        output.accept(ModItems.COPPER_DOUBLE_PICKAXES);
                        output.accept(ModItems.COPPER_CROWBAR);
                        output.accept(ModItems.COPPER_HAMMER);
                        output.accept(ModItems.COPPER_HANDSAW);

                        output.accept(ModItems.CRASH_HELMET);
                        output.accept(ModItems.COPPER_EXOSKELETON);
                        output.accept(ModItems.COPPER_STEPPER_LEGGINGS);
                        output.accept(ModItems.COPPER_STEPPER_BOOTS);

                        output.accept(ModItems.COPPER_COOKIE);

                        output.accept(ModItems.BEE_CATCHER);

                        output.accept(ModItems.COPPER_GLOWING_GOGGLES);
                        output.accept(ModItems.CTRL_Z);
                        output.accept(ModItems.STEP_LADDER);
                        output.accept(ModItems.HOLOGRAM_MONOCLE);


                    }).build());


    public static final Supplier<CreativeModeTab> COPPEROVERTHROW_BLOCK_TAB = CREATIVE_MODE_TAB.register("copperoverthrow_blocks_tab",
            () -> CreativeModeTab.builder()

                    .icon(() -> new ItemStack(ModBlocks.COPPER_SCAFFOLDING.get(WeatheringCopper.WeatherState.UNAFFECTED, false)))

                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "copperoverthrow_items_tab"))
                    .title(Component.translatable("creativetab.copperoverthrow.copperoverthrow_blocks"))
                    .displayItems((itemDisplayParameters, output) -> {

                        for (Block block : ModBlocks.COPPER_SCAFFOLDING.allBlocks()) {
                            output.accept(block);
                        }

                        output.accept(ModBlocks.LIGHT_HOLOGRAM_BLOCK);
                        output.accept(ModBlocks.HOLOGRAM_BLOCK);
                        output.accept(ModBlocks.DENSE_HOLOGRAM_BLOCK);

                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }

}
