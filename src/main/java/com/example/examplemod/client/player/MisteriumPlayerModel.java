package com.example.examplemod.client.player;

import com.example.examplemod.MisteriumMod;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.animatable.GeoReplacedEntity;
import software.bernie.geckolib.model.GeoModel;

public class MisteriumPlayerModel extends GeoModel<GeoReplacedEntity> {
    @Override
    public ResourceLocation getModelResource(GeoReplacedEntity animatable) {
        return new ResourceLocation(MisteriumMod.MODID, "geo/player_model.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(GeoReplacedEntity animatable) {
        return new ResourceLocation(MisteriumMod.MODID, "textures/player_texture.png");
    }

    @Override
    public ResourceLocation getAnimationResource(GeoReplacedEntity animatable) {
        return new ResourceLocation(MisteriumMod.MODID, "animations/player_model.animation.json");
    }
}