import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {

        // JAVA QUIZ ARRAY

        // QUESTIOONS array[]
        String[] questions = {"What is the main function of a router?", "Which part iof the computer is considered the brain?", "What year was Facebook launched?", "who is known as the father of computers?", "What waa the first programing language?" };
        String [][] options = { {"1. Storing files", "2. Encrypting data", "3. Directing internet traffic", "4. Managing internet passwords"},
                                {"1. CPU", "2. Hard Drive", "3. RAM", "4. GPU"},
                                {"1. 2000", "2. 2004", "3. 2006", "4. 2008"},
                                {"1. Steve Jobs", "2. Bill Gates", "3. Alan Turing", "4. Charles Babba"},
                                {"1. COBOL", "2. C", "3. Fortran", "4. Assembly"}};


        // DECLARE VARIABLES
        int [] answers = {3, 1, 2, 4, 3};
        int score = 0;
        int guess;


        // WELCOME MESSAGE
        System.out.println("***********************");
        System.out.println("Welcome Java Quiz Game!");
        System.out.println("***********************");

        // QUESTION (LOOP)
        int op=0;
        for(String question : questions ) {
            System.out.println(question);

            // OPTIONS
            for(String option : options[op] ) {
                System.out.println(option);
                }
            // GET GUESS FROM USER
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();
            // CHECK GUESS
            if(guess == answers[op]) {
                System.out.println("***********************");
                System.out.println("CORRECT!");
                System.out.println("***********************");
                score++;
            }else{
                System.out.println("***********************");
                System.out.println("WRONG!");
                System.out.println("***********************");
            }

            op++;





        }

        System.out.println("\nYour score is: " + score +" out of " +questions.length);





        scanner.close();

    }
        // DISPLAY FINAL SCORE



    }