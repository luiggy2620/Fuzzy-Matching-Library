package com.intuit.fuzzymatcher.util.data_loader;

import java.util.ArrayList;
import java.util.List;

import com.intuit.fuzzymatcher.util.file_readers.json_reader.JsonReader;
import org.json.JSONArray;
import org.json.JSONObject;

import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Element;
import static com.intuit.fuzzymatcher.domain.ElementType.*;


import com.intuit.fuzzymatcher.models.AgeClassification;
import com.intuit.fuzzymatcher.models.Movie;

public class MovieLoader {
    private List<Movie> movies;

    public MovieLoader() {
        loadMovies();
    }

    private void loadMovies() {
        movies = new ArrayList<>();
        JsonReader jsonReader = new JsonReader("src/main/resources/json_data/movies/movies.json");
        JSONObject[] movieData = jsonReader.read();

        for (JSONObject movieJson : movieData) {
            int id = movieJson.getInt("id");
            String name = movieJson.getString("name");
            String description = movieJson.getString("description");
            int durationTime = movieJson.getInt("durationTime");
            JSONArray categoryJsonArray = movieJson.getJSONArray("category");
            String[] category = new String[categoryJsonArray.length()];
            for (int i = 0; i < categoryJsonArray.length(); i++) {
                category[i] = categoryJsonArray.getString(i);
                }           
                JSONArray languagesJsonArray = movieJson.getJSONArray("languages");
                String[] languages = new String[languagesJsonArray.length()];
                for (int i = 0; i < languagesJsonArray.length(); i++) {
                    languages[i] = languagesJsonArray.getString(i);
                }
            JSONObject ageClassificationJson = movieJson.getJSONObject("ageClassification");
            int minAge = ageClassificationJson.getInt("minAge");
            int maxAge = ageClassificationJson.getInt("maxAge");
            AgeClassification ageClassification = new AgeClassification(minAge, maxAge);

            Movie movie = new Movie(id, name, description, durationTime, category, languages, ageClassification);
            movies.add(movie);
        }
    }

    public List<Movie> getMovies() {
        return movies;
    }
}
