package com.intuit.fuzzymatcher.models;

import lombok.*;

import java.util.Arrays;
import java.util.Date;

@Getter
@Setter
public class User {
    private int id;
    private String name;
    private Date birthdate;
    private CategoryFrequency[] categoryFrequencyList;
    private String[] languages;
    private int rankOfTime;

    public User(int id, String name, Date birthdate, CategoryFrequency[] categoryFrequencyList, String[] languages, int rankOfTime) {
        this.id = id;
        this.name = name;
        this.birthdate = birthdate;
        this.categoryFrequencyList = categoryFrequencyList;
        this.languages = languages;
        this.rankOfTime = rankOfTime;
    }

    @Override
    public String toString() {
        return name +
                "\nborn in: " + birthdate +
                "\ncategories: " + Arrays.toString(categoryFrequencyList) +
                "\nlanguages: " + Arrays.toString(languages) +
                "\ntime: " + rankOfTime;
    }
}
