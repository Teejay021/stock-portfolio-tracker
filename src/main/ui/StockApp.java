package ui;

import model.Portfolio;
import model.Watchlist;
import model.Stock;
import persistence.JsonReader;
import persistence.JsonWriter;
import org.json.JSONException;

import java.io.IOException;
import java.util.Scanner;
import java.util.Map;

/**
 * This class manages the ui for the Stock Portfolio Management System.
 * Allows user to interact with their own portfolio, watchlist by
 * going through a series of questions that require them to take action
 *  such as adding, removing and viewing their portfolio/watchlist.
 */

public class StockApp {


    private static Portfolio portfolio = new Portfolio();
    private static Watchlist watchlist = new Watchlist();
    private static Scanner scanner = new Scanner(System.in);
    private JsonWriter jsonWriter = new JsonWriter("./data/stockApp.json");
    private JsonReader jsonReader = new JsonReader("./data/stockApp.json");

    /**
     * This method welcomes the user and asks them whether they want to load their data from previous session or not.
     * It also provides the user with options to select between managing their portfolio, watchlist
     * or quitting the application entirely.
     */
    @SuppressWarnings({"checkstyle:MethodLength", "checkstyle:SuppressWarnings"})
    public void start() {

        System.out.println("\nWelcome to the Stock Portfolio Management System.");
        System.out.println("Would you like to load previous session? (yes/no)");
        String loadChoice = scanner.next().trim();
        if (loadChoice.equalsIgnoreCase("yes")) {
            try {
                jsonReader.readApplicationState(portfolio, watchlist); // Ensure this matches your JsonReader's method
                System.out.println("Data successfully loaded.");
            } catch (IOException e) {
                System.out.println("Unable to load data: " + e.getMessage());
            }
        }

        while (true) {

            System.out.println("\nPlease choose an option:");
            System.out.println("1: Manage Portfolio");
            System.out.println("2: Manage Watchlist");
            System.out.println("3: Exit App");

            int userChoice = scanner.nextInt();

            switch (userChoice) {
                case 1:

                    managePortfolio();
                    break;

                case 2:

                    manageWatchlist();
                    break;

                case 3:
                    promptForSaveOnExit();
                    System.out.println("Exiting the app...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid option, please try again!");
            }
        }
    }


    // provides the Portfolio interface to user so the user can manage their portfolio
    // by adding, removing, updating stock price, calculating total value, calculating total
    // gain/loss and viewing their portfolio.
    @SuppressWarnings({"checkstyle:MethodLength", "checkstyle:SuppressWarnings"})
    private static void managePortfolio() {

        System.out.println("Portfolio Manager:");
        System.out.println("1: Add Stock to Portfolio");
        System.out.println("2: Remove Stock from Portfolio");
        System.out.println("3: View Portfolio");

        int userChoice = scanner.nextInt();
        scanner.nextLine();

        switch (userChoice) {

            case 1:

                System.out.println("Enter stock's symbol, current price, purchase price, quantity with space:");
                String symbol = scanner.next();

                double currentPrice = scanner.nextDouble();
                double purchasePrice = scanner.nextDouble();
                int quantity = scanner.nextInt();

                portfolio.addStock(new Stock(symbol, currentPrice, purchasePrice, quantity));
                System.out.println("Stock added to portfolio.");

                break;

            case 2:

                System.out.println("Enter the stock symbol to remove:");
                String symbolToRemove = scanner.next();

                System.out.println("Enter quantity of stock to remove:");
                int quantityToRemove = scanner.nextInt();

                portfolio.removeStock(symbolToRemove, quantityToRemove);
                System.out.println("Specified quantity of stock removed from portfolio.");

                break;

            case 3:

                System.out.println("Portfolio Summary:");
                System.out.println(portfolio.listAllStocks());

                break;

            default:
                System.out.println("Invalid option, returning to main menu.");
        }
    }


    // provides the watchlist interface to user so the user can manage the watchlist
    // by adding, removing, viewing, and organizing the watchlist alphabetically.
    @SuppressWarnings({"checkstyle:MethodLength", "checkstyle:SuppressWarnings"})
    private static void manageWatchlist() {

        System.out.println("Watchlist Management:");
        System.out.println("1: Add Stock to Watchlist");
        System.out.println("2: Remove Stock from Watchlist");
        System.out.println("3: View Watchlist");

        int userChoice = scanner.nextInt();
        scanner.nextLine();

        switch (userChoice) {
            case 1:

                System.out.println("Enter stock symbol, current price with space:");

                String symbol = scanner.next();
                double currentPrice = scanner.nextDouble();
                watchlist.addStock(new Stock(symbol, currentPrice));

                System.out.println("Stock added to watchlist.");

                break;

            case 2:

                System.out.println("Enter stock symbol to remove:");
                symbol = scanner.next();
                watchlist.removeStock(symbol);

                System.out.println("Stock removed from watchlist.");

                break;
            case 3:

                System.out.println("Watchlist Summary:");

                for (Map.Entry<String, Stock> entry : watchlist.sortAlphabetically().entrySet()) {
                    System.out.println(entry.getValue());
                }

                break;

            default:
                System.out.println("Invalid option, returning to main menu.");
        }
    }

    /**
     * Provides the user with option to save their data before exiting the application.
     * It saves the user data if the answer is yes.
     */
    private void promptForSaveOnExit() {
        System.out.println("Do you want to save your data before exiting? (yes/no)");
        String saveChoice = scanner.next().trim();
        if (saveChoice.equalsIgnoreCase("yes")) {
            try {
                jsonWriter.open(); // Open the writer before attempting to write
                jsonWriter.saveApplicationState(portfolio, watchlist); // Check this matches your JsonWriter's method
                jsonWriter.close(); // Make sure to close the writer
                System.out.println("Data successfully saved.");
            } catch (IOException e) {
                System.out.println("Unable to save data: " + e.getMessage());
            }
        }
    }


}
