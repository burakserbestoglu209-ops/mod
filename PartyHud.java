package com.ruhdas.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;

/** The team list on the right edge of the screen. */
public final class PartyHud {
    public static final IGuiOverlay OVERLAY = (gui, g, partialTick, width, height) -> {
        Minecraft minecraft = Minecraft.getInstance();
        int size = ClientState.PARTY.size();
        if (size == 0 || minecraft.options.hideGui || minecraft.screen instanceof BattleScreen) {
            return;
        }
        Font font = minecraft.font;
        int rows = Math.min(size, 5);
        int first = Math.max(0, Math.min(ClientState.selected - 2, size - rows));
        int w = 122;
        int x = width - w - 4;
        int y = height / 2 - rows * 33 / 2;
        if (ClientState.selecting) {
            g.drawString(font, "↑↓ seç  ·  R fırlat/al", x + 4, y - 11, 0xFFFFD45A);
        }
        for (int i = first; i < first + rows; i++) {
            ClientState.Member member = ClientState.PARTY.get(i);
            boolean chosen = i == ClientState.selected;
            int left = ClientState.selecting && chosen ? x - 8 : x;
            float max = member.species().maxHp(member.level());
            Gfx.panel(g, left, y, w, 31, chosen ? 0xFFFFD45A : 0xFF4C4668);
            Gfx.portrait(g, member.species(), left + 3, y + 3, 25);
            g.drawString(font, member.species().title, left + 31, y + 3, i == ClientState.out ? 0xFF7CF29A : 0xFFFFFFFF);
            Gfx.healthBar(g, left + 31, y + 15, 60, member.health(), max);
            g.drawString(font, "Sv." + member.level(), left + 31, y + 21, 0xFFB9B4D0);
            g.drawString(font, member.health() <= 0.0F ? "Baygın" : (int) member.health() + "/" + (int) max,
                    left + 66, y + 21, member.health() <= 0.0F ? 0xFFE8483C : 0xFFB9B4D0);
            Gfx.element(g, member.species().primary, left + 95, y + 13, 11);
            if (member.species().secondary != null) {
                Gfx.element(g, member.species().secondary, left + 108, y + 13, 11);
            }
            y += 33;
        }
    };
}
