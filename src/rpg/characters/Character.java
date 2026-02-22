package rpg.characters;

import java.util.Random;

public abstract class Character {

    private final String name;

    private int hp;

    private int maxHp;

    private int attack;

    private int defense;

    protected final Random rng = new Random();

    public Character(String name, int hp, int maxHp, int attack, int defense) {
        this.name = name;
        this.hp = hp;
        this.maxHp = maxHp;
        this.attack = attack;
        this.defense = defense;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public void takeDamage(int damage) {
        int dmg = Math.max(1, damage - defense);
        hp = Math.max(0, hp - dmg); //?
    }

    protected void increaseMaxHp(int amount) {
        maxHp += amount;
        hp = Math.min(hp, maxHp);
    }

    protected void buffAttack(int amount) {
        attack += amount;
    }

    protected void buffDefense(int amount) {
        defense += amount;
    }

    public void heal(int amount) {
        hp = Math.min(maxHp, hp + amount);
    }

    public abstract int attack(Character target);
}
