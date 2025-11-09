package finos.traderx.accountservice.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonTest {

    @Test
    void shouldCreatePerson() {
        Person person = new Person();
        
        assertNotNull(person);
    }

    @Test
    void shouldSetAndGetLogonId() {
        Person person = new Person();
        person.setLogonId("testuser");

        assertEquals("testuser", person.getLogonId());
    }

    @Test
    void shouldSetAndGetFullName() {
        Person person = new Person();
        person.setFullName("Test User");

        assertEquals("Test User", person.getFullName());
    }

    @Test
    void shouldSetAndGetEmail() {
        Person person = new Person();
        person.setEmail("test@example.com");

        assertEquals("test@example.com", person.getEmail());
    }

    @Test
    void shouldSetAndGetDepartment() {
        Person person = new Person();
        person.setDepartment("Engineering");

        assertEquals("Engineering", person.getDepartment());
    }

    @Test
    void shouldSetAndGetPhotoUrl() {
        Person person = new Person();
        person.setPhotoUrl("http://example.com/photo.jpg");

        assertEquals("http://example.com/photo.jpg", person.getPhotoUrl());
    }

    @Test
    void shouldSetLogonIdToNull() {
        Person person = new Person();
        person.setLogonId(null);

        assertNull(person.getLogonId());
    }

    @Test
    void shouldSetFullNameToNull() {
        Person person = new Person();
        person.setFullName(null);

        assertNull(person.getFullName());
    }

    @Test
    void shouldSetEmailToNull() {
        Person person = new Person();
        person.setEmail(null);

        assertNull(person.getEmail());
    }

    @Test
    void shouldSetDepartmentToNull() {
        Person person = new Person();
        person.setDepartment(null);

        assertNull(person.getDepartment());
    }

    @Test
    void shouldSetPhotoUrlToNull() {
        Person person = new Person();
        person.setPhotoUrl(null);

        assertNull(person.getPhotoUrl());
    }

    @Test
    void shouldSetAllFieldsToEmpty() {
        Person person = new Person();
        person.setLogonId("");
        person.setFullName("");
        person.setEmail("");
        person.setDepartment("");
        person.setPhotoUrl("");

        assertEquals("", person.getLogonId());
        assertEquals("", person.getFullName());
        assertEquals("", person.getEmail());
        assertEquals("", person.getDepartment());
        assertEquals("", person.getPhotoUrl());
    }

    @Test
    void shouldSetAllFieldsToLongStrings() {
        String longString = "A".repeat(100);
        Person person = new Person();
        person.setLogonId(longString);
        person.setFullName(longString);
        person.setEmail(longString);
        person.setDepartment(longString);
        person.setPhotoUrl(longString);

        assertEquals(longString, person.getLogonId());
        assertEquals(longString, person.getFullName());
        assertEquals(longString, person.getEmail());
        assertEquals(longString, person.getDepartment());
        assertEquals(longString, person.getPhotoUrl());
    }

    @Test
    void shouldSetFieldsWithSpecialCharacters() {
        Person person = new Person();
        person.setLogonId("user@test");
        person.setFullName("Test O'User");
        person.setEmail("test+user@example.com");
        person.setDepartment("R&D");
        person.setPhotoUrl("http://example.com/photo?id=123&size=large");

        assertEquals("user@test", person.getLogonId());
        assertEquals("Test O'User", person.getFullName());
        assertEquals("test+user@example.com", person.getEmail());
        assertEquals("R&D", person.getDepartment());
        assertEquals("http://example.com/photo?id=123&size=large", person.getPhotoUrl());
    }

    @Test
    void shouldSetFieldsWithUnicodeCharacters() {
        Person person = new Person();
        person.setLogonId("用户");
        person.setFullName("测试 用户");
        person.setEmail("test@例え.com");
        person.setDepartment("工程部");
        person.setPhotoUrl("http://例え.com/photo.jpg");

        assertEquals("用户", person.getLogonId());
        assertEquals("测试 用户", person.getFullName());
        assertEquals("test@例え.com", person.getEmail());
        assertEquals("工程部", person.getDepartment());
        assertEquals("http://例え.com/photo.jpg", person.getPhotoUrl());
    }

    @Test
    void shouldUpdateAllFields() {
        Person person = new Person();
        person.setLogonId("original");
        person.setFullName("Original Name");
        person.setEmail("original@example.com");
        person.setDepartment("Original Dept");
        person.setPhotoUrl("http://original.com/photo.jpg");

        person.setLogonId("updated");
        person.setFullName("Updated Name");
        person.setEmail("updated@example.com");
        person.setDepartment("Updated Dept");
        person.setPhotoUrl("http://updated.com/photo.jpg");

        assertEquals("updated", person.getLogonId());
        assertEquals("Updated Name", person.getFullName());
        assertEquals("updated@example.com", person.getEmail());
        assertEquals("Updated Dept", person.getDepartment());
        assertEquals("http://updated.com/photo.jpg", person.getPhotoUrl());
    }

    @Test
    void shouldHaveDefaultValues() {
        Person person = new Person();

        assertNull(person.getLogonId());
        assertNull(person.getFullName());
        assertNull(person.getEmail());
        assertNull(person.getDepartment());
        assertNull(person.getPhotoUrl());
    }

    @Test
    void shouldGenerateToString() {
        Person person = new Person();
        person.setLogonId("testuser");
        person.setFullName("Test User");
        person.setEmail("test@example.com");
        person.setDepartment("Engineering");

        String result = person.toString();

        assertNotNull(result);
        assertTrue(result.contains("testuser"));
        assertTrue(result.contains("Test User"));
        assertTrue(result.contains("test@example.com"));
        assertTrue(result.contains("Engineering"));
    }

    @Test
    void shouldGenerateToStringWithNullValues() {
        Person person = new Person();

        String result = person.toString();

        assertNotNull(result);
        assertTrue(result.contains("null"));
    }

    @Test
    void shouldGenerateToStringWithEmptyValues() {
        Person person = new Person();
        person.setLogonId("");
        person.setFullName("");
        person.setEmail("");
        person.setDepartment("");

        String result = person.toString();

        assertNotNull(result);
    }

    @Test
    void shouldGenerateToStringFormat() {
        Person person = new Person();
        person.setLogonId("user1");
        person.setFullName("User One");
        person.setEmail("user1@test.com");
        person.setDepartment("IT");

        String result = person.toString();

        assertTrue(result.startsWith("Person: "));
        assertTrue(result.contains("|"));
    }
}
