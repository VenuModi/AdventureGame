
import java.util.ArrayList;
import java.util.Scanner;

public class RoomManager {

    private final ArrayList<Room> rooms = new ArrayList<>(); //store room objects
    

    public RoomManager() {
        createRooms();
    }

    public void showRooms() {

        System.out.println("\n====== CHOOSE A ROOM ======");

        for (int i = 0; i < rooms.size(); i++) {

            Room room = rooms.get(i);

            System.out.print((i + 1) + ". " + room.roomName);

            if (room.isRoomCompleted) {

                System.out.println(" [Completed]");
            } else {
                System.out.println("[Available]");
            }
        }
        System.out.println("0. Return to hall.");
    }

    public void enterRoom(int choice, Player player, Scanner scanner) {

        if (choice >= 1 && choice <= rooms.size()) {

            Room selectedRoom = rooms.get(choice - 1);

            selectedRoom.enterTheRoom(player, scanner);
        }
    }

    public int getRoomCount() {
        return rooms.size();
    }

    private void createRooms() {

        //Library room
        PuzzleChallenge libraryChallenge = new PuzzleChallenge(
                "The more stories I hold, the heavier I get, yet I never grow legs. What am I?",
                1,
                new String[]{"Bookshelf", "Clock", "Computer", "Human"}
        );
        Room theAncientLibrary = new Room(
                "THE ANCIENT LIBRARY",
                KeyType.BRONZE,
                libraryChallenge,
                "Solve the ancient riddle");

        rooms.add(theAncientLibrary);

        //Experiment room
        PuzzleChallenge experimentChallenge = new PuzzleChallenge(
                "I am light as a feather, yet even the strongest mutated specimen cannot hold me for more than five minutes. What am I?",
                1, 
                new String[]{"Breath", "Attention", "Water", "Lead"}
                
        );

        Room theExperimentChamber = new Room(
                "THE EXPERIMENT CHAMBER",
                KeyType.SILVER,
                experimentChallenge,
                "Solve a scientific riddle.");

        rooms.add(theExperimentChamber);

        //Treasure Vault
        PuzzleChallenge treasureVault = new PuzzleChallenge(
                """
            Find the four-digit secret code.

            First digit: 6 + 3
            Second digit: 3 * 3
            Third digit: 9 - 2
            Fourth digit: 9 - 9
            """,
            3, 
                new String[]{"9971", "9962", "9970", "9974"}
        );
        Room theTreasureVault = new Room(
                "THE TREASURE VAULT",
                KeyType.GOLDEN,
                treasureVault,
                "Find the secret code.");

        rooms.add(theTreasureVault);

        Combat goblinChallenge = new Combat();

        Room theDungeon = new Room(
                "THE DUNGEON",
                KeyType.EMERALD,
                goblinChallenge,
                "Defeat the Goblin."
        );

        rooms.add(theDungeon);

    }

}
