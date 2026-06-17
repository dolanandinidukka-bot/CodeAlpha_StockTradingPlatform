import java.util.*;

class Stock {
    private String name;
    private double price;

    public Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

class User {
    private double balance;
    private HashMap<String, Integer> portfolio;

    public User(double balance) {
        this.balance = balance;
        portfolio = new HashMap<>();
    }

    public double getBalance() {
        return balance;
    }

    public void addBalance(double amount) {
        balance += amount;
    }

    public boolean deductBalance(double amount) {
        if (balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public HashMap<String, Integer> getPortfolio() {
        return portfolio;
    }

    public void buyStock(String stockName, int quantity) {
        portfolio.put(stockName,
                portfolio.getOrDefault(stockName, 0) + quantity);
    }

    public boolean sellStock(String stockName, int quantity) {

        if (!portfolio.containsKey(stockName)) {
            return false;
        }

        int owned = portfolio.get(stockName);

        if (owned < quantity) {
            return false;
        }

        if (owned == quantity) {
            portfolio.remove(stockName);
        } else {
            portfolio.put(stockName, owned - quantity);
        }

        return true;
    }
}

public class StockTradingPlatform {

    static Scanner sc = new Scanner(System.in);

    static HashMap<String, Stock> market = new HashMap<>();

    static User user = new User(100000);

    static void initializeMarket() {

        market.put("TCS", new Stock("TCS", 3500));

        market.put("INFOSYS",
                new Stock("INFOSYS", 1600));

        market.put("RELIANCE",
                new Stock("RELIANCE", 2900));

        market.put("WIPRO",
                new Stock("WIPRO", 250));
    }

    static void displayMarket() {

        System.out.println("\n----- MARKET DATA -----");

        for (Stock stock : market.values()) {

            System.out.println(
                    stock.getName()
                    + " : ₹"
                    + stock.getPrice());
        }
    }

    static void buyStock() {

        displayMarket();

        System.out.print("\nEnter stock name: ");

        String stockName =
                sc.next().toUpperCase();

        if (!market.containsKey(stockName)) {

            System.out.println("Invalid stock.");

            return;
        }

        System.out.print("Enter quantity: ");

        int quantity = sc.nextInt();

        double total =
                market.get(stockName)
                .getPrice() * quantity;

        if (user.deductBalance(total)) {

            user.buyStock(stockName, quantity);

            System.out.println(
                    "Stock purchased successfully.");
        }

        else {

            System.out.println(
                    "Insufficient balance.");
        }
    }

    static void sellStock() {

        System.out.print(
                "Enter stock name: ");

        String stockName =
                sc.next().toUpperCase();

        if (!market.containsKey(stockName)) {

            System.out.println(
                    "Invalid stock.");

            return;
        }

        System.out.print(
                "Enter quantity: ");

        int quantity = sc.nextInt();

        boolean sold =
                user.sellStock(
                        stockName,
                        quantity);

        if (sold) {

            double amount =
                    market.get(stockName)
                    .getPrice() * quantity;

            user.addBalance(amount);

            System.out.println(
                    "Stock sold successfully.");
        }

        else {

            System.out.println(
                    "Not enough shares.");
        }
    }

    static void viewPortfolio() {

        System.out.println(
                "\n----- PORTFOLIO -----");

        System.out.println(
                "Balance: ₹"
                + user.getBalance());

        double portfolioValue = 0;

        HashMap<String, Integer> holdings =
                user.getPortfolio();

        if (holdings.isEmpty()) {

            System.out.println(
                    "No stocks purchased.");

            return;
        }

        System.out.println(
                "\nOwned Stocks:");

        for (String stock : holdings.keySet()) {

            int quantity =
                    holdings.get(stock);

            double value =
                    quantity *
                    market.get(stock)
                    .getPrice();

            portfolioValue += value;

            System.out.println(
                    stock
                    + " : "
                    + quantity
                    + " shares");
        }

        System.out.println(
                "\nPortfolio Value: ₹"
                + portfolioValue);
    }

    public static void main(String[] args) {

        initializeMarket();

        int choice;

        do {

            System.out.println(
                    "\n===== STOCK TRADING PLATFORM =====");

            System.out.println(
                    "1. View Market Data");

            System.out.println(
                    "2. Buy Stock");

            System.out.println(
                    "3. Sell Stock");

            System.out.println(
                    "4. View Portfolio");

            System.out.println(
                    "5. Exit");

            System.out.print(
                    "Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayMarket();
                    break;

                case 2:
                    buyStock();
                    break;

                case 3:
                    sellStock();
                    break;

                case 4:
                    viewPortfolio();
                    break;

                case 5:
                    System.out.println(
                            "Thank you.");
                    break;

                default:
                    System.out.println(
                            "Invalid choice.");
            }

        } while (choice != 5);
    }
}