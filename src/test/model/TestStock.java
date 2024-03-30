package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestStock {

    Stock stock1;
    Stock stock2;
    Stock stock3;

    @BeforeEach
    void setup(){
        stock1 = new Stock ("nvda",721.33,703.18,10);
        stock2 = new Stock ("meta",468.11);
        stock3 = new Stock ("amd",156.33,164.18,66);
    }

    @Test
    void testStockWithFourParameters(){

        assertEquals("NVDA", stock1.getSymbol());
        assertEquals(721.33, stock1.getCurrentPrice());
        assertEquals(703.18, stock1.getPurchasePrice());
        assertEquals(10, stock1.getQuantity());
    }

    @Test
    void testStockWithTwoParameters(){

        assertEquals("META", stock2.getSymbol());
        assertEquals(468.11, stock2.getCurrentPrice());
        assertEquals(0, stock2.getPurchasePrice());
        assertEquals(0, stock2.getQuantity());
    }

    @Test
    void testCalculateTotalValue(){

        assertEquals(7213.3, stock1.calculateTotalValue());
        assertEquals(181.5,stock1.calculateGainLoss());

        assertEquals(0, stock2.calculateTotalValue());
        assertEquals(0,stock2.calculateGainLoss());
    }

    @Test
    void testCalculateGainLoss(){

        assertEquals(181.5,stock1.calculateGainLoss());
        assertEquals(-518.1,stock3.calculateGainLoss());
    }

    @Test
    void testUpdateCurrentPrice(){

        stock1.updateCurrentPrice(760.67);
        assertEquals(760.67,stock1.getCurrentPrice());
        assertEquals(7606.7,stock1.calculateTotalValue());
        assertEquals(574.9,stock1.calculateGainLoss());

    }

    @Test
    void testUpdateCurrentPriceWithInvalidValues(){

        stock1.updateCurrentPrice(-50.00);
        assertEquals(721.33, stock1.getCurrentPrice());
    }



    @Test
    void testDecreaseQuantity(){

        stock1.decreaseQuantity(8);
        assertEquals(2,stock1.getQuantity());
        stock1.decreaseQuantity(2);
        assertEquals(0,stock1.getQuantity());
        stock1.decreaseQuantity(1);
        assertEquals(0,stock1.getQuantity());

    }

    @Test
    void testDecreaseQuantityWithNegativeValue(){

        stock1.decreaseQuantity(-8);

        assertEquals(10,stock1.getQuantity());

    }

    @Test
    void testToString() {
        // a stock with values for purchase price and quantity
        String result1 = "<html>Stock Information:"
                + "<br><b>Symbol:</b> NVDA"
                + "<br><b>Current Price:</b> $721.33"
                + "<br><b>Purchase Price:</b> $703.18"
                + "<br><b>Quantity:</b> 10"
                + "<br><b>Total Value:</b> $7213.30"
                + "<br><b>Gain/Loss:</b> $181.50"
                + "</html>";
        assertEquals(result1, stock1.toString());

        // A stock with only values for symbol and current price
        String result2 = "<html>Stock Information:"
                + "<br><b>Symbol:</b> META"
                + "<br><b>Current Price:</b> $468.11"
                + "<br><b>Purchase Price:</b> $0.00"
                + "<br><b>Quantity:</b> 0"
                + "<br><b>Total Value:</b> $0.00"
                + "</html>";
        assertEquals(result2, stock2.toString());
    }

    //handling negative values for stock price (edge cases)
    //precision test for rounding type double numbers


}
