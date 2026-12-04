
import java.util.Scanner;

public class Room {

    String roomName; // to store the room name

    KeyType keyType; // type of key belongs to which room, the keytype is updated based on the room selection

    boolean isRoomCompleted;  // we have requirement if player chooses room which her already been , we can check whether the room is completed or not before allowing  player enter the room

    /** Creating a Challenge object reference, so that we can identify which challenge belongs to the room. 
    Since the puzzlechalleneg and goblinchallenge are implementing the "Challenge" interface, 
    the room.java can refer to either puzzlechallenge object and goblinChallenge
    Challenge challenge;
    chellenge = new PuPuzzleChallenge();
    challeneg = new GoblinChallenge();
     **/
    Challenge challenge;

    String challengeDescription; // I want the player what kind type of challenge the player going to solve.

    public Room(String roomName, KeyType keyType, Challenge challenge, String challengeDescription) {
        this.roomName = roomName;
        this.keyType = keyType;
        this.challenge = challenge;
        this.isRoomCompleted = false;
        this.challengeDescription = challengeDescription;  // When we create an object for room type in Game.java(say: library) then we need to pass the constructor parameters , with the challenge description.
    }

    //Once the player chooses the room, he needs to enter the room to take the challenge 
    public void enterTheRoom(Player player, Scanner scanner) {

        //I am checking whether has already completed the room before allowing the player to enter
        if (this.isRoomCompleted) {

            System.out.println("You have already completed the room : " + this.roomName);

        } else {
            System.out.println("You have entered : " + this.roomName);
            System.out.println("Your challenge is : " + this.challengeDescription);

            //start the challenge
            challenge.startChallenge(player, scanner);

            //checking whether the challenge is completed 
            if (challenge.isChallengeCompleted()) {
                this.isRoomCompleted = true;
                System.out.println("Great, you have completed the " + this.roomName + " room");
                if (player.collectKey(keyType)) {

                    System.out.println("You found the " + keyType + " key!! + 100XP");
                    //player.lvlUp();
                    player.addXp(100);

                    // neeed to add a logic to increase the level and experience based on sixten code update
                }
            }

        }

    }

}
