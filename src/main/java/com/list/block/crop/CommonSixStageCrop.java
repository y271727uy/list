package com.list.block.crop;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.function.Supplier;

/** 六阶段耕地作物，成熟后破坏方块收获。 */
public class CommonSixStageCrop extends CommonFourStageCrop {
    private static final int SIX_STAGE_MAX_AGE = 5;
    private static final VoxelShape FRUITING_SHAPE = Block.box(0, 0, 0, 16, 10, 16);
    private static final VoxelShape MATURE_SHAPE = Block.box(0, 0, 0, 16, 12, 16);

    public CommonSixStageCrop(Properties properties, Supplier<? extends ItemLike> produce) {
        super(properties, produce);
    }

    @Override
    public IntegerProperty getAgeProperty() {
        return BlockStateProperties.AGE_5;
    }

    @Override
    public int getMaxAge() {
        return SIX_STAGE_MAX_AGE;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return switch (this.getAge(state)) {
            case 4 -> FRUITING_SHAPE;
            case SIX_STAGE_MAX_AGE -> MATURE_SHAPE;
            default -> super.getShape(state, level, pos, context);
        };
    }
}
