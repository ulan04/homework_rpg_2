package com.narxoz.rpg.builder;

import com.narxoz.rpg.enemy.Enemy;
import com.narxoz.rpg.factory.EnemyComponentFactory;

public class EnemyDirector {
    private final EnemyBuilder builder;

    public EnemyDirector(EnemyBuilder builder) {
        this.builder = builder;
    }

    public Enemy createMinion() {
        return builder.reset()
                .setName("Minion Goblin")
                .setHealth(80)
                .setAI("BASIC")
                .build();
    }

    public Enemy createRaidBoss(String name, int hp, EnemyComponentFactory factory) {
        return builder.reset()
                .setName(name)
                .setHealth(hp)
                .setDamage(500)
                .setDefense(200)
                .setSpeed(50)
                .setElement("THEMED")
                .setAbilities(factory.createAbilities())
                .setLootTable(factory.createLootTable())
                .setAI(factory.createAIBehavior())
                .addPhase(1, hp)
                .addPhase(2, (int)Math.round(hp * 0.6))
                .addPhase(3, (int)Math.round(hp * 0.3))
                .build();
    }
}
