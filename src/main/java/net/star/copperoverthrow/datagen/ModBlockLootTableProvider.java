package net.star.copperoverthrow.datagen;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.star.copperoverthrow.block.ModBlocks;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    protected ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {

        for (Block block : ModBlocks.COPPER_SCAFFOLDING.allBlocks()) {
            dropSelf(block);
        }

        dropSelf(ModBlocks.HOLOGRAM_BLOCK.get());
        dropSelf(ModBlocks.LIGHT_HOLOGRAM_BLOCK.get());
        dropSelf(ModBlocks.DENSE_HOLOGRAM_BLOCK.get());

    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
