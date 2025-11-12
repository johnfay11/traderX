package finos.traderx.tradeservice.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TradeResponseTest {

    @Test
    void success_shouldCreateSuccessResponse_whenValidId() {
        String id = "trade-123";

        TradeResponse response = TradeResponse.success(id);

        assertTrue(response.isSuccess());
        assertEquals(id, response.getId());
        assertNull(response.getErrorMessage());
    }

    @Test
    void success_shouldCreateSuccessResponse_whenNullId() {
        TradeResponse response = TradeResponse.success(null);

        assertTrue(response.isSuccess());
        assertNull(response.getId());
        assertNull(response.getErrorMessage());
    }

    @Test
    void success_shouldCreateSuccessResponse_whenEmptyStringId() {
        TradeResponse response = TradeResponse.success("");

        assertTrue(response.isSuccess());
        assertEquals("", response.getId());
        assertNull(response.getErrorMessage());
    }

    @Test
    void error_shouldCreateErrorResponse_whenValidMessage() {
        String errorMessage = "Invalid trade order";

        TradeResponse response = TradeResponse.error(errorMessage);

        assertFalse(response.isSuccess());
        assertEquals(errorMessage, response.getErrorMessage());
        assertNull(response.getId());
    }

    @Test
    void error_shouldCreateErrorResponse_whenNullMessage() {
        TradeResponse response = TradeResponse.error(null);

        assertFalse(response.isSuccess());
        assertNull(response.getErrorMessage());
        assertNull(response.getId());
    }

    @Test
    void error_shouldCreateErrorResponse_whenEmptyStringMessage() {
        TradeResponse response = TradeResponse.error("");

        assertFalse(response.isSuccess());
        assertEquals("", response.getErrorMessage());
        assertNull(response.getId());
    }

    @Test
    void setId_shouldSetId_whenValidValue() {
        TradeResponse response = new TradeResponse();
        response.setId("trade-456");

        assertEquals("trade-456", response.getId());
    }

    @Test
    void setId_shouldSetId_whenNull() {
        TradeResponse response = new TradeResponse();
        response.setId(null);

        assertNull(response.getId());
    }

    @Test
    void setSuccess_shouldSetSuccess_whenTrue() {
        TradeResponse response = new TradeResponse();
        response.setSuccess(true);

        assertTrue(response.isSuccess());
    }

    @Test
    void setSuccess_shouldSetSuccess_whenFalse() {
        TradeResponse response = new TradeResponse();
        response.setSuccess(false);

        assertFalse(response.isSuccess());
    }

    @Test
    void setErrorMessage_shouldSetErrorMessage_whenValidValue() {
        TradeResponse response = new TradeResponse();
        response.setErrorMessage("Error occurred");

        assertEquals("Error occurred", response.getErrorMessage());
    }

    @Test
    void setErrorMessage_shouldSetErrorMessage_whenNull() {
        TradeResponse response = new TradeResponse();
        response.setErrorMessage(null);

        assertNull(response.getErrorMessage());
    }

    @Test
    void getId_shouldReturnNull_whenNotSet() {
        TradeResponse response = new TradeResponse();

        assertNull(response.getId());
    }

    @Test
    void isSuccess_shouldReturnFalse_whenNotSet() {
        TradeResponse response = new TradeResponse();

        assertFalse(response.isSuccess());
    }

    @Test
    void getErrorMessage_shouldReturnNull_whenNotSet() {
        TradeResponse response = new TradeResponse();

        assertNull(response.getErrorMessage());
    }

    @Test
    void success_shouldCreateSuccessResponse_whenLongId() {
        String longId = "a".repeat(1000);

        TradeResponse response = TradeResponse.success(longId);

        assertTrue(response.isSuccess());
        assertEquals(longId, response.getId());
    }

    @Test
    void error_shouldCreateErrorResponse_whenLongMessage() {
        String longMessage = "Error: " + "x".repeat(1000);

        TradeResponse response = TradeResponse.error(longMessage);

        assertFalse(response.isSuccess());
        assertEquals(longMessage, response.getErrorMessage());
    }

    @Test
    void setters_shouldAllowOverwritingValues_whenCalledMultipleTimes() {
        TradeResponse response = new TradeResponse();
        response.setId("id1");
        response.setId("id2");
        response.setSuccess(true);
        response.setSuccess(false);
        response.setErrorMessage("error1");
        response.setErrorMessage("error2");

        assertEquals("id2", response.getId());
        assertFalse(response.isSuccess());
        assertEquals("error2", response.getErrorMessage());
    }

    @Test
    void success_shouldCreateSuccessResponse_whenSpecialCharactersInId() {
        String specialId = "trade-!@#$%^&*()_+-={}[]|:;<>?,./";

        TradeResponse response = TradeResponse.success(specialId);

        assertTrue(response.isSuccess());
        assertEquals(specialId, response.getId());
    }

    @Test
    void error_shouldCreateErrorResponse_whenSpecialCharactersInMessage() {
        String specialMessage = "Error: !@#$%^&*()_+-={}[]|:;<>?,./";

        TradeResponse response = TradeResponse.error(specialMessage);

        assertFalse(response.isSuccess());
        assertEquals(specialMessage, response.getErrorMessage());
    }
}
