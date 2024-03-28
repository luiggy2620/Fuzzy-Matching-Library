package models;

import java.util.ArrayList;
import java.util.Map;

public class User {
    private int id;
    private String name;
    private int age;
    private Map<String, Integer> categoryFrequencyList;
    private ArrayList<String> languages;
    private int rankOfTime;

    public User(int id, String name, int age, Map<String, Integer> categoryFrequencyList, ArrayList<String> languages, int rankOfTime) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.categoryFrequencyList = categoryFrequencyList;
        this.languages = languages;
        this.rankOfTime = rankOfTime;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCategoryFrequencyList(Map<String, Integer> categoryFrequencyList) {
        this.categoryFrequencyList = categoryFrequencyList;
    }

    public void setLanguages(ArrayList<String> languages) {
        this.languages = languages;
    }

    public void setRankOfTime(int rankOfTime) {
        this.rankOfTime = rankOfTime;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Map<String, Integer> getCategoryFrequencyList() {
        return categoryFrequencyList;
    }

    public ArrayList<String> getLanguages() {
        return languages;
    }

    public int getRankOfTime() {
        return rankOfTime;
    }

    public void addWatchedMovie(String category, int frequency) {
        categoryFrequencyList.put(category, frequency);
    }
}
