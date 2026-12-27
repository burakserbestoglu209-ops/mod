package com.ruhdas;

import java.util.Locale;

public enum Element {
    NORMAL("Normal", 0xC8C2B4), ATES("Ateş", 0xFF6A2A), SU("Su", 0x3EA2FF), BUZ("Buz", 0x9BE8FF),
    ELEKTRIK("Elektrik", 0xFFDD33), TOPRAK("Toprak", 0xB98A52), DOGA("Doğa", 0x5FCB55), HAVA("Hava", 0xBFD8FF),
    GOLGE("Gölge", 0x9B5CE5), ISIK("Işık", 0xFFF1A0);

    public final String label;
    public final int color;

    Element(String label, int color) {
        this.label = label;
        this.color = color;
    }

    /** Locale.ROOT: a Turkish system locale would otherwise turn I into a dotless i. */
    public String key() {
        return name().toLowerCase(Locale.ROOT);
    }

    private boolean strong(Element d) {
        switch (this) {
            case ATES: return d == DOGA || d == BUZ;
            case SU: return d == ATES || d == TOPRAK;
            case BUZ: return d == DOGA || d == HAVA || d == TOPRAK;
            case ELEKTRIK: return d == SU || d == HAVA;
            case TOPRAK: return d == ATES || d == ELEKTRIK;
            case DOGA: return d == SU || d == TOPRAK;
            case HAVA: return d == DOGA;
            case GOLGE: return d == ISIK;
            case ISIK: return d == GOLGE;
            default: return false;
        }
    }

    public double against(Element defender) {
        if (defender == null) {
            return 1.0D;
        }
        return strong(defender) ? 1.5D : defender.strong(this) ? 0.75D : 1.0D;
    }
}
