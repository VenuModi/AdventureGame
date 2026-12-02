public class Combat {

    static String tutorialString = """

            COMBAT TUTORIAL:

            There are 3 actions per turn for both you and your opponent,
            these actions can be used either to ATTACK or BLOCK.

            The ATTACK action will deal DAMAGE to the enemy's HEALTH.

            The BLOCK action will increase your BLOCK until the start of your next turn,
            Your amount of BLOCK will remove that amount of DAMAGE from the enemy's attacks,
            if your enemy's attack is more than half of your BLOCK your BLOCK will decrease by 50%.

            The amount value inside both actions come from a your characters STRENGTH
            combined with a modifier from -100% to +100% that is randomized every time.

            Your STRENGTH increases every time you level up BODY.

            You win when you bring the opponents health down to 0,
            you lose if the opponent brings your health down to 0.

            """;

    static String options = """

            1. attack
            2. block

            """;

    static void goblinFight(Player player) {

        Player goblin = new Player("the goblin");

        // goblin customization goes here, for example 'goblin.maxHp += 40'

        int roundsPerTurn = 3;

        System.out.println(tutorialString);
        System.out.println("you are fighting: " + '"' + goblin.name + '"');
        System.out.println();

        while (true) {

            // this whole thing should probably be broken out into its own method called
            // playerTurn() or something like that
            if (player.alive) { // as long as your hp is > 0%

                player.block = 0; // resets the players block at the start of their turn

                System.out.println(player.name + "'s turn");

                for (int i = 1; i <= roundsPerTurn; i++) { // you get 3 actions per turn

                    if (!goblin.alive) { // if the opponent is already dead skip the rest of the actions
                        break;
                    }

                    System.out.println();

                    int choice = ConsoleInput.numberInput(1, 2,
                            "action " + i + "/" + roundsPerTurn + " (per turn) " + options);

                    if (choice == 1) {
                        System.out.println();
                        player.attack(goblin);
                        goblin.showHp();
                    }

                    if (choice == 2) {
                        System.out.println();
                        player.block += player.strengthCheck(); // you can choose block multiple times a turn
                        System.out.println(player.name + "'s block: " + player.block);
                    }

                }
                if (goblin.alive) { // honestly this is not the best code, but it works, 
                    System.out.println();
                    System.console().readLine(player.name + "'s turn is over, press ENTER to continue: "); // lets the
                }
                // player read
                // their final
                // turn before
                // starting the
                // next's
                System.out.println();
                System.out.println();
                System.out.println();
            }

            else {
                break;
                // you lose screen here
            }

            if (goblin.alive) {

                System.out.println(goblin.name + "'s turn");

                for (int i = 1; i <= roundsPerTurn; i++) { // the goblin is to dumb to block, and will use all 3 of its
                                                           // actions to attack.

                    if (!player.alive) { // if the player is already dead skip the rest of the actions
                        break;
                    }

                    System.out.println();
                    goblin.attack(player);
                    player.showHp();
                }

                if (player.alive){
                    System.out.println();
                    System.console().readLine(goblin.name + "'s turn is over, press ENTER to continue: "); // lets the
                }
                                                                                                       // player read
                                                                                                       // the goblin's
                                                                                                       // actions before
                                                                                                       // starting their
                                                                                                       // turn
                System.out.println();
                System.out.println();
                System.out.println();

            } else {
                break;
                // you win room screen here
            }

        }

    }

}
