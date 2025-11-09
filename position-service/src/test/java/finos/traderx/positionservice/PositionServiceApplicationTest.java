package finos.traderx.positionservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class PositionServiceApplicationTest {

    @Test
    void contextLoads() {
        assertDoesNotThrow(() -> {
        });
    }

    @Test
    void shouldHaveMainMethod() throws NoSuchMethodException {
        assertNotNull(PositionServiceApplication.class.getMethod("main", String[].class));
    }

    @Test
    void shouldBeAnnotatedWithSpringBootApplication() {
        assertTrue(PositionServiceApplication.class.isAnnotationPresent(org.springframework.boot.autoconfigure.SpringBootApplication.class));
    }

    @Test
    void shouldHavePublicMainMethod() throws NoSuchMethodException {
        int modifiers = PositionServiceApplication.class.getMethod("main", String[].class).getModifiers();
        assertTrue(java.lang.reflect.Modifier.isPublic(modifiers));
    }

    @Test
    void shouldHaveStaticMainMethod() throws NoSuchMethodException {
        int modifiers = PositionServiceApplication.class.getMethod("main", String[].class).getModifiers();
        assertTrue(java.lang.reflect.Modifier.isStatic(modifiers));
    }

    @Test
    void shouldHaveVoidMainMethod() throws NoSuchMethodException {
        Class<?> returnType = PositionServiceApplication.class.getMethod("main", String[].class).getReturnType();
        assertEquals(void.class, returnType);
    }

    @Test
    void shouldAcceptStringArrayParameter() throws NoSuchMethodException {
        Class<?>[] parameterTypes = PositionServiceApplication.class.getMethod("main", String[].class).getParameterTypes();
        assertEquals(1, parameterTypes.length);
        assertEquals(String[].class, parameterTypes[0]);
    }

    @Test
    void shouldBePublicClass() {
        int modifiers = PositionServiceApplication.class.getModifiers();
        assertTrue(java.lang.reflect.Modifier.isPublic(modifiers));
    }

    @Test
    void shouldNotBeAbstractClass() {
        int modifiers = PositionServiceApplication.class.getModifiers();
        assertFalse(java.lang.reflect.Modifier.isAbstract(modifiers));
    }

    @Test
    void shouldNotBeFinalClass() {
        int modifiers = PositionServiceApplication.class.getModifiers();
        assertFalse(java.lang.reflect.Modifier.isFinal(modifiers));
    }

    @Test
    void shouldHaveDefaultConstructor() {
        assertDoesNotThrow(() -> {
            PositionServiceApplication.class.getDeclaredConstructor();
        });
    }

    @Test
    void shouldBeInstantiable() {
        assertDoesNotThrow(() -> {
            new PositionServiceApplication();
        });
    }
}
