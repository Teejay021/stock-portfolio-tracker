package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class WatchlistTest {

    Watchlist myWatchlist;
    Stock meta;

    @BeforeEach
    void setup(){
        myWatchlist = new Watchlist ();
        meta = new Stock("meta",485.70);
    }

    @Test
    void testConstructor(){

        assertEquals(0, myWatchlist.getNumberOfStocks());
    }

    @Test
    void testAddStock(){

        myWatchlist.addStock(meta);
        assertEquals(meta,myWatchlist.getStock("meta"));
        assertEquals(1, myWatchlist.getNumberOfStocks());
    }

    @Test
    void testAddDuplicateStock() {

        myWatchlist.addStock(meta);
        myWatchlist.addStock(meta);

        assertEquals(1, myWatchlist.getNumberOfStocks());
    }

    @Test
    void testRemoveStock() {

        myWatchlist.addStock(meta);
        myWatchlist.removeStock("meta");
        assertEquals(0, myWatchlist.getNumberOfStocks());

        // remove a non-existent stock
        myWatchlist.removeStock("goog");
        assertEquals(0, myWatchlist.getNumberOfStocks());
    }



    @Test
    void testSortAlphabetically() {
        Stock nvda = new Stock("nvda", 758.34);
        Stock apple = new Stock("aapl", 120.31);
        Stock amd = new Stock("amd", 180.67);

        myWatchlist.addStock(nvda);
        myWatchlist.addStock(apple);
        myWatchlist.addStock(amd);

        Map<String, Stock> sortedWatchlist = myWatchlist.sortAlphabetically();

        assertEquals(3, sortedWatchlist.size());
        assertArrayEquals(new String[]{"AAPL", "AMD", "NVDA"}, sortedWatchlist.keySet().toArray());
    }



}

