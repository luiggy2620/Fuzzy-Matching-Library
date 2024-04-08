package application_matchers;

import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Match;
import com.intuit.fuzzymatcher.matchers.UserThemselves;
import com.intuit.fuzzymatcher.models.CategoryFrequency;
import com.intuit.fuzzymatcher.models.User;
import com.intuit.fuzzymatcher.util.data_loader.UserLoader;
import com.intuit.fuzzymatcher.util.parsers.DateParser;
import org.junit.Before;
import org.junit.Test;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;


public class UserThemselvesTest {

    private UserThemselves userThemselves;
    private UserLoader userLoader;
    private int found;

    @Before
    public void setup() {
        found = 0;
        userThemselves = new UserThemselves();
        userLoader = new UserLoader();
    }

    @Test
    public void userToUsersTest() {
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

        List<User> usersToCompare = userLoader.getUsers();

        Map<String, List<Match<Document>>> result =
                userThemselves.match(userRef, usersToCompare);

        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                found++;
            });
        });

        assertEquals(8, found);
    }

    @Test
    public void userToUsersWithLimitTest() {
        User userRef = new User(
                10000,
                "Javier Fernandez Garcia",
                new DateParser().textToDate("1990-03-15"),
                new CategoryFrequency[]{
                        new CategoryFrequency("Action", 10),
                        new CategoryFrequency("Crime", 5),
                },
                new String[]{
                        "English", "Spanish"
                },
                90
        );

        List<User> usersToCompare = userLoader.getUsers();

        int limit = 1;
        Map<String, List<Match<Document>>> result =
                userThemselves.match(userRef, usersToCompare, limit);

        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                found++;
            });
        });

        assertEquals(limit, found);
    }

}
