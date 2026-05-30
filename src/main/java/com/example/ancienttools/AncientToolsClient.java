package com.example.ancienttools;

import com.example.ancienttools.client.render.entity.AncientMinerEntityRenderer;
import com.example.ancienttools.client.render.entity.AncientSkeletonEntityRenderer;
import com.example.ancienttools.entity.ModEntities;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class AncientToolsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.ANCIENT_SKELETON, AncientSkeletonEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.ANCIENT_MINER, AncientMinerEntityRenderer::new);
    }
}
