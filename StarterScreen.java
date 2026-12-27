package com.ruhdas.client;

import com.ruhdas.Net;
import com.ruhdas.RuhEntity;
import com.ruhdas.Species;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

/** Shown in a new world: pick one of three spirits. */
public class StarterScreen extends Screen {
    private static final int CARD_W = 100;
    private static final int CARD_H = 168;
    private static final int GAP = 6;

    private final List<Species> starters = new ArrayList<>();
    private final List<RuhEntity> models = new ArrayList<>();

    public StarterScreen() {
        super(Component.literal("Ruh arkadaşını seç"));
        for (Species s : Species.values()) {
            if (s.starter) {
                starters.add(s);
                models.add(s.type().create(Minecraft.getInstance().level));
            }
        }
    }

    private int cardX(int i) {
        return (width - (3 * CARD_W + 2 * GAP)) / 2 + i * (CARD_W + GAP);
    }

    private int cardY() {
        return Math.max(26, (height - CARD_H) / 2);
    }

    @Override
    protected void init() {
        for (int i = 0; i < starters.size(); i++) {
            Species s = starters.get(i);
            addRenderableWidget(Button.builder(Component.literal("Seç"), button -> {
                Net.toServer(0, s.ordinal());
                ClientState.needsStarter = false;
                minecraft.setScreen(null);
            }).bounds(cardX(i) + 10, cardY() + CARD_H - 25, CARD_W - 20, 20).build());
        }
    }

    @Override
    public void tick() {
        for (RuhEntity model : models) {
            if (model != null) {
                model.tickCount++;
            }
        }
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        renderBackground(g);
        g.drawCenteredString(font, "Yol arkadaşını seç", width / 2, cardY() - 16, 0xFFFFD45A);
        int y = cardY();
        for (int i = 0; i < starters.size(); i++) {
            Species s = starters.get(i);
            int x = cardX(i);
            boolean hover = mouseX >= x && mouseX < x + CARD_W && mouseY >= y && mouseY < y + CARD_H;
            Gfx.panel(g, x, y, CARD_W, CARD_H, hover ? 0xFFFFFFFF : 0xFF000000 | s.primary.color);
            Gfx.model(g, models.get(i), x + CARD_W / 2, y + 78, 40, (x + CARD_W / 2 - mouseX) * 0.6F);
            g.drawCenteredString(font, s.title, x + CARD_W / 2, y + 86, 0xFFFFFFFF);
            Gfx.element(g, s.primary, x + 8, y + 99, 9);
            g.drawString(font, s.primary.label, x + 19, y + 100, s.primary.color);
            if (s.secondary != null) {
                Gfx.element(g, s.secondary, x + 8, y + 110, 9);
                g.drawString(font, s.secondary.label, x + 19, y + 111, s.secondary.color);
            }
            g.drawCenteredString(font, s.line1, x + CARD_W / 2, y + 123, 0xFFB9B4D0);
            g.drawCenteredString(font, s.line2, x + CARD_W / 2, y + 133, 0xFFB9B4D0);
        }
        super.render(g, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
