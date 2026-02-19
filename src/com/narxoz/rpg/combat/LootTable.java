package com.narxoz.rpg.combat;


import java.util.List;

/**
 * LootTable must be deep-copyable for Prototype.
 */
public interface LootTable {
    List<String> getItems();
    int getGoldDrop();
    int getExperienceDrop();

    String getLootInfo();

    LootTable copy();
}
