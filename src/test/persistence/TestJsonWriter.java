package persistence;

import model.Portfolio;
import model.Stock;
import model.Watchlist;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class TestJsonWriter {

    @Test
    void testWriterInvalidFile() {
        try {
            Portfolio portfolio = new Portfolio();
            Watchlist watchlist = new Watchlist();
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // Expected, test passes
        }
    }

    @Test
    void testWriterEmptyPortfolioAndWatchlist() {
        try {
            Portfolio portfolio = new Portfolio();
            Watchlist watchlist = new Watchlist();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyPortfolioWatchlist.json");
            writer.open();
            writer.saveApplicationState(portfolio, watchlist);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyPortfolioWatchlist.json");
            reader.readApplicationState(portfolio, watchlist);
            assertTrue(portfolio.getStocks().isEmpty());
            assertTrue(watchlist.getStocks().isEmpty());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralPortfolioAndWatchlist() {
        try {
            Portfolio portfolio = new Portfolio();
            Watchlist watchlist = new Watchlist();
            Stock stock1 = new Stock("GOOG", 2729.34, 2700.00, 10);
            Stock stock2 = new Stock("AAPL", 145.64, 140.50, 15);
            portfolio.addStock(stock1);
            watchlist.addStock(stock2);

            JsonWriter writer = new JsonWriter("./data/testWriterGeneralPortfolioWatchlist.json");
            writer.open();
            writer.saveApplicationState(portfolio, watchlist);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralPortfolioWatchlist.json");
            reader.readApplicationState(portfolio, watchlist);
            assertEquals(1, portfolio.getStocks().size());
            assertEquals(1, watchlist.getStocks().size());
            assertTrue(portfolio.getStocks().containsKey("GOOG"));
            assertTrue(watchlist.getStocks().containsKey("AAPL"));
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testCloseWithoutOpening() {
        JsonWriter writer = new JsonWriter("./data/unused.json");
        try {
            // Attempt to close without opening should not throw an exception
            writer.close();
        } catch (Exception e) {
            fail("Closing writer without opening should not throw an exception");
        }
    }
}
