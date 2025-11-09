package finos.traderx.positionservice.controller;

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
    void shouldReturnStringType() {
        String result = docsController.index();

        assertTrue(result instanceof String);
    }

    @Test
    void shouldNotReturnNull() {
        String result = docsController.index();

        assertNotNull(result);
    }

    @Test
    void shouldContainRedirectPrefix() {
        String result = docsController.index();

        assertTrue(result.startsWith("redirect:"));
    }

    @Test
    void shouldContainSwaggerUIPath() {
        String result = docsController.index();

        assertTrue(result.contains("swagger-ui"));
    }
}
