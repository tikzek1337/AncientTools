package com.example.ancienttools.item;

import com.example.ancienttools.AncientToolsMod;
import com.example.ancienttools.entity.ModEntities;
import com.example.ancienttools.item.custom.AncientCrystalSwordItem;

import net.minecraft.item.ArmorItem;
import net.minecraft.item.AxeItem;
import net.minecraft.item.HoeItem;
import net.minecraft.item.Item;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.ShovelItem;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item ANCIENT_CRYSTAL = registerItem("ancient_crystal", new Item(new Item.Settings()));

    public static final Item ANCIENT_CRYSTAL_SWORD = registerItem("ancient_crystal_sword",
            new AncientCrystalSwordItem(ModToolMaterials.ANCIENT_CRYSTAL, 4, -2.4f, new Item.Settings()));
    public static final Item ANCIENT_CRYSTAL_PICKAXE = registerItem("ancient_crystal_pickaxe",
            new PickaxeItem(ModToolMaterials.ANCIENT_CRYSTAL, 1, -2.8f, new Item.Settings()));
    public static final Item ANCIENT_CRYSTAL_AXE = registerItem("ancient_crystal_axe",
            new AxeItem(ModToolMaterials.ANCIENT_CRYSTAL, 5.5f, -3.1f, new Item.Settings()));
    public static final Item ANCIENT_CRYSTAL_SHOVEL = registerItem("ancient_crystal_shovel",
            new ShovelItem(ModToolMaterials.ANCIENT_CRYSTAL, 1.5f, -3.0f, new Item.Settings()));
    public static final Item ANCIENT_CRYSTAL_HOE = registerItem("ancient_crystal_hoe",
            new HoeItem(ModToolMaterials.ANCIENT_CRYSTAL, -2, -1.0f, new Item.Settings()));

    public static final Item ANCIENT_CRYSTAL_HELMET = registerItem("ancient_crystal_helmet",
            new ArmorItem(ModArmorMaterials.ANCIENT_CRYSTAL, ArmorItem.Type.HELMET, new Item.Settings()));
    public static final Item ANCIENT_CRYSTAL_CHESTPLATE = registerItem("ancient_crystal_chestplate",
            new ArmorItem(ModArmorMaterials.ANCIENT_CRYSTAL, ArmorItem.Type.CHESTPLATE, new Item.Settings()));
    public static final Item ANCIENT_CRYSTAL_LEGGINGS = registerItem("ancient_crystal_leggings",
            new ArmorItem(ModArmorMaterials.ANCIENT_CRYSTAL, ArmorItem.Type.LEGGINGS, new Item.Settings()));
    public static final Item ANCIENT_CRYSTAL_BOOTS = registerItem("ancient_crystal_boots",
            new ArmorItem(ModArmorMaterials.ANCIENT_CRYSTAL, ArmorItem.Type.BOOTS, new Item.Settings()));
    public static final Item ANCIENT_SKELETON_SPAWN_EGG = registerItem("ancient_skeleton_spawn_egg",
            new SpawnEggItem(ModEntities.ANCIENT_SKELETON, 0x6b6a63, 0x5fd3e5, new Item.Settings()));
    public static final Item ANCIENT_MINER_SPAWN_EGG = registerItem("ancient_miner_spawn_egg",
            new SpawnEggItem(ModEntities.ANCIENT_MINER, 0x4f504d, 0x5fd3e5, new Item.Settings()));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(AncientToolsMod.MOD_ID, name), item);
    }

    public static void registerModItems() {
        AncientToolsMod.LOGGER.info("Registering Ancient Tools items");
    }
}
