package rpg.characters;

import rpg.items.Item;

import java.util.ArrayList;
import java.util.List;

public abstract class Hero extends Character {

    private int level = 1;
    private int xp = 0;
    private List<Item> inventory = new ArrayList<>();


    public Hero(String name, int hp, int maxHp, int attack, int defense) {
        super(name, hp, maxHp, attack, defense);
    }

    public int getLevel() {
        return level;
    }

    public int getXp() {
        return xp;
    }

    public List<Item> getInventory() {
        return inventory;
    }

    public void addItem(Item item) {
        inventory.add(item);
    }

    public void gainXp(int amount) {
        xp += amount;
        while (xp >= xpToNext()) {
            xp -= xpToNext();
            levelUp();
        }
    }

    private void levelUp() {
        level++;
        increaseMaxHp(10);
        buffAttack(2);
        buffDefense(1);
        heal(9999);
        System.out.println("Level " + level);
    }

    private int xpToNext() {
        return 50 + (level - 1) * 25;
    }

    public abstract void useSkill(Character target);
}
