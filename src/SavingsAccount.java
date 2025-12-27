public class SavingsAccount extends BankAccount {
    // Additional Attribute
    private double interestRate;

    public SavingsAccount(double interestRate) {
        super();
        this.interestRate = interestRate;
    }

    @Override
    public void applyMonthlyUpdate() {
        // Interest is added during monthly processing
        if (interestRate > 0) {
            double interest = balance * (interestRate / 100);
            balance += interest;
            System.out.println("Interest applied: $" + interest + " to Account " + accountNumber);
        }
    }

    @Override
    public void displayAccountInfo() {
        super.displayAccountInfo();
        System.out.println("Account Type: Savings");
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}