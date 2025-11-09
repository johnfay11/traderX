package finos.traderx.accountservice.repository;

import finos.traderx.accountservice.model.Account;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class AccountRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private AccountRepository accountRepository;

    @Test
    void shouldSaveAccount() {
        Account account = new Account();
        account.setDisplayName("Test Account");

        Account saved = accountRepository.save(account);

        assertNotNull(saved);
        assertNotNull(saved.getId());
        assertEquals("Test Account", saved.getDisplayName());
    }

    @Test
    void shouldFindAccountById() {
        Account account = new Account();
        account.setDisplayName("Find Test");
        Account saved = entityManager.persistAndFlush(account);

        Optional<Account> found = accountRepository.findById(saved.getId());

        assertTrue(found.isPresent());
        assertEquals("Find Test", found.get().getDisplayName());
    }

    @Test
    void shouldReturnEmptyWhenAccountNotFound() {
        Optional<Account> found = accountRepository.findById(999);

        assertFalse(found.isPresent());
    }

    @Test
    void shouldUpdateAccount() {
        Account account = new Account();
        account.setDisplayName("Original Name");
        Account saved = entityManager.persistAndFlush(account);

        saved.setDisplayName("Updated Name");
        Account updated = accountRepository.save(saved);

        assertEquals("Updated Name", updated.getDisplayName());
        assertEquals(saved.getId(), updated.getId());
    }

    @Test
    void shouldDeleteAccount() {
        Account account = new Account();
        account.setDisplayName("To Delete");
        Account saved = entityManager.persistAndFlush(account);

        accountRepository.deleteById(saved.getId());

        Optional<Account> found = accountRepository.findById(saved.getId());
        assertFalse(found.isPresent());
    }

    @Test
    void shouldFindAllAccounts() {
        Account account1 = new Account();
        account1.setDisplayName("Account 1");
        entityManager.persistAndFlush(account1);

        Account account2 = new Account();
        account2.setDisplayName("Account 2");
        entityManager.persistAndFlush(account2);

        Iterable<Account> accounts = accountRepository.findAll();

        assertNotNull(accounts);
        assertTrue(accounts.iterator().hasNext());
    }

    @Test
    void shouldSaveAccountWithNullDisplayName() {
        Account account = new Account();
        account.setDisplayName(null);

        Account saved = accountRepository.save(account);

        assertNotNull(saved);
        assertNull(saved.getDisplayName());
    }

    @Test
    void shouldSaveAccountWithEmptyDisplayName() {
        Account account = new Account();
        account.setDisplayName("");

        Account saved = accountRepository.save(account);

        assertNotNull(saved);
        assertEquals("", saved.getDisplayName());
    }

    @Test
    void shouldSaveAccountWithLongDisplayName() {
        String longName = "A".repeat(50);
        Account account = new Account();
        account.setDisplayName(longName);

        Account saved = accountRepository.save(account);

        assertNotNull(saved);
        assertEquals(longName, saved.getDisplayName());
    }

    @Test
    void shouldCountAccounts() {
        Account account1 = new Account();
        account1.setDisplayName("Account 1");
        entityManager.persistAndFlush(account1);

        Account account2 = new Account();
        account2.setDisplayName("Account 2");
        entityManager.persistAndFlush(account2);

        long count = accountRepository.count();

        assertTrue(count >= 2);
    }

    @Test
    void shouldCheckIfAccountExists() {
        Account account = new Account();
        account.setDisplayName("Exists Test");
        Account saved = entityManager.persistAndFlush(account);

        boolean exists = accountRepository.existsById(saved.getId());

        assertTrue(exists);
    }

    @Test
    void shouldReturnFalseWhenAccountDoesNotExist() {
        boolean exists = accountRepository.existsById(999);

        assertFalse(exists);
    }
}
