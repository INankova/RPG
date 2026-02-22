package rpg.items;

import rpg.characters.Hero;
import rpg.characters.Monster;

public class Potion implements Item {
    private final int healAmount;

    public Potion(int healAmount) {
        this.healAmount = healAmount;
    }

    @Override
    public String name() {
        return "Potion(+" + healAmount + " HP)";
    }

    @Override
    public void use(Hero hero, Monster monster) {
        hero.heal(healAmount);
        System.out.println("🧪 You used potion and healed yourself for " + healAmount + " HP.");
    }
}