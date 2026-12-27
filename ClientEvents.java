package com.ruhdas.client;

import com.ruhdas.Net;
import com.ruhdas.RuhdasMod;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid = RuhdasMod.ID, value = Dist.CLIENT)
public class ClientEvents {
    @SubscribeEvent
    public static void tick(TickEvent.ClientTickEvent event) {
        Minecraft minecraft = Minecraft.getInstance();
        if (event.phase != TickEvent.Phase.END || minecraft.player == null) {
            return;
        }
        while (ClientSetup.SELECT.consumeClick()) {
            if (ClientState.PARTY.isEmpty()) {
                continue;
            }
            if (ClientState.selecting) {
                Net.toServer(1, ClientState.selected);
            }
            ClientState.selecting = !ClientState.selecting;
            ClientState.selectTicks = 120;
        }
        if (ClientState.selecting && (minecraft.screen != null || --ClientState.selectTicks <= 0)) {
            ClientState.selecting = false;
        }
        if (minecraft.screen == null && ClientState.needsStarter) {
            minecraft.setScreen(new StarterScreen());
        }
    }

    @SubscribeEvent
    public static void key(InputEvent.Key event) {
        int size = ClientState.PARTY.size();
        if (!ClientState.selecting || size == 0 || event.getAction() == GLFW.GLFW_RELEASE
                || Minecraft.getInstance().screen != null) {
            return;
        }
        if (event.getKey() == GLFW.GLFW_KEY_UP) {
            ClientState.selected = (ClientState.selected + size - 1) % size;
            ClientState.selectTicks = 120;
        } else if (event.getKey() == GLFW.GLFW_KEY_DOWN) {
            ClientState.selected = (ClientState.selected + 1) % size;
            ClientState.selectTicks = 120;
        }
    }

    @SubscribeEvent
    public static void leave(ClientPlayerNetworkEvent.LoggingOut event) {
        ClientState.reset();
    }
}
