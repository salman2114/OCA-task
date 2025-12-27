public class CheckingAccount extends BankAccount {
    // Additional Attribute
    private double monthlyFee;

    public CheckingAccount(double monthlyFee) {
        super();
        this.monthlyFee = monthlyFee;
    }

    @Override
    public void applyMonthlyUpdate() {
        // Monthly fee deducted during processing
        balance -= monthlyFee;
        System.out.println("Monthly fee deducted: $" + monthlyFee + " from Account " + accountNumber);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Withdraw amount must be greater than 0.");
            return;
        }

        // Overdraft allowed up to -500
        if (balance - amount >= -500) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
        } else {
            System.out.println("Error: Transaction declined. Limit is -500.");
        }
    }

    @Override
    public void displayAccountInfo() {
        super.displayAccountInfo();
        System.out.println("Account Type: Checking");
        System.out.println("Monthly Fee: $" + monthlyFee);
    }
}