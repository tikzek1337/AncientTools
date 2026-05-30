package com.example.ancienttools.client.render.entity;

import com.example.ancienttools.AncientToolsMod;
import com.example.ancienttools.entity.custom.CrystalCrawlerEntity;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.SilverfishEntityModel;
import net.minecraft.util.Identifier;

public class CrystalCrawlerEntityRenderer extends MobEntityRenderer<CrystalCrawlerEntity, SilverfishEntityModel<CrystalCrawlerEntity>> {
    private static final Identifier TEXTURE = new Identifier(AncientToolsMod.MOD_ID, "textures/entity/crystal_crawler.png");

    public CrystalCrawlerEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new SilverfishEntityModel<>(context.getPart(EntityModelLayers.SILVERFISH)), 0.3f);
    }

    @Override
    public Identifier getTexture(CrystalCrawlerEntity entity) {
        return TEXTURE;
    }
}
