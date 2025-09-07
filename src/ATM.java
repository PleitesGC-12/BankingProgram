import java.util.Scanner;
public class ATM {

    public static void main(String[] args) {
        int option;
        Scanner input = new Scanner(System.in);
        BankAccount acc1 = new BankAccount(110.25);

        System.out.println("#============== Welcome to the ATM ===============#");
        System.out.print("Please enter the option you want to perform: ");
        option = input.nextInt();
        System.out.println("1. Show your balance");
        System.out.println("2. Deposit money");
        System.out.println("3. Withdraw money");
        System.out.println("4. Deposit");



    }
}
