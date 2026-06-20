package enemies;

import characters.Character;
import interfaces.Attackable;

/* Enemy is the parent class for Goblin, Skeleton, Orc, and DragonBoss. */
public class Enemy implements Attackable {
    private String name;
    private int health;
    private int attackPower;

    /* Child enemy classes call this constructor using super(...). */
    public Enemy(String name, int health, int attackPower){
        this.name=name;
        this.health=health;
        this.attackPower=attackPower;
    }

    public String getName(){
        return name;
    }
    public int getHealth(){
        return health;
    }
    public int getAttackPower(){
        return attackPower;
    }

    public void takeDamage(int damage){
        /* Reduce enemy health when the player attacks. */
        health-=damage;

        /* Enemy health should not go below 0. */
        if(health<0){
            health=0;
        }
    }

    public boolean isAlive(){
        /* Enemy is alive only if health is greater than 0. */
        return health>0;
    }

    /* Enemy attacks the player by reducing character health. */
    public void attack(Character character){
        character.takeDamage(attackPower);
    }
}
