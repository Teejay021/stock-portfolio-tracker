package model;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

/**
 * This class represents user's stock watchlist, which is a collection of stocks with only
 * two parameters which are symbol and current price. It contains operations such as adding,
 * removing stocks, updating stocks current price, and sorting the watchlist alphabetically.
 *
 */

public class Watchlist {


    Map<String,Stock> myWatchlist;

    //EFFECTS: instantiates watchlist map
    public Watchlist() {
        myWatchlist = new HashMap<>();
    }

    //MODIFIES: this
    //EFFECTS: adds the provided stock to this
    public void addStock(Stock stock) {

        if (!myWatchlist.containsKey(stock.getSymbol())) {

            myWatchlist.put(stock.getSymbol(), stock);
            EventLog.getInstance().logEvent(new Event("Added "
                    + stock.getSymbol() + " stock with current price of "
                    + stock.getCurrentPrice() +  " to Watchlist"));
        } else {

            System.out.println("Stock already exists in the watchlist.");
        }
    }

    //EFFECTS: returns a new map with watchlist content organized alphabetically
    public Map<String,Stock> sortAlphabetically() {

        return new TreeMap<>(myWatchlist);
    }

    //MODIFIES: this
    //EFFECTS: removes the stock from watchlist
    public void removeStock(String symbol) {

        if (!myWatchlist.containsKey(symbol.toUpperCase())) {
            System.out.println("Stock not found in the portfolio.");

        } else {

            myWatchlist.remove(symbol.toUpperCase());
            EventLog.getInstance().logEvent(new Event("removed "
                     + symbol + " from Watchlist"));
        }

    }

    // EFFECTS: returns this as JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        JSONArray jsonArray = new JSONArray();

        for (Stock s : myWatchlist.values()) {  // Looping through stocks and convert each to a JSON object
            JSONObject jsonStock = new JSONObject();
            jsonStock.put("symbol", s.getSymbol());
            jsonStock.put("currentPrice", s.getCurrentPrice());
            // Watchlist does not need purchasePrice and quantity, need to be adjusted after phase 2
            jsonArray.put(jsonStock);  // Add to the JSON array
        }

        json.put("stocks", jsonArray);  // Add the array to the main JSON object
        return json;  // Return the complete object
    }

    //EFFECTS: clears all the stocks in the watchlist
    public void clear() {

        myWatchlist.clear();
    }

    public int getNumberOfStocks() {

        return myWatchlist.size();
    }

    public Map<String, Stock> getStocks() {
        return Collections.unmodifiableMap(myWatchlist);
    }

    public Stock getStock(String symbol) {
        return myWatchlist.get(symbol.toUpperCase());
    }




}