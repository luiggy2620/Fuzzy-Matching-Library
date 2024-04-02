package own_matchers_implemented;

import com.intuit.fuzzymatcher.component.MatchService;
import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Element;
import com.intuit.fuzzymatcher.domain.Match;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.intuit.fuzzymatcher.domain.ElementType.NUMBER_IN_RANGE;
import static com.intuit.fuzzymatcher.function.PreProcessFunction.numberInRangePreprocessing;
import static org.junit.Assert.assertEquals;

public class NumberInRangeTest {

    private int id;
    private int found;
    private Document toCompare;

    @Before
    public void setup() {
        id = 0;
        found = 0;
        toCompare = new Document.Builder(id + "")
                .addElement(new Element.Builder<Number>()
                        .setValue(50)
                        .setType(NUMBER_IN_RANGE)
                        .createElement())
                .createDocument();
    }

    @Test
    public void testForIntegers() {
        Integer[] input = {30, 70, 60, 90, 71, 200};

        List<Document> documentList = Arrays.asList(input).stream().map(num -> {
            id++;
            return new Document.Builder(id + "")
                    .addElement(new Element.Builder<Integer>()
                            .setValue(num)
                            .setType(NUMBER_IN_RANGE)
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

        assertEquals(3, found);
    }


    @Test
    public void testForDoubles() {
        Double[] input = {30.1, 70.3, 60.5, 90.0, 71.0, 200.1};

        List<Document> documentList = Arrays.asList(input).stream().map(num -> {
            id++;
            return new Document.Builder(id + "")
                    .addElement(new Element.Builder<Double>()
                            .setValue(num)
                            .setType(NUMBER_IN_RANGE)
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

        assertEquals(3, found);
    }

    @Test
    public void testForCustomRange() {
        Double[] input = {30.1, 70.3, 60.5, 90.0, 71.0, 200.1};

        Function<Number, String[]> customRange = numberInRangePreprocessing(40);

        toCompare = new Document.Builder(id + "")
                .addElement(new Element.Builder<Number>()
                        .setValue(50)
                        .setType(NUMBER_IN_RANGE)
                        .setPreProcessingFunction(customRange)
                        .createElement())
                .createDocument();

        List<Document> documentList = Arrays.asList(input).stream().map(num -> {
            id++;
            return new Document.Builder(id + "")
                    .addElement(new Element.Builder<Double>()
                            .setValue(num)
                            .setType(NUMBER_IN_RANGE)
                            .setPreProcessingFunction(customRange)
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

        assertEquals(5, found);
    }
}
