package com.example.ancienttools.item;

import java.util.EnumMap;
import java.util.function.Supplier;

import com.example.ancienttools.AncientToolsMod;

import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

public enum ModArmorMaterials implements ArmorMaterial {
    ANCIENT_CRYSTAL("ancient_crystal", 35, 18, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND, 2.5f, 0.05f,
            () -> Ingredient.ofItems(ModItems.ANCIENT_CRYSTAL));

    private final String name;
    private final int durabilityMultiplier;
    private final int enchantability;
    private final SoundEvent equipSound;
    private final float toughness;
    private final float knockbackResistance;
    private final Supplier<Ingredient> repairIngredient;
    private final EnumMap<ArmorItem.Type, Integer> protectionAmounts = new EnumMap<>(ArmorItem.Type.class);
    private final EnumMap<ArmorItem.Type, Integer> baseDurability = new EnumMap<>(ArmorItem.Type.class);

    ModArmorMaterials(String name, int durabilityMultiplier, int enchantability, SoundEvent equipSound,
                      float toughness, float knockbackResistance, Supplier<Ingredient> repairIngredient) {
        this.name = name;
        this.durabilityMultiplier = durabilityMultiplier;
        this.enchantability = enchantability;
        this.equipSound = equipSound;
        this.toughness = toughness;
        this.knockbackResistance = knockbackResistance;
        this.repairIngredient = repairIngredient;
        baseDurability.put(ArmorItem.Type.BOOTS, 13);
        baseDurability.put(ArmorItem.Type.LEGGINGS, 15);
        baseDurability.put(ArmorItem.Type.CHESTPLATE, 16);
        baseDurability.put(ArmorItem.Type.HELMET, 11);
        protectionAmounts.put(ArmorItem.Type.HELMET, 3);
        protectionAmounts.put(ArmorItem.Type.CHESTPLATE, 8);
        protectionAmounts.put(ArmorItem.Type.LEGGINGS, 6);
        protectionAmounts.put(ArmorItem.Type.BOOTS, 3);
    }

    @Override
    public int getDurability(ArmorItem.Type type) {
        return baseDurability.get(type) * durabilityMultiplier;
    }

    @Override
    public int getProtection(ArmorItem.Type type) {
        return protectionAmounts.get(type);
    }

    @Override
    public int getEnchantability() {
        return enchantability;
    }

    @Override
    public SoundEvent getEquipSound() {
        return equipSound;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return repairIngredient.get();
    }

    @Override
    public String getName() {
        return AncientToolsMod.MOD_ID + ":" + name;
    }

    @Override
    public float getToughness() {
        return toughness;
    }

    @Override
    public float getKnockbackResistance() {
        return knockbackResistance;
    }
}
