package Random;

class Item {
    String name;
    int price;

    // Constructor to easily assign values
    Item(String name, int price) {
        this.name = name;
        this.price = price;
    }

    void details() {
        System.out.println("Item: " + name + ", Price: $" + price);
    }
}

public class InventoryItem {
    public static void main(String[] args) {
        // Creating an array that can hold 3 Item objects
        Item[] inventory = new Item[3];

        // Initializing the objects in the array
        inventory[0] = new Item("Books", 567);
        inventory[1] = new Item("Pens", 45);
        inventory[2] = new Item("Notebooks", 120);

        // Loop through the array to print details of all items
        for (int i = 0; i < inventory.length; i++) {
            inventory[i].details();
        }
    }
}