package com.intuit.fuzzymatcher.matching_algorithms;

public interface Matcherable<R, C> {

    public double compare(R ref, C toCompare);

}
