public class BankAccount {
    private double balance;

    
    // Method to deposit money
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("The amount must be greater than 0 🛑❌");
            System.out.println();
        } else {
            balance += amount;
            //System.out.println("#------------------------------------------#");
            System.out.println("The deposit was made successfully ✅");
            System.out.println("#------------------------------------------#");

            System.out.println();
        }
    }

    // Method to withdraw money
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("The amount to be withdrawn must be > 0 🚫");
            System.out.println();

        } else if (amount > balance) {
            System.out.println("#-----------------------#");
            System.out.println("Insufficient funds 📉💳");
            System.out.println("#-----------------------#");
            System.out.println();

        } else {
            balance -= amount;
            //System.out.println("#------------------------------------------#");
            System.out.println("The withdrawal was made successffuly ✅");
            System.out.println("#------------------------------------------#");
            System.out.println();
        }
    }

    public void showBalance() {
        System.out.println("#------------------------------------------#");
        System.out.printf("Your current balance is : 💰 $%.2f \n" , balance);
        System.out.println("#------------------------------------------#");
        System.out.println();

    }
}
