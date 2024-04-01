package com.intuit.fuzzymatcher.util.file_readers.json_reader;


import com.intuit.fuzzymatcher.util.file_readers.FileData;
import com.intuit.fuzzymatcher.util.file_readers.FileReadable;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

/**
 * This class is responsible for getting the documents from a JSON file.
 */
public class JsonReader extends FileData<JSONObject> implements FileReadable<JSONObject> {

    private JSONArray documents;
    private final String jsonPath;

    /**
     * This is the constructor method.
     *
     * @param jsonPath is the JSON path as a reference to get documents.
     */
    public JsonReader(String jsonPath) {
        this.jsonPath = jsonPath;
        this.documents = new JSONArray();
    }


    /**
     * This method reads the text files and returns the data.
     *
     * @return file data.
     */
    @Override
    public JSONObject[] read() {
        if (documents.isEmpty()) {
            readJson();
            fillData();
        }

        return data;
    }

    /**
     * This method parse json data to file data.
     */
    private void fillData() {
        setData(new JSONObject[documents.length()]);
        for (int i = 0; i < documents.length(); i++) {
            data[i] = (JSONObject) documents.get(i);
        }
    }

    /**
     * This method gets the documents from the JSON file.
     */
    private void readJson() {
        documents = new JSONArray(getFilePath());
    }

    /**
     * This method gets the address of the JSON file.
     *
     * @return path JSON file.
     */
    private String getFilePath() {
        try {
            File filePath = new File(jsonPath);
            return new String(Files.readAllBytes(filePath.toPath()));
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

}

