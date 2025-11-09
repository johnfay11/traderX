package finos.traderx.tradeprocessor.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TradeResponseTest {

    @Test
    void shouldCreateTradeResponse() {
        TradeResponse response = new TradeResponse();
        
        assertNotNull(response);
    }

    @Test
    void shouldSetAndGetId() {
        TradeResponse response = new TradeResponse();
        response.setId("TRADE-001");

        assertEquals("TRADE-001", response.getId());
    }

    @Test
    void shouldSetAndGetSuccess() {
        TradeResponse response = new TradeResponse();
        response.setSuccess(true);

        assertTrue(response.isSuccess());
    }

    @Test
    void shouldSetAndGetErrorMessage() {
        TradeResponse response = new TradeResponse();
        response.setErrorMessage("Error occurred");

        assertEquals("Error occurred", response.getErrorMessage());
    }

    @Test
    void shouldCreateSuccessResponse() {
        TradeResponse response = TradeResponse.success("TRADE-001");

        assertNotNull(response);
        assertTrue(response.isSuccess());
        assertEquals("TRADE-001", response.getId());
        assertNull(response.getErrorMessage());
    }

    @Test
    void shouldCreateErrorResponse() {
        TradeResponse response = TradeResponse.error("Invalid trade");

        assertNotNull(response);
        assertFalse(response.isSuccess());
        assertEquals("Invalid trade", response.getErrorMessage());
        assertNull(response.getId());
    }

    @Test
    void shouldCreateSuccessResponseWithNullId() {
        TradeResponse response = TradeResponse.success(null);

        assertNotNull(response);
        assertTrue(response.isSuccess());
        assertNull(response.getId());
    }

    @Test
    void shouldCreateSuccessResponseWithEmptyId() {
        TradeResponse response = TradeResponse.success("");

        assertNotNull(response);
        assertTrue(response.isSuccess());
        assertEquals("", response.getId());
    }

    @Test
    void shouldCreateErrorResponseWithNullMessage() {
        TradeResponse response = TradeResponse.error(null);

        assertNotNull(response);
        assertFalse(response.isSuccess());
        assertNull(response.getErrorMessage());
    }

    @Test
    void shouldCreateErrorResponseWithEmptyMessage() {
        TradeResponse response = TradeResponse.error("");

        assertNotNull(response);
        assertFalse(response.isSuccess());
        assertEquals("", response.getErrorMessage());
    }

    @Test
    void shouldSetIdToNull() {
        TradeResponse response = new TradeResponse();
        response.setId(null);

        assertNull(response.getId());
    }

    @Test
    void shouldSetIdToEmpty() {
        TradeResponse response = new TradeResponse();
        response.setId("");

        assertEquals("", response.getId());
    }

    @Test
    void shouldSetSuccessToFalse() {
        TradeResponse response = new TradeResponse();
        response.setSuccess(false);

        assertFalse(response.isSuccess());
    }

    @Test
    void shouldSetErrorMessageToNull() {
        TradeResponse response = new TradeResponse();
        response.setErrorMessage(null);

        assertNull(response.getErrorMessage());
    }

    @Test
    void shouldSetErrorMessageToEmpty() {
        TradeResponse response = new TradeResponse();
        response.setErrorMessage("");

        assertEquals("", response.getErrorMessage());
    }

    @Test
    void shouldSetErrorMessageToLongString() {
        String longMessage = "A".repeat(1000);
        TradeResponse response = new TradeResponse();
        response.setErrorMessage(longMessage);

        assertEquals(longMessage, response.getErrorMessage());
    }

    @Test
    void shouldUpdateAllFields() {
        TradeResponse response = new TradeResponse();
        response.setId("TRADE-001");
        response.setSuccess(true);
        response.setErrorMessage(null);

        response.setId("TRADE-002");
        response.setSuccess(false);
        response.setErrorMessage("Error");

        assertEquals("TRADE-002", response.getId());
        assertFalse(response.isSuccess());
        assertEquals("Error", response.getErrorMessage());
    }

    @Test
    void shouldHaveDefaultValues() {
        TradeResponse response = new TradeResponse();

        assertNull(response.getId());
        assertFalse(response.isSuccess());
        assertNull(response.getErrorMessage());
    }
}
