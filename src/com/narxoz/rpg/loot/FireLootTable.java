package com.narxoz.rpg.loot;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FireLootTable implements LootTable {
    private final List<String> items;
    private final int gold;
    private final int exp;

    public FireLootTable() {
        this.items = new ArrayList<>();
        items.add("Fire Gem");
        items.add("Dragon Scale");
        items.add("Flame Rune");
        this.gold = 500;
        this.exp = 1200;
    }

    private FireLootTable(List<String> items, int gold, int exp) {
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
        return new FireLootTable(new ArrayList<>(items), gold, exp);
    }
}
