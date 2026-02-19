package com.narxoz.rpg.combat.Fire;

import com.narxoz.rpg.combat.Ability;
import com.narxoz.rpg.combat.AbilityType;

public class FireShield implements Ability {
    @Override public String getName() { return "Fire Shield"; }
    @Override public AbilityType getType() { return AbilityType.DEFENSE; }
    @Override public int getPower() { return 60; }
    @Override public String getDescription() { return "A blazing shield reduces incoming damage."; }
    @Override public Ability copy() { return new FireShield(); }
}
