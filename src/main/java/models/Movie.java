package models;

import lombok.Getter;
import lombok.Setter;

public class Movie {
    private @Getter @Setter int id;
    private @Getter @Setter String name;
    private @Getter @Setter String description;
    private @Getter @Setter int durationTime;
    private @Getter @Setter String[] category;
    private @Getter @Setter String[] languages;
    private @Getter @Setter AgeClassification ageClassification;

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
