package net.star.copperoverthrow.datagen;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.advancements.AdvancementSubProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.WeatheringCopper;
import net.neoforged.neoforge.common.data.AdvancementProvider;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.block.ModBlocks;
import net.star.copperoverthrow.item.ModItems;

import java.util.function.Consumer;

public class ModAdvancementSubProvider implements AdvancementProvider.AdvancementGenerator {

    @Override
    public void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> saver, net.neoforged.neoforge.common.data.ExistingFileHelper existingFileHelper) {
        AdvancementHolder copperIngotAdv = Advancement.Builder.advancement()
                .parent(AdvancementSubProvider.createPlaceholder("story/upgrade_tools"))
                .display(
                        Items.COPPER_INGOT,
                        Component.translatable("advancements.copperoverthrow.copper_ingot.title"),
                        Component.translatable("advancements.copperoverthrow.copper_ingot.description"),
                        null, // Background is null since it's attached to an existing parent tab
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("has_copper_ingot", InventoryChangeTrigger.TriggerInstance.hasItems(Items.COPPER_INGOT))
                .save(saver, ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "copper_ingot"), existingFileHelper);

        AdvancementHolder copperScaffolding = Advancement.Builder.advancement()
                .parent(copperIngotAdv)
                .display(
                        ModBlocks.COPPER_SCAFFOLDING.get(WeatheringCopper.WeatherState.UNAFFECTED, false),
                        Component.translatable("advancements.copperoverthrow.copper_scaffolding.title"),
                        Component.translatable("advancements.copperoverthrow.copper_scaffolding.description"),
                        null,
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("has_scaffolding", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.COPPER_SCAFFOLDING.get(WeatheringCopper.WeatherState.UNAFFECTED, false)))
                .save(saver, ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "copper_scaffolding"), existingFileHelper);

        AdvancementHolder artist = Advancement.Builder.advancement()
                .parent(copperScaffolding)
                .display(
                        ModItems.COPPER_FILL_BUCKET.get(),
                        Component.translatable("advancements.copperoverthrow.artist.title"),
                        Component.translatable("advancements.copperoverthrow.artist.description"),
                        null,
                        AdvancementType.GOAL,
                        true,
                        true,
                        false
                )
                .addCriterion("has_artist", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.COPPER_FILL_BUCKET.get(), ModItems.COPPER_SEXTANT.get(), ModItems.COPPER_LONG_RULER.get(), ModItems.COPPER_ERASER.get(), ModItems.COPPER_COPY_HAND))
                .save(saver, ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "artist"), existingFileHelper);


        AdvancementHolder builderReady = Advancement.Builder.advancement()
                .parent(copperScaffolding)
                .display(
                        ModItems.COPPER_CROWBAR.get(),
                        Component.translatable("advancements.copperoverthrow.builder_ready.title"),
                        Component.translatable("advancements.copperoverthrow.builder_ready.description"),
                        null,
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("has_builder", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.COPPER_TROWEL.get(), ModItems.COPPER_CHISEL, ModItems.COPPER_CROWBAR))
                .save(saver, ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "copper_trowel"), existingFileHelper);

        AdvancementHolder copperHandsaw = Advancement.Builder.advancement()
                .parent(copperIngotAdv)
                .display(
                        ModItems.COPPER_HANDSAW.get(),
                        Component.translatable("advancements.copperoverthrow.copper_handsaw.title"),
                        Component.translatable("advancements.copperoverthrow.copper_handsaw.description"),
                        null,
                        AdvancementType.GOAL,
                        true,
                        true,
                        false
                )
                .addCriterion("has_handsaw", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.COPPER_HANDSAW.get()))
                .save(saver, ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "copper_handsaw"), existingFileHelper);

        AdvancementHolder stepperSet = Advancement.Builder.advancement()
                .parent(copperIngotAdv)
                .display(
                        ModItems.COPPER_STEPPER_BOOTS.get(),
                        Component.translatable("advancements.copperoverthrow.stepper_set.title"),
                        Component.translatable("advancements.copperoverthrow.stepper_set.description"),
                        null,
                        AdvancementType.GOAL,
                        true,
                        true,
                        false
                )
                .addCriterion("has_stepper", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.COPPER_STEPPER_BOOTS.get(), ModItems.COPPER_STEPPER_LEGGINGS.get()))
                .save(saver, ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "stepper_set"), existingFileHelper);

        AdvancementHolder miningSet = Advancement.Builder.advancement()
                .parent(copperIngotAdv)
                .display(
                        ModItems.COPPER_GLOWING_GOGGLES.get(),
                        Component.translatable("advancements.copperoverthrow.mining_set.title"),
                        Component.translatable("advancements.copperoverthrow.mining_set.description"),
                        null,
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("has_mining", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.COPPER_GLOWING_GOGGLES.get(), ModItems.COPPER_EXOSKELETON.get()))
                .save(saver, ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "mining_set"), existingFileHelper);


        AdvancementHolder crashHelmet = Advancement.Builder.advancement()
                .parent(copperScaffolding)
                .display(
                        ModItems.CRASH_HELMET.get(),
                        Component.translatable("advancements.copperoverthrow.crash_helmet.title"),
                        Component.translatable("advancements.copperoverthrow.crash_helmet.description"),
                        null,
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("has_crash", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CRASH_HELMET.get()))
                .save(saver, ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "crash_helmet"), existingFileHelper);


        AdvancementHolder copperHammer = Advancement.Builder.advancement()
                .parent(miningSet)
                .display(
                        ModItems.COPPER_HAMMER.get(),
                        Component.translatable("advancements.copperoverthrow.copper_hammer.title"),
                        Component.translatable("advancements.copperoverthrow.copper_hammer.description"),
                        null,
                        AdvancementType.GOAL,
                        true,
                        true,
                        false
                )
                .addCriterion("has_hammer", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.COPPER_HAMMER.get()))
                .save(saver, ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "copper_hammer"), existingFileHelper);


        AdvancementHolder copperDualPickaxes = Advancement.Builder.advancement()
                .parent(copperIngotAdv)
                .display(
                        ModItems.COPPER_DOUBLE_PICKAXES.get(),
                        Component.translatable("advancements.copperoverthrow.copper_dual_pickaxes.title"),
                        Component.translatable("advancements.copperoverthrow.copper_dual_pickaxes.description"),
                        null,
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("has_copper_pickaxe", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.COPPER_DOUBLE_PICKAXES.get()))
                .save(saver, ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "copper_dual_pickaxe"), existingFileHelper);

        AdvancementHolder collector = Advancement.Builder.advancement()
                .parent(copperIngotAdv)
                .display(
                        ModItems.HOLOGRAM_MONOCLE.get(),
                        Component.translatable("advancements.copperoverthrow.collector.title"),
                        Component.translatable("advancements.copperoverthrow.collector.description"),
                        null,
                        AdvancementType.GOAL,
                        true,
                        true,
                        true
                )
                .addCriterion("has_collection", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CTRL_Z.get(), ModItems.STEP_LADDER.get(), ModItems.HOLOGRAM_MONOCLE.get()))
                .save(saver, ResourceLocation.fromNamespaceAndPath(CopperOverthrow.MOD_ID, "collection"), existingFileHelper);

    }
}
