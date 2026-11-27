public class Player {

    // Character variables

    String name; // name of character

    int lvl; // what level the character is at
    int xp; // how many % close the character is to leveling up

    int hpPercent; // how many % remain
    int hpMax; // maximum possible hp

    /** Creates player instance */
    Player() {
        name = System.console().readLine("name: ");

        lvl = 0;
        xp = 0;

        hpPercent = 100;
        hpMax = 100;
    }

    /** returns the hp left as a number. */
    float getHp() {
        double hp = hpMax * (hpPercent / 100.0);
        return Math.round(hp);
    }

    /**
     * translates damage into Percent of hpMax,
     * removes that much from hpPercent
     */
    void takeDamage(int damage) {
        double damagePercent = (damage * 100.0) / hpMax;
        hpPercent -= (Math.round(damagePercent));
    }

    void takeHealing(int healing){
        takeDamage(-healing);
    }

    /** prints out all/most character stats */
    void characterSheet() {
        System.out.println();
        System.out.println("Name: " + name);
        System.out.println("Level: " + lvl);
        System.out.println("xp: " + xp + "/100");
        // System.out.println("[" + "#".repeat(xp) + "-".repeat(100 - xp) + "]" );
        System.out.println("hp: " + hpPercent + "%" + " ( " + getHp() + "/" + hpMax + ")");
        System.out.println();

    }

}