package com.intuit.fuzzymatcher.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Movie {
    private int id;
    private String name;
    private String description;
    private int durationTime;
    private String[] category;
    private String[] languages;
    private AgeClassification ageClassification;

    public Movie(int id, String name, String description, int durationTime, String[] category, String[] languages, AgeClassification ageClassification) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.durationTime = durationTime;
        this.category = category;
        this.languages = languages;
        this.ageClassification = ageClassification;
    }


}
