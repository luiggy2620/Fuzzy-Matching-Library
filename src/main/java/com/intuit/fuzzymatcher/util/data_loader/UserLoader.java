package com.intuit.fuzzymatcher.util.data_loader;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.intuit.fuzzymatcher.util.file_readers.json_reader.JsonReader;
import java.util.stream.Collectors;

import org.json.JSONArray;
import org.json.JSONObject;

import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Element;
import static com.intuit.fuzzymatcher.domain.ElementType.*;


import com.intuit.fuzzymatcher.models.Category;
import com.intuit.fuzzymatcher.models.User;

public class UserLoader {
    private List<User> users;

    public UserLoader() {
        loadUsers();
    }

    private void loadUsers() {
        users = new ArrayList<>();
        JsonReader jsonReader = new JsonReader("src/main/resources/json_data/users/users.json");
        JSONObject[] userData = jsonReader.read();

        for (JSONObject userJson : userData) {
            int id = userJson.getInt("id");
            String name = userJson.getString("name");
            String birthdate = userJson.getString("birthdate");
            JSONArray categoriesJson = userJson.getJSONArray("categoryFrequencyList");
            ArrayList<Category> categoryFrequencyList = jsonArrayToCategoryList(categoriesJson);
            JSONArray languagesJson = userJson.getJSONArray("languages");
            String[] languages = jsonArrayToArray(languagesJson);
            int rankOfTime = userJson.getInt("rankOfTime");

            User user = new User(id, name, birthdate, categoryFrequencyList, languages, rankOfTime);
            users.add(user);
        }
    }

    private String[] jsonArrayToArray(JSONArray jsonArray) {
        String[] array = new String[jsonArray.length()];
        for (int i = 0; i < jsonArray.length(); i++) {
            array[i] = jsonArray.getString(i);
        }
        return array;
    }

    private ArrayList<Category> jsonArrayToCategoryList(JSONArray jsonArray) {
        ArrayList<Category> list = new ArrayList<>();
        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject categoryJson = jsonArray.getJSONObject(i);
            String category = categoryJson.getString("category");
            int frequency = categoryJson.getInt("frequency");
            list.add(new Category(category, frequency));
        }
        return list;
    }

    public List<User> getUsers() {
        return users;
    }

    private Document userToDocument(User user) {
        Document document = new Document.Builder(user.getId() + "")
                .addElement(new Element.Builder<String>().setValue(user.getName())
                    .setType(TEXT)
                    .createElement())
                .addElement(new Element.Builder<String>().setValue(user.getBirthdate())
                        .setType(TEXT)
                        .createElement())
                .addElement(new Element.Builder<String>().setValue(user.getCategoryFrequencyList().stream()
                                .map(category -> category.getCategory() + ": " + category.getFrequency())
                                .collect(Collectors.joining(", ")))
                        .setType(TEXT)
                        .createElement())
                .addElement(new Element.Builder<String[]>().setValue(user.getLanguages())
                        .setType(TEXT)
                        .createElement())
                .addElement(new Element.Builder<Integer>().setValue(user.getRankOfTime())
                    .setType(TEXT)
                    .createElement())
            .createDocument();
            return document;
        }                          
    public List<Document> usersToDocumentList() {
            List<Document> documents = new ArrayList<>();
    
            for (User user : users) {
                Document document = userToDocument(user);
                documents.add(document);
            }
            return documents;
        }
}
