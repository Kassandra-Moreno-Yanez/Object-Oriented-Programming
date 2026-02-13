package Pets;

import java.util.*;

public class PetPractice {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        PetInfo petData = new PetInfo();

        System.out.println("What is your pet's name?");
        String name = scan.nextLine();
        petData.setName(name);

        System.out.println("What type of pet do you have?");
        String type = scan.nextLine();
        petData.setType(type);

        System.out.println("Have you feed your pet today? (yes/no)");
        String feed = scan.nextLine();
        if (feed.equalsIgnoreCase("yes")) {
            petData.setFeed(true);
        } else {
            petData.setFeed(false);
        }

        System.out.println("Have you walked your pet today? (yes/no)");
        String walk = scan.nextLine();
        if (walk.equalsIgnoreCase("yes")) {
            petData.setWalk(true);
        } else {
            petData.setWalk(false);
        }


        petData.printReport();
    }
}
