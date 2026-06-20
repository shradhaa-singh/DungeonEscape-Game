package items;

/* Item is the parent class for all items in the game. */
public class Item {
    private String name;

    /* Every item has a name, like "Small Potion" or "Iron Sword". */
    public Item(String name){
        this.name=name;
    }

    public String getName(){
        return name;
    }
}
