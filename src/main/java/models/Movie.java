package models;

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

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getDurationTime() {
        return durationTime;
    }

    public String[] getCategory() {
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

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDurationTime(int durationTime) {
        this.durationTime = durationTime;
    }

    public void setCategory(String[] category) {
        this.category = category;
    }

    public void setLanguages(String[] languages) {
        this.languages = languages;
    }

    public void setAgeClassification(AgeClassification ageClassification) {
        this.ageClassification = ageClassification;
    }
}
