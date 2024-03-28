package utils.file_readers.json_reader;


import org.json.JSONArray;
import org.json.JSONObject;
import utils.file_readers.FileData;
import utils.file_readers.FileReadable;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class JsonReader extends FileData<JSONObject> implements FileReadable<JSONObject> {

    private JSONArray documents;
    private final String jsonPath;

    public JsonReader(String jsonPath) {
        this.jsonPath = jsonPath;
        this.documents = new JSONArray();
    }


    @Override
    public JSONObject[] read() {
        if (documents.isEmpty()) {
            readJson();
            fillData();
        }

        return data;
    }

    private void fillData() {
        setData(new JSONObject[documents.length()]);
        for (int i = 0; i < documents.length(); i++) {
            data[i] = (JSONObject) documents.get(i);
        }
    }

    private void readJson() {
        documents = new JSONArray(getFilePath());
    }

    private String getFilePath() {
        try {
            File filePath = new File(jsonPath);
            return new String(Files.readAllBytes(filePath.toPath()));
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

}

