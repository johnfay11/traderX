package finos.traderx.tradeprocessor.model;

import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class TradeTest {

    @Test
    void shouldCreateTrade() {
        Trade trade = new Trade();
        
        assertNotNull(trade);
    }

    @Test
    void shouldSetAndGetId() {
        Trade trade = new Trade();
        trade.setId("TRADE-001");

        assertEquals("TRADE-001", trade.getId());
    }

    @Test
    void shouldSetAndGetAccountId() {
        Trade trade = new Trade();
        trade.setAccountId(1);

        assertEquals(1, trade.getAccountId());
    }

    @Test
    void shouldSetAndGetSecurity() {
        Trade trade = new Trade();
        trade.setSecurity("AAPL");

        assertEquals("AAPL", trade.getSecurity());
    }

    @Test
    void shouldSetAndGetSide() {
        Trade trade = new Trade();
        trade.setSide(TradeSide.Buy);

        assertEquals(TradeSide.Buy, trade.getSide());
    }

    @Test
    void shouldSetAndGetState() {
        Trade trade = new Trade();
        trade.setState(TradeState.Settled);

        assertEquals(TradeState.Settled, trade.getState());
    }

    @Test
    void shouldSetAndGetQuantity() {
        Trade trade = new Trade();
        trade.setQuantity(100);

        assertEquals(100, trade.getQuantity());
    }

    @Test
    void shouldSetAndGetUpdated() {
        Trade trade = new Trade();
        Date date = new Date();
        trade.setUpdated(date);

        assertEquals(date, trade.getUpdated());
    }

    @Test
    void shouldSetAndGetCreated() {
        Trade trade = new Trade();
        Date date = new Date();
        trade.setCreated(date);

        assertEquals(date, trade.getCreated());
    }

    @Test
    void shouldHaveDefaultStateValue() {
        Trade trade = new Trade();

        assertEquals(TradeState.New, trade.getState());
    }

    @Test
    void shouldSetIdToNull() {
        Trade trade = new Trade();
        trade.setId(null);

        assertNull(trade.getId());
    }

    @Test
    void shouldSetIdToEmpty() {
        Trade trade = new Trade();
        trade.setId("");

        assertEquals("", trade.getId());
    }

    @Test
    void shouldSetIdToLongString() {
        String longId = "A".repeat(100);
        Trade trade = new Trade();
        trade.setId(longId);

        assertEquals(longId, trade.getId());
    }

    @Test
    void shouldSetAccountIdToNull() {
        Trade trade = new Trade();
        trade.setAccountId(null);

        assertNull(trade.getAccountId());
    }

    @Test
    void shouldSetAccountIdToZero() {
        Trade trade = new Trade();
        trade.setAccountId(0);

        assertEquals(0, trade.getAccountId());
    }

    @Test
    void shouldSetAccountIdToNegative() {
        Trade trade = new Trade();
        trade.setAccountId(-1);

        assertEquals(-1, trade.getAccountId());
    }

    @Test
    void shouldSetSecurityToNull() {
        Trade trade = new Trade();
        trade.setSecurity(null);

        assertNull(trade.getSecurity());
    }

    @Test
    void shouldSetSecurityToEmpty() {
        Trade trade = new Trade();
        trade.setSecurity("");

        assertEquals("", trade.getSecurity());
    }

    @Test
    void shouldSetSideToNull() {
        Trade trade = new Trade();
        trade.setSide(null);

        assertNull(trade.getSide());
    }

    @Test
    void shouldSetSideToBuy() {
        Trade trade = new Trade();
        trade.setSide(TradeSide.Buy);

        assertEquals(TradeSide.Buy, trade.getSide());
    }

    @Test
    void shouldSetSideToSell() {
        Trade trade = new Trade();
        trade.setSide(TradeSide.Sell);

        assertEquals(TradeSide.Sell, trade.getSide());
    }

    @Test
    void shouldSetStateToNull() {
        Trade trade = new Trade();
        trade.setState(null);

        assertNull(trade.getState());
    }

    @Test
    void shouldSetStateToNew() {
        Trade trade = new Trade();
        trade.setState(TradeState.New);

        assertEquals(TradeState.New, trade.getState());
    }

    @Test
    void shouldSetStateToProcessing() {
        Trade trade = new Trade();
        trade.setState(TradeState.Processing);

        assertEquals(TradeState.Processing, trade.getState());
    }

    @Test
    void shouldSetStateToSettled() {
        Trade trade = new Trade();
        trade.setState(TradeState.Settled);

        assertEquals(TradeState.Settled, trade.getState());
    }

    @Test
    void shouldSetStateToCancelled() {
        Trade trade = new Trade();
        trade.setState(TradeState.Cancelled);

        assertEquals(TradeState.Cancelled, trade.getState());
    }

    @Test
    void shouldSetQuantityToNull() {
        Trade trade = new Trade();
        trade.setQuantity(null);

        assertNull(trade.getQuantity());
    }

    @Test
    void shouldSetQuantityToZero() {
        Trade trade = new Trade();
        trade.setQuantity(0);

        assertEquals(0, trade.getQuantity());
    }

    @Test
    void shouldSetQuantityToNegative() {
        Trade trade = new Trade();
        trade.setQuantity(-100);

        assertEquals(-100, trade.getQuantity());
    }

    @Test
    void shouldSetUpdatedToNull() {
        Trade trade = new Trade();
        trade.setUpdated(null);

        assertNull(trade.getUpdated());
    }

    @Test
    void shouldSetCreatedToNull() {
        Trade trade = new Trade();
        trade.setCreated(null);

        assertNull(trade.getCreated());
    }

    @Test
    void shouldUpdateAllFields() {
        Trade trade = new Trade();
        trade.setId("TRADE-001");
        trade.setAccountId(1);
        trade.setSecurity("AAPL");
        trade.setSide(TradeSide.Buy);
        trade.setState(TradeState.New);
        trade.setQuantity(100);
        Date created = new Date();
        trade.setCreated(created);
        Date updated = new Date();
        trade.setUpdated(updated);

        trade.setId("TRADE-002");
        trade.setAccountId(2);
        trade.setSecurity("GOOGL");
        trade.setSide(TradeSide.Sell);
        trade.setState(TradeState.Settled);
        trade.setQuantity(200);
        Date newCreated = new Date();
        trade.setCreated(newCreated);
        Date newUpdated = new Date();
        trade.setUpdated(newUpdated);

        assertEquals("TRADE-002", trade.getId());
        assertEquals(2, trade.getAccountId());
        assertEquals("GOOGL", trade.getSecurity());
        assertEquals(TradeSide.Sell, trade.getSide());
        assertEquals(TradeState.Settled, trade.getState());
        assertEquals(200, trade.getQuantity());
        assertEquals(newCreated, trade.getCreated());
        assertEquals(newUpdated, trade.getUpdated());
    }

    @Test
    void shouldBeSerializable() {
        Trade trade = new Trade();

        assertTrue(trade instanceof java.io.Serializable);
    }
}
