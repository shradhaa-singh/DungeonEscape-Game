package items;

/* Weapon is an item that increases player attack power. */
public class Weapon extends Item {
    private int damageBonus;

    /* super(name) sends the weapon name to the parent Item constructor. */
    public Weapon(String name, int damageBonus){
        super(name);
        this.damageBonus=damageBonus;
    }

    public int getDamageBonus(){
        return damageBonus;
    }
}
