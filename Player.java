public class Player {

    // Character variables

    String name; // name of character

    int lvl; // what level the character is at
    int xp; // how many % close the character is to leveling up

    int xpPerLvl = 100; // how much xp is required to go up one level

    int mind;
    int body;
    int spirit;

    int hpPercent; // how many % remain
    int hpMax; // maximum possible hp

    /** Creates player instance */
    Player() {
        name = System.console().readLine("name: "); // the player writes the name they want into the console

        lvl = 0;
        xp = 0;

        mind = 0;

        body = 0;
        hpPercent = 100;
        hpMax = 100;

        spirit = 0;
    }

    /** adds 'addedXp' amount of xp to the character */
    void addXp(int addedXp) {

        xp += addedXp;

        while (xp > xpPerLvl) {
            xp -= xpPerLvl;
            lvlUp();
        }

    }

    /** Triggers the level up screen */
    void lvlUp() {

        System.out.print("LEVEL UP! from level " + lvl);
        lvl += 1;
        System.out.println(" to level " + lvl);

        System.out.println();
        showParentStats();
        System.out.println();

        String options = """
                what would you like to boost?
                1. mind
                2. body
                3. spirit (luck)
                """;
        int[] range = { 1, 3 };

        int choice = ConsoleInput.numberInput(range[0], range[1], options);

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

    void boostMind(int boost) { // bost all mind stats
        mind += 1;
    }

    void boostBody(int boost) { // boost all body stats
        body += 1;
        hpMax *= (1 + (boost / 10.0));
    }

    void boostSpirit(int boost) { // boost all luck stats
        spirit += 1;
    }

    /**
     * translates damage into Percent of hpMax,
     * removes that much from hpPercent
     */
    void addDamage(int addedDamage) {
        double damagePercent = (addedDamage * 100.0) / hpMax;
        hpPercent -= (Math.round(damagePercent));

        if (hpPercent <= 0) {
            // NOTE: 'you lose screen' goes here when it is finished
        }
    }

    /** ( inverted addDamage() ) */
    void addHealing(int addedHealing) {
        addDamage(-addedHealing);
    }

    /** returns the hp left as a number. */
    float getHp() {
        double playerHp = hpMax * (hpPercent / 100.0);
        return Math.round(playerHp);
    }

    /** prints out character name */
    void showName() {
        System.out.println("Name: " + name);
    }

    /** prints out character level & xp */
    void showProgress() {
        System.out.println("Level: " + lvl);
        System.out.println("xp: " + xp + "/100");
        // System.out.println("[" + "#".repeat(xp) + "-".repeat(100 - xp) + "]" );
    }

    /** prints out the amount of time each category has been boosted already */
    void showParentStats() {
        System.out.println("mind: " + mind);
        System.out.println("body: " + body);
        System.out.println("spirit (luck): " + spirit);
    }

    /** prints out character hp */
    void showHp() {
        System.out.println("hp: " + getHp() + "/" + hpMax + " (" + hpPercent + "%" + ")");
    }

    /** prints out character stats */
    void showAll() {
        showName();
        showProgress();
        showHp();

    }

}