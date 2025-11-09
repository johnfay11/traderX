package finos.traderx.tradeprocessor.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TradeSideTest {

    @Test
    void shouldHaveBuyValue() {
        TradeSide side = TradeSide.Buy;
        
        assertNotNull(side);
        assertEquals("Buy", side.name());
    }

    @Test
    void shouldHaveSellValue() {
        TradeSide side = TradeSide.Sell;
        
        assertNotNull(side);
        assertEquals("Sell", side.name());
    }

    @Test
    void shouldHaveTwoValues() {
        TradeSide[] values = TradeSide.values();
        
        assertEquals(2, values.length);
    }

    @Test
    void shouldContainBuy() {
        TradeSide[] values = TradeSide.values();
        
        boolean containsBuy = false;
        for (TradeSide side : values) {
            if (side == TradeSide.Buy) {
                containsBuy = true;
                break;
            }
        }
        assertTrue(containsBuy);
    }

    @Test
    void shouldContainSell() {
        TradeSide[] values = TradeSide.values();
        
        boolean containsSell = false;
        for (TradeSide side : values) {
            if (side == TradeSide.Sell) {
                containsSell = true;
                break;
            }
        }
        assertTrue(containsSell);
    }

    @Test
    void shouldConvertFromString() {
        TradeSide buy = TradeSide.valueOf("Buy");
        TradeSide sell = TradeSide.valueOf("Sell");
        
        assertEquals(TradeSide.Buy, buy);
        assertEquals(TradeSide.Sell, sell);
    }

    @Test
    void shouldThrowExceptionForInvalidValue() {
        assertThrows(IllegalArgumentException.class, () -> {
            TradeSide.valueOf("Invalid");
        });
    }

    @Test
    void shouldBeComparable() {
        TradeSide buy = TradeSide.Buy;
        TradeSide sell = TradeSide.Sell;
        
        assertNotEquals(buy, sell);
    }

    @Test
    void shouldBeEqual() {
        TradeSide buy1 = TradeSide.Buy;
        TradeSide buy2 = TradeSide.Buy;
        
        assertEquals(buy1, buy2);
        assertSame(buy1, buy2);
    }

    @Test
    void shouldHaveConsistentOrdinal() {
        assertEquals(0, TradeSide.Buy.ordinal());
        assertEquals(1, TradeSide.Sell.ordinal());
    }
}
