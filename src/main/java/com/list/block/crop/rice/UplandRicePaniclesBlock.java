package com.list.block.crop.rice;

import com.list.block.crop.CommonDoubleCrop;
import com.list.all.ModBlocks;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import com.tterrag.registrate.providers.loot.RegistrateBlockLootTables;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyExplosionDecay;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.client.model.generators.ConfiguredModel;

import java.util.function.Supplier;

public class UplandRicePaniclesBlock extends CropBlock {
    public static final IntegerProperty RICE_AGE = BlockStateProperties.AGE_3;
    private final Supplier<UplandRiceBlock> stalk;

    public UplandRicePaniclesBlock(Properties properties) {
        this(properties, () -> ModBlocks.UPLAND_RICE.get());
    }

    public UplandRicePaniclesBlock(Properties properties, Supplier<UplandRiceBlock> stalk) {
        super(properties);
        this.stalk = stalk;
    }

    @Override
    public IntegerProperty getAgeProperty() {
        return RICE_AGE;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return CommonDoubleCrop.shapeForAge(state, this.getAgeProperty(), CommonDoubleCrop.STANDARD_4_STAGE_SHAPES);
    }

    @Override
    public int getMaxAge() {
        return 3;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(RICE_AGE);
    }

    @Override
    protected int getBonemealAgeIncrease(Level level) {
        return CommonDoubleCrop.getBonemealAgeIncrease(level) / 3;
    }

    @Override
    protected ItemLike getBaseSeedId() {
        return this.stalk.get().asItem();
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return state.is(this.stalk.get());
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockState belowState = level.getBlockState(pos.below());
        return (level.getRawBrightness(pos, 0) >= 8 || level.canSeeSky(pos))
                && this.mayPlaceOn(belowState, level, pos)
                && CommonDoubleCrop.isMaxAge(belowState, UplandRiceBlock.AGE, this.stalk.get().getMaxAge());
    }

    public static void blockstate(DataGenContext<Block, UplandRicePaniclesBlock> ctx, RegistrateBlockstateProvider provider, String cropName) {
        String prefix = "block/crop/grow/" + cropName + "/rice_panicles_stage";
        provider.getVariantBuilder(ctx.get()).forAllStates(state -> {
            String path = prefix + state.getValue(RICE_AGE);
            return ConfiguredModel.builder()
                    .modelFile(provider.models().cross(path, provider.modLoc(path)).renderType("cutout"))
                    .build();
        });
    }

    public static void maturePanicleLoot(RegistrateBlockLootTables tables, UplandRicePaniclesBlock block, ItemLike panicle) {
        tables.add(block, LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(block)
                                .setProperties(StatePropertiesPredicate.Builder.properties()
                                        .hasProperty(RICE_AGE, block.getMaxAge())))
                        .add(LootItem.lootTableItem(panicle)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F)))))
                .apply(ApplyExplosionDecay.explosionDecay()));
    }
}

