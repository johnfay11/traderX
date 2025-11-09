package finos.traderx.tradeservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TradeServiceApplicationTest {

    @Test
    void contextLoads() {
        assertDoesNotThrow(() -> {
        });
    }

    @Test
    void shouldHaveMainMethod() throws NoSuchMethodException {
        assertNotNull(TradeServiceApplication.class.getMethod("main", String[].class));
    }

    @Test
    void shouldBeAnnotatedWithSpringBootApplication() {
        assertTrue(TradeServiceApplication.class.isAnnotationPresent(org.springframework.boot.autoconfigure.SpringBootApplication.class));
    }

    @Test
    void shouldHavePublicMainMethod() throws NoSuchMethodException {
        int modifiers = TradeServiceApplication.class.getMethod("main", String[].class).getModifiers();
        assertTrue(java.lang.reflect.Modifier.isPublic(modifiers));
    }

    @Test
    void shouldHaveStaticMainMethod() throws NoSuchMethodException {
        int modifiers = TradeServiceApplication.class.getMethod("main", String[].class).getModifiers();
        assertTrue(java.lang.reflect.Modifier.isStatic(modifiers));
    }

    @Test
    void shouldHaveVoidMainMethod() throws NoSuchMethodException {
        Class<?> returnType = TradeServiceApplication.class.getMethod("main", String[].class).getReturnType();
        assertEquals(void.class, returnType);
    }

    @Test
    void shouldAcceptStringArrayParameter() throws NoSuchMethodException {
        Class<?>[] parameterTypes = TradeServiceApplication.class.getMethod("main", String[].class).getParameterTypes();
        assertEquals(1, parameterTypes.length);
        assertEquals(String[].class, parameterTypes[0]);
    }

    @Test
    void shouldBePublicClass() {
        int modifiers = TradeServiceApplication.class.getModifiers();
        assertTrue(java.lang.reflect.Modifier.isPublic(modifiers));
    }

    @Test
    void shouldNotBeAbstractClass() {
        int modifiers = TradeServiceApplication.class.getModifiers();
        assertFalse(java.lang.reflect.Modifier.isAbstract(modifiers));
    }

    @Test
    void shouldNotBeFinalClass() {
        int modifiers = TradeServiceApplication.class.getModifiers();
        assertFalse(java.lang.reflect.Modifier.isFinal(modifiers));
    }

    @Test
    void shouldHaveDefaultConstructor() {
        assertDoesNotThrow(() -> {
            TradeServiceApplication.class.getDeclaredConstructor();
        });
    }

    @Test
    void shouldBeInstantiable() {
        assertDoesNotThrow(() -> {
            new TradeServiceApplication();
        });
    }
}
