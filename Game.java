
import java.util.Scanner;

public class Game {

    private final Menu menu = new Menu();

    private final Scanner scanner = new Scanner(System.in);

    private Player player;

    public void start() {

        System.out.println("""
            =============================
                THE FORGOTTEN CASTLE
            =============================
            """);

        createCharacter();
        player.showAll();
        menu.showMainMenu();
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
}
