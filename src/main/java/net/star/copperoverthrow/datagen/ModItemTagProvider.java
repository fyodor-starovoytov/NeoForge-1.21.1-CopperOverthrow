package net.star.copperoverthrow.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.block.ModBlocks;
import net.star.copperoverthrow.item.ModItems;
import net.star.copperoverthrow.util.ModTags;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, CopperOverthrow.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        tag(ModTags.Items.CURIOS_HEAD)
                .add(ModItems.COPPER_GLOWING_GOGGLES.get())
                .add(ModItems.HOLOGRAM_MONOCLE.get());

        tag(ModTags.Items.CURIOS_CHARM)
                .add(ModItems.CTRL_Z.get())
                .add(ModItems.STEP_LADDER.get());

        tag(ItemTags.DURABILITY_ENCHANTABLE)
                .addTag(ModTags.Items.C_TOOLS_BUILDERS)
                .addTag(ModTags.Items.C_TOOLS_HOLOGRAM_TOOL)
                .addTag(ModTags.Items.C_TOOLS_HAMMERS)
                .addTag(ModTags.Items.C_TOOLS_SAWS)
                .addTag(ModTags.Items.C_TOOLS_PAXELS)
                .add(ModItems.CRASH_HELMET.get())
                .add(ModItems.COPPER_GLOWING_GOGGLES.get())
                .add(ModItems.HOLOGRAM_MONOCLE.get())
                .add(ModItems.COPPER_EXOSKELETON.get())
                .add(ModItems.COPPER_STEPPER_BOOTS.get())
                .add(ModItems.COPPER_STEPPER_LEGGINGS.get())
                .add(ModItems.COPPER_DOUBLE_PICKAXES.get())
                .add(ModItems.COPPER_DOUBLE_PICKAXES_LEFT.get());

        tag(ItemTags.MINING_ENCHANTABLE)
                .addTag(ModTags.Items.C_TOOLS_HAMMERS)
                .addTag(ModTags.Items.C_TOOLS_PAXELS)
                .add(ModItems.COPPER_DOUBLE_PICKAXES.get())
                .add(ModItems.COPPER_DOUBLE_PICKAXES_LEFT.get());
        tag(ModTags.Items.HAMMER_ENCHANTABLE)
                .addTag(ModTags.Items.C_TOOLS_HAMMERS);

        tag(ItemTags.FOOT_ARMOR_ENCHANTABLE)
                .add(ModItems.COPPER_STEPPER_BOOTS.get());
        tag(ItemTags.LEG_ARMOR_ENCHANTABLE)
                .add(ModItems.COPPER_STEPPER_LEGGINGS.get());
        tag(ItemTags.CHEST_ARMOR_ENCHANTABLE)
                .add(ModItems.COPPER_EXOSKELETON.get());
        tag(ItemTags.HEAD_ARMOR_ENCHANTABLE)
                .add(ModItems.CRASH_HELMET.get())
                .add(ModItems.COPPER_GLOWING_GOGGLES.get());

        tag(ItemTags.FOOT_ARMOR)
                .add(ModItems.COPPER_STEPPER_BOOTS.get());
        tag(ItemTags.LEG_ARMOR)
                .add(ModItems.COPPER_STEPPER_LEGGINGS.get());

        tag(ItemTags.EQUIPPABLE_ENCHANTABLE)
                .add(ModItems.COPPER_STEPPER_BOOTS.get())
                .add(ModItems.COPPER_STEPPER_LEGGINGS.get())
                .add(ModItems.COPPER_EXOSKELETON.get())
                .add(ModItems.COPPER_GLOWING_GOGGLES.get())
                .add(ModItems.CRASH_HELMET.get());

        tag(Tags.Items.FOODS)
                .add(ModItems.COPPER_COOKIE.get());

        tag(Tags.Items.FOODS_COOKIE)
                .add(ModItems.COPPER_COOKIE.get());
        tag(Tags.Items.TOOLS)
                .addTag(ModTags.Items.C_TOOLS_CATCHERS)
                .addTag(ModTags.Items.C_TOOLS_HAMMERS)
                .addTag(ModTags.Items.C_TOOLS_PAXELS)
                .addTag(ModTags.Items.C_TOOLS_HOLOGRAM_TOOL)
                .addTag(ModTags.Items.C_TOOLS_BUILDERS);

        tag(ItemTags.BREAKS_DECORATED_POTS)
                .addTag(ModTags.Items.C_TOOLS_HAMMERS);

        tag(ModTags.Items.C_TOOLS_HAMMERS)
                .add(ModItems.COPPER_HAMMER.get());
        tag(ModTags.Items.C_TOOLS_CATCHERS)
                .add(ModItems.BEE_CATCHER.get());
        tag(ModTags.Items.C_TOOLS_SAWS)
                .add(ModItems.COPPER_HANDSAW.get());
        tag(ModTags.Items.C_TOOLS_PAXELS)
                .add(ModItems.COPPER_CROWBAR.get());
        tag(ItemTags.PICKAXES)
                .add(ModItems.COPPER_DOUBLE_PICKAXES.get())
                .add(ModItems.COPPER_DOUBLE_PICKAXES_LEFT.get());
        tag(ModTags.Items.C_TOOLS_BUILDERS)
                .add(ModItems.COPPER_TROWEL.get())
                .add(ModItems.COPPER_CHISEL.get())
                .add(ModItems.COPPER_ERASER.get())
                .add(ModItems.COPPER_FILL_BUCKET.get());

        tag(ModTags.Items.C_TOOLS_HOLOGRAM_TOOL)
                .add(ModItems.COPPER_SEXTANT.get())
                .add(ModItems.COPPER_COPY_HAND.get())
                .add(ModItems.COPPER_LONG_RULER.get());

        tag(ModTags.Items.HOLOGRAM)
                .add(ModBlocks.HOLOGRAM_BLOCK.asItem())
                .add(ModBlocks.DENSE_HOLOGRAM_BLOCK.asItem())
                .add(ModBlocks.LIGHT_HOLOGRAM_BLOCK.asItem());

        this.tag(ItemTags.TRIMMABLE_ARMOR)
                .add(ModItems.COPPER_STEPPER_BOOTS.get())
                .add(ModItems.COPPER_STEPPER_LEGGINGS.get());


    }
}
