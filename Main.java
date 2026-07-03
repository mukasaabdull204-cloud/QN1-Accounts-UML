public class Main {
    public static void main(String[] args) {
        System.out.println("=== Community Bank - Accounts Module ===\n");

        Customer customer = new Customer("Nakato Sarah");

        SavingsAccount savings = new SavingsAccount("SA-001", 500000.0, 5.0);
        CurrentAccount current = new CurrentAccount("CA-001", 200000.0, 100000.0);

        customer.addAccount(savings);
        customer.addAccount(current);

        System.out.println("Customer: " + customer.getName() + "\n");

        System.out.println("-- Deposits --");
        savings.deposit(100000);
        current.deposit(50000);

        System.out.println("\n-- Withdrawals --");
        savings.withdraw(200000);       // OK
        savings.withdraw(500000);       // Refused - would go below zero
        current.withdraw(300000);       // OK - goes into overdraft
        current.withdraw(200000);       // Refused - exceeds overdraft limit

        System.out.println("\n-- Add Interest (5%) --");
        savings.addInterest();

        System.out.println("\n-- Statements --");
        System.out.println(savings.generateStatement());
        System.out.println(current.generateStatement());

        System.out.println("\nTotal worth of " + customer.getName() + ": UGX " + customer.totalWorth());
    }
}