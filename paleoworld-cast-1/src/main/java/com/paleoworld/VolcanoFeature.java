package com.paleoworld;

import com.mojang.serialization.Codec;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CampfireBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

/**
 * Builds a volcano cone with a lava-filled crater and a smoking signal campfire above it.
 * Radius is limited to 19 blocks so everything stays inside the chunk area a feature may touch.
 */
public class VolcanoFeature extends Feature<DefaultFeatureConfig> {
    private static final int RADIUS = 19;

    public VolcanoFeature(Codec<DefaultFeatureConfig> codec) {
        super(codec);
    }

    @Override
    public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
        StructureWorldAccess world = context.getWorld();
        Random random = context.getRandom();
        BlockPos origin = context.getOrigin();

        int cx = (origin.getX() >> 4 << 4) + 8;
        int cz = (origin.getZ() >> 4 << 4) + 8;
        int baseY = world.getTopY(Heightmap.Type.OCEAN_FLOOR_WG, cx, cz);
        if (baseY < 58) {
            return false;
        }

        int height = 24 + random.nextInt(9);
        int craterDepth = 9;
        double rimR = 6.0;
        double lavaR = 3.5;
        int craterTop = baseY + height - craterDepth;
        BlockPos.Mutable pos = new BlockPos.Mutable();

        for (int dx = -RADIUS; dx <= RADIUS; dx++) {
            for (int dz = -RADIUS; dz <= RADIUS; dz++) {
                double d = Math.sqrt(dx * dx + dz * dz);
                if (d > RADIUS) {
                    continue;
                }
                int x = cx + dx;
                int z = cz + dz;
                int ground = world.getTopY(Heightmap.Type.OCEAN_FLOOR_WG, x, z);

                double profile;
                if (d >= rimR) {
                    double t = (RADIUS - d) / (RADIUS - rimR);
                    profile = height * Math.pow(t, 1.35) + (random.nextDouble() - 0.5) * 1.5;
                } else {
                    profile = height - craterDepth * (1.0 - d / rimR);
                }
                int top = baseY + (int) Math.round(profile);
                boolean lava = d <= lavaR;
                if (lava) {
                    top = craterTop;
                }
                if (top < ground) {
                    continue;
                }

                for (int y = ground; y <= top; y++) {
                    pos.set(x, y, z);
                    BlockState state;
                    if (lava && y >= top - 1) {
                        state = Blocks.LAVA.getDefaultState();
                    } else if (y >= top - 1) {
                        state = surfaceBlock(random);
                    } else {
                        state = random.nextInt(3) == 0 ? Blocks.BLACKSTONE.getDefaultState() : Blocks.BASALT.getDefaultState();
                    }
                    world.setBlockState(pos, state, 2);
                }
            }
        }

        BlockPos fire = new BlockPos(cx, craterTop + 1, cz);
        world.setBlockState(fire, Blocks.CAMPFIRE.getDefaultState().with(CampfireBlock.SIGNAL_FIRE, true), 2);
        return true;
    }

    private static BlockState surfaceBlock(Random random) {
        double r = random.nextDouble();
        if (r < 0.45) {
            return Blocks.BASALT.getDefaultState();
        } else if (r < 0.70) {
            return Blocks.BLACKSTONE.getDefaultState();
        } else if (r < 0.85) {
            return Blocks.TUFF.getDefaultState();
        } else if (r < 0.93) {
            return Blocks.SMOOTH_BASALT.getDefaultState();
        } else if (r < 0.97) {
            return Blocks.COBBLED_DEEPSLATE.getDefaultState();
        }
        return Blocks.MAGMA_BLOCK.getDefaultState();
    }
}
