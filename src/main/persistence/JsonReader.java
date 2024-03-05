package persistence;

import model.Portfolio;
import model.Stock;
import model.Watchlist;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

// Represents a reader that reads portfolio & watchlist from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads portfolio and watchlist from file and returns them;
    // throws IOException if an error occurs reading data from file
    public void readApplicationState(Portfolio portfolio, Watchlist watchlist) throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(new JSONTokener(jsonData));

        convertJsonToPortfolio(jsonObject.getJSONObject("portfolio"), portfolio);
        convertJsonToWatchlist(jsonObject.getJSONObject("watchlist"), watchlist);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        try (FileInputStream fis = new FileInputStream(source)) {
            return new String(fis.readAllBytes());
        } catch (FileNotFoundException e) {
            throw new FileNotFoundException("Unable to find " + source);
        } catch (IOException e) {
            throw new IOException("Unable to read " + source, e);
        }
    }

    // MODIFIES: portfolio
    // EFFECTS: parses JSON object into portfolio
    private void convertJsonToPortfolio(JSONObject jsonObject, Portfolio portfolio) {
        portfolio.clear(); // Clear current state
        JSONArray stocksJson = jsonObject.getJSONArray("stocks");
        for (int i = 0; i < stocksJson.length(); i++) {
            JSONObject stockJson = stocksJson.getJSONObject(i);
            Stock stock = new Stock(
                    stockJson.getString("symbol"),
                    stockJson.getDouble("currentPrice"),
                    stockJson.getDouble("purchasePrice"),
                    stockJson.getInt("quantity")
            );
            portfolio.addStock(stock); // Assumes addStock() can handle duplicates correctly
        }
    }

    // MODIFIES: watchlist
    // EFFECTS: parses JSON object into watchlist
    private void convertJsonToWatchlist(JSONObject jsonObject, Watchlist watchlist) {
        watchlist.clear(); // Clear current state
        JSONArray stocksJson = jsonObject.getJSONArray("stocks");
        for (int i = 0; i < stocksJson.length(); i++) {
            JSONObject stockJson = stocksJson.getJSONObject(i);
            Stock stock = new Stock(
                    stockJson.getString("symbol"),
                    stockJson.getDouble("currentPrice")
                    // Watchlist might only need symbol and price
            );
            watchlist.addStock(stock);
        }
    }
}


