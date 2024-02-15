package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestPortfolio {

    Portfolio myPortfolio;
    Stock stock1;

    @BeforeEach
    void setup(){

        myPortfolio = new Portfolio();
        stock1 = new Stock("AMD",175.22,152.18,5);
    }

    double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    // how to properly check whether the portfolio is just empty
    @Test
    void testPortfolio(){

        assertEquals(0,myPortfolio.calculateTotalValue());
        assertEquals(0, myPortfolio.calculatePortfolioGainLoss());

    }

    @Test
    void addStockOneTime(){

        myPortfolio.addStock(stock1);

        assertEquals(876.1,myPortfolio.calculateTotalValue());
        assertEquals(115.2,myPortfolio.calculatePortfolioGainLoss());
    }

    @Test
    void addStockMultipleTimes(){
        myPortfolio.addStock(stock1);
        Stock stock2 = new Stock("AAPL",188.85,167.34,7);
        myPortfolio.addStock(stock2);

        assertEquals(2198.05,myPortfolio.calculateTotalValue());
        assertEquals(265.77,myPortfolio.calculatePortfolioGainLoss());

    }

    @Test
    void removeStock(){

        myPortfolio.addStock(stock1);
        myPortfolio.removeStock("AMD", 3);

        assertEquals(2, myPortfolio.getStock("AMD").getQuantity());

        myPortfolio.removeStock("AMD", 2);

        assertNull(myPortfolio.getStock("AMD"));
    }

    @Test
    void testRemoveStockNotInPortfolio() {

        int initialSize = myPortfolio.getNumberOfStocks();
        myPortfolio.removeStock("GOOG", 1);

        assertEquals(initialSize, myPortfolio.getNumberOfStocks());
    }

    @Test
    void testRemoveStockInvalidQuantity() {

        Stock stock = new Stock("AAPL", 150.00, 145.00, 10);
        myPortfolio.addStock(stock);
        myPortfolio.removeStock("AAPL", -5);
        myPortfolio.removeStock("AAPL", 15);

        assertEquals(10, stock.getQuantity());
    }



    @Test
    void testUpdateStockPrice(){

        myPortfolio.addStock(stock1);
        myPortfolio.updateStockPrice("AMD", 200);

        assertEquals(200, myPortfolio.getStock("AMD").getCurrentPrice());

    }

    @Test
    void testUpdateStockPriceNotInPortfolio() {

        myPortfolio.updateStockPrice("JPM", 2000.00);

        assertNull(myPortfolio.getStock("JPM"));
    }


    @Test
    void testCalculateTotalValueSingleStock() {

        myPortfolio.addStock(stock1);
        double expectedValue = 175.22 * 5;

        assertEquals(expectedValue, myPortfolio.calculateTotalValue());
    }

    @Test
    void testCalculateTotalValueMultipleStocks() {
        Stock stock2 = new Stock("MSFT", 250.00, 240.00, 4);
        myPortfolio.addStock(stock1);
        myPortfolio.addStock(stock2);
        double expectedValue = (175.22 * 5) + (250.00 * 4);
        assertEquals(expectedValue, myPortfolio.calculateTotalValue());
    }



    @Test
    void testCalculatePortfolioGainLoss(){

        Stock stock2 = new Stock("AAPL", 188.85, 167.34, 7);
        myPortfolio.addStock(stock1);
        myPortfolio.addStock(stock2);
        double expectedGainLoss = round(((175.22 - 152.18) * 5) + ((188.85 - 167.34) * 7));

        assertEquals(expectedGainLoss, myPortfolio.calculatePortfolioGainLoss());
    }

    @Test
    void testListAllStocks(){

        myPortfolio.addStock(stock1);
        String allStocks = myPortfolio.listAllStocks();

        assertTrue(allStocks.contains("AMD"));

    }

    @Test
    void testGetStockSummary(){

        myPortfolio.addStock(stock1);
        String summary = myPortfolio.getStockSummary("AMD");
        assertTrue(summary.contains("AMD") && summary.contains("175.22"));
    }

    @Test
    void testGetStockSummaryNonExistent() {

        String expectedMessage = "Stock not found in the portfolio.";

        assertEquals(expectedMessage, myPortfolio.getStockSummary("JPM"));
    }


}
