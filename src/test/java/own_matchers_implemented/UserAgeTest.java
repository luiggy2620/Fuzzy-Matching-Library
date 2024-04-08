package own_matchers_implemented;

import com.intuit.fuzzymatcher.component.MatchService;
import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Element;
import com.intuit.fuzzymatcher.domain.Match;
import com.intuit.fuzzymatcher.models.AgeClassification;

import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import com.intuit.fuzzymatcher.util.parsers.DateParser;
import java.util.Date;

import static com.intuit.fuzzymatcher.domain.ElementType.*;
import static com.intuit.fuzzymatcher.function.PreProcessFunction.*;
import static com.intuit.fuzzymatcher.function.TokenizerFunction.userAgeRangeTokens;
import static org.junit.Assert.assertEquals;

public class UserAgeTest {
    private int id;
    private int found;
    private Document toCompare;

    @Before
    public void setup() {
        id = 0;
        found = 0;
        toCompare = new Document.Builder(id + "")
                .addElement(new Element.Builder<Date>()
                        .setValue(new DateParser().textToDate("2019-01-01"))
                        .setType(USER_AGE)
                        .createElement())
                .createDocument();
    }

    @Test
    public void TestEqualsDate() {
        Date[] input = {new DateParser().textToDate("2019-01-01"), new DateParser().textToDate("2019-01-01")};

        List<Document> documentList = Arrays.asList(input).stream().map(num -> {
            id++;
            return new Document.Builder(id + "")
                    .addElement(new Element.Builder<Date>()
                            .setValue(num)
                            .setType(USER_AGE)
                            .createElement())
                    .createDocument();
        }).collect(Collectors.toList());

        MatchService matchService = new MatchService();
        Map<String, List<Match<Document>>> result = matchService.applyMatchByDocId(toCompare, documentList);

        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                found++;
            });
        });

        assertEquals(2, found);
    }

    @Test
    public void TestDiferentDate() {
        Date[] input = {new DateParser().textToDate("2009-01-01"), new DateParser().textToDate("1829-01-01")};

        List<Document> documentList = Arrays.asList(input).stream().map(num -> {
            id++;
            return new Document.Builder(id + "")
                    .addElement(new Element.Builder<Date>()
                            .setValue(num)
                            .setType(USER_AGE)
                            .createElement())
                    .createDocument();
        }).collect(Collectors.toList());

        MatchService matchService = new MatchService();
        Map<String, List<Match<Document>>> result = matchService.applyMatchByDocId(toCompare, documentList);

        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                found++;
            });
        });

        assertEquals(0, found);
    }

    @Test
    public void TestSimilarDate() {
        Date[] input = {
            new DateParser().textToDate("2017-01-01"),
            new DateParser().textToDate("2020-01-01"),
            new DateParser().textToDate("2024-01-01")};

        List<Document> documentList = Arrays.asList(input).stream().map(num -> {
            id++;
            return new Document.Builder(id + "")
                    .addElement(new Element.Builder<Date>()
                            .setValue(num)
                            .setType(USER_AGE)
                            .createElement())
                    .createDocument();
        }).collect(Collectors.toList());

        MatchService matchService = new MatchService();
        Map<String, List<Match<Document>>> result = matchService.applyMatchByDocId(toCompare, documentList);

        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                found++;
            });
        });

        assertEquals(1, found);
    }
}
