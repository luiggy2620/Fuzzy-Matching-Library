package application_matchers;

import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Match;
import com.intuit.fuzzymatcher.matchers.MovieThemselvesPRVersion;
import com.intuit.fuzzymatcher.models.AgeClassification;
import com.intuit.fuzzymatcher.models.Movie;
import com.intuit.fuzzymatcher.util.data_loader.MovieLoader;
import org.junit.Before;
import org.junit.Test;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;


public class MovieThemselvesPRVersionTest {
    private MovieThemselvesPRVersion movieThemselves;
    private MovieLoader movieLoader;
    private int found;

    @Before
    public void setup() {
        found = 0;
        movieThemselves = new MovieThemselvesPRVersion();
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

        assertEquals(7, found);
    }
    @Test
    public void movieToMoviesWithEmptyListTest() {
        Movie movieRef = new Movie(2020, "John Wick", "DESD",
                170, new String[]{"Action", "Crime", "Thriller"},
                new String[]{"English", "Mandarin Chinese"}, new AgeClassification(18, 25));
        
        List<Movie> emptyList = Collections.emptyList();
        
        Map<String, List<Match<Document>>> result =
                movieThemselves.match(movieRef, emptyList);
        
        assertEquals(0, result.size());
    }

    @Test
    public void movieToMoviesWithLimitTest() {
        Movie movieRef = new Movie(2020, "John Wick", "DESD",
                170, new String[]{"Action", "Crime", "Thriller"},
                new String[]{"English", "Mandarin Chinese"}, new AgeClassification(18, 25));
        
        List<Movie> moviesToCompare = movieLoader.getMovies();
        int limit = 5;
        
        Map<String, List<Match<Document>>> result =
                movieThemselves.match(movieRef, moviesToCompare, limit);
        
        int totalMatches = result.values().stream().mapToInt(List::size).sum();
        
        assertEquals(limit, totalMatches);
    }

}
