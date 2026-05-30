package com.example.ancienttools.item;

import com.example.ancienttools.AncientToolsMod;
import com.example.ancienttools.block.ModBlocks;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final ItemGroup ANCIENT_TOOLS_GROUP = Registry.register(Registries.ITEM_GROUP,
            new Identifier(AncientToolsMod.MOD_ID, "ancient_tools"),
            FabricItemGroup.builder()
                    .displayName(Text.translatable("itemGroup.ancienttools.ancient_tools"))
                    .icon(() -> new ItemStack(ModItems.ANCIENT_CRYSTAL))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.ANCIENT_CRYSTAL);
                        entries.add(ModBlocks.ANCIENT_CRYSTAL_ORE);
                        entries.add(ModBlocks.DEEPSLATE_ANCIENT_CRYSTAL_ORE);
                        entries.add(ModItems.ANCIENT_CRYSTAL_SWORD);
                        entries.add(ModItems.ANCIENT_CRYSTAL_PICKAXE);
                        entries.add(ModItems.ANCIENT_CRYSTAL_AXE);
                        entries.add(ModItems.ANCIENT_CRYSTAL_SHOVEL);
                        entries.add(ModItems.ANCIENT_CRYSTAL_HOE);
                        entries.add(ModItems.ANCIENT_CRYSTAL_HELMET);
                        entries.add(ModItems.ANCIENT_CRYSTAL_CHESTPLATE);
                        entries.add(ModItems.ANCIENT_CRYSTAL_LEGGINGS);
                        entries.add(ModItems.ANCIENT_CRYSTAL_BOOTS);
                        entries.add(ModItems.ANCIENT_SKELETON_SPAWN_EGG);
                        entries.add(ModItems.ANCIENT_MINER_SPAWN_EGG);
                    })
                    .build());

    public static void registerItemGroups() {
        AncientToolsMod.LOGGER.info("Registering Ancient Tools item group");
    }
}
