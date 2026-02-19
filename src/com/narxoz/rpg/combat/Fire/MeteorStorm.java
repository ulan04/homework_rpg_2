package com.narxoz.rpg.combat.Fire;

import com.narxoz.rpg.combat.Ability;
import com.narxoz.rpg.combat.AbilityType;

public class MeteorStorm implements Ability {
    @Override public String getName() { return "Meteor Storm"; }
    @Override public AbilityType getType() { return AbilityType.ULTIMATE; }
    @Override public int getPower() { return 250; }
    @Override public String getDescription() { return "Calls down meteors on the battlefield."; }
    @Override public Ability copy() { return new MeteorStorm(); }
}
