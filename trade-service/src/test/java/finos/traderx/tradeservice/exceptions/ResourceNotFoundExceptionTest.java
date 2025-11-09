package finos.traderx.tradeservice.exceptions;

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
    void shouldCreateWithNullMessage() {
        ResourceNotFoundException exception = new ResourceNotFoundException(null);
        
        assertNotNull(exception);
        assertNull(exception.getMessage());
    }

    @Test
    void shouldCreateWithEmptyMessage() {
        ResourceNotFoundException exception = new ResourceNotFoundException("");
        
        assertNotNull(exception);
        assertEquals("", exception.getMessage());
    }

    @Test
    void shouldCreateWithLongMessage() {
        String longMessage = "A".repeat(1000);
        ResourceNotFoundException exception = new ResourceNotFoundException(longMessage);
        
        assertEquals(longMessage, exception.getMessage());
    }

    @Test
    void shouldCreateWithSpecialCharacters() {
        ResourceNotFoundException exception = new ResourceNotFoundException("Error: @#$% not found!");
        
        assertEquals("Error: @#$% not found!", exception.getMessage());
    }

    @Test
    void shouldCreateWithUnicode() {
        ResourceNotFoundException exception = new ResourceNotFoundException("资源未找到");
        
        assertEquals("资源未找到", exception.getMessage());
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
    void shouldHaveCorrectClassName() {
        ResourceNotFoundException exception = new ResourceNotFoundException("Test");
        
        assertEquals("ResourceNotFoundException", exception.getClass().getSimpleName());
    }

    @Test
    void shouldBeSerializable() {
        ResourceNotFoundException exception = new ResourceNotFoundException("Test");
        
        assertTrue(exception instanceof java.io.Serializable);
    }

    @Test
    void shouldCreateMultipleInstances() {
        ResourceNotFoundException exception1 = new ResourceNotFoundException("Error 1");
        ResourceNotFoundException exception2 = new ResourceNotFoundException("Error 2");
        
        assertNotNull(exception1);
        assertNotNull(exception2);
        assertNotSame(exception1, exception2);
        assertNotEquals(exception1.getMessage(), exception2.getMessage());
    }

    @Test
    void shouldHaveNotFoundStatus() {
        ResponseStatus annotation = ResourceNotFoundException.class.getAnnotation(ResponseStatus.class);
        
        assertEquals(HttpStatus.NOT_FOUND, annotation.value());
    }
}
