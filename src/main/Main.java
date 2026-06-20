package main;

import characters.Warrior;
import enemies.Goblin;

public class Main {
    public static void main(String[] args) {
        Warrior warrior=new Warrior("Shradha");
        Goblin goblin=new Goblin();

        System.out.println(warrior.getName() + " health: " + warrior.getHealth());
        System.out.println(goblin.getName() + " health: " + goblin.getHealth());

        warrior.attack(goblin);
        System.out.println(warrior.getName() + " attacks " + goblin.getName());
        System.out.println(goblin.getName() + " health: " + goblin.getHealth());

        goblin.attack(warrior);
        System.out.println(goblin.getName() + " attacks " + warrior.getName());
        System.out.println(warrior.getName() + " health: " + warrior.getHealth());
    }
}
