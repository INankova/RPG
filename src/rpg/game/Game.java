package rpg.game;

import java.util.Scanner;

import rpg.characters.*;
import rpg.items.DamageScroll;
import rpg.items.Potion;

public class Game {
    private final Scanner sc = new Scanner(System.in);

    public void run() {
        System.out.print("Hero's Name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) name = "Hero";

        Hero hero = pickClass(name);

        hero.addItem(new Potion(30));
        hero.addItem(new Potion(30));
        hero.addItem(new DamageScroll(15));

        Battle battle = new Battle();

        battle.fight(hero, new Monster("Goblin", 60, 60, 9, 1, 35));
        if (!hero.isAlive()) return;

        battle.fight(hero, new Monster("Wolf", 75, 75, 10, 2, 45));
        if (!hero.isAlive()) return;

        battle.fight(hero, new Monster("Orc BOSS", 125, 125, 14, 3, 80));
        if (!hero.isAlive()) return;

        System.out.println("\nYou win! Congrats!");
        System.out.println("Final: Level " + hero.getLevel() + ", XP " + hero.getXp());
    }

    private Hero pickClass(String name) {
        while (true) {
            System.out.println("Choose class: 1) Warrior  2) Mage  3) Rogue");
            String c = sc.nextLine().trim();

            switch (c) {
                case "1": return new Warrior(name);
                case "2": return new Mage(name);
                case "3": return new Rogue(name);
                default: System.out.println("Invalid choice. Try again.");
            }
        }
    }
}