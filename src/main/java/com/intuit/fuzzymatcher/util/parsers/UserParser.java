package com.intuit.fuzzymatcher.util.parsers;

import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Element;
import com.intuit.fuzzymatcher.models.Category;
import com.intuit.fuzzymatcher.models.User;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static com.intuit.fuzzymatcher.domain.ElementType.DATE;
import static com.intuit.fuzzymatcher.domain.ElementType.TEXT;

public class UserParser {

    public Document userToDocument(User user) {
        Document document = new Document.Builder(String.valueOf(user.getId()))
                .addElement(new Element.Builder<Date>().setValue(user.getBirthdate())
                        .setType(DATE)
                        .createElement())
                .addElement(new Element.Builder<ArrayList<Category>>().setValue(user.getCategoryFrequencyList())
                        .setType(TEXT)
                        .createElement())
                .addElement(new Element.Builder<ArrayList<String>>().setValue(user.getLanguages())
                        .setType(TEXT)
                        .createElement())
                .addElement(new Element.Builder<Integer>().setValue(user.getRankOfTime())
                        .setType(TEXT)
                        .createElement())
                .createDocument();
        return document;
    }

    public List<Document> usersToDocuments(List<User> users) {
        List<Document> documents = new ArrayList<>();

        for (User user : users) {
            Document document = userToDocument(user);
            documents.add(document);
        }
        return documents;
    }

}
