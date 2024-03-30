package models;

import lombok.*;

public class Category {
    private @Getter @Setter String category;
    private @Getter @Setter int frequency;

    public Category(String category, int frequency) {
        this.category = category;
        this.frequency = frequency;
    }

}
