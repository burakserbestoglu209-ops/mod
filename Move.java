package com.ruhdas;

public record Move(String name, Element element, int power, int accuracy, Kind kind) {
    public enum Kind { MELEE, BREATH, PROJECTILE, BOLT, BURST, HEAL }
}
