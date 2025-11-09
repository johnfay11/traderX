package finos.traderx.accountservice.controller;

import finos.traderx.accountservice.exceptions.ResourceNotFoundException;
import finos.traderx.accountservice.model.AccountUser;
import finos.traderx.accountservice.model.Person;
import finos.traderx.accountservice.service.AccountUserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountUserControllerTest {

    @Mock
    private AccountUserService accountUserService;

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private AccountUserController accountUserController;

    private AccountUser testAccountUser;
    private Person testPerson;

    @BeforeEach
    void setUp() {
        testAccountUser = new AccountUser();
        testAccountUser.setAccountId(1);
        testAccountUser.setUsername("testuser");

        testPerson = new Person();
        testPerson.setLogonId("testuser");
        testPerson.setFullName("Test User");
        testPerson.setEmail("test@example.com");

        ReflectionTestUtils.setField(accountUserController, "restTemplate", restTemplate);
        ReflectionTestUtils.setField(accountUserController, "peopleServiceAddress", "http://localhost:8080");
    }

    @Test
    void shouldGetAccountUserById_WhenAccountUserExists() {
        when(accountUserService.getAccountUserById(1)).thenReturn(testAccountUser);

        ResponseEntity<AccountUser> response = accountUserController.getAccountUserById(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().getAccountId());
        assertEquals("testuser", response.getBody().getUsername());
        verify(accountUserService, times(1)).getAccountUserById(1);
    }

    @Test
    void shouldThrowResourceNotFoundException_WhenAccountUserDoesNotExist() {
        when(accountUserService.getAccountUserById(999)).thenThrow(new ResourceNotFoundException("AccountUser with id 999not found"));

        assertThrows(ResourceNotFoundException.class, () -> accountUserController.getAccountUserById(999));
        verify(accountUserService, times(1)).getAccountUserById(999);
    }

    @Test
    void shouldGetAccountUserById_WithZeroId() {
        AccountUser zeroUser = new AccountUser();
        zeroUser.setAccountId(0);
        when(accountUserService.getAccountUserById(0)).thenReturn(zeroUser);

        ResponseEntity<AccountUser> response = accountUserController.getAccountUserById(0);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    @Test
    void shouldGetAccountUserById_WithNegativeId() {
        when(accountUserService.getAccountUserById(-1)).thenThrow(new ResourceNotFoundException("AccountUser with id -1not found"));

        assertThrows(ResourceNotFoundException.class, () -> accountUserController.getAccountUserById(-1));
    }

    @Test
    void shouldCreateAccountUser_WhenPersonExists() {
        AccountUser newAccountUser = new AccountUser();
        newAccountUser.setAccountId(1);
        newAccountUser.setUsername("newuser");

        when(restTemplate.getForEntity(anyString(), eq(Person.class)))
            .thenReturn(ResponseEntity.ok(testPerson));
        when(accountUserService.upsertAccountUser(any(AccountUser.class))).thenReturn(newAccountUser);

        ResponseEntity<AccountUser> response = accountUserController.createAccountUser(newAccountUser);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("newuser", response.getBody().getUsername());
        verify(accountUserService, times(1)).upsertAccountUser(any(AccountUser.class));
    }

    @Test
    void shouldThrowResourceNotFoundException_WhenPersonDoesNotExist() {
        AccountUser newAccountUser = new AccountUser();
        newAccountUser.setAccountId(1);
        newAccountUser.setUsername("nonexistent");

        when(restTemplate.getForEntity(anyString(), eq(Person.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND));

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, 
            () -> accountUserController.createAccountUser(newAccountUser));
        
        assertTrue(exception.getMessage().contains("not found in People service"));
        verify(accountUserService, never()).upsertAccountUser(any(AccountUser.class));
    }

    @Test
    void shouldThrowResourceNotFoundException_WhenPeopleServiceReturns500() {
        AccountUser newAccountUser = new AccountUser();
        newAccountUser.setAccountId(1);
        newAccountUser.setUsername("erroruser");

        when(restTemplate.getForEntity(anyString(), eq(Person.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.INTERNAL_SERVER_ERROR));

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, 
            () -> accountUserController.createAccountUser(newAccountUser));
        
        assertTrue(exception.getMessage().contains("not found in People service"));
        verify(accountUserService, never()).upsertAccountUser(any(AccountUser.class));
    }

    @Test
    void shouldCreateAccountUser_WithNullUsername() {
        AccountUser newAccountUser = new AccountUser();
        newAccountUser.setAccountId(1);
        newAccountUser.setUsername(null);

        when(restTemplate.getForEntity(anyString(), eq(Person.class)))
            .thenReturn(ResponseEntity.ok(testPerson));
        when(accountUserService.upsertAccountUser(any(AccountUser.class))).thenReturn(newAccountUser);

        ResponseEntity<AccountUser> response = accountUserController.createAccountUser(newAccountUser);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(accountUserService, times(1)).upsertAccountUser(any(AccountUser.class));
    }

    @Test
    void shouldCreateAccountUser_WithEmptyUsername() {
        AccountUser newAccountUser = new AccountUser();
        newAccountUser.setAccountId(1);
        newAccountUser.setUsername("");

        when(restTemplate.getForEntity(anyString(), eq(Person.class)))
            .thenReturn(ResponseEntity.ok(testPerson));
        when(accountUserService.upsertAccountUser(any(AccountUser.class))).thenReturn(newAccountUser);

        ResponseEntity<AccountUser> response = accountUserController.createAccountUser(newAccountUser);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(accountUserService, times(1)).upsertAccountUser(any(AccountUser.class));
    }

    @Test
    void shouldUpdateAccountUser_WithValidAccountUser() {
        AccountUser updatedAccountUser = new AccountUser();
        updatedAccountUser.setAccountId(1);
        updatedAccountUser.setUsername("updateduser");

        when(accountUserService.upsertAccountUser(any(AccountUser.class))).thenReturn(updatedAccountUser);

        ResponseEntity<AccountUser> response = accountUserController.updateAccountUser(updatedAccountUser);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("updateduser", response.getBody().getUsername());
        verify(accountUserService, times(1)).upsertAccountUser(any(AccountUser.class));
    }

    @Test
    void shouldUpdateAccountUser_WithNullUsername() {
        AccountUser updatedAccountUser = new AccountUser();
        updatedAccountUser.setAccountId(1);
        updatedAccountUser.setUsername(null);

        when(accountUserService.upsertAccountUser(any(AccountUser.class))).thenReturn(updatedAccountUser);

        ResponseEntity<AccountUser> response = accountUserController.updateAccountUser(updatedAccountUser);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertNull(response.getBody().getUsername());
    }

    @Test
    void shouldGetAllAccountUsers_WhenAccountUsersExist() {
        AccountUser user1 = new AccountUser();
        user1.setAccountId(1);
        user1.setUsername("user1");

        AccountUser user2 = new AccountUser();
        user2.setAccountId(2);
        user2.setUsername("user2");

        List<AccountUser> users = Arrays.asList(user1, user2);
        when(accountUserService.getAllAccountUsers()).thenReturn(users);

        ResponseEntity<List<AccountUser>> response = accountUserController.getAllAccountUsers();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
        assertEquals("user1", response.getBody().get(0).getUsername());
        assertEquals("user2", response.getBody().get(1).getUsername());
        verify(accountUserService, times(1)).getAllAccountUsers();
    }

    @Test
    void shouldGetAllAccountUsers_WhenNoAccountUsersExist() {
        when(accountUserService.getAllAccountUsers()).thenReturn(Collections.emptyList());

        ResponseEntity<List<AccountUser>> response = accountUserController.getAllAccountUsers();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());
        verify(accountUserService, times(1)).getAllAccountUsers();
    }

    @Test
    void shouldHandleResourceNotFoundException_WithCorrectStatusAndMessage() {
        ResourceNotFoundException exception = new ResourceNotFoundException("AccountUser not found");

        ResponseEntity<String> response = accountUserController.resourceNotFoundExceptionMapper(exception);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("AccountUser not found", response.getBody());
    }

    @Test
    void shouldHandleResourceNotFoundException_WithNullMessage() {
        ResourceNotFoundException exception = new ResourceNotFoundException(null);

        ResponseEntity<String> response = accountUserController.resourceNotFoundExceptionMapper(exception);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void shouldHandleGeneralException_WithCorrectStatusAndMessage() {
        Exception exception = new Exception("Internal error");

        ResponseEntity<String> response = accountUserController.generalError(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals("Internal error", response.getBody());
    }

    @Test
    void shouldHandleGeneralException_WithNullMessage() {
        Exception exception = new Exception((String) null);

        ResponseEntity<String> response = accountUserController.generalError(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void shouldHandleRuntimeException() {
        RuntimeException exception = new RuntimeException("Runtime error");

        ResponseEntity<String> response = accountUserController.generalError(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals("Runtime error", response.getBody());
    }
}
