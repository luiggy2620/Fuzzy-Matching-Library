package com.intuit.fuzzymatcher.matchers;

import com.intuit.fuzzymatcher.component.MatchService;
import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Match;
import com.intuit.fuzzymatcher.models.User;
import com.intuit.fuzzymatcher.util.parsers.UserParser;

import java.util.List;
import java.util.Map;

public class UserThemselves {

    private MatchService matchService;
    private UserParser userParser;

    public UserThemselves() {
        this.matchService = new MatchService();
        this.userParser = new UserParser();
    }

    public Map<String, List<Match<Document>>> match(User userRef, List<User> usersToCompare) {
        Document ref = userParser.userToDocument(userRef);
        List<Document> toCompare = userParser.usersToDocuments(usersToCompare);

        return matchService.applyMatchByDocId(ref, toCompare);
    }

    public Map<String, List<Match<Document>>> match(List<User> usersRef, List<User> usersToCompare) {
        List<Document> ref = userParser.usersToDocuments(usersRef);
        List<Document> toCompare = userParser.usersToDocuments(usersToCompare);

        return matchService.applyMatchByDocId(ref, toCompare);
    }
}
