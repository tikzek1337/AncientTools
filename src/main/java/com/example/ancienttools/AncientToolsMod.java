package com.example.ancienttools;

import com.example.ancienttools.block.ModBlocks;
import com.example.ancienttools.entity.ModEntities;
import com.example.ancienttools.item.ModItemGroups;
import com.example.ancienttools.item.ModItems;
import com.example.ancienttools.world.ModWorldGeneration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.fabricmc.api.ModInitializer;

public class AncientToolsMod implements ModInitializer {
    public static final String MOD_ID = "ancienttools";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModBlocks.registerModBlocks();
        ModEntities.registerModEntities();
        ModItems.registerModItems();
        ModItemGroups.registerItemGroups();
        ModWorldGeneration.registerWorldGeneration();
    }
}
