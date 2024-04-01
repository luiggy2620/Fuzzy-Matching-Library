import com.intuit.fuzzymatcher.component.MatchService;
import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Element;
import com.intuit.fuzzymatcher.domain.Match;
import database.UserLanguageMatch;
import models.Category;
import models.User;
import utils.data_loader.UserLoader;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.intuit.fuzzymatcher.domain.ElementType.*;

public class App {
    public static void main(String[] args) {

/*
    Read Json = User
name, birthdate, categoryFrequencyList, languages, rankOfTime


User user1 = new User(1, "Maria Carmen Rosa Valverde",
    "1990-03-15", New ArrayList<String> [{"category": "Action","frequency": 10},{"category": "Crime","frequency": 5}],
    New ArrayList<String> ["English", "French"], 120)
 */
        //        String[][] input = {
//                {"1", "Steven Wilson", "45th Avenue 5th st."},
//                {"2", "John Doe", "546 freeman ave"},
//                {"3", "Stephen Wilkson", "45th Ave 5th Street"}
//        };
//
//        List<Document> documentList = Arrays.asList(input).stream().map(contact -> {
//            return new Document.Builder(contact[0])
//                    .addElement(new Element.Builder<String>().setValue(contact[1]).setType(NAME).createElement())
//                    .addElement(new Element.Builder<String>().setValue(contact[2]).setType(ADDRESS).createElement())
//                    .createDocument();
//        }).collect(Collectors.toList());
//
//        MatchService matchService = new MatchService();
//        Map<String, List<Match<Document>>> result = matchService.applyMatchByDocId(documentList);
//
//        result.entrySet().forEach(entry -> {
//            entry.getValue().forEach(match -> {
//                System.out.println("Data: " + match.getData() + " Matched With: " + match.getMatchedWith() + " Score: " + match.getScore().getResult());
//            });
//        });



        /*-------------------------------------------------*/
        UserLanguageMatch userLanguageMatch = new UserLanguageMatch();

        User user = new User(
                11,
                "Pablo Martinez",
                "1984-12-10",
                new ArrayList<>(Arrays.asList(
                        new Category("Comedy", 15),
                        new Category("Romance", 7),
                        new Category("Science_Fiction", 7)
                )),
                new ArrayList<>(Arrays.asList("English", "Japanese")),
                110
        );

        List<Document> users = userLanguageMatch.getUsersWithMatchingLanguages(user);

        userLanguageMatch.printUsers(users);

        // Cargar usuarios del JSON
//        UserLoader userLoader = new UserLoader();
//        List<User> jsonUsers = userLoader.getUsers();
//
//        // Crear documentos para los usuarios del JSON
//        List<Document> jsonDocuments = jsonUsers.stream()
//                .map(user -> userToDocument(user))
//                .collect(Collectors.toList());
//
//        // Cargar usuarios del otro origen
//        List<User> otherUsers = new ArrayList<>(); // Aquí debes cargar los usuarios de tu otra fuente
//
//        // Crear documentos para los usuarios del otro origen
//        List<Document> otherDocuments = otherUsers.stream()
//                .map(user -> userToDocument(user))
//                .collect(Collectors.toList());
//
//        // Hacer coincidir los documentos
//        MatchService matchService = new MatchService();
//        Map<String, List<Match<Document>>> result = matchService.applyMatchByDocId(jsonDocuments, otherDocuments);
//
//        // Imprimir resultados
//        result.entrySet().forEach(entry -> {
//            entry.getValue().forEach(match -> {
//                System.out.println("Data: " + match.getData() + " Matched With: " + match.getMatchedWith() + " Score: " + match.getScore().getResult());
//            });
//        });
//    }
//
//    private static Document userToDocument(User user) {
//        Document document = new Document.Builder(Integer.toString(user.getId()))
//                .addElement(new Element.Builder<String>().setValue(user.getName()).setType(TEXT).createElement())
//                .addElement(new Element.Builder<String>().setValue(user.getBirthdate()).setType(TEXT).createElement())
//                .addElement(new Element.Builder<String>().setValue(user.getCategoryFrequencyList().stream()
//                        .map(category -> category.getCategory() + ": " + category.getFrequency())
//                        .collect(Collectors.joining(", "))).setType(TEXT).createElement())
//                .addElement(new Element.Builder<ArrayList<String>>().setValue(user.getLanguages()).setType(TEXT).createElement())
//                .addElement(new Element.Builder<Integer>().setValue(user.getRankOfTime()).setType(TEXT).createElement())
//                .createDocument();
//        return document;

    }
}
