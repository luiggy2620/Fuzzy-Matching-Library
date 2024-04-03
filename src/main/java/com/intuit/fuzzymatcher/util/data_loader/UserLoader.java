package com.intuit.fuzzymatcher.util.data_loader;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.intuit.fuzzymatcher.util.file_readers.json_reader.JsonReader;
import com.intuit.fuzzymatcher.util.parsers.DateParser;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.intuit.fuzzymatcher.models.CategoryFrequency;
import com.intuit.fuzzymatcher.models.User;

public class UserLoader {
    private List<User> users;
    private DateParser dateParser;

    public UserLoader() {
        dateParser = new DateParser();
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
            CategoryFrequency[] categoryFrequencyList = jsonArrayToCategoryList(categoriesJson);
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

    private CategoryFrequency[] jsonArrayToCategoryList(JSONArray jsonArray) {
        CategoryFrequency[] list = new CategoryFrequency[jsonArray.length()];
        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject categoryJson = jsonArray.getJSONObject(i);
            String category = categoryJson.getString("category");
            int frequency;
            try {
                frequency = categoryJson.getInt("frequency");
            } catch (JSONException e) {
                frequency = 0;
            }
            list[i] = new CategoryFrequency(category, frequency);
        }
        return list;
    }

    public List<User> getUsers() {
        return users;
    }

}
