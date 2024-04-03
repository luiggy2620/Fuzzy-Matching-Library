package com.intuit.fuzzymatcher.function.dataMatchers;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.intuit.fuzzymatcher.component.MatchService;
import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Match;
import com.intuit.fuzzymatcher.models.Movie;
import com.intuit.fuzzymatcher.util.data_loader.MovieLoader;
import static com.intuit.fuzzymatcher.domain.ElementType.*;


public class MoviesMatcher {
    /* 
    MovieLoader movieLoader = new MovieLoader();
    List <Movie> movies = movieLoader.getMovies();
    List<Document> documents = movieLoader.moviesToDocumentList();
    List<Document> descriptionDocuments = documents.stream()
                                            .map(doc -> new Document.Builder(doc.getKey())
                                                    .addElement(doc.getElements().stream()
                                                                    .filter(e -> e.getType() == ElementType.TEXT)
                                                                    .filter(e -> e.getValue() instanceof String)
                                                                    .findFirst()
                                                                    .orElseThrow(() -> new RuntimeException("No description found")))
                                                    .createDocument())
                                            .collect(Collectors.toList());

    MatchService matchService = new MatchService();
    Map<String, List<Match<Document>>> matches = matchService.applyMatchByDocId(descriptionDocuments);

    Map<String, List<Match<Document>>> filteredMatches = matches.entrySet().stream()
                                                                .filter(entry -> entry.getValue().stream()
                                                                                        .anyMatch(match -> match.getScore().getResult() >= 0.7))
                                                                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

    Map<Integer, Movie> movieMap = movies.stream()
                                        .collect(Collectors.toMap(Movie::getId, Function.identity()));

    List<Movie> matchedMovies = filteredMatches.values().stream()
                                                .flatMap(List::stream)
                                                .map(Match::getData)
                                                .map(Document::getKey)
                                                .map(movieMap::get)
                                                .collect(Collectors.toList());*/
}
