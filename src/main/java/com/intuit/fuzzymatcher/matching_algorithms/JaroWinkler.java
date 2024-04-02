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
        if (wordOne == null || wordTwo == null || wordOne.isEmpty() || wordTwo.isEmpty()) {
            return 0;
        }

        if (wordOne.equals(wordTwo)) {
            return 1;
        }

        int len1 = wordOne.length();
        int len2 = wordTwo.length();

        int matchDistance = Math.max(len1, len2) / 2 - 1;

        boolean[] s1Matches = new boolean[len1];
        boolean[] s2Matches = new boolean[len2];

        int matches = 0;
        for (int i = 0; i < len1; i++) {
            int start = Math.max(0, i - matchDistance);
            int end = Math.min(i + matchDistance + 1, len2);

            for (int j = start; j < end; j++) {
                if (!s2Matches[j] && wordOne.charAt(i) == wordTwo.charAt(j)) {
                    s1Matches[i] = true;
                    s2Matches[j] = true;
                    matches++;
                    break;
                }
            }
        }

        if (matches == 0) {
            return 0;
        }

        int transpositions = 0;
        int j = 0;
        for (int i = 0; i < len1; i++) {
            if (s1Matches[i]) {
                while (j < len2 && !s2Matches[j]) {
                    j++;
                }
                if (j < len2 && wordOne.charAt(i) != wordTwo.charAt(j)) {
                    transpositions++;
                }
                j++;
            }
        }

        double jaro = ((double) matches / len1 + (double) matches / len2 + (double) (matches - transpositions) / matches) / 3;

        int prefix = 0;
        while (prefix < Math.min(4, Math.min(len1, len2)) && wordOne.charAt(prefix) == wordTwo.charAt(prefix)) {
            prefix++;
        }

        double winkler = jaro + (prefix * 0.1 * (1 - jaro));

        return winkler;
    }

}
