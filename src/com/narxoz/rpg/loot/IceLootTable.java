package com.narxoz.rpg.loot;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class IceLootTable implements LootTable {
    private final List<String> items;
    private final int gold;
    private final int exp;

    public IceLootTable() {
        this.items = new ArrayList<>();
        items.add("Ice Gem");
        items.add("Frost Scale");
        items.add("Ice Rune");
        this.gold = 480;
        this.exp = 1150;
    }

    private IceLootTable(List<String> items, int gold, int exp) {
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
        return new IceLootTable(new ArrayList<>(items), gold, exp);
    }
}
