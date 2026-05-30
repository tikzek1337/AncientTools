package com.example.ancienttools.client.render.entity;

import com.example.ancienttools.AncientToolsMod;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.SkeletonEntityRenderer;
import net.minecraft.entity.mob.AbstractSkeletonEntity;
import net.minecraft.util.Identifier;

public class AncientSkeletonEntityRenderer extends SkeletonEntityRenderer {
    private static final Identifier TEXTURE = new Identifier(AncientToolsMod.MOD_ID, "textures/entity/ancient_skeleton.png");

    public AncientSkeletonEntityRenderer(EntityRendererFactory.Context context) {
        super(context);
    }

    @Override
    public Identifier getTexture(AbstractSkeletonEntity abstractSkeletonEntity) {
        return TEXTURE;
    }
}
