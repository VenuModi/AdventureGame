
import java.util.Scanner;

public class Game {

    private final Menu menu = new Menu();

    private final Scanner scanner = new Scanner(System.in);

    private Player player;

    public void start() {

        System.out.println("\n");

        System.out.println("""
            =============================
                THE FORGOTTEN CASTLE
            =============================
            """);

        createCharacter();

        boolean won = false;
        boolean quit = false;

        while (player.getHp() > 0 && !won && !quit) {

            menu.showMainMenu();

            int choice = readChoice();

            switch (choice) {
                case 1:
                    System.out.println("Room selection coming soon");
                    break;

                case 2:
                    player.showAll();
                    break;

                case 3:
                    System.out.println("Game instructions coming soon.");
                    break;

                case 4:
                    System.out.println("Exit door coming soon.");
                    break;

                case 5:
                    System.out.println("Adventure guide coming soon.");
                    break;

                case 0:
                    quit = true;
                    break;

            }
        }
        if (won) {

            System.out.println("\nYOU WIN!");

        } else if (player.getHp() <= 0) {

            System.out.println("\nGAME OVER!");
        } else {

            System.out.println("\nThank you for playing!");
        }

        scanner.close();
    }

    private void createCharacter() {

        String name;

        do {

            System.out.println("Enter your character's name: ");

            name = scanner.nextLine().trim();

            if (name.isEmpty()) {

                System.out.println("Name cannot be blank.");
            }

        } while (name.isEmpty());

        player = new Player(name);

        System.out.println("\nWelcome " + name + "!");
    }

    private int readChoice() {

        while (true) {
            System.out.println("Enter your choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());

                if (choice >= 0 && choice <= 5) {

                    return choice;
                }
                System.out.println("Please choose between 0 and 5.");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

}
