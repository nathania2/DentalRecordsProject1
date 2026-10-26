import java.util.Scanner;

/**
 * Records the teeth of one Florida family and lets the user print,
 * extract a tooth, and report the family's root canal indices.
 * @author Mahi Dawit
 * @version 1.0
 */
public class DentalRecords {

    /**
     * The maximum number of people in a family.
     */
    private static final int MAX_PEOPLE = 6;

    /**
     * The maximum number of teeth in one layer.
     */
    private static final int MAX_TEETH = 8;

    /**
     * The number of layers of teeth (uppers and lowers).
     */
    private static final int NUM_LAYERS = 2;

    /**
     * The index of the upper teeth in the teeth array.
     */
    private static final int UPPER = 0;

    /**
     * The index of the lower teeth in the teeth array.
     */
    private static final int LOWER = 1;

    /**
     * The names of the layers, in the same order as the teeth array.
     */
    private static final String[] LAYER_NAMES = {"Uppers", "Lowers"};

    /**
     * The letter for an incisor.
     */
    private static final char INCISOR = 'I';

    /**
     * The letter for a bicuspid.
     */
    private static final char BICUSPID = 'B';

    /**
     * The letter for a missing tooth.
     */
    private static final char MISSING = 'M';

    /**
     * The menu option to print the family's teeth.
     */
    private static final char PRINT = 'P';

    /**
     * The menu option to extract a tooth.
     */
    private static final char EXTRACT = 'E';

    /**
     * The menu option to report the root canal indices.
     */
    private static final char ROOT = 'R';

    /**
     * The menu option to exit the program.
     */
    private static final char EXIT = 'X';

    /**
     * The printf format for prompts, padded so the colons line up.
     */
    private static final String PROMPT_FORMAT = "%-44s: ";

