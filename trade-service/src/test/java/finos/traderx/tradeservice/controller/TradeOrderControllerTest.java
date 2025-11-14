package finos.traderx.tradeservice.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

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

import finos.traderx.messaging.PubSubException;
import finos.traderx.messaging.Publisher;
import finos.traderx.tradeservice.exceptions.ResourceNotFoundException;
import finos.traderx.tradeservice.model.Account;
import finos.traderx.tradeservice.model.Security;
import finos.traderx.tradeservice.model.TradeOrder;
import finos.traderx.tradeservice.model.TradeSide;

@ExtendWith(MockitoExtension.class)
class TradeOrderControllerTest {

    @Mock
    private Publisher<TradeOrder> tradePublisher;

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private TradeOrderController tradeOrderController;

    private static final String REFERENCE_DATA_SERVICE_URL = "http://reference-data:18085";
    private static final String ACCOUNT_SERVICE_URL = "http://account-service:18088";

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(tradeOrderController, "restTemplate", restTemplate);
        ReflectionTestUtils.setField(tradeOrderController, "referenceDataServiceAddress", REFERENCE_DATA_SERVICE_URL);
        ReflectionTestUtils.setField(tradeOrderController, "accountServiceAddress", ACCOUNT_SERVICE_URL);
    }

    @Test
    void createTradeOrder_validTradeOrder_returnsOkResponse() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("1", 123, "AAPL", TradeSide.Buy, 100);
        Security security = new Security("AAPL", "Apple Inc.");
        Account account = new Account(123, "Test Account");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
            eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/123"),
            eq(Account.class)))
            .thenReturn(ResponseEntity.ok(account));

        doNothing().when(tradePublisher).publish(eq("/trades"), any(TradeOrder.class));

        ResponseEntity<TradeOrder> response = tradeOrderController.createTradeOrder(tradeOrder);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(tradeOrder, response.getBody());
        verify(tradePublisher, times(1)).publish(eq("/trades"), eq(tradeOrder));
    }

    @Test
    void createTradeOrder_invalidTicker_throwsResourceNotFoundException() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("1", 123, "INVALID", TradeSide.Buy, 100);

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/INVALID"),
            eq(Security.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND));

        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> tradeOrderController.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("INVALID"));
        assertTrue(exception.getMessage().contains("not found in Reference data service"));
        verify(tradePublisher, never()).publish(anyString(), any(TradeOrder.class));
    }

    @Test
    void createTradeOrder_invalidAccount_throwsResourceNotFoundException() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("1", 999, "AAPL", TradeSide.Buy, 100);
        Security security = new Security("AAPL", "Apple Inc.");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
            eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/999"),
            eq(Account.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND));

        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> tradeOrderController.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("999"));
        assertTrue(exception.getMessage().contains("not found in Account service"));
        verify(tradePublisher, never()).publish(anyString(), any(TradeOrder.class));
    }

    @Test
    void createTradeOrder_publisherThrowsException_throwsRuntimeException() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("1", 123, "AAPL", TradeSide.Buy, 100);
        Security security = new Security("AAPL", "Apple Inc.");
        Account account = new Account(123, "Test Account");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
            eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/123"),
            eq(Account.class)))
            .thenReturn(ResponseEntity.ok(account));

        doThrow(new PubSubException("Connection failed"))
            .when(tradePublisher).publish(eq("/trades"), any(TradeOrder.class));

        RuntimeException exception = assertThrows(
            RuntimeException.class,
            () -> tradeOrderController.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("Failed to publish trade order"));
        assertTrue(exception.getCause() instanceof PubSubException);
    }

    @Test
    void createTradeOrder_referenceDataServiceReturnsNonNotFoundError_throwsResourceNotFoundException() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("1", 123, "AAPL", TradeSide.Buy, 100);

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
            eq(Security.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.INTERNAL_SERVER_ERROR));

        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> tradeOrderController.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("AAPL"));
        assertTrue(exception.getMessage().contains("not found in Reference data service"));
        verify(tradePublisher, never()).publish(anyString(), any(TradeOrder.class));
    }

    @Test
    void createTradeOrder_accountServiceReturnsNonNotFoundError_throwsResourceNotFoundException() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("1", 123, "AAPL", TradeSide.Buy, 100);
        Security security = new Security("AAPL", "Apple Inc.");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
            eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/123"),
            eq(Account.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.BAD_REQUEST));

        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> tradeOrderController.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("123"));
        assertTrue(exception.getMessage().contains("not found in Account service"));
        verify(tradePublisher, never()).publish(anyString(), any(TradeOrder.class));
    }

    @Test
    void createTradeOrder_sellSideTradeOrder_returnsOkResponse() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("2", 456, "GOOGL", TradeSide.Sell, 50);
        Security security = new Security("GOOGL", "Alphabet Inc.");
        Account account = new Account(456, "Another Account");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/GOOGL"),
            eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/456"),
            eq(Account.class)))
            .thenReturn(ResponseEntity.ok(account));

        doNothing().when(tradePublisher).publish(eq("/trades"), any(TradeOrder.class));

        ResponseEntity<TradeOrder> response = tradeOrderController.createTradeOrder(tradeOrder);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(tradeOrder, response.getBody());
        verify(tradePublisher, times(1)).publish(eq("/trades"), eq(tradeOrder));
    }

    @Test
    void createTradeOrder_nullSecurity_throwsResourceNotFoundException() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("1", 123, null, TradeSide.Buy, 100);

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/null"),
            eq(Security.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND));

        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> tradeOrderController.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("null"));
        assertTrue(exception.getMessage().contains("not found in Reference data service"));
        verify(tradePublisher, never()).publish(anyString(), any(TradeOrder.class));
    }

    @Test
    void createTradeOrder_nullAccountId_throwsResourceNotFoundException() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder();
        ReflectionTestUtils.setField(tradeOrder, "security", "AAPL");
        ReflectionTestUtils.setField(tradeOrder, "accountId", null);
        ReflectionTestUtils.setField(tradeOrder, "side", TradeSide.Buy);
        ReflectionTestUtils.setField(tradeOrder, "quantity", 100);

        Security security = new Security("AAPL", "Apple Inc.");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
            eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/null"),
            eq(Account.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND));

        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> tradeOrderController.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("null"));
        assertTrue(exception.getMessage().contains("not found in Account service"));
        verify(tradePublisher, never()).publish(anyString(), any(TradeOrder.class));
    }

    @Test
    void createTradeOrder_emptySecurityString_throwsResourceNotFoundException() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("1", 123, "", TradeSide.Buy, 100);

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/"),
            eq(Security.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND));

        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> tradeOrderController.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("not found in Reference data service"));
        verify(tradePublisher, never()).publish(anyString(), any(TradeOrder.class));
    }

    @Test
    void createTradeOrder_zeroQuantity_returnsOkResponse() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("3", 789, "MSFT", TradeSide.Buy, 0);
        Security security = new Security("MSFT", "Microsoft Corporation");
        Account account = new Account(789, "Zero Quantity Account");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/MSFT"),
            eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/789"),
            eq(Account.class)))
            .thenReturn(ResponseEntity.ok(account));

        doNothing().when(tradePublisher).publish(eq("/trades"), any(TradeOrder.class));

        ResponseEntity<TradeOrder> response = tradeOrderController.createTradeOrder(tradeOrder);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(tradeOrder, response.getBody());
        verify(tradePublisher, times(1)).publish(eq("/trades"), eq(tradeOrder));
    }

    @Test
    void createTradeOrder_negativeQuantity_returnsOkResponse() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("4", 321, "TSLA", TradeSide.Sell, -10);
        Security security = new Security("TSLA", "Tesla Inc.");
        Account account = new Account(321, "Negative Quantity Account");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/TSLA"),
            eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/321"),
            eq(Account.class)))
            .thenReturn(ResponseEntity.ok(account));

        doNothing().when(tradePublisher).publish(eq("/trades"), any(TradeOrder.class));

        ResponseEntity<TradeOrder> response = tradeOrderController.createTradeOrder(tradeOrder);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(tradeOrder, response.getBody());
        verify(tradePublisher, times(1)).publish(eq("/trades"), eq(tradeOrder));
    }

    @Test
    void createTradeOrder_largeQuantity_returnsOkResponse() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("5", 555, "AMZN", TradeSide.Buy, Integer.MAX_VALUE);
        Security security = new Security("AMZN", "Amazon.com Inc.");
        Account account = new Account(555, "Large Quantity Account");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AMZN"),
            eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/555"),
            eq(Account.class)))
            .thenReturn(ResponseEntity.ok(account));

        doNothing().when(tradePublisher).publish(eq("/trades"), any(TradeOrder.class));

        ResponseEntity<TradeOrder> response = tradeOrderController.createTradeOrder(tradeOrder);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(tradeOrder, response.getBody());
        verify(tradePublisher, times(1)).publish(eq("/trades"), eq(tradeOrder));
    }

    @Test
    void createTradeOrder_specialCharactersInTicker_throwsResourceNotFoundException() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("6", 123, "AA@PL", TradeSide.Buy, 100);

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AA@PL"),
            eq(Security.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND));

        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> tradeOrderController.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("AA@PL"));
        assertTrue(exception.getMessage().contains("not found in Reference data service"));
        verify(tradePublisher, never()).publish(anyString(), any(TradeOrder.class));
    }

    @Test
    void createTradeOrder_lowercaseTicker_returnsOkResponse() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("7", 123, "aapl", TradeSide.Buy, 100);
        Security security = new Security("aapl", "Apple Inc.");
        Account account = new Account(123, "Test Account");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/aapl"),
            eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/123"),
            eq(Account.class)))
            .thenReturn(ResponseEntity.ok(account));

        doNothing().when(tradePublisher).publish(eq("/trades"), any(TradeOrder.class));

        ResponseEntity<TradeOrder> response = tradeOrderController.createTradeOrder(tradeOrder);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(tradeOrder, response.getBody());
        verify(tradePublisher, times(1)).publish(eq("/trades"), eq(tradeOrder));
    }
}
