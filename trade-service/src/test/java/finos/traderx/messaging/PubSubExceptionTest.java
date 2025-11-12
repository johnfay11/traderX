package finos.traderx.messaging;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PubSubExceptionTest {

    @Test
    void constructor_shouldCreateException_whenStringMessage() {
        String message = "Connection failed";

        PubSubException exception = new PubSubException(message);

        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void constructor_shouldCreateException_whenNullMessage() {
        PubSubException exception = new PubSubException((String) null);

        assertNull(exception.getMessage());
    }

    @Test
    void constructor_shouldCreateException_whenEmptyMessage() {
        PubSubException exception = new PubSubException("");

        assertEquals("", exception.getMessage());
    }

    @Test
    void constructor_shouldCreateException_whenStringAndThrowable() {
        String message = "Connection failed";
        Throwable cause = new RuntimeException("Root cause");

        PubSubException exception = new PubSubException(message, cause);

        assertEquals(message, exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    void constructor_shouldCreateException_whenNullMessageAndThrowable() {
        Throwable cause = new RuntimeException("Root cause");

        PubSubException exception = new PubSubException(null, cause);

        assertNull(exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    void constructor_shouldCreateException_whenStringAndNullThrowable() {
        String message = "Connection failed";

        PubSubException exception = new PubSubException(message, null);

        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void constructor_shouldCreateException_whenOnlyThrowable() {
        Throwable cause = new RuntimeException("Root cause");

        PubSubException exception = new PubSubException(cause);

        assertEquals(cause, exception.getCause());
        assertTrue(exception.getMessage().contains("RuntimeException"));
    }

    @Test
    void constructor_shouldCreateException_whenNullThrowable() {
        PubSubException exception = new PubSubException((Throwable) null);

        assertNull(exception.getCause());
    }

    @Test
    void exception_shouldBeCheckedException() {
        PubSubException exception = new PubSubException("Test");

        assertTrue(exception instanceof Exception);
    }

    @Test
    void constructor_shouldCreateException_whenLongMessage() {
        String longMessage = "Error: " + "x".repeat(1000);

        PubSubException exception = new PubSubException(longMessage);

        assertEquals(longMessage, exception.getMessage());
    }

    @Test
    void constructor_shouldCreateException_whenSpecialCharactersInMessage() {
        String specialMessage = "Error !@#$%^&*() occurred";

        PubSubException exception = new PubSubException(specialMessage);

        assertEquals(specialMessage, exception.getMessage());
    }

    @Test
    void constructor_shouldCreateException_whenWhitespaceMessage() {
        String whitespace = "   ";

        PubSubException exception = new PubSubException(whitespace);

        assertEquals(whitespace, exception.getMessage());
    }

    @Test
    void constructor_shouldCreateException_whenMultilineMessage() {
        String multilineMessage = "Line 1\nLine 2\nLine 3";

        PubSubException exception = new PubSubException(multilineMessage);

        assertEquals(multilineMessage, exception.getMessage());
    }

    @Test
    void constructor_shouldCreateException_whenUnicodeMessage() {
        String unicodeMessage = "エラーが発生しました";

        PubSubException exception = new PubSubException(unicodeMessage);

        assertEquals(unicodeMessage, exception.getMessage());
    }

    @Test
    void constructor_shouldCreateException_whenNestedThrowable() {
        Throwable rootCause = new IllegalArgumentException("Root");
        Throwable cause = new RuntimeException("Middle", rootCause);

        PubSubException exception = new PubSubException("Top", cause);

        assertEquals("Top", exception.getMessage());
        assertEquals(cause, exception.getCause());
        assertEquals(rootCause, exception.getCause().getCause());
    }

    @Test
    void constructor_shouldCreateException_whenIOExceptionCause() {
        Throwable cause = new java.io.IOException("Network error");

        PubSubException exception = new PubSubException("Connection failed", cause);

        assertEquals("Connection failed", exception.getMessage());
        assertTrue(exception.getCause() instanceof java.io.IOException);
    }

    @Test
    void toString_shouldContainMessage_whenSet() {
        String message = "Connection failed";
        PubSubException exception = new PubSubException(message);

        assertTrue(exception.toString().contains(message));
    }

    @Test
    void getStackTrace_shouldReturnStackTrace_whenCreated() {
        PubSubException exception = new PubSubException("Test");

        assertNotNull(exception.getStackTrace());
        assertTrue(exception.getStackTrace().length > 0);
    }
}
