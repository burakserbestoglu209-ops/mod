package com.ruhdas;

import net.minecraft.world.entity.EntityType;

public enum Species {
    KOZKUYRUK("kozkuyruk", "Közkuyruk", Element.ATES, null, 34, 12, 10, 0.8F, 1.0F, 0xEC702E, 0xFFE6B6, true, "Kuyruğunda kor", "taşıyan tilki",
            new Move("Pençe", Element.NORMAL, 40, 100, Move.Kind.MELEE),
            new Move("Kor Püskürt", Element.ATES, 55, 95, Move.Kind.BREATH),
            new Move("Alev Topu", Element.ATES, 70, 85, Move.Kind.PROJECTILE),
            new Move("Ateş Çemberi", Element.ATES, 60, 90, Move.Kind.BURST)),
    DALGACIK("dalgacik", "Dalgacık", Element.SU, Element.BUZ, 38, 10, 11, 0.8F, 0.8F, 0x60C0EC, 0xFF80AC, true, "Neşeli bir su", "semenderi",
            new Move("Su Fışkırt", Element.SU, 55, 95, Move.Kind.BREATH),
            new Move("Köpük Topu", Element.SU, 50, 100, Move.Kind.PROJECTILE),
            new Move("Buz Kırağı", Element.BUZ, 70, 85, Move.Kind.PROJECTILE),
            new Move("Şifalı Dalga", Element.SU, 0, 100, Move.Kind.HEAL)),
    YOSUNSIRT("yosunsirt", "Yosunsırt", Element.DOGA, Element.TOPRAK, 42, 10, 13, 0.9F, 0.9F, 0x92CC68, 0x92683C, true, "Sırtında bahçe", "taşıyan kaplumbağa",
            new Move("Kabuk Darbesi", Element.NORMAL, 45, 100, Move.Kind.MELEE),
            new Move("Yaprak Yeli", Element.DOGA, 55, 95, Move.Kind.BREATH),
            new Move("Kök Patlaması", Element.TOPRAK, 70, 85, Move.Kind.BURST),
            new Move("Fotosentez", Element.DOGA, 0, 100, Move.Kind.HEAL)),
    AYAZDIS("ayazdis", "Ayazdiş", Element.BUZ, null, 34, 12, 10, 0.8F, 1.1F, 0xD4EAFC, 0x709ED6, false, "Buz dişli", "yavru kurt",
            new Move("Isırık", Element.NORMAL, 45, 100, Move.Kind.MELEE),
            new Move("Ayaz Nefesi", Element.BUZ, 55, 95, Move.Kind.BREATH),
            new Move("Buz Mızrağı", Element.BUZ, 70, 85, Move.Kind.PROJECTILE),
            new Move("Tipi", Element.BUZ, 62, 90, Move.Kind.BURST)),
    SIMSEKKULAK("simsekkulak", "Şimşekkulak", Element.ELEKTRIK, null, 30, 13, 9, 0.7F, 1.1F, 0xFFD638, 0x50DCFF, false, "Kulakları", "yıldırım çeker",
            new Move("Zıpla Tekme", Element.NORMAL, 40, 100, Move.Kind.MELEE),
            new Move("Kıvılcım", Element.ELEKTRIK, 50, 100, Move.Kind.PROJECTILE),
            new Move("Yıldırım", Element.ELEKTRIK, 80, 75, Move.Kind.BOLT),
            new Move("Statik Dalga", Element.ELEKTRIK, 60, 90, Move.Kind.BURST)),
    KAYABOYNUZ("kayaboynuz", "Kayaboynuz", Element.TOPRAK, null, 44, 11, 14, 1.0F, 1.1F, 0xB09678, 0xFF7828, false, "Kaya zırhlı", "inatçı koç",
            new Move("Boynuz Vur", Element.TOPRAK, 55, 100, Move.Kind.MELEE),
            new Move("Kaya Fırlat", Element.TOPRAK, 65, 90, Move.Kind.PROJECTILE),
            new Move("Deprem", Element.TOPRAK, 80, 75, Move.Kind.BURST),
            new Move("Taş Kabuk", Element.TOPRAK, 0, 100, Move.Kind.HEAL)),
    BULUTKANAT("bulutkanat", "Bulutkanat", Element.HAVA, Element.ISIK, 32, 12, 10, 0.8F, 1.2F, 0xECF1FF, 0xFFC832, false, "Haleli bulut", "baykuşu",
            new Move("Kanat Vur", Element.HAVA, 45, 100, Move.Kind.MELEE),
            new Move("Rüzgâr Kesiği", Element.HAVA, 55, 95, Move.Kind.PROJECTILE),
            new Move("Hortum", Element.HAVA, 70, 85, Move.Kind.BURST),
            new Move("Gün Işığı", Element.ISIK, 65, 90, Move.Kind.BOLT)),
    GOLGEPATI("golgepati", "Gölgepati", Element.GOLGE, null, 32, 13, 9, 0.7F, 0.9F, 0x563E80, 0xEC5AFF, false, "Gecede parlayan", "sinsi kedi",
            new Move("Gölge Pençe", Element.GOLGE, 55, 100, Move.Kind.MELEE),
            new Move("Karanlık Küre", Element.GOLGE, 65, 90, Move.Kind.PROJECTILE),
            new Move("Kâbus", Element.GOLGE, 78, 80, Move.Kind.BURST),
            new Move("Sinsi Atılış", Element.NORMAL, 40, 100, Move.Kind.MELEE)),
    ISIKBOYNUZ("isikboynuz", "Işıkboynuz", Element.ISIK, Element.DOGA, 36, 11, 11, 0.8F, 1.6F, 0xF0CE98, 0xFFE878, false, "Boynuzu ışık", "saçan geyik",
            new Move("Boynuz Işını", Element.ISIK, 60, 95, Move.Kind.BREATH),
            new Move("Yıldız Tozu", Element.ISIK, 55, 100, Move.Kind.PROJECTILE),
            new Move("Çiçek Dansı", Element.DOGA, 60, 90, Move.Kind.BURST),
            new Move("Şifa Işığı", Element.ISIK, 0, 100, Move.Kind.HEAL)),
    KIZILPUL("kizilpul", "Kızılpul", Element.ATES, Element.ELEKTRIK, 36, 13, 11, 0.9F, 1.1F, 0xDC382E, 0xFFD41E, false, "Şimşek kuyruklu", "yavru ejder",
            new Move("Ejder Nefesi", Element.ATES, 65, 90, Move.Kind.BREATH),
            new Move("Şimşek Kuyruk", Element.ELEKTRIK, 55, 100, Move.Kind.MELEE),
            new Move("Alev Küresi", Element.ATES, 70, 85, Move.Kind.PROJECTILE),
            new Move("Gök Gürültüsü", Element.ELEKTRIK, 80, 75, Move.Kind.BOLT));

    public final String id;
    public final String title;
    public final Element primary;
    public final Element secondary;
    public final int baseHp, attack, defense;
    public final float width, height;
    public final int egg1, egg2;
    public final boolean starter;
    public final String line1, line2;
    public final Move[] moves;

    Species(String id, String title, Element primary, Element secondary, int baseHp, int attack, int defense,
            float width, float height, int egg1, int egg2, boolean starter, String line1, String line2, Move... moves) {
        this.id = id; this.title = title; this.primary = primary; this.secondary = secondary;
        this.baseHp = baseHp; this.attack = attack; this.defense = defense;
        this.width = width; this.height = height; this.egg1 = egg1; this.egg2 = egg2;
        this.starter = starter; this.line1 = line1; this.line2 = line2; this.moves = moves;
    }

    public float maxHp(int level) {
        return baseHp + level * 3;
    }

    public EntityType<RuhEntity> type() {
        return RuhdasMod.TYPES.get(ordinal()).get();
    }

    public static Species byId(String id) {
        for (Species s : values()) {
            if (s.id.equals(id)) {
                return s;
            }
        }
        return KOZKUYRUK;
    }
}
