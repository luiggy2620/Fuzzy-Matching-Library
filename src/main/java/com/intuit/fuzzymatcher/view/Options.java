package com.intuit.fuzzymatcher.view;
import com.intuit.fuzzymatcher.domain.Document;
import com.intuit.fuzzymatcher.domain.Match;
import com.intuit.fuzzymatcher.matchers.UserThemselves;
import com.intuit.fuzzymatcher.models.CategoryFrequency;
import com.intuit.fuzzymatcher.models.User;
import com.intuit.fuzzymatcher.util.data_loader.UserLoader;
import com.intuit.fuzzymatcher.util.generators.IdentifierGenerator;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class Options {

    Scanner scanner = new Scanner(System.in);
    Print print = new Print();
    List<CategoryFrequency> categoryFrequencies = new ArrayList<>();
    List<String> languagesList = new ArrayList<>();
    private final UserLoader userLoader = new UserLoader();
    private final UserThemselves userThemselves = new UserThemselves();

    private int found = 0;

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

    public void printMenu(){
        print.printMenu();
        verifyMenuOption();
    }

    private void verifyMenuOption(){
        if (scanner.hasNextInt()) {
            int options = scanner.nextInt();
            if (options == 1){
                requestUserData();
            } else if (options == 2){
                matchWithMovie();
            } else if (options == 3) {
                matchUserToMovie();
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

    public void requestUserData(){
        String nameUser = askForUsername();
        Date birthday = parseDate(askForBirthdate());
        CategoryFrequency[] categoryFrequencies = getCategoryFrequencies();
        String[] languages = askForPreferredLanguages();
        int rankOfTime = askForRankOfTime();
        User user = new User(new IdentifierGenerator().generateUniqueId(),
                nameUser, birthday, categoryFrequencies, languages,
                rankOfTime);
        List<User> usersToCompare = userLoader.getUsers();
        Map<String, List<Match<Document>>> result =
                userThemselves.match(user, usersToCompare, 5);
        printResult(result);
        printMenu();
    }

    private void printResult(Map<String, List<Match<Document>>> result) {
        result.entrySet().forEach(entry -> {
            entry.getValue().forEach(match -> {
                match.getMatchedWith().getElements().forEach(element -> {
                    if (element.getValue() instanceof Object[]) {
                        System.out.println(Arrays.deepToString((Object[]) element.getValue()));
                    } else {
                        System.out.println(element);
                    }
                });
                System.out.println();
                found++;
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

    private String returnChosenLanguage(){
        print.printToGetPreferredLanguage();
        return getLanguageChoice();
    }

    private String getLanguageChoice() {
        try{
            int language = scanner.nextInt();
            if (language >= 1 && language <= 16) {
                String selectedLanguage = languageMap.get(language);
                if (isLanguageSelected(selectedLanguage)){
                    print.printLanguageAlreadySelected(selectedLanguage, 1);
                    return getLanguageChoice();
                } else {
                    return selectedLanguage;
                }
            } else if (language == 17){
                return askOtherLanguage(17);
            }
        }catch (InputMismatchException e) {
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

    private int askForRankOfTime() {
        print.printToGetMovieTime();
        while (true) {
            try {
                int time = scanner.nextInt();
                if (time >= 40 && time <= 240) {
                    return time;
                } else {
                    print.printErrorMovieTimeRange(40, 240);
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

    private String askForCategory(){
        print.printToGetPreferredCategory();
        return askCategory();
    }

    private String askCategory() {
        try {
            int category = scanner.nextInt();
            if (category >= 1 && category <= 14) {
                String selectedCategory = categoryMap.get(category);
                if (isCategorySelected(selectedCategory)) {
                    print.printCategoryAlreadySelected(selectedCategory , 1);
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
        if (isCategorySelected(otherCategory)){
            print.printCategoryAlreadySelected(otherCategory, 15);
            return askOtherCategory(15);
        }else {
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

    private String askForUsername(){
        print.printToGetUsername();
        return scanner.next();
    }

    private String askForBirthdate(){
        print.printToGetBirthdate();
        return askBirthdayDate();
    }

    private String askBirthdayDate(){
        String birthdate = scanner.next();
        if (isValidDateFormat(birthdate)){
            return birthdate;
        }else {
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
        if (!date.matches("\\d{4}-\\d{2}-\\d{2}")) { return false; }

        String[] parts = date.split("-");
        int year = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int day = Integer.parseInt(parts[2]);

        if (year < 0) { return false; }

        if (month < 1 || month > 12) { return false; }
        if (day < 1 || day > 31) { return false; }
        if (month == 2) {
            boolean isLeapYear = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
            return isLeapYear ? day <= 29 : day <= 28;
        }
        if (month == 4 || month == 6 || month == 9 || month == 11) { return day <= 30; }
        return true;
    }

    private void matchWithMovie(){
        System.out.println(2);
    }

    private void matchUserToMovie(){
        System.out.println(3);
    }
}
