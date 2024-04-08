package com.intuit.fuzzymatcher.domain;


import java.util.function.Function;

import static com.intuit.fuzzymatcher.domain.MatchType.*;
import static com.intuit.fuzzymatcher.function.PreProcessFunction.*;
import static com.intuit.fuzzymatcher.function.TokenizerFunction.*;

/**
 * Enum to define different types of Element.
 * This is used only to categorize the data, and apply functions at different stages of match.
 * The functions, can be overridden from Element class using the appropriate setters at the time of creation.
 */
public enum ElementType {
    NAME,
    TEXT,
    ADDRESS,
    EMAIL,
    PHONE,
    NUMBER,
    DATE,
    AGE,
    NUMBER_IN_RANGE, // implemented by our group
    ARRAY_OF_STRINGS, // implemented by our group
    CATEGORY_FREQUENCY, // implemented by our group
    TEXT_JARO_WINKLER,
    SEQUELS,
    USER_AGE, // implemented by our group
    AGE_CLASSIFICATION;

    protected Function getPreProcessFunction() {
        switch (this) {
            case NAME:
                return namePreprocessing();
            case TEXT_JARO_WINKLER:
            case TEXT:
            case SEQUELS:
                return removeSpecialChars();
            case ADDRESS:
                return addressPreprocessing();
            case EMAIL:
                return removeDomain();
            case PHONE:
                return usPhoneNormalization();
            case NUMBER:
            case AGE:
                return numberPreprocessing();
            case ARRAY_OF_STRINGS:
                return arrayPreprocessing();
            case AGE_CLASSIFICATION:
                return ageRangePreprocessing();
            case NUMBER_IN_RANGE:
                return numberInRangePreprocessing();
            case USER_AGE:
            case CATEGORY_FREQUENCY:
            default:
                return none();
        }
    }

    protected Function getTokenizerFunction() {
        switch (this) {
            case NAME:
                return wordSoundexEncodeTokenizer();
            case TEXT_JARO_WINKLER:
            case TEXT:
            case SEQUELS:
                return wordTokenizer();
            case ADDRESS:
                return wordSoundexEncodeTokenizer();
            case EMAIL:
                return triGramTokenizer();
            case PHONE:
                return decaGramTokenizer();
            case AGE_CLASSIFICATION:
                return ageGenerateTokens();
            case ARRAY_OF_STRINGS:
            case NUMBER_IN_RANGE:
                return generateTokens();
            case CATEGORY_FREQUENCY:
                return categoryTokenizer();
            case USER_AGE:
                return userAgeRangeTokens();
            default:
                return valueTokenizer();
        }
    }

    protected MatchType getMatchType() {
        switch (this) {
            case TEXT_JARO_WINKLER:
                return JARO_WINKLER;
            case SEQUELS:
                return MOVIE_SEQUELS;
            case NUMBER:
            case DATE:
            case AGE:
            case AGE_CLASSIFICATION:
            case USER_AGE:
                return NEAREST_NEIGHBORS;
            default:
                return EQUALITY;
        }
    }
}
