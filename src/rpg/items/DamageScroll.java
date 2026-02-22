package rpg.items;

import rpg.characters.Hero;
import rpg.characters.Monster;

public class DamageScroll implements Item {
    private final int damage;

    public DamageScroll(int damage) {
        this.damage = damage;
    }

    @Override
    public String name() {
        return "Damage Scroll(" + damage + " dmg)";
    }

    @Override
    public void use(Hero hero, Monster monster) {
        if (monster == null) {
            System.out.println("📜 No target for scroll.");
            return;
        }
        monster.takeDamage(damage);
        System.out.println("📜 You used Damage Scroll for " + damage + " damage!");
    }
}