package com.paleoworld;

import com.mojang.serialization.Codec;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.PillarBlock;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

/** Places a horizontal fallen tree trunk (4-8 blocks long) on the ground. */
public class FallenLogFeature extends Feature<DefaultFeatureConfig> {
    public FallenLogFeature(Codec<DefaultFeatureConfig> codec) {
        super(codec);
    }

    @Override
    public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
        StructureWorldAccess world = context.getWorld();
        Random random = context.getRandom();
        BlockPos origin = context.getOrigin();

        Block log = ModBlocks.LOG_LIST.get(random.nextInt(ModBlocks.LOG_LIST.size()));
        Direction.Axis axis = random.nextBoolean() ? Direction.Axis.X : Direction.Axis.Z;
        int length = 4 + random.nextInt(5);
        int startY = origin.getY();
        BlockPos.Mutable pos = new BlockPos.Mutable();
        int placed = 0;

        for (int i = 0; i < length; i++) {
            int x = origin.getX() + (axis == Direction.Axis.X ? i : 0);
            int z = origin.getZ() + (axis == Direction.Axis.Z ? i : 0);
            int top = world.getTopY(Heightmap.Type.WORLD_SURFACE_WG, x, z);
            if (Math.abs(top - startY) > 1) {
                break;
            }
            pos.set(x, top, z);
            if (!world.getBlockState(pos).isAir()) {
                break;
            }
            if (!world.getBlockState(pos.down()).isIn(BlockTags.DIRT)) {
                break;
            }
            BlockState state = log.getDefaultState().with(PillarBlock.AXIS, axis);
            world.setBlockState(pos, state, 2);
            placed++;
        }
        return placed >= 3;
    }
}
