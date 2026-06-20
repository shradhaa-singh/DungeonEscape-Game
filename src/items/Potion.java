package items;

import characters.Character;

/* Potion is an item that can heal the player. */
public class Potion extends Item {
    private int healAmount;

    /* super(name) sends the item name to the parent Item constructor. */
    public Potion(String name, int healAmount){
        super(name);
        this.healAmount=healAmount;
    }

    public int getHealAmount(){
        return healAmount;
    }

    public void use(Character character){
        /* Potion heals the character by its heal amount. */
        character.heal(healAmount);
    }
}
