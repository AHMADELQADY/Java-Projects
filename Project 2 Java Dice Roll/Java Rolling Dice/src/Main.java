import java.util.Random;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static Random rand = new Random();

    public static void main(String[] args) {

        // JAVA DICE ROLLING PROGRAM

        // DECLARE VARIABLES
        int numOfDice;
        int total = 0;
        System.out.println("*******************");
        System.out.println("Welcome to the Dice");
        System.out.println("*******************");

        // GET # OF DICE FROM THE USER
        System.out.print("Please enter the number of dice ");
        numOfDice = scanner.nextInt();
        // CHECK IF # OF DICE > 0
        if (numOfDice > 0) {
            System.out.printf("You will roll %d dice \n", numOfDice);
            // ROLL ALL THE DICE
            for (int i = 1; i <= numOfDice; i++) {
                int roll = rand.nextInt(1,7) ;
                printDie(roll);
                System.out.printf("You rolled : %d\n", roll);
                // GET THE TOTAL
                total += roll;
            }

            System.out.printf("Total : %d\n", total);

        }else System.out.println("Number of dice must be greater than 0");

    }

    // SHOW THE DICE
    static void printDie(int roll) {

        String dice1 = """
                 -------
                |       |
                |   ●   |
                |       |
                 -------
                """;
        String dice2 = """
                 -------
                | ●     |
                |       |
                |     ● |
                 -------
                """;
        String dice3 = """
                 -------
                | ●     |
                |   ●   |
                |     ● |
                 -------
                """;

        String dice4 = """
                 -------
                | ●   ● |
                |       |
                | ●   ● |
                 -------
                """;
        String dice5 = """
                 -------
                | ●   ● |
                |   ●   |
                | ●   ● |
                 -------
                """;

        String dice6 = """
                 -------
                | ●   ● |
                | ●   ● |
                | ●   ● |
                 -------
                """;

        switch (roll) {
            case 1 -> System.out.print(dice1);
            case 2 -> System.out.print(dice2);
            case 3 -> System.out.print(dice3);
            case 4 -> System.out.print(dice4);
            case 5 -> System.out.print(dice5);
            case 6 -> System.out.print(dice6);
            default -> System.out.println("Invalid roll");
        }




    }
}