package com.narxoz.rpg.combat.Ice;

import com.narxoz.rpg.combat.Ability;
import com.narxoz.rpg.combat.AbilityType;

public class Blizzard implements Ability {
    @Override public String getName() { return "Blizzard"; }
    @Override public AbilityType getType() { return AbilityType.ULTIMATE; }
    @Override public int getPower() { return 220; }
    @Override public String getDescription() { return "A freezing storm damages all enemies."; }
    @Override public Ability copy() { return new Blizzard(); }
}
