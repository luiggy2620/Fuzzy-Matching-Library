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

import static com.intuit.fuzzymatcher.domain.ElementType.*;
import static org.junit.Assert.assertEquals;

public class LevenshteinTest {
    private int id;
    private double score;

    @Before
    public void setup() {
        id = 0;
        score = 0;
    }

    @Test
    public void sameWordTest() {
        Document ref = new Document.Builder("unique")
                .addElement(new Element.Builder<String>()
                        .setValue("Jhon Wick")
                        .setType(SEQUELS)
                        .createElement())
                .createDocument();

        String[] input = {"Jhon Wick"};

        List<Document> documentList = Arrays.asList(input).stream().map(text -> {
            id++;
            return new Document.Builder(String.valueOf(id))
                    .addElement(new Element.Builder<String>()
                            .setValue(text)
                            .setType(SEQUELS)
                            .createElement())
                    .createDocument();
        }).collect(Collectors.toList());

        MatchService matchService = new MatchService();
        Map<String, List<Match<Document>>> result = matchService.applyMatchByDocId(ref, documentList);

        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                score = match.getScore().getResult();
            });
        });

        assertEquals(1, score, 0.0001);
    }

    @Test
    public void secuelNameTest() {
        Document ref = new Document.Builder("unique")
                .addElement(new Element.Builder<String>()
                        .setValue("Jhon Wick")
                        .setType(SEQUELS)
                        .createElement())
                .createDocument();

        String[] input = {"Jhon Wick 2"};

        List<Document> documentList = Arrays.asList(input).stream().map(text -> {
            id++;
            return new Document.Builder(String.valueOf(id))
                    .addElement(new Element.Builder<String>()
                            .setValue(text)
                            .setType(SEQUELS)
                            .createElement())
                    .createDocument();
        }).collect(Collectors.toList());

        MatchService matchService = new MatchService();
        Map<String, List<Match<Document>>> result = matchService.applyMatchByDocId(ref, documentList);

        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                score = match.getScore().getResult();
            });
        });

        assertEquals(0.6, score, 0.1);
    }

    @Test
    public void sameMovieTest() {
        Document ref = new Document.Builder("unique")
                .addElement(new Element.Builder<String>()
                        .setValue("John Wick")
                        .setType(SEQUELS)
                        .createElement())
                .createDocument();

        String[] input = {"John Wick", "John Wick"};

        List<Document> documentList = Arrays.asList(input).stream().map(text -> {
            id++;
            return new Document.Builder(String.valueOf(id))
                    .addElement(new Element.Builder<String>()
                            .setValue(text)
                            .setType(SEQUELS)
                            .createElement())
                    .createDocument();
        }).collect(Collectors.toList());

        MatchService matchService = new MatchService();
        Map<String, List<Match<Document>>> result = matchService.applyMatchByDocId(ref, documentList);

        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                score = match.getScore().getResult();
            });
        });

        assertEquals(1.0, score, 0.0001);
    }

    @Test
    public void diferentMovieTest() {
        Document ref = new Document.Builder("unique")
                .addElement(new Element.Builder<String>()
                        .setValue("John Wick")
                        .setType(SEQUELS)
                        .createElement())
                .createDocument();

        String[] input = {"Rampage", "Megaind"};

        List<Document> documentList = Arrays.asList(input).stream().map(text -> {
            id++;
            return new Document.Builder(String.valueOf(id))
                    .addElement(new Element.Builder<String>()
                            .setValue(text)
                            .setType(SEQUELS)
                            .createElement())
                    .createDocument();
        }).collect(Collectors.toList());

        MatchService matchService = new MatchService();
        Map<String, List<Match<Document>>> result = matchService.applyMatchByDocId(ref, documentList);

        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                score = match.getScore().getResult();
            });
        });

        assertEquals(0.0, score, 0.0001);
    }

   
}
