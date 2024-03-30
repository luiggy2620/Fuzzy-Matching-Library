package models;

import lombok.*;

public class AgeClassification {
    private @Getter @Setter int minAge;
    private @Getter @Setter int maxAge;

    public AgeClassification(int minAge, int maxAge) {
        this.minAge = minAge;
        this.maxAge = maxAge;
    }

}
