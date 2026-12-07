// This class handles the exit door and checks if the player has collected all four keys to escape the castle.
public class ExitDoor {

    // This method checks if the player has collected all four keys.
    // It returns true if the player can escape, otherwise false.
    public boolean tryOpen(Player player) {

        System.out.println("\n===== EXIT DOOR =====");

        // Assume that the player has collected all four keys.
        // If even one key is missing, this value will become false.
        boolean allKeysCollected = true;

        // Get all keys from the KeyType enum.
        // The loop checks each key one by one.
        for (KeyType key : KeyType.values()) {

            // Ask the Player class if the player has the current key.if yes,show that the lock is open.
         
            if (player.hasKey(key)) {
                System.out.println(key + " lock: OPEN");

            } else {

                // otherwise, show that the lock is locked.
                System.out.println(key + " lock: LOCKED");
                allKeysCollected = false;
            }
        }

        // Check if the player has collected all four keys.
        if (allKeysCollected) {

            // All four locks are open, so the player can escape.
            System.out.println("\nAll four locks are open!");
            System.out.println("You escaped the Forgotten Castle!");

            // Return true to tell the Game class that the player has won.
            return true;

        } else {

            // the player cannot escape yet.
            System.out.println("\nYou need all 4 keys to escape.");
           

            // Return false to tell the Game class that the player has not won.
            return false;
        }
    }
}
