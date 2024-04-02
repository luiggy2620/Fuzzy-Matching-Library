package com.intuit.fuzzymatcher.matching_algorithms;

import com.intuit.fuzzymatcher.models.CategoryFrequency;

import java.util.Arrays;
import java.util.List;

/**
 * This class is responsible for managing the process of matching category frequency lists.
 */
public class CategoryFrequencyMatcher implements Matcherable<CategoryFrequency[], CategoryFrequency[]> {

    /**
     * This method will calculate the score of the matching of two objects.
     *
     * @param categoriesRef is the reference object to do the matching.
     * @param categoriesToCompare is the object to compare to do the matching.
     * @return the result of the matching as a score.
     */
    @Override
    public double compare(CategoryFrequency[] categoriesRef, CategoryFrequency[] categoriesToCompare) {
        List<CategoryFrequency> refList = Arrays.asList(categoriesRef);
        List<CategoryFrequency> compareList = Arrays.asList(categoriesToCompare);

        double categoryScore = matchingOfCategories(refList, compareList);
        double frequencyScore = matchingOfFrequencies(refList, compareList);

        return categoryScore * frequencyScore;
    }

    /**
     * This method will calculate the matching score by the number of similar categories.
     *
     * @param refList is the reference list to do the matching just by categories.
     * @param compareList is the list to compare to do the matching just by categories.
     * @return score by the number of similar categories.
     */
    private double matchingOfCategories(List<CategoryFrequency> refList, List<CategoryFrequency> compareList) {
        long matchingCategoriesCount = refList.stream()
                .filter(ref -> compareList.stream()
                        .anyMatch(cur -> cur.getCategory().equals(ref.getCategory())))
                .count();
        return (double) matchingCategoriesCount / refList.size();
    }

    /**
     * This method will calculate the matching score by the number of frequencies.
     *
     * @param refList is the reference list to do the matching just by the frequencies.
     * @param compareList is the list to compare to do the matching just by the frequencies.
     * @return score by the number of frequencies.
     */
    private double matchingOfFrequencies(List<CategoryFrequency> refList, List<CategoryFrequency> compareList) {
        double frequencyScore = 0;

        for (CategoryFrequency ref : refList) {
            CategoryFrequency toCompare = compareList.stream()
                    .filter(c -> c.getCategory()
                            .equals(ref.getCategory()))
                    .findFirst().orElse(null);

            if (toCompare != null) {
                double maxFrequency = Math.max(ref.getFrequency(), toCompare.getFrequency());
                double frequencyDifference = Math.abs(ref.getFrequency() - toCompare.getFrequency());
                frequencyScore += 1.0 - (frequencyDifference / maxFrequency);
            }
        }
        frequencyScore /= refList.size();

        return frequencyScore;
    }

}
