package com.intuit.fuzzymatcher.matching_algorithms;

/**
 * The JaroWinkler class provides methods to calculate the similarity between two strings using the Jaro-Winkler algorithm.
 * using the Jaro-Winkler algorithm.
 */
public class JaroWinkler implements Matcherable<String, String> {

    /**
     * Calculates the similarity between two text strings using the Jaro-Winkler algorithm.
     *
     * @param wordOne First string.
     * @param wordTwo Second text string.
     * @return The similarity score between the two strings, ranging from 0 to 1.
     * A score of 1 indicates perfect similarity, while a score of 0 indicates that the strings are completely different.
     * indicates that the strings are completely different.
     */
    @Override
    public double compare(String wordOne, String wordTwo) {
        if (isNullOrEmpty(wordOne, wordTwo)) {
            return 0;
        }

        if (wordOne.equals(wordTwo)) {
            return 1;
        }

        int lengthWordOne = wordOne.length();
        int lengthWordOnTwo = wordTwo.length();

        int matchDistance = calculateMatchDistance(lengthWordOne, lengthWordOnTwo);

        boolean[] wordOneMatches = new boolean[lengthWordOne];
        boolean[] wordTwoMatches = new boolean[lengthWordOnTwo];

        int matches = countMatches(wordOne, wordTwo, lengthWordOne, lengthWordOnTwo,
                matchDistance, wordOneMatches, wordTwoMatches);

        if (matches == 0) {
            return 0;
        }

        int transpositions = countTranspositions(wordOne, wordTwo, lengthWordOne, lengthWordOnTwo,
                wordOneMatches, wordTwoMatches);

        double jaro = calculateJaro(matches, lengthWordOne, lengthWordOnTwo, transpositions);

        int prefix = calculateCommonPrefix(wordOne, wordTwo, lengthWordOne, lengthWordOnTwo);

        double winkler = calculateWinkler(jaro, prefix);

        return winkler;
    }

    /**
     * Checks if either of the input strings is null or empty.
     *
     * @param wordOne The first string to check.
     * @param wordTwo The second string to check.
     * @return {@code true} if either of the strings is null or empty, {@code false} otherwise.
     */
    private boolean isNullOrEmpty(String wordOne, String wordTwo) {
        return wordOne == null || wordTwo == null || wordOne.isEmpty() || wordTwo.isEmpty();
    }

    /**
     * Calculates the match distance based on the lengths of the input strings.
     *
     * @param lengthWordOne The length of the first string.
     * @param lengthWordTwo The length of the second string.
     * @return The calculated match distance.
     */
    private int calculateMatchDistance(int lengthWordOne, int lengthWordTwo) {
        return Math.max(lengthWordOne, lengthWordTwo) / 2 - 1;
    }

    /**
     * Counts the number of matches between the characters of two strings.
     *
     * @param wordOne The first string.
     * @param wordTwo The second string.
     * @param lengthWordOne    The length of the first string.
     * @param lengthWordTwo    The length of the second string.
     * @param matchDistance The calculated match distance.
     * @param wordOneMatches     An array to mark matches in the first string.
     * @param wordTwoMatches     An array to mark matches in the second string.
     * @return The number of matches found.
     */
    private int countMatches(String wordOne, String wordTwo, int lengthWordOne, int lengthWordTwo, int matchDistance,
                             boolean[] wordOneMatches, boolean[] wordTwoMatches) {
        int matches = 0;
        for (int i = 0; i < lengthWordOne; i++) {
            int start = Math.max(0, i - matchDistance);
            int end = Math.min(i + matchDistance + 1, lengthWordTwo);

            for (int j = start; j < end; j++) {
                if (!wordTwoMatches[j] && wordOne.charAt(i) == wordTwo.charAt(j)) {
                    wordOneMatches[i] = true;
                    wordTwoMatches[j] = true;
                    matches++;
                    break;
                }
            }
        }
        return matches;
    }

    /**
     * Counts the number of transpositions between the characters of two strings.
     *
     * @param wordOne    The first string.
     * @param wordTwo    The second string.
     * @param lengthWordOne       The length of the first string.
     * @param lengthWordTwo       The length of the second string.
     * @param wordOneMatches  An array marking matches in the first string.
     * @param wordTwoMatches  An array marking matches in the second string.
     * @return The number of transpositions found.
     */
    private int countTranspositions(String wordOne, String wordTwo, int lengthWordOne, int lengthWordTwo,
                                    boolean[] wordOneMatches, boolean[] wordTwoMatches) {
        int transpositions = 0;
        int j = 0;
        for (int i = 0; i < lengthWordOne; i++) {
            if (wordOneMatches[i]) {
                while (j < lengthWordTwo && !wordTwoMatches[j]) {
                    j++;
                }
                if (j < lengthWordTwo && wordOne.charAt(i) != wordTwo.charAt(j)) {
                    transpositions++;
                }
                j++;
            }
        }
        return transpositions;
    }

    /**
     * Calculates the Jaro similarity coefficient.
     *
     * @param matches        The number of matches between the strings.
     * @param lengthWordOne           The length of the first string.
     * @param lengthWordTwo           The length of the second string.
     * @param transpositions The number of transpositions between the strings.
     * @return The Jaro similarity coefficient.
     */
    private double calculateJaro(int matches, int lengthWordOne, int lengthWordTwo, int transpositions) {
        return ((double) matches / lengthWordOne + (double) matches /
                lengthWordTwo + (double) (matches - transpositions) / matches) / 3;
    }

    /**
     * Calculates the length of the common prefix between two strings.
     *
     * @param wordOne The first string.
     * @param wordTwo The second string.
     * @param lengthWordOne    The length of the first string.
     * @param lengthWordTwo    The length of the second string.
     * @return The length of the common prefix.
     */
    private int calculateCommonPrefix(String wordOne, String wordTwo, int lengthWordOne, int lengthWordTwo) {
        int prefix = 0;
        while (prefix < Math.min(4, Math.min(lengthWordOne, lengthWordTwo)) &&
                wordOne.charAt(prefix) == wordTwo.charAt(prefix)) {
            prefix++;
        }
        return prefix;
    }

    /**
     * Calculates the Winkler modification of the Jaro similarity coefficient.
     *
     * @param jaro   The Jaro similarity coefficient.
     * @param prefix The length of the common prefix.
     * @return The Winkler similarity coefficient.
     */
    private double calculateWinkler(double jaro, int prefix) {
        return jaro + (prefix * 0.1 * (1 - jaro));
    }
}
