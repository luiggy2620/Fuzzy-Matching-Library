package com.intuit.fuzzymatcher.util.generators;

/**
 * This class has the responsibility of generating the range that has a number.
 */
public class NumRangeGenerator {

    /**
     * This method generates the range of the number in an array of strings.
     *
     * @param num is the reference number to obtain the range.
     * @param range is the range from which the number will be generated.
     * @return the list of numbers that are in the range of the number.
     */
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

    public static String[] generateInt(int num, int range) {
        int totalRange = (range * 2) + 1;
        int min = num - range;
        String[] numbers = new String[totalRange];
        for (int i = 0; i < totalRange; i++) {
            numbers[i] = String.valueOf(min);
            min++;
        }

        for(int i =0;i<totalRange;i++){
            System.out.println(numbers[i]);
        }
        return numbers;
    }
}
