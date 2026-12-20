package com.paleoworld;

import java.util.Optional;

import com.mojang.serialization.MapCodec;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.Fertilizable;
import net.minecraft.block.PlantBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.gen.feature.ConfiguredFeature;

/**
 * Sapling that grows into the configured feature (tree) with the same id as the species.
 * The same tree is used in world generation, so saplings give exactly the trees you see in the biomes.
 */
public class PaleoSaplingBlock extends PlantBlock implements Fertilizable {
    public static final MapCodec<PaleoSaplingBlock> CODEC = createCodec(settings -> new PaleoSaplingBlock(null, settings));
    protected static final VoxelShape SHAPE = Block.createCuboidShape(2.0, 0.0, 2.0, 14.0, 12.0, 14.0);

    private final RegistryKey<ConfiguredFeature<?, ?>> treeKey;

    public PaleoSaplingBlock(RegistryKey<ConfiguredFeature<?, ?>> treeKey, AbstractBlock.Settings settings) {
        super(settings);
        this.treeKey = treeKey;
    }

    @Override
    public MapCodec<? extends PlantBlock> getCodec() {
        return CODEC;
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE;
    }

    @Override
    public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        if (world.getLightLevel(pos.up()) >= 9 && random.nextInt(7) == 0) {
            growTree(world, random, pos, state);
        }
    }

    private void growTree(ServerWorld world, Random random, BlockPos pos, BlockState state) {
        if (treeKey == null) {
            return;
        }
        Optional<RegistryEntry.Reference<ConfiguredFeature<?, ?>>> entry =
                world.getRegistryManager().get(RegistryKeys.CONFIGURED_FEATURE).getEntry(treeKey);
        if (entry.isEmpty()) {
            return;
        }
        ConfiguredFeature<?, ?> feature = entry.get().value();
        world.setBlockState(pos, Blocks.AIR.getDefaultState(), Block.NO_REDRAW);
        if (!feature.generate(world, world.getChunkManager().getChunkGenerator(), random, pos)) {
            world.setBlockState(pos, state, Block.NO_REDRAW);
        }
    }

    @Override
    public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
        return (double) world.random.nextFloat() < 0.45;
    }

    @Override
    public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
        growTree(world, random, pos, state);
    }
}
