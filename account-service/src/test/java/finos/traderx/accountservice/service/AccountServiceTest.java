package finos.traderx.accountservice.service;

import finos.traderx.accountservice.exceptions.ResourceNotFoundException;
import finos.traderx.accountservice.model.Account;
import finos.traderx.accountservice.repository.AccountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private AccountService accountService;

    private Account testAccount;

    @BeforeEach
    void setUp() {
        testAccount = new Account();
        testAccount.setId(1);
        testAccount.setDisplayName("Test Account");
    }

    @Test
    void shouldGetAllAccounts_WhenAccountsExist() {
        Account account1 = new Account();
        account1.setId(1);
        account1.setDisplayName("Account 1");

        Account account2 = new Account();
        account2.setId(2);
        account2.setDisplayName("Account 2");

        when(accountRepository.findAll()).thenReturn(Arrays.asList(account1, account2));

        List<Account> result = accountService.getAllAccount();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Account 1", result.get(0).getDisplayName());
        assertEquals("Account 2", result.get(1).getDisplayName());
        verify(accountRepository, times(1)).findAll();
    }

    @Test
    void shouldGetAllAccounts_WhenNoAccountsExist() {
        when(accountRepository.findAll()).thenReturn(Collections.emptyList());

        List<Account> result = accountService.getAllAccount();

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(accountRepository, times(1)).findAll();
    }

    @Test
    void shouldGetAllAccounts_WithSingleAccount() {
        when(accountRepository.findAll()).thenReturn(Collections.singletonList(testAccount));

        List<Account> result = accountService.getAllAccount();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Test Account", result.get(0).getDisplayName());
    }

    @Test
    void shouldGetAllAccounts_WithMultipleAccounts() {
        Account account1 = new Account();
        account1.setId(1);
        Account account2 = new Account();
        account2.setId(2);
        Account account3 = new Account();
        account3.setId(3);

        when(accountRepository.findAll()).thenReturn(Arrays.asList(account1, account2, account3));

        List<Account> result = accountService.getAllAccount();

        assertNotNull(result);
        assertEquals(3, result.size());
    }

    @Test
    void shouldGetAccountById_WhenAccountExists() {
        when(accountRepository.findById(1)).thenReturn(Optional.of(testAccount));

        Account result = accountService.getAccountById(1);

        assertNotNull(result);
        assertEquals(1, result.getId());
        assertEquals("Test Account", result.getDisplayName());
        verify(accountRepository, times(1)).findById(1);
    }

    @Test
    void shouldThrowResourceNotFoundException_WhenAccountDoesNotExist() {
        when(accountRepository.findById(999)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
            () -> accountService.getAccountById(999));

        assertTrue(exception.getMessage().contains("999"));
        assertTrue(exception.getMessage().contains("not found"));
        verify(accountRepository, times(1)).findById(999);
    }

    @Test
    void shouldGetAccountById_WithZeroId() {
        Account zeroAccount = new Account();
        zeroAccount.setId(0);
        when(accountRepository.findById(0)).thenReturn(Optional.of(zeroAccount));

        Account result = accountService.getAccountById(0);

        assertNotNull(result);
        assertEquals(0, result.getId());
    }

    @Test
    void shouldThrowResourceNotFoundException_WithNegativeId() {
        when(accountRepository.findById(-1)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
            () -> accountService.getAccountById(-1));
    }

    @Test
    void shouldGetAccountById_WithMaxIntegerId() {
        Account maxAccount = new Account();
        maxAccount.setId(Integer.MAX_VALUE);
        when(accountRepository.findById(Integer.MAX_VALUE)).thenReturn(Optional.of(maxAccount));

        Account result = accountService.getAccountById(Integer.MAX_VALUE);

        assertNotNull(result);
        assertEquals(Integer.MAX_VALUE, result.getId());
    }

    @Test
    void shouldUpsertAccount_WithNewAccount() {
        Account newAccount = new Account();
        newAccount.setDisplayName("New Account");

        Account savedAccount = new Account();
        savedAccount.setId(2);
        savedAccount.setDisplayName("New Account");

        when(accountRepository.save(any(Account.class))).thenReturn(savedAccount);

        Account result = accountService.upsertAccount(newAccount);

        assertNotNull(result);
        assertEquals(2, result.getId());
        assertEquals("New Account", result.getDisplayName());
        verify(accountRepository, times(1)).save(any(Account.class));
    }

    @Test
    void shouldUpsertAccount_WithExistingAccount() {
        Account existingAccount = new Account();
        existingAccount.setId(1);
        existingAccount.setDisplayName("Updated Account");

        when(accountRepository.save(any(Account.class))).thenReturn(existingAccount);

        Account result = accountService.upsertAccount(existingAccount);

        assertNotNull(result);
        assertEquals(1, result.getId());
        assertEquals("Updated Account", result.getDisplayName());
        verify(accountRepository, times(1)).save(any(Account.class));
    }

    @Test
    void shouldUpsertAccount_WithNullDisplayName() {
        Account account = new Account();
        account.setDisplayName(null);

        Account savedAccount = new Account();
        savedAccount.setId(3);
        savedAccount.setDisplayName(null);

        when(accountRepository.save(any(Account.class))).thenReturn(savedAccount);

        Account result = accountService.upsertAccount(account);

        assertNotNull(result);
        assertNull(result.getDisplayName());
    }

    @Test
    void shouldUpsertAccount_WithEmptyDisplayName() {
        Account account = new Account();
        account.setDisplayName("");

        Account savedAccount = new Account();
        savedAccount.setId(4);
        savedAccount.setDisplayName("");

        when(accountRepository.save(any(Account.class))).thenReturn(savedAccount);

        Account result = accountService.upsertAccount(account);

        assertNotNull(result);
        assertEquals("", result.getDisplayName());
    }

    @Test
    void shouldUpsertAccount_WithLongDisplayName() {
        String longName = "A".repeat(100);
        Account account = new Account();
        account.setDisplayName(longName);

        Account savedAccount = new Account();
        savedAccount.setId(5);
        savedAccount.setDisplayName(longName);

        when(accountRepository.save(any(Account.class))).thenReturn(savedAccount);

        Account result = accountService.upsertAccount(account);

        assertNotNull(result);
        assertEquals(longName, result.getDisplayName());
    }

    @Test
    void shouldUpsertAccount_WithSpecialCharactersInDisplayName() {
        String specialName = "Test@#$%^&*()_+-=[]{}|;':\",./<>?";
        Account account = new Account();
        account.setDisplayName(specialName);

        Account savedAccount = new Account();
        savedAccount.setId(6);
        savedAccount.setDisplayName(specialName);

        when(accountRepository.save(any(Account.class))).thenReturn(savedAccount);

        Account result = accountService.upsertAccount(account);

        assertNotNull(result);
        assertEquals(specialName, result.getDisplayName());
    }

    @Test
    void shouldUpsertAccount_WithUnicodeCharactersInDisplayName() {
        String unicodeName = "测试账户 テスト アカウント";
        Account account = new Account();
        account.setDisplayName(unicodeName);

        Account savedAccount = new Account();
        savedAccount.setId(7);
        savedAccount.setDisplayName(unicodeName);

        when(accountRepository.save(any(Account.class))).thenReturn(savedAccount);

        Account result = accountService.upsertAccount(account);

        assertNotNull(result);
        assertEquals(unicodeName, result.getDisplayName());
    }
}
