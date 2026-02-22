package rpg.characters;

public class Rogue extends Hero {
    public Rogue(String name) {
        super(name, 100, 100, 11, 3);
    }

    @Override
    public int attack(Character target) {
        boolean crit = rng.nextInt(100) < 25;
        int dmg = getAttack() + rng.nextInt(6);
        if (crit) dmg *= 2;
        target.takeDamage(dmg);
        if (crit) System.out.println("CRIT!");
        return dmg;
    }

    @Override
    public void useSkill(Character target) {
        int dmg1 = getAttack() + 6;
        int dmg2 = 4 + rng.nextInt(5);
        target.takeDamage(dmg1);
        target.takeDamage(dmg2);
        System.out.println("Poison Strike: " + (dmg1 + dmg2) + " total!");
    }
}