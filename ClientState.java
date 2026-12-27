package com.ruhdas.client;

import com.ruhdas.Species;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;

import java.util.ArrayList;
import java.util.List;

/** What the server last told this client. */
public final class ClientState {
    public record Member(Species species, int level, float health) {
    }

    public static final List<Member> PARTY = new ArrayList<>();
    public static int selected;
    public static int out = -1;
    public static boolean selecting;
    public static int selectTicks;
    public static boolean needsStarter;
    public static CompoundTag battle;

    public static void receive(CompoundTag tag) {
        Minecraft minecraft = Minecraft.getInstance();
        String type = tag.getString("t");
        if (type.equals("party")) {
            PARTY.clear();
            ListTag list = tag.getList("party", Tag.TAG_COMPOUND);
            for (int i = 0; i < list.size(); i++) {
                CompoundTag member = list.getCompound(i);
                PARTY.add(new Member(Species.byId(member.getString("s")), member.getInt("lv"), member.getFloat("hp")));
            }
            if (!selecting) {
                selected = Math.max(0, Math.min(tag.getInt("sel"), PARTY.size() - 1));
            }
            out = tag.getInt("out");
            needsStarter = PARTY.isEmpty();
        } else if (type.equals("battle")) {
            battle = tag;
            if (minecraft.screen instanceof BattleScreen screen) {
                screen.refresh();
            } else {
                selecting = false;
                minecraft.setScreen(new BattleScreen());
            }
        } else if (type.equals("end")) {
            battle = null;
            if (minecraft.screen instanceof BattleScreen) {
                minecraft.setScreen(null);
            }
        }
    }

    public static void reset() {
        PARTY.clear();
        selected = 0;
        out = -1;
        selecting = false;
        needsStarter = false;
        battle = null;
    }
}
