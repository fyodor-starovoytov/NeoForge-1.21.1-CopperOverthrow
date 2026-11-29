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

        tag(Tags.Items.NUGGETS)
                .add(ModItems.COPPER_NUGGET.get());

        tag(ModTags.Items.C_COPPER_NUGGETS)
                .add(ModItems.COPPER_NUGGET.get());

        tag(ModTags.Items.CONNECTIBLE_CHAINS_HANGABLE_ITEMS)
                .add(ModBlocks.LUNAR_WIND_CHIME.get().asItem())
                .add(ModBlocks.RED_WIND_CHIME.get().asItem())
                .add(ModBlocks.BAMBOO_WIND_CHIME.get().asItem())

                .add(ModBlocks.COPPER_LANTERN.get().asItem())
                .add(ModBlocks.EXPOSED_COPPER_LANTERN.get().asItem())
                .add(ModBlocks.WEATHERED_COPPER_LANTERN.get().asItem())
                .add(ModBlocks.OXIDIZED_COPPER_LANTERN.get().asItem())
                .add(ModBlocks.WAXED_COPPER_LANTERN.get().asItem())
                .add(ModBlocks.WAXED_EXPOSED_COPPER_LANTERN.get().asItem())
                .add(ModBlocks.WAXED_OXIDIZED_COPPER_LANTERN.get().asItem())
                .add(ModBlocks.WAXED_WEATHERED_COPPER_LANTERN.get().asItem());

        tag(Tags.Items.CHAINS)
                .add(ModBlocks.COPPER_CHAIN.get().asItem())
                .add(ModBlocks.WEATHERED_COPPER_CHAIN.get().asItem())
                .add(ModBlocks.EXPOSED_COPPER_CHAIN.get().asItem())
                .add(ModBlocks.OXIDIZED_COPPER_CHAIN.get().asItem())
                .add(ModBlocks.WAXED_COPPER_CHAIN.get().asItem())
                .add(ModBlocks.WAXED_WEATHERED_COPPER_CHAIN.get().asItem())
                .add(ModBlocks.WAXED_EXPOSED_COPPER_CHAIN.get().asItem())
                .add(ModBlocks.WAXED_OXIDIZED_COPPER_CHAIN.get().asItem());


        tag(ItemTags.DURABILITY_ENCHANTABLE)
                .addTag(ModTags.Items.C_TOOLS_BUILDERS)
                .addTag(ModTags.Items.C_TOOLS_HAMMERS)
                .addTag(ModTags.Items.C_TOOLS_SAWS)
                .addTag(ModTags.Items.C_TOOLS_PAXELS)
                .add(ModItems.CRASH_HELMET.get())
                .add(ModItems.COPPER_GLOWING_GOGGLES.get())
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
                .add(ModItems.COPPER_SEXTANT.get())
                .add(ModItems.COPPER_LONG_RULER.get())
                .add(ModItems.COPPER_FILL_BUCKET.get());

        this.tag(ItemTags.TRIMMABLE_ARMOR)
                .add(ModItems.COPPER_STEPPER_BOOTS.get())
                .add(ModItems.COPPER_STEPPER_LEGGINGS.get());


    }
}
