import java.util.ArrayList;
import java.util.Scanner;

class Stock {
    String symbol;
    String name;
    double price;

    Stock(String symbol, String name, double price) {
        this.symbol = symbol;
        this.name = name;
        this.price = price;
    }
}

class Transaction {
    String type;
    String symbol;
    int quantity;
    double price;

    Transaction(String type, String symbol, int quantity, double price) {
        this.type = type;
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;
    }
}

class Portfolio {
    ArrayList<Transaction> transactions = new ArrayList<>();
    double balance = 10000.0;

    void buyStock(Stock stock, int quantity) {
        double total = stock.price * quantity;

        if (total <= balance) {
            balance -= total;
            transactions.add(new Transaction("BUY", stock.symbol, quantity, stock.price));
            System.out.println("Successfully purchased " + quantity + " shares of " + stock.symbol);
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    void sellStock(Stock stock, int quantity) {
        double total = stock.price * quantity;
        balance += total;
        transactions.add(new Transaction("SELL", stock.symbol, quantity, stock.price));
        System.out.println("Successfully sold " + quantity + " shares of " + stock.symbol);
    }

    void showPortfolio() {
        System.out.println("\n===== Portfolio =====");

        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (Transaction t : transactions) {
                System.out.println(
                        t.type + " | " +
                        t.symbol + " | Qty: " +
                        t.quantity + " | Price: $" +
                        t.price);
            }
        }

        System.out.printf("Available Balance: $%.2f\n", balance);
    }
}

class User {
    String name;
    Portfolio portfolio;

    User(String name) {
        this.name = name;
        portfolio = new Portfolio();
    }
}

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Stock[] market = {
                new Stock("AAPL", "Apple", 190.50),
                new Stock("GOOG", "Google", 145.75),
                new Stock("TSLA", "Tesla", 250.20),
                new Stock("MSFT", "Microsoft", 330.60)
        };

        System.out.print("Enter your name: ");
        String username = sc.nextLine();

        User user = new User(username);

        int choice;

        do {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nMarket Data");
                    for (int i = 0; i < market.length; i++) {
                        System.out.println((i + 1) + ". " +
                                market[i].symbol + " - " +
                                market[i].name +
                                " ($" + market[i].price + ")");
                    }
                    break;

                case 2:
                    System.out.println("\nSelect Stock:");
                    for (int i = 0; i < market.length; i++) {
                        System.out.println((i + 1) + ". " + market[i].symbol);
                    }

                    System.out.print("Choice: ");
                    int buy = sc.nextInt();

                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();

                    user.portfolio.buyStock(market[buy - 1], qty);
                    break;

                case 3:
                    System.out.println("\nSelect Stock:");
                    for (int i = 0; i < market.length; i++) {
                        System.out.println((i + 1) + ". " + market[i].symbol);
                    }

                    System.out.print("Choice: ");
                    int sell = sc.nextInt();

                    System.out.print("Quantity: ");
                    int sqty = sc.nextInt();

                    user.portfolio.sellStock(market[sell - 1], sqty);
                    break;

                case 4:
                    user.portfolio.showPortfolio();
                    break;

                case 5:
                    System.out.println("Thank you for using the Stock Trading Platform.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}