package com.example.ancienttools.world;

import com.example.ancienttools.AncientToolsMod;
import com.example.ancienttools.world.feature.AncientMineFeature;
import com.example.ancienttools.world.feature.AncientRuinsFeature;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.PlacedFeature;

public class ModWorldGeneration {
    public static final RegistryKey<PlacedFeature> ANCIENT_CRYSTAL_ORE_PLACED_KEY = RegistryKey.of(
            RegistryKeys.PLACED_FEATURE, new Identifier(AncientToolsMod.MOD_ID, "ancient_crystal_ore"));

    public static final RegistryKey<PlacedFeature> ANCIENT_RUINS_PLACED_KEY = RegistryKey.of(
            RegistryKeys.PLACED_FEATURE, new Identifier(AncientToolsMod.MOD_ID, "ancient_ruins"));

    public static final RegistryKey<PlacedFeature> ANCIENT_MINE_PLACED_KEY = RegistryKey.of(
            RegistryKeys.PLACED_FEATURE, new Identifier(AncientToolsMod.MOD_ID, "ancient_mine"));

    public static final Feature<DefaultFeatureConfig> ANCIENT_RUINS_FEATURE = new AncientRuinsFeature(DefaultFeatureConfig.CODEC);
    public static final Feature<DefaultFeatureConfig> ANCIENT_MINE_FEATURE = new AncientMineFeature(DefaultFeatureConfig.CODEC);

    public static void registerWorldGeneration() {
        Registry.register(Registries.FEATURE, new Identifier(AncientToolsMod.MOD_ID, "ancient_ruins"), ANCIENT_RUINS_FEATURE);
        Registry.register(Registries.FEATURE, new Identifier(AncientToolsMod.MOD_ID, "ancient_mine"), ANCIENT_MINE_FEATURE);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.UNDERGROUND_ORES,
                ANCIENT_CRYSTAL_ORE_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.SURFACE_STRUCTURES,
                ANCIENT_RUINS_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.UNDERGROUND_STRUCTURES,
                ANCIENT_MINE_PLACED_KEY);
        AncientToolsMod.LOGGER.info("Registering Ancient Tools world generation");
    }
}
