package finos.traderx.tradeprocessor;

import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TradeProcessorApplicationTest {

    @Test
    void contextLoads() {
        assertDoesNotThrow(() -> {
        });
    }

    @Test
    void shouldHaveMainMethod() throws NoSuchMethodException {
        assertNotNull(TradeProcessorApplication.class.getMethod("main", String[].class));
    }

    @Test
    void shouldBeAnnotatedWithSpringBootApplication() {
        assertTrue(TradeProcessorApplication.class.isAnnotationPresent(org.springframework.boot.autoconfigure.SpringBootApplication.class));
    }

    @Test
    void shouldHavePublicMainMethod() throws NoSuchMethodException {
        int modifiers = TradeProcessorApplication.class.getMethod("main", String[].class).getModifiers();
        assertTrue(java.lang.reflect.Modifier.isPublic(modifiers));
    }

    @Test
    void shouldHaveStaticMainMethod() throws NoSuchMethodException {
        int modifiers = TradeProcessorApplication.class.getMethod("main", String[].class).getModifiers();
        assertTrue(java.lang.reflect.Modifier.isStatic(modifiers));
    }

    @Test
    void shouldHaveVoidMainMethod() throws NoSuchMethodException {
        Class<?> returnType = TradeProcessorApplication.class.getMethod("main", String[].class).getReturnType();
        assertEquals(void.class, returnType);
    }

    @Test
    void shouldAcceptStringArrayParameter() throws NoSuchMethodException {
        Class<?>[] parameterTypes = TradeProcessorApplication.class.getMethod("main", String[].class).getParameterTypes();
        assertEquals(1, parameterTypes.length);
        assertEquals(String[].class, parameterTypes[0]);
    }

    @Test
    void shouldBePublicClass() {
        int modifiers = TradeProcessorApplication.class.getModifiers();
        assertTrue(java.lang.reflect.Modifier.isPublic(modifiers));
    }

    @Test
    void shouldNotBeAbstractClass() {
        int modifiers = TradeProcessorApplication.class.getModifiers();
        assertFalse(java.lang.reflect.Modifier.isAbstract(modifiers));
    }

    @Test
    void shouldNotBeFinalClass() {
        int modifiers = TradeProcessorApplication.class.getModifiers();
        assertFalse(java.lang.reflect.Modifier.isFinal(modifiers));
    }

    @Test
    void shouldHaveDefaultConstructor() {
        assertDoesNotThrow(() -> {
            TradeProcessorApplication.class.getDeclaredConstructor();
        });
    }

    @Test
    void shouldBeInstantiable() {
        assertDoesNotThrow(() -> {
            new TradeProcessorApplication();
        });
    }
}
