package finos.traderx.accountservice.controller;

import finos.traderx.accountservice.exceptions.ResourceNotFoundException;
import finos.traderx.accountservice.model.Account;
import finos.traderx.accountservice.service.AccountService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountControllerTest {

    @Mock
    private AccountService accountService;

    @InjectMocks
    private AccountController accountController;

    private Account testAccount;

    @BeforeEach
    void setUp() {
        testAccount = new Account();
        testAccount.setId(1);
        testAccount.setDisplayName("Test Account");
    }

    @Test
    void shouldGetAccountById_WhenAccountExists() {
        when(accountService.getAccountById(1)).thenReturn(testAccount);

        ResponseEntity<Account> response = accountController.getAccountById(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().getId());
        assertEquals("Test Account", response.getBody().getDisplayName());
        verify(accountService, times(1)).getAccountById(1);
    }

    @Test
    void shouldThrowResourceNotFoundException_WhenAccountDoesNotExist() {
        when(accountService.getAccountById(999)).thenThrow(new ResourceNotFoundException("Account with id 999not found"));

        assertThrows(ResourceNotFoundException.class, () -> accountController.getAccountById(999));
        verify(accountService, times(1)).getAccountById(999);
    }

    @Test
    void shouldGetAccountById_WithZeroId() {
        Account zeroAccount = new Account();
        zeroAccount.setId(0);
        when(accountService.getAccountById(0)).thenReturn(zeroAccount);

        ResponseEntity<Account> response = accountController.getAccountById(0);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(0, response.getBody().getId());
    }

    @Test
    void shouldGetAccountById_WithNegativeId() {
        when(accountService.getAccountById(-1)).thenThrow(new ResourceNotFoundException("Account with id -1not found"));

        assertThrows(ResourceNotFoundException.class, () -> accountController.getAccountById(-1));
    }

    @Test
    void shouldCreateAccount_WithValidAccount() {
        Account newAccount = new Account();
        newAccount.setDisplayName("New Account");
        
        Account savedAccount = new Account();
        savedAccount.setId(2);
        savedAccount.setDisplayName("New Account");
        
        when(accountService.upsertAccount(any(Account.class))).thenReturn(savedAccount);

        ResponseEntity<Account> response = accountController.createAccount(newAccount);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().getId());
        assertEquals("New Account", response.getBody().getDisplayName());
        verify(accountService, times(1)).upsertAccount(any(Account.class));
    }

    @Test
    void shouldCreateAccount_WithNullDisplayName() {
        Account newAccount = new Account();
        newAccount.setDisplayName(null);
        
        Account savedAccount = new Account();
        savedAccount.setId(3);
        savedAccount.setDisplayName(null);
        
        when(accountService.upsertAccount(any(Account.class))).thenReturn(savedAccount);

        ResponseEntity<Account> response = accountController.createAccount(newAccount);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertNull(response.getBody().getDisplayName());
    }

    @Test
    void shouldCreateAccount_WithEmptyDisplayName() {
        Account newAccount = new Account();
        newAccount.setDisplayName("");
        
        Account savedAccount = new Account();
        savedAccount.setId(4);
        savedAccount.setDisplayName("");
        
        when(accountService.upsertAccount(any(Account.class))).thenReturn(savedAccount);

        ResponseEntity<Account> response = accountController.createAccount(newAccount);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("", response.getBody().getDisplayName());
    }

    @Test
    void shouldCreateAccount_WithLongDisplayName() {
        String longName = "A".repeat(100);
        Account newAccount = new Account();
        newAccount.setDisplayName(longName);
        
        Account savedAccount = new Account();
        savedAccount.setId(5);
        savedAccount.setDisplayName(longName);
        
        when(accountService.upsertAccount(any(Account.class))).thenReturn(savedAccount);

        ResponseEntity<Account> response = accountController.createAccount(newAccount);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(longName, response.getBody().getDisplayName());
    }

    @Test
    void shouldUpdateAccount_WithValidAccount() {
        Account updatedAccount = new Account();
        updatedAccount.setId(1);
        updatedAccount.setDisplayName("Updated Account");
        
        when(accountService.upsertAccount(any(Account.class))).thenReturn(updatedAccount);

        ResponseEntity<Account> response = accountController.updateAccount(updatedAccount);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().getId());
        assertEquals("Updated Account", response.getBody().getDisplayName());
        verify(accountService, times(1)).upsertAccount(any(Account.class));
    }

    @Test
    void shouldUpdateAccount_WithNullDisplayName() {
        Account updatedAccount = new Account();
        updatedAccount.setId(1);
        updatedAccount.setDisplayName(null);
        
        when(accountService.upsertAccount(any(Account.class))).thenReturn(updatedAccount);

        ResponseEntity<Account> response = accountController.updateAccount(updatedAccount);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertNull(response.getBody().getDisplayName());
    }

    @Test
    void shouldGetAllAccounts_WhenAccountsExist() {
        Account account1 = new Account();
        account1.setId(1);
        account1.setDisplayName("Account 1");
        
        Account account2 = new Account();
        account2.setId(2);
        account2.setDisplayName("Account 2");
        
        List<Account> accounts = Arrays.asList(account1, account2);
        when(accountService.getAllAccount()).thenReturn(accounts);

        ResponseEntity<List<Account>> response = accountController.getAllAccount();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
        assertEquals("Account 1", response.getBody().get(0).getDisplayName());
        assertEquals("Account 2", response.getBody().get(1).getDisplayName());
        verify(accountService, times(1)).getAllAccount();
    }

    @Test
    void shouldGetAllAccounts_WhenNoAccountsExist() {
        when(accountService.getAllAccount()).thenReturn(Collections.emptyList());

        ResponseEntity<List<Account>> response = accountController.getAllAccount();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());
        verify(accountService, times(1)).getAllAccount();
    }

    @Test
    void shouldHandleResourceNotFoundException_WithCorrectStatusAndMessage() {
        ResourceNotFoundException exception = new ResourceNotFoundException("Account not found");

        ResponseEntity<String> response = accountController.resourceNotFoundExceptionMapper(exception);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("Account not found", response.getBody());
    }

    @Test
    void shouldHandleResourceNotFoundException_WithNullMessage() {
        ResourceNotFoundException exception = new ResourceNotFoundException(null);

        ResponseEntity<String> response = accountController.resourceNotFoundExceptionMapper(exception);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void shouldHandleGeneralException_WithCorrectStatusAndMessage() {
        Exception exception = new Exception("Internal error");

        ResponseEntity<String> response = accountController.generalError(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals("Internal error", response.getBody());
    }

    @Test
    void shouldHandleGeneralException_WithNullMessage() {
        Exception exception = new Exception((String) null);

        ResponseEntity<String> response = accountController.generalError(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void shouldHandleRuntimeException() {
        RuntimeException exception = new RuntimeException("Runtime error");

        ResponseEntity<String> response = accountController.generalError(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals("Runtime error", response.getBody());
    }

    @Test
    void shouldHandleNullPointerException() {
        NullPointerException exception = new NullPointerException("Null pointer");

        ResponseEntity<String> response = accountController.generalError(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals("Null pointer", response.getBody());
    }
}
