package matcher_test;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import com.intuit.fuzzymatcher.component.MatchService;
import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Element;
import com.intuit.fuzzymatcher.domain.Match;
import com.intuit.fuzzymatcher.models.AgeClassification;
import static com.intuit.fuzzymatcher.domain.ElementType.AGE_CLASSIFICATION;
import static com.intuit.fuzzymatcher.function.PreProcessFunction.ageRangePreprocessing;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;



public class AgeTest {
    private int id;
    private int found;
    private Document toCompare;

    @Before
    public void setup() {
        AgeClassification b = new AgeClassification(1, 4);
        id = 0;
        found = 0;

        toCompare = new Document.Builder(id + "")
                .addElement(new Element.Builder<AgeClassification>()
                        .setValue(b)
                        .setType(AGE_CLASSIFICATION)
                        .setPreProcessingFunction(ageRangePreprocessing())
                        .createElement())
                .createDocument();
    }

    @Test
    public void test1() {

        AgeClassification ag = new AgeClassification(1, 4);
        List<Document> documentList = Arrays.asList(ag).stream().map(num -> {
            id++;
            return new Document.Builder(id + "")
                    .addElement(new Element.Builder<AgeClassification>()
                            .setValue(num)
                            .setType(AGE_CLASSIFICATION)
                            .setPreProcessingFunction(ageRangePreprocessing())
                            .createElement())
                    .createDocument();
        }).collect(Collectors.toList());

        MatchService matchService = new MatchService();
        Map<String, List<Match<Document>>> result = matchService.applyMatchByDocId(documentList);

        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                found++;
            });
        });

        assertEquals(2, found);

    }

}
