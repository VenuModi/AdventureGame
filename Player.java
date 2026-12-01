import java.util.HashSet;

public class Player {

    // Store the player's information
    private String name;
    private int health;
    private int maxHealth;
    private int level;
    private int experience;

    // Store collected keys without duplicates
    private HashSet<KeyType> collectedKeys;

    // Constructor sets the starting player values
    public Player(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }

        this.name = name;
        health = 100;
        maxHealth = 100;
        level = 1;
        experience = 0;

        // Create an empty set for collected keys
        collectedKeys = new HashSet<>();
    }

    // Return the player's name
    public String getName() {
        return name;
    }

    // Return current health
    public int getHealth() {
        return health;
    }

    // Return maximum health
    public int getMaxHealth() {
        return maxHealth;
    }

    // Check if the player is still alive
    public boolean isAlive() {
        return health > 0;
    }

    // Reduce health when the player takes damage
    public void takeDamage(int damage) {

        if (damage <= 0 || !isAlive()) {
            return;
        }

        health -= damage;

        // Health cannot go below zero
        if (health < 0) {
            health = 0;
        }

        System.out.println("You lost " + damage + " HP.");
        System.out.println("Health: " + health + "/" + maxHealth);
    }

    // Add a new key to the player's collection
    public void addKey(KeyType key) {
        collectedKeys.add(key);
    }

    // Check if the player has a specific key
    public boolean hasKey(KeyType key) {
        return collectedKeys.contains(key);
    }

    // Return the number of collected keys
    public int getKeyCount() {
        return collectedKeys.size();
    }

    // Add experience points to the player
    public void gainExperience(int points) {

        experience += points;

        // Check if the player has enough XP to level up
        while (experience >= level * 100) {
            levelUp();
        }
    }

    // Increase the player's level and health
    private void levelUp() {

        level++;
        maxHealth += 20;
        health += 10;

        // Current health cannot exceed maximum health
        if (health > maxHealth) {
            health = maxHealth;
        }

        System.out.println("LEVEL UP!");
        System.out.println("Your level is now " + level);
        System.out.println("Maximum health increased to " + maxHealth);
        System.out.println("You recovered 10 HP.");
    }

    // Display the player's statistics
    public void showStats() {

        System.out.println("\n===== CHARACTER STATISTICS =====");
        System.out.println("Name: " + name);
        System.out.println("Health: " + health + "/" + maxHealth);
        System.out.println("Level: " + level);
        System.out.println("Experience: " + experience + " XP");
        System.out.println("Keys collected: " + getKeyCount() + "/4");
    }
}