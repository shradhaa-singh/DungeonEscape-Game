package enemies;

import characters.Character;

public class Enemy {
    private String name;
    private int health;
    private int attackPower;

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
    public int attackPower(){
        return attackPower;
    }

    public void takeDamage(int damage){
        health-=damage;
        if(health<0){
            health=0;
        }
    }

    public boolean isAlive(){
        return health>0;
    }

    /*by this method enemy will be able to attack character*/
    public void attack(Character character){
        character.takeDamage(attackPower);
    }
}
