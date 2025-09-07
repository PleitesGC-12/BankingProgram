public class BankAccount {
    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    /* public void setBalance(double balance){
        this.balance = balance;
    } */

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("The amount must be greater than 0 🛑❌");
        } else {
            balance += amount;
            System.out.println("The deposit was made successfully ✅");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("The amount to be withdrawn must be > 0 🚫");
        } else if (amount > balance) {
            System.out.println("Insufficient funds 📉💳");
        } else {
            balance -= amount;
            System.out.println("The withdrawal was made successffuly ✅");
        }
    }

    public void showBalance() {
        System.out.printf("Your current balance is : $%.2f \n" , balance);
    }
}
