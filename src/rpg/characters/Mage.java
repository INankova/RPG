package rpg.characters;

public class Mage extends Hero {
    private int mana = 60;
    private final int maxMana = 60;

    public Mage(String name) {
        super(name, 90, 90, 10, 2);
    }

    public int getMana() { return mana; }

    @Override
    public int attack(Character target) {
        int dmg = getAttack() + rng.nextInt(7);
        target.takeDamage(dmg);
        mana = Math.min(maxMana, mana + 3);
        return dmg;
    }

    @Override
    public void useSkill(Character target) {
        if (mana < 15) {
            System.out.println("No mana left!");
            return;
        }
        mana -= 15;
        int dmg = getAttack() + 18 + rng.nextInt(6);
        target.takeDamage(dmg);
        System.out.println("Fireball for " + dmg + " damage! (Mana: " + mana + ")");
    }
}
