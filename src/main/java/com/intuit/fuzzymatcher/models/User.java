package com.intuit.fuzzymatcher.models;

import lombok.*;

import java.util.ArrayList;
import java.util.Date;

@Getter
@Setter
public class User {
    private int id;
    private String name;
    private Date birthdate;
    private ArrayList<Category> categoryFrequencyList;
    private ArrayList<String> languages;
    private int rankOfTime;

    public User(int id, String name, Date birthdate, ArrayList<Category> categoryFrequencyList, ArrayList<String> languages, int rankOfTime) {
        this.id = id;
        this.name = name;
        this.birthdate = birthdate;
        this.categoryFrequencyList = categoryFrequencyList;
        this.languages = languages;
        this.rankOfTime = rankOfTime;
    }

    public void addWatchedMovie(String category, int frequency) {
        categoryFrequencyList.add(new Category(category, frequency));
    }
}
