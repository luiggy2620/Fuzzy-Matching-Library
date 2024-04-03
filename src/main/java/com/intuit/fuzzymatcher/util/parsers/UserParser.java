package com.intuit.fuzzymatcher.util.parsers;

import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Element;
import com.intuit.fuzzymatcher.domain.Match;
import com.intuit.fuzzymatcher.models.CategoryFrequency;
import com.intuit.fuzzymatcher.models.User;
import com.intuit.fuzzymatcher.util.generators.IdentifierGenerator;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import static com.intuit.fuzzymatcher.domain.ElementType.*;
import static com.intuit.fuzzymatcher.function.PreProcessFunction.justCategoriesPreprocessor;

/**
 * This class provides methods for parsing User objects into Document objects.
 */
public class UserParser {

    private Date birthdate;
    private CategoryFrequency[] categoryFrequencyList;
    private String[] languages;
    private int rankOfTime;
    private IdentifierGenerator identifierGenerator;

    public UserParser() {
        identifierGenerator = new IdentifierGenerator();
    }

    /**
     * This method converts a user into a fuzzy matcher library document.
     *
     * @param user the data to be converted
     * @return the document object representing the User
     */
    public Document userToDocument(User user) {
        Document document = new Document.Builder("user-" + user.getId())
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

    /**
     * This method converts a user into a fuzzy matcher library document specifically tailored for movies.
     *
     * @param user the user data to be converted
     * @return the document object representing the User for movie matching
     */
    public Document userToDocumentForMovie(User user) {
        Document document = new Document.Builder("user-" + user.getId())
                .addElement(new Element.Builder<CategoryFrequency[]>().setValue(user.getCategoryFrequencyList())
                        .setType(ARRAY_OF_STRINGS)
                        .setPreProcessingFunction(justCategoriesPreprocessor())
                        .setWeight(4)
                        .createElement())
                .addElement(new Element.Builder<String[]>().setValue(user.getLanguages())
                        .setType(ARRAY_OF_STRINGS)
                        .setWeight(3)
                        .createElement())
                .addElement(new Element.Builder<Integer>().setValue(user.getRankOfTime())
                        .setType(NUMBER_IN_RANGE)
                        .setWeight(2)
                        .createElement())
                .createDocument();
        return document;
    }

    /*public Document userToDocumentForMovieByAge(User user) {
        Document document = new Document.Builder("user-" + user.getId())
                .
                .addElement(new Element.Builder<Integer>().setValue(user.getRankOfTime())
                        .setType(NUMBER_IN_RANGE)
                        .setWeight(2)
                        .createElement())
                .createDocument();
        return document;
    }*/

    /**
     * This method converts a list of user objects into a list of document objects specifically tailored for movie matching.
     *
     * @param users the list of user objects to be converted
     * @return the list of document objects representing the Users for movie matching
     */
    public List<Document> usersToDocumentsForMovie(List<User> users) {
        List<Document> documents = new ArrayList<>();

        for (User user : users) {
            Document document = userToDocumentForMovie(user);
            documents.add(document);
        }
        return documents;
    }

    /**
     * This method converts a document generated from matching into a user object.
     *
     * @param document the document representing the matched user
     * @return the User object reconstructed from the document
     */
    public User documentToUser(Document document) {
        int id = identifierGenerator.generateUniqueId();
        String name = "similar-user-" + id;

        document.getElements().forEach(element -> {
            Object value = element.getValue();
            if (value instanceof Integer) {
                rankOfTime = (Integer) value;
            } else if (value instanceof Date) {
                birthdate = (Date) value;
            } else if (value instanceof String[]) {
                languages = (String[]) value;
            } else if (value instanceof CategoryFrequency[]) {
                categoryFrequencyList = (CategoryFrequency[]) value;
            }
        });
        return new User(id, name, birthdate, categoryFrequencyList, languages, rankOfTime);
    }

    /**
     * This method converts a result map generated from matching into a list of user objects.
     *
     * @param result the result map obtained from matching
     * @return the list of User objects reconstructed from the result map
     */
    public List<User> resultMatchingToUsers(Map<String, List<Match<Document>>> result) {
        List<User> users = new ArrayList<>();

        result.values().forEach(matches -> {
            matches.forEach(documentMatch -> {
                users.add(documentToUser(documentMatch.getMatchedWith()));
            });
        });

        return users;
    }

}
