package finos.traderx.tradeservice.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AccountTest {

    @Test
    void shouldCreateAccountWithDefaultConstructor() {
        Account account = new Account();
        
        assertNotNull(account);
    }

    @Test
    void shouldCreateAccountWithParameterizedConstructor() {
        Account account = new Account(1, "Test Account");
        
        assertNotNull(account);
        assertEquals(1, account.getid());
        assertEquals("Test Account", account.getdisplayName());
    }

    @Test
    void shouldGetId() {
        Account account = new Account(1, "Test Account");
        
        assertEquals(1, account.getid());
    }

    @Test
    void shouldGetDisplayName() {
        Account account = new Account(1, "Test Account");
        
        assertEquals("Test Account", account.getdisplayName());
    }

    @Test
    void shouldCreateWithNullId() {
        Account account = new Account(null, "Test Account");
        
        assertNull(account.getid());
    }

    @Test
    void shouldCreateWithZeroId() {
        Account account = new Account(0, "Test Account");
        
        assertEquals(0, account.getid());
    }

    @Test
    void shouldCreateWithNegativeId() {
        Account account = new Account(-1, "Test Account");
        
        assertEquals(-1, account.getid());
    }

    @Test
    void shouldCreateWithNullDisplayName() {
        Account account = new Account(1, null);
        
        assertNull(account.getdisplayName());
    }

    @Test
    void shouldCreateWithEmptyDisplayName() {
        Account account = new Account(1, "");
        
        assertEquals("", account.getdisplayName());
    }

    @Test
    void shouldCreateWithLongDisplayName() {
        String longName = "A".repeat(1000);
        Account account = new Account(1, longName);
        
        assertEquals(longName, account.getdisplayName());
    }

    @Test
    void shouldCreateWithSpecialCharacters() {
        Account account = new Account(1, "Test @#$% Account");
        
        assertEquals("Test @#$% Account", account.getdisplayName());
    }

    @Test
    void shouldCreateWithUnicode() {
        Account account = new Account(1, "账户 测试");
        
        assertEquals("账户 测试", account.getdisplayName());
    }

    @Test
    void shouldCreateWithMaxIntegerId() {
        Account account = new Account(Integer.MAX_VALUE, "Test Account");
        
        assertEquals(Integer.MAX_VALUE, account.getid());
    }

    @Test
    void shouldCreateWithMinIntegerId() {
        Account account = new Account(Integer.MIN_VALUE, "Test Account");
        
        assertEquals(Integer.MIN_VALUE, account.getid());
    }

    @Test
    void shouldCreateMultipleInstances() {
        Account account1 = new Account(1, "Account 1");
        Account account2 = new Account(2, "Account 2");
        
        assertNotNull(account1);
        assertNotNull(account2);
        assertNotSame(account1, account2);
    }
}
