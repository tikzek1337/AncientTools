package com.example.ancienttools.entity.custom;

import com.example.ancienttools.item.ModItems;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class AncientMinerEntity extends ZombieEntity {
    public AncientMinerEntity(EntityType<? extends ZombieEntity> entityType, World world) {
        super(entityType, world);
    }

    public static DefaultAttributeContainer.Builder createAncientMinerAttributes() {
        return ZombieEntity.createZombieAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 24.0)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 3.5)
                .add(EntityAttributes.GENERIC_ARMOR, 3.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.22);
    }

    @Override
    protected void initEquipment(net.minecraft.util.math.random.Random random, net.minecraft.world.LocalDifficulty localDifficulty) {
        super.initEquipment(random, localDifficulty);
        equipStack(EquipmentSlot.MAINHAND, new ItemStack(ModItems.ANCIENT_CRYSTAL_PICKAXE));
        equipStack(EquipmentSlot.HEAD, new ItemStack(ModItems.ANCIENT_CRYSTAL_HELMET));
        setEquipmentDropChance(EquipmentSlot.MAINHAND, 0.05f);
        setEquipmentDropChance(EquipmentSlot.HEAD, 0.03f);
    }
}
