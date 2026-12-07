
import java.util.Scanner;

// Share class
class Share {

    int availableShares = 10;

    // Synchronized method
    synchronized void buyShares(String buyer, int quantity) {

        System.out.println(buyer + " wants to buy "
                + quantity + " shares.");

        if (quantity <= availableShares) {

            availableShares = availableShares - quantity;

            System.out.println(buyer
                    + " purchased shares successfully.");

            System.out.println("Remaining Shares: "
                    + availableShares);

        } else {

            System.out.println("Sorry " + buyer
                    + ", shares are not available.");

            System.out.println("Available Shares: "
                    + availableShares);
        }
    }
}

// Buyer thread
class Buyer extends Thread {

    Share share;
    int quantity;

    Buyer(Share share, String name, int quantity) {

        this.share = share;
        this.quantity = quantity;

        setName(name);
    }

    public void run() {

        share.buyShares(getName(), quantity);
    }
}

// Main class
class ShareMarket {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Share share = new Share();

        System.out.println("Available Shares: 10");

        System.out.print("Enter shares for Buyer 1: ");
        int q1 = sc.nextInt();

        System.out.print("Enter shares for Buyer 2: ");
        int q2 = sc.nextInt();

        System.out.print("Enter shares for Buyer 3: ");
        int q3 = sc.nextInt();

        // Creating buyer threads
        Buyer b1 = new Buyer(share, "Buyer 1", q1);
        Buyer b2 = new Buyer(share, "Buyer 2", q2);
        Buyer b3 = new Buyer(share, "Buyer 3", q3);

        // Starting threads
        b1.start();
        b2.start();
        b3.start();

        try {

            b1.join();
            b2.join();
            b3.join();

        } catch (InterruptedException e) {

            System.out.println(e);
        }

        System.out.println("\nFinal Available Shares: "
                + share.availableShares);

        sc.close();
    }
}

