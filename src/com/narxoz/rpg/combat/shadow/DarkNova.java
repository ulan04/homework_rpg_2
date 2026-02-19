package com.narxoz.rpg.combat.shadow;

import com.narxoz.rpg.combat.Ability;
import com.narxoz.rpg.combat.AbilityType;

public class DarkNova implements Ability {
    @Override public String getName() { return "Dark Nova"; }
    @Override public AbilityType getType() { return AbilityType.ULTIMATE; }
    @Override public int getPower() { return 230; }
    @Override public String getDescription() { return "Releases a wave of dark energy."; }
    @Override public Ability copy() { return new DarkNova(); }
}
