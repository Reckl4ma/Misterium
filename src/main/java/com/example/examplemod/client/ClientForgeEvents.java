package com.example.examplemod.client;

import com.example.examplemod.MisteriumMod;
import com.example.examplemod.client.player.MisteriumPlayerRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MisteriumMod.MODID, value = Dist.CLIENT)
public class ClientForgeEvents {

    private static MisteriumPlayerRenderer renderer;

    @SubscribeEvent
    public static void onRenderPlayer(RenderPlayerEvent.Pre event) {
        if (renderer == null) {
            EntityRendererProvider.Context context =
                    new EntityRendererProvider.Context(
                            Minecraft.getInstance().getEntityRenderDispatcher(),
                            Minecraft.getInstance().getItemRenderer(),
                            Minecraft.getInstance().getBlockRenderer(),
                            Minecraft.getInstance().getEntityRenderDispatcher().getItemInHandRenderer(),
                            Minecraft.getInstance().getResourceManager(),
                            Minecraft.getInstance().getEntityModels(),
                            Minecraft.getInstance().font
                    );

            renderer = new MisteriumPlayerRenderer(context);
        }

        event.setCanceled(true);

        renderer.render(
                event.getEntity(),
                event.getEntity().getYRot(),
                event.getPartialTick(),
                event.getPoseStack(),
                event.getMultiBufferSource(),
                event.getPackedLight()
        );
    }
}