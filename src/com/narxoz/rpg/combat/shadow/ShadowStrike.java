package com.narxoz.rpg.combat.shadow;

import com.narxoz.rpg.combat.Ability;
import com.narxoz.rpg.combat.AbilityType;

public class ShadowStrike implements Ability {
    @Override public String getName() { return "Shadow Strike"; }
    @Override public AbilityType getType() { return AbilityType.DAMAGE; }
    @Override public int getPower() { return 105; }
    @Override public String getDescription() { return "A quick strike from the shadows."; }
    @Override public Ability copy() { return new ShadowStrike(); }
}
