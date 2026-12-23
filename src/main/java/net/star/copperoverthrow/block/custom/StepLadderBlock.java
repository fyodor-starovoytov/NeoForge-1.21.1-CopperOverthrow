package net.star.copperoverthrow.block.custom;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;

import java.util.Collections;
import java.util.List;

public class StepLadderBlock extends CopperScaffoldingBlock{
    public StepLadderBlock(Properties properties) {
        super(properties.noLootTable().speedFactor(0.75f), WeatherState.UNAFFECTED);
    }

    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        return Collections.emptyList();
    }
}
