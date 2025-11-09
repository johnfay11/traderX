package finos.traderx.accountservice.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AccountUserTest {

    @Test
    void shouldCreateAccountUser() {
        AccountUser accountUser = new AccountUser();
        
        assertNotNull(accountUser);
    }

    @Test
    void shouldSetAndGetAccountId() {
        AccountUser accountUser = new AccountUser();
        accountUser.setAccountId(1);

        assertEquals(1, accountUser.getAccountId());
    }

    @Test
    void shouldSetAndGetUsername() {
        AccountUser accountUser = new AccountUser();
        accountUser.setUsername("testuser");

        assertEquals("testuser", accountUser.getUsername());
    }

    @Test
    void shouldSetAccountIdToZero() {
        AccountUser accountUser = new AccountUser();
        accountUser.setAccountId(0);

        assertEquals(0, accountUser.getAccountId());
    }

    @Test
    void shouldSetAccountIdToNegative() {
        AccountUser accountUser = new AccountUser();
        accountUser.setAccountId(-1);

        assertEquals(-1, accountUser.getAccountId());
    }

    @Test
    void shouldSetAccountIdToMaxValue() {
        AccountUser accountUser = new AccountUser();
        accountUser.setAccountId(Integer.MAX_VALUE);

        assertEquals(Integer.MAX_VALUE, accountUser.getAccountId());
    }

    @Test
    void shouldSetAccountIdToMinValue() {
        AccountUser accountUser = new AccountUser();
        accountUser.setAccountId(Integer.MIN_VALUE);

        assertEquals(Integer.MIN_VALUE, accountUser.getAccountId());
    }

    @Test
    void shouldSetUsernameToNull() {
        AccountUser accountUser = new AccountUser();
        accountUser.setUsername(null);

        assertNull(accountUser.getUsername());
    }

    @Test
    void shouldSetUsernameToEmpty() {
        AccountUser accountUser = new AccountUser();
        accountUser.setUsername("");

        assertEquals("", accountUser.getUsername());
    }

    @Test
    void shouldSetUsernameToLongString() {
        String longUsername = "a".repeat(100);
        AccountUser accountUser = new AccountUser();
        accountUser.setUsername(longUsername);

        assertEquals(longUsername, accountUser.getUsername());
    }

    @Test
    void shouldSetUsernameWithSpecialCharacters() {
        String specialUsername = "user@test.com";
        AccountUser accountUser = new AccountUser();
        accountUser.setUsername(specialUsername);

        assertEquals(specialUsername, accountUser.getUsername());
    }

    @Test
    void shouldSetUsernameWithUnicodeCharacters() {
        String unicodeUsername = "用户名";
        AccountUser accountUser = new AccountUser();
        accountUser.setUsername(unicodeUsername);

        assertEquals(unicodeUsername, accountUser.getUsername());
    }

    @Test
    void shouldSetUsernameWithWhitespace() {
        String whitespaceUsername = "  testuser  ";
        AccountUser accountUser = new AccountUser();
        accountUser.setUsername(whitespaceUsername);

        assertEquals(whitespaceUsername, accountUser.getUsername());
    }

    @Test
    void shouldUpdateAccountId() {
        AccountUser accountUser = new AccountUser();
        accountUser.setAccountId(1);
        accountUser.setAccountId(2);

        assertEquals(2, accountUser.getAccountId());
    }

    @Test
    void shouldUpdateUsername() {
        AccountUser accountUser = new AccountUser();
        accountUser.setUsername("original");
        accountUser.setUsername("updated");

        assertEquals("updated", accountUser.getUsername());
    }

    @Test
    void shouldHaveDefaultValues() {
        AccountUser accountUser = new AccountUser();

        assertNull(accountUser.getAccountId());
        assertNull(accountUser.getUsername());
    }

    @Test
    void shouldBeSerializable() {
        AccountUser accountUser = new AccountUser();

        assertTrue(accountUser instanceof java.io.Serializable);
    }

    @Test
    void shouldSetBothFields() {
        AccountUser accountUser = new AccountUser();
        accountUser.setAccountId(1);
        accountUser.setUsername("testuser");

        assertEquals(1, accountUser.getAccountId());
        assertEquals("testuser", accountUser.getUsername());
    }
}
