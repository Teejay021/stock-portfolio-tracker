package persistence;

import model.Portfolio;
import model.Stock;
import model.Watchlist;
import org.junit.jupiter.api.Test;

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
        JsonWriter writer = new JsonWriter("./data/testReaderGeneralPortfolioWatchlist.json");
        Portfolio portfolio = new Portfolio();
        Watchlist watchlist = new Watchlist();
        portfolio.addStock(new Stock("MSFT", 300.00, 295.00, 10));
        assertEquals(800.00, watchlist.getStocks().get("TSLA").getCurrentPrice());
    }
}
