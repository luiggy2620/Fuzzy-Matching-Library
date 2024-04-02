package com.intuit.fuzzymatcher.models;

import lombok.*;

@Getter
@Setter
public class CategoryFrequency {
    private String category;
    private int frequency;

    public CategoryFrequency(String category, int frequency) {
        this.category = category;
        this.frequency = frequency;
    }

    @Override
    public String toString() {
        return category + "(" + frequency + ")";
    }
}
