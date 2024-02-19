package model;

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
        }

    }

    public int getNumberOfStocks() {

        return myWatchlist.size();
    }

    public Stock getStock(String symbol) {
        return myWatchlist.get(symbol.toUpperCase());
    }







}