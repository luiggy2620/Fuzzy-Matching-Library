package com.intuit.fuzzymatcher.matching_algorithms;

/**
 * This interface will be implemented in the classes where they can match objects.
 *
 * @param <R> is the reference object to do the matching.
 * @param <C> is the object to compare to do the matching.
 */
public interface Matcherable<R, C> {

    /**
     * This method will calculate the score of the matching of two objects.
     *
     * @param ref is the reference object to do the matching.
     * @param toCompare is the object to compare to do the matching.
     * @return the result of the matching as a score.
     */
    public double compare(R ref, C toCompare);

}
