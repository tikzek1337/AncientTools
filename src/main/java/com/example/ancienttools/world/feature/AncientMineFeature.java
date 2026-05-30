package com.example.ancienttools.world.feature;

import com.example.ancienttools.block.ModBlocks;
import com.example.ancienttools.entity.ModEntities;
import com.mojang.serialization.Codec;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class AncientMineFeature extends Feature<DefaultFeatureConfig> {
    public AncientMineFeature(Codec<DefaultFeatureConfig> codec) {
        super(codec);
    }

    @Override
    public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
        StructureWorldAccess world = context.getWorld();
        BlockPos origin = context.getOrigin();
        Random random = context.getRandom();
        BlockPos start = new BlockPos(origin.getX(), origin.getY(), origin.getZ());

        if (start.getY() < -24 || start.getY() > 24 || !world.getBlockState(start).isSolidBlock(world, start)) {
            return false;
        }

        BlockPos center = start;
        for (int i = 0; i < 8 && world.getBlockState(center).isSolidBlock(world, center); i++) {
            center = center.up();
        }
        center = center.down();

        BlockState floor = Blocks.COBBLESTONE.getDefaultState();
        BlockState support = Blocks.OAK_FENCE.getDefaultState();

        for (int dx = -5; dx <= 5; dx++) {
            for (int dz = -3; dz <= 3; dz++) {
                for (int dy = 0; dy <= 3; dy++) {
                    BlockPos pos = center.add(dx, dy, dz);
                    if (Math.abs(dz) == 3 && random.nextFloat() < 0.25f) {
                        continue;
                    }
                    set(world, pos, Blocks.AIR.getDefaultState());
                }
                set(world, center.add(dx, -1, dz), random.nextFloat() < 0.2f ? floor : Blocks.STONE.getDefaultState());
            }
        }

        for (int dx = -4; dx <= 4; dx += 4) {
            for (int dz = -2; dz <= 2; dz += 4) {
                for (int dy = 0; dy <= 3; dy++) {
                    set(world, center.add(dx, dy, dz), support);
                }
            }
        }

        for (int x = -5; x <= 5; x++) {
            set(world, center.add(x, 0, 0), Blocks.RAIL.getDefaultState());
        }

        for (int i = 0; i < 8; i++) {
            BlockPos orePos = center.add(random.nextBetween(-5, 5), random.nextBetween(0, 2), random.nextBoolean() ? -3 : 3);
            set(world, orePos, random.nextBoolean()
                    ? ModBlocks.ANCIENT_CRYSTAL_ORE.getDefaultState()
                    : ModBlocks.DEEPSLATE_ANCIENT_CRYSTAL_ORE.getDefaultState());
        }

        for (int i = 0; i < 4; i++) {
            BlockPos webPos = center.add(random.nextBetween(-5, 5), random.nextBetween(1, 3), random.nextBetween(-3, 3));
            set(world, webPos, Blocks.COBWEB.getDefaultState());
        }

        BlockPos chestPos = center.add(random.nextBoolean() ? 4 : -4, 0, random.nextBoolean() ? 2 : -2);
        set(world, chestPos, Blocks.CHEST.getDefaultState());
        BlockEntity blockEntity = world.getBlockEntity(chestPos);
        if (blockEntity instanceof ChestBlockEntity chestBlockEntity) {
            chestBlockEntity.setLootTable(new Identifier("ancienttools", "chests/ancient_mine"), random.nextLong());
        }

        spawnMob(world, center.add(-2, 0, 0), ModEntities.ANCIENT_SKELETON.create(world.toServerWorld()));
        spawnMob(world, center.add(2, 0, 1), ModEntities.ANCIENT_MINER.create(world.toServerWorld()));
        spawnMob(world, center.add(0, 0, -1), random.nextBoolean()
                ? ModEntities.ANCIENT_SKELETON.create(world.toServerWorld())
                : ModEntities.ANCIENT_MINER.create(world.toServerWorld()));

        return true;
    }

    private static void spawnMob(StructureWorldAccess world, BlockPos pos, MobEntity mob) {
        if (mob == null) {
            return;
        }
        mob.refreshPositionAndAngles(pos, 0.0f, 0.0f);
        mob.initialize(world, world.getLocalDifficulty(pos), SpawnReason.STRUCTURE, null, null);
        mob.setPersistent();
        world.spawnEntityAndPassengers(mob);
    }

    private static void set(StructureWorldAccess world, BlockPos pos, BlockState state) {
        world.setBlockState(pos, state, Block.NOTIFY_LISTENERS);
    }
}
