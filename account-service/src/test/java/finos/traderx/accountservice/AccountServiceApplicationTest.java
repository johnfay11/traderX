package finos.traderx.accountservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AccountServiceApplicationTest {

    @Test
    void contextLoads() {
        assertDoesNotThrow(() -> {
        });
    }

    @Test
    void shouldHaveMainMethod() throws NoSuchMethodException {
        assertNotNull(AccountServiceApplication.class.getMethod("main", String[].class));
    }

    @Test
    void shouldBeAnnotatedWithSpringBootApplication() {
        assertTrue(AccountServiceApplication.class.isAnnotationPresent(org.springframework.boot.autoconfigure.SpringBootApplication.class));
    }

    @Test
    void shouldHavePublicMainMethod() throws NoSuchMethodException {
        int modifiers = AccountServiceApplication.class.getMethod("main", String[].class).getModifiers();
        assertTrue(java.lang.reflect.Modifier.isPublic(modifiers));
    }

    @Test
    void shouldHaveStaticMainMethod() throws NoSuchMethodException {
        int modifiers = AccountServiceApplication.class.getMethod("main", String[].class).getModifiers();
        assertTrue(java.lang.reflect.Modifier.isStatic(modifiers));
    }

    @Test
    void shouldHaveVoidMainMethod() throws NoSuchMethodException {
        Class<?> returnType = AccountServiceApplication.class.getMethod("main", String[].class).getReturnType();
        assertEquals(void.class, returnType);
    }

    @Test
    void shouldAcceptStringArrayParameter() throws NoSuchMethodException {
        Class<?>[] parameterTypes = AccountServiceApplication.class.getMethod("main", String[].class).getParameterTypes();
        assertEquals(1, parameterTypes.length);
        assertEquals(String[].class, parameterTypes[0]);
    }

    @Test
    void shouldBePublicClass() {
        int modifiers = AccountServiceApplication.class.getModifiers();
        assertTrue(java.lang.reflect.Modifier.isPublic(modifiers));
    }

    @Test
    void shouldNotBeAbstractClass() {
        int modifiers = AccountServiceApplication.class.getModifiers();
        assertFalse(java.lang.reflect.Modifier.isAbstract(modifiers));
    }

    @Test
    void shouldNotBeFinalClass() {
        int modifiers = AccountServiceApplication.class.getModifiers();
        assertFalse(java.lang.reflect.Modifier.isFinal(modifiers));
    }

    @Test
    void shouldHaveDefaultConstructor() {
        assertDoesNotThrow(() -> {
            AccountServiceApplication.class.getDeclaredConstructor();
        });
    }

    @Test
    void shouldBeInstantiable() {
        assertDoesNotThrow(() -> {
            new AccountServiceApplication();
        });
    }
}
