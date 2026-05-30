package com.example.ancienttools.entity;

import com.example.ancienttools.AncientToolsMod;
import com.example.ancienttools.entity.custom.AncientMinerEntity;
import com.example.ancienttools.entity.custom.AncientSkeletonEntity;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModEntities {
    public static final EntityType<AncientSkeletonEntity> ANCIENT_SKELETON = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AncientToolsMod.MOD_ID, "ancient_skeleton"),
            EntityType.Builder.create(AncientSkeletonEntity::new, SpawnGroup.MONSTER)
                    .setDimensions(0.6f, 1.99f)
                    .maxTrackingRange(8)
                    .build("ancient_skeleton"));

    public static final EntityType<AncientMinerEntity> ANCIENT_MINER = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(AncientToolsMod.MOD_ID, "ancient_miner"),
            EntityType.Builder.create(AncientMinerEntity::new, SpawnGroup.MONSTER)
                    .setDimensions(0.6f, 1.95f)
                    .maxTrackingRange(8)
                    .build("ancient_miner"));

    public static void registerModEntities() {
        FabricDefaultAttributeRegistry.register(ANCIENT_SKELETON, AncientSkeletonEntity.createAncientSkeletonAttributes());
        FabricDefaultAttributeRegistry.register(ANCIENT_MINER, AncientMinerEntity.createAncientMinerAttributes());
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ANCIENT_SKELETON, 6, 1, 2);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ANCIENT_MINER, 5, 1, 2);
        AncientToolsMod.LOGGER.info("Registering Ancient Tools entities");
    }
}
