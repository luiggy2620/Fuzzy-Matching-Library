package database;

import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Element;
import com.intuit.fuzzymatcher.domain.ElementType;
import utils.data_loader.UserLoader;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import models.User;

/**
 * UserLanguageMatch - Matches users based on specific languages.
 *
 * <p>
 * This class provides functionality to match users based on a given list of target languages.
 * It initializes a UserLoader object to load user data from a JSON file.
 * </p>
 */
public class UserLanguageMatch {
    String jsonPath = "src/main/resources/json_data/users/users.json";
    private final UserLoader userLoader = new UserLoader(jsonPath);

    /**
     * Retrieves a list of users with specific languages.
     *
     * <p>
     * This method takes a list of target languages as input and returns a list
     * of Document objects representing users who have all the specified languages in their profile.
     * </p>
     *
     * @param targetLanguages A list of target languages to match users against.
     * @return A list of Document objects representing users who have all the specified languages in their profile.
     */
    public List<Document> getUsersWithSpecificLanguages(List<String> targetLanguages) {
        List<Document> documents = userLoader.usersToDocumentList();
        List<Document> usersWithAllLanguages = new ArrayList<>();
        List<Document> usersWithAnyLanguage = new ArrayList<>();
        List<Document> usersWithOneLanguage = new ArrayList<>();

        for (Document user : documents) {
            List<String> userLanguages = getUserLanguages(user);

            Set<String> matchedLanguages = findMatchedLanguages(userLanguages, targetLanguages);

            classifyUserByMatchedLanguages(user, matchedLanguages, targetLanguages,
                    usersWithAllLanguages, usersWithAnyLanguage, usersWithOneLanguage);
        }

        return buildResultList(usersWithAllLanguages, usersWithAnyLanguage);
    }

    private List<String> getUserLanguages(Document user) {
        return user.getElements().stream()
                .filter(e -> e.getElementClassification().getElementType() == ElementType.TEXT)
                .filter(e -> e.getValue() instanceof List)
                .findFirst()
                .map(Element::getValue)
                .map(obj -> (List<String>) obj)
                .orElse(new ArrayList<>());
    }

    private Set<String> findMatchedLanguages(List<String> userLanguages, List<String> targetLanguages) {
        Set<String> matchedLanguages = new HashSet<>();
        for (String userLanguage : userLanguages) {
            for (String targetLanguage : targetLanguages) {
                int distance = LevenshteinDistance.calculate(userLanguage, targetLanguage);
                if (distance <= 2) {
                    matchedLanguages.add(userLanguage);
                    break;
                }
            }
        }
        return matchedLanguages;
    }

    private void classifyUserByMatchedLanguages(Document user, Set<String> matchedLanguages,
                                                List<String> targetLanguages, List<Document> usersWithAllLanguages,
                                                List<Document> usersWithAnyLanguage, List<Document> usersWithOneLanguage) {
        if (matchedLanguages.size() == targetLanguages.size()) {
            usersWithAllLanguages.add(user);
        } else if (!matchedLanguages.isEmpty()) {
            usersWithAnyLanguage.add(user);
        } else {
            usersWithOneLanguage.add(user);
        }
    }

    private List<Document> buildResultList(List<Document> usersWithAllLanguages,
                                           List<Document> usersWithAnyLanguage) {
        List<Document> result = new ArrayList<>();
        result.addAll(usersWithAllLanguages);
        result.addAll(usersWithAnyLanguage);
        return result;
    }

    /**
     * Obtains users with specific languages based on a given user's languages.
     *
     * @param user The user whose languages are used to find matching users.
     * @return A list of Document objects representing users who have all the specified languages in their profile.
     */
    public List<Document> getUsersWithMatchingLanguages(User user) {
        List<String> userLanguages = user.getLanguages();
        return getUsersWithSpecificLanguages(userLanguages);
    }

    /**
     * Prints the provided list of users.
     *
     * @param users The list of users to print.
     */
    public void printUsers(List<Document> users) {
        for (Document matchedUser : users) {
            System.out.println(matchedUser.toString());
        }
    }
}
