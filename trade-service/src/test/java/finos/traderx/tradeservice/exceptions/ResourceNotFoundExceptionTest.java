package finos.traderx.tradeservice.exceptions;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import static org.junit.jupiter.api.Assertions.*;

class ResourceNotFoundExceptionTest {

    @Test
    void constructor_shouldCreateException_whenValidMessage() {
        String message = "Resource not found";

        ResourceNotFoundException exception = new ResourceNotFoundException(message);

        assertEquals(message, exception.getMessage());
    }

    @Test
    void constructor_shouldCreateException_whenNullMessage() {
        ResourceNotFoundException exception = new ResourceNotFoundException(null);

        assertNull(exception.getMessage());
    }

    @Test
    void constructor_shouldCreateException_whenEmptyMessage() {
        ResourceNotFoundException exception = new ResourceNotFoundException("");

        assertEquals("", exception.getMessage());
    }

    @Test
    void constructor_shouldCreateException_whenLongMessage() {
        String longMessage = "Error: " + "x".repeat(1000);

        ResourceNotFoundException exception = new ResourceNotFoundException(longMessage);

        assertEquals(longMessage, exception.getMessage());
    }

    @Test
    void constructor_shouldCreateException_whenSpecialCharactersInMessage() {
        String specialMessage = "Resource !@#$%^&*() not found";

        ResourceNotFoundException exception = new ResourceNotFoundException(specialMessage);

        assertEquals(specialMessage, exception.getMessage());
    }

    @Test
    void exception_shouldBeRuntimeException() {
        ResourceNotFoundException exception = new ResourceNotFoundException("Test");

        assertTrue(exception instanceof RuntimeException);
    }

    @Test
    void exception_shouldHaveResponseStatusAnnotation() {
        ResponseStatus annotation = ResourceNotFoundException.class.getAnnotation(ResponseStatus.class);

        assertNotNull(annotation);
        assertEquals(HttpStatus.NOT_FOUND, annotation.value());
    }

    @Test
    void getMessage_shouldReturnMessage_whenSet() {
        String message = "Account 123 not found";
        ResourceNotFoundException exception = new ResourceNotFoundException(message);

        assertEquals(message, exception.getMessage());
    }

    @Test
    void constructor_shouldCreateException_whenWhitespaceMessage() {
        String whitespace = "   ";
        ResourceNotFoundException exception = new ResourceNotFoundException(whitespace);

        assertEquals(whitespace, exception.getMessage());
    }

    @Test
    void constructor_shouldCreateException_whenMultilineMessage() {
        String multilineMessage = "Line 1\nLine 2\nLine 3";
        ResourceNotFoundException exception = new ResourceNotFoundException(multilineMessage);

        assertEquals(multilineMessage, exception.getMessage());
    }

    @Test
    void constructor_shouldCreateException_whenUnicodeMessage() {
        String unicodeMessage = "リソースが見つかりません";
        ResourceNotFoundException exception = new ResourceNotFoundException(unicodeMessage);

        assertEquals(unicodeMessage, exception.getMessage());
    }

    @Test
    void exception_shouldBeThrowable() {
        ResourceNotFoundException exception = new ResourceNotFoundException("Test");

        assertThrows(ResourceNotFoundException.class, () -> {
            throw exception;
        });
    }

    @Test
    void getCause_shouldReturnNull_whenNoCause() {
        ResourceNotFoundException exception = new ResourceNotFoundException("Test");

        assertNull(exception.getCause());
    }

    @Test
    void toString_shouldContainMessage_whenSet() {
        String message = "Resource not found";
        ResourceNotFoundException exception = new ResourceNotFoundException(message);

        assertTrue(exception.toString().contains(message));
    }
}
