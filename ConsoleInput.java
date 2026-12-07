public class ConsoleInput {

    /**
     * keeps asking the user the text inside 'text'
     * until the user types a number
     * no smaller than 'minimum',
     * and no larger than 'maximum'
     */
    static int numberInput(int minimum, int maximum, String text) {
        int choice; // where the users inputed integer gets stored
        String prompt = "choice: "; // this variables text changes when the user makes an input-error
        while (true) { // keeps asking until the input fullfils the critera

            try { // make sure the users input can be parsed from string to int
                choice = Integer.parseInt(System.console().readLine(text + prompt)); // try to save the users inputed
                                                                                     // string as a parsed int
                if (choice >= minimum && choice <= maximum) { // make sure its not to big or to small
                    break; // breaks the loop when the input fullfils the criteria
                } else { // if it is to big or to small, try and nudge the user in the right direction
                    prompt = "(type a number in the range of " + minimum + " -> " + maximum + " ): ";
                }
            } catch (Exception e) { // if the input contains something other than a number, ask the user to try
                                    // again
                prompt = "(type only the number of the thing you're trying to select): ";
            }

            System.out.println();

        }

        return choice; // send back the acceptable response from the user
    }

}
