package characters;
import enemies.Enemy;
import interfaces.Attackable;
import interfaces.Healable;

/* Character is the parent class for Warrior, Mage, and Archer.
   It stores the common data and behavior all player characters need. */
public class Character implements Attackable, Healable {
    /*these are private so can not eveyone can modify it from anywhere. 
    Because these are the internal state of the character. 
    The character itself should decide how they change. */
    private String name;
    private int health;
    private int maxHealth;
    private int attackPower;
    private int level;

    /* Constructor: this runs when a new Character or child character is created. */
    public Character(String name, int health, int attackPower, int level){
        this.name=name;
        this.health=health;

        /* maxHealth stores the full health limit.
           health can go down in battle, but maxHealth stays as the cap. */
        this.maxHealth=health;
        this.attackPower=attackPower;
        this.level=level;
    }

    /*these methods will help in getting name name,health,...of each player
    without able to change in them */
    /*we should always use get method to get the names of private varibles so that 
    other class can have access to these variables */
    
    public String getName(){
        return name;
    }
    public int getHealth(){
        return health;
    }
    public int getMaxHealth(){
        return maxHealth;
    }
    public int getAttackPower(){
        return attackPower;
    }
    public int getLevel(){
        return level;
    }


    public void takeDamage(int damage){
        /* Reduce health when this character is attacked. */
        health-=damage;

        /* Health should not go below 0. */
        if(health<0){
            health=0;
        }
    }

    public boolean isAlive(){
        /* The character is alive only if health is greater than 0. */
        return health>0;
    }

    public void healToFull(){
        /* Restore health back to the current maximum health. */
        health=maxHealth;
    }

    public void heal(int amount){
        /* Add health when using a potion or healing effect. */
        health+=amount;

        /* Healing should not go above maxHealth. */
        if(health>maxHealth){
            health=maxHealth;
        }
    }

    public void levelUp(){
        /* Leveling up makes the player stronger after winning a room. */
        level++;
        maxHealth+=15;
        attackPower+=5;
        healToFull();
    }

    public void increaseAttackPower(int amount){
        /* Weapons use this to increase player attack power. */
        attackPower+=amount;
    }

    /* The player attacks an enemy by reducing the enemy health. */
    public void attack(Enemy enemy){
        enemy.takeDamage(attackPower);
    }
}
