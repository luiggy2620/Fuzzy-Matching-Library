package models;

import lombok.*;

import java.util.ArrayList;

public class User {
    private @Getter @Setter int id;
    private @Getter @Setter String name;
    private @Getter @Setter String birthdate;
    private @Getter @Setter ArrayList<Category> categoryFrequencyList;
    private @Getter @Setter ArrayList<String> languages;
    private @Getter @Setter int rankOfTime;

    public User(int id, String name, String birthdate, ArrayList<Category> categoryFrequencyList, ArrayList<String> languages, int rankOfTime) {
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
