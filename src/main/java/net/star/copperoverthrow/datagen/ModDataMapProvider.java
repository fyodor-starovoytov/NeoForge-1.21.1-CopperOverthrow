package net.star.copperoverthrow.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;
import net.neoforged.neoforge.registries.datamaps.builtin.Oxidizable;
import net.neoforged.neoforge.registries.datamaps.builtin.Waxable;
import net.star.copperoverthrow.block.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class ModDataMapProvider extends DataMapProvider {

    protected ModDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        var oxidizables = this.builder(NeoForgeDataMaps.OXIDIZABLES);

        ModBlocks.LOG_STRIPPER.forEachOxidationStep((current, next) ->
                oxidizables.add(current.getId(), new Oxidizable(next.get()), false));

        ModBlocks.COPPER_SCAFFOLDING.forEachOxidationStep((current, next) ->
                oxidizables.add(current.getId(), new Oxidizable(next.get()), false));

        var waxables = this.builder(NeoForgeDataMaps.WAXABLES);

        ModBlocks.LOG_STRIPPER.forEachWaxable((unwaxedBlock, waxedBlock) ->
                waxables.add(unwaxedBlock.getId(), new Waxable(waxedBlock.get()), false));

        ModBlocks.COPPER_SCAFFOLDING.forEachWaxable((unwaxedBlock, waxedBlock) ->
                waxables.add(unwaxedBlock.getId(), new Waxable(waxedBlock.get()), false));
    }
}
