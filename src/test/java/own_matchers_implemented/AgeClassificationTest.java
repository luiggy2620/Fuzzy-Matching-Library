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
import java.util.stream.Collectors;

import static com.intuit.fuzzymatcher.domain.ElementType.AGE_CLASSIFICATION;
import static com.intuit.fuzzymatcher.function.PreProcessFunction.*;
import static com.intuit.fuzzymatcher.function.TokenizerFunction.*;
import static org.junit.Assert.assertEquals;

public class AgeClassificationTest {

    private int id;
    private int found;
    private Document toCompare;

    @Before
    public void setup() {
        id = 0;
        found = 0;
        toCompare = new Document.Builder(id + "")
                .addElement(new Element.Builder<AgeClassification>()
                        .setValue(new AgeClassification(5, 10))
                        .setType(AGE_CLASSIFICATION)
                        .setPreProcessingFunction(ageRangePreprocessing())
                        .setTokenizerFunction(ageGenerateTokens())
                        .createElement())
                .createDocument();
    }

    @Test
    public void testForCloseRange() {
        AgeClassification[] ageClassifications = new AgeClassification[]{
            new AgeClassification(5, 13),
            new AgeClassification(1, 13),
            new AgeClassification(6, 12),
            new AgeClassification(8, 14)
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

        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                found++;
            });
        });

        assertEquals(2, found);
    }

    @Test
    public void testForFarRange() {
        AgeClassification[] ageClassifications = new AgeClassification[]{
            new AgeClassification(20, 45),
            new AgeClassification(1, 3),
            new AgeClassification(50, 82),
            new AgeClassification(1, 14)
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

        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                found++;
            });
        });

        assertEquals(0, found);
    }
}
