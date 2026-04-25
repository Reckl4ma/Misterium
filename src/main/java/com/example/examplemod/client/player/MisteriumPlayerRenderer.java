package com.example.examplemod.client.player;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoReplacedEntityRenderer;

public class MisteriumPlayerRenderer extends GeoReplacedEntityRenderer {
    public MisteriumPlayerRenderer(EntityRendererProvider.Context context) {
        super(context, new MisteriumPlayerModel(), new MisteriumReplacedPlayer());
    }
}