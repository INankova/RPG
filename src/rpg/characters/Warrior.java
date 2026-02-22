package rpg.characters;

public class Warrior extends Hero{

    public Warrior(String name) {
        super(name, 120, 120, 12, 4);
    }

    @Override
    public void useSkill(Character target) {

        if (rng.nextInt(100) < 20) {
            System.out.println("Power Strike missed!");
            return;
        }
        int dmg = getAttack() + 15;
        target.takeDamage(dmg);
        System.out.println("Power Strike for " + dmg + " damage!");
    }

    @Override
    public int attack(Character target) {
        int dmg = getAttack() + rng.nextInt(5);
        target.takeDamage(dmg);
        return dmg;
    }
}
