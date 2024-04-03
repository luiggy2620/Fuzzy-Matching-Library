package application_matchers;

import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Match;
import com.intuit.fuzzymatcher.matchers.MoviesByUser;
import com.intuit.fuzzymatcher.models.CategoryFrequency;
import com.intuit.fuzzymatcher.models.Movie;
import com.intuit.fuzzymatcher.models.User;
import com.intuit.fuzzymatcher.util.data_loader.MovieLoader;
import com.intuit.fuzzymatcher.util.parsers.DateParser;
import org.junit.Before;
import org.junit.Test;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;

public class MoviesByUserTest {

    private MoviesByUser moviesByUser;
    private MovieLoader movieLoader;
    private int found;

    @Before
    public void setup() {
        found = 0;
        moviesByUser = new MoviesByUser();
        movieLoader = new MovieLoader();
    }

    @Test
    public void moviesByUserTest() {
        User userRef = new User(
                10000,
                "Luiggy Mamani",
                new DateParser().textToDate("2003-09-30"),
                new CategoryFrequency[]{
                        new CategoryFrequency("Action", 10),
                        new CategoryFrequency("Crime", 5),
                        new CategoryFrequency("Comedy", 5),
                },
                new String[]{
                        "English", "Spanish"
                },
                90
        );

        List<Movie> usersToCompare = movieLoader.getMovies();

        Map<String, List<Match<Document>>> result =
                moviesByUser.matchUsingAnotherUser(userRef, usersToCompare);

        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                found++;
            });
        });

        assertEquals(64, found);
    }

    @Test
    public void moviesByUserWithLimitTest() {
        User userRef = new User(
                10000,
                "Luiggy Mamani",
                new DateParser().textToDate("2003-09-30"),
                new CategoryFrequency[]{
                        new CategoryFrequency("Action", 10),
                        new CategoryFrequency("Crime", 5),
                        new CategoryFrequency("Comedy", 5),
                },
                new String[]{
                        "English", "Spanish"
                },
                90
        );

        List<Movie> usersToCompare = movieLoader.getMovies();

        int limit = 10;
        Map<String, List<Match<Document>>> result =
                moviesByUser.matchUsingAnotherUser(userRef, usersToCompare, limit);

        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                found++;
            });
        });

        assertEquals(limit, found);
    }

    @Test
    public void moviesByUsersTest() {
        User userRef = new User(
                10000,
                "Luiggy Mamani",
                new DateParser().textToDate("2003-09-30"),
                new CategoryFrequency[]{
                        new CategoryFrequency("Action", 10),
                        new CategoryFrequency("Crime", 5),
                        new CategoryFrequency("Comedy", 5),
                },
                new String[]{
                        "English", "Spanish"
                },
                90
        );

        List<Movie> usersToCompare = movieLoader.getMovies();

        Map<String, List<Match<Document>>> result =
                moviesByUser.matchUsingAnotherUser(userRef, usersToCompare);

        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                found++;
            });
        });

        assertEquals(64, found);
    }

    @Test
    public void moviesByUsersWithLimitTest() {
        User userRef = new User(
                10000,
                "Luiggy Mamani",
                new DateParser().textToDate("2003-09-30"),
                new CategoryFrequency[]{
                        new CategoryFrequency("Action", 10),
                        new CategoryFrequency("Crime", 5),
                        new CategoryFrequency("Comedy", 5),
                },
                new String[]{
                        "English", "Spanish"
                },
                90
        );

        List<Movie> usersToCompare = movieLoader.getMovies();

        int limit = 30;
        Map<String, List<Match<Document>>> result =
                moviesByUser.matchUsingAnotherUser(userRef, usersToCompare, limit);

        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                found++;
            });
        });

        assertEquals(limit, found);
    }

}
