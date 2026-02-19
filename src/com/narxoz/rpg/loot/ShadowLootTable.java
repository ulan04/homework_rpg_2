package com.narxoz.rpg.loot;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ShadowLootTable implements LootTable {
    private final List<String> items;
    private final int gold;
    private final int exp;

    public ShadowLootTable() {
        this.items = new ArrayList<>();
        items.add("Shadow Gem");
        items.add("Dark Essence");
        items.add("Shadow Rune");
        this.gold = 520;
        this.exp = 1300;
    }

    private ShadowLootTable(List<String> items, int gold, int exp) {
        this.items = items;
        this.gold = gold;
        this.exp = exp;
    }

    @Override public List<String> getItems() { return Collections.unmodifiableList(items); }
    @Override public int getGoldDrop() { return gold; }
    @Override public int getExperienceDrop() { return exp; }

    @Override public String getLootInfo() {
        return "Items=" + items + ", Gold=" + gold + ", EXP=" + exp;
    }

    @Override public LootTable copy() {
        return new ShadowLootTable(new ArrayList<>(items), gold, exp);
    }
}
