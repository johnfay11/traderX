package finos.traderx.tradeservice.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TradeOrderTest {

    @Test
    void shouldCreateTradeOrderWithDefaultConstructor() {
        TradeOrder order = new TradeOrder();
        
        assertNotNull(order);
    }

    @Test
    void shouldCreateTradeOrderWithParameterizedConstructor() {
        TradeOrder order = new TradeOrder("ORDER-001", 1, "AAPL", TradeSide.Buy, 100);
        
        assertNotNull(order);
        assertEquals("ORDER-001", order.getId());
        assertEquals(1, order.getAccountId());
        assertEquals("AAPL", order.getSecurity());
        assertEquals(TradeSide.Buy, order.getSide());
        assertEquals(100, order.getQuantity());
    }

    @Test
    void shouldGetId() {
        TradeOrder order = new TradeOrder("ORDER-001", 1, "AAPL", TradeSide.Buy, 100);
        
        assertEquals("ORDER-001", order.getId());
    }

    @Test
    void shouldGetState() {
        TradeOrder order = new TradeOrder();
        
        assertNull(order.getState());
    }

    @Test
    void shouldGetAccountId() {
        TradeOrder order = new TradeOrder("ORDER-001", 1, "AAPL", TradeSide.Buy, 100);
        
        assertEquals(1, order.getAccountId());
    }

    @Test
    void shouldGetSecurity() {
        TradeOrder order = new TradeOrder("ORDER-001", 1, "AAPL", TradeSide.Buy, 100);
        
        assertEquals("AAPL", order.getSecurity());
    }

    @Test
    void shouldGetQuantity() {
        TradeOrder order = new TradeOrder("ORDER-001", 1, "AAPL", TradeSide.Buy, 100);
        
        assertEquals(100, order.getQuantity());
    }

    @Test
    void shouldGetSide() {
        TradeOrder order = new TradeOrder("ORDER-001", 1, "AAPL", TradeSide.Buy, 100);
        
        assertEquals(TradeSide.Buy, order.getSide());
    }

    @Test
    void shouldCreateWithBuySide() {
        TradeOrder order = new TradeOrder("ORDER-001", 1, "AAPL", TradeSide.Buy, 100);
        
        assertEquals(TradeSide.Buy, order.getSide());
    }

    @Test
    void shouldCreateWithSellSide() {
        TradeOrder order = new TradeOrder("ORDER-001", 1, "AAPL", TradeSide.Sell, 100);
        
        assertEquals(TradeSide.Sell, order.getSide());
    }

    @Test
    void shouldCreateWithZeroQuantity() {
        TradeOrder order = new TradeOrder("ORDER-001", 1, "AAPL", TradeSide.Buy, 0);
        
        assertEquals(0, order.getQuantity());
    }

    @Test
    void shouldCreateWithNegativeQuantity() {
        TradeOrder order = new TradeOrder("ORDER-001", 1, "AAPL", TradeSide.Sell, -100);
        
        assertEquals(-100, order.getQuantity());
    }

    @Test
    void shouldCreateWithZeroAccountId() {
        TradeOrder order = new TradeOrder("ORDER-001", 0, "AAPL", TradeSide.Buy, 100);
        
        assertEquals(0, order.getAccountId());
    }

    @Test
    void shouldCreateWithNegativeAccountId() {
        TradeOrder order = new TradeOrder("ORDER-001", -1, "AAPL", TradeSide.Buy, 100);
        
        assertEquals(-1, order.getAccountId());
    }

    @Test
    void shouldCreateWithNullId() {
        TradeOrder order = new TradeOrder(null, 1, "AAPL", TradeSide.Buy, 100);
        
        assertNull(order.getId());
    }

    @Test
    void shouldCreateWithEmptyId() {
        TradeOrder order = new TradeOrder("", 1, "AAPL", TradeSide.Buy, 100);
        
        assertEquals("", order.getId());
    }

    @Test
    void shouldCreateWithNullSecurity() {
        TradeOrder order = new TradeOrder("ORDER-001", 1, null, TradeSide.Buy, 100);
        
        assertNull(order.getSecurity());
    }

    @Test
    void shouldCreateWithEmptySecurity() {
        TradeOrder order = new TradeOrder("ORDER-001", 1, "", TradeSide.Buy, 100);
        
        assertEquals("", order.getSecurity());
    }

    @Test
    void shouldCreateWithNullSide() {
        TradeOrder order = new TradeOrder("ORDER-001", 1, "AAPL", null, 100);
        
        assertNull(order.getSide());
    }

    @Test
    void shouldHavePublicIdField() {
        TradeOrder order = new TradeOrder();
        order.id = "ORDER-001";
        
        assertEquals("ORDER-001", order.id);
    }

    @Test
    void shouldSetAndGetAccountId() {
        TradeOrder order = new TradeOrder();
        order.setAccountId(1);

        assertEquals(1, order.getAccountId());
    }

    @Test
    void shouldSetAndGetSecurity() {
        TradeOrder order = new TradeOrder();
        order.setSecurity("AAPL");

        assertEquals("AAPL", order.getSecurity());
    }

    @Test
    void shouldSetAndGetQuantity() {
        TradeOrder order = new TradeOrder();
        order.setQuantity(100);

        assertEquals(100, order.getQuantity());
    }

    @Test
    void shouldSetAndGetSide() {
        TradeOrder order = new TradeOrder();
        order.setSide(TradeSide.Buy);

        assertEquals(TradeSide.Buy, order.getSide());
    }
}
