public class Main {
    public static void main(String[] args) {

        // 1) Create an instance
        BankAccount account1 = new BankAccount("Elisha Benson", "12345", 500.0);
        account1.printAccountDetails();
        System.out.println("--------------------------------");

        // 2) Test deposit
        account1.deposit(200.0);
        account1.printAccountDetails();
        System.out.println("--------------------------------");

        // 3) Test withdrawal (normal)
        account1.withdraw(100.0);
        account1.printAccountDetails();
        System.out.println("--------------------------------");

        // 4) Test invalid withdrawal (over limit)
        account1.withdraw(1500.0); // should fail due to limit
        System.out.println("--------------------------------");

        // 5) For loop: multiple deposits and withdrawals
        for (int i = 1; i <= 3; i++) {
            account1.deposit(50 * i);
            account1.withdraw(20 * i);
            account1.printAccountDetails();
            System.out.println("--------------------------------");
        }

        // 6) While loop challenge:
        // deposit $50 until balance reaches $1000
        while (account1.getBalance() < 1000) {
            account1.deposit(50);
        }
        System.out.println("Reached target with while loop. Balance: $" + account1.getBalance());
        System.out.println("--------------------------------");

        // 7) Do-while loop challenge:
        // withdraw $100 until balance goes below $500
        do {
            account1.withdraw(100);
        } while (account1.getBalance() >= 500);

        System.out.println("After do-while withdrawals, Balance: $" + account1.getBalance());
        System.out.println("--------------------------------");

        // 8) Access specifiers challenge: protected variable
        // Since Main and BankAccount are in SAME PACKAGE (default),
        // we can access protected directly:
        System.out.println("Accessing protected accountStatus directly: " + account1.accountStatus);

        // But private variables cannot be accessed (will cause compile error)
        // System.out.println(account1.balance); // ❌ private

        // 9) Freeze the account and try operations
        account1.freezeAccount();
        account1.deposit(50);   // should fail
        account1.withdraw(50);  // should fail

        // Final balance
        System.out.println("Final Balance: $" + account1.getBalance());
    }
}