package database;

import com.intuit.fuzzymatcher.domain.ElementType;
import utils.data_loader.UserLoader;
import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Element;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class UserLanguageMatch {
    String jsonPath = "src/main/resources/json_data/users/users.json";
    private UserLoader userLoader = new UserLoader(jsonPath);

    public List<Document> getUsersWithSpecificLanguages(List<String> targetLanguages) {
        List<Document> documents = userLoader.usersToDocumentList();
        List<Document> usersWithSpecificLanguages = new ArrayList<>();

        for (Document user : documents) {
            Set<Element> languageElements = user.getElements().stream()
                    .filter(e -> e.getElementClassification().getElementType() == ElementType.TEXT)
                    .filter(e -> e.getValue() instanceof List)
                    .filter(e -> ((List<String>) e.getValue()).containsAll(targetLanguages))
                    .collect(Collectors.toSet());

            if (!languageElements.isEmpty()) {
                usersWithSpecificLanguages.add(user);
            }
        }

        return usersWithSpecificLanguages;
    }

}

