package models;

import java.util.ArrayList;
import java.util.Map;

public class Movie {
    private int id;
    private String name;
    private int description;
    private String durationTime;
    private String category;
    private String[] languages;
    private AgeClassification ageClassification;

    public Movie(int id, String name, int description, String durationTime, String category, String[] languages, AgeClassification ageClassification) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.durationTime = durationTime;
        this.category = category;
        this.languages = languages;
        this.ageClassification = ageClassification;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getDescription() {
        return description;
    }

    public String getDurationTime() {
        return durationTime;
    }

    public String getCategory() {
        return category;
    }

    public String[] getLanguages() {
        return languages;
    }

    public AgeClassification getAgeClassification() {
        return ageClassification;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(int description) {
        this.description = description;
    }

    public void setDurationTime(String durationTime) {
        this.durationTime = durationTime;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setLanguages(String[] languages) {
        this.languages = languages;
    }

    public void setAgeClassification(AgeClassification ageClassification) {
        this.ageClassification = ageClassification;
    }
}
