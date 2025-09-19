import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        boolean playing = true;
        welcome();
        playGame(playing,input);
    }
    //Selve spillet der bliver spillet fra main.
    public static void playGame(boolean playing,Scanner input) {
        int totalGuesses = 0;
        int guess = 0;
        while (playing) {
            int numberToGuess = difficultyChoice(input);
            boolean game = true;
            while (game) {
                System.out.println("Guess a number");
                guess = input.nextInt();
                    totalGuesses++;
                    if (checkAnswer(guess, numberToGuess)==1) {
                        System.out.println("Congratulations! You guessed it!");
                        System.out.println("It took you " + totalGuesses + " guesses.");
                        playing = playAgain(input);
                        game = false;
                        totalGuesses = 0;
                    } else if (checkAnswer(guess, numberToGuess)==0) {
                        System.out.println("The number you guessed is incorrect and is higher then the correct number");
                    } else {
                        System.out.println("The number you guessed is incorrect and is lower then the correct number");
                    }
            }
        }
    }
    //Metode for at informere brugeren om deres svar er korret eller forkert.
    //Informere også om, at deres forkerte svar er for højt eller lavt.
    public static int checkAnswer(int guess, int numberToGuess) {
        int check;
        if (numberToGuess == guess) {
            check = 1;
            return check;
        } else if (numberToGuess < guess) {
            check = 0;
            return check;
        } else {
            check = -1;
            return check;
        }
    }
    //Velkomst besked når spillet starter.
    public static void welcome() {
        System.out.println("Welcome to guess a number.");
        System.out.println("Here you will choose a difficulty choice");
        System.out.println("The choices are between:");
        System.out.println("Easy that is between 0-10");
        System.out.println("Medium that is between 0-50");
        System.out.println("Hard that is between 0-100");
    }
    //Metode for at styre hvad spilleren vælger af sværhedsgrad og hvad for et range af random nummer de skal have.
    public static int difficultyChoice(Scanner input) {
        boolean check = false;
        Random rand = new Random();
        int randNumber = 0;
        System.out.print("Enter your difficulty choice: Easy, Medium, Hard: ");
        String diff = input.next().toLowerCase().trim();
        int min = 0;
        int maxEasy = 10;
        int maxMedium = 50;
        int maxHard = 100;
        while (!check) {
            if (diff.equalsIgnoreCase("easy")){
                randNumber = rand.nextInt(maxEasy-min+1)+min;
                check = true;
            }
            else if (diff.equalsIgnoreCase("medium")){
                randNumber = rand.nextInt(maxMedium-min+1)+min;
                check = true;
            }
            else if (diff.equalsIgnoreCase("hard")) {
                randNumber = rand.nextInt(maxHard-min+1)+min;
                check = true;
            }
            else {
                System.out.print("Invalid choice please try again. Easy, Medium, Hard: ");
                diff = input.nextLine().toLowerCase();
            }
        }
        return randNumber;
    }
    //Boolean for at stoppe spillet.
    public static boolean playAgain(Scanner input) {
        boolean playing = true;
        System.out.println("Do you wish to play again? yes/no");
        String playingAgain = input.next().toLowerCase().trim();
        switch (playingAgain) {
            case "yes":
                break;
            case "y":
                break;
            case "no":
                playing = false;
                System.out.println("Thanks for playing" +
                        "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⣀⣀⣀⣀⣀⣀⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                        "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣤⠶⠾⠛⠋⠉⠉⠉⠀⠀⠁⠀⠀⠈⠉⠉⠛⠓⠲⢤⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                        "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣴⠞⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠙⠶⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                        "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⠟⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⠳⣤⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                        "⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⠟⠁⠀⠀⠀⠀⠀⠀⠀⢀⣀⡀⠀⠀⠀⠀⠀⢀⣀⣀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⢦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                        "⠀⠀⠀⠀⠀⠀⠀⠀⣰⠟⠀⠀⠀⠀⠀⣀⣠⣴⣶⣿⣿⣿⣿⠂⠀⠀⠀⠀⠿⣿⣿⣿⣿⣿⣷⣶⣦⣤⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠻⣦⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                        "⠀⠀⠀⠀⠀⠀⠀⣼⠃⠀⠀⠀⠀⢠⣾⣿⣿⣿⣿⣿⡟⠋⠁⠀⠀⠀⠀⠀⠀⠀⠉⠙⢻⣿⣾⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣷⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                        "⠀⠀⠀⠀⠀⠀⢰⡟⠀⠀⠀⠀⠀⠀⠈⠿⠿⠛⠉⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠉⠛⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⢷⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                        "⠀⠀⠀⠀⠀⢠⡿⠀⠀⠀⠀⠀⠀⠀⠀⡀⠤⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⢷⡀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                        "⠀⠀⠀⠀⠀⣼⠇⠀⠀⠀⠀⠀⢠⣶⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠚⣧⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                        "⠀⠀⠀⠀⢀⣿⠀⠀⠀⠀⠀⢠⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⠄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⡇⠀⠀⠀⠀⠀⠀⠀\n" +
                        "⠀⠀⠀⠀⢸⣿⠀⠀⠀⠀⠀⣿⣟⠀⠀⣀⣤⠴⠶⠶⠶⢤⣀⡀⠀⠀⠠⡏⣀⣤⠶⠖⠒⠒⠶⠦⣄⣀⠀⠀⠀⠀⠀⢄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣧⠀⠀⠀⠀⠀⠀⠀\n" +
                        "⠀⠀⠀⠀⠸⣿⠀⠀⠀⠀⠐⣿⣿⡶⢟⣩⣤⣄⠀⠀⠀⠀⠀⠉⠓⢤⣸⣟⣭⣄⣤⣀⠀⠀⠀⠀⠀⠈⠉⠛⠲⠶⢽⣿⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⠀⠀⠀⠀⠀⠀⠀\n" +
                        "⠀⠀⠀⠀⠀⣿⡇⠀⠀⠀⠀⢹⡝⣷⢲⣿⣿⣿⣷⣤⡀⠀⠀⠀⠀⢈⣿⣾⣼⣿⣿⣿⣷⣦⡄⠀⠀⠀⠀⠀⠀⢨⣾⠟⣠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠐⣿⠀⠀⠀⠀⠀⠀⠀\n" +
                        "⠀⠀⠀⠀⠀⢹⡇⠀⠀⠀⠀⠀⢿⡜⢿⡻⣿⣿⣿⣿⡧⠀⠀⠀⢀⣿⠛⢳⡽⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⢀⣰⣾⠏⡼⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⠀⠀⠀⠀⠀⠀⠀\n" +
                        "⠀⠀⠀⠀⠀⠘⣿⡄⠀⠀⠀⠀⠀⠻⣦⠛⢯⣿⣛⣋⣡⣄⣤⡶⢛⡥⠀⠰⣝⡻⢿⣟⣏⣉⢠⣄⣤⣔⣦⣿⠟⢁⡞⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣸⣿⠀⠀⠀⠀⠀⠀⠀\n" +
                        "⠀⠀⠀⠀⠀⠀⠹⡇⠀⠀⠀⠀⠀⠀⠈⠷⣦⣍⣙⠛⠛⢛⠉⠔⠋⠀⠀⠀⠀⠙⠲⢬⣉⢛⠛⠛⠛⠋⠉⢠⠞⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠐⣼⡇⠀⠀⠀⠀⠀⠀⠀\n" +
                        "⠀⠀⠀⠀⠀⠀⠀⢻⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠁⠀⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠁⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣽⣿⠁⠀⠀⠀⠀⠀⠀⠀\n" +
                        "⠀⠀⠀⠀⢸⡏⠳⢯⣿⡀⠀⠀⠀⠀⠀⠀⠀⠀⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⣃⣄⠴⠋⣷⠀⠀⠀⠀\n" +
                        "⠀⠀⠀⣴⡟⠀⠀⢴⣿⢿⡤⠀⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣸⣿⠋⢿⣵⠆⠀⠘⢧⡀⠀⠀\n" +
                        "⠀⠀⣼⠏⠀⠀⠀⠀⣿⡀⠻⢦⡉⠛⠲⠶⠶⣶⣶⣦⣤⣤⣤⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣠⣤⠶⠀⠀⢀⣾⡿⠃⠀⣾⠇⠀⠀⠀⠀⣷⠀⠀\n" +
                        "⠀⣰⡿⠀⠀⠀⠀⠀⢸⣷⠀⠀⠉⠻⣷⣶⣦⣤⣄⠀⠀⠀⠈⠉⠉⠉⠉⠉⠉⠉⠉⠉⠉⠉⠉⠁⠁⠉⠈⠀⠀⣀⣀⣠⣤⣤⣤⣤⣾⡿⠋⠀⠀⣸⠇⠀⠀⠀⠀⠀⢹⣧⠀\n" +
                        "⢠⣿⠃⠀⠀⣀⡀⠀⠀⢿⡀⠀⠀⠀⠀⠻⣿⡿⢿⣿⣧⣤⣀⣀⣀⡀⠀⠀⠀⠀⠀⡀⢀⠀⣀⣀⣠⣤⣤⣿⣿⡿⢿⠿⡻⣟⣿⣿⠟⠀⠀⠀⠀⣿⠀⠀⠀⢀⡀⠀⠀⣿⡄\n" +
                        "⣾⡏⠀⢠⣿⠏⢳⠀⢀⣿⠁⠀⠀⠀⠀⠀⠀⠙⠻⢶⣽⡹⣟⢿⣿⣿⣿⣷⣿⣿⣿⣿⣿⣿⡿⢿⠟⡻⢍⡃⢆⡌⣢⣵⣷⠟⠋⠀⠀⠀⠀⠀⠀⣿⠀⠀⠰⠉⢿⡀⠀⠸⡄\n" +
                        "⠿⠀⠀⣾⠁⠀⢸⠀⠀⣹⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠉⠛⠳⠾⣶⣧⣟⣼⣣⣝⣦⣳⣜⣬⣣⣞⣱⣦⣿⠾⠛⠛⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⠀⠀⡄⠀⠈⢻⡄⠀⠁\n" +
                        "⠃⠀⢰⡇⠀⠀⠘⢧⣠⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠉⠉⠉⠉⠉⠉⠉⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢿⣅⣠⠇⠀⠀⠘⡇⠀⠀\n" +
                        "⡀⠀⣸⡏⠀⠀⠀⠈⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠀⠀⠀⠀⠀⡇⠀⠀\n" +
                        "⠈⠒⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠒⠀");
                break;
            case "n":
                playing = false;
                System.out.println("Thanks for playing");
                break;
            default:
                playing = false;
                System.out.println("Invalid choice, terminating program.");
        }
        return playing;
    }
}
//Why are you down here?
//⠀⠀⠀⠀⠀⠀⠀          ⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
//        ⠀⠀⠀⠀⠀⡴⠋⠉⡊⢁⠀⠀⢬⠀⠉⠋⠈⠥⠤⢍⡛⠒⠶⣄⡀⠀⠀⠀
//        ⠀⠀⠀⠀⣾⠥⠀⠀⠊⢭⣾⣿⣷⡤⠀⣠⡀⡅⢠⣶⣮⣄⠉⠢⠙⡆⠀⠀
//        ⠀⠀⣠⡾⣁⡨⠴⠢⡤⣿⣿⣿⣿⣿⠸⡷⠙⣟⠻⣯⣿⣟⣃⣠⡁⢷⣄⠀
//        ⠀⡼⡙⣜⡕⠻⣷⣦⡀⢙⠝⠛⡫⢵⠒⣀⡀⠳⡲⢄⣀⢰⣫⣶⡇⡂⠙⡇
//        ⢸⡅⡇⠈⠀⠀⠹⣿⣿⣷⣷⣾⣄⣀⣬⣩⣷⠶⠧⣶⣾⣿⣿⣿⡷⠁⣇⡇
//        ⠀⠳⣅⢀⢢⠡⠀⡜⢿⣿⣿⡏⠑⡴⠙⣤⠊⠑⡴⠁⢻⣿⣿⣿⠇⢀⡞⠀
//        ⠀⠀⠘⢯⠀⡆⠀⠐⡨⡻⣿⣧⣤⣇⣀⣧⣀⣀⣷⣠⣼⣿⣿⣿⠀⢿⠀⠀
//        ⠀⠀⠀⠈⢧⡐⡄⠀⠐⢌⠪⡻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡄⢸⠀⠀
//        ⠀⠀⠀⠀⠀⠙⢾⣆⠠⠀⡁⠘⢌⠻⣿⣿⠻⠹⠁⢃⢹⣿⣿⣿⡇⡘⡇⠀
//        ⠀⠀⠀⠀⠀⠀⠀⠈⠛⠷⢴⣄⠀⢭⡊⠛⠿⠿⠵⠯⡭⠽⣛⠟⢡⠃⡇⠀
//        ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠙⠲⠬⣥⣀⡀⠀⢀⠀⠀⣠⡲⢄⡼⠃⠀
//        ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠉⠙⠓⠒⠒⠒⠋⠉⠀⠀⠀
// Your money or your life fam!!
//
//        ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣤⠶⠾⠛⠋⠉⠉⠉⠀⠀⠁⠀⠀⠈⠉⠉⠛⠓⠲⢤⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
//        ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣴⠞⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠙⠶⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
//        ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⠟⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⠳⣤⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
//        ⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⠟⠁⠀⠀⠀⠀⠀⠀⠀⢀⣀⡀⠀⠀⠀⠀⠀⢀⣀⣀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⢦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
//        ⠀⠀⠀⠀⠀⠀⠀⠀⣰⠟⠀⠀⠀⠀⠀⣀⣠⣴⣶⣿⣿⣿⣿⠂⠀⠀⠀⠀⠿⣿⣿⣿⣿⣿⣷⣶⣦⣤⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠻⣦⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
//        ⠀⠀⠀⠀⠀⠀⠀⣼⠃⠀⠀⠀⠀⢠⣾⣿⣿⣿⣿⣿⡟⠋⠁⠀⠀⠀⠀⠀⠀⠀⠉⠙⢻⣿⣾⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣷⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
//        ⠀⠀⠀⠀⠀⠀⢰⡟⠀⠀⠀⠀⠀⠀⠈⠿⠿⠛⠉⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠉⠛⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⢷⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀
//        ⠀⠀⠀⠀⠀⢠⡿⠀⠀⠀⠀⠀⠀⠀⠀⡀⠤⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⢷⡀⠀⠀⠀⠀⠀⠀⠀⠀
//        ⠀⠀⠀⠀⠀⣼⠇⠀⠀⠀⠀⠀⢠⣶⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠚⣧⠀⠀⠀⠀⠀⠀⠀⠀
//        ⠀⠀⠀⠀⢀⣿⠀⠀⠀⠀⠀⢠⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⠄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⡇⠀⠀⠀⠀⠀⠀⠀
//        ⠀⠀⠀⠀⢸⣿⠀⠀⠀⠀⠀⣿⣟⠀⠀⣀⣤⠴⠶⠶⠶⢤⣀⡀⠀⠀⠠⡏⣀⣤⠶⠖⠒⠒⠶⠦⣄⣀⠀⠀⠀⠀⠀⢄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣧⠀⠀⠀⠀⠀⠀⠀
//        ⠀⠀⠀⠀⠸⣿⠀⠀⠀⠀⠐⣿⣿⡶⢟⣩⣤⣄⠀⠀⠀⠀⠀⠉⠓⢤⣸⣟⣭⣄⣤⣀⠀⠀⠀⠀⠀⠈⠉⠛⠲⠶⢽⣿⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⠀⠀⠀⠀⠀⠀⠀
//        ⠀⠀⠀⠀⠀⣿⡇⠀⠀⠀⠀⢹⡝⣷⢲⣿⣿⣿⣷⣤⡀⠀⠀⠀⠀⢈⣿⣾⣼⣿⣿⣿⣷⣦⡄⠀⠀⠀⠀⠀⠀⢨⣾⠟⣠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠐⣿⠀⠀⠀⠀⠀⠀⠀
//        ⠀⠀⠀⠀⠀⢹⡇⠀⠀⠀⠀⠀⢿⡜⢿⡻⣿⣿⣿⣿⡧⠀⠀⠀⢀⣿⠛⢳⡽⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⢀⣰⣾⠏⡼⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⠀⠀⠀⠀⠀⠀⠀
//        ⠀⠀⠀⠀⠀⠘⣿⡄⠀⠀⠀⠀⠀⠻⣦⠛⢯⣿⣛⣋⣡⣄⣤⡶⢛⡥⠀⠰⣝⡻⢿⣟⣏⣉⢠⣄⣤⣔⣦⣿⠟⢁⡞⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣸⣿⠀⠀⠀⠀⠀⠀⠀
//        ⠀⠀⠀⠀⠀⠀⠹⡇⠀⠀⠀⠀⠀⠀⠈⠷⣦⣍⣙⠛⠛⢛⠉⠔⠋⠀⠀⠀⠀⠙⠲⢬⣉⢛⠛⠛⠛⠋⠉⢠⠞⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠐⣼⡇⠀⠀⠀⠀⠀⠀⠀
//        ⠀⠀⠀⠀⠀⠀⠀⢻⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠁⠀⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠁⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣽⣿⠁⠀⠀⠀⠀⠀⠀⠀
//        ⠀⠀⠀⠀⢸⡏⠳⢯⣿⡀⠀⠀⠀⠀⠀⠀⠀⠀⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⣃⣄⠴⠋⣷⠀⠀⠀⠀
//        ⠀⠀⠀⣴⡟⠀⠀⢴⣿⢿⡤⠀⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣸⣿⠋⢿⣵⠆⠀⠘⢧⡀⠀⠀
//        ⠀⠀⣼⠏⠀⠀⠀⠀⣿⡀⠻⢦⡉⠛⠲⠶⠶⣶⣶⣦⣤⣤⣤⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣀⣠⣤⠶⠀⠀⢀⣾⡿⠃⠀⣾⠇⠀⠀⠀⠀⣷⠀⠀
//        ⠀⣰⡿⠀⠀⠀⠀⠀⢸⣷⠀⠀⠉⠻⣷⣶⣦⣤⣄⠀⠀⠀⠈⠉⠉⠉⠉⠉⠉⠉⠉⠉⠉⠉⠉⠁⠁⠉⠈⠀⠀⣀⣀⣠⣤⣤⣤⣤⣾⡿⠋⠀⠀⣸⠇⠀⠀⠀⠀⠀⢹⣧⠀
//        ⢠⣿⠃⠀⠀⣀⡀⠀⠀⢿⡀⠀⠀⠀⠀⠻⣿⡿⢿⣿⣧⣤⣀⣀⣀⡀⠀⠀⠀⠀⠀⡀⢀⠀⣀⣀⣠⣤⣤⣿⣿⡿⢿⠿⡻⣟⣿⣿⠟⠀⠀⠀⠀⣿⠀⠀⠀⢀⡀⠀⠀⣿⡄
//        ⣾⡏⠀⢠⣿⠏⢳⠀⢀⣿⠁⠀⠀⠀⠀⠀⠀⠙⠻⢶⣽⡹⣟⢿⣿⣿⣿⣷⣿⣿⣿⣿⣿⣿⡿⢿⠟⡻⢍⡃⢆⡌⣢⣵⣷⠟⠋⠀⠀⠀⠀⠀⠀⣿⠀⠀⠰⠉⢿⡀⠀⠸⡄
//        ⠿⠀⠀⣾⠁⠀⢸⠀⠀⣹⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠉⠛⠳⠾⣶⣧⣟⣼⣣⣝⣦⣳⣜⣬⣣⣞⣱⣦⣿⠾⠛⠛⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⠀⠀⡄⠀⠈⢻⡄⠀⠁
//        ⠃⠀⢰⡇⠀⠀⠘⢧⣠⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠉⠉⠉⠉⠉⠉⠉⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢿⣅⣠⠇⠀⠀⠘⡇⠀⠀
//       ⡀⠀⣸⡏⠀⠀⠀⠈⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠀⠀⠀⠀⠀⡇⠀⠀
//        ⠈⠒⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠒⠀
// It's so joever :(
// Hvad kigger han på? (Din mor.)
// Hej Mikkel :)


