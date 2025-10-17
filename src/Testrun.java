public class Testrun {
    public static void main(String[] args) {
        System.out.println("=== Testing BankAccount Class ===\n");
        
        // Test 1: Create savings account
        System.out.println("--- Test 1: Creating Savings Account ---");
        BankAccount savings = new BankAccount(AccountType.SAVINGS, "SAV001");
        System.out.println(savings);
        System.out.println();
        
        // Test 2: Create current account
        System.out.println("--- Test 2: Creating Current Account ---");
        BankAccount current = new BankAccount(AccountType.CURRENT, "CUR001");
        System.out.println(current);
        System.out.println();
        
        // Test 3: Deposit money
        System.out.println("--- Test 3: Deposit Money ---");
        savings.deposit(1000.0);
        System.out.println("Deposited 1000.0 to savings");
        System.out.println("New balance: " + savings.getBalance());
        current.deposit(2000.0);
        System.out.println("Deposited 2000.0 to current");
        System.out.println("New balance: " + current.getBalance());
        System.out.println();
        
        // Test 4: Successful withdrawal
        System.out.println("--- Test 4: Successful Withdrawal ---");
        boolean result = savings.withdraw(200.0);
        System.out.println("Withdrawal result: " + result);
        System.out.println("New balance: " + savings.getBalance());
        System.out.println();
        
        // Test 5: Withdrawal exceeding limit (savings account)
        System.out.println("--- Test 5: Withdrawal Limit Test ---");
        savings.withdraw(100.0);
        System.out.println("Balance after 2nd withdrawal: " + savings.getBalance());
        savings.withdraw(50.0);
        System.out.println();
        
        // Test 6: Insufficient funds withdrawal
        System.out.println("--- Test 6: Insufficient Funds Test ---");
        current.withdraw(1500.0);
        System.out.println();
        
        // Test 7: Monthly maintenance
        System.out.println("--- Test 7: Monthly Maintenance (Savings) ---");
        savings.performMonthlyMaintenance();
        System.out.println();
        
        System.out.println("--- Test 8: Monthly Maintenance (Current) ---");
        current.performMonthlyMaintenance();
        System.out.println();
        
        // Test 9: Transfer between accounts
        System.out.println("--- Test 9: Transfer Test ---");
        BankAccount account1 = new BankAccount(AccountType.CURRENT, "ACC1");
        BankAccount account2 = new BankAccount(AccountType.CURRENT, "ACC2");
        account1.deposit(3000.0);
        account2.deposit(3000.0);
        System.out.println("Account1 balance before: " + account1.getBalance());
        System.out.println("Account2 balance before: " + account2.getBalance());
        account1.transfer(true, 500.0, account2);
        System.out.println("Account1 balance after: " + account1.getBalance());
        System.out.println("Account2 balance after: " + account2.getBalance());
        System.out.println();
        
        // Test 10: toString method
        System.out.println("--- Test 10: Account Details ---");
        System.out.println(savings);
    }
}
