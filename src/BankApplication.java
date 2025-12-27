import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankApplication {
    private static List<Customer> customers = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static int customerIdCounter = 1;

    public static void main(String[] args) {
        int option = 0;

        do {
            System.out.println("\nWelcome to Smart Banking System");
            System.out.println("(1) Create New Customer");
            System.out.println("(2) Open Bank Account");
            System.out.println("(3) Deposit Money");
            System.out.println("(4) Withdraw Money");
            System.out.println("(5) Display Account Details");
            System.out.println("(6) Apply Monthly Processing");
            System.out.println("(7) Display All Customers");
            System.out.println("(8) Exit");
            System.out.print("Choose an option: ");

            try {
                String input = scanner.nextLine();
                option = Integer.parseInt(input);

                switch (option) {
                    case 1: createNewCustomer(); break;
                    case 2: openBankAccount(); break;
                    case 3: performTransaction("deposit"); break;
                    case 4: performTransaction("withdraw"); break;
                    case 5: displayAccountDetails(); break;
                    case 6: applyMonthlyProcessing(); break;
                    case 7: displayAllCustomers(); break;
                    case 8: System.out.println("Exiting system..."); break;
                    default: System.out.println("Invalid option. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input. Please enter a number.");
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }

        } while (option != 8);
    }

    private static void createNewCustomer() {
        System.out.print("Enter Customer Name: ");
        String name = scanner.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("Error: Customer name must not be empty.");
            return;
        }

        Customer newCustomer = new Customer(customerIdCounter++, name);
        customers.add(newCustomer);
        System.out.println("Customer created successfully with ID: " + newCustomer.getCustomerId());
    }

    private static void openBankAccount() {
        Customer cust = findCustomerById();
        if (cust == null) return;

        System.out.println("Select Account Type: (1) Savings (2) Checking");
        try {
            int type = Integer.parseInt(scanner.nextLine());
            BankAccount newAccount = null;

            if (type == 1) {
                System.out.print("Enter Interest Rate (e.g., 3.5): ");
                double rate = Double.parseDouble(scanner.nextLine());
                newAccount = new SavingsAccount(rate);
            } else if (type == 2) {
                System.out.print("Enter Monthly Fee (e.g., 10.0): ");
                double fee = Double.parseDouble(scanner.nextLine());
                newAccount = new CheckingAccount(fee);
            } else {
                System.out.println("Invalid account type.");
                return;
            }

            cust.addAccount(newAccount);

        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid numeric input.");
        }
    }

    private static void performTransaction(String type) {
        Customer cust = findCustomerById();
        if (cust == null) return;

        System.out.print("Enter Account Number: ");
        try {
            int accNum = Integer.parseInt(scanner.nextLine());
            BankAccount account = cust.getAccount(accNum);

            if (account == null) {
                System.out.println("Error: Account not found.");
                return;
            }

            System.out.print("Enter Amount: ");
            double amount = Double.parseDouble(scanner.nextLine());

            if (type.equals("deposit")) {
                account.deposit(amount);
            } else {
                account.withdraw(amount);
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid input.");
        }
    }

    private static void displayAccountDetails() {
        Customer cust = findCustomerById();
        if (cust == null) return;

        System.out.print("Enter Account Number: ");
        try {
            int accNum = Integer.parseInt(scanner.nextLine());
            BankAccount account = cust.getAccount(accNum);

            if (account != null) {
                account.displayAccountInfo();
            } else {
                System.out.println("Error: Account not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid input.");
        }
    }

    private static void applyMonthlyProcessing() {
        System.out.println("Running Monthly Processing...");
        // Loop through all customers
        for (Customer cust : customers) {
            // Loop through all accounts
            for (BankAccount acc : cust.getAccounts()) {
                // Call applyMonthlyUpdate() polymorphically (No instanceof used)
                acc.applyMonthlyUpdate();
            }
        }
        System.out.println("Monthly Processing Completed.");
    }

    private static void displayAllCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }
        for (Customer cust : customers) {
            cust.displayCustomerDetails();
        }
    }

    // Helper method to find customer
    private static Customer findCustomerById() {
        System.out.print("Enter Customer ID: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            for (Customer c : customers) {
                if (c.getCustomerId() == id) {
                    return c;
                }
            }
            System.out.println("Error: Customer not found.");
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid ID format.");
        }
        return null;
    }
}