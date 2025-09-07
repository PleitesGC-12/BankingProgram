import java.util.Scanner;
public class Bank {


    public static void main (String [] args) {
        Scanner input = new Scanner(System.in);

        double balance = 0;
        int option;
        double amount;

        do {
            // Showing the menu
            System.out.println("*******************************");
            System.out.println("Welcome to the banking program");
            System.out.println("*******************************");
            System.out.println("1. Show your Balance ");
            System.out.println("2. Deposit ");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");

            System.out.print("Select an option to start (1-4): ");
            option = input.nextInt();

            System.out.println("---------------------------------");
            System.out.println();


            switch (option) {
                case 1:
                    showBalance(balance);
                    System.out.println();
                    break;
                case 2:
                    System.out.println("Enter the amount you want to deposit: ");
                    amount = input.nextDouble();
                    balance = deposit(balance, amount);
                    System.out.println();
                    break;
                case 3:
                    System.out.println("Enter the amount of money to be withdrawn");
                    amount = input.nextDouble();
                    balance = withdraw(balance , amount);
                    System.out.println();
                    break;
                case 4:
                        System.out.println("Thank for using the program 😊 ");
                        System.out.println();
                        break;
                default :
                    System.out.println("Please enter a valid option 🛑");
                    System.out.println();
                    break;
            }
        } while (option != 4);


        input.close();

    }

    public static void showBalance(double balance) {
        System.out.printf("Your current balance is: $ %.2f \n" , balance);
    }

    public static double deposit(double currentBalance , double amount) {
        if(amount < 0) {
            System.out.println("The amount can't be negative");
            System.out.println("Please try again with a valid amount");
            return 0;
        } else {
            System.out.println("Your deposit has been made successfully");
            return currentBalance + amount;
        }

    }

    public static double withdraw(double currentBalance , double amount) {
        if (amount > currentBalance) {
            System.out.println("❌💲 Insufficient funds ❌💲");
            return 0;
        } else if (amount < 0) {
            System.out.println("❌❓ You can't withdraw negative amounts of money ❌❓");
            return 0 ;
        } else {
            System.out.println("You have withdrawn successfully");
            return currentBalance - amount;
        }

    }




}
