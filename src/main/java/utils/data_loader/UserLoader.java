package utils.data_loader;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;

import models.User;
import utils.file_readers.json_reader.JsonReader;

public class UserLoader {
    private List<User> users;

    public UserLoader(String jsonFilePath) {
        loadUsers(jsonFilePath);
    }

    private void loadUsers(String jsonFilePath) {
        users = new ArrayList<>();
        JsonReader jsonReader = new JsonReader(jsonFilePath);
        JSONObject[] userData = jsonReader.read();

        for (JSONObject userJson : userData) {
            int id = userJson.getInt("id");
            String name = userJson.getString("name");
            int age = userJson.getInt("age");
            JSONArray languagesJson = userJson.getJSONArray("languages");
            ArrayList<String> languages = jsonArrayToList(languagesJson);
            int rankOfTime = userJson.getInt("rankOfTime");
            Map<String, Integer> categoryFrequencyList = jsonToMap(userJson.getJSONObject("categoryFrequencyList"));

            User user = new User(id, name, age, categoryFrequencyList, languages, rankOfTime);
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

    private Map<String, Integer> jsonToMap(JSONObject jsonObject) {
        Map<String, Integer> map = new HashMap<>();
        for (String key : jsonObject.keySet()) {
            map.put(key, jsonObject.getInt(key));
        }
        return map;
    }

    public List<User> getUsers() {
        return users;
    }
}
