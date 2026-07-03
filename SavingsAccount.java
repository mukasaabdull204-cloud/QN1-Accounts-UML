public class SavingsAccount extends Account {
    private double rate;

    public SavingsAccount(String accountNumber, double balance, double rate) {
        super(accountNumber, balance);
        this.rate = rate;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (balance - amount < 0) {
            System.out.println("Withdrawal refused. Insufficient funds in savings account " + accountNumber);
        } else {
            balance -= amount;
            System.out.println("Withdrew UGX " + amount + " from savings " + accountNumber + ". Balance: UGX " + balance);
        }
    }

    public void addInterest() {
        double interest = balance * (rate / 100.0);
        balance += interest;
        System.out.println("Interest added: UGX " + interest + ". New savings balance: UGX " + balance);
    }
}