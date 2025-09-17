import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean playing = true;
        welcome();
        playGame(playing);
    }
    //Selve spillet der bliver spillet fra main.
    public static void playGame(boolean playing) {
        Scanner input = new Scanner(System.in);
        int totalGuesses = 0;
        while (playing) {
            int numberToguess = difficultyChoice();
            boolean game = true;
            while (game) {
                System.out.println("guess a number");
                int guess = input.nextInt();
                totalGuesses++;
                if (checkAnswear(guess, numberToguess).equals("Correct!")) {
                    System.out.println("Congratulations! You guessed it!");
                    System.out.println("It took you " + totalGuesses + " guesses.");
                    playing = playAgain();
                    game = false;
                    totalGuesses = 0;
                } else {
                    System.out.println(checkAnswear(guess, numberToguess));
                }
            }
        }
    }
    //Metode for at informere brugeren om deres svar er korret eller forkert.
    //Informere også om, at deres forkerte svar er for højt eller lavt.
    public static String checkAnswear(int guess, int numberToguess) {
        if (numberToguess == guess) {
            return "Correct!";
        } else if (numberToguess < guess) {
            return "Wrong! And your guess is higher than the number";
        } else {
            return "Wrong! And your guess is lower than the number";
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
    public static int difficultyChoice() {
        Scanner input = new Scanner(System.in);
        boolean check = false;
        Random rand = new Random();
        int randNumber = 0;
        System.out.print("Enter your difficulty choice: Easy, Medium, Hard: ");
        String diff = input.nextLine().toLowerCase();
        while (!check) {
            if (diff.equalsIgnoreCase("easy")){
                randNumber = rand.nextInt(10);
                check = true;
            }
            else if (diff.equalsIgnoreCase("medium")){
                randNumber = rand.nextInt(50);
                check = true;
            }
            else if (diff.equalsIgnoreCase("hard")) {
                randNumber = rand.nextInt(100);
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
    public static boolean playAgain() {
        Scanner input = new Scanner(System.in);
        boolean playing = true;
        System.out.println("Do you wish to play again?");
        String playingAgain = input.nextLine().toLowerCase();
        switch (playingAgain) {
            case "yes":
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


