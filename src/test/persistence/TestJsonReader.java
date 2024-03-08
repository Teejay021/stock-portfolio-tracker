package persistence;

import model.Portfolio;
import model.Stock;
import model.Watchlist;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class TestJsonReader {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            reader.readApplicationState(new Portfolio(), new Watchlist());
            fail("IOException was expected");
        } catch (IOException e) {
            // Expected, so pass
        }
    }

    @Test
    void testReaderEmptyPortfolioWatchlist() {
        JsonWriter writer = new JsonWriter("./data/testReaderEmptyPortfolioWatchlist.json");
        try {
            writer.open();
            writer.saveApplicationState(new Portfolio(), new Watchlist());
            writer.close();

            JsonReader reader = new JsonReader("./data/testReaderEmptyPortfolioWatchlist.json");
            Portfolio portfolio = new Portfolio();
            Watchlist watchlist = new Watchlist();
            reader.readApplicationState(portfolio, watchlist);
            assertTrue(portfolio.getStocks().isEmpty());
            assertTrue(watchlist.getStocks().isEmpty());
        } catch (IOException e) {
            fail("Couldn't write to file");
        }
    }

    @Test
    void testReaderGeneralPortfolioWatchlist() {
        try {
            JsonWriter writer = new JsonWriter("./data/testReaderGeneralPortfolioWatchlist.json");
            Portfolio portfolio = new Portfolio();
            Watchlist watchlist = new Watchlist();
            portfolio.addStock(new Stock("MSFT", 300.00, 295.00, 10));
            watchlist.addStock(new Stock("TSLA", 800.00, 750.00, 5)); // This line was missing

            writer.open();
            writer.saveApplicationState(portfolio, watchlist);
            writer.close();

            JsonReader reader = new JsonReader("./data/testReaderGeneralPortfolioWatchlist.json");
            portfolio = new Portfolio(); // Reset to ensure fresh start
            watchlist = new Watchlist(); // Reset to ensure fresh start
            reader.readApplicationState(portfolio, watchlist);

            assertEquals(300.00, portfolio.getStocks().get("MSFT").getCurrentPrice()); // Correct assertion for MSFT
            assertEquals(800.00, watchlist.getStocks().get("TSLA").getCurrentPrice()); // Correct assertion for TSLA
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testReaderIOException() {
        JsonReader reader = new JsonReader("./data/someDirectory"); // Ensure this is an existing directory
        try {
            reader.readApplicationState(new Portfolio(), new Watchlist()); // This should throw IOException
            fail("Expected IOException was not thrown.");
        } catch (FileNotFoundException e) {
            fail("Expected IOException, but got FileNotFoundException.");
        } catch (IOException e) {
            // Expected exception, test passes
        }
    }


}
