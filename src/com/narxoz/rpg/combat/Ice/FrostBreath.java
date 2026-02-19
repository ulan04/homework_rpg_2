package com.narxoz.rpg.combat.Ice;


import com.narxoz.rpg.combat.Ability;
import com.narxoz.rpg.combat.AbilityType;

public class FrostBreath implements Ability {
    @Override public String getName() { return "Frost Breath"; }
    @Override public AbilityType getType() { return AbilityType.DAMAGE; }
    @Override public int getPower() { return 110; }
    @Override public String getDescription() { return "Breathes frost, slowing targets."; }
    @Override public Ability copy() { return new FrostBreath(); }
}

