package com.example.ancienttools.item.custom;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;

public class AncientCrystalSwordItem extends SwordItem {
    private static final float SLOWNESS_CHANCE = 0.33f;
    private static final int SLOWNESS_DURATION_TICKS = 60;

    public AncientCrystalSwordItem(ToolMaterial toolMaterial, int attackDamage, float attackSpeed, Settings settings) {
        super(toolMaterial, attackDamage, attackSpeed, settings);
    }

    @Override
    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (!attacker.getWorld().isClient() && target != attacker && attacker.getRandom().nextFloat() < SLOWNESS_CHANCE) {
            target.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, SLOWNESS_DURATION_TICKS, 0), attacker);
        }
        return super.postHit(stack, target, attacker);
    }
}
