import java.util.*;

class Stock {
    String symbol;
    double price;

    Stock(String symbol, double price) {
        this.symbol = symbol;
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
    Map<String, Integer> holdings = new HashMap<>();
    ArrayList<Transaction> history = new ArrayList<>();

    void buyStock(String symbol, int quantity, double price) {
        holdings.put(symbol, holdings.getOrDefault(symbol, 0) + quantity);
        history.add(new Transaction("BUY", symbol, quantity, price));
        System.out.println("Bought " + quantity + " shares of " + symbol);
    }

    void sellStock(String symbol, int quantity, double price) {
        if (!holdings.containsKey(symbol) || holdings.get(symbol) < quantity) {
            System.out.println("Not enough shares to sell!");
            return;
        }

        holdings.put(symbol, holdings.get(symbol) - quantity);
        history.add(new Transaction("SELL", symbol, quantity, price));
        System.out.println("Sold " + quantity + " shares of " + symbol);
    }

    void displayPortfolio(Map<String, Stock> market) {
        System.out.println("\n===== PORTFOLIO =====");

        double totalValue = 0;

        for (String symbol : holdings.keySet()) {
            int qty = holdings.get(symbol);
            double price = market.get(symbol).price;
            double value = qty * price;

            totalValue += value;

            System.out.println(symbol + " | Qty: " + qty + " | Price: " + price + " | Value: " + value);
        }

        System.out.println("Total Portfolio Value: " + totalValue);
    }

    void showHistory() {
        System.out.println("\n===== TRANSACTION HISTORY =====");

        for (Transaction t : history) {
            System.out.println(t.type + " | " + t.symbol + " | Qty: " + t.quantity + " | Price: " + t.price);
        }
    }
}

public class StockTradingPlatform {

    static Map<String, Stock> market = new HashMap<>();

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Portfolio portfolio = new Portfolio();

        market.put("AAPL", new Stock("AAPL", 150));
        market.put("GOOG", new Stock("GOOG", 2800));
        market.put("TSLA", new Stock("TSLA", 700));

        while (true) {
            try {
                System.out.println("\n===== STOCK TRADING PLATFORM =====");
                System.out.println("1. View Market");
                System.out.println("2. Buy Stock");
                System.out.println("3. Sell Stock");
                System.out.println("4. View Portfolio");
                System.out.println("5. Transaction History");
                System.out.println("6. Exit");

                System.out.print("Enter choice: ");
                int choice = scanner.nextInt();

                switch (choice) {

                    case 1:
                        displayMarket();
                        break;

                    case 2:
                        System.out.print("Enter stock symbol: ");
                        String buySymbol = scanner.next().toUpperCase();

                        if (!market.containsKey(buySymbol)) {
                            System.out.println("Stock not found!");
                            break;
                        }

                        System.out.print("Enter quantity: ");
                        int buyQty = scanner.nextInt();

                        portfolio.buyStock(buySymbol, buyQty, market.get(buySymbol).price);
                        break;

                    case 3:
                        System.out.print("Enter stock symbol: ");
                        String sellSymbol = scanner.next().toUpperCase();

                        System.out.print("Enter quantity: ");
                        int sellQty = scanner.nextInt();

                        portfolio.sellStock(sellSymbol, sellQty, market.get(sellSymbol).price);
                        break;

                    case 4:
                        portfolio.displayPortfolio(market);
                        break;

                    case 5:
                        portfolio.showHistory();
                        break;

                    case 6:
                        System.out.println("Exiting...");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (InputMismatchException e) {
                System.out.println("Enter valid input!");
                scanner.nextLine();
            }
        }
    }

    public static void displayMarket() {
        System.out.println("\n===== MARKET DATA =====");

        for (Stock s : market.values()) {
            System.out.println(s.symbol + " | Price: " + s.price);
        }
    }
}