import java.util.ArrayList;
import java.util.List;

public class Customer {
    // Attributes
    private int customerId;
    private String name;
    private List<BankAccount> accounts;

    public Customer(int customerId, String name) {
        this.customerId = customerId;
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public List<BankAccount> getAccounts() {
        return accounts;
    }

    // Add new account
    public void addAccount(BankAccount account) {
        accounts.add(account);
        System.out.println("Account created successfully. Account Number: " + account.getAccountNumber());
    }

    // Retrieve account by account number
    public BankAccount getAccount(int accNum) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == accNum) {
                return acc;
            }
        }
        return null;
    }

    // Display customer details
    public void displayCustomerDetails() {
        System.out.println("\nCustomer ID: " + customerId);
        System.out.println("Name: " + name);
        System.out.println("Accounts Linked: " + accounts.size());
        for (BankAccount acc : accounts) {
            System.out.println(" - Acc #: " + acc.getAccountNumber());
        }
    }
}