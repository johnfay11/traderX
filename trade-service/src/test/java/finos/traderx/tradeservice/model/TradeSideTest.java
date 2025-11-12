package finos.traderx.tradeservice.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TradeSideTest {

    @Test
    void valueOf_shouldReturnBuy_whenBuyString() {
        TradeSide side = TradeSide.valueOf("Buy");

        assertEquals(TradeSide.Buy, side);
    }

    @Test
    void valueOf_shouldReturnSell_whenSellString() {
        TradeSide side = TradeSide.valueOf("Sell");

        assertEquals(TradeSide.Sell, side);
    }

    @Test
    void valueOf_shouldThrowException_whenInvalidString() {
        assertThrows(IllegalArgumentException.class, () -> {
            TradeSide.valueOf("Invalid");
        });
    }

    @Test
    void valueOf_shouldThrowException_whenNull() {
        assertThrows(NullPointerException.class, () -> {
            TradeSide.valueOf(null);
        });
    }

    @Test
    void valueOf_shouldThrowException_whenLowercase() {
        assertThrows(IllegalArgumentException.class, () -> {
            TradeSide.valueOf("buy");
        });
    }

    @Test
    void valueOf_shouldThrowException_whenUppercase() {
        assertThrows(IllegalArgumentException.class, () -> {
            TradeSide.valueOf("BUY");
        });
    }

    @Test
    void values_shouldReturnAllValues() {
        TradeSide[] values = TradeSide.values();

        assertEquals(2, values.length);
        assertEquals(TradeSide.Buy, values[0]);
        assertEquals(TradeSide.Sell, values[1]);
    }

    @Test
    void name_shouldReturnBuy_whenBuyEnum() {
        assertEquals("Buy", TradeSide.Buy.name());
    }

    @Test
    void name_shouldReturnSell_whenSellEnum() {
        assertEquals("Sell", TradeSide.Sell.name());
    }

    @Test
    void toString_shouldReturnBuy_whenBuyEnum() {
        assertEquals("Buy", TradeSide.Buy.toString());
    }

    @Test
    void toString_shouldReturnSell_whenSellEnum() {
        assertEquals("Sell", TradeSide.Sell.toString());
    }

    @Test
    void ordinal_shouldReturnZero_whenBuyEnum() {
        assertEquals(0, TradeSide.Buy.ordinal());
    }

    @Test
    void ordinal_shouldReturnOne_whenSellEnum() {
        assertEquals(1, TradeSide.Sell.ordinal());
    }

    @Test
    void compareTo_shouldReturnNegative_whenBuyComparedToSell() {
        assertTrue(TradeSide.Buy.compareTo(TradeSide.Sell) < 0);
    }

    @Test
    void compareTo_shouldReturnPositive_whenSellComparedToBuy() {
        assertTrue(TradeSide.Sell.compareTo(TradeSide.Buy) > 0);
    }

    @Test
    void compareTo_shouldReturnZero_whenBuyComparedToBuy() {
        assertEquals(0, TradeSide.Buy.compareTo(TradeSide.Buy));
    }

    @Test
    void equals_shouldReturnTrue_whenSameEnum() {
        assertEquals(TradeSide.Buy, TradeSide.Buy);
        assertEquals(TradeSide.Sell, TradeSide.Sell);
    }

    @Test
    void equals_shouldReturnFalse_whenDifferentEnum() {
        assertNotEquals(TradeSide.Buy, TradeSide.Sell);
    }
}
