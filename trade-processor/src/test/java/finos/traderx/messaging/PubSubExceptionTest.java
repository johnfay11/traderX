package finos.traderx.messaging;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PubSubExceptionTest {

    @Test
    void shouldCreateExceptionWithMessage() {
        PubSubException exception = new PubSubException("Error message");
        
        assertNotNull(exception);
        assertEquals("Error message", exception.getMessage());
    }

    @Test
    void shouldCreateExceptionWithMessageAndCause() {
        Throwable cause = new RuntimeException("Cause");
        PubSubException exception = new PubSubException("Error message", cause);
        
        assertNotNull(exception);
        assertEquals("Error message", exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    void shouldCreateExceptionWithCause() {
        Throwable cause = new RuntimeException("Cause");
        PubSubException exception = new PubSubException(cause);
        
        assertNotNull(exception);
        assertEquals(cause, exception.getCause());
    }

    @Test
    void shouldCreateExceptionWithNullMessage() {
        PubSubException exception = new PubSubException((String) null);
        
        assertNotNull(exception);
        assertNull(exception.getMessage());
    }

    @Test
    void shouldCreateExceptionWithEmptyMessage() {
        PubSubException exception = new PubSubException("");
        
        assertNotNull(exception);
        assertEquals("", exception.getMessage());
    }

    @Test
    void shouldCreateExceptionWithLongMessage() {
        String longMessage = "A".repeat(1000);
        PubSubException exception = new PubSubException(longMessage);
        
        assertNotNull(exception);
        assertEquals(longMessage, exception.getMessage());
    }

    @Test
    void shouldCreateExceptionWithNullCause() {
        PubSubException exception = new PubSubException((Throwable) null);
        
        assertNotNull(exception);
        assertNull(exception.getCause());
    }

    @Test
    void shouldCreateExceptionWithMessageAndNullCause() {
        PubSubException exception = new PubSubException("Error message", null);
        
        assertNotNull(exception);
        assertEquals("Error message", exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void shouldBeInstanceOfException() {
        PubSubException exception = new PubSubException("Error");
        
        assertTrue(exception instanceof Exception);
    }

    @Test
    void shouldBeThrowable() {
        PubSubException exception = new PubSubException("Error");
        
        assertThrows(PubSubException.class, () -> {
            throw exception;
        });
    }

    @Test
    void shouldPreserveStackTrace() {
        PubSubException exception = new PubSubException("Error");
        
        assertNotNull(exception.getStackTrace());
        assertTrue(exception.getStackTrace().length > 0);
    }

    @Test
    void shouldChainExceptions() {
        Throwable rootCause = new IllegalArgumentException("Root cause");
        Throwable intermediateCause = new RuntimeException("Intermediate", rootCause);
        PubSubException exception = new PubSubException("Top level", intermediateCause);
        
        assertEquals(intermediateCause, exception.getCause());
        assertEquals(rootCause, exception.getCause().getCause());
    }

    @Test
    void shouldCreateExceptionWithSpecialCharacters() {
        PubSubException exception = new PubSubException("Error: @#$%^&*()");
        
        assertNotNull(exception);
        assertEquals("Error: @#$%^&*()", exception.getMessage());
    }

    @Test
    void shouldCreateExceptionWithUnicode() {
        PubSubException exception = new PubSubException("Error: 你好世界");
        
        assertNotNull(exception);
        assertEquals("Error: 你好世界", exception.getMessage());
    }
}
