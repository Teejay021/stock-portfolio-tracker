package model;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * This class represent user's stock portfolio.
 * It stores a collection of stocks chosen by user.
 *  It contains operations such as adding, removing , updating stock prices,
 *  calculating the total value and gains/losses of the portfolio.
 */


public class Portfolio {

    private HashMap<String, Stock> portfolio;

    //EFFECTS: initiates the portfolio hash map
    public Portfolio() {
        this.portfolio = new HashMap<>();
    }

    //MODIFIES: this
    //EFFECTS: adds the provided stock to the portfolio
    public void addStock(Stock stock) {

        portfolio.put(stock.getSymbol(), stock);
        EventLog.getInstance().logEvent(new Event("Added " + stock.getQuantity()
                + " " + stock.getSymbol() + " stocks with current price " + stock.getCurrentPrice()
                + " and purchase price of " + stock.getPurchasePrice() +  " to Portfolio"));
    }

    //MODIFIES: this
    //EFFECTS: removes the provided numbers of stock from portfolio
    public void removeStock(String symbol, int quantity) {

        if (!portfolio.containsKey(symbol.toUpperCase())) {
            System.out.println("Stock not found in the portfolio.");
            return;
        }

        Stock selectedStock = portfolio.get(symbol.toUpperCase());

        if (quantity <= 0 || quantity > selectedStock.getQuantity()) {
            System.out.println("Invalid quantity for removal.");
            return;
        }

        selectedStock.decreaseQuantity(quantity);
        EventLog.getInstance().logEvent(new Event("removed " + quantity
                + " " + symbol + " stocks from Portfolio"));

        if (selectedStock.getQuantity() == 0) {
            portfolio.remove(symbol);
        }
    }

    //MODIFIES: stock corresponding to the provided symbol
    //EFFECTS: updates the price of the stock in portfolio
    public void updateStockPrice(String symbol, double newPrice) {

        if (!portfolio.containsKey(symbol)) {

            System.out.println("Stock not found in the portfolio.");

        } else {

            Stock selectedStock = portfolio.get(symbol);
            double oldPrice = selectedStock.getCurrentPrice();
            selectedStock.updateCurrentPrice(newPrice);
            EventLog.getInstance().logEvent(new Event("Updated " + selectedStock.getSymbol()
                    + " current price from " + oldPrice + " to " + selectedStock.getCurrentPrice()));
        }

    }

    //EFFECTS: calculates the total value of the portfolio
    public double calculateTotalValue() {
        double totalValue = 0;
        for (Stock s : portfolio.values()) {

            totalValue += s.calculateTotalValue();
        }

        return round(totalValue);

    }


    //EFFECTS: calculates the overall gain/loss of the portfolio
    public double calculatePortfolioGainLoss() {

        double totalGainLoss = 0;

        for (Stock stock : portfolio.values()) {

            totalGainLoss += stock.calculateGainLoss();
        }

        return round(totalGainLoss);
    }


    //EFFECTS: lists all the stock within the portfolio
    public String listAllStocks() {

        StringBuilder sb = new StringBuilder();

        for (String symbol : portfolio.keySet()) {

            sb.append(portfolio.get(symbol).toString()).append("\n");
        }

        return sb.toString();
    }

    //EFFECTS: rounds the provided calculations to two decimal places
    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    //EFFECTS: clears all the stocks in the portfolio
    public void clear() {

        portfolio.clear();
    }

    // REQUIRES: the provided symbol of the stock is in the portfolio
    //EFFECTS: returns the stock that corresponds to the passed symbol
    public Stock getStock(String symbol) {

        return  portfolio.get(symbol);
    }

    public int getNumberOfStocks() {

        return portfolio.size();
    }

    public Map<String, Stock> getStocks() {
        return Collections.unmodifiableMap(portfolio);
    }


    // EFFECTS: returns this as JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        JSONArray jsonArray = new JSONArray();

        for (Stock s : portfolio.values()) {
            JSONObject jsonStock = new JSONObject();
            jsonStock.put("symbol", s.getSymbol());
            jsonStock.put("currentPrice", s.getCurrentPrice());
            jsonStock.put("purchasePrice", s.getPurchasePrice());
            jsonStock.put("quantity", s.getQuantity());
            jsonArray.put(jsonStock);  // Add the stock JSON object to the array
        }

        json.put("stocks", jsonArray);  // Add the array to the main JSON object
        return json;
    }


    //EFFECTS: returns a stocks' symbol, current price, purchase price, quantity and gain/loss
    // if the provided symbol is not within the portfolio, it returns stock not found!
    public String getStockSummary(String symbol) {
        Stock stock = portfolio.get(symbol);

        if (stock != null) {

            return "Symbol:" + stock.getSymbol()
                    + "\nCurrent Price: " + stock.getCurrentPrice()
                    + "\nPurchase Price: " + stock.getPurchasePrice()
                    + "\nQuantity:" + stock.getQuantity()
                    + "\nGain/Loss: " + stock.calculateGainLoss();

        } else {

            return "Stock not found in the portfolio.";
        }


    }

}
