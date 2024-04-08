package com.intuit.fuzzymatcher.util.parsers;

import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Element;
import com.intuit.fuzzymatcher.models.AgeClassification;
import com.intuit.fuzzymatcher.models.Movie;

import java.util.ArrayList;
import java.util.List;

import static com.intuit.fuzzymatcher.domain.ElementType.*;

/**
 * This class is responsible for parsing movie data into documents suitable for matching.
 */
public class MovieParser {

    /**
     * This method converts a movie object into a document object for general matching purposes.
     *
     * @param movie the movie data to be converted
     * @return the document object representing the Movie
     */
    public Document movieToDocument(Movie movie) {
        Document document = new Document.Builder("movie-" + movie.getId())
                .addElement(new Element.Builder<String>().setValue(movie.getName())
                        .setType(NAME)
                        .setWeight(1)
                        .createElement())
                .addElement(new Element.Builder<String>().setValue(movie.getDescription())
                        .setType(TEXT_JARO_WINKLER)
                        .setWeight(2)
                        .createElement())
                .addElement(new Element.Builder<Integer>().setValue(movie.getDurationTime())
                        .setType(NUMBER_IN_RANGE)
                        .setWeight(1)
                        .createElement())
                .addElement(new Element.Builder<String[]>().setValue(movie.getCategory())
                        .setType(ARRAY_OF_STRINGS)
                        .setWeight(4)
                        .createElement())
                .addElement(new Element.Builder<String[]>().setValue(movie.getLanguages())
                        .setType(ARRAY_OF_STRINGS)
                        .setWeight(3)
                        .createElement())
                .addElement(new Element.Builder<AgeClassification>().setValue(movie.getAgeClassification())
                        .setType(AGE_CLASSIFICATION)
                        .setWeight(3)
                        .createElement())
                .createDocument();
        return document;
    }

    /**
     * This method converts a list of movie objects into a list of document objects for general matching purposes.
     *
     * @param movies the list of movie objects to be converted
     * @return the list of document objects representing the Movies
     */
    public List<Document> moviesToDocumentList(List<Movie> movies) {
        List<Document> documents = new ArrayList<>();

        for (Movie movie : movies) {
            Document document = movieToDocument(movie);
            documents.add(document);
        }
        return documents;
    }

    /**
     * This method converts a movie object into a document object specifically tailored for user matching purposes.
     *
     * @param movie the movie data to be converted
     * @return the document object representing the Movie for user matching
     */
    public Document movieToDocumentForUsers(Movie movie) {
        Document document = new Document.Builder("movie-" + movie.getId())
                .setIdentifier(movie.getName())
                .addElement(new Element.Builder<Integer>().setValue(movie.getDurationTime())
                        .setType(NUMBER_IN_RANGE)
                        .createElement())
                .addElement(new Element.Builder<String[]>().setValue(movie.getCategory())
                        .setType(ARRAY_OF_STRINGS)
                        .setWeight(8)
                        .createElement())
                .addElement(new Element.Builder<String[]>().setValue(movie.getLanguages())
                        .setType(ARRAY_OF_STRINGS)
                        .createElement())
                .createDocument();
        return document;
    }

    /**
     * This method converts a list of movie objects into a list of document objects specifically tailored for user matching purposes.
     *
     * @param movies the list of movie objects to be converted
     * @return the list of document objects representing the Movies for user matching
     */
    public List<Document> moviesToDocumentListForUsers(List<Movie> movies) {
        List<Document> documents = new ArrayList<>();

        for (Movie movie : movies) {
            Document document = movieToDocumentForUsers(movie);
            documents.add(document);
        }
        return documents;
    }

   
}
