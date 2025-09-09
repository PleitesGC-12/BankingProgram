import java.util.Scanner;
public class ATM {

    public static void main(String[] args) {
        int option;
        double amount;
        Scanner input = new Scanner(System.in);
        BankAccount acc1 = new BankAccount();

        do {
            System.out.println("#=========================================#");
            System.out.println("💲 🏧 💵 📊  WELCOME TO THE ATM  🏧 💵 📊 💲");
            System.out.println("#==========================================#");
            System.out.println("1. 📊 Show your balance");
            System.out.println("2. 📥 Deposit money");
            System.out.println("3. 📤 Withdraw money");
            System.out.println("4. 🚪  Exit");
            System.out.println("#==========================================#");
            System.out.print("Please enter the option you want to perform: ");
            option = input.nextInt();

            switch(option) {
                case 1:
                    acc1.showBalance();
                    break;
                case 2:
                    System.out.println("#------------------------------------------#");
                    System.out.print("💸 Enter the amount you want to deposit: $ ");
                    amount = input.nextDouble();
                    acc1.deposit(amount);
                    break;
                case 3:
                    System.out.println("#------------------------------------------#");
                    System.out.print("💵 Enter the amount to be withdrawn: $ ");
                    amount = input.nextDouble();
                    acc1.withdraw(amount);
                    break;
                case 4:
                    System.out.println();
                    System.out.println("|*****************************|");
                    System.out.println("Thanks for trust us, Goodbye 😄");
                    System.out.println("|*****************************|");
                    System.out.println();
                    break;
                default :
                    System.out.println("Please enter a valid option ❌");
                    System.out.println();
                    break;
            }
        } while (option != 4);



    }
}
