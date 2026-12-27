package com.ruhdas.client;

import com.ruhdas.Move;
import com.ruhdas.Net;
import com.ruhdas.RuhEntity;
import com.ruhdas.Species;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;

/** Fight / throw capsule / run, with a second page for the four moves. */
public class BattleScreen extends Screen {
    private static final int PANEL_W = 310;
    private static final int PANEL_H = 80;

    private boolean movePage;
    private RuhEntity mine;
    private RuhEntity wild;

    public BattleScreen() {
        super(Component.literal("Savaş"));
    }

    private int panelX() {
        return (width - PANEL_W) / 2;
    }

    private int panelY() {
        return height - PANEL_H - 6;
    }

    public void refresh() {
        if (ClientState.battle != null && !ClientState.battle.getBoolean("wait")) {
            movePage = false;
        }
        rebuildWidgets();
    }

    private void button(Component text, int x, int y, int w, boolean active, Runnable action) {
        Button button = Button.builder(text, b -> action.run()).bounds(x, y, w, 20).build();
        button.active = active;
        addRenderableWidget(button);
    }

    @Override
    protected void init() {
        CompoundTag battle = ClientState.battle;
        if (battle == null) {
            return;
        }
        if (mine == null) {
            mine = species(battle.getCompound("m")).type().create(Minecraft.getInstance().level);
            wild = species(battle.getCompound("w")).type().create(Minecraft.getInstance().level);
        }
        boolean wait = battle.getBoolean("wait");
        int x = panelX();
        int y = panelY();
        if (!movePage) {
            button(Component.literal("⚔ Savaş"), x + 8, y + 42, 94, wait, () -> {
                movePage = true;
                rebuildWidgets();
            });
            button(Component.literal("◉ Kapsül At"), x + 108, y + 42, 94, wait, () -> Net.toServer(3, 0));
            button(Component.literal("Kaç"), x + 208, y + 42, 94, true, () -> Net.toServer(4, 0));
        } else {
            Move[] moves = species(battle.getCompound("m")).moves;
            for (int i = 0; i < moves.length; i++) {
                int index = i;
                Move move = moves[i];
                String label = move.name() + (move.power() > 0 ? "  " + move.power() : "  +can");
                button(Component.literal(label).withStyle(style -> style.withColor(move.element().color)),
                        x + 8 + (i % 2) * 124, y + 30 + (i / 2) * 23, 120, wait, () -> {
                            movePage = false;
                            Net.toServer(2, index);
                        });
            }
            button(Component.literal("Geri"), x + 258, y + 41, 44, true, () -> {
                movePage = false;
                rebuildWidgets();
            });
        }
    }

    private static Species species(CompoundTag side) {
        return Species.byId(side.getString("s"));
    }

    private void card(GuiGraphics g, CompoundTag side, int x, int y) {
        Species s = species(side);
        float health = side.getFloat("hp");
        float max = side.getFloat("max");
        Gfx.panel(g, x, y, 150, 50, 0xFF000000 | s.primary.color);
        Gfx.portrait(g, s, x + 4, y + 4, 24);
        g.drawString(font, s.title, x + 32, y + 5, 0xFFFFFFFF);
        g.drawString(font, "Seviye " + side.getInt("lv"), x + 32, y + 16, 0xFFFFD45A);
        Gfx.healthBar(g, x + 6, y + 30, 92, health, max);
        g.drawString(font, (int) Math.ceil(health) + "/" + (int) max, x + 103, y + 28, 0xFFFFFFFF);
        Gfx.elements(g, font, s, x + 6, y + 38);
    }

    @Override
    public void tick() {
        if (mine != null) {
            mine.tickCount++;
            wild.tickCount++;
        }
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        CompoundTag battle = ClientState.battle;
        if (battle == null) {
            return;
        }
        int x = panelX();
        int y = panelY();
        card(g, battle.getCompound("m"), x, 6);
        card(g, battle.getCompound("w"), x + PANEL_W - 150, 6);
        Gfx.model(g, mine, x + 34, y - 6, 34, -60.0F);
        Gfx.model(g, wild, x + PANEL_W - 34, y - 6, 34, 60.0F);
        Gfx.panel(g, x, y, PANEL_W, PANEL_H, 0xFFFFD45A);
        g.drawCenteredString(font, battle.getString("msg"), width / 2, y + 7, 0xFFFFFFFF);
        g.drawCenteredString(font, battle.getString("detail"), width / 2, y + 18, 0xFFFFD45A);
        super.render(g, mouseX, mouseY, partialTick);
    }

    /** Only the player closes the screen this way (Esc), which counts as running away. */
    @Override
    public void onClose() {
        Net.toServer(4, 0);
        super.onClose();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
