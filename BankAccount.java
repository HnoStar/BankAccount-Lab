public class BankAccount {
    // Instance variables (Encapsulation)
    private String accountHolder;
    private double balance;
    private String accountNumber;

    // Access Specifiers Challenge
    // protected: accessible in same package OR subclasses
    protected String accountStatus; // "Active" or "Frozen"

    // Constant values (good practice)
    private static final double WITHDRAW_LIMIT = 1000.0;
    private static final double OVERDRAFT_FEE = 10.0;

    // Constructor
    public BankAccount(String accountHolder, String accountNumber, double initialDeposit) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = initialDeposit;
        this.accountStatus = "Active";
    }

    // Getter for accountHolder
    public String getAccountHolder() {
        return accountHolder;
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }

    // Optional: Getter for status (so Main can read it safely)
    public String getAccountStatus() {
        return accountStatus;
    }

    // Freeze account
    public void freezeAccount() {
        this.accountStatus = "Frozen";
        System.out.println("Account status changed to: Frozen");
    }

    // Deposit
    public void deposit(double amount) {
        if (!accountStatus.equals("Active")) {
            System.out.println("Deposit failed: Account is Frozen.");
            return;
        }

        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw with limit + overdraft fee
    public void withdraw(double amount) {
        if (!accountStatus.equals("Active")) {
            System.out.println("Withdrawal failed: Account is Frozen.");
            return;
        }

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return;
        }

        // withdrawal limit
        if (amount > WITHDRAW_LIMIT) {
            System.out.println("Withdrawal failed: Limit is $" + WITHDRAW_LIMIT + " per transaction.");
            return;
        }

        // Allow overdraft (balance can go below 0)
        balance -= amount;
        System.out.println("Withdrew: $" + amount);

        // If balance goes below 0, charge overdraft fee
        if (balance < 0) {
            balance -= OVERDRAFT_FEE;
            System.out.println("Overdraft! Fee charged: $" + OVERDRAFT_FEE);
        }
    }

    // Print details
    public void printAccountDetails() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Status: " + accountStatus);
        System.out.println("Current Balance: $" + balance);
    }
}