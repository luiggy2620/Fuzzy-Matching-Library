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


public class MoviesThemselvesTest {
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
    public void movieToMoviesTest() {
        String[] category =  {"Action", "Crime", "Thriller"};
        String[] languages = {"English", "Mandarin Chinese"};
        
        Movie movieRef = new Movie(2020, "John Wick", "DESD",
         170, category, languages, new AgeClassification(18, 25));

        List<Movie> moviesToCompare = movieLoader.getMovies();

        Map<String, List<Match<Document>>> result =
                movieThemselves.match(movieRef, moviesToCompare);

        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                found++;
            });
        });

        assertEquals(8, found);
    }
}
