package rpg.items;

import rpg.characters.Hero;
import rpg.characters.Monster;

public interface Item {
    String name();

    void use(Hero hero, Monster monster);
}