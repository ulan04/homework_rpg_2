package com.narxoz.rpg;

import com.narxoz.rpg.builder.BasicEnemyBuilder;
import com.narxoz.rpg.builder.BossEnemyBuilder;
import com.narxoz.rpg.builder.EnemyDirector;
import com.narxoz.rpg.enemy.Enemy;
import com.narxoz.rpg.factory.*;
import com.narxoz.rpg.prototype.EnemyRegistry;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== RPG Enemy System - Creational Patterns Capstone ===\n");

        System.out.println("============================================");
        System.out.println("PART 1: ABSTRACT FACTORY - Themed Components");
        System.out.println("============================================\n");

        EnemyComponentFactory fireFactory = new FireComponentFactory();
        EnemyComponentFactory iceFactory = new IceComponentFactory();
        EnemyComponentFactory shadowFactory = new ShadowComponentFactory();

        System.out.println("[Fire] abilities=" + fireFactory.createAbilities().size()
                + ", loot=" + fireFactory.createLootTable().getLootInfo()
                + ", ai=" + fireFactory.createAIBehavior());
        System.out.println("[Ice] abilities=" + iceFactory.createAbilities().size()
                + ", loot=" + iceFactory.createLootTable().getLootInfo()
                + ", ai=" + iceFactory.createAIBehavior());
        System.out.println("[Shadow] abilities=" + shadowFactory.createAbilities().size()
                + ", loot=" + shadowFactory.createLootTable().getLootInfo()
                + ", ai=" + shadowFactory.createAIBehavior());
        System.out.println();

        System.out.println("============================================");
        System.out.println("PART 2: BUILDER - Complex Enemy Construction");
        System.out.println("============================================\n");

        Enemy fireDragon = new BossEnemyBuilder()
                .setName("Ancient Fire Dragon")
                .setHealth(50000)
                .setDamage(500)
                .setDefense(200)
                .setSpeed(50)
                .setElement("FIRE")
                .setAbilities(fireFactory.createAbilities())
                .setLootTable(fireFactory.createLootTable())
                .setAI(fireFactory.createAIBehavior())
                .addPhase(1, 50000)
                .addPhase(2, 30000)
                .addPhase(3, 15000)
                .build();

        fireDragon.displayInfo();

        Enemy minion = new BasicEnemyBuilder()
                .setName("Cave Goblin")
                .setHealth(100)
                .setAI("BASIC")
                .build();

        minion.displayInfo();

        EnemyDirector director = new EnemyDirector(new BossEnemyBuilder());
        Enemy raidBoss = director.createRaidBoss("Raid Shadow Dragon", 60000, shadowFactory);
        raidBoss.setElement("SHADOW");
        raidBoss.displayInfo();

        System.out.println("============================================");
        System.out.println("PART 3: PROTOTYPE - Enemy Cloning & Variants");
        System.out.println("============================================\n");

        EnemyRegistry registry = new EnemyRegistry();
        registry.registerTemplate("fire-dragon", fireDragon);

        Enemy eliteDragon = registry.createFromTemplate("fire-dragon");
        eliteDragon.multiplyStats(2.0);

        Enemy ancientDragon = registry.createFromTemplate("fire-dragon");
        ancientDragon.multiplyStats(5.0);

        ancientDragon.addAbility(shadowFactory.createAbilities().get(0));

        System.out.println("[Template] fireDragon abilities=" + fireDragon.getAbilities().size());
        System.out.println("[Clone] eliteDragon abilities=" + eliteDragon.getAbilities().size());
        System.out.println("[Clone] ancientDragon abilities=" + ancientDragon.getAbilities().size());
        System.out.println("If template size unchanged -> deep copy OK.\n");

        eliteDragon.displayInfo();
        ancientDragon.displayInfo();

        System.out.println("============================================");
        System.out.println("PART 4: ALL PATTERNS WORKING TOGETHER");
        System.out.println("============================================\n");

        Enemy demonLordTemplate = new BossEnemyBuilder()
                .setName("Demon Lord")
                .setHealth(80000)
                .setDamage(900)
                .setDefense(300)
                .setSpeed(45)
                .setElement("SHADOW")
                .setAbilities(shadowFactory.createAbilities())
                .setLootTable(shadowFactory.createLootTable())
                .setAI(shadowFactory.createAIBehavior())
                .addPhase(1, 80000)
                .addPhase(2, 50000)
                .addPhase(3, 25000)
                .build();

        registry.registerTemplate("demon-lord", demonLordTemplate);

        Enemy greaterDemon = registry.createFromTemplate("demon-lord");
        greaterDemon.multiplyStats(1.8);

        Enemy archDemon = registry.createFromTemplate("demon-lord");
        archDemon.multiplyStats(2.5);
        archDemon.setAIBehavior("AGGRESSIVE");

        demonLordTemplate.displayInfo();
        greaterDemon.displayInfo();
        archDemon.displayInfo();

        System.out.println("============================================");
        System.out.println("PATTERN SUMMARY");
        System.out.println("============================================");
        System.out.println("Abstract Factory: Fire/Ice/Shadow component families (abilities+loot+AI)");
        System.out.println("Builder: step-by-step construction of complex enemies (DragonBoss)");
        System.out.println("Factory Method: build() produces Enemy (different builders -> different enemy types)");
        System.out.println("Prototype: registry clones templates with deep copy");
        System.out.println("\n=== Demo Complete ===");

        System.out.println("Deep copy check (ability object identity):");
        System.out.println("template ability[0] == clone ability[0] ? " +
                (fireDragon.getAbilities().get(0) == eliteDragon.getAbilities().get(0)));

    }
}
