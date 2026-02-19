package com.narxoz.rpg.combat.Fire;

import com.narxoz.rpg.combat.Ability;
import com.narxoz.rpg.combat.AbilityType;

public class FlameBreath implements Ability {
    @Override public String getName() { return "Flame Breath"; }
    @Override public AbilityType getType() { return AbilityType.DAMAGE; }
    @Override public int getPower() { return 120; }
    @Override public String getDescription() { return "Breathes fire in a cone, burning enemies."; }
    @Override public Ability copy() { return new FlameBreath(); }
}
