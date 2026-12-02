public class Combat {

    static void goblinFight(Player player) {

        Player goblin = new Player("the goblin");

        // goblin customization goes here, for example 'goblin.maxHp += 40'

        int roundsPerTurn = 3;

        String options = """

                1. attack
                2. block

                """;

        while (true) {

            if (player.alive) { // as long as your hp is > 0%

                player.block = 0; // resets the players block at the start of their turn

                System.out.println(player.name + "'s turn");

                for (int i = 1; i <= 3; i++) { // you get 3 actions per turn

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
                System.out.println();
                System.console().readLine(player.name + "'s turn is over, press ENTER to continue: "); // lets the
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
                // you lose screen here
            }

            if (goblin.alive) {

                System.out.println(goblin.name + "'s turn");

                for (int i = 1; i <= 3; i++) { // the goblin is to dumb to block, and will use all 3 of its actions to
                                               // attack.

                    System.out.println();
                    goblin.attack(player);
                    player.showHp();
                }

                System.out.println();
                System.console().readLine(goblin.name + "'s turn is over, press ENTER to continue: "); // lets the
                                                                                                       // player read
                                                                                                       // the goblin's
                                                                                                       // actions before
                                                                                                       // starting their
                                                                                                       // turn
                System.out.println();
                System.out.println();
                System.out.println();

            } else {
                // you win room screen here
            }

        }

    }

}
