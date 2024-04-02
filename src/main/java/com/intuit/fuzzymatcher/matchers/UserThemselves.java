package com.intuit.fuzzymatcher.matchers;

import com.intuit.fuzzymatcher.component.MatchService;
import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Match;
import com.intuit.fuzzymatcher.models.User;
import com.intuit.fuzzymatcher.util.parsers.UserParser;

import java.util.List;
import java.util.Map;

public class UserThemselves {

    private User userRef;
    private List<User> usersToCompare;
    private MatchService matchService;
    private UserParser userParser;

    public UserThemselves(User userRef, List<User> usersToCompare) {
        this.userRef = userRef;
        this.usersToCompare = usersToCompare;
        this.matchService = new MatchService();
        this.userParser = new UserParser();
    }

    public Map<String, List<Match<Document>>> match() {
        Document toCompare = userParser.userToDocument(userRef);
        List<Document> documentList = userParser.usersToDocuments(usersToCompare);

        return matchService.applyMatchByDocId(toCompare, documentList);
    }
}
