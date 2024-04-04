package com.intuit.fuzzymatcher.view;

public class Print {

    public void printMenu(){
        System.out.println("Choose an option:\n" +
                "1. Match with users\n" +
                "2. Match with Movie\n" +
                "3. Match user to Movie\n" +
                "4. Exit");
        signToEnterData();
    }

    public void printErrorNumberChose(){
        System.out.println("Enter a correct number please");
        signToEnterData();
    }

    public void printInvalidOption(){
        System.out.println("Invalid option");
        signToEnterData();
    }

    public void printErrorBirthdate(){
        System.out.println("Enter a correct date of birth in the format of (Year-Month-Day)");
        signToEnterData();
    }

    private void signToEnterData(){
        System.out.print(">> ");
    }

    public void printToGetUsername(){
        System.out.print("Enter your details:\nFull Name: ");
    }

    public void printToGetBirthdate(){
        System.out.print("Birthdate (Year-Month-Day): ");
    }

    public void printToGetPreferredCategory(){
        System.out.print("What category of movies do you prefer?\n" +
                "1. Action\n" +
                "2. Adventure\n" +
                "3. Animation\n" +
                "4. Biography\n" +
                "5. Comedy\n" +
                "6. Crime\n" +
                "7. Documentary\n" +
                "8. Drama\n" +
                "9. Fantasy\n" +
                "10. Horror\n" +
                "11. Mystery\n" +
                "12. Romance\n" +
                "13. Science Fiction\n" +
                "14. Thriller\n" +
                "15. other\n");
        signToEnterData();
    }

    public void printHowOftenUserSeeTheCategory(String category){
        System.out.println("How often do you see " + category + " movies?");
        signToEnterData();
    }

    public void printCategoryUserLike(){
        System.out.println("Write which category you like?");
        signToEnterData();
    }

    public void printAddMoreAsk(String type){
        System.out.print("Do you have more " + type + " to add? \n1. Yes\n2. No\n");
        signToEnterData();
    }

    public void printErrorYesOrNo(){
        System.out.println("Please enter '1. Yes' or '2. No'");
        signToEnterData();
    }

    public void printCategoryAlreadySelected(String selectedCategory, int options) {
        System.out.println("The " + selectedCategory + " category was already selected previously, select another");
        if (options != 15){
            signToEnterData();
        }
    }

    public void printLanguageAlreadySelected(String language, int options) {
        System.out.println("The " + language + " language was already selected previously, select another");
        if (options != 17){
            signToEnterData();
        }
    }

    public void printToGetPreferredLanguage() {
        System.out.println("Do you have a preferred language?\n" +
                "1. Arabic\n" +
                "2. Bengali\n" +
                "3. Dutch\n" +
                "4. English\n" +
                "5. French\n" +
                "6. Hindi\n" +
                "7. Italian\n" +
                "8. Japanese\n" +
                "9. Korean\n" +
                "10. Mandarin Chinese\n" +
                "11. Portuguese\n" +
                "12. Russian\n" +
                "13. Spanish\n" +
                "14. Turkish\n" +
                "15. Urdu\n" +
                "16. Vietnamese\n" +
                "17. other");
        signToEnterData();
    }

    public void printToWritePreferredLanguage() {
        System.out.println("Write a preferred language:");
        signToEnterData();
    }



    public void printToGetMovieTime(int option) {
        if (option == 1){
            System.out.println("How long do you like to watch a movie (choose a range of 40-240)?");
            signToEnterData();
        }else {
            System.out.println("What is the duration of the movie? (choose a range of 40-240)?");
            signToEnterData();
        }
    }

    public void printErrorRange(int rangeOne, int rangeTwo) {
        System.out.println("Enter a number according to the range of " + rangeOne + " - " + rangeTwo);
        signToEnterData();
    }

    public void printToGetNameMovie(){
        System.out.print("Enter your details:\nName Movie: ");
    }

    public void printToGetDescriptionMovie(){
        System.out.println("Description ");
        signToEnterData();
    }

    public void printToGetAgeClassification() {
        System.out.println("Enter the age rating of the movie (Min:3, Max:100)");
    }
    public void printToMinAge() {
        System.out.print("Min Age: ");
    }

    public void printToMaxAge() {
        System.out.print("Max Age: ");
    }

    public void printMovieAndUserSimilar(){
        System.out.println("1. Do you want to see additional recommendations from users similar to you?");
    }

    public void printRecommendationsForYou(){
        System.out.println("2. Do you want to see recommendations just for you?");
    }

    public void chooseOptionOneOrTwo(){
        System.out.println("Please choose 1 or 2");
        signToEnterData();
    }
}
