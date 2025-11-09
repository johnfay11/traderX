package finos.traderx.tradeprocessor.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TradeBookingResultTest {

    @Test
    void shouldCreateTradeBookingResult() {
        Trade trade = new Trade();
        trade.setId("TRADE-001");
        
        Position position = new Position();
        position.setAccountId(1);
        position.setSecurity("AAPL");
        
        TradeBookingResult result = new TradeBookingResult(trade, position);
        
        assertNotNull(result);
    }

    @Test
    void shouldGetTrade() {
        Trade trade = new Trade();
        trade.setId("TRADE-001");
        
        Position position = new Position();
        
        TradeBookingResult result = new TradeBookingResult(trade, position);
        
        assertEquals(trade, result.getTrade());
        assertEquals("TRADE-001", result.getTrade().getId());
    }

    @Test
    void shouldGetPosition() {
        Trade trade = new Trade();
        
        Position position = new Position();
        position.setAccountId(1);
        position.setSecurity("AAPL");
        
        TradeBookingResult result = new TradeBookingResult(trade, position);
        
        assertEquals(position, result.getPosition());
        assertEquals(1, result.getPosition().getAccountId());
        assertEquals("AAPL", result.getPosition().getSecurity());
    }

    @Test
    void shouldCreateWithNullTrade() {
        Position position = new Position();
        
        TradeBookingResult result = new TradeBookingResult(null, position);
        
        assertNotNull(result);
        assertNull(result.getTrade());
    }

    @Test
    void shouldCreateWithNullPosition() {
        Trade trade = new Trade();
        
        TradeBookingResult result = new TradeBookingResult(trade, null);
        
        assertNotNull(result);
        assertNull(result.getPosition());
    }

    @Test
    void shouldCreateWithBothNull() {
        TradeBookingResult result = new TradeBookingResult(null, null);
        
        assertNotNull(result);
        assertNull(result.getTrade());
        assertNull(result.getPosition());
    }

    @Test
    void shouldReturnSameTradeInstance() {
        Trade trade = new Trade();
        Position position = new Position();
        
        TradeBookingResult result = new TradeBookingResult(trade, position);
        
        assertSame(trade, result.getTrade());
    }

    @Test
    void shouldReturnSamePositionInstance() {
        Trade trade = new Trade();
        Position position = new Position();
        
        TradeBookingResult result = new TradeBookingResult(trade, position);
        
        assertSame(position, result.getPosition());
    }

    @Test
    void shouldCreateWithCompleteTradeAndPosition() {
        Trade trade = new Trade();
        trade.setId("TRADE-001");
        trade.setAccountId(1);
        trade.setSecurity("AAPL");
        trade.setQuantity(100);
        trade.setSide(TradeSide.Buy);
        trade.setState(TradeState.Settled);
        
        Position position = new Position();
        position.setAccountId(1);
        position.setSecurity("AAPL");
        position.setQuantity(100);
        
        TradeBookingResult result = new TradeBookingResult(trade, position);
        
        assertNotNull(result);
        assertEquals("TRADE-001", result.getTrade().getId());
        assertEquals(100, result.getPosition().getQuantity());
    }
}
