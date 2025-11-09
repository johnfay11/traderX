package finos.traderx.tradeprocessor.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TradeRequestTest {

    @Test
    void shouldCreateTradeRequest() {
        TradeRequest request = new TradeRequest();
        
        assertNotNull(request);
    }

    @Test
    void shouldSetAndGetAccountId() {
        TradeRequest request = new TradeRequest();
        request.setAccountId(1);

        assertEquals(1, request.getAccountId());
    }

    @Test
    void shouldSetAndGetSecurity() {
        TradeRequest request = new TradeRequest();
        request.setSecurity("AAPL");

        assertEquals("AAPL", request.getSecurity());
    }

    @Test
    void shouldSetAndGetSide() {
        TradeRequest request = new TradeRequest();
        request.setSide(TradeSide.Buy);

        assertEquals(TradeSide.Buy, request.getSide());
    }

    @Test
    void shouldSetAndGetQuantity() {
        TradeRequest request = new TradeRequest();
        request.setQuantity(100);

        assertEquals(100, request.getQuantity());
    }

    @Test
    void shouldSetAccountIdToZero() {
        TradeRequest request = new TradeRequest();
        request.setAccountId(0);

        assertEquals(0, request.getAccountId());
    }

    @Test
    void shouldSetAccountIdToNegative() {
        TradeRequest request = new TradeRequest();
        request.setAccountId(-1);

        assertEquals(-1, request.getAccountId());
    }

    @Test
    void shouldSetSecurityToNull() {
        TradeRequest request = new TradeRequest();
        request.setSecurity(null);

        assertNull(request.getSecurity());
    }

    @Test
    void shouldSetSecurityToEmpty() {
        TradeRequest request = new TradeRequest();
        request.setSecurity("");

        assertEquals("", request.getSecurity());
    }

    @Test
    void shouldSetSideToBuy() {
        TradeRequest request = new TradeRequest();
        request.setSide(TradeSide.Buy);

        assertEquals(TradeSide.Buy, request.getSide());
    }

    @Test
    void shouldSetSideToSell() {
        TradeRequest request = new TradeRequest();
        request.setSide(TradeSide.Sell);

        assertEquals(TradeSide.Sell, request.getSide());
    }

    @Test
    void shouldSetSideToNull() {
        TradeRequest request = new TradeRequest();
        request.setSide(null);

        assertNull(request.getSide());
    }

    @Test
    void shouldSetQuantityToNull() {
        TradeRequest request = new TradeRequest();
        request.setQuantity(null);

        assertNull(request.getQuantity());
    }

    @Test
    void shouldSetQuantityToZero() {
        TradeRequest request = new TradeRequest();
        request.setQuantity(0);

        assertEquals(0, request.getQuantity());
    }

    @Test
    void shouldSetQuantityToNegative() {
        TradeRequest request = new TradeRequest();
        request.setQuantity(-100);

        assertEquals(-100, request.getQuantity());
    }

    @Test
    void shouldSetQuantityToMaxValue() {
        TradeRequest request = new TradeRequest();
        request.setQuantity(Integer.MAX_VALUE);

        assertEquals(Integer.MAX_VALUE, request.getQuantity());
    }

    @Test
    void shouldUpdateAllFields() {
        TradeRequest request = new TradeRequest();
        request.setAccountId(1);
        request.setSecurity("AAPL");
        request.setSide(TradeSide.Buy);
        request.setQuantity(100);

        request.setAccountId(2);
        request.setSecurity("GOOGL");
        request.setSide(TradeSide.Sell);
        request.setQuantity(200);

        assertEquals(2, request.getAccountId());
        assertEquals("GOOGL", request.getSecurity());
        assertEquals(TradeSide.Sell, request.getSide());
        assertEquals(200, request.getQuantity());
    }

    @Test
    void shouldHaveDefaultValues() {
        TradeRequest request = new TradeRequest();

        assertEquals(0, request.getAccountId());
        assertNull(request.getSecurity());
        assertNull(request.getSide());
        assertNull(request.getQuantity());
    }
}
