public class BankAccount {
    private static final double CURRENT_ACCT__MIN_BALANCE = 1000.0;
    private static final double SAVINGS_ACCT__MIN_BALANCE = 500.0;
    private static final double SAVINGS_ACCT_INTEREST_RATE = 0.05;
    private static final double CURRENT_ACCT_MAINTENANCE_FEE = 50.0;
    private static final int SAVINGS_WITHDRAWAL_LIMIT = 2;

    private AccountType accountType;
    private String acctID;
    private double balance;
    private int numWithdrawals;
    private boolean inTheRed;
    private double minBalance;
    private double interestRate;
    private double maintenanceFee;
    private int withdrawalLimit;

    public BankAccount(AccountType type, String id){
        this.accountType = type;
        this.acctID = id;
        this.balance = 0.0;
        this.numWithdrawals = 0;

        if (type == AccountType.CURRENT) {
            this.minBalance = CURRENT_ACCT__MIN_BALANCE;
            this.interestRate = 0.0;
            this.maintenanceFee = CURRENT_ACCT_MAINTENANCE_FEE;
            this.withdrawalLimit = 0;}
        else{
            this.minBalance = SAVINGS_ACCT__MIN_BALANCE;
            this.interestRate = SAVINGS_ACCT_INTEREST_RATE;
            this.maintenanceFee = 0.0;
            this.withdrawalLimit = SAVINGS_WITHDRAWAL_LIMIT;
        }
        this.inTheRed = (this.balance < this.minBalance);
    }

    public double getBalance(){return this.balance;}
    public String getAcctID(){return this.acctID;}
    public AccountType getAccountType(){return this.accountType;}
    public double getMinBalance(){return this.minBalance;}
    public boolean withdraw(double amount){

        if (this.withdrawalLimit != 0 && this.numWithdrawals >= this.withdrawalLimit) {
            System.out.println("Sorry, you have reached your withdrawal limit.");
            return false;
        }
        if (this.inTheRed) {
            System.out.println("Sorry, could not perform action : account in the red.");
            return false;
        }

        if ((this.balance - amount) < this.minBalance) {
            System.out.println("Sorry, Insufficient funds.");
            return false;
        }
        this.balance -= amount;
        this.numWithdrawals++;
        return true;
    }
    public void deposit(double amount){
        this.balance += amount;

    }
    public void performMonthlyMaintenance(){
        double earnedInterest = this.interestRate * this.balance / 12.0 ;
        this.inTheRed = (this.balance < this.minBalance);
        this.balance = this.balance + earnedInterest;
        this.balance = this.balance - this.maintenanceFee;
        this.numWithdrawals = 0;

        System.out.println("Earnings in interest: " + earnedInterest);
        System.out.println("Maintenance fee: " + this.maintenanceFee);
        System.out.println("Balance: " + this.balance);

        if (this.inTheRed) {
            System.out.println("Account in the red.");

        }

    }
    public boolean transfer(boolean transferToAnotherAcct, double amount, BankAccount destinationAcct){
        boolean success;
        if (transferToAnotherAcct) {
            success = destinationAcct.withdraw(amount);
            if (success) {
                this.withdraw(amount);
            }
            destinationAcct.deposit(amount);

        }
        else{
            success = destinationAcct.withdraw(amount);
            if (success) {
                destinationAcct.deposit(amount);

            }
            this.deposit(amount);
        }
        return success;
    }
    public String toString(){
        return "Account ID: " + this.acctID + "\n" +
                "Account Type: " + this.accountType + "\n" +
                "Balance: " + this.balance + "\n" +
                "Number of withdrawals: " + this.numWithdrawals + "\n" +
                "Minimum balance: " + this.minBalance + "\n" +
                "In the red: " + this.inTheRed;


    }
}
