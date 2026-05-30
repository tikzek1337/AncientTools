package com.example.ancienttools.block;

import com.example.ancienttools.AncientToolsMod;

import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.ExperienceDroppingBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.UniformIntProvider;

public class ModBlocks {
    public static final Block ANCIENT_CRYSTAL_ORE = registerBlock("ancient_crystal_ore",
            new ExperienceDroppingBlock(FabricBlockSettings.copyOf(Blocks.STONE).strength(3.5f, 3.0f).requiresTool(),
                    UniformIntProvider.create(2, 5)));

    public static final Block DEEPSLATE_ANCIENT_CRYSTAL_ORE = registerBlock("deepslate_ancient_crystal_ore",
            new ExperienceDroppingBlock(FabricBlockSettings.copyOf(Blocks.DEEPSLATE).strength(4.5f, 3.0f).requiresTool(),
                    UniformIntProvider.create(3, 6)));

    private static Block registerBlock(String name, Block block) {
        Registry.register(Registries.ITEM, new Identifier(AncientToolsMod.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
        return Registry.register(Registries.BLOCK, new Identifier(AncientToolsMod.MOD_ID, name), block);
    }

    public static void registerModBlocks() {
        AncientToolsMod.LOGGER.info("Registering Ancient Tools blocks");
    }
}
