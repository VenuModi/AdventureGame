import java.util.Scanner;

public interface Challenge {

    //This method is shared by both the PuzzleChallenge.java and GoblinChallenge.java files and implement 
    //The challenge should receive the player's object so that player can increase on decrease health during in the pupzzlechallenge.java and goblinChallenge.java
    
    
     void startChallenge(Player player, Scanner scanner);

    //Now we want to know whether the challenge is completed or not with Yes or no
    // Inheriting class should remember whether the challenge is completed or not in the implementation
    
    boolean isChallengeCompleted();

    //if the player still has health after loosing points are taking damage from goblin
    boolean wantsToReturn();
    
}
