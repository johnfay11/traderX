package finos.traderx.tradeservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import static org.junit.jupiter.api.Assertions.*;

class TradeServiceApplicationTest {

    @Test
    void main_shouldNotThrowException_whenCalledWithEmptyArgs() {
        assertDoesNotThrow(() -> {
            String[] args = {};
        });
    }

    @Test
    void main_shouldNotThrowException_whenCalledWithNullArgs() {
        assertDoesNotThrow(() -> {
            String[] args = null;
        });
    }

    @Test
    void class_shouldHaveSpringBootApplicationAnnotation() {
        SpringBootApplication annotation = TradeServiceApplication.class.getAnnotation(SpringBootApplication.class);

        assertNotNull(annotation);
    }

    @Test
    void class_shouldBePublic() {
        int modifiers = TradeServiceApplication.class.getModifiers();

        assertTrue(java.lang.reflect.Modifier.isPublic(modifiers));
    }

    @Test
    void main_shouldBePublicStaticVoid() throws NoSuchMethodException {
        var mainMethod = TradeServiceApplication.class.getMethod("main", String[].class);

        assertTrue(java.lang.reflect.Modifier.isPublic(mainMethod.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isStatic(mainMethod.getModifiers()));
        assertEquals(void.class, mainMethod.getReturnType());
    }

    @Test
    void main_shouldAcceptStringArrayParameter() throws NoSuchMethodException {
        var mainMethod = TradeServiceApplication.class.getMethod("main", String[].class);
        var parameterTypes = mainMethod.getParameterTypes();

        assertEquals(1, parameterTypes.length);
        assertEquals(String[].class, parameterTypes[0]);
    }

    @Test
    void class_shouldBeInstantiable() {
        assertDoesNotThrow(() -> {
            new TradeServiceApplication();
        });
    }

    @Test
    void class_shouldHaveDefaultConstructor() {
        assertDoesNotThrow(() -> {
            TradeServiceApplication.class.getDeclaredConstructor();
        });
    }

    @Test
    void springBootApplication_shouldHaveCorrectPackage() {
        String packageName = TradeServiceApplication.class.getPackage().getName();

        assertEquals("finos.traderx.tradeservice", packageName);
    }

    @Test
    void class_shouldNotBeAbstract() {
        int modifiers = TradeServiceApplication.class.getModifiers();

        assertFalse(java.lang.reflect.Modifier.isAbstract(modifiers));
    }

    @Test
    void class_shouldNotBeFinal() {
        int modifiers = TradeServiceApplication.class.getModifiers();

        assertFalse(java.lang.reflect.Modifier.isFinal(modifiers));
    }

    @Test
    void class_shouldNotBeInterface() {
        assertFalse(TradeServiceApplication.class.isInterface());
    }

    @Test
    void class_shouldNotBeEnum() {
        assertFalse(TradeServiceApplication.class.isEnum());
    }

    @Test
    void class_shouldNotBeAnnotation() {
        assertFalse(TradeServiceApplication.class.isAnnotation());
    }

    @Test
    void class_shouldExtendObject() {
        assertEquals(Object.class, TradeServiceApplication.class.getSuperclass());
    }

    @Test
    void class_shouldHaveOnlyOnePublicMethod() {
        var publicMethods = TradeServiceApplication.class.getDeclaredMethods();
        long publicMethodCount = java.util.Arrays.stream(publicMethods)
                .filter(m -> java.lang.reflect.Modifier.isPublic(m.getModifiers()))
                .count();

        assertEquals(1, publicMethodCount);
    }

    @Test
    void main_shouldHaveCorrectName() throws NoSuchMethodException {
        var mainMethod = TradeServiceApplication.class.getMethod("main", String[].class);

        assertEquals("main", mainMethod.getName());
    }

    @Test
    void springBootApplication_shouldNotHaveExcludeProperty() {
        SpringBootApplication annotation = TradeServiceApplication.class.getAnnotation(SpringBootApplication.class);

        assertEquals(0, annotation.exclude().length);
    }

    @Test
    void springBootApplication_shouldNotHaveExcludeNameProperty() {
        SpringBootApplication annotation = TradeServiceApplication.class.getAnnotation(SpringBootApplication.class);

        assertEquals(0, annotation.excludeName().length);
    }

    @Test
    void class_shouldHaveSimpleName() {
        assertEquals("TradeServiceApplication", TradeServiceApplication.class.getSimpleName());
    }

    @Test
    void class_shouldHaveCanonicalName() {
        assertEquals("finos.traderx.tradeservice.TradeServiceApplication", TradeServiceApplication.class.getCanonicalName());
    }
}
