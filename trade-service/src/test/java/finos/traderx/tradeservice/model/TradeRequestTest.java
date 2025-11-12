package finos.traderx.tradeservice.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TradeRequestTest {

    @Test
    void setAccountId_shouldSetAccountId_whenValidValue() {
        TradeRequest request = new TradeRequest();
        request.setAccountId(123);

        assertEquals(123, request.getAccountId());
    }

    @Test
    void setAccountId_shouldSetAccountId_whenZero() {
        TradeRequest request = new TradeRequest();
        request.setAccountId(0);

        assertEquals(0, request.getAccountId());
    }

    @Test
    void setAccountId_shouldSetAccountId_whenNegative() {
        TradeRequest request = new TradeRequest();
        request.setAccountId(-1);

        assertEquals(-1, request.getAccountId());
    }

    @Test
    void setAccountId_shouldSetAccountId_whenMaxInteger() {
        TradeRequest request = new TradeRequest();
        request.setAccountId(Integer.MAX_VALUE);

        assertEquals(Integer.MAX_VALUE, request.getAccountId());
    }

    @Test
    void setSecurity_shouldSetSecurity_whenValidValue() {
        TradeRequest request = new TradeRequest();
        request.setSecurity("AAPL");

        assertEquals("AAPL", request.getSecurity());
    }

    @Test
    void setSecurity_shouldSetSecurity_whenNull() {
        TradeRequest request = new TradeRequest();
        request.setSecurity(null);

        assertNull(request.getSecurity());
    }

    @Test
    void setSecurity_shouldSetSecurity_whenEmptyString() {
        TradeRequest request = new TradeRequest();
        request.setSecurity("");

        assertEquals("", request.getSecurity());
    }

    @Test
    void setSecurity_shouldSetSecurity_whenWhitespace() {
        TradeRequest request = new TradeRequest();
        request.setSecurity("   ");

        assertEquals("   ", request.getSecurity());
    }

    @Test
    void setSide_shouldSetSide_whenBuy() {
        TradeRequest request = new TradeRequest();
        request.setSide(TradeSide.Buy);

        assertEquals(TradeSide.Buy, request.getSide());
    }

    @Test
    void setSide_shouldSetSide_whenSell() {
        TradeRequest request = new TradeRequest();
        request.setSide(TradeSide.Sell);

        assertEquals(TradeSide.Sell, request.getSide());
    }

    @Test
    void setSide_shouldSetSide_whenNull() {
        TradeRequest request = new TradeRequest();
        request.setSide(null);

        assertNull(request.getSide());
    }

    @Test
    void setQuantity_shouldSetQuantity_whenValidValue() {
        TradeRequest request = new TradeRequest();
        request.setQuantity(100);

        assertEquals(100, request.getQuantity());
    }

    @Test
    void setQuantity_shouldSetQuantity_whenNull() {
        TradeRequest request = new TradeRequest();
        request.setQuantity(null);

        assertNull(request.getQuantity());
    }

    @Test
    void setQuantity_shouldSetQuantity_whenZero() {
        TradeRequest request = new TradeRequest();
        request.setQuantity(0);

        assertEquals(0, request.getQuantity());
    }

    @Test
    void setQuantity_shouldSetQuantity_whenNegative() {
        TradeRequest request = new TradeRequest();
        request.setQuantity(-100);

        assertEquals(-100, request.getQuantity());
    }

    @Test
    void setQuantity_shouldSetQuantity_whenMaxInteger() {
        TradeRequest request = new TradeRequest();
        request.setQuantity(Integer.MAX_VALUE);

        assertEquals(Integer.MAX_VALUE, request.getQuantity());
    }

    @Test
    void getAccountId_shouldReturnDefaultValue_whenNotSet() {
        TradeRequest request = new TradeRequest();

        assertEquals(0, request.getAccountId());
    }

    @Test
    void getSecurity_shouldReturnNull_whenNotSet() {
        TradeRequest request = new TradeRequest();

        assertNull(request.getSecurity());
    }

    @Test
    void getSide_shouldReturnNull_whenNotSet() {
        TradeRequest request = new TradeRequest();

        assertNull(request.getSide());
    }

    @Test
    void getQuantity_shouldReturnNull_whenNotSet() {
        TradeRequest request = new TradeRequest();

        assertNull(request.getQuantity());
    }

    @Test
    void setters_shouldAllowChainedCalls_whenSettingMultipleFields() {
        TradeRequest request = new TradeRequest();
        request.setAccountId(1);
        request.setSecurity("MSFT");
        request.setSide(TradeSide.Buy);
        request.setQuantity(50);

        assertEquals(1, request.getAccountId());
        assertEquals("MSFT", request.getSecurity());
        assertEquals(TradeSide.Buy, request.getSide());
        assertEquals(50, request.getQuantity());
    }

    @Test
    void setSecurity_shouldSetSecurity_whenSpecialCharacters() {
        TradeRequest request = new TradeRequest();
        request.setSecurity("BRK.A");

        assertEquals("BRK.A", request.getSecurity());
    }

    @Test
    void setSecurity_shouldSetSecurity_whenLongString() {
        TradeRequest request = new TradeRequest();
        String longSecurity = "A".repeat(1000);
        request.setSecurity(longSecurity);

        assertEquals(longSecurity, request.getSecurity());
    }
}
