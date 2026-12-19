package com.paleoworld;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;

public class Paleoworld implements ModInitializer {
    public static final String MOD_ID = "paleoworld";

    public static Feature<DefaultFeatureConfig> VOLCANO;
    public static Feature<DefaultFeatureConfig> FALLEN_LOG;

    @Override
    public void onInitialize() {
        ModBlocks.register();

        VOLCANO = Registry.register(Registries.FEATURE, Identifier.of(MOD_ID, "volcano"),
                new VolcanoFeature(DefaultFeatureConfig.CODEC));
        FALLEN_LOG = Registry.register(Registries.FEATURE, Identifier.of(MOD_ID, "fallen_log"),
                new FallenLogFeature(DefaultFeatureConfig.CODEC));

        ItemGroup group = FabricItemGroup.builder()
                .displayName(Text.translatable("itemGroup.paleoworld"))
                .icon(() -> new ItemStack(ModBlocks.SAPLINGS.get("lepidodendron")))
                .entries((context, entries) -> {
                    for (String s : ModBlocks.SPECIES) {
                        entries.add(ModBlocks.LOGS.get(s));
                        entries.add(ModBlocks.LEAVES.get(s));
                        entries.add(ModBlocks.SAPLINGS.get(s));
                    }
                })
                .build();
        Registry.register(Registries.ITEM_GROUP, Identifier.of(MOD_ID, "main"), group);
    }
}
