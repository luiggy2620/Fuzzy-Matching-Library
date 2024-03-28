package utils.data_loader;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import models.AgeClassification;
import models.Movie;
import utils.file_readers.json_reader.JsonReader;

public class MovieLoader {
    private List<Movie> movies;

    public MovieLoader(String jsonFilePath) {
        loadMovies(jsonFilePath);
    }

    private void loadMovies(String jsonFilePath) {
        movies = new ArrayList<>();
        JsonReader jsonReader = new JsonReader(jsonFilePath);
        JSONObject[] movieData = jsonReader.read();

        for (JSONObject movieJson : movieData) {
            int id = movieJson.getInt("id");
            String name = movieJson.getString("name");
            int description = movieJson.getInt("description");
            String durationTime = movieJson.getString("durationTime");
            String category = movieJson.getString("category");
            JSONArray languagesJson = movieJson.getJSONArray("languages");
            String[] languages = new String[languagesJson.length()];
            for (int i = 0; i < languagesJson.length(); i++) {
                languages[i] = languagesJson.getString(i);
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
