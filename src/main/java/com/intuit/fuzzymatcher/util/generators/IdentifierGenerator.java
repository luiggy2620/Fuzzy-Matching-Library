package com.intuit.fuzzymatcher.util.generators;

import java.util.Random;

/**
 * This class is responsible for generating unique identifiers.
 */
public class IdentifierGenerator {

    private Random random;

    public IdentifierGenerator() {
        random = new Random();
    }

    /**
     * Generates a unique identifier.
     *
     * @return an integer representing the unique identifier
     */
    public int generateUniqueId() {
        return random.nextInt(901) + 100;
    }

}
