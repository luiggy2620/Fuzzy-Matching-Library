package com.intuit.fuzzymatcher;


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
import com.intuit.fuzzymatcher.function.PreProcessFunction;
import com.intuit.fuzzymatcher.function.TokenizerFunction;

import static com.intuit.fuzzymatcher.domain.ElementType.*;
public class App {

    static int id = 0;
        public static void main(String[] args) {
        Document toCompare = new Document.Builder(id + "")
                .addElement(new Element.Builder<AgeClassification>()
                        .setValue(new AgeClassification(1, 13))
                        .setType()
                        .setPreProcessingFunction(ageRangePreprocessing())
                        .setTokenizerFunction(generateTokens())
                        .createElement())
                .createDocument();

        AgeClassification[] ageClassifications = new AgeClassification[]{
                new AgeClassification(1, 13),
                new AgeClassification(1, 4),
                new AgeClassification(0, 100),
                new AgeClassification(13, 18)
        };

        List<Document> documentList = Arrays.asList(ageClassifications).stream().map(num -> {
            id++;
            return new Document.Builder(id + "")
                    .addElement(new Element.Builder<AgeClassification>()
                            .setValue(num)
                            .setType(TEXT)
                            .setPreProcessingFunction(ageRangePreprocessing())
                            .setTokenizerFunction(generateTokens())
                            .createElement())
                    .createDocument();
        }).collect(Collectors.toList());

        MatchService matchService = new MatchService();
        Map<String, List<Match<Document>>> result = matchService.applyMatchByDocId(toCompare, documentList);

        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                System.out.println("source: " + match.getData().getKey() + " - match with: " + match.getMatchedWith().getKey() + " - " + match.getScore().getResult());
            });
        });
    }
    }
}
