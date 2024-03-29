package ui;

import model.Portfolio;
import model.Stock;
import model.Watchlist;
import persistence.JsonReader;
import persistence.JsonWriter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.IOException;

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
     */
    public StockAppGUI() {
        portfolio = new Portfolio();
        watchlist = new Watchlist();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        initializeUI();
    }

    /**
     * Initializes the user interface, setting up the frame, panels, lists, and buttons.
     * This method also configures the background image and the layout of the UI components.
     */
    private void initializeUI() {
        frame = new JFrame("Stock Portfolio Management");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 600);
        setupLayeredPane();
        setupListPanels();
        setupBottomPanel();
        frame.setVisible(true);
    }

    /**
     * Sets up the main layered pane of the UI, which includes adding the background image.
     * This method configures the pane to support layered components, such as the background
     * image, lists, buttons, and titles.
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
     * Initializes the list panels for both the portfolio and the watchlist.
     * This method sets up the list models and the JList components to display the
     * portfolio and watchlist data. It also calls methods to further configure the
     * scroll panes and title panel for these lists.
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
     *  Sets up the panel containing the lists for the portfolio and watchlist.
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
     * Sets up the title panel that labels the portfolio and watchlist sections.
     */
    private void setupTitlePanel() {
        JPanel titlePanel = new JPanel(new GridLayout(1, 2));
        titlePanel.add(new JLabel("Portfolio", SwingConstants.CENTER));
        titlePanel.add(new JLabel("Watchlist", SwingConstants.CENTER));
        titlePanel.setBounds(100, 10, 800, 40);
        frame.getContentPane().add(titlePanel, Integer.valueOf(2));
    }

    /**
     * Sets up the bottom panel of the UI with buttons for adding and removing stocks from the
     * portfolio and watchlist, and for saving and loading the application state.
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
        bottomPanel.setBounds(0, 520, 1000, 80);
        frame.getContentPane().add(bottomPanel, Integer.valueOf(2));
    }

    /**
     * Handles adding a new stock to either the portfolio or the watchlist depending on user's selected choice.
     *
     * @param toPortfolio boolean indicating whether to add to the portfolio (true) or watchlist (false)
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
     * Handles removing a stock from portfolio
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
     * Handles removing a stock from portfolio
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
     * Saves the current portfolio and watchlist to a file.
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
     * @param e the action event that triggered the load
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
     * Updates the list models for the portfolio and watchlist based on their current state.
     */
    private void updateListModels() {
        portfolioListModel.clear();
        portfolio.getStocks().forEach((symbol, stock) -> portfolioListModel.addElement(stock.toString()));

        watchlistListModel.clear();
        watchlist.getStocks().forEach((symbol, stock) -> watchlistListModel.addElement(stock.toString()));
    }

    /**
     * Parses a passed string to a double, returning -1 if the string is not a valid double.
     */
    private double parseDouble(String value) {
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Parses a passed string to a double, returning -1 if the string is not a valid integer.
     */
    private int parseInt(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

}
