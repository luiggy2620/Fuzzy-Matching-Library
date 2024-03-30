package database;

import com.intuit.fuzzymatcher.domain.ElementType;
import utils.data_loader.UserLoader;
import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Element;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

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
    private UserLoader userLoader = new UserLoader(jsonPath);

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
            List<String> userLanguages = (List<String>) user.getElements().stream()
                    .filter(e -> e.getElementClassification().getElementType() == ElementType.TEXT)
                    .filter(e -> e.getValue() instanceof List)
                    .findFirst()
                    .map(Element::getValue)
                    .orElse(new ArrayList<>());

            if (userLanguages.containsAll(targetLanguages)) {
                usersWithAllLanguages.add(user);
            } else if (userLanguages.stream().anyMatch(targetLanguages::contains)) {
                usersWithAnyLanguage.add(user);
            } else if (userLanguages.stream().anyMatch(l -> targetLanguages.contains(l))) {
                usersWithOneLanguage.add(user);
            }
        }

        List<Document> result = new ArrayList<>();
        result.addAll(usersWithAllLanguages);
        result.addAll(usersWithAnyLanguage);
        result.addAll(usersWithOneLanguage);

        return result;
    }
}
