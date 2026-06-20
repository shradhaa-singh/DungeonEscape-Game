package game;

import java.util.Random;
import java.util.Scanner;

import characters.Archer;
import characters.Character;
import characters.Mage;
import characters.Warrior;
import enemies.DragonBoss;
import enemies.Enemy;
import enemies.Goblin;
import enemies.Orc;
import enemies.Skeleton;
import items.Inventory;
import items.Item;
import items.Potion;
import items.Weapon;

public class GameEngine {
    /* These fields are used by the whole game.
       rooms stores all dungeon rooms.
       battle runs the fight logic.
       inventory stores rewards collected by the player.
       random chooses enemies randomly.
       scanner reads keyboard input. */
    private Room[] rooms;
    private Battle battle;
    private Inventory inventory;
    private Random random;
    private Scanner scanner;

    public GameEngine(){
        random=new Random();

        /* This array stores all 4 rooms.
           Rooms 1-3 get random normal enemies.
           Room 4 always has the final Dragon Boss. */
        rooms=new Room[]{
            new Room("Room 1: A narrow cave.", createRandomEnemy(), new Potion("Small Potion", 30)),
            new Room("Room 2: A cold hall.", createRandomEnemy(), new Weapon("Iron Sword", 10)),
            new Room("Room 3: A broken armory.", createRandomEnemy(), new Potion("Large Potion", 60)),
            new Room("Room 4: The final dragon boss room.", new DragonBoss(), null)
        };

        battle=new Battle();
        inventory=new Inventory();
        scanner=new Scanner(System.in);
    }

    public void start(){
        /* choosePlayer returns a Character.
           The actual object can be Warrior, Mage, or Archer. */
        Character player=choosePlayer();

        System.out.println("Dungeon Escape begins!");
        System.out.println("Player: "+player.getName());

        /* Keep the game running while the player is alive
           and all rooms are not cleared yet. */
        while(player.isAlive() && !hasWon()){
            showRooms();

            System.out.print("Choose a room number: ");
            int roomNumber=scanner.nextInt();

            /* Player enters room numbers as 1, 2, 3, 4.
               Java array indexes are 0, 1, 2, 3.
               So we subtract 1. */
            int roomIndex=roomNumber-1;

            if(!isValidRoom(roomIndex)){
                System.out.println("Invalid room number.");
                continue;
            }

            /* roomIndex 3 means room number 4.
               The dragon room stays locked until rooms 1-3 are cleared. */
            if(roomIndex==3 && !areFirstThreeRoomsCleared()){
                System.out.println("The dragon room is locked. Clear the first three rooms first.");
                continue;
            }

            Room selectedRoom=rooms[roomIndex];

            if(selectedRoom.isCleared()){
                System.out.println("You already cleared this room.");
                continue;
            }

            System.out.println(selectedRoom.getDescription());

            /* battle.start returns true if the player wins,
               and false if the enemy wins. */
            boolean playerWon=battle.start(player, selectedRoom.getEnemy());

            if(playerWon){
                selectedRoom.clear();
                collectReward(player, selectedRoom);

                /* Do not level up after the final victory. */
                if(!hasWon()){
                    player.levelUp();
                    System.out.println(player.getName()+" leveled up to level "+player.getLevel()+".");
                    System.out.println("Health: "+player.getHealth()+"/"+player.getMaxHealth());
                    System.out.println("Attack power: "+player.getAttackPower());
                }
            }
        }

        if(hasWon()){
            System.out.println("You defeated every enemy and escaped the dungeon!");
        }else{
            System.out.println("Game over.");
        }
    }

    private void showRooms(){
        System.out.println();
        System.out.println("Choose your next room:");

        /* Print every room in the rooms array. */
        for(int i=0;i<rooms.length;i++){
            String status=rooms[i].isCleared() ? "cleared" : "not cleared";
            System.out.println((i+1)+". "+rooms[i].getDescription()+" ("+status+")");
        }
    }

    private boolean isValidRoom(int roomIndex){
        /* A valid room index must be inside the array range. */
        return roomIndex>=0 && roomIndex<rooms.length;
    }

    private boolean areFirstThreeRoomsCleared(){
        /* Dragon room unlocks only after the first 3 rooms are cleared. */
        return rooms[0].isCleared() && rooms[1].isCleared() && rooms[2].isCleared();
    }

    private boolean hasWon(){
        /* The player wins only when all 4 rooms are cleared. */
        return rooms[0].isCleared() && rooms[1].isCleared() && rooms[2].isCleared() && rooms[3].isCleared();
    }

    private Character choosePlayer(){
        System.out.print("Enter your character name: ");
        String name=scanner.next();

        System.out.println("Choose your character:");
        System.out.println("1. Warrior");
        System.out.println("2. Mage");
        System.out.println("3. Archer");
        System.out.print("Enter your choice: ");

        int choice=scanner.nextInt();

        /* Each choice creates a different child class of Character. */
        if(choice==1){
            return new Warrior(name);
        }else if(choice==2){
            return new Mage(name);
        }else if(choice==3){
            return new Archer(name);
        }else{
            System.out.println("Invalid choice. Warrior selected by default.");
            return new Warrior(name);
        }
    }

    private Enemy createRandomEnemy(){
        /* random.nextInt(3) gives 0, 1, or 2.
           Each number creates a different enemy. */
        int enemyNumber=random.nextInt(3);

        if(enemyNumber==0){
            return new Goblin();
        }else if(enemyNumber==1){
            return new Skeleton();
        }else{
            return new Orc();
        }
    }

    private void collectReward(Character player, Room room){
        Item reward=room.getReward();

        /* The final room has no reward, so reward can be null. */
        if(reward==null){
            return;
        }

        inventory.addItem(reward);
        System.out.println("You found: "+reward.getName());

        /* instanceof checks the real item type at runtime.
           Then we cast it so we can use Potion or Weapon methods. */
        if(reward instanceof Potion){
            Potion potion=(Potion) reward;
            potion.use(player);
            System.out.println(player.getName()+" used "+potion.getName()+" and healed "+potion.getHealAmount()+" health.");
        }else if(reward instanceof Weapon){
            Weapon weapon=(Weapon) reward;
            player.increaseAttackPower(weapon.getDamageBonus());
            System.out.println(player.getName()+" equipped "+weapon.getName()+" and gained "+weapon.getDamageBonus()+" attack power.");
        }

        inventory.showItems();
    }
}
