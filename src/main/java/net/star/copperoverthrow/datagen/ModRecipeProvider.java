package net.star.copperoverthrow.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.WeatheringCopper;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;
import net.star.copperoverthrow.block.ModBlocks;
import net.star.copperoverthrow.item.ModItems;
import net.star.copperoverthrow.util.ModTags;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Items.COPPER_INGOT, 1)
                .pattern("AAA")
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModTags.Items.C_COPPER_NUGGETS)
                .unlockedBy("has_copper_nugget", has(ModItems.COPPER_NUGGET.get()))
                .save(recipeOutput, "copperoverthrow:copper_ingot_from_nuggets");

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.COPPER_CHISEL.get())
                .pattern("  A")
                .pattern(" A ")
                .pattern("B  ")
                //EXTREMELY IMPORTANT TO HAVE '' NOT ""
                .define('B', Items.STICK)
                .define('A', Tags.Items.INGOTS_COPPER)
                .unlockedBy("has_copper", has(Items.COPPER_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.COPPER_CHISEL.get())
                .pattern("A  ")
                .pattern(" A ")
                .pattern("  B")
                .define('B', Items.STICK)
                .define('A', Tags.Items.INGOTS_COPPER)
                .unlockedBy("has_copper", has(Items.COPPER_INGOT))
                .save(recipeOutput, "copperoverthrow:copper_chisel_alt");

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.COPPER_DOUBLE_PICKAXES.get())
                .pattern("ACA")
                .pattern(" B ")
                .pattern(" B ")
                .define('B', Items.STICK)
                .define('A', Tags.Items.INGOTS_COPPER)
                .define('C', Tags.Items.STORAGE_BLOCKS_COPPER)
                .unlockedBy("has_copper", has(Items.COPPER_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.COPPER_TROWEL.get())
                .pattern("AB ")
                .pattern("AAB")
                .define('B', Items.STICK)
                .define('A', Tags.Items.INGOTS_COPPER)
                .unlockedBy("has_copper", has(Items.COPPER_INGOT))
                .save(recipeOutput, "copperoverthrow:copper_trowel_craft");

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.COPPER_TROWEL.get())
                .pattern(" BA")
                .pattern("BAA")
                .define('B', Items.STICK)
                .define('A', Tags.Items.INGOTS_COPPER)
                .unlockedBy("has_copper", has(Items.COPPER_INGOT))
                .save(recipeOutput, "copperoverthrow:copper_trowel_alt");

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.BEE_CATCHER.get())
                .pattern("  C")
                .pattern(" BA")
                .pattern("B A")
                .define('C', Items.LIGHT_BLUE_WOOL)
                .define('B', Items.STICK)
                .define('A', Items.STRING)
                .unlockedBy("has_string", has(Items.STRING))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.BEE_CATCHER.get())
                .pattern("C  ")
                .pattern("AB ")
                .pattern("A B")
                //EXTREMELY IMPORTANT TO HAVE '' NOT ""
                .define('C', Items.LIGHT_BLUE_WOOL)
                .define('B', Items.STICK)
                .define('A', Items.STRING)
                .unlockedBy("has_string", has(Items.STRING))
                .save(recipeOutput, "copperoverthrow:bee_catcher_alt");

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.COPPER_HAMMER.get(), 1)
                .pattern("B")
                .pattern("C")
                .define('B', Items.COPPER_BLOCK)
                .define('C', Tags.Items.RODS_BLAZE)
                .unlockedBy("has_blaze_rod", has(Items.BLAZE_ROD)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.COPPER_CROWBAR.get(), 1)
                .pattern(" BB")
                .pattern(" B ")
                .pattern("CC ")
                .define('B', Tags.Items.INGOTS_COPPER)
                .define('C', Tags.Items.INGOTS_IRON)
                .unlockedBy("has_copper", has(Items.COPPER_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.COPPER_CROWBAR.get(), 1)
                .pattern("BB ")
                .pattern(" B ")
                .pattern(" CC")
                .define('B', Tags.Items.INGOTS_COPPER)
                .define('C', Tags.Items.INGOTS_IRON)
                .unlockedBy("has_copper", has(Items.COPPER_INGOT)).save(recipeOutput, "copperoverthrow:copper_crowbar_alt");

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.COPPER_HANDSAW.get(), 1)
                .pattern("  B")
                .pattern(" BA")
                .pattern("CA ")
                .define('B', Tags.Items.INGOTS_COPPER)
                .define('A', ModTags.Items.C_COPPER_NUGGETS)
                .define('C', Tags.Items.RODS_BLAZE)
                .unlockedBy("has_blaze_rod", has(Items.BLAZE_ROD)).save(recipeOutput);


        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.COPPER_HANDSAW.get(), 1)
                .pattern("B  ")
                .pattern("AB ")
                .pattern(" AC")
                .define('B', Tags.Items.INGOTS_COPPER)
                .define('A', ModTags.Items.C_COPPER_NUGGETS)
                .define('C', Tags.Items.RODS_BLAZE)
                .unlockedBy("has_blaze_rod", has(Items.BLAZE_ROD))
                .save(recipeOutput, "copperoverthrow:copper_handsaw_alt");


        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.COPPER_SEXTANT.get(), 1)
                .pattern(" BA")
                .pattern("BDB")
                .pattern("CCC")
                .define('B', Tags.Items.INGOTS_COPPER)
                .define('A', Items.SPYGLASS)
                .define('C', Tags.Items.GEMS_AMETHYST)
                .define('D', ModTags.Items.HOLOGRAM)
                .unlockedBy("has_amethyst", has(Tags.Items.GEMS_AMETHYST))
                .save(recipeOutput, "copperoverthrow:copper_tape_measure_alt");

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.COPPER_SEXTANT.get(), 1)
                .pattern("AB ")
                .pattern("BDB")
                .pattern("CCC")
                .define('B', Tags.Items.INGOTS_COPPER)
                .define('A', Items.SPYGLASS)
                .define('C', Tags.Items.GEMS_AMETHYST)
                .define('D', ModTags.Items.HOLOGRAM)
                .unlockedBy("has_amethyst", has(Tags.Items.GEMS_AMETHYST))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.COPPER_LONG_RULER.get(), 1)
                .pattern("BD ")
                .pattern("CBD")
                .pattern(" CB")
                .define('B', Tags.Items.INGOTS_COPPER)
                .define('C', Tags.Items.GEMS_AMETHYST)
                .define('D', ModTags.Items.HOLOGRAM)
                .unlockedBy("has_amethyst", has(Tags.Items.GEMS_AMETHYST))
                .save(recipeOutput, "copperoverthrow:copper_long_ruler_alt");

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.COPPER_LONG_RULER.get(), 1)
                .pattern(" DB")
                .pattern("DBC")
                .pattern("BC ")
                .define('B', Tags.Items.INGOTS_COPPER)
                .define('C', Tags.Items.GEMS_AMETHYST)
                .define('D', ModTags.Items.HOLOGRAM)
                .unlockedBy("has_amethyst", has(Tags.Items.GEMS_AMETHYST))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.COPPER_FILL_BUCKET.get(), 1)
                .pattern("D")
                .pattern("B")
                .pattern("C")
                .define('B', Tags.Items.INGOTS_COPPER)
                .define('C', Tags.Items.GEMS_AMETHYST)
                .define('D', Tags.Items.STRINGS)
                .unlockedBy("has_amethyst", has(Tags.Items.GEMS_AMETHYST))
                .save(recipeOutput);


        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.COPPER_ERASER.get(), 1)
                .pattern("B")
                .pattern("A")
                .define('A', Tags.Items.INGOTS_COPPER)
                .define('B', ItemTags.WOOL)
                .unlockedBy("has_copper", has(Tags.Items.INGOTS_COPPER))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.COPPER_COPY_HAND.get(), 1)
                .pattern("BDB")
                .pattern("ACA")
                .pattern("AAA")
                .define('A', Tags.Items.INGOTS_COPPER)
                .define('B', ModTags.Items.HOLOGRAM)
                .define('C', Tags.Items.ENDER_PEARLS)
                .define('D', Tags.Items.GEMS_AMETHYST)
                .unlockedBy("has_copper", has(Tags.Items.INGOTS_COPPER))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.COPPER_SCAFFOLDING.get(WeatheringCopper.WeatherState.UNAFFECTED, false), 6)
                .pattern("ABA")
                .pattern("A A")
                .pattern("A A")
                .define('A', Tags.Items.INGOTS_COPPER)
                .define('B', Items.COPPER_TRAPDOOR)
                .unlockedBy("has_copper", has(Items.COPPER_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.COPPER_COOKIE.get(), 1)
                .pattern("AAA")
                .pattern("ABA")
                .pattern("AAA")
                .define('A', Tags.Items.INGOTS_COPPER)
                .define('B', Items.COOKIE)
                .unlockedBy("has_cookie", has(Items.COOKIE)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.CRASH_HELMET.get(), 1)
                .pattern("BAB")
                .pattern("A A")
                .define('A', Tags.Items.INGOTS_COPPER)
                .define('B', Tags.Items.STORAGE_BLOCKS_COPPER)
                .unlockedBy("has_copper", has(Items.COPPER_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.COPPER_GLOWING_GOGGLES.get(), 1)
                .pattern("BBB")
                .pattern("A A")
                .pattern("CDC")
                .define('A', ModTags.Items.C_COPPER_NUGGETS)
                .define('B', Tags.Items.LEATHERS)
                .define('C', Items.GLOW_INK_SAC)
                .define('D', Tags.Items.INGOTS_COPPER)

                .unlockedBy("has_copper", has(Items.COPPER_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.COPPER_EXOSKELETON.get(), 1)
                .pattern("A A")
                .pattern("ECE")
                .pattern("BDB")
                .define('A', Tags.Items.STORAGE_BLOCKS_COPPER)
                .define('B', Items.STICKY_PISTON)
                .define('C', Tags.Items.STORAGE_BLOCKS_REDSTONE)
                .define('D', Tags.Items.GEMS_QUARTZ)
                .define('E', Tags.Items.STORAGE_BLOCKS_IRON)
                .unlockedBy("has_copper", has(Items.COPPER_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.COPPER_STEPPER_BOOTS.get(), 1)
                .pattern("A A")
                .pattern("A A")
                .pattern("BCB")
                .define('A', Tags.Items.INGOTS_COPPER)
                .define('B', Items.STICKY_PISTON)
                .define('C', Tags.Items.DUSTS_REDSTONE)
                .unlockedBy("has_copper", has(Items.COPPER_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.COPPER_STEPPER_LEGGINGS.get(), 1)
                .pattern("BCB")
                .pattern("A A")
                .pattern("A A")
                .define('A', Tags.Items.INGOTS_COPPER)
                .define('B', Items.PISTON)
                .define('C', Tags.Items.DUSTS_REDSTONE)
                .unlockedBy("has_copper", has(Items.COPPER_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.DENSE_HOLOGRAM_BLOCK.get(), 2)
                .pattern("AA")
                .define('A', ModBlocks.HOLOGRAM_BLOCK)
                .unlockedBy("has_hologram", has(ModBlocks.HOLOGRAM_BLOCK)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.LIGHT_HOLOGRAM_BLOCK.get(), 2)
                .pattern("A")
                .pattern("A")
                .define('A', ModBlocks.HOLOGRAM_BLOCK)
                .unlockedBy("has_hologram", has(ModBlocks.HOLOGRAM_BLOCK)).save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.COPPER_NUGGET.get(), 9)
                .requires(Tags.Items.INGOTS_COPPER)
                .unlockedBy("has_copper", has(Items.COPPER_INGOT)).save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.HOLOGRAM_BLOCK.get(), 24)
                .requires(Items.COPPER_GRATE)
                .requires(Tags.Items.DYES_BLACK)
                .requires(Tags.Items.DYES_YELLOW)
                .unlockedBy("has_copper", has(Items.COPPER_INGOT)).save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.HOLOGRAM_BLOCK.get(), 1)
                .requires(ModBlocks.DENSE_HOLOGRAM_BLOCK)
                .unlockedBy("has_hologram", has(ModBlocks.HOLOGRAM_BLOCK))
                .save(recipeOutput, "copperoverthrow:hologram_from_dense");
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.HOLOGRAM_BLOCK.get(), 1)
                .requires(ModBlocks.LIGHT_HOLOGRAM_BLOCK)
                .unlockedBy("has_hologram", has(ModBlocks.HOLOGRAM_BLOCK))
                .save(recipeOutput, "copperoverthrow:hologram_from_light");


        ModBlocks.COPPER_SCAFFOLDING.forEachWaxable((unwaxedBlock, waxedBlock) ->
                addWaxingRecipe(recipeOutput, unwaxedBlock.get(), waxedBlock.get(), unwaxedBlock.getId().getPath()));
    }


    protected void addWaxingRecipe(RecipeOutput recipeOutput, ItemLike unwaxed, ItemLike waxed, String unwaxedName) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, waxed)
                .requires(unwaxed)
                .requires(Items.HONEYCOMB)
                .unlockedBy("has_" + unwaxedName, has(unwaxed))
                .save(recipeOutput);
    }
}
