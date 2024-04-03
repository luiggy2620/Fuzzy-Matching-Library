package com.intuit.fuzzymatcher;

import com.intuit.fuzzymatcher.component.MatchService;
import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Element;
import com.intuit.fuzzymatcher.domain.Match;
import com.intuit.fuzzymatcher.models.AgeClassification;
import static com.intuit.fuzzymatcher.domain.ElementType.*;
import static com.intuit.fuzzymatcher.function.PreProcessFunction.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class App {

    public static void main(String[] args) {

        AgeClassification b = new AgeClassification(1, 4);
 
        AgeClassification ag = new AgeClassification(1, 4);
        
        Function<AgeClassification, String[]> asd = ageRangePreprocessing();
        List<Document> documentList = Arrays.asList(ag).stream().map(ageClassification -> {
            return new Document.Builder("1")
                    .addElement(new Element.Builder<AgeClassification>()
                            .setValue(ageClassification)
                            .setType(AGE_CLASSIFICATION)
                            .setPreProcessingFunction(ageRangePreprocessing())
                            .createElement())
                    .createDocument();
        }).collect(Collectors.toList());

        System.out.println("RESUL  " + documentList.get(0));
       




    }
}
