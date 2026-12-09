package com.list.block.crop;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/** 五阶段耕地作物，沿用四阶段作物的收获和数据生成逻辑。 */
public class CommonFiveStageCrop extends CommonFourStageCrop {
    private static final int FIVE_STAGE_MAX_AGE = 4;
    private static final IntegerProperty AGE_4 = IntegerProperty.create("age", 0, FIVE_STAGE_MAX_AGE);
    private static final VoxelShape MATURE_SHAPE = Block.box(0, 0, 0, 16, 10, 16);

    public CommonFiveStageCrop(Properties properties) {
        super(properties);
    }

    @Override
    public IntegerProperty getAgeProperty() {
        return AGE_4;
    }

    @Override
    public int getMaxAge() {
        return FIVE_STAGE_MAX_AGE;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return this.isMaxAge(state) ? MATURE_SHAPE : super.getShape(state, level, pos, context);
    }
}
