package finos.traderx.accountservice.exceptions;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import static org.junit.jupiter.api.Assertions.*;

class ResourceNotFoundExceptionTest {

    @Test
    void shouldCreateExceptionWithMessage() {
        ResourceNotFoundException exception = new ResourceNotFoundException("Resource not found");
        
        assertNotNull(exception);
        assertEquals("Resource not found", exception.getMessage());
    }

    @Test
    void shouldCreateExceptionWithNullMessage() {
        ResourceNotFoundException exception = new ResourceNotFoundException(null);
        
        assertNotNull(exception);
        assertNull(exception.getMessage());
    }

    @Test
    void shouldCreateExceptionWithEmptyMessage() {
        ResourceNotFoundException exception = new ResourceNotFoundException("");
        
        assertNotNull(exception);
        assertEquals("", exception.getMessage());
    }

    @Test
    void shouldCreateExceptionWithLongMessage() {
        String longMessage = "A".repeat(1000);
        ResourceNotFoundException exception = new ResourceNotFoundException(longMessage);
        
        assertNotNull(exception);
        assertEquals(longMessage, exception.getMessage());
    }

    @Test
    void shouldCreateExceptionWithSpecialCharacters() {
        String specialMessage = "Resource @#$%^&*() not found!";
        ResourceNotFoundException exception = new ResourceNotFoundException(specialMessage);
        
        assertNotNull(exception);
        assertEquals(specialMessage, exception.getMessage());
    }

    @Test
    void shouldCreateExceptionWithUnicodeCharacters() {
        String unicodeMessage = "资源未找到";
        ResourceNotFoundException exception = new ResourceNotFoundException(unicodeMessage);
        
        assertNotNull(exception);
        assertEquals(unicodeMessage, exception.getMessage());
    }

    @Test
    void shouldBeRuntimeException() {
        ResourceNotFoundException exception = new ResourceNotFoundException("Test");
        
        assertTrue(exception instanceof RuntimeException);
    }

    @Test
    void shouldHaveResponseStatusAnnotation() {
        ResponseStatus annotation = ResourceNotFoundException.class.getAnnotation(ResponseStatus.class);
        
        assertNotNull(annotation);
        assertEquals(HttpStatus.NOT_FOUND, annotation.value());
    }

    @Test
    void shouldBeThrowable() {
        ResourceNotFoundException exception = new ResourceNotFoundException("Test");
        
        assertThrows(ResourceNotFoundException.class, () -> {
            throw exception;
        });
    }

    @Test
    void shouldPreserveStackTrace() {
        try {
            throw new ResourceNotFoundException("Test exception");
        } catch (ResourceNotFoundException e) {
            assertNotNull(e.getStackTrace());
            assertTrue(e.getStackTrace().length > 0);
        }
    }

    @Test
    void shouldCreateMultipleInstances() {
        ResourceNotFoundException exception1 = new ResourceNotFoundException("Message 1");
        ResourceNotFoundException exception2 = new ResourceNotFoundException("Message 2");
        
        assertNotNull(exception1);
        assertNotNull(exception2);
        assertNotSame(exception1, exception2);
        assertNotEquals(exception1.getMessage(), exception2.getMessage());
    }

    @Test
    void shouldCreateExceptionWithNewlines() {
        String messageWithNewlines = "Line 1\nLine 2\nLine 3";
        ResourceNotFoundException exception = new ResourceNotFoundException(messageWithNewlines);
        
        assertNotNull(exception);
        assertEquals(messageWithNewlines, exception.getMessage());
    }

    @Test
    void shouldCreateExceptionWithTabs() {
        String messageWithTabs = "Column1\tColumn2\tColumn3";
        ResourceNotFoundException exception = new ResourceNotFoundException(messageWithTabs);
        
        assertNotNull(exception);
        assertEquals(messageWithTabs, exception.getMessage());
    }

    @Test
    void shouldCreateExceptionWithWhitespace() {
        String messageWithWhitespace = "  Resource not found  ";
        ResourceNotFoundException exception = new ResourceNotFoundException(messageWithWhitespace);
        
        assertNotNull(exception);
        assertEquals(messageWithWhitespace, exception.getMessage());
    }
}
