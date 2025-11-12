package finos.traderx.tradeservice.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TradeOrderTest {

    @Test
    void constructor_shouldCreateTradeOrderWithAllFields_whenValidParametersProvided() {
        String id = "trade-123";
        int accountId = 1;
        String security = "AAPL";
        TradeSide side = TradeSide.Buy;
        int quantity = 100;

        TradeOrder tradeOrder = new TradeOrder(id, accountId, security, side, quantity);

        assertEquals(id, tradeOrder.getId());
        assertEquals(accountId, tradeOrder.getAccountId());
        assertEquals(security, tradeOrder.getSecurity());
        assertEquals(side, tradeOrder.getSide());
        assertEquals(quantity, tradeOrder.getQuantity());
    }

    @Test
    void constructor_shouldCreateTradeOrder_whenNullId() {
        TradeOrder tradeOrder = new TradeOrder(null, 1, "AAPL", TradeSide.Buy, 100);

        assertNull(tradeOrder.getId());
        assertEquals(1, tradeOrder.getAccountId());
    }

    @Test
    void constructor_shouldCreateTradeOrder_whenNullSecurity() {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, null, TradeSide.Buy, 100);

        assertNull(tradeOrder.getSecurity());
    }

    @Test
    void constructor_shouldCreateTradeOrder_whenNullSide() {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, "AAPL", null, 100);

        assertNull(tradeOrder.getSide());
    }

    @Test
    void constructor_shouldCreateTradeOrder_whenZeroQuantity() {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 0);

        assertEquals(0, tradeOrder.getQuantity());
    }

    @Test
    void constructor_shouldCreateTradeOrder_whenNegativeQuantity() {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, -100);

        assertEquals(-100, tradeOrder.getQuantity());
    }

    @Test
    void constructor_shouldCreateTradeOrder_whenZeroAccountId() {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 0, "AAPL", TradeSide.Buy, 100);

        assertEquals(0, tradeOrder.getAccountId());
    }

    @Test
    void constructor_shouldCreateTradeOrder_whenNegativeAccountId() {
        TradeOrder tradeOrder = new TradeOrder("trade-123", -1, "AAPL", TradeSide.Buy, 100);

        assertEquals(-1, tradeOrder.getAccountId());
    }

    @Test
    void defaultConstructor_shouldCreateTradeOrder_withNullFields() {
        TradeOrder tradeOrder = new TradeOrder();

        assertNull(tradeOrder.getId());
        assertNull(tradeOrder.getAccountId());
        assertNull(tradeOrder.getSecurity());
        assertNull(tradeOrder.getSide());
        assertNull(tradeOrder.getQuantity());
        assertNull(tradeOrder.getState());
    }

    @Test
    void getId_shouldReturnId_whenSet() {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 100);

        assertEquals("trade-123", tradeOrder.getId());
    }

    @Test
    void getState_shouldReturnNull_whenNotSet() {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 100);

        assertNull(tradeOrder.getState());
    }

    @Test
    void getAccountId_shouldReturnAccountId_whenSet() {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 42, "AAPL", TradeSide.Buy, 100);

        assertEquals(42, tradeOrder.getAccountId());
    }

    @Test
    void getSecurity_shouldReturnSecurity_whenSet() {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, "MSFT", TradeSide.Buy, 100);

        assertEquals("MSFT", tradeOrder.getSecurity());
    }

    @Test
    void getQuantity_shouldReturnQuantity_whenSet() {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 500);

        assertEquals(500, tradeOrder.getQuantity());
    }

    @Test
    void getSide_shouldReturnBuy_whenBuySet() {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 100);

        assertEquals(TradeSide.Buy, tradeOrder.getSide());
    }

    @Test
    void getSide_shouldReturnSell_whenSellSet() {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Sell, 100);

        assertEquals(TradeSide.Sell, tradeOrder.getSide());
    }

    @Test
    void constructor_shouldCreateTradeOrder_whenEmptyStringId() {
        TradeOrder tradeOrder = new TradeOrder("", 1, "AAPL", TradeSide.Buy, 100);

        assertEquals("", tradeOrder.getId());
    }

    @Test
    void constructor_shouldCreateTradeOrder_whenEmptyStringSecurity() {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, "", TradeSide.Buy, 100);

        assertEquals("", tradeOrder.getSecurity());
    }

    @Test
    void constructor_shouldCreateTradeOrder_whenMaxIntegerQuantity() {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, Integer.MAX_VALUE);

        assertEquals(Integer.MAX_VALUE, tradeOrder.getQuantity());
    }

    @Test
    void constructor_shouldCreateTradeOrder_whenMinIntegerQuantity() {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, Integer.MIN_VALUE);

        assertEquals(Integer.MIN_VALUE, tradeOrder.getQuantity());
    }

    @Test
    void constructor_shouldCreateTradeOrder_whenMaxIntegerAccountId() {
        TradeOrder tradeOrder = new TradeOrder("trade-123", Integer.MAX_VALUE, "AAPL", TradeSide.Buy, 100);

        assertEquals(Integer.MAX_VALUE, tradeOrder.getAccountId());
    }
}
