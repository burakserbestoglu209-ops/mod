package com.ruhdas.client;

import com.ruhdas.RuhdasMod;
import com.ruhdas.Species;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid = RuhdasMod.ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ClientSetup {
    public static final KeyMapping SELECT =
            new KeyMapping("key.ruhdas.select", GLFW.GLFW_KEY_R, "key.categories.ruhdas");

    @SubscribeEvent
    public static void layers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        for (Species s : Species.values()) {
            event.registerLayerDefinition(RuhRenderer.layer(s), () -> RuhModels.create(s.ordinal()));
        }
    }

    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        for (Species s : Species.values()) {
            event.registerEntityRenderer(s.type(), context -> new RuhRenderer(context, s));
        }
        event.registerEntityRenderer(RuhdasMod.KAPSUL.get(), ThrownItemRenderer::new);
    }

    @SubscribeEvent
    public static void keys(RegisterKeyMappingsEvent event) {
        event.register(SELECT);
    }

    @SubscribeEvent
    public static void overlays(RegisterGuiOverlaysEvent event) {
        event.registerAboveAll("party", PartyHud.OVERLAY);
    }
}
