package model;

import java.util.HashMap;

//only stocks with four values provided should be added to this so if quantity = 0 CAN'T add it

public class Portfolio {

    private HashMap<String, Stock> portfolio;

    //EFFECTS: initiates the portfolio
    public Portfolio() {
        this.portfolio = new HashMap<>();
    }

    //MODIFIES: this
    //EFFECTS: adds the provided stock to the portfolio
    public void addStock(Stock stock) {

        portfolio.put(stock.getSymbol(), stock);
    }

    //MODIFIES: this
    //EFFECTS: removes the provided numbers of stock from portfolio
    public void removeStock(String symbol, int quantity) {

        if (!portfolio.containsKey(symbol.toUpperCase())) {
            System.out.println("Stock not found in the portfolio.");
            return;
        }

        Stock selectedStock = portfolio.get(symbol);

        if (quantity <= 0 || quantity > selectedStock.getQuantity()) {
            System.out.println("Invalid quantity for removal.");
            return;
        }

        selectedStock.decreaseQuantity(quantity);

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
            selectedStock.updateCurrentPrice(newPrice);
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

    //EFFECTS: rounds the calculations to two decimal places
    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    // REQUIRES: the provided symbol of the stock is in the portfolio
    public Stock getStock(String symbol) {

        return  portfolio.get(symbol);
    }

    public int getNumberOfStocks() {

        return portfolio.size();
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
