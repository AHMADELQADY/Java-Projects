import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {

        // JAVA BANKING PROGRAM

        double balance = 0;
        boolean isRunning = true;
        int choice;

        while (isRunning) {

            // DISPLAY MENU
            System.out.println("***************");
            System.out.println("Banking Program");
            System.out.println("***************");
            System.out.println("1. Show Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.println("***************");

            // GET AND PROCESS USER CHOICES
            System.out.print("Enter your choice: (1-4) ");
            choice = scanner.nextInt();

            switch (choice) {
                // showBalance()
                case 1 -> showBalance(balance);
                // deposit()
                case 2 -> balance += deposit();
                // withdraw()
                case 3 -> balance -= withdraw(balance);
                case 4 -> isRunning = false;
                default -> System.out.println("Invalid choice");
            }


        }

        // EXIT MESSAGE
        System.out.println("Thank you for using our program");












        scanner.close();
    }

    static void showBalance(double balance) {
        System.out.printf("Your Balance is: $%.2f\n", balance);
    }
    static double deposit() {
        double amount;
        System.out.print("Enter amount to deposit: ");
        amount = scanner.nextDouble();
        if(amount <= 0) {
            System.out.println("Invalid amount cant be negative");
            return 0;
        }
        else {
            return amount;
        }
    }
    static double withdraw(double balance) {
        double amount;
        System.out.print("Enter amount to withdraw: ");
        amount = scanner.nextDouble();
        if(amount > balance) {
            System.out.println("You dont have enough money!");
            return 0;
        } else if (amount <=0 ) {
            System.out.println("You didnt withdraw any money!");
            return 0;
        }else return amount;

    }


}