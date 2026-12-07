
import java.util.HashSet;
import java.util.Set;

public class Player {

    // Character variables
    String name; // name of character

    boolean isAlive;

    int lvl; // what level the character is at
    int xp; // how many % close the character is to leveling up

    int xpPerLvl = 100; // how much xp is required to go up one level

    int mind;
    int body;
    int spirit;

    int hpPercent; // how many % remain
    int hpMax; // maximum possible hp

    // combat mainly
    int strength;

    long block;

    private final Set<KeyType> keys = new HashSet<>();

    /**
     * Creates player instance
     */
    public Player(String name) {
        this.name = name;

        isAlive = true;

        lvl = 1;
        xp = 0;

        mind = 0;

        body = 0;
        hpPercent = 100;
        hpMax = 100;

        spirit = 0;

        strength = 10;
        block = 0;
    }

    /**
     * alternative version where it asks for a name
     */
    public Player() { // apparently you can call this(arg) from one constructor to another
        this(System.console().readLine("name: ")); // the player writes the name they want into the console
    }

    /**
     * adds 'addedXp' amount of xp to the character
     */
    public void addXp(int addedXp) {

        xp += addedXp;

        while (xp >= xpPerLvl) {
            xp -= xpPerLvl;
            lvlUp();
        }

    }

    /**
     * Triggers the level up screen
     */
    void lvlUp() {

        System.out.println();
        System.out.print("LEVEL UP! from level " + lvl);
        lvl += 1;
        System.out.println(" to level " + lvl);

        System.out.println();
        showParentStats();
        System.out.println();

        String options = """
                what would you like to boost?
                1. mind (does nothing in this version)
                2. body (increases your physical stats)
                3. spirit/luck (does nothing in this version)
                """;
        int minOption = 1;
        int maxOption = 3;

        int choice = ConsoleInput.numberInput(minOption, maxOption, options);
        System.out.println();

        if (choice == 1) {
            boostMind(1);
        }

        if (choice == 2) {
            boostBody(1);
        }

        if (choice == 3) {
            boostSpirit(1);
        }

    }

    void boostMind(int boost) { // boost all mind stats
        mind += 1;
    }

    void boostBody(int boost) { // boost all body stats
        body += 1;

        hpMax *= (1 + (boost / 10.0));

        strength *= (1 + (boost / 10.0));
    }

    void boostSpirit(int boost) { // boost all luck stats
        spirit += 1;
    }

    /**
     * translates damage into Percent of hpMax, removes that much from hpPercent
     */
    public void takeDamage(long takenDamage) {

        double damagePercent = (takenDamage * 100.0) / hpMax;

        hpPercent -= (Math.round(damagePercent));

        if (hpPercent <= 0){
            hpPercent = 0;
            this.isAlive = false;
        }

        showHp();

        if (!this.isAlive) {

            System.err.println();
            System.out.println(name + " IS DEAD! ");
        }
    }

    /**
     * calculates how much damage the attack is gonna do to the selected target
     */
    public void attack(Player target) {

        long damage = strengthCheck();
        System.out.println();
        System.out.println(this.name + " attacks " + target.name + " for " + damage + " damage ");
        System.out.println();

        long hurt = damage - target.block;

        if (hurt < 0) {
            hurt = 0;
        }
        
        
        if (target.block > 0) { // if there is any block
            System.out.println(target.name + " blocks " + target.block); // print out how much block there is

            if (damage >= target.block / 2) { // if damage is at least half of block, block is halved
                System.out.print(target.name + "'s block is weakened from " + target.block);
                target.block = Math.round(target.block / 2);
                System.out.println(" to " + target.block);
            }

            System.out.println();

        }

        System.out.println(target.name + " takes " + hurt + " damage ");
        
        target.takeDamage(hurt);
    }

    /**
     * returns a value from 0% -> 200% of strength
     */
    public long strengthCheck() {

        long variance = Math.round((Math.random() - Math.random()) * 10) * 10; // variance is how many percent ( in
        // steps of 10% at a time ) more/less of
        // strength that result is gonna be

        long result = Math.round(strength * ((100 + variance) / 100.0)); // result is randomly selected on a scale of 0%
        // -> 200% of strength

        return result;

    }

    /**
     * ( inverted takeDamage() )
     */
    public void addHealing(int addedHealing) {
        takeDamage(-addedHealing);
    }

    /**
     * returns the hp left as a number.
     */
    public double getHp() {
        double playerHp = hpMax * (hpPercent / 100.0);
        return Math.round(playerHp);
    }

    /**
     * prints out character name
     */
    public void showName() {
        System.out.println("Name: " + name);
    }

    /**
     * prints out character level & xp
     */
    public void showProgress() {
        System.out.println("Level: " + lvl);
        System.out.println("xp: " + xp + "/" + xpPerLvl);
        // System.out.println("[" + "#".repeat(xp) + "-".repeat(100 - xp) + "]" );
    }

    /**
     * prints out the amount of time each category has been boosted already
     */
    public void showParentStats() {
        System.out.println("mind: " + mind);
        System.out.println("body: " + body);
        System.out.println("spirit (luck): " + spirit);
    }

    /**
     * prints out character hp
     */
    public void showHp() {
        System.out.println(name + "'s hp: " + getHp() + "/" + hpMax + " (" + hpPercent + "%" + ")");
    }

    /**
     * prints out character stats
     */
    public void showAll() {

        System.out.println("\n ====== CHARACTER STATISTICS ======");

        showName();
        showProgress();
        showHp();

        System.out.println("Strength: " + strength);

        System.out.println("Keys collected:" + getKeyCount() + "/" + KeyType.values().length);

        showKeyStatus();

        System.out.println("===============================");

    }

    public boolean collectKey(KeyType key) {
        return keys.add(key);
    }

    public boolean hasKey(KeyType key) {
        return keys.contains(key);
    }

    public int getKeyCount() {
        return keys.size();
    }

    private void showKeyStatus() {

        System.out.println("\n------ COLLECTED KEYS ------");

        for (KeyType keyType : KeyType.values()) {

            if (hasKey(keyType)) {

                System.out.println(keyType + " Key: [Collected]");
            } else {

                System.out.println(keyType + " Key: [Missing]");
            }
        }
    }

}
