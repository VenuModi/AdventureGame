
import java.util.ArrayList;

public class RoomManager {

    private final ArrayList<Room> rooms = new ArrayList<>(); //store room objects

    private void createRooms() {

        //Library room
        PuzzleChallenge libraryChallenge = new PuzzleChallenge(
                "What has many keys but cannot open a lock?",
                "Piano"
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
                "Breath"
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
                "9970"
        );
        Room theTreasureVault = new Room(
                "THE TREASURE VAULT",
                KeyType.GOLDEN,
                treasureVault,
                "Find the secret code.");

        rooms.add(theTreasureVault);

    }

}
