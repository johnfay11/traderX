package finos.traderx.accountservice.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AccountTest {

    @Test
    void shouldCreateAccount() {
        Account account = new Account();
        
        assertNotNull(account);
    }

    @Test
    void shouldSetAndGetId() {
        Account account = new Account();
        account.setId(1);

        assertEquals(1, account.getId());
    }

    @Test
    void shouldSetAndGetDisplayName() {
        Account account = new Account();
        account.setDisplayName("Test Account");

        assertEquals("Test Account", account.getDisplayName());
    }

    @Test
    void shouldSetIdToZero() {
        Account account = new Account();
        account.setId(0);

        assertEquals(0, account.getId());
    }

    @Test
    void shouldSetIdToNegative() {
        Account account = new Account();
        account.setId(-1);

        assertEquals(-1, account.getId());
    }

    @Test
    void shouldSetIdToMaxValue() {
        Account account = new Account();
        account.setId(Integer.MAX_VALUE);

        assertEquals(Integer.MAX_VALUE, account.getId());
    }

    @Test
    void shouldSetIdToMinValue() {
        Account account = new Account();
        account.setId(Integer.MIN_VALUE);

        assertEquals(Integer.MIN_VALUE, account.getId());
    }

    @Test
    void shouldSetDisplayNameToNull() {
        Account account = new Account();
        account.setDisplayName(null);

        assertNull(account.getDisplayName());
    }

    @Test
    void shouldSetDisplayNameToEmpty() {
        Account account = new Account();
        account.setDisplayName("");

        assertEquals("", account.getDisplayName());
    }

    @Test
    void shouldSetDisplayNameToLongString() {
        String longName = "A".repeat(100);
        Account account = new Account();
        account.setDisplayName(longName);

        assertEquals(longName, account.getDisplayName());
    }

    @Test
    void shouldSetDisplayNameWithSpecialCharacters() {
        String specialName = "Test@#$%^&*()_+-=[]{}|;':\",./<>?";
        Account account = new Account();
        account.setDisplayName(specialName);

        assertEquals(specialName, account.getDisplayName());
    }

    @Test
    void shouldSetDisplayNameWithUnicodeCharacters() {
        String unicodeName = "测试账户 テスト アカウント";
        Account account = new Account();
        account.setDisplayName(unicodeName);

        assertEquals(unicodeName, account.getDisplayName());
    }

    @Test
    void shouldSetDisplayNameWithWhitespace() {
        String whitespaceName = "  Test Account  ";
        Account account = new Account();
        account.setDisplayName(whitespaceName);

        assertEquals(whitespaceName, account.getDisplayName());
    }

    @Test
    void shouldSetDisplayNameWithNewlines() {
        String newlineName = "Test\nAccount\n";
        Account account = new Account();
        account.setDisplayName(newlineName);

        assertEquals(newlineName, account.getDisplayName());
    }

    @Test
    void shouldSetDisplayNameWithTabs() {
        String tabName = "Test\tAccount\t";
        Account account = new Account();
        account.setDisplayName(tabName);

        assertEquals(tabName, account.getDisplayName());
    }

    @Test
    void shouldUpdateId() {
        Account account = new Account();
        account.setId(1);
        account.setId(2);

        assertEquals(2, account.getId());
    }

    @Test
    void shouldUpdateDisplayName() {
        Account account = new Account();
        account.setDisplayName("Original");
        account.setDisplayName("Updated");

        assertEquals("Updated", account.getDisplayName());
    }

    @Test
    void shouldHaveDefaultValues() {
        Account account = new Account();

        assertEquals(0, account.getId());
        assertNull(account.getDisplayName());
    }

    @Test
    void shouldBeSerializable() {
        Account account = new Account();

        assertTrue(account instanceof java.io.Serializable);
    }
}
