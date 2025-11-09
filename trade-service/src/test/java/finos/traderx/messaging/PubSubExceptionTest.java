package finos.traderx.messaging;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PubSubExceptionTest {

    @Test
    void shouldCreateExceptionWithMessage() {
        PubSubException exception = new PubSubException("Connection failed");
        
        assertNotNull(exception);
        assertEquals("Connection failed", exception.getMessage());
    }

    @Test
    void shouldCreateExceptionWithMessageAndCause() {
        Throwable cause = new RuntimeException("Root cause");
        PubSubException exception = new PubSubException("Connection failed", cause);
        
        assertNotNull(exception);
        assertEquals("Connection failed", exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    void shouldCreateExceptionWithCause() {
        Throwable cause = new RuntimeException("Root cause");
        PubSubException exception = new PubSubException(cause);
        
        assertNotNull(exception);
        assertEquals(cause, exception.getCause());
    }

    @Test
    void shouldBeException() {
        PubSubException exception = new PubSubException("Test");
        
        assertTrue(exception instanceof Exception);
    }

    @Test
    void shouldCreateWithNullMessage() {
        PubSubException exception = new PubSubException((String) null);
        
        assertNotNull(exception);
        assertNull(exception.getMessage());
    }

    @Test
    void shouldCreateWithEmptyMessage() {
        PubSubException exception = new PubSubException("");
        
        assertNotNull(exception);
        assertEquals("", exception.getMessage());
    }

    @Test
    void shouldCreateWithNullCause() {
        PubSubException exception = new PubSubException("Message", null);
        
        assertNotNull(exception);
        assertNull(exception.getCause());
    }

    @Test
    void shouldCreateWithLongMessage() {
        String longMessage = "A".repeat(1000);
        PubSubException exception = new PubSubException(longMessage);
        
        assertEquals(longMessage, exception.getMessage());
    }

    @Test
    void shouldCreateWithSpecialCharacters() {
        PubSubException exception = new PubSubException("Error: @#$% connection!");
        
        assertEquals("Error: @#$% connection!", exception.getMessage());
    }

    @Test
    void shouldCreateWithUnicode() {
        PubSubException exception = new PubSubException("连接失败");
        
        assertEquals("连接失败", exception.getMessage());
    }

    @Test
    void shouldPreserveStackTrace() {
        try {
            throw new PubSubException("Test exception");
        } catch (PubSubException e) {
            assertNotNull(e.getStackTrace());
            assertTrue(e.getStackTrace().length > 0);
        }
    }

    @Test
    void shouldChainExceptions() {
        Throwable rootCause = new IllegalArgumentException("Invalid argument");
        Throwable cause = new RuntimeException("Runtime error", rootCause);
        PubSubException exception = new PubSubException("Pub/Sub error", cause);
        
        assertEquals(cause, exception.getCause());
        assertEquals(rootCause, exception.getCause().getCause());
    }

    @Test
    void shouldBeSerializable() {
        PubSubException exception = new PubSubException("Test");
        
        assertTrue(exception instanceof java.io.Serializable);
    }

    @Test
    void shouldCreateMultipleInstances() {
        PubSubException exception1 = new PubSubException("Error 1");
        PubSubException exception2 = new PubSubException("Error 2");
        
        assertNotNull(exception1);
        assertNotNull(exception2);
        assertNotSame(exception1, exception2);
    }
}
