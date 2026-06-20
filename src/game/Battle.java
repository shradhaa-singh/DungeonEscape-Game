package game;

import characters.Character;
import enemies.Enemy;

public class Battle {
    /* Runs one full battle between the player character and one enemy.
       Returns true if the player wins and false if the enemy wins. */
    public boolean start(Character character, Enemy enemy){
        System.out.println("Battle Started: "+character.getName()+" vs "+enemy.getName());

        /* Keep fighting while both sides still have health. */
        while(character.isAlive() && enemy.isAlive())
        {
            /* Player attacks first. */
            character.attack(enemy);
            System.out.println(character.getName()+" attacks "+enemy.getName());
            System.out.println(enemy.getName()+" health: "+enemy.getHealth());

            /* Enemy attacks back only if it survived the player attack. */
            if(enemy.isAlive()){
                enemy.attack(character);
                System.out.println(enemy.getName()+" attacks "+ character.getName());
                System.out.println(character.getName()+" health: "+ character.getHealth());
            }
        }

        /* When the loop ends, one side has 0 health.
           This decides who won the battle. */
        if(character.isAlive()){
            System.out.println(character.getName()+" wins!");
            return true;
        }else{
            System.out.println(enemy.getName()+" wins!");
            return false;
        }
    }
}
