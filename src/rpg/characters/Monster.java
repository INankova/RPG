package rpg.characters;

public class Monster extends Character {
    private final int xpReward;

    public Monster(String name, int hp, int maxHp, int attack, int defense, int xpReward) {
        super(name, hp, maxHp, attack, defense);
        this.xpReward = xpReward;
    }

    public int getXpReward() { return xpReward; }

    @Override
    public int attack(Character target) {
        int dmg = getAttack() + rng.nextInt(6);
        target.takeDamage(dmg);
        return dmg;
    }
}