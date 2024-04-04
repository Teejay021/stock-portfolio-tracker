package ui;

import model.Event;
import model.EventLog;
import model.Portfolio;
import model.Stock;
import model.Watchlist;
import persistence.JsonReader;
import persistence.JsonWriter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;

import static com.sun.java.accessibility.util.AWTEventMonitor.addWindowListener;

/**
 * This class represents the graphical user interface for the Stock Portfolio Management application.
 * It allows users to manage their stock portfolio and watchlist, providing functionality to add, save, and load stocks.
 */

public class StockAppGUI {
    private Portfolio portfolio;
    private Watchlist watchlist;
    private JFrame frame;
    private JList<String> portfolioList;
    private JList<String> watchlistList;
    private DefaultListModel<String> portfolioListModel;
    private DefaultListModel<String> watchlistListModel;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private static final String JSON_STORE = "./data/portfolio.json";
    private static final String BACKGROUND_PATH = "/ui/images/stock_background.png";

    /**
     * Constructs the StockAppGUI, initializes the portfolio and watchlist, and sets up the JSON reader and writer.
     * EFFECTS: Creates a new StockAppGUI instance, initializes portfolio and watchlist, and sets up the JSON I/O.
     */
    public StockAppGUI() {
        portfolio = new Portfolio();
        watchlist = new Watchlist();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        initializeUI();
    }

    /**
     * Initializes the user interface, setting up the frame, layered pane, and list panels.
     * MODIFIES: this
     * EFFECTS: Sets up the main JFrame, adds a layered pane with a background, and initializes list panels.
     */
    private void initializeUI() {
        frame = new JFrame("Stock Portfolio Management");
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                onExit();
            }
        });
        frame.setSize(1000, 600);
        setupLayeredPane();
        setupListPanels();
        setupBottomPanel();
        frame.setVisible(true);
    }

    private void onExit() {

        printLog();

        System.exit(0);
    }

    private void printLog() {

        EventLog eventLog = EventLog.getInstance();

        for (Event event: eventLog) {

            System.out.println(event);
        }
    }

    /**
     * Sets up the main layered pane of the UI, including the background image.
     * MODIFIES: this
     * EFFECTS: Configures the main layered pane and sets the background image for the UI.
     */
    private void setupLayeredPane() {
        JLayeredPane layeredPane = new JLayeredPane();
        frame.setContentPane(layeredPane);
        ImageIcon backgroundIcon = new ImageIcon(getClass().getResource(BACKGROUND_PATH));
        JLabel backgroundLabel = new JLabel(backgroundIcon);
        backgroundLabel.setBounds(0, 0, 1000, 600);
        layeredPane.add(backgroundLabel, Integer.valueOf(1));
    }

    /**
     * Initializes the list panels for portfolio and watchlist.
     * MODIFIES: this
     * EFFECTS: Sets up the list models and JList components to display the portfolio and watchlist data.
     */
    private void setupListPanels() {
        portfolioListModel = new DefaultListModel<>();
        watchlistListModel = new DefaultListModel<>();
        portfolioList = new JList<>(portfolioListModel);
        watchlistList = new JList<>(watchlistListModel);
        setupScrollPanes();
        setupTitlePanel();
    }

    /**
     * Sets up the scroll panes for the portfolio and watchlist lists.
     * MODIFIES: this
     * EFFECTS: Adds scroll panes for both portfolio and watchlist lists to the UI.
     */
    private void setupScrollPanes() {
        JScrollPane portfolioScrollPane = new JScrollPane(portfolioList);
        JScrollPane watchlistScrollPane = new JScrollPane(watchlistList);
        JPanel listsPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        listsPanel.add(portfolioScrollPane);
        listsPanel.add(watchlistScrollPane);
        listsPanel.setBounds(100, 50, 800, 400);
        frame.getContentPane().add(listsPanel, Integer.valueOf(2));
    }

    /**
     * Sets up the title panel with labels for the portfolio and watchlist sections.
     * MODIFIES: this
     * EFFECTS: Creates and adds a title panel with labels to the UI.
     */
    private void setupTitlePanel() {
        JPanel titlePanel = new JPanel(new GridLayout(1, 2));
        titlePanel.add(new JLabel("Portfolio", SwingConstants.CENTER));
        titlePanel.add(new JLabel("Watchlist", SwingConstants.CENTER));
        titlePanel.setBounds(100, 10, 800, 40);
        frame.getContentPane().add(titlePanel, Integer.valueOf(2));
    }

    /**
     * Sets up the bottom panel of the UI with action buttons.
     * MODIFIES: this
     * EFFECTS: Adds buttons for adding, removing, saving, and loading stocks to the bottom panel of the UI.
     */
    private void setupBottomPanel() {
        JButton addPortfolioButton = new JButton("Add to Portfolio");
        addPortfolioButton.addActionListener(e -> addStock(true));

        JButton addWatchlistButton = new JButton("Add to Watchlist");
        addWatchlistButton.addActionListener(e -> addStock(false));

        JButton removePortfolioButton = new JButton("Remove from Portfolio");
        removePortfolioButton.addActionListener(e -> removeStockFromPortfolio());

        JButton removeWatchlistButton = new JButton("Remove from Watchlist");
        removeWatchlistButton.addActionListener(e -> removeStockFromWatchlist());

        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(this::saveData);

        JButton loadButton = new JButton("Load");
        loadButton.addActionListener(this::loadData);

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(addPortfolioButton);
        bottomPanel.add(addWatchlistButton);
        bottomPanel.add(removePortfolioButton);
        bottomPanel.add(removeWatchlistButton);
        bottomPanel.add(saveButton);
        bottomPanel.add(loadButton);
        //Positioning the panel
        bottomPanel.setBounds(0, 520, 1000, 80);
        frame.getContentPane().add(bottomPanel, Integer.valueOf(2));
    }

    /**
     * Adds a stock to the portfolio or watchlist based on the user's choice.
     * REQUIRES: User input for stock symbol, current price, and optionally purchase price and quantity.
     * MODIFIES: this
     * EFFECTS: Adds a new stock to either the portfolio or watchlist based on user input.
     */
    private void addStock(boolean toPortfolio) {
        String stockSymbol = JOptionPane.showInputDialog(frame, "Enter stock symbol:");
        double currentPrice = parseDouble(JOptionPane.showInputDialog(frame, "Enter current price:"));

        if (toPortfolio) {
            int quantity = Integer.parseInt(JOptionPane.showInputDialog(frame, "Enter quantity:"));
            double purchasePrice = Double.parseDouble(JOptionPane.showInputDialog(frame, "Enter purchase price:"));
            Stock stock = new Stock(stockSymbol, currentPrice, purchasePrice, quantity);
            portfolio.addStock(stock);
            portfolioListModel.addElement(stock.toString());
        } else {
            Stock stock = new Stock(stockSymbol, currentPrice);
            watchlist.addStock(stock);
            watchlistListModel.addElement(stock.toString());
        }
    }

    /**
     * Removes a stock from the portfolio.
     * REQUIRES: User input for stock symbol and quantity to remove.
     * MODIFIES: this
     * EFFECTS: Removes the specified quantity of the stock from the portfolio.
     */
    private void removeStockFromPortfolio() {
        String stockSymbol = JOptionPane.showInputDialog(frame, "Enter stock symbol to remove:");
        if (stockSymbol != null && !stockSymbol.trim().isEmpty()) {
            stockSymbol = stockSymbol.toUpperCase();
            Stock stockToRemove = portfolio.getStock(stockSymbol);
            if (stockToRemove != null) {
                String quantityString = JOptionPane.showInputDialog(frame, "Enter quantity to remove:");
                int quantityToRemove = parseInt(quantityString);
                if (quantityToRemove > 0 && quantityToRemove <= stockToRemove.getQuantity()) {
                    portfolio.removeStock(stockSymbol, quantityToRemove);
                    updateListModels();
                    JOptionPane.showMessageDialog(frame, "Removed " + quantityToRemove
                            + " of " + stockSymbol + " from Portfolio.");
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid quantity.");
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Stock not found in Portfolio.");
            }
        }
    }

    /**
     * Removes a stock from the watchlist.
     * REQUIRES: User input for stock symbol.
     * MODIFIES: this
     * EFFECTS: Removes the specified stock from the watchlist.
     */
    private void removeStockFromWatchlist() {
        String stockSymbol = JOptionPane.showInputDialog(frame, "Enter stock symbol to remove:");
        if (stockSymbol != null && !stockSymbol.trim().isEmpty()) {
            stockSymbol = stockSymbol.toUpperCase();
            if (watchlist.getStocks().containsKey(stockSymbol)) {
                watchlist.removeStock(stockSymbol);
                updateListModels();
                JOptionPane.showMessageDialog(frame, "Stock removed from Watchlist.");
            } else {
                JOptionPane.showMessageDialog(frame, "Stock not found in Watchlist.");
            }
        }
    }



    /**
     * Saves the current state of the portfolio and watchlist to a file.
     * MODIFIES: this, file at JSON_STORE
     * EFFECTS: Writes the current state of the portfolio and watchlist to the JSON file.
     */
    private void saveData(ActionEvent e) {
        try {
            jsonWriter.open();
            jsonWriter.saveApplicationState(portfolio, watchlist);
            jsonWriter.close();
            JOptionPane.showMessageDialog(frame, "Data saved successfully!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error saving data: " + ex.getMessage());
        }
    }

    /**
     * Loads the state of the portfolio and watchlist from a file.
     * MODIFIES: this
     * EFFECTS: Loads the state of the portfolio and watchlist from the JSON file, updating the UI to reflect this data.
     */
    private void loadData(ActionEvent e) {
        try {
            portfolio.clear();
            watchlist.clear();
            jsonReader.readApplicationState(portfolio, watchlist);
            updateListModels();
            JOptionPane.showMessageDialog(frame, "Data loaded successfully!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error loading data: " + ex.getMessage());
        }
    }

    /**
     * Updates the models for the portfolio and watchlist JLists.
     * MODIFIES: this
     * EFFECTS: Clears the existing list models and repopulates them with the current contents of
     * the portfolio and watchlist.
     */
    private void updateListModels() {
        portfolioListModel.clear();
        portfolio.getStocks().forEach((symbol, stock) -> portfolioListModel.addElement(stock.toString()));

        watchlistListModel.clear();
        watchlist.getStocks().forEach((symbol, stock) -> watchlistListModel.addElement(stock.toString()));
    }

    /**
     * Parses a string to a double, handling invalid formats.
     * REQUIRES: A string that can be parsed as a double.
     * EFFECTS: Returns the parsed double value or -1 if the string is not a valid double.
     */
    private double parseDouble(String value) {
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return -1;
        }
    }


    /**
     * Parses a string to an integer, handling invalid formats.
     * REQUIRES: A string that can be parsed as an integer.
     * EFFECTS: Returns the parsed integer value or -1 if the string is not a valid integer.
     */
    private int parseInt(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

}
