package com.intuit.fuzzymatcher.util.generators;

public class NumRangeGenerator {

    public static String[] generate(int num, int range) {
        int totalRange = (range * 2) + 1;
        double min = num - range;
        String[] numbers = new String[totalRange];
        for (int i = 0; i < totalRange; i++) {
            numbers[i] = String.valueOf(min);
            min++;
        }

        return numbers;
    }

}
