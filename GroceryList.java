import java.util.*;

public class GroceryList {
    //String Array for items in list
    public static String[] groceryList = new String[20];
    
    //ArrayList for checked off items
    public static boolean[] checkedOffItems = new boolean[20];

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        // Display menu options
        System.out.println("Welcome to Grocery List Management:");
        System.out.println("1 - Add item to grocery list");
        System.out.println("2 - Remove item from grocery list");
        System.out.println("3 - Check item off grocery list");
        System.out.println("4 - View grocery list");
        System.out.println("5 - Exit");
        System.out.println();

        // Prompt user for what they want to complete
        System.out.print("Enter the number of the action you want to complete: ");
        int action = scan.nextInt();

        // Loop until user chooses to exit
        while (action != 5) {
            switch (action) {
                case 1:
                    String item = AddItem(scan);
                    if (item != null) {
                        System.out.println(item + " has been added to your grocery list.");
                        System.out.println();
                    }
                    break;
                case 2:
                    // Print current grocery list
                    System.out.println("Current grocery list:");
                    for (int i = 0; i < groceryList.length; i++) {
                        if (groceryList[i] != null) {
                            String checkedOffStatus = checkedOffItems[i] ? " X " : " - ";
                            System.out.println((1+i) + checkedOffStatus + groceryList[i]);
                        }
                    }
                    System.out.println();

                    System.out.print("Enter the number of the item you want to remove: ");
                    int itemIndexToRemove = scan.nextInt();
                    RemoveItem(itemIndexToRemove - 1);
                    break;
                case 3:
                    // Print current grocery list
                    System.out.println("Current grocery list:");

                    // Print items with their index for user to choose which item to check off and show if item is already checked off
                    for (int i = 0; i < groceryList.length; i++) {
                        if (groceryList[i] != null) {
                            String checkedOffStatus = checkedOffItems[i] ? " X " : " - ";
                            System.out.println((1+i) + checkedOffStatus + groceryList[i]);
                        }
                    }
                    System.out.println();

                    System.out.print("Enter the number of the item you want to check off: ");
                    int itemIndexToCheckOff = scan.nextInt();
                    CheckOffItem(itemIndexToCheckOff - 1);
                    break;
                case 4:
                    ViewGroceryList();
                    break;
                default:
                    System.out.println("Invalid action. Please try again.");
                    System.out.println();
                    break;
            }
            // Prompt user for next action
            System.out.println("Welcome to Grocery List Management:");
            System.out.println("1 - Add item to grocery list");
            System.out.println("2 - Remove item from grocery list");
            System.out.println("3 - Check item off grocery list");
            System.out.println("4 - View grocery list");
            System.out.println("5 - Exit");
            System.out.println();

            System.out.print("\nEnter the number of the action you want to complete: ");
            action = scan.nextInt();
        }  
        
        // Exit message
        System.out.println("Exiting Grocery List. Goodbye!");


    }

    //Add item method
    public static String AddItem(Scanner scan) {
        System.out.print("Enter the item you want to add: ");
        String itemToAdd = scan.next();

        // turn string into all lowercase for easier comparison
        itemToAdd = itemToAdd.toLowerCase();

        // Loop through grocery list to check if item is already in list or if there is an empty spot to add item
        for (int i = 0; i < groceryList.length; i++) {
            if (groceryList[i] != null) {
                if (groceryList[i].equals(itemToAdd)) {
                    System.out.println(itemToAdd + " is already in your grocery list.");
                    System.out.println();
                    return null;
                }
            } else {
                groceryList[i] = itemToAdd;
                return itemToAdd;
            }
        }

        System.out.println("Your grocery list is full.");
        return null;
    }

    // Remove item method
    public static void RemoveItem(int itemIndexToRemove) {
        // Check if index is valid and if there is an item at that index before removing
        if (itemIndexToRemove >= 0 && itemIndexToRemove < groceryList.length) {
            if (groceryList[itemIndexToRemove] != null) {
                System.out.println(groceryList[itemIndexToRemove] + " has been removed from your grocery list.");
                // Shift subsequent items left to remove any gaps
                for (int i = itemIndexToRemove; i < groceryList.length - 1; i++) {
                    groceryList[i] = groceryList[i + 1];
                    checkedOffItems[i] = checkedOffItems[i + 1];
                }
                // Clear the last slot which is now duplicated
                groceryList[groceryList.length - 1] = null;
                checkedOffItems[checkedOffItems.length - 1] = false;
            } else {
                System.out.println("There is no item at that index.");
            }
        } else {
            System.out.println("Invalid index. Please try again.");
        }
        System.out.println();
    }

    // Check item off method
    public static void CheckOffItem(int itemIndexToCheckOff) {
        // Check if index is valid and if there is an item at that index before checking off
        if (itemIndexToCheckOff >= 0 && itemIndexToCheckOff < groceryList.length) {
            if (groceryList[itemIndexToCheckOff] != null) {
                checkedOffItems[itemIndexToCheckOff] = true;
                System.out.println(groceryList[itemIndexToCheckOff] + " has been checked off your grocery list.");
            } else {
                System.out.println("There is no item at that index.");
            }
        } else {
            System.out.println("Invalid index. Please try again.");
        }
        System.out.println();
    }

    // View grocery list method
    public static void ViewGroceryList() {
        System.out.println();
        
        // Print items with their index for user to choose which item to check off and show if item is already checked off
        System.out.println("Current grocery list:");
        for (int i = 0; i < groceryList.length; i++) {
            if (groceryList[i] != null) {
                String checkedOffStatus = checkedOffItems[i] ? " X " : " - ";
                System.out.println((1+i) + checkedOffStatus + groceryList[i]);
            }
        }
        System.out.println();
    }
}
