package models;

import java.util.ArrayList;

public class User {
    private int id;
    private String name;
    private String birthdate;
    private ArrayList<Category> categoryFrequencyList;
    private ArrayList<String> languages;
    private int rankOfTime;

    public User(int id, String name, String birthdate, ArrayList<Category> categoryFrequencyList, ArrayList<String> languages, int rankOfTime) {
        this.id = id;
        this.name = name;
        this.birthdate = birthdate;
        this.categoryFrequencyList = categoryFrequencyList;
        this.languages = languages;
        this.rankOfTime = rankOfTime;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(String birthdate) {
        this.birthdate = birthdate;
    }

    public ArrayList<Category> getCategoryFrequencyList() {
        return categoryFrequencyList;
    }

    public void setCategoryFrequencyList(ArrayList<Category> categoryFrequencyList) {
        this.categoryFrequencyList = categoryFrequencyList;
    }

    public ArrayList<String> getLanguages() {
        return languages;
    }

    public void setLanguages(ArrayList<String> languages) {
        this.languages = languages;
    }

    public int getRankOfTime() {
        return rankOfTime;
    }

    public void setRankOfTime(int rankOfTime) {
        this.rankOfTime = rankOfTime;
    }

    public void addWatchedMovie(String category, int frequency) {
        categoryFrequencyList.add(new Category(category, frequency));
    }
}
