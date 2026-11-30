import java.util.HashSet;

public class Player {
      
    private String playerName;
    private int playerHealth;
    private int maximumHealth;
    private int level;
    private HashSet<KeyType>  keys_collected;  // datatype is KeyType  used to avoid collecting same keys twice
    private int experiencePoints;


    Player(String playerName) {
        this.playerName = playerName;
        this.playerHealth = 100;
        this.maximumHealth = 100;
        this.level = 1;
    }

    public int getPlayerHealth()
    {
        return playerHealth;
    }

    public String getPlayerName()
    {
        return playerName;
    }

    public int increaseHealthForCorrectAnswer(int amount)
    {
        this.playerHealth += amount;
        return playerHealth;
    }
    public int decreaseHealthForWrongAnswer(int amount)
    {
        this.playerHealth -= amount;
         if (this.playerHealth < 0) { // to check that health should never drop to zero
        this.playerHealth = 0;
        }

    return playerHealth;
      
    }

    public int getMaximumHealth()
    {
        return maximumHealth;
    }
}
