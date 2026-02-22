package rpg.game;

import java.util.Random;
import java.util.Scanner;

import rpg.characters.Hero;
import rpg.characters.Monster;
import rpg.items.DamageScroll;
import rpg.items.Item;
import rpg.items.Potion;

public class Battle {
    private final Scanner sc = new Scanner(System.in);
    private final Random rng = new Random();

    public void fight(Hero hero, Monster monster) {
        System.out.println("\nFight: " + hero.getName() + " vs " + monster.getName());

        while (hero.isAlive() && monster.isAlive()) {
            printStatus(hero, monster);

            System.out.println("1) Attack  2) Skill  3) Use item");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    int dmg = hero.attack(monster);
                    System.out.println("You hit for " + dmg);
                }
                case "2" -> hero.useSkill(monster);
                case "3" -> useItem(hero, monster);
                default -> {
                    System.out.println("Invalid choice.");
                    continue;
                }
            }

            if (!monster.isAlive()) break;

            int mdmg = monster.attack(hero);
            System.out.println(monster.getName() + " hit for " + mdmg);
        }

        if (hero.isAlive()) {
            System.out.println("\n You win! You take " + monster.getXpReward() + " XP.");
            hero.gainXp(monster.getXpReward());
            tryDropLoot(hero);
        } else {
            System.out.println("\n Game Over...");
        }
    }

    private void printStatus(Hero hero, Monster monster) {
        String extra = "";

        if (hero.getClass().getSimpleName().equals("Mage")) {
            try {
                int mana = (int) hero.getClass().getMethod("getMana").invoke(hero);
                extra = " | Mana: " + mana;
            } catch (Exception ignored) {}
        }

        System.out.println("\n" + hero.getName() + " (Lv." + hero.getLevel() + ") HP: "
                + hero.getHp() + "/" + hero.getMaxHp() + extra);
        System.out.println(monster.getName() + " HP: " + monster.getHp() + "/" + monster.getMaxHp());
    }

    private void useItem(Hero hero, Monster monster) {
        if (hero.getInventory().isEmpty()) {
            System.out.println("You don't have inventory to use.");
            return;
        }

        for (int i = 0; i < hero.getInventory().size(); i++) {
            System.out.println((i + 1) + ") " + hero.getInventory().get(i).name());
        }

        System.out.print("Choice: ");
        String in = sc.nextLine().trim();

        int idx;
        try {
            idx = Integer.parseInt(in) - 1;
        } catch (NumberFormatException e) {
            System.out.println("Invalid.");
            return;
        }

        if (idx < 0 || idx >= hero.getInventory().size()) {
            System.out.println("Invalid.");
            return;
        }

        Item item = hero.getInventory().remove(idx);
        item.use(hero, monster);
    }

    private void tryDropLoot(Hero hero) {
        int roll = rng.nextInt(100);

        if (roll < 10) {
            hero.addItem(new DamageScroll(20));
            System.out.println("Loot: You found Damage Scroll!");
        } else if (roll < 40) {
            hero.addItem(new Potion(25));
            System.out.println("Loot: You found Potion!");
        } else {
            System.out.println("No loot this time.");
        }
    }
}