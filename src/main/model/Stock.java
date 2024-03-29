package model;

/**
 * This class represents a single stock in the stock market, containing details such as
 * the stock symbol, current price, purchase price, and quantity owned. It also has methods
 *  to update prices, calculate the total values of the stock and the gain / loss of the stock.
 */
public class Stock {

    private String symbol;
    private double currentPrice;
    private int quantity;
    private double purchasePrice;

    //EFFECTS: Initiates the symbol, currentPrice , purchasePrice and quantity to the provided values
    public Stock(String symbol, double currentPrice, double purchasePrice, int quantity) {
        this.symbol = symbol.toUpperCase();
        this.currentPrice = currentPrice;
        this.purchasePrice = purchasePrice;
        this.quantity = quantity;
    }

    //EFFECTS: Initiates the symbol, currentPrice to the provide values
    // purchasePrice and quantity are set to 0
    public Stock(String symbol, double currentPrice) {

        this.symbol = symbol.toUpperCase();
        this.currentPrice = currentPrice;
        this.quantity = 0;
        this.purchasePrice = 0;
    }

    //MODIFIES: this
    //EFFECTS: updates the current price of the stock
    public void updateCurrentPrice(double newPrice) {

        if (newPrice > 0) {

            this.currentPrice = newPrice;
        }

    }

    //MODIFIES: this
    //EFFECTS: decreases the quantity of the stock if the given quantity is valid
    public void decreaseQuantity(int quantity) {

        if (quantity > getQuantity() || quantity < 0) {

            System.out.println("Invalid quantity");
        } else {

            this.quantity -= quantity;
        }
    }

    //EFFECTS: calculates the current total value of a purchased stock
    public double calculateTotalValue() {

        return round(quantity * currentPrice);
    }

    //EFFECTS: calculates the gain/loss of a stock purchased
    public double calculateGainLoss() {

        return round((currentPrice - purchasePrice) * quantity);
    }

    //EFFECTS: rounds the provided calculations to two decimal places
    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    public String getSymbol() {

        return symbol;
    }

    public double getCurrentPrice() {

        return currentPrice;
    }

    public int getQuantity() {

        return quantity;
    }

    public double getPurchasePrice() {

        return purchasePrice;
    }

    //EFFECTS: summarize the stock's symbol, current price, purchase price, quantity and total value
    // and gain/loss in a string and returns it.
    @Override
    public String toString() {
        return "<html>Stock Information:<br>"
                + "<b>Symbol:</b> " + symbol
                + "<br><b>Current Price:</b> $" + String.format("%.2f", currentPrice)
                + "<br><b>Purchase Price:</b> $" + String.format("%.2f", purchasePrice)
                + "<br><b>Quantity:</b> " + quantity
                + "<br><b>Total Value:</b> $" + String.format("%.2f", calculateTotalValue())
                + (quantity > 0 ? "<br><b>Gain/Loss:</b> $" + String.format("%.2f", calculateGainLoss()) : "")
                + "</html>";
    }

}
