package com.paleoworld;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.LeavesBlock;
import net.minecraft.block.MapColor;
import net.minecraft.block.PillarBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.ConfiguredFeature;

public final class ModBlocks {
    public static final String[] SPECIES = {"lepidodendron", "sigillaria", "tree_fern", "cycad", "araucaria"};

    public static final Map<String, Block> LOGS = new LinkedHashMap<>();
    public static final Map<String, Block> LEAVES = new LinkedHashMap<>();
    public static final Map<String, Block> SAPLINGS = new LinkedHashMap<>();
    public static final List<Block> LOG_LIST = new ArrayList<>();

    private ModBlocks() {
    }

    public static void register() {
        for (String s : SPECIES) {
            Block log = registerBlock(s + "_log", new PillarBlock(AbstractBlock.Settings.create()
                    .mapColor(MapColor.BROWN)
                    .strength(2.0f)
                    .sounds(BlockSoundGroup.WOOD)));

            Block leaves = registerBlock(s + "_leaves", new LeavesBlock(AbstractBlock.Settings.create()
                    .mapColor(MapColor.GREEN)
                    .strength(0.2f)
                    .ticksRandomly()
                    .sounds(BlockSoundGroup.GRASS)
                    .nonOpaque()
                    .allowsSpawning((state, world, pos, type) -> false)
                    .suffocates((state, world, pos) -> false)
                    .blockVision((state, world, pos) -> false)));

            RegistryKey<ConfiguredFeature<?, ?>> key =
                    RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(Paleoworld.MOD_ID, s));
            Block sapling = registerBlock(s + "_sapling", new PaleoSaplingBlock(key, AbstractBlock.Settings.create()
                    .mapColor(MapColor.DARK_GREEN)
                    .noCollision()
                    .ticksRandomly()
                    .breakInstantly()
                    .sounds(BlockSoundGroup.GRASS)));

            LOGS.put(s, log);
            LEAVES.put(s, leaves);
            SAPLINGS.put(s, sapling);
            LOG_LIST.add(log);
        }
    }

    private static Block registerBlock(String name, Block block) {
        Identifier id = Identifier.of(Paleoworld.MOD_ID, name);
        Registry.register(Registries.BLOCK, id, block);
        Registry.register(Registries.ITEM, id, new BlockItem(block, new Item.Settings()));
        return block;
    }
}
