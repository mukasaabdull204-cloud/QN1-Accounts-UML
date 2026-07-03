public class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, double balance, double overdraftLimit) {
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (balance - amount < -overdraftLimit) {
            System.out.println("Overdraft limit exceeded. Withdrawal refused for account " + accountNumber);
        } else {
            balance -= amount;
            System.out.println("Withdrew UGX " + amount + " from current " + accountNumber + ". Balance: UGX " + balance);
        }
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }
}