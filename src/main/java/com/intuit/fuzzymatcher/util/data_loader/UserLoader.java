package com.intuit.fuzzymatcher.util.data_loader;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.intuit.fuzzymatcher.util.file_readers.json_reader.JsonReader;
import com.intuit.fuzzymatcher.util.parsers.DateParser;
import org.json.JSONArray;
import org.json.JSONObject;

import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Element;
import static com.intuit.fuzzymatcher.domain.ElementType.*;


import com.intuit.fuzzymatcher.models.Category;
import com.intuit.fuzzymatcher.models.User;

public class UserLoader {
    private List<User> users;
    private DateParser dateParser;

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
            Date birthdate = dateParser.textToDate(userJson.getString("birthdate"));
            JSONArray categoriesJson = userJson.getJSONArray("categoryFrequencyList");
            ArrayList<Category> categoryFrequencyList = jsonArrayToCategoryList(categoriesJson);
            JSONArray languagesJson = userJson.getJSONArray("languages");
            ArrayList<String> languages = jsonArrayToList(languagesJson);
            int rankOfTime = userJson.getInt("rankOfTime");

            User user = new User(id, name, birthdate, categoryFrequencyList, languages, rankOfTime);
            users.add(user);
        }
    }

    private ArrayList<String> jsonArrayToList(JSONArray jsonArray) {
        ArrayList<String> list = new ArrayList<>();
        for (int i = 0; i < jsonArray.length(); i++) {
            list.add(jsonArray.getString(i));
        }
        return list;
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

}
