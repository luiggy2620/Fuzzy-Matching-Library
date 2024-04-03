package com.intuit.fuzzymatcher.function;

import com.intuit.fuzzymatcher.domain.Element;
import com.intuit.fuzzymatcher.domain.Token;
import com.intuit.fuzzymatcher.exception.MatchException;
import com.intuit.fuzzymatcher.models.CategoryFrequency;
import com.intuit.fuzzymatcher.models.AgeClassification;
import com.intuit.fuzzymatcher.util.Utils;
import org.apache.commons.codec.language.Soundex;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * A functional interface to Tokenize Elements
 */
public class TokenizerFunction {

    private static final Soundex soundex = new Soundex();

    public static Function<Element, Stream<Token>> valueTokenizer() {
        return (element -> Stream.of(new Token(element.getPreProcessedValue(), element)));
    }

    public static Function<Element<String>, Stream<Token<String>>> wordTokenizer() {
        return (element) -> Arrays.stream(element.getPreProcessedValue().split("\\s+"))
                .map(token -> new Token<String>(token, element));
    }

    public static Function<Element<String>, Stream<Token<String>>> wordSoundexEncodeTokenizer() {
        return (element) -> Arrays.stream(element.getPreProcessedValue().toString().split("\\s+"))
                .map(val -> {
                    String code = val;
                    if (!Utils.isNumeric(val)) {

                        code = soundex.encode(val);
                        if (code.equals("")) {
                            code = val;
                        }
                    }
                    // System.out.println(val +"->" + code);
                    return code;
                }).map(token -> new Token<String>(token, element));
    }

    public static Function<Element<String>, Stream<Token<String>>> triGramTokenizer() {
        return (element) -> getNGramTokens(3, element);
    }

    public static Function<Element<String>, Stream<Token<String>>> decaGramTokenizer() {
        return (element) -> getNGramTokens(10, element);
    }


    public static Stream<Token<String>> getNGramTokens(int size, Element element) {
        Object elementValue = element.getPreProcessedValue();
        String elementValueStr;
        if (elementValue instanceof String) {
            elementValueStr = (String) elementValue;
        } else {
            throw new MatchException("Unsupported data type");
        }
        return Utils.getNGrams(elementValueStr, size).map(str -> new Token<String>(str, element));

    }

    public static Function<Element<String>, Stream<Token<String>>> chainTokenizers(Function<Element<String>, Stream<Token<String>>>... tokenizers) {
        return element -> Arrays.stream(tokenizers).flatMap(fun -> fun.apply(element));
    }

    /**
     * Generates tokens from an element containing an array of preprocessed strings.
     *
     * @return A function that takes an element containing an array of preprocessed strings and returns a stream of tokens.
     * Each token contains a string and a reference to the original element from which the token was generated.
     */
    public static Function<Element<String[]>, Stream<Token<String>>> generateTokens() {
        return (element) -> Arrays.stream(element.getPreProcessedValue())
                .map(token -> new Token<String>(token, element));
    }

    /**
     * This method generates a tokenizer to convert a list of frequencies into a
     * stream of tokens where the token is a category of the list of frequency categories
     * and its element is the list of frequency categories.
     *
     * @return a tokenizer for a list of category frequencies.
     */
    public static Function<Element<CategoryFrequency[]>, Stream<Token<String>>> categoryTokenizer() {
        return elem ->
                Arrays.stream(elem.getPreProcessedValue()).map(item ->
                        new Token<>(item.getCategory(), elem)
                );
    }

    /**
     * The ageGenerateTokens() method generates a tokenizer that converts an Element<AgeClassification>
     * element into a Stream of tokens. Each token has an integer value representing an age and a reference
     * to the corresponding Element<AgeClassification> element.
     * 
     * @return a tokenizer that generates a Stream of tokens for the ages.
     */
    public static Function<Element<AgeClassification>, Stream<Token<Integer>>> ageGenerateTokens() {
    return (element) -> {
        int minAge = element.getPreProcessedValue().getMinAge();
        int maxAge = element.getPreProcessedValue().getMaxAge();
        List<Token<Integer>> tokens = new ArrayList<>();

        for (int i = minAge; i <= maxAge; i++) {
            tokens.add(new Token<>(i, element));
        }

        return tokens.stream();
    };
}

    public static Function<Element<String[]>, Stream<Token<String>>> ageGenerateTokens() {
        return (element) -> Arrays.stream(element.getPreProcessedValue())
                .mapToInt(Integer::parseInt)
                .mapToObj(token -> new Token<String>(String.valueOf(token), element)); // Convierte los enteros a tokens
    }
}
