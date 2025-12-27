public abstract class BankAccount {
    // Attributes
    protected int accountNumber;
    protected double balance;

    // Constructor
    public BankAccount() {
        this.accountNumber = AccountNumberGenerator.generateNextId();
        this.balance = 0.0;
    }

    // Abstract Method
    public abstract void applyMonthlyUpdate();

    // Concrete Methods
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Error: Deposit amount must be greater than 0.");
        }
    }

    // Default withdraw logic (No overdraft allowed - for Savings)
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Withdraw amount must be greater than 0.");
            return;
        }

        if (balance - amount >= 0) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
        } else {
            System.out.println("Error: Insufficient funds. Balance cannot go below 0.");
        }
    }

    public void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: $" + balance);
    }

    public int getAccountNumber() {
        return accountNumber;
    }
}