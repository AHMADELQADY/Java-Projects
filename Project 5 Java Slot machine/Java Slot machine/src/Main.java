import java.util.Random;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static Random rand = new Random();

    public static void main(String[] args) {

        // DECLARE VARIABLE
        int balance = 100;
        int bet;
        int payout;
        String[] row;
        String playAgain;


        // DISPLAY WELCOME MESSAGE
        System.out.println("************************");
        System.out.println("  Welcome to JAVA SLOT  ");
        System.out.println("Symbols: 🍒 🍉 🍋 🔔 ⭐️");
        System.out.println("************************");

        // PLAY IF BALANCE > 0
        while (balance > 0) {
            System.out.println("Current Balance: $" + balance);
            // ENTER BET AMOUNT
            System.out.print("Place your bet amount: ");
            bet = scanner.nextInt();
            scanner.nextLine();
            //    VERIFY IF BET > BALANCE
            if (bet > balance) {
                System.out.println("INSUFFICIENT FUNDS");
                continue;
            }

            //    VERIFY IF BET > 0
            else if (bet <= 0 ) {
                System.out.println("Bet must be greater than 0");
                continue;
            }
            else{
                //    SUBTRACT BET FROM BALANCE
                balance -= bet;
                System.out.println("Your Bet is: " + bet);
                System.out.println("Your current balance is: " + balance);
            }

            System.out.println("************************");
            System.out.println("  SPINNING............  ");
            row = spinRow();

            // PRINT ROW
            printRow(row);

            // GET PAYOUT
            payout = getPayout(row, bet);

            if (payout > 0) {
                System.out.println("You won $ : " + payout);
                balance += payout;
            }
            else {
                System.out.println("Sorry You lost this round");
            }

            // ASK TO PLAY AGAIN
            System.out.print("Do you want to play again ? (Y/N): ");
            playAgain = scanner.nextLine().toUpperCase();
            if (!playAgain.equals("Y")) {
                break;
            }


        }
        // DISPLAY EXIT MESSAGE
        System.out.println("Game Over your finale balance is: " + balance);

        scanner.close();
    }

    // SPIN ROW
    static String[] spinRow() {

        String[] symbols = {"🍒","🍉","🍋","🔔", "⭐️"};
        String[] row = new String[3];
        Random rand = new Random();


        for ( int i = 0; i < 3; i++) {
            row[i] = symbols[rand.nextInt(symbols.length)];
        }
        return row;

    }

    static void printRow(String[] row) {
        System.out.println("************************");
        System.out.println(" " + String.join(" | ", row));
        System.out.println("************************");

    }

    static int getPayout(String[] row, int bet) {

        if(row[0].equals(row[1]) && row[1].equals(row[2]) ) {

            return switch (row[0]){
                case "🍒" -> bet * 3;
                case "🍉" -> bet * 4;
                case "🍋" -> bet * 5;
                case "🔔" -> bet * 10;
                case "️⭐️" -> bet * 20;
                default -> 0;
            };

        }
        else if(row[0].equals(row[1])) {

            return switch (row[0]){
                case "🍒" -> bet * 2;
                case "🍉" -> bet * 3;
                case "🍋" -> bet * 4;
                case "🔔" -> bet * 5;
                case "⭐️" -> bet * 10;
                default -> 0;
            };

        }
        else if(row[1].equals(row[2])) {

            return switch (row[1]){
                case "🍒" -> bet * 2;
                case "🍉" -> bet * 3;
                case "🍋" -> bet * 4;
                case "🔔" -> bet * 5;
                case "⭐️️" -> bet * 10;
                default -> 0;

            };

        }

        return 0;
    }

}