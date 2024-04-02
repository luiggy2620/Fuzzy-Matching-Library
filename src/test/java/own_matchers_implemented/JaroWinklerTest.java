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
import java.util.stream.Collectors;

import static com.intuit.fuzzymatcher.domain.ElementType.TEXT_JARO_WINKLER;
import static org.junit.Assert.assertEquals;

public class JaroWinklerTest {

    private int id;
    private int found;

    @Before
    public void setup() {
        id = 0;
        found = 0;
    }

    @Test
    public void singleWordsTest() {
        Document ref = new Document.Builder("unique")
                .addElement(new Element.Builder<String>()
                        .setValue("hello")
                        .setType(TEXT_JARO_WINKLER)
                        .createElement())
                .createDocument();

        String[] input = {"hello", "hell", "app"};

        List<Document> documentList = Arrays.asList(input).stream().map(text -> {
            id++;
            return new Document.Builder(String.valueOf(id))
                    .addElement(new Element.Builder<String>()
                            .setValue(text)
                            .setType(TEXT_JARO_WINKLER)
                            .createElement())
                    .createDocument();
        }).collect(Collectors.toList());

        MatchService matchService = new MatchService();
        Map<String, List<Match<Document>>> result = matchService.applyMatchByDocId(ref, documentList);

        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                found++;
            });
        });

        assertEquals(2, found);
    }

    @Test
    public void wordWithSpacesTesting() {
        Document ref = new Document.Builder("unique")
                .addElement(new Element.Builder<String>()
                        .setValue("hello my name is Luiggy")
                        .setType(TEXT_JARO_WINKLER)
                        .createElement())
                .createDocument();

        String[] input = {"hello, this is oggy", "hell my name", "app is running"};

        List<Document> documentList = Arrays.asList(input).stream().map(text -> {
            id++;
            return new Document.Builder(String.valueOf(id))
                    .addElement(new Element.Builder<String>()
                            .setValue(text)
                            .setType(TEXT_JARO_WINKLER)
                            .createElement())
                    .createDocument();
        }).collect(Collectors.toList());

        MatchService matchService = new MatchService();
        Map<String, List<Match<Document>>> result = matchService.applyMatchByDocId(ref, documentList);

        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                found++;
            });
        });

        assertEquals(2, found);
    }
}
