package finos.traderx.tradeservice.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AccountTest {

    @Test
    void constructor_shouldCreateAccount_whenValidParameters() {
        Integer id = 123;
        String displayName = "Test Account";

        Account account = new Account(id, displayName);

        assertEquals(id, account.getid());
        assertEquals(displayName, account.getdisplayName());
    }

    @Test
    void constructor_shouldCreateAccount_whenNullId() {
        Account account = new Account(null, "Test Account");

        assertNull(account.getid());
        assertEquals("Test Account", account.getdisplayName());
    }

    @Test
    void constructor_shouldCreateAccount_whenNullDisplayName() {
        Account account = new Account(123, null);

        assertEquals(123, account.getid());
        assertNull(account.getdisplayName());
    }

    @Test
    void constructor_shouldCreateAccount_whenBothNull() {
        Account account = new Account(null, null);

        assertNull(account.getid());
        assertNull(account.getdisplayName());
    }

    @Test
    void constructor_shouldCreateAccount_whenEmptyDisplayName() {
        Account account = new Account(123, "");

        assertEquals(123, account.getid());
        assertEquals("", account.getdisplayName());
    }

    @Test
    void constructor_shouldCreateAccount_whenZeroId() {
        Account account = new Account(0, "Test Account");

        assertEquals(0, account.getid());
    }

    @Test
    void constructor_shouldCreateAccount_whenNegativeId() {
        Account account = new Account(-1, "Test Account");

        assertEquals(-1, account.getid());
    }

    @Test
    void constructor_shouldCreateAccount_whenMaxIntegerId() {
        Account account = new Account(Integer.MAX_VALUE, "Test Account");

        assertEquals(Integer.MAX_VALUE, account.getid());
    }

    @Test
    void constructor_shouldCreateAccount_whenMinIntegerId() {
        Account account = new Account(Integer.MIN_VALUE, "Test Account");

        assertEquals(Integer.MIN_VALUE, account.getid());
    }

    @Test
    void defaultConstructor_shouldCreateAccount_withNullFields() {
        Account account = new Account();

        assertNull(account.getid());
        assertNull(account.getdisplayName());
    }

    @Test
    void getid_shouldReturnId_whenSet() {
        Account account = new Account(456, "Account Name");

        assertEquals(456, account.getid());
    }

    @Test
    void getdisplayName_shouldReturnDisplayName_whenSet() {
        Account account = new Account(123, "My Account");

        assertEquals("My Account", account.getdisplayName());
    }

    @Test
    void constructor_shouldCreateAccount_whenWhitespaceDisplayName() {
        Account account = new Account(123, "   ");

        assertEquals("   ", account.getdisplayName());
    }

    @Test
    void constructor_shouldCreateAccount_whenLongDisplayName() {
        String longName = "A".repeat(1000);
        Account account = new Account(123, longName);

        assertEquals(longName, account.getdisplayName());
    }

    @Test
    void constructor_shouldCreateAccount_whenSpecialCharactersInDisplayName() {
        String specialName = "Account!@#$%^&*()_+-={}[]|:;<>?,./";
        Account account = new Account(123, specialName);

        assertEquals(specialName, account.getdisplayName());
    }

    @Test
    void constructor_shouldCreateAccount_whenUnicodeDisplayName() {
        String unicodeName = "账户名称 アカウント";
        Account account = new Account(123, unicodeName);

        assertEquals(unicodeName, account.getdisplayName());
    }
}
