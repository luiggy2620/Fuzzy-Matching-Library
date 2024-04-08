package application_matchers;

import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Match;
import com.intuit.fuzzymatcher.matchers.MovieThemselves;
import com.intuit.fuzzymatcher.models.AgeClassification;
import com.intuit.fuzzymatcher.models.Movie;
import com.intuit.fuzzymatcher.util.data_loader.MovieLoader;
import org.junit.Before;
import org.junit.Test;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;

public class MovieThemselvesTest {

    private MovieThemselves movieThemselves;
    private MovieLoader movieLoader;
    private int found;

    @Before
    public void setup() {
        found = 0;
        movieThemselves = new MovieThemselves();
        movieLoader = new MovieLoader();
    }

    @Test
    public void moviesByUserTest() {
        Movie userRef = new Movie(
                1000,
                "John Wick",
                "John Wick is a 2014 American action thriller film directed by Chad Stahelski and written by Derek Kolstad. Keanu Reeves stars as John Wick, a legendary hitman who comes out of retirement to seek revenge against men. who killed his dog, a final gift from his recently deceased wife.",
                101,
                new String[] {
                        "Action", "Crime", "Thriller"
                },
                new String[] {
                        "English", "Mandarin Chinese"
                },
                new AgeClassification(18, 25)
        );

        List<Movie> usersToCompare = movieLoader.getMovies();

        Map<String, List<Match<Document>>> result =
                movieThemselves.match(userRef, usersToCompare);

        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                found++;
            });
        });

        assertEquals(21, found);
    }

    @Test
    public void moviesByUserWithLimitTest() {
        Movie userRef = new Movie(
                1000,
                "John Wick",
                "John Wick is a 2014 American action thriller film directed by Chad Stahelski and written by Derek Kolstad. Keanu Reeves stars as John Wick, a legendary hitman who comes out of retirement to seek revenge against men. who killed his dog, a final gift from his recently deceased wife.",
                101,
                new String[] {
                        "Action", "Crime", "Thriller"
                },
                new String[] {
                        "English", "Mandarin Chinese"
                },
                new AgeClassification(18, 25)
        );

        List<Movie> usersToCompare = movieLoader.getMovies();

        int limit = 5;
        Map<String, List<Match<Document>>> result =
                movieThemselves.match(userRef, usersToCompare, limit);

        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                found++;
            });
        });

        assertEquals(limit, found);
    }

}
