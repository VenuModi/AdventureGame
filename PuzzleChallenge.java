
import java.util.Scanner;

public class PuzzleChallenge implements Challenge {

    //Since all the Ancient Library , Experiment and Treasure Vault  challenges are question and answer kind of challenge. I think one variable for to current question and one variable for the correct answer is enough. 
    //When the player chooses which room to enter , then the respective room's challenge question and answer can be presented to the player. 
    //Based on the challenge we can update the question and answer variable (Reuse)
    private String question;
    private int correctAnswer;
    private boolean puzzleCompleted = false; // this variable is to check whether the player has completed each puzzle
    private boolean wantsToReturnToHall = false;
    private String[] multipleOptions;

    //the constructor initializes the puzzle question and answer when we create a PuzzleChallenge object in Game.java file.
    //Every time a user creates a room object say for: acient library, experiiement , treasure vault. we can pass this puzzle challenge constructor as one argument for the Room constructr.
    //it will give us to create unique question and answer based on the type of room object is created
    public PuzzleChallenge(String question, int correctAnswer, String[] multipleOptions) {
        this.question = question;
        this.correctAnswer = correctAnswer;
        this.multipleOptions = multipleOptions;
    }

    @Override
    public void startChallenge(Player player, Scanner scanner) {

        while (!puzzleCompleted && player.getHp() > 0) {
            // Puzzle challenge logic can be added here.
            System.out.println("Your puzzle challenge question: " + question);

           
            for (int i = 0 ; i < multipleOptions.length; i++) {
                System.out.println((i+1) + ": "+ multipleOptions[i]);
            }

            

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a number.");
                scanner.nextLine();
                continue;
            }

            //Asking the player to enter the answer
            System.out.println("Enter the answer for the above question");
            int playersAnswer = scanner.nextInt();
            scanner.nextLine();

            if (playersAnswer < 1 || playersAnswer > multipleOptions.length) {
                    System.out.println("Invalid choice , Please enter a value between 1 and 4.");
                continue;
                }           

             //checking if the playersanswer matches with the correctanswer we have created during puzzlechallenge object creation in Game.java
            if (playersAnswer == correctAnswer) {

                System.out.println("Your answer is correct");

                puzzleCompleted = true;
            
                
            } else {

                System.out.println("Your answer is incorrect");
                //decreasing the health of the player 
                player.takeDamage(20);
                System.out.println("Your current health is : " + player.getHp());

            }
        }
        if (player.getHp() <= 0) {
            System.out.println("Your health is less than 0 ");
        }

    }

    @Override
    public boolean isChallengeCompleted() {

        //this method should update the own challenge completed or not when the player completes the challenge. The room.java calls this method after the challenge for the respective room is completed
        return puzzleCompleted;
    }

    @Override
    public boolean wantsToReturn() {
        return wantsToReturnToHall;

    }
}
