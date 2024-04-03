package com.intuit.fuzzymatcher.matchers;

import com.intuit.fuzzymatcher.component.MatchService;
import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Match;
import com.intuit.fuzzymatcher.models.Movie;
import com.intuit.fuzzymatcher.models.User;
import com.intuit.fuzzymatcher.util.data_loader.UserLoader;
import com.intuit.fuzzymatcher.util.parsers.MovieParser;
import com.intuit.fuzzymatcher.util.parsers.UserParser;

import java.util.*;

public class MoviesByUser {

    private MatchService matchService;
    private UserParser userParser;
    private MovieParser movieParser;
    private UserLoader userLoader;
    private UserThemselves userThemselves;

    public MoviesByUser() {
        matchService = new MatchService();
        userParser = new UserParser();
        movieParser = new MovieParser();
        userThemselves = new UserThemselves();
        userLoader = new UserLoader();
    }

    public Map<String, List<Match<Document>>> match(User user, List<Movie> movies) {
        Document userRef = userParser.userToDocumentForMovie(user);
        List<Document> moviesToCompare = movieParser.moviesToDocumentList(movies);

        return matchService.applyMatchByDocId(userRef, moviesToCompare);
    }

    public Map<String, List<Match<Document>>> matchUsingAnotherUser(User user, List<Movie> movies) {
        Map<String, List<Match<Document>>> result = userThemselves.match(user, userLoader.getUsers(), 5);
        List<User> similarUsers = userParser.resultMatchingToUsers(result);

        return match(similarUsers, movies);
    }

    public Map<String, List<Match<Document>>> match(List<User> users, List<Movie> movies) {
        List<Document> userRef = userParser.usersToDocumentsForMovie(users);
        List<Document> moviesToCompare = movieParser.moviesToDocumentList(movies);

        return matchService.applyMatchByDocId(userRef, moviesToCompare);
    }

    public Map<String, List<Match<Document>>> match(User user, List<Movie> movies, int limit) {
        Document userRef = userParser.userToDocumentForMovie(user);
        List<Document> moviesToCompare = movieParser.moviesToDocumentList(movies);

        return matchService.applyMatchByDocId(userRef, moviesToCompare, limit);
    }

    public Map<String, List<Match<Document>>> matchUsingAnotherUser(User user, List<Movie> movies, int limit) {
        Map<String, List<Match<Document>>> result = userThemselves.match(user, userLoader.getUsers(), 5);
        List<User> similarUsers = userParser.resultMatchingToUsers(result);

        return match(similarUsers, movies, limit);
    }

    public Map<String, List<Match<Document>>> match(List<User> users, List<Movie> movies, int limit) {
        List<Document> userRef = userParser.usersToDocumentsForMovie(users);
        List<Document> moviesToCompare = movieParser.moviesToDocumentList(movies);

        return matchService.applyMatchByDocId(userRef, moviesToCompare, limit);
    }


}
