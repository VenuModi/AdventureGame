public class Player {

    // Character variables

    String name; // name of character

    int lvl; // what level the character is at
    int xp; // how many % close the character is to leveling up

    int xpPerLvl = 100; // how much xp is required to go up one level

    int hpPercent; // how many % remain
    int hpMax; // maximum possible hp

    /** Creates player instance */
    Player() {
        name = System.console().readLine("name: "); // the player writes the name they want into the console

        lvl = 0;
        xp = 0;

        hpPercent = 100;
        hpMax = 100;
    }

    /** adds 'addedXp' amount of xp to the character */
    void addXp(int addedXp) {

        xp += addedXp;

        while (xp > xpPerLvl) {
            xp -= xpPerLvl;
            lvlUp();
        }

    }

    /** TODO: ADD METHOD DESCRIPTION HERE */
    void lvlUp() {
        lvl += 1;

        System.out.println();
        System.out.println("LEVEL UP!");

        String options = """
                what would you like to boost?
                1. mind
                2. body
                3. spirit (luck)
                """;
        int[] range = { 1, 3 };

        int choice = ConsoleInput.numberInput(range[0], range[1], options);

    }

    /**
     * translates damage into Percent of hpMax,
     * removes that much from hpPercent
     */
    void addDamage(int addedDamage) {
        double damagePercent = (addedDamage * 100.0) / hpMax;
        hpPercent -= (Math.round(damagePercent));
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

    /** prints out character hp */
    void showHp() {
        System.out.println("hp: " + getHp() + "/" + hpMax + " (" + hpPercent + "%" + ")");
    }

    /** prints out character stats */
    void showAll() {
        System.out.println();
        showName();
        showProgress();
        showHp();
        System.out.println();

    }

}