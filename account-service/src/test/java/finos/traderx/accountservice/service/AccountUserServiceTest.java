package finos.traderx.accountservice.service;

import finos.traderx.accountservice.exceptions.ResourceNotFoundException;
import finos.traderx.accountservice.model.Account;
import finos.traderx.accountservice.model.AccountUser;
import finos.traderx.accountservice.repository.AccountRepository;
import finos.traderx.accountservice.repository.AccountUserRepository;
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
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountUserServiceTest {

    @Mock
    private AccountUserRepository accountUserRepository;

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private AccountUserService accountUserService;

    private AccountUser testAccountUser;
    private Account testAccount;

    @BeforeEach
    void setUp() {
        testAccountUser = new AccountUser();
        testAccountUser.setAccountId(1);
        testAccountUser.setUsername("testuser");

        testAccount = new Account();
        testAccount.setId(1);
        testAccount.setDisplayName("Test Account");
    }

    @Test
    void shouldGetAllAccountUsers_WhenAccountUsersExist() {
        AccountUser user1 = new AccountUser();
        user1.setAccountId(1);
        user1.setUsername("user1");

        AccountUser user2 = new AccountUser();
        user2.setAccountId(2);
        user2.setUsername("user2");

        when(accountUserRepository.findAll()).thenReturn(Arrays.asList(user1, user2));

        List<AccountUser> result = accountUserService.getAllAccountUsers();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("user1", result.get(0).getUsername());
        assertEquals("user2", result.get(1).getUsername());
        verify(accountUserRepository, times(1)).findAll();
    }

    @Test
    void shouldGetAllAccountUsers_WhenNoAccountUsersExist() {
        when(accountUserRepository.findAll()).thenReturn(Collections.emptyList());

        List<AccountUser> result = accountUserService.getAllAccountUsers();

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(accountUserRepository, times(1)).findAll();
    }

    @Test
    void shouldGetAllAccountUsers_WithSingleAccountUser() {
        when(accountUserRepository.findAll()).thenReturn(Collections.singletonList(testAccountUser));

        List<AccountUser> result = accountUserService.getAllAccountUsers();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("testuser", result.get(0).getUsername());
    }

    @Test
    void shouldGetAllAccountUsers_WithMultipleAccountUsers() {
        AccountUser user1 = new AccountUser();
        user1.setAccountId(1);
        AccountUser user2 = new AccountUser();
        user2.setAccountId(2);
        AccountUser user3 = new AccountUser();
        user3.setAccountId(3);

        when(accountUserRepository.findAll()).thenReturn(Arrays.asList(user1, user2, user3));

        List<AccountUser> result = accountUserService.getAllAccountUsers();

        assertNotNull(result);
        assertEquals(3, result.size());
    }

    @Test
    void shouldGetAccountUserById_WhenAccountUserExists() {
        when(accountUserRepository.findById(1)).thenReturn(Optional.of(testAccountUser));

        AccountUser result = accountUserService.getAccountUserById(1);

        assertNotNull(result);
        assertEquals(1, result.getAccountId());
        assertEquals("testuser", result.getUsername());
        verify(accountUserRepository, times(1)).findById(1);
    }

    @Test
    void shouldThrowResourceNotFoundException_WhenAccountUserDoesNotExist() {
        when(accountUserRepository.findById(999)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
            () -> accountUserService.getAccountUserById(999));

        assertTrue(exception.getMessage().contains("999"));
        assertTrue(exception.getMessage().contains("not found"));
        verify(accountUserRepository, times(1)).findById(999);
    }

    @Test
    void shouldGetAccountUserById_WithZeroId() {
        AccountUser zeroUser = new AccountUser();
        zeroUser.setAccountId(0);
        when(accountUserRepository.findById(0)).thenReturn(Optional.of(zeroUser));

        AccountUser result = accountUserService.getAccountUserById(0);

        assertNotNull(result);
        assertEquals(0, result.getAccountId());
    }

    @Test
    void shouldThrowResourceNotFoundException_WithNegativeId() {
        when(accountUserRepository.findById(-1)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
            () -> accountUserService.getAccountUserById(-1));
    }

    @Test
    void shouldGetAccountUserById_WithMaxIntegerId() {
        AccountUser maxUser = new AccountUser();
        maxUser.setAccountId(Integer.MAX_VALUE);
        when(accountUserRepository.findById(Integer.MAX_VALUE)).thenReturn(Optional.of(maxUser));

        AccountUser result = accountUserService.getAccountUserById(Integer.MAX_VALUE);

        assertNotNull(result);
        assertEquals(Integer.MAX_VALUE, result.getAccountId());
    }

    @Test
    void shouldUpsertAccountUser_WhenAccountExists() {
        when(accountRepository.findById(1)).thenReturn(Optional.of(testAccount));
        when(accountUserRepository.save(any(AccountUser.class))).thenReturn(testAccountUser);

        AccountUser result = accountUserService.upsertAccountUser(testAccountUser);

        assertNotNull(result);
        assertEquals(1, result.getAccountId());
        assertEquals("testuser", result.getUsername());
        verify(accountRepository, times(1)).findById(1);
        verify(accountUserRepository, times(1)).save(any(AccountUser.class));
    }

    @Test
    void shouldThrowResourceNotFoundException_WhenAccountDoesNotExist() {
        when(accountRepository.findById(999)).thenReturn(Optional.empty());

        AccountUser newUser = new AccountUser();
        newUser.setAccountId(999);
        newUser.setUsername("newuser");

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
            () -> accountUserService.upsertAccountUser(newUser));

        assertTrue(exception.getMessage().contains("999"));
        assertTrue(exception.getMessage().contains("not found"));
        verify(accountRepository, times(1)).findById(999);
        verify(accountUserRepository, never()).save(any(AccountUser.class));
    }

    @Test
    void shouldUpsertAccountUser_WithNullUsername() {
        AccountUser user = new AccountUser();
        user.setAccountId(1);
        user.setUsername(null);

        when(accountRepository.findById(1)).thenReturn(Optional.of(testAccount));
        when(accountUserRepository.save(any(AccountUser.class))).thenReturn(user);

        AccountUser result = accountUserService.upsertAccountUser(user);

        assertNotNull(result);
        assertNull(result.getUsername());
    }

    @Test
    void shouldUpsertAccountUser_WithEmptyUsername() {
        AccountUser user = new AccountUser();
        user.setAccountId(1);
        user.setUsername("");

        when(accountRepository.findById(1)).thenReturn(Optional.of(testAccount));
        when(accountUserRepository.save(any(AccountUser.class))).thenReturn(user);

        AccountUser result = accountUserService.upsertAccountUser(user);

        assertNotNull(result);
        assertEquals("", result.getUsername());
    }

    @Test
    void shouldUpsertAccountUser_WithLongUsername() {
        String longUsername = "a".repeat(100);
        AccountUser user = new AccountUser();
        user.setAccountId(1);
        user.setUsername(longUsername);

        when(accountRepository.findById(1)).thenReturn(Optional.of(testAccount));
        when(accountUserRepository.save(any(AccountUser.class))).thenReturn(user);

        AccountUser result = accountUserService.upsertAccountUser(user);

        assertNotNull(result);
        assertEquals(longUsername, result.getUsername());
    }

    @Test
    void shouldUpsertAccountUser_WithSpecialCharactersInUsername() {
        String specialUsername = "user@test.com";
        AccountUser user = new AccountUser();
        user.setAccountId(1);
        user.setUsername(specialUsername);

        when(accountRepository.findById(1)).thenReturn(Optional.of(testAccount));
        when(accountUserRepository.save(any(AccountUser.class))).thenReturn(user);

        AccountUser result = accountUserService.upsertAccountUser(user);

        assertNotNull(result);
        assertEquals(specialUsername, result.getUsername());
    }

    @Test
    void shouldUpsertAccountUser_WithZeroAccountId() {
        AccountUser user = new AccountUser();
        user.setAccountId(0);
        user.setUsername("user");

        Account zeroAccount = new Account();
        zeroAccount.setId(0);

        when(accountRepository.findById(0)).thenReturn(Optional.of(zeroAccount));
        when(accountUserRepository.save(any(AccountUser.class))).thenReturn(user);

        AccountUser result = accountUserService.upsertAccountUser(user);

        assertNotNull(result);
        assertEquals(0, result.getAccountId());
    }

    @Test
    void shouldThrowResourceNotFoundException_WithNegativeAccountId() {
        AccountUser user = new AccountUser();
        user.setAccountId(-1);
        user.setUsername("user");

        when(accountRepository.findById(-1)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
            () -> accountUserService.upsertAccountUser(user));
    }

    @Test
    void shouldUpsertAccountUser_UpdateExistingUser() {
        AccountUser existingUser = new AccountUser();
        existingUser.setAccountId(1);
        existingUser.setUsername("updateduser");

        when(accountRepository.findById(1)).thenReturn(Optional.of(testAccount));
        when(accountUserRepository.save(any(AccountUser.class))).thenReturn(existingUser);

        AccountUser result = accountUserService.upsertAccountUser(existingUser);

        assertNotNull(result);
        assertEquals("updateduser", result.getUsername());
    }
}
