package game.utility;

import java.util.Random;

/**
 * Utility class to determine if a random event occurs based on a specified chance percentage.
 * This class provides a method to evaluate whether an event with a given probability (0-100%) happens.
 */
public class RandomChance {

    /**
     * Random number generator used to calculate chance outcomes.
     */
    private static final Random random = new Random();

    /**
     * The lower boundary for the chance percentage (0%).
     */
    private static final int LOWER_BOUNDARY = 0;

    /**
     * The upper boundary for the chance percentage (100%).
     */
    private static final int UPPER_BOUNDARY = 100;

    /**
     * Determines if an event occurs based on a given chance percentage.
     * The method generates a random integer within the range [0, 99] and compares it with the chance percentage.
     * If the generated number is less than the specified percentage, the event is considered to have occurred.
     *
     * @param chancePercentage the percentage chance (0-100) of the event happening
     * @return true if the event occurs, false otherwise
     * @throws IllegalArgumentException if the chance percentage is not between 0 and 100 inclusive
     */
    public static boolean isEventHappening(int chancePercentage) {
        if (chancePercentage < LOWER_BOUNDARY || chancePercentage > UPPER_BOUNDARY) {
            throw new IllegalArgumentException("Chance percentage must be between 0 and 100 inclusive.");
        }
        return random.nextInt(UPPER_BOUNDARY) < chancePercentage;
    }

}
