package com.intuit.fuzzymatcher.util.parsers;

import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Element;
import com.intuit.fuzzymatcher.models.CategoryFrequency;
import com.intuit.fuzzymatcher.models.User;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static com.intuit.fuzzymatcher.domain.ElementType.*;

/**
 * This class provides methods for parsing User objects into Document objects.
 */
public class UserParser {

    /**
     * This method converts a user into a fuzzy matcher library document.
     *
     * @param user the data to be converted
     * @return the document object representing the User
     */
    public Document userToDocument(User user) {
        Document document = new Document.Builder(String.valueOf(user.getId()))
                .addElement(new Element.Builder<Date>().setValue(user.getBirthdate())
                        .setType(DATE)
                        .setWeight(2)
                        .createElement())
                .addElement(new Element.Builder<CategoryFrequency[]>().setValue(user.getCategoryFrequencyList())
                        .setType(CATEGORY_FREQUENCY)
                        .setWeight(4)
                        .createElement())
                .addElement(new Element.Builder<String[]>().setValue(user.getLanguages())
                        .setType(ARRAY_OF_STRINGS)
                        .setWeight(3)
                        .createElement())
                .addElement(new Element.Builder<Integer>().setValue(user.getRankOfTime())
                        .setType(NUMBER_IN_RANGE)
                        .setWeight(1)
                        .createElement())
                .createDocument();
        return document;
    }

    /**
     * This method converts a list of user objects into a list of document objects.
     *
     * @param users the list of user objects to be converted
     * @return the list of document objects representing the Users
     */
    public List<Document> usersToDocuments(List<User> users) {
        List<Document> documents = new ArrayList<>();

        for (User user : users) {
            Document document = userToDocument(user);
            documents.add(document);
        }
        return documents;
    }

}
