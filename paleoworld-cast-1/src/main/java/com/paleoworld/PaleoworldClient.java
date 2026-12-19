package com.paleoworld;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.render.RenderLayer;

public class PaleoworldClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        for (String s : ModBlocks.SPECIES) {
            BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.LEAVES.get(s), RenderLayer.getCutoutMipped());
            BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.SAPLINGS.get(s), RenderLayer.getCutout());
        }
    }
}
