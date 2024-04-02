package own_matchers_implemented;

import com.intuit.fuzzymatcher.component.MatchService;
import com.intuit.fuzzymatcher.domain.ElementType;
import org.junit.Before;
import org.junit.Test;
import java.util.List;
import java.util.Map;
import java.util.Arrays;
import java.util.stream.Collectors;
import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Element;
import com.intuit.fuzzymatcher.domain.Match;

import static org.junit.Assert.assertEquals;
public class LanguageTest {

    private int id;
    private int found;

    @Before
    public void setup() {
        id = 0;
        found = 0;
    }

    @Test
    public void testMatchingWithCommonLanguages() {
        String[][] input = {
                {"English", "Spanish", "Japanese"},
                {"Hindi", "French", "Italian"},
                {"Spanish", "Japanese"}
        };

        List<Document> documentList = Arrays.asList(input).stream().map(contact -> {
            id++;
            return new Document.Builder(id + "")
                    .addElement(new Element.Builder<String[]>().setValue(contact).setType(ElementType.ARRAY_OF_STRINGS).createElement())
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

    @Test
    public void testMatchingWithEmptyDocumentList() {
        List<Document> documentList = Arrays.asList();

        MatchService matchService = new MatchService();
        Map<String, List<Match<Document>>> result = matchService.applyMatchByDocId(documentList);

        assertEquals(0, result.size());
    }

    @Test
    public void testMatchingWithWholeDocument() {
        String[][] input = {
                {"English", "Spanish", "Japanese"},
                {"English", "Spanish", "Japanese"},
                {"English", "Spanish", "Japanese"},
                {"English", "Spanish", "Japanese"}
        };

        List<Document> documentList = Arrays.asList(input).stream().map(contact -> {
            id++;
            return new Document.Builder(id + "")
                    .addElement(new Element.Builder<String[]>().setValue(contact).setType(ElementType.ARRAY_OF_STRINGS).createElement())
                    .createDocument();
        }).collect(Collectors.toList());

        MatchService matchService = new MatchService();
        Map<String, List<Match<Document>>> result = matchService.applyMatchByDocId(documentList);

        assertEquals(4, result.size());
    }

    @Test
    public void testMatchingWithSingleDocument() {
        String[][] input = {
                {"English", "Spanish", "Japanese"}
        };

        List<Document> documentList = Arrays.asList(input).stream().map(contact -> {
            id++;
            return new Document.Builder(id + "")
                    .addElement(new Element.Builder<String[]>().setValue(contact).setType(ElementType.ARRAY_OF_STRINGS).createElement())
                    .createDocument();
        }).collect(Collectors.toList());

        MatchService matchService = new MatchService();
        Map<String, List<Match<Document>>> result = matchService.applyMatchByDocId(documentList);

        assertEquals(0, result.size());
    }
}
