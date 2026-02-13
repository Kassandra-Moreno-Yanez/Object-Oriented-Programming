package Pets;

public class PetInfo {
    private String name;
    private String type;
    private boolean feed;
    private boolean walk;
    private int hungerLevel = 10;


    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setFeed(boolean feed) {
        this.feed = feed;
    }

    public boolean getFeed() {
        return feed;
    }

    public void setWalk(boolean walk) {
        this.walk = walk;
    }

    public boolean getWalk() {
        return walk;
    }

    public int getHungerLevel() {
        return hungerLevel;
    }

    public int calculateHungerLevel() {
        if (feed) {
            hungerLevel -= 5;
        } else {
            hungerLevel += 5;
        }

        if (walk) {
            hungerLevel -= 2;
        } else {
            hungerLevel += 2;
        }

        return hungerLevel;
    }

    public void printReport() {
        System.out.println("Pet Name: " + name);
        System.out.println("Pet Type: " + type);
        System.out.println("Fed Today: " + (feed ? "Yes" : "No"));
        System.out.println("Walked Today: " + (walk ? "Yes" : "No"));
        System.out.println("Hunger Level: " + getHungerLevel());
    }

}