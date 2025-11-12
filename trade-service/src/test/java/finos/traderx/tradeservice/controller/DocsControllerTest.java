package finos.traderx.tradeservice.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DocsControllerTest {

    private DocsController controller;

    @BeforeEach
    void setUp() {
        controller = new DocsController();
    }

    @Test
    void index_shouldReturnRedirectToSwagger() {
        String result = controller.index();

        assertEquals("redirect:swagger-ui.html", result);
    }

    @Test
    void index_shouldReturnString() {
        String result = controller.index();

        assertNotNull(result);
        assertTrue(result instanceof String);
    }

    @Test
    void index_shouldReturnRedirectPrefix() {
        String result = controller.index();

        assertTrue(result.startsWith("redirect:"));
    }

    @Test
    void index_shouldReturnSwaggerUIPath() {
        String result = controller.index();

        assertTrue(result.contains("swagger-ui.html"));
    }

    @Test
    void index_shouldReturnConsistentResult_whenCalledMultipleTimes() {
        String result1 = controller.index();
        String result2 = controller.index();
        String result3 = controller.index();

        assertEquals(result1, result2);
        assertEquals(result2, result3);
    }

    @Test
    void index_shouldNotReturnNull() {
        String result = controller.index();

        assertNotNull(result);
    }

    @Test
    void index_shouldNotReturnEmptyString() {
        String result = controller.index();

        assertFalse(result.isEmpty());
    }

    @Test
    void controller_shouldBeInstantiable() {
        DocsController newController = new DocsController();

        assertNotNull(newController);
    }

    @Test
    void index_shouldReturnExactString() {
        String result = controller.index();

        assertEquals("redirect:swagger-ui.html", result);
    }

    @Test
    void index_shouldNotContainWhitespace() {
        String result = controller.index();

        assertFalse(result.contains(" "));
    }
}
