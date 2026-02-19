package com.narxoz.rpg.combat.Ice;

import com.narxoz.rpg.combat.Ability;
import com.narxoz.rpg.combat.AbilityType;

public class IceShield implements Ability {
    @Override public String getName() { return "Ice Shield"; }
    @Override public AbilityType getType() { return AbilityType.DEFENSE; }
    @Override public int getPower() { return 70; }
    @Override public String getDescription() { return "An icy barrier increases defense."; }
    @Override public Ability copy() { return new IceShield(); }
}
