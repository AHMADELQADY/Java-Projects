import java.util.Random;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();
    public static void main(String[] args) {

        // ROCK PAPER SCISSORS GAME
        System.out.println("+++++++++++++++++++++");
        System.out.println("Welcome to ROCK PAPER");
        System.out.println("+++++++++++++++++++++");



        // DECLARE VARIABLES
        String [] choices= {"ROCK","PAPER","SCISSORS"};
        String playerChoice;
        String computerChoice;
        String playAgain = "Y";
        boolean isValid = false;

        do{

            // GET CHOICE FROM THE USER
            System.out.print("Enter your choice ( Rock, Paper, Scissors ): ");
            playerChoice = sc.nextLine().toUpperCase();

            // Verify Valid choice

            /*
             * if( !playerChoice.equals("ROCK") && !playerChoice.equals("PAPER") && !playerChoice.equals("SCISSORS")){
             *                System.out.println("You choose an invalid choice");
             * }else{
             *
             *             System.out.println("You chose " + playerChoice + " to play");
             * }
             *
             *
             * */

            for( String choice : choices ){
                if (choice.equals(playerChoice)){
                    isValid = true;
                }

            }
            if(isValid){
                System.out.println("You chose " + playerChoice + " to play");

                // GET RANDOM CHOICE FROM THE COMPUTER
                computerChoice = choices[rand.nextInt(3)];
                System.out.println("Computer chose " + computerChoice + " to play");

                // CHECK WITH CONDITIONS
                if (playerChoice.equals(computerChoice)){
                    System.out.println("It's a tie!");

                } else if ( (playerChoice.equals("ROCK") && computerChoice.equals("SCISSORS")) || ( playerChoice.equals("PAPER") && computerChoice.equals("ROCK") ) || ( playerChoice.equals("SCISSORS") && computerChoice.equals("PAPER"))) {

                    System.out.println("You win!");


                }else{
                    System.out.println("You lose!");
                }

                // ASK TO PLAY AGAIN
                do{
                    System.out.println("++++++++++++++++++++++");
                    System.out.print("Do you want to play again? (Y/N) ");
                    playAgain = sc.nextLine().toUpperCase();
                    if (playAgain.equals("Y") || playAgain.equals("N")){
                        break;
                    }
                    System.out.println("You entered wrong choice!!");

                }while(!playAgain.equals("Y") || !playAgain.equals("N"));







            }else{
                System.out.println("You choose an invalid choice");

            }


        }while(playAgain.equals("Y"));








        // GOODBYE MESSAGE


        sc.close();

    }
}