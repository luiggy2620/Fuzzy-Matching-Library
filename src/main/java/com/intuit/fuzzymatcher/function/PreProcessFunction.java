package com.intuit.fuzzymatcher.function;

import com.intuit.fuzzymatcher.component.Dictionary;
import com.intuit.fuzzymatcher.models.CategoryFrequency;
import com.intuit.fuzzymatcher.models.AgeClassification;
import com.intuit.fuzzymatcher.util.Utils;
import com.intuit.fuzzymatcher.util.generators.NumRangeGenerator;
import org.apache.commons.lang3.StringUtils;

import java.lang.reflect.Array;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Date;
import java.util.Objects;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * A functional interface to pre-process the elements. These function are applied to element.value String's
 */

public class PreProcessFunction<T> {

    /**
     * Uses Apache commons StringUtils trim method
     *
     * @return the function to perform trim
     */
    public static Function<String, String> trim() {
        return (str) -> StringUtils.trim(str);
    }

    /**
     * Uses Apache commons StringUtils lowerCase method
     *
     * @return the function to perform toLowerCase
     */
    public static Function<String, String> toLowerCase() {
        return (str) -> StringUtils.lowerCase(str);
    }

    /**
     * replaces all non-numeric characters in a string
     *
     * @return the function to perform numericValue
     */
    public static Function<String, String> numericValue() {
        return (str) -> str.replaceAll("[^0-9]", "");
    }

    /**
     * removes special characters in a string
     *
     * @return the function to perform removeSpecialChars
     */
    public static Function<String, String> removeSpecialChars() {
        return (str) -> str.replaceAll("[^A-Za-z0-9 ]+", "");
    }

    /**
     * Used for emails, remove everything after the '@' character
     *
     * @return the function to perform removeDomain
     */
    public static Function<String, String> removeDomain() {
        return str -> {
            if (StringUtils.contains(str, "@")) {
                int index = str.indexOf('@');
                return str.substring(0, index);
            }
            return str;
        };
    }

    /**
     * applies both "RemoveSpecialChars" and also "addressNormalization" functions
     *
     * @return the function to perform addressPreprocessing
     */
    public static Function<String, String> addressPreprocessing() {
        return (str) -> removeSpecialChars().andThen(addressNormalization()).apply(str);
    }

    /**
     * applies "removeTrailingNumber", "removeSpecialChars" and "nameNormalization" functions
     *
     * @return the function to perform namePreprocessing
     */
    public static Function<String, String> namePreprocessing() {
        return (str) -> removeTrailingNumber().andThen(removeSpecialChars()).andThen(nameNormalization()).apply(str);
    }

    /**
     * Uses "address-dictionary" to normalize commonly uses string in addresses
     * eg. "st.", "street", "ave", "avenue"
     *
     * @return the function to perform addressNormalization
     */
    public static Function<String, String> addressNormalization() {
        return str -> Utils.getNormalizedString(str, Dictionary.addressDictionary);
    }

    /**
     * Removes numeric character from the end of a string
     *
     * @return the function to perform removeTrailingNumber
     */
    public static Function<String, String> removeTrailingNumber() {
        return (str) -> str.replaceAll("\\d+$", "");
    }

    /**
     * Uses "name-dictionary" to remove common prefix and suffix in user names. like "jr", "sr", etc
     * It also removes commonly used words in company names "corp", "inc", etc
     *
     * @return the function to perform nameNormalization
     */
    public static Function<String, String> nameNormalization() {
        return str -> Utils.getNormalizedString(str, Dictionary.nameDictionary);
    }

    /**
     * For a 10 character string, it prefixes it with US international code of "1".
     *
     * @return the function to perform usPhoneNormalization
     */
    public static Function<String, String> usPhoneNormalization() {
        return str -> numericValue().andThen(s -> (s.length() == 10) ? "1" + s : s).apply(str);
    }

    /**
     * removes all characters and retains only double numbers
     *
     * @return PreProcessFunction
     */
    public static Function numberPreprocessing() {
        return (obj) -> {
            if (obj instanceof String) {
                String str = obj.toString();
                Pattern pattern = Pattern.compile("-?\\d+(\\.\\d+)?");
                Matcher matcher = pattern.matcher(str);
                return matcher.find() ? matcher.group() : str;
            } else {
                return none().apply(obj);
            }

        };
    }

    /**
     * Does nothing, used for already preprocessed values
     *
     * @return PreProcessFunction
     */
    public static Function none() {
        return obj -> obj;
    }

    /**
     * This method will preprocess a number to generate numbers that are in a specific range.
     *
     * @param range is the range in which the numbers will be generated.
     * @return a function that will preprocess the number.
     */
    public static Function<Number, String[]> numberInRangePreprocessing(int range) {
        return (num) -> {
            String str = num.toString();
            int pointIndex = str.lastIndexOf('.');
            String pathWithoutExt = pointIndex != -1 ? str.substring(0, pointIndex) : str;
            int number = Integer.parseInt(pathWithoutExt);
            return NumRangeGenerator.generate(number, range);
        };
    }

    /**
     * This method will generate a function to preprocess in a range of 20 numbers.
     *
     * @return a function that will preprocess the number.
     */
    public static Function<Number, String[]> numberInRangePreprocessing() {
        return numberInRangePreprocessing(20);
    }


    /**
     * Returns a Function that removes spaces from a string.
     * Spaces are defined as any whitespace character (space, tab, newline)
     *
     * @return A Function that removes spaces from a string.
     */
    public static Function<String, String> removeSpaces() {
        return (obj) -> obj.replaceAll("\\s+", "");
    }

    public static Function<String, String> removeSpecialArrayChar() {
        return (str) -> str.replaceAll("[^a-z0-9]+", "");
    }


    public static Function<String[], String[]> arrayPreprocessing() {
        return (array) -> {
            Function<String, String> preprocessingPipeline = (str) -> {
                str = str.toLowerCase();
                str = removeSpecialArrayChar().apply(str);
                str = str.trim();
                str = removeSpaces().apply(str);
                return str;
            };

            return Arrays.stream(array)
                    .map(preprocessingPipeline)
                    .toArray(String[]::new);
        };
    }

    public static Function<CategoryFrequency[], String[]> justCategoriesPreprocessor() {
        return categoryFrequencies -> {
            String[] categories = new String[categoryFrequencies.length];
            for (int i = 0; i < categories.length; i++) {
                categories[i] = categoryFrequencies[i].getCategory();
            }

            return categories;
        };
    }

    public static Function<AgeClassification, AgeClassification> ageRangePreprocessing() {
        return (ageClassification) -> ageClassification;
    }

    public static Function<Date, String[]> userAgeRangePreprocessing(int range) {
        return (age) -> {
            LocalDate birth = age.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            System.out.println(birth + "qwe" + age);
            LocalDate actualDate = LocalDate.now();
            System.out.println(actualDate);
            Period period = Period.between(birth, actualDate);
            System.out.println(period);
            int actualAge = period.getYears();
            System.out.println("DJ KADNKJD" + actualAge);
            return NumRangeGenerator.generateInt(actualAge, range);
        };
    }
    public static Function<Date, String[]> userAgeRangePreprocessing() {
        return userAgeRangePreprocessing(2);
    }

}
