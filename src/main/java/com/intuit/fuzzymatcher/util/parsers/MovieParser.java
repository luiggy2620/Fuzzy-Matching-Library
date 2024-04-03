package com.intuit.fuzzymatcher.util.parsers;

import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Element;
import com.intuit.fuzzymatcher.models.Movie;

import java.util.ArrayList;
import java.util.List;

import static com.intuit.fuzzymatcher.domain.ElementType.*;

public class MovieParser {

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
                .createDocument();
        return document;
    }

    public List<Document> moviesToDocumentList(List<Movie> movies) {
        List<Document> documents = new ArrayList<>();

        for (Movie movie : movies) {
            Document document = movieToDocument(movie);
            documents.add(document);
        }
        return documents;
    }

    public Document movieToDocumentForUsers(Movie movie) {
        Document document = new Document.Builder("movie-" + movie.getId())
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

}
