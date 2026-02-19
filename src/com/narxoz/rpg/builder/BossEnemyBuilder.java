package com.narxoz.rpg.builder;

import com.narxoz.rpg.combat.Ability;
import com.narxoz.rpg.enemy.DragonBoss;
import com.narxoz.rpg.enemy.Enemy;
import com.narxoz.rpg.loot.LootTable;

import java.util.*;

public class BossEnemyBuilder implements EnemyBuilder {

    private String name;
    private int health;
    private int damage;
    private int defense;
    private int speed;

    private String element;
    private String ai;

    private List<Ability> abilities;
    private LootTable lootTable;

    private Map<Integer, Integer> phases;

    private boolean canFly;
    private boolean hasBreathAttack;
    private int wingspan;

    public BossEnemyBuilder() {
        reset();
    }

    @Override
    public EnemyBuilder reset() {
        name = null;
        health = 0;
        damage = 0;
        defense = 0;
        speed = 0;
        element = "NONE";
        ai = "BASIC";
        abilities = new ArrayList<>();
        lootTable = null;
        phases = new HashMap<>();
        canFly = true;
        hasBreathAttack = true;
        wingspan = 20;
        return this;
    }

    @Override public EnemyBuilder setName(String name) { this.name = name; return this; }
    @Override public EnemyBuilder setHealth(int health) { this.health = health; return this; }
    @Override public EnemyBuilder setDamage(int damage) { this.damage = damage; return this; }
    @Override public EnemyBuilder setDefense(int defense) { this.defense = defense; return this; }
    @Override public EnemyBuilder setSpeed(int speed) { this.speed = speed; return this; }

    @Override public EnemyBuilder setElement(String element) { this.element = element; return this; }
    @Override public EnemyBuilder setAI(String aiBehavior) { this.ai = aiBehavior; return this; }

    @Override
    public EnemyBuilder setAbilities(List<Ability> abilities) {
        this.abilities = new ArrayList<>();
        if (abilities != null) this.abilities.addAll(abilities);
        return this;
    }

    @Override public EnemyBuilder addAbility(Ability ability) { if (ability != null) this.abilities.add(ability); return this; }
    @Override public EnemyBuilder setLootTable(LootTable lootTable) { this.lootTable = lootTable; return this; }

    @Override
    public EnemyBuilder addPhase(int phase, int healthThreshold) {
        this.phases.put(phase, healthThreshold);
        return this;
    }

    public BossEnemyBuilder setCanFly(boolean canFly) { this.canFly = canFly; return this; }
    public BossEnemyBuilder setHasBreathAttack(boolean hasBreathAttack) { this.hasBreathAttack = hasBreathAttack; return this; }
    public BossEnemyBuilder setWingspan(int wingspan) { this.wingspan = wingspan; return this; }

    @Override
    public Enemy build() {
        if (name == null || name.isBlank() || health <= 0) {
            throw new IllegalStateException("Boss enemy must have name and health > 0");
        }

        int p1 = phases.getOrDefault(1, health);
        int p2 = phases.getOrDefault(2, (int)Math.round(health * 0.6));
        int p3 = phases.getOrDefault(3, (int)Math.round(health * 0.3));

        return new DragonBoss(
                name, health, damage, defense, speed, element,
                abilities, p1, p2, p3,
                lootTable, ai,
                canFly, hasBreathAttack, wingspan
        );
    }
}
