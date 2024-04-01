package models;

import lombok.*;

@Getter
@Setter
public class Category {
    private String category;
    private int frequency;

    public Category(String category, int frequency) {
        this.category = category;
        this.frequency = frequency;
    }

}
