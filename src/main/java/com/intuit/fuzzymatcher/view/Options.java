package com.intuit.fuzzymatcher.view;
import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Match;
import com.intuit.fuzzymatcher.matchers.MovieThemselves;
import com.intuit.fuzzymatcher.matchers.MoviesByUser;
import com.intuit.fuzzymatcher.matchers.UserThemselves;
import com.intuit.fuzzymatcher.models.AgeClassification;
import com.intuit.fuzzymatcher.models.CategoryFrequency;
import com.intuit.fuzzymatcher.models.Movie;
import com.intuit.fuzzymatcher.models.User;
import com.intuit.fuzzymatcher.util.data_loader.MovieLoader;
import com.intuit.fuzzymatcher.util.data_loader.UserLoader;
import com.intuit.fuzzymatcher.util.generators.IdentifierGenerator;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class Options {

    Scanner scanner = new Scanner(System.in);
    Print print = new Print();
    List<CategoryFrequency> categoryFrequencies;
    List<String> languagesList;
    List<String> categoryListMovie;
    private final UserLoader userLoader = new UserLoader();
    private final UserThemselves userThemselves = new UserThemselves();
    private final MovieThemselves movieThemselves = new MovieThemselves();
    private final MovieLoader movieLoader = new MovieLoader();
    private final MoviesByUser moviesByUser = new MoviesByUser();

    public static final String RESET = "\033[0m";

    public static final String YELLOW_BOLD = "\033[1;33m";
    public static final String PURPLE_BOLD = "\033[1;35m";

    public static final String GREEN_BOLD_BRIGHT = "\033[1;92m";

    private int foundUser = 0;
    private final int foundMovie = 0;

    private final Map<Integer, String> categoryMap = new HashMap<>();

    {
        categoryMap.put(1, "Action");
        categoryMap.put(2, "Adventure");
        categoryMap.put(3, "Animation");
        categoryMap.put(4, "Biography");
        categoryMap.put(5, "Comedy");
        categoryMap.put(6, "Crime");
        categoryMap.put(7, "Documentary");
        categoryMap.put(8, "Drama");
        categoryMap.put(9, "Fantasy");
        categoryMap.put(10, "Horror");
        categoryMap.put(11, "Mystery");
        categoryMap.put(12, "Romance");
        categoryMap.put(13, "Science Fiction");
        categoryMap.put(14, "Thriller");
    }

    private final Map<Integer, String> languageMap = new HashMap<>();

    {
        languageMap.put(1, "Arabic");
        languageMap.put(2, "Bengali");
        languageMap.put(3, "Dutch");
        languageMap.put(4, "English");
        languageMap.put(5, "French");
        languageMap.put(6, "Hindi");
        languageMap.put(7, "Italian");
        languageMap.put(8, "Japanese");
        languageMap.put(9, "Korean");
        languageMap.put(10, "Mandarin Chinese");
        languageMap.put(11, "Portuguese");
        languageMap.put(12, "Russian");
        languageMap.put(13, "Spanish");
        languageMap.put(14, "Turkish");
        languageMap.put(15, "Urdu");
        languageMap.put(16, "Vietnamese");
        languageMap.put(17, "Other");
    }

    public void printMenu() {
        categoryFrequencies = new ArrayList<>();
        languagesList = new ArrayList<>();
        categoryListMovie = new ArrayList<>();
        print.printMenu();
        verifyMenuOption();
    }

    private void verifyMenuOption() {
        if (scanner.hasNextInt()) {
            int options = scanner.nextInt();
            if (options == 1) {
                requestUserData();
            } else if (options == 2) {
                requestMovieData();
            } else if (options == 3) {
                matchUserToMovie();
            }  else if (options == 4) {
                System.exit(0);
            } else {
                print.printErrorNumberChose();
                verifyMenuOption();
            }
        } else {
            print.printErrorNumberChose();
            scanner.next();
            verifyMenuOption();
        }
    }

    public void requestUserData() {
        String nameUser = askForUsername();
        Date birthday = parseDate(askForBirthdate());
        CategoryFrequency[] categoryFrequencies = getCategoryFrequencies();
        String[] languages = askForPreferredLanguages();
        int rankOfTime = askForRankOfTime(1);
        User user = new User(new IdentifierGenerator().generateUniqueId(),
                nameUser, birthday, categoryFrequencies, languages,
                rankOfTime);
        List<User> usersToCompare = userLoader.getUsers();
        Map<String, List<Match<Document>>> result =
                userThemselves.match(user, usersToCompare, 5);
        printUser(user);
        System.out.println(YELLOW_BOLD + "\n\nTop 5 Users found" + RESET);
        printResult(result);
        printMenu();
    }

    private void printUser(User user) {
        System.out.println();
        System.out.println(PURPLE_BOLD + "User Details:");
        System.out.println("Name: " + user.getName());
        System.out.println("Date of Birth: " + user.getBirthdate());
        System.out.println("Preferred Categories:");
        for (CategoryFrequency cf : user.getCategoryFrequencyList()) {
            System.out.println("- " + cf.getCategory() + ": " + cf.getFrequency());
        }
        System.out.println("Preferred Languages:");
        for (String language : user.getLanguages()) {
            System.out.println("- " + language);
        }
        System.out.println("Rank Of Time: " + user.getRankOfTime() + RESET);
    }

    private void printResult(Map<String, List<Match<Document>>> result) {
        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                Document userDocument = match.getMatchedWith();
                StringBuilder output = new StringBuilder();
                if (userDocument.hasIdentifier()) {
                    System.out.println(GREEN_BOLD_BRIGHT + userDocument.getIdentifier()
                            + " | " + match.getScore().getResult() + " Of matching " + RESET);
                } else {
                    System.out.println(GREEN_BOLD_BRIGHT + match.getScore().getResult() + " Of matching " + RESET);
                }
                match.getMatchedWith().getElements().forEach(element -> {
                    if (element.getValue() instanceof Object[]) {
                        Object[] arr = (Object[]) element.getValue();
                        output.append("- ")
                                .append(Arrays.deepToString(arr).replace(",", " - "))
                                .append("\n");
                    } else {
                        output.append("- ").append(element).append("\n");
                    }
                });
                System.out.println(output);
                foundUser++;
            });
        });
    }


    public String[] askForPreferredLanguages() {
        askForLanguage();
        return languagesList.toArray(new String[0]);
    }

    private void askForLanguage() {
        do {
            String languageChoice = returnChosenLanguage();
            languagesList.add(languageChoice);
        } while (askForMoreLanguages());
    }

    private String askOtherLanguage(int option) {
        print.printToWritePreferredLanguage();
        String otherLanguage = scanner.next();
        if (isLanguageSelected(otherLanguage)) {
            print.printLanguageAlreadySelected(otherLanguage, 17);
            return askOtherLanguage(17);
        } else {
            return otherLanguage;
        }
    }

    private String returnChosenLanguage() {
        print.printToGetPreferredLanguage();
        return getLanguageChoice();
    }

    private String getLanguageChoice() {
        try {
            int language = scanner.nextInt();
            if (language >= 1 && language <= 16) {
                String selectedLanguage = languageMap.get(language);
                if (isLanguageSelected(selectedLanguage)) {
                    print.printLanguageAlreadySelected(selectedLanguage, 1);
                    return getLanguageChoice();
                } else {
                    return selectedLanguage;
                }
            } else if (language == 17) {
                return askOtherLanguage(17);
            }
        } catch (InputMismatchException e) {
            print.printErrorNumberChose();
            scanner.nextLine();
            return getLanguageChoice();
        }
        return "";
    }

    private boolean isLanguageSelected(String language) {
        for (String s : languagesList) {
            if (s.equalsIgnoreCase(language)) {
                return true;
            }
        }
        return false;
    }

    private boolean askForMoreLanguages() {
        print.printAddMoreAsk("language");
        scanner.nextLine();
        while (true) {
            try {
                int response = scanner.nextInt();
                if (response == 1 || response == 2) {
                    return response == 1;
                } else {
                    print.printErrorYesOrNo();
                }
            } catch (InputMismatchException e) {
                print.printErrorYesOrNo();
                scanner.nextLine();
            }
        }
    }

    private int askForRankOfTime(int option) {
        print.printToGetMovieTime(option);
        while (true) {
            try {
                int time = scanner.nextInt();
                if (time >= 40 && time <= 240) {
                    return time;
                } else {
                    print.printErrorRange(40, 240);
                }
            } catch (InputMismatchException e) {
                print.printErrorNumberChose();
                scanner.next();
            }
        }
    }

    public CategoryFrequency[] getCategoryFrequencies() {
        askForCategoryFrequencies();
        return categoryFrequencies.toArray(new CategoryFrequency[0]);
    }

    private void askForCategoryFrequencies() {
        do {
            String category = askForCategory();
            int frequency = askForFrequency();
            categoryFrequencies.add(new CategoryFrequency(category, frequency));

        } while (askForMoreCategories());
    }


    private boolean askForMoreCategories() {
        print.printAddMoreAsk("category");
        scanner.nextLine();
        while (true) {
            try {
                int response = scanner.nextInt();
                if (response == 1 || response == 2) {
                    return response == 1;
                } else {
                    print.printErrorYesOrNo();
                }
            } catch (InputMismatchException e) {
                print.printErrorYesOrNo();
                scanner.nextLine();
            }
        }
    }

    private int askForFrequency() {
        while (true) {
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                print.printErrorNumberChose();
                scanner.next();
            }
        }
    }

    private String askForCategory() {
        print.printToGetPreferredCategory();
        return askCategory();
    }

    private String askCategory() {
        try {
            int category = scanner.nextInt();
            if (category >= 1 && category <= 14) {
                String selectedCategory = categoryMap.get(category);
                if (isCategorySelected(selectedCategory)) {
                    print.printCategoryAlreadySelected(selectedCategory, 1);
                    return askCategory();
                } else {
                    print.printHowOftenUserSeeTheCategory(selectedCategory);
                    return selectedCategory;
                }
            } else if (category == 15) {
                scanner.nextLine();
                return askOtherCategory(15);
            } else {
                print.printInvalidOption();
                return askCategory();
            }
        } catch (InputMismatchException e) {
            print.printErrorNumberChose();
            scanner.nextLine();
            return askCategory();
        }
    }

    private String askOtherCategory(int option) {
        print.printCategoryUserLike();
        String otherCategory = scanner.nextLine().trim();
        if (isCategorySelected(otherCategory)) {
            print.printCategoryAlreadySelected(otherCategory, 15);
            return askOtherCategory(15);
        } else {
            print.printHowOftenUserSeeTheCategory(otherCategory);
            return otherCategory;
        }
    }

    private boolean isCategorySelected(String category) {
        for (CategoryFrequency cf : categoryFrequencies) {
            if (cf.getCategory().equalsIgnoreCase(category)) {
                return true;
            }
        }
        return false;
    }

    private String askForUsername() {
        print.printToGetUsername();
        scanner.nextLine();
        String nameUser = scanner.nextLine();
        return nameUser;
    }

    private String askForBirthdate() {
        print.printToGetBirthdate();
        return askBirthdayDate();
    }

    private String askBirthdayDate() {
        String birthdate = scanner.next();
        if (isValidDateFormat(birthdate)) {
            return birthdate;
        } else {
            print.printErrorBirthdate();
            return askBirthdayDate();
        }
    }

    private Date parseDate(String input) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        dateFormat.setLenient(false);
        try {
            return dateFormat.parse(input);
        } catch (ParseException e) {
            return null;
        }
    }

    public static boolean isValidDateFormat(String date) {
        if (!date.matches("\\d{4}-\\d{2}-\\d{2}")) {
            return false;
        }

        String[] parts = date.split("-");
        int year = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int day = Integer.parseInt(parts[2]);

        if (year < 0) {
            return false;
        }

        if (month < 1 || month > 12) {
            return false;
        }
        if (day < 1 || day > 31) {
            return false;
        }
        if (month == 2) {
            boolean isLeapYear = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
            return isLeapYear ? day <= 29 : day <= 28;
        }
        if (month == 4 || month == 6 || month == 9 || month == 11) {
            return day <= 30;
        }
        return true;
    }

    private void requestMovieData() {
        String nameMovie = askForNameForMovie();
        String description = askForDescriptionForMovie();
        int durationMovie = askForRankOfTime(2);
        String[] category = askForCategoryForMovie();
        String[] languages = askForPreferredLanguages();
        AgeClassification ageClassification = askForAgeClassification();
        Movie movie = new Movie(new IdentifierGenerator().generateUniqueId(),
                nameMovie, description, durationMovie, category, languages,
                ageClassification);

        List<Movie> movieToCompare = movieLoader.getMovies();
        Map<String, List<Match<Document>>> result =
                movieThemselves.match(movie, movieToCompare, 5);
        printMovie(movie);
        System.out.println(YELLOW_BOLD + "\n\nTop 5 Movie found");
        printResult(result);
        printMenu();
    }

    private void printMovie(Movie movie) {
        System.out.println();
        System.out.println(PURPLE_BOLD + "Movie Details:");
        System.out.println("Title: " + movie.getName());
        System.out.println("Description: " + movie.getDescription());
        System.out.println("Duration Movie: " + movie.getDurationTime());
        System.out.println("Preferred Languages:");
        for (String categories : movie.getCategory()) {
            System.out.println("- " + categories);
        }
        for (String languages : movie.getLanguages()) {
            System.out.println("- " + languages);
        }
        System.out.println("Age Classification: \nMin Age: " + movie.getAgeClassification().getMinAge()
                + "\nMax Age: " + movie.getAgeClassification().getMaxAge());

    }


    private AgeClassification askForAgeClassification() {
        print.printToGetAgeClassification();
        return getValidAgeClassification();
    }

    private AgeClassification getValidAgeClassification() {
        int minAge = askForMinAge();
        int maxAge = askForMaxAge();
        while (!isValidAgeRange(minAge, maxAge)) {
            print.printErrorRange(minAge, maxAge);
            minAge = askForMinAge();
            maxAge = askForMaxAge();
        }
        return new AgeClassification(minAge, maxAge);
    }

    private int askForMinAge() {
        print.printToMinAge();
        return getValidAgeInput();
    }

    private int askForMaxAge() {
        print.printToMaxAge();
        return getValidAgeInput();
    }

    private int getValidAgeInput() {
        while (true) {
            try {
                int age = scanner.nextInt();
                if (isValidAge(age)) {
                    return age;
                } else {
                    print.printErrorNumberChose();
                }
            } catch (InputMismatchException e) {
                print.printErrorNumberChose();
                scanner.next();
            }
        }
    }

    private boolean isValidAge(int age) {
        return age >= 3 && age <= 100;
    }

    private boolean isValidAgeRange(int minAge, int maxAge) {
        return isValidAge(minAge) && isValidAge(maxAge) && minAge <= maxAge;
    }

    public String[] askForCategoryForMovie() {
        askForCategoryMovie();
        return categoryListMovie.toArray(new String[0]);
    }

    private void askForCategoryMovie() {
        do {
            String categoryMovieChoice = askForPreferredCategory();
            categoryListMovie.add(categoryMovieChoice);
        } while (askForMoreCategoryMovie());
    }

    private boolean askForMoreCategoryMovie(){
        print.printAddMoreAsk("category Movie");
        scanner.nextLine();
        while (true) {
            try {
                int response = scanner.nextInt();
                if (response == 1 || response == 2) {
                    return response == 1;
                } else {
                    print.printErrorYesOrNo();
                }
            } catch (InputMismatchException e) {
                print.printErrorYesOrNo();
                scanner.nextLine();
            }
        }
    }

    private String askForPreferredCategory() {
        print.printToGetPreferredCategory();
        return getCategoryChoiceForMovie();
    }

    private String getCategoryChoiceForMovie() {
        try {
            int category = scanner.nextInt();
            if (category >= 1 && category <= 14) {
                String selectedCategory = categoryMap.get(category);
                if (isCategoryMovieSelected(selectedCategory)) {
                    print.printCategoryAlreadySelected(selectedCategory, 1);
                    return getCategoryChoiceForMovie();
                } else {
                    return selectedCategory;
                }
            } else if (category == 15) {
                return askAnotherCategoryForMovies(15);
            } else {
                print.printInvalidOption();
                return getCategoryChoiceForMovie();
            }
        } catch (InputMismatchException e) {
            print.printErrorNumberChose();
            scanner.nextLine();
            return getCategoryChoiceForMovie();
        }
    }

    private String askAnotherCategoryForMovies(int option) {
        print.printCategoryUserLike();
        String otherCategory = scanner.nextLine().trim();
        if (isCategoryMovieSelected(otherCategory)) {
            print.printCategoryAlreadySelected(otherCategory, 15);
            return askAnotherCategoryForMovies(15);
        } else {
            return otherCategory;
        }
    }

    private boolean isCategoryMovieSelected(String language) {
        for (String s : categoryListMovie) {
            if (s.equalsIgnoreCase(language)) {
                return true;
            }
        }
        return false;
    }

    private String askForNameForMovie() {
        print.printToGetNameMovie();
        scanner.nextLine();
        String nameMovie = scanner.nextLine();
        return nameMovie;
    }

    private String askForDescriptionForMovie() {
        print.printToGetDescriptionMovie();
        String description = scanner.nextLine();
        return description;
    }

    private void matchUserToMovie(){
        String nameUser = askForUsername();
        Date birthday = parseDate(askForBirthdate());
        CategoryFrequency[] categoryFrequencies = getCategoryFrequencies();
        String[] languages = askForPreferredLanguages();
        int rankOfTime = askForRankOfTime(1);
        User user = new User(new IdentifierGenerator().generateUniqueId(),
                nameUser, birthday, categoryFrequencies, languages,
                rankOfTime);
        List<Movie> movies = movieLoader.getMovies();

        Map<String, List<Match<Document>>> resultOne =
                moviesByUser.matchUsingAnotherUser(user, movies, 5);

        Map<String, List<Match<Document>>> resultTwo =
                moviesByUser.match(user, movies, 5);

        print.printMovieAndUserSimilar();
        print.printRecommendationsForYou();
        print.chooseOptionOneOrTwo();
        print(resultOne, resultTwo, user);
        printMenu();
    }

    private void print(Map<String, List<Match<Document>>> resultOne, Map<String, List<Match<Document>>> resultTwo, User user){
        if (scanner.hasNextInt()) {
            int options = scanner.nextInt();
            if (options == 1) {
                printUser(user);
                System.out.println(YELLOW_BOLD + "\n\nTop 5 Users found");
                printResult(resultOne);
            } else if (options == 2) {
                printUser(user);
                System.out.println(YELLOW_BOLD + "\n\nTop 5 Users found");
                printResult(resultTwo);
            } else {
                print.printErrorNumberChose();
                verifyMenuOption();
            }
        } else {
            print.printErrorNumberChose();
            scanner.next();
            verifyMenuOption();
        }
    }
}
