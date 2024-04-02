package com.intuit.fuzzymatcher.models;

import lombok.*;

@Getter
@Setter
public class AgeClassification {
    private int minAge;
    private int maxAge;

    public AgeClassification(int minAge, int maxAge) {
        this.minAge = minAge;
        this.maxAge = maxAge;
    }

}
