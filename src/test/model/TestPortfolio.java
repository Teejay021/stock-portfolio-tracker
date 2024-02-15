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
    void testUpdateStockPrice(){

        myPortfolio.addStock(stock1);
        myPortfolio.updateStockPrice("AMD", 200);

        assertEquals(200, myPortfolio.getStock("AMD").getCurrentPrice());

    }

    @Test
    void testCalculateTotalValueSingleStock() {

        myPortfolio.addStock(stock1);
        double expectedValue = 175.22 * 10;

        assertEquals(expectedValue, myPortfolio.calculateTotalValue());
    }

    @Test
    void testCalculateTotalValueMultipleStocks() {
        Stock stock2 = new Stock("MSFT", 250.00, 240.00, 4);
        myPortfolio.addStock(stock1);
        myPortfolio.addStock(stock2);
        double expectedValue = (175.22 * 10) + (250.00 * 4);
        assertEquals(expectedValue, myPortfolio.calculateTotalValue());
    }





    @Test
    void testCalculatePortfolioGainLoss(){

        Stock stock2 = new Stock("AAPL", 188.85, 167.34, 7);
        myPortfolio.addStock(stock1);
        myPortfolio.addStock(stock2);
        double expectedGainLoss = ((175.22 - 152.18) * 5) + ((188.85 - 167.34) * 7);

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

}
