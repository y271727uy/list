package com.list.block.crop.rice;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.LiquidBlockContainer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;

import java.util.function.Supplier;

/** 下层始终处于水源中的双层稻。 */
public class WaterRiceBlock extends UplandRiceBlock implements LiquidBlockContainer {
    public WaterRiceBlock(Properties properties, Supplier<UplandRicePaniclesBlock> panicles) {
        super(properties, panicles);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        FluidState water = level.getFluidState(pos);
        if (!water.is(FluidTags.WATER) || !water.isSource()) {
            return false;
        }

        BlockPos soilPos = pos.below();
        BlockState soil = level.getBlockState(soilPos);
        return soil.is(BlockTags.DIRT) || soil.canSustainPlant(level, soilPos, Direction.UP, this);
    }

    @Override
    public FluidState getFluidState(BlockState state) {
        return Fluids.WATER.getSource(false);
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighbor, LevelAccessor level,
                                  BlockPos pos, BlockPos neighborPos) {
        BlockState updated = super.updateShape(state, direction, neighbor, level, pos, neighborPos);
        level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        return updated.isAir() ? getFluidState(state).createLegacyBlock() : updated;
    }

    @Override
    public boolean canPlaceLiquid(BlockGetter level, BlockPos pos, BlockState state, Fluid fluid) {
        return false;
    }

    @Override
    public boolean placeLiquid(LevelAccessor level, BlockPos pos, BlockState state, FluidState fluid) {
        return false;
    }
}
