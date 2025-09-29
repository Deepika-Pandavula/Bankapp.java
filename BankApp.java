import java.util.ArrayList;
import java.util.Scanner;

class Account {
    private String accountHolder;
    private double balance;
    private ArrayList<String> history;

    public Account(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.history = new ArrayList<>();
        history.add("Account created with balance: " + initialBalance);
    }

    public String getAccountHolder() { return accountHolder; }
    public double getBalance() { return balance; }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            history.add("Deposited: " + amount + " | Balance: " + balance);
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            history.add("Withdrawn: " + amount + " | Balance: " + balance);
            System.out.println("Withdrawal successful!");
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    public void showHistory() {
        System.out.println("\n=== Transaction History ===");
        for (String entry : history) {
            System.out.println(entry);
        }
    }
}

class SavingsAccount extends Account {
    public SavingsAccount(String holder, double balance) {
        super(holder, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= getBalance() - 500) { 
            super.withdraw(amount);
        } else {
            System.out.println("Minimum balance of 500 must be maintained!");
        }
    }
}

public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account account = new SavingsAccount("Alice", 1000);

        boolean running = true;
        while (running) {
            System.out.println("\n=== Bank Account Menu ===");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter deposit amount: ");
                    double amt = sc.nextDouble();
                    account.deposit(amt);
                }
                case 2 -> {
                    System.out.print("Enter withdrawal amount: ");
                    double amt = sc.nextDouble();
                    account.withdraw(amt);
                }
                case 3 -> System.out.println("Current Balance: " + account.getBalance());
                case 4 -> account.showHistory();
                case 5 -> {
                    running = false;
                    System.out.println("Exiting Bank App. Goodbye!");
                }
                default -> System.out.println("Invalid choice!");
            }
        }
        sc.close();
    }
}
