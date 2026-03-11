package OOPs.class_examples;

class BankAccount {
    // Add private fields: accountNumber (String), ownerName (String), balance (double)

    private String accountNumber;
    private String ownerName;
    private double balance;
    private final double DEFAULT_PRICE = 0.0;

    public BankAccount(String accountNumber, String ownerName) {
        // Initialize fields. Balance should start at 0.
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = DEFAULT_PRICE;
    }

    public void deposit(double amount) {
        // Add amount to balance (only if amount is positive)
        if(amount>0){
            balance +=amount;
        }
    }

    public boolean withdraw(double amount) {
        // Remove amount from balance if sufficient funds exist
        // Return true if successful, false otherwise

        if(amount<=balance){
            balance -=amount;
            return true;
        }

        return false;
    }

    public double getBalance() {
        // Return the current balance
        return balance;
    }
}

// Test your implementation
public class BankMain {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("123456", "John Doe");
        account.deposit(1000);
        System.out.println(account.getBalance());  // Should print 1000.0

        boolean success = account.withdraw(500);
        System.out.println(success);               // Should print true
        System.out.println(account.getBalance());  // Should print 500.0

        success = account.withdraw(1000);
        System.out.println(success);               // Should print false
    }
}
