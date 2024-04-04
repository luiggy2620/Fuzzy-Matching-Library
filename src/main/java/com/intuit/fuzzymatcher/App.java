package com.intuit.fuzzymatcher;

import static com.intuit.fuzzymatcher.domain.ElementType.AGE_CLASSIFICATION;
import static com.intuit.fuzzymatcher.domain.ElementType.AGE_RANGE;
import static com.intuit.fuzzymatcher.domain.ElementType.NUMBER_IN_RANGE;
import static com.intuit.fuzzymatcher.domain.ElementType.TEXT;
import static com.intuit.fuzzymatcher.function.TokenizerFunction.ageGenerateTokens;
import static com.intuit.fuzzymatcher.function.TokenizerFunction.userAgeGenerateTokens;
import static com.intuit.fuzzymatcher.function.TokenizerFunction.generateTokens;

import java.util.Date;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.intuit.fuzzymatcher.component.MatchService;
import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Element;
import com.intuit.fuzzymatcher.domain.Match;
import com.intuit.fuzzymatcher.domain.Token;
import com.intuit.fuzzymatcher.models.AgeClassification;
import com.intuit.fuzzymatcher.models.CategoryFrequency;
import com.intuit.fuzzymatcher.models.User;
import com.intuit.fuzzymatcher.util.data_loader.UserLoader;
import com.intuit.fuzzymatcher.util.generators.NumRangeGenerator;
import com.intuit.fuzzymatcher.util.parsers.DateParser;

import static com.intuit.fuzzymatcher.function.PreProcessFunction.*;

public class App {

    static int id = 0;

    public static void main(String[] args) {
        UserLoader userLoader = new UserLoader();
        List<User> userList = userLoader.getUsers();
        
        
User userRef = new User(
                10000,
                "Luiggy Mamani",
                new DateParser().textToDate("2019-01-01"),
                new CategoryFrequency[]{
                        new CategoryFrequency("Action", 10),
                        new CategoryFrequency("Crime", 5),
                        new CategoryFrequency("Comedy", 5),
                },
                new String[]{
                        "English", "Spanish"
                },
                90
        );

        LocalDate birthLocalDate = userRef.getBirthdate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        
        // Obtener la fecha actual
        LocalDate currentDate = LocalDate.now();
        
        // Calcular la diferencia de años entre la fecha actual y la fecha de nacimiento
        Period period = Period.between(birthLocalDate, currentDate);
        
        // Obtener el número de años de la diferencia
        int age = period.getYears();
        System.out.println(age);
        String[] a = NumRangeGenerator.generateInt(age, 2);
        for(int i = 0; i < 4; i ++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();

        Document toCompare = new Document.Builder(id + "")
                .addElement(new Element.Builder<Date>()
                        .setValue(userRef.getBirthdate())
                        .setType(AGE_RANGE)
                        .setPreProcessingFunction(userAgeRangePreprocessing())
                        .setTokenizerFunction(generateTokens())
                        .createElement())
                .createDocument();
                System.out.println(toCompare.getElements());

        AgeClassification[] ageClassifications = new AgeClassification[]{
                new AgeClassification(1, 6),
                new AgeClassification(1, 4),
                new AgeClassification(0, 100),
                new AgeClassification(13, 18)
        };

        List<Document> documentList = Arrays.asList(ageClassifications).stream().map(num -> {
            id++;
            return new Document.Builder(id + "")
                    .addElement(new Element.Builder<AgeClassification>()
                            .setValue(num)
                            .setType(AGE_CLASSIFICATION)
                            .setPreProcessingFunction(ageRangePreprocessing())
                            .setTokenizerFunction(ageGenerateTokens())
                            .createElement())
                    .createDocument();
        }).collect(Collectors.toList());

        MatchService matchService = new MatchService();
        Map<String, List<Match<Document>>> result = matchService.applyMatchByDocId(toCompare, documentList);
            System.out.println("kjadnkdjadnjs");
        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                System.out.println("source: " + match.getData().getKey() + " - match with: " + match.getMatchedWith().getKey() + " - " + match.getScore().getResult());
            });
        });
        
        
    }
}
