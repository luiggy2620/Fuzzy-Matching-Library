package com.intuit.fuzzymatcher.util.generators;

import java.util.Random;

public class IdentifierGenerator {

    private Random rand;

    public IdentifierGenerator() {
        rand = new Random();
    }

    public int generateUniqueId() {
        return rand.nextInt(901) + 100;
    }

}
