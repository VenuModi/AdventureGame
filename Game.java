
import java.util.Scanner;

//Controls the main game flow and connects different game classes
public class Game {

    //Create objects to access the functionality of other classes
    private final Menu menu = new Menu();

    //Shared scanner for reading player input
    private final Scanner scanner = new Scanner(System.in);

    private final RoomManager roomManager = new RoomManager();

    private final GameInstructions gameInstructions = new GameInstructions();

    private final ExitDoor exitDoor = new ExitDoor();

    //Stores the player created at the beginning of the game
    private Player player;

    //Start the game & control the main game loop
    public void start() {

        System.out.println("\n");

        System.out.println("""
            =============================
                THE FORGOTTEN CASTLE
            =============================
            """);

        createCharacter();

        //Track weather the player has won or chosen to quit
        boolean won = false;
        boolean quit = false;

        //Keep the game running while the player is alive
        //has not won and has not chosen to quit.
        while (player.getHp() > 0 && !won && !quit) {

            menu.showMainMenu();

            //Validate player's choice from main menu
            int choice = readChoice(0, 4);

            switch (choice) {
                case 1:
                    exploreRoom();
                    break;

                case 2:
                    player.showAll();
                    break;

                case 3:
                    gameInstructions.showInstructions();
                    break;

                case 4:
                    //The exit opens only when all keys are collected.
                    won = exitDoor.tryOpen(player);
                    break;

                case 0:
                    quit = true;
                    break;

            }
        }
        //Display the result based on how the game ended.
        if (won) {

            System.out.println("\nYOU WIN!");

        } else if (player.getHp() <= 0) {

            System.out.println("\nGAME OVER!");
        } else {

            System.out.println("\nThank you for playing!");
        }

        scanner.close();
    }

    //Create character using name entered by the player
    private void createCharacter() {

        String name;

        //Repeat until the player enters non-empty name.
        do {

            System.out.println("Enter your character's name: ");

            name = scanner.nextLine().trim();

            if (name.isEmpty()) {

                System.out.println("Name cannot be blank.");
            }

        } while (name.isEmpty());

        //Create a player object with valid name
        player = new Player(name);

        System.out.println("\nWelcome " + name + "!");
    }

    //Displays rooms and allows the player to select one.
    private void exploreRoom() {
        roomManager.showRooms();

        //Use the room count instead of harcoding max or min choice
        int choice = readChoice(0, roomManager.getRoomCount());

        //Option 0 returns the player to main menu
        if (choice != 0) {

            roomManager.enterRoom(choice, player, scanner);
        }
    }

    //Resuable method for validating numerical input in different menus.
    private int readChoice(int minimum, int maximum) {

        //Keep asking until a valid number is entered.
        while (true) {
            System.out.println("Enter your choice: ");

            try {
                //Convert the player's text input into an integer.
                int choice = Integer.parseInt(scanner.nextLine().trim());

                //Check whether the number is within the allowed range.
                if (choice >= minimum && choice <= maximum) {

                    return choice;
                }
                System.out.println("Please choose between " + minimum + " and " + maximum + ".");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

}