    /**
     * Runs the Floridian Tooth Records program.
     * @param args The command line arguments (not used)
     */
    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);
        int numPeople;
        String[] names;
        char[][][] teeth;
        char option;

        // Display the welcome message
        System.out.println("Welcome to the Floridian Tooth Records");
        System.out.println("--------------------------------------");

        // Get the number of people, then make the arrays that size
        numPeople = getNumberOfPeople(keyboard);
        names = new String[numPeople];
        teeth = new char[numPeople][NUM_LAYERS][];

        // Get each person's name and teeth
        getFamilyData(keyboard, names, teeth);

        // Process menu options until the user chooses to exit
        do {
            System.out.println();
            option = getMenuOption(keyboard);
            switch (option) {
                case PRINT:
                    System.out.println();
                    printFamilyTeeth(names, teeth);
                    break;
                case EXTRACT:
                    extractTooth(keyboard, names, teeth);
                    break;
                case ROOT:
                    reportRootCanals(teeth);
                    break;
                case EXIT:
                    System.out.println();
                    System.out.println(
                            "Exiting the Floridian Tooth Records :-)");
                    break;
                default:
                    // Cannot happen, getMenuOption only returns valid options
                    break;
            }
        } while (option != EXIT);

    } // end of main

    /**
     * Gets the number of people in the family, asking again until it is
     * between 1 and MAX_PEOPLE.
     * @param keyboard The Scanner to read input from
     * @return The number of people in the family
     */
    private static int getNumberOfPeople(Scanner keyboard) {

        int numPeople;

        // Ask for the number of people
        System.out.printf(PROMPT_FORMAT, "Please enter number of people in the family");
        numPeople = keyboard.nextInt();

        // Keep asking until the number is between 1 and MAX_PEOPLE
        while (numPeople < 1 || numPeople > MAX_PEOPLE) {
            System.out.printf(PROMPT_FORMAT, "Invalid number of people, try again");
            numPeople = keyboard.nextInt();
        }

        return numPeople;

    } // end of getNumberOfPeople

    /**
     * Gets the name, uppers and lowers for every person in the family.
     * @param keyboard The Scanner to read input from
     * @param names The array to store the names in
     * @param teeth The array to store the teeth in
     */
    private static void getFamilyData(Scanner keyboard, String[] names, char[][][] teeth) {

        int person;

        // For each person, get their name, uppers and lowers
        for (person = 0; person < names.length; person++) {
            names[person] = getName(keyboard, person + 1);
            teeth[person][UPPER] = getTeeth(keyboard, "uppers", names[person]);
            teeth[person][LOWER] = getTeeth(keyboard, "lowers", names[person]);
        }

    } // end of getFamilyData

    /**
     * Gets the name of one family member.
     * @param keyboard The Scanner to read input from
     * @param memberNumber The family member's number, starting at 1
     * @return The family member's name
     */
    private static String getName(Scanner keyboard, int memberNumber) {

        String name;

        // Ask for the name
        System.out.printf(PROMPT_FORMAT, "Please enter the name for family member " + memberNumber);
        name = keyboard.next();

        return name;

    } // end of getName

    /**
     * Gets one layer of teeth, asking again until every tooth is I, B or M
     * and there are at most MAX_TEETH teeth.
     * @param keyboard The Scanner to read input from
     * @param layerName The name of the layer, "uppers" or "lowers"
     * @param name The name of the family member
     * @return The teeth, one upper case character per tooth
     */
    private static char[] getTeeth(Scanner keyboard, String layerName, String name) {

        String toothString;
        boolean validTypes;
        char[] layerTeeth;
        int index;

        // Ask for the teeth
        System.out.printf(PROMPT_FORMAT, "Please enter the " + layerName + " for " + name);

        // Keep reading until the types are valid and there aren't too many
        do {
            toothString = keyboard.next().toUpperCase();

            // Check every tooth is I, B or M
            validTypes = true;
            for (index = 0; index < toothString.length(); index++) {
                if (toothString.charAt(index) != INCISOR && toothString.charAt(index) != BICUSPID && toothString.charAt(index) != MISSING) {
                    validTypes = false;
                }
            }

            // Show the right error message if the teeth are not valid
            if (!validTypes) {
                System.out.printf(PROMPT_FORMAT, "Invalid teeth types, try again");
            } else if (toothString.length() > MAX_TEETH) {
                System.out.printf(PROMPT_FORMAT, "Too many teeth, try again");
            }
        } while (!validTypes || toothString.length() > MAX_TEETH);

        // Copy each tooth into an array of characters
        layerTeeth = new char[toothString.length()];
        for (index = 0; index < toothString.length(); index++) {
            layerTeeth[index] = toothString.charAt(index);
        }

        return layerTeeth;

    } // end of getTeeth

    /**
     * Gets a menu option, asking again until it is P, E, R or X. Options
     * are accepted in upper and lower case.
     * @param keyboard The Scanner to read input from
     * @return The menu option, in upper case
     */
    private static char getMenuOption(Scanner keyboard) {

        String input;
        char option;
        boolean valid;

        // Ask for the menu option
        System.out.printf(PROMPT_FORMAT, "(P)rint, (E)xtract, (R)oot, e(X)it");

        // Keep reading until the option is one letter: P, E, R or X
        do {
            input = keyboard.next().toUpperCase();
            option = input.charAt(0);
            valid = input.length() == 1 && (option == PRINT || option == EXTRACT || option == ROOT || option == EXIT);
            if (!valid) {
                System.out.printf(PROMPT_FORMAT, "Invalid menu option, try again");
            }
        } while (!valid);

        return option;

    } // end of getMenuOption

    /**
     * Prints every family member's name, uppers and lowers.
     * @param names The family members' names
     * @param teeth The family members' teeth
     */
    private static void printFamilyTeeth(String[] names, char[][][] teeth) {

        int person;
        int layer;

        // For each person, print their name and then each layer
        for (person = 0; person < names.length; person++) {
            System.out.println(names[person]);
            for (layer = 0; layer < NUM_LAYERS; layer++) {
                printLayer(LAYER_NAMES[layer], teeth[person][layer]);
            }
        }

    } // end of printFamilyTeeth

    /**
     * Prints one layer of teeth on one line, numbered from 1.
     * @param layerName The name of the layer, "Uppers" or "Lowers"
     * @param layerTeeth The teeth in the layer
     */
    private static void printLayer(String layerName, char[] layerTeeth) {

        int tooth;

        // Print the layer name, then each tooth number and type
        System.out.print("  " + layerName + ":");
        for (tooth = 0; tooth < layerTeeth.length; tooth++) {
            System.out.print("  " + (tooth + 1) + ":" + layerTeeth[tooth]);
        }
        System.out.println();

    } // end of printLayer

    /**
     * Extracts one tooth by asking which family member, which layer and
     * which tooth, then changing that tooth to missing.
     * @param keyboard The Scanner to read input from
     * @param names The family members' names
     * @param teeth The family members' teeth, changed by the extraction
     */
    private static void extractTooth(Scanner keyboard, String[] names, char[][][] teeth) {

        int person;
        int layer;
        int toothNumber;

        // Find out which tooth to extract
        person = getFamilyMember(keyboard, names);
        layer = getLayer(keyboard);
        toothNumber = getToothNumber(keyboard, teeth[person][layer]);

        // Change that tooth to missing (tooth numbers start at 1)
        teeth[person][layer][toothNumber - 1] = MISSING;

    } // end of extractTooth

    /**
     * Gets the name of a family member, asking again until the name is in
     * the family. Names are matched ignoring upper and lower case.
     * @param keyboard The Scanner to read input from
     * @param names The family members' names
     * @return The position of the family member in the names array
     */
    private static int getFamilyMember(Scanner keyboard, String[] names) {

        String name;
        int person;
        int index;

        // Ask for the family member
        System.out.printf(PROMPT_FORMAT, "Which family member");

        // Keep reading until the name is found in the family
        do {
            name = keyboard.next();

            // Look for the name, -1 means it was not found
            person = -1;
            for (index = 0; index < names.length; index++) {
                if (names[index].equalsIgnoreCase(name)) {
                    person = index;
                }
            }

            if (person == -1) {
                System.out.printf(PROMPT_FORMAT, "Invalid family member, try again");
            }
        } while (person == -1);

        return person;

    } // end of getFamilyMember

    /**
     * Gets the tooth layer, asking again until it is U or L. The layer is
     * accepted in upper and lower case.
     * @param keyboard The Scanner to read input from
     * @return UPPER for the uppers or LOWER for the lowers
     */
    private static int getLayer(Scanner keyboard) {

        String layer;
        int layerIndex;

        // Ask for the layer
        System.out.printf(PROMPT_FORMAT, "Which tooth layer (U)pper or (L)ower");
        layer = keyboard.next().toUpperCase();

        // Keep asking until the layer is U or L
        while (!layer.equals("U") && !layer.equals("L")) {
            System.out.printf(PROMPT_FORMAT, "Invalid layer, try again");
            layer = keyboard.next().toUpperCase();
        }

        // Turn the letter into the row of the teeth array
        if (layer.equals("U")) {
            layerIndex = UPPER;
        } else {
            layerIndex = LOWER;
        }

        return layerIndex;

    } // end of getLayer

    /**
     * Gets the number of the tooth to extract, asking again until it is in
     * the layer and that tooth is not already missing.
     * @param keyboard The Scanner to read input from
     * @param layerTeeth The teeth in the chosen layer
     * @return The tooth number, starting at 1
     */
    private static int getToothNumber(Scanner keyboard, char[] layerTeeth) {

        int toothNumber;
        boolean valid;

        // Ask for the tooth number
        System.out.printf(PROMPT_FORMAT, "Which tooth number");

        // Keep reading until the number is in range and the tooth is there
        do {
            toothNumber = keyboard.nextInt();
            valid = false;
            if (toothNumber < 1 || toothNumber > layerTeeth.length) {
                System.out.printf(PROMPT_FORMAT,
                        "Invalid tooth number, try again");
            } else if (layerTeeth[toothNumber - 1] == MISSING) {
                System.out.printf(PROMPT_FORMAT,
                        "Missing tooth, try again");
            } else {
                valid = true;
            }
        } while (!valid);

        return toothNumber;

    } // end of getToothNumber

    /**
     * Reports the family's root canal indices, which are the roots of
     * Ix^2 + Bx - M, where I, B and M are the family's numbers of
     * incisors, bicuspids and missing teeth.
     * @param teeth The family members' teeth
     */
    private static void reportRootCanals(char[][][] teeth) {

        int incisors;
        int bicuspids;
        int missing;
        double squareRoot;

        // Count each type of tooth in the whole family
        incisors = countTeeth(teeth, INCISOR);
        bicuspids = countTeeth(teeth, BICUSPID);
        missing = countTeeth(teeth, MISSING);

        // With no incisors the equation is Bx - M = 0, so there is at most
        // one root, and the quadratic formula would divide by zero
        if (incisors == 0) {
            if (bicuspids == 0) {
                System.out.println("No root canals");
            } else {
                System.out.printf("%-22s%.2f\n", "One root canal at",
                        (double) missing / bicuspids);
            }
        } else {
            // Use the quadratic formula, B*B + 4*I*M is never negative
            squareRoot = Math.sqrt(bicuspids * bicuspids
                    + 4.0 * incisors * missing);
            System.out.printf("%-22s%.2f\n", "One root canal at",
                    (-bicuspids + squareRoot) / (2.0 * incisors));
            System.out.printf("%-22s%.2f\n", "Another root canal at",
                    (-bicuspids - squareRoot) / (2.0 * incisors));
        }

    } // end of reportRootCanals

    /**
     * Counts how many teeth of one type the whole family has.
     * @param teeth The family members' teeth
     * @param toothType The type of tooth to count, I, B or M
     * @return The number of teeth of that type
     */
    private static int countTeeth(char[][][] teeth, char toothType) {

        int count;
        int person;
        int layer;
        int tooth;

        // Go through every person, every layer and every tooth
        count = 0;
        for (person = 0; person < teeth.length; person++) {
            for (layer = 0; layer < NUM_LAYERS; layer++) {
                for (tooth = 0; tooth < teeth[person][layer].length;
                     tooth++) {
                    if (teeth[person][layer][tooth] == toothType) {
                        count++;
                    }
                }
            }
        }

        return count;

    } // end of countTeeth

} // end of DentalRecords