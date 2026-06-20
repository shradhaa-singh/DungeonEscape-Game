package items;

import java.util.ArrayList;

/* Inventory stores all items collected by the player. */
public class Inventory {
    private ArrayList<Item> items;

    public Inventory(){
        /* ArrayList is like an array that can grow when new items are added. */
        items=new ArrayList<Item>();
    }

    public void addItem(Item item){
        /* Add a collected item to the inventory list. */
        items.add(item);
    }

    public void showItems(){
        System.out.println("Inventory:");

        if(items.size()==0){
            /* If the inventory is empty, print this message and stop. */
            System.out.println("No items yet.");
            return;
        }

        /* Print each item in the inventory. */
        for(int i=0;i<items.size();i++){
            System.out.println((i+1)+". "+items.get(i).getName());
        }
    }
}
