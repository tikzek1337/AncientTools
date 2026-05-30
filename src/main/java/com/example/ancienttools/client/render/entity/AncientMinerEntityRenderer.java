package com.example.ancienttools.client.render.entity;

import com.example.ancienttools.AncientToolsMod;
import com.example.ancienttools.entity.custom.AncientMinerEntity;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.ZombieEntityRenderer;
import net.minecraft.util.Identifier;

public class AncientMinerEntityRenderer extends ZombieEntityRenderer {
    private static final Identifier TEXTURE = new Identifier(AncientToolsMod.MOD_ID, "textures/entity/ancient_miner.png");

    public AncientMinerEntityRenderer(EntityRendererFactory.Context context) {
        super(context);
    }

    @Override
    public Identifier getTexture(net.minecraft.entity.mob.ZombieEntity zombieEntity) {
        return TEXTURE;
    }
}
