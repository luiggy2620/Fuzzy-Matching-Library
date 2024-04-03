package com.intuit.fuzzymatcher;

import com.intuit.fuzzymatcher.component.MatchService;
import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Element;
import com.intuit.fuzzymatcher.domain.Match;
import com.intuit.fuzzymatcher.domain.Token;
import com.intuit.fuzzymatcher.models.AgeClassification;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static com.intuit.fuzzymatcher.function.PreProcessFunction.*;
import static com.intuit.fuzzymatcher.function.TokenizerFunction.*;

import static com.intuit.fuzzymatcher.domain.ElementType.TEXT;

public class App {

    public static void main(String[] args) {

 
        AgeClassification[] ag = new AgeClassification[]{
            new AgeClassification(1, 13),
            new AgeClassification(1, 4),
            new AgeClassification(0, 100),
            new AgeClassification(13, 18)
    };        

        List<Document> documentList = Arrays.asList(ag).stream().map(ageClassification -> {
            return new Document.Builder("1")
                    .addElement(new Element.Builder<AgeClassification>()
                            .setValue(ageClassification)
                            .setType(TEXT)
                            .setPreProcessingFunction(ageRangePreprocessing())
                            .setTokenizerFunction(ageGenerateTokens())
                            .createElement())
                    .createDocument();
        }).collect(Collectors.toList());

        System.out.println("RESUL  " + documentList.get(0));
       




    }
}
