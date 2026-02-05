import java.util.*;

public class GroceryList {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter the first item on your grocery list:");

        String item1 = scan.nextLine(); 

        System.out.println("Grocery List:");
        System.out.println("1. " + item1);
    }
}
