package com.example.ancienttools.world.feature;

import com.example.ancienttools.AncientToolsMod;
import com.mojang.serialization.Codec;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class AncientRuinsFeature extends Feature<DefaultFeatureConfig> {
    public AncientRuinsFeature(Codec<DefaultFeatureConfig> codec) {
        super(codec);
    }

    @Override
    public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
        StructureWorldAccess world = context.getWorld();
        BlockPos origin = context.getOrigin();
        Random random = context.getRandom();
        BlockPos center = new BlockPos(origin.getX(), origin.getY(), origin.getZ());

        if (!world.getBlockState(center.down()).isSolidBlock(world, center.down())) {
            return false;
        }

        BlockState[] floorStates = {
                Blocks.STONE_BRICKS.getDefaultState(),
                Blocks.CRACKED_STONE_BRICKS.getDefaultState(),
                Blocks.MOSSY_STONE_BRICKS.getDefaultState(),
                Blocks.COBBLESTONE.getDefaultState()
        };

        for (int dx = -3; dx <= 3; dx++) {
            for (int dz = -3; dz <= 3; dz++) {
                if (random.nextFloat() < 0.12f) {
                    continue;
                }
                BlockPos floorPos = center.add(dx, 0, dz);
                set(world, floorPos, floorStates[random.nextInt(floorStates.length)]);
                if ((Math.abs(dx) == 3 || Math.abs(dz) == 3) && random.nextFloat() < 0.65f) {
                    int height = 1 + random.nextInt(3);
                    for (int y = 1; y <= height; y++) {
                        if (random.nextFloat() < 0.25f) {
                            continue;
                        }
                        set(world, floorPos.up(y), floorStates[random.nextInt(floorStates.length)]);
                    }
                }
            }
        }

        for (int i = 0; i < 3; i++) {
            BlockPos orePos = center.add(random.nextBetween(-2, 2), random.nextBoolean() ? 0 : 1, random.nextBetween(-2, 2));
            set(world, orePos, Blocks.AIR.getDefaultState());
            set(world, orePos, com.example.ancienttools.block.ModBlocks.ANCIENT_CRYSTAL_ORE.getDefaultState());
        }

        BlockPos chestPos = center.up();
        set(world, chestPos, Blocks.CHEST.getDefaultState());
        BlockEntity blockEntity = world.getBlockEntity(chestPos);
        if (blockEntity instanceof ChestBlockEntity chestBlockEntity) {
            chestBlockEntity.setLootTable(new Identifier(AncientToolsMod.MOD_ID, "chests/ancient_ruins"), random.nextLong());
        }

        set(world, center.add(2, 1, 0), Blocks.TORCH.getDefaultState());
        set(world, center.add(-2, 1, 1), Blocks.TORCH.getDefaultState());
        return true;
    }

    private static void set(StructureWorldAccess world, BlockPos pos, BlockState state) {
        world.setBlockState(pos, state, Block.NOTIFY_LISTENERS);
    }
}
