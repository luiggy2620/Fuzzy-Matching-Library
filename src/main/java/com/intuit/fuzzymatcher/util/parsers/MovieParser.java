package com.intuit.fuzzymatcher.util.parsers;

import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Element;
import com.intuit.fuzzymatcher.models.AgeClassification;
import com.intuit.fuzzymatcher.models.Movie;

import java.util.ArrayList;
import java.util.List;

import static com.intuit.fuzzymatcher.domain.ElementType.TEXT;

public class MovieParser {

    public Document movieToDocument(Movie movie) {
        Document document = new Document.Builder(String.valueOf(movie.getId()))
                .addElement(new Element.Builder<String>().setValue(movie.getDescription())
                        .setType(TEXT)
                        .createElement())
                .addElement(new Element.Builder<Integer>().setValue(movie.getDurationTime())
                        .setType(TEXT)
                        .createElement())
                .addElement(new Element.Builder<String[]>().setValue(movie.getCategory())
                        .setType(TEXT)
                        .createElement())
                .addElement(new Element.Builder<String[]>().setValue(movie.getLanguages())
                        .setType(TEXT)
                        .createElement())
                .addElement(new Element.Builder<AgeClassification>().setValue(movie.getAgeClassification())
                        .setType(TEXT)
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

}
