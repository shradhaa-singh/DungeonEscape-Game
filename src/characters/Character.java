package characters;
import enemies.Enemy;

public class Character {
    /*these are private so can not eveyone can modify it from anywhere. 
    Because these are the internal state of the character. 
    The character itself should decide how they change. */
    private String name;
    private int health;
    private int attackPower;
    private int level;

    /*Constructor*/
    public Character(String name, int health, int attackPower, int level){
        this.name=name;
        this.health=health;
        this.attackPower=attackPower;
        this.level=level;
    }

    /*these methods will help in getting name name,health,...of each player
    without able to change in them */
    public String getName(){
        return name;
    }
    public int getHealth(){
        return health;
    }
    public int getAttackPower(){
        return attackPower;
    }
    public int getLevel(){
        return level;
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

    /*by this method charcater can attack enemy */
    public void attack(Enemy enemy){
        enemy.takeDamage(attackPower);
    }
}
