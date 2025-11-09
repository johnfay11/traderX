package finos.traderx.accountservice.repository;

import finos.traderx.accountservice.model.Account;
import finos.traderx.accountservice.model.AccountUser;
import finos.traderx.accountservice.model.AccountUserID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class AccountUserRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private AccountUserRepository accountUserRepository;

    private Account testAccount;

    @BeforeEach
    void setUp() {
        testAccount = new Account();
        testAccount.setDisplayName("Test Account");
        testAccount = entityManager.persistAndFlush(testAccount);
    }

    @Test
    void shouldSaveAccountUser() {
        AccountUser accountUser = new AccountUser();
        accountUser.setAccountId(testAccount.getId());
        accountUser.setUsername("testuser");

        AccountUser saved = accountUserRepository.save(accountUser);

        assertNotNull(saved);
        assertEquals(testAccount.getId(), saved.getAccountId());
        assertEquals("testuser", saved.getUsername());
    }

    @Test
    void shouldFindAccountUserById() {
        AccountUser accountUser = new AccountUser();
        accountUser.setAccountId(testAccount.getId());
        accountUser.setUsername("finduser");
        entityManager.persistAndFlush(accountUser);

        Optional<AccountUser> found = accountUserRepository.findById(testAccount.getId());

        assertTrue(found.isPresent());
        assertEquals("finduser", found.get().getUsername());
    }

    @Test
    void shouldReturnEmptyWhenAccountUserNotFound() {
        Optional<AccountUser> found = accountUserRepository.findById(999);

        assertFalse(found.isPresent());
    }

    @Test
    void shouldUpdateAccountUser() {
        AccountUser accountUser = new AccountUser();
        accountUser.setAccountId(testAccount.getId());
        accountUser.setUsername("originaluser");
        AccountUser saved = entityManager.persistAndFlush(accountUser);

        saved.setUsername("updateduser");
        AccountUser updated = accountUserRepository.save(saved);

        assertEquals("updateduser", updated.getUsername());
        assertEquals(testAccount.getId(), updated.getAccountId());
    }

    @Test
    void shouldDeleteAccountUser() {
        AccountUser accountUser = new AccountUser();
        accountUser.setAccountId(testAccount.getId());
        accountUser.setUsername("deleteuser");
        entityManager.persistAndFlush(accountUser);

        accountUserRepository.deleteById(testAccount.getId());

        Optional<AccountUser> found = accountUserRepository.findById(testAccount.getId());
        assertFalse(found.isPresent());
    }

    @Test
    void shouldFindAllAccountUsers() {
        Account account1 = new Account();
        account1.setDisplayName("Account 1");
        account1 = entityManager.persistAndFlush(account1);

        AccountUser user1 = new AccountUser();
        user1.setAccountId(account1.getId());
        user1.setUsername("user1");
        entityManager.persistAndFlush(user1);

        Account account2 = new Account();
        account2.setDisplayName("Account 2");
        account2 = entityManager.persistAndFlush(account2);

        AccountUser user2 = new AccountUser();
        user2.setAccountId(account2.getId());
        user2.setUsername("user2");
        entityManager.persistAndFlush(user2);

        Iterable<AccountUser> users = accountUserRepository.findAll();

        assertNotNull(users);
        assertTrue(users.iterator().hasNext());
    }

    @Test
    void shouldSaveAccountUserWithNullUsername() {
        AccountUser accountUser = new AccountUser();
        accountUser.setAccountId(testAccount.getId());
        accountUser.setUsername(null);

        AccountUser saved = accountUserRepository.save(accountUser);

        assertNotNull(saved);
        assertNull(saved.getUsername());
    }

    @Test
    void shouldSaveAccountUserWithEmptyUsername() {
        AccountUser accountUser = new AccountUser();
        accountUser.setAccountId(testAccount.getId());
        accountUser.setUsername("");

        AccountUser saved = accountUserRepository.save(accountUser);

        assertNotNull(saved);
        assertEquals("", saved.getUsername());
    }

    @Test
    void shouldSaveAccountUserWithLongUsername() {
        String longUsername = "a".repeat(50);
        AccountUser accountUser = new AccountUser();
        accountUser.setAccountId(testAccount.getId());
        accountUser.setUsername(longUsername);

        AccountUser saved = accountUserRepository.save(accountUser);

        assertNotNull(saved);
        assertEquals(longUsername, saved.getUsername());
    }

    @Test
    void shouldCountAccountUsers() {
        Account account1 = new Account();
        account1.setDisplayName("Account 1");
        account1 = entityManager.persistAndFlush(account1);

        AccountUser user1 = new AccountUser();
        user1.setAccountId(account1.getId());
        user1.setUsername("user1");
        entityManager.persistAndFlush(user1);

        Account account2 = new Account();
        account2.setDisplayName("Account 2");
        account2 = entityManager.persistAndFlush(account2);

        AccountUser user2 = new AccountUser();
        user2.setAccountId(account2.getId());
        user2.setUsername("user2");
        entityManager.persistAndFlush(user2);

        long count = accountUserRepository.count();

        assertTrue(count >= 2);
    }

    @Test
    void shouldCheckIfAccountUserExists() {
        AccountUser accountUser = new AccountUser();
        accountUser.setAccountId(testAccount.getId());
        accountUser.setUsername("existsuser");
        entityManager.persistAndFlush(accountUser);

        boolean exists = accountUserRepository.existsById(testAccount.getId());

        assertTrue(exists);
    }

    @Test
    void shouldReturnFalseWhenAccountUserDoesNotExist() {
        boolean exists = accountUserRepository.existsById(999);

        assertFalse(exists);
    }
}
