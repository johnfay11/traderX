package finos.traderx.tradeprocessor.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class DocsControllerTest {

    @InjectMocks
    private DocsController docsController;

    @Test
    void shouldRedirectToSwaggerUI() {
        String result = docsController.index();

        assertNotNull(result);
        assertEquals("redirect:swagger-ui.html", result);
    }

    @Test
    void shouldReturnNonEmptyString() {
        String result = docsController.index();

        assertNotNull(result);
        assertFalse(result.isEmpty());
    }

    @Test
    void shouldStartWithRedirect() {
        String result = docsController.index();

        assertTrue(result.startsWith("redirect:"));
    }

    @Test
    void shouldContainSwaggerUI() {
        String result = docsController.index();

        assertTrue(result.contains("swagger-ui"));
    }

    @Test
    void shouldReturnConsistentResult() {
        String result1 = docsController.index();
        String result2 = docsController.index();

        assertEquals(result1, result2);
    }
}
