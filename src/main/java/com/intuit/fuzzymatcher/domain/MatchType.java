package com.intuit.fuzzymatcher.domain;

public enum MatchType {
    EQUALITY,
    NEAREST_NEIGHBORS,
    JARO_WINKLER, // implemented by our group
    CATEGORY_FREQUENCIES; // implemented by our group
}
