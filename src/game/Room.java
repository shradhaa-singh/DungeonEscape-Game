package game;

import enemies.Enemy;
import items.Item;

public class Room {
    /* A room has a description, an enemy, a reward item,
       and a cleared status. */
    private String description;
    private Enemy enemy;
    private Item reward;
    private boolean cleared;

    public Room(String description, Enemy enemy, Item reward){
        this.description=description;
        this.enemy=enemy;
        this.reward=reward;

        /* New rooms start uncleared. */
        this.cleared=false;
    }

    public String getDescription(){
        return description;
    }

    public Enemy getEnemy(){
        return enemy;
    }

    public Item getReward(){
        return reward;
    }

    public boolean isCleared(){
        return cleared;
    }

    public void clear(){
        /* Mark this room as completed. */
        cleared=true;
    }
}
