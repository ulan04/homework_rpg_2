package com.narxoz.rpg.combat.shadow;

import com.narxoz.rpg.combat.Ability;
import com.narxoz.rpg.combat.AbilityType;

public class Vanish implements Ability {
    @Override public String getName() { return "Vanish"; }
    @Override public AbilityType getType() { return AbilityType.BUFF; }
    @Override public int getPower() { return 0; }
    @Override public String getDescription() { return "Disappears briefly, repositioning tactically."; }
    @Override public Ability copy() { return new Vanish(); }
}
