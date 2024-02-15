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
    void testToString(){
        // a stock with values for purchase price and quantity
        String result1 = "Stock Information:"
                + "\n\tSymbol:NVDA"
                + "\n\tCurrent Price: $721.33"
                + "\n\tPurchase Price: $703.18"
                + "\n\tQuantity: 10"
                + "\n\tTotal Value: $7213.30"
                + "\n\tGain/Loss: $181.50";
        assertEquals(result1,stock1.toString());

        // A stock with only values for symbol and current price

        String result2 = "Stock Information:"
                + "\n\tSymbol:META"
                + "\n\tCurrent Price: $468.11"
                + "\n\tPurchase Price: $0.00"
                + "\n\tQuantity: 0"
                + "\n\tTotal Value: $0.00";
        assertEquals(result2,stock2.toString());
    }

    //handling negative values for stock price (edge cases)
    //precision test for rounding type double numbers


}
