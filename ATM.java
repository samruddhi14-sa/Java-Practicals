
import java.util.Scanner;

// Custom Exception
class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String message) {
        super(message);
    }
}

class Account {

    private double balance;

    static int users = 0;

    // Static block
    static {
        System.out.println("Welcome to ATM Machine");
    }

    // Constructor
    Account(double balance) {
        this.balance = balance;
    }

    // Static method
    static void countUsers() {
        System.out.println("Total transactions: " + users);
    }

    // Deposit method
    void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid deposit amount!");
        }

        balance += amount;
        users++;

        System.out.println("Amount deposited successfully.");
    }

    // Withdrawal method
    void withdraw(double amount)
            throws InsufficientBalanceException {

        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount!");
        }

        if (amount > balance) {
            throw new InsufficientBalanceException(
                "Insufficient balance!"
            );
        }

        balance -= amount;
        users++;

        System.out.println("Withdrawal successful.");
    }

    // Balance inquiry
    void displayBalance() {
        users++;
        System.out.println("Current Balance: " + balance);
    }
}

class ATM {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account acc = new Account(5000);

        int choice;
        double amount;

        do {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Balance Inquiry");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter amount: ");
                        amount = sc.nextDouble();
                        acc.deposit(amount);
                        break;

                    case 2:
                        System.out.print("Enter amount: ");
                        amount = sc.nextDouble();
                        acc.withdraw(amount);
                        break;

                    case 3:
                        acc.displayBalance();
                        break;

                    case 4:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (InsufficientBalanceException e) {
                System.out.println(e.getMessage());

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

        } while (choice != 4);

        Account.countUsers();

        sc.close();
    }
}

