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
        ReflectionTestUtils.setField(tradeOrderController, "referenceDataServiceAddress", REFERENCE_DATA_SERVICE_URL);
        ReflectionTestUtils.setField(tradeOrderController, "accountServiceAddress", ACCOUNT_SERVICE_URL);
        ReflectionTestUtils.setField(tradeOrderController, "restTemplate", restTemplate);
    }

    @Test
    void testCreateTradeOrder_ValidTickerAndAccount_ReturnsOk() throws PubSubException {
        TradeOrder tradeOrder = createValidTradeOrder();
        Security security = new Security("AAPL", "Apple Inc.");
        Account account = new Account(1, "Test Account");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
            eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/1"),
            eq(Account.class)))
            .thenReturn(ResponseEntity.ok(account));

        doNothing().when(tradePublisher).publish(eq("/trades"), eq(tradeOrder));

        ResponseEntity<TradeOrder> response = tradeOrderController.createTradeOrder(tradeOrder);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(tradeOrder, response.getBody());
        verify(tradePublisher, times(1)).publish("/trades", tradeOrder);
    }

    @Test
    void testCreateTradeOrder_InvalidTicker_ThrowsResourceNotFoundException() throws PubSubException {
        TradeOrder tradeOrder = createValidTradeOrder();

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
            eq(Security.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND));

        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> tradeOrderController.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("AAPL"));
        assertTrue(exception.getMessage().contains("not found in Reference data service"));
        verify(tradePublisher, never()).publish(anyString(), any());
    }

    @Test
    void testCreateTradeOrder_InvalidAccount_ThrowsResourceNotFoundException() throws PubSubException {
        TradeOrder tradeOrder = createValidTradeOrder();
        Security security = new Security("AAPL", "Apple Inc.");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
            eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/1"),
            eq(Account.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND));

        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> tradeOrderController.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("1"));
        assertTrue(exception.getMessage().contains("not found in Account service"));
        verify(tradePublisher, never()).publish(anyString(), any());
    }

    @Test
    void testCreateTradeOrder_PublishFails_ThrowsRuntimeException() throws PubSubException {
        TradeOrder tradeOrder = createValidTradeOrder();
        Security security = new Security("AAPL", "Apple Inc.");
        Account account = new Account(1, "Test Account");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
            eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/1"),
            eq(Account.class)))
            .thenReturn(ResponseEntity.ok(account));

        doThrow(new PubSubException("Connection failed"))
            .when(tradePublisher).publish(eq("/trades"), eq(tradeOrder));

        RuntimeException exception = assertThrows(
            RuntimeException.class,
            () -> tradeOrderController.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("Failed to publish trade order"));
        assertNotNull(exception.getCause());
        assertTrue(exception.getCause() instanceof PubSubException);
    }

    @Test
    void testCreateTradeOrder_TickerValidationNon404Error_ThrowsResourceNotFoundException() throws PubSubException {
        TradeOrder tradeOrder = createValidTradeOrder();

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
            eq(Security.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.INTERNAL_SERVER_ERROR));

        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> tradeOrderController.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("AAPL"));
        verify(tradePublisher, never()).publish(anyString(), any());
    }

    @Test
    void testCreateTradeOrder_AccountValidationNon404Error_ThrowsResourceNotFoundException() throws PubSubException {
        TradeOrder tradeOrder = createValidTradeOrder();
        Security security = new Security("AAPL", "Apple Inc.");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
            eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/1"),
            eq(Account.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.BAD_REQUEST));

        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> tradeOrderController.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("1"));
        verify(tradePublisher, never()).publish(anyString(), any());
    }

    @Test
    void testCreateTradeOrder_NullSecurity_ThrowsException() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder();
        tradeOrder.id = "trade-123";
        ReflectionTestUtils.setField(tradeOrder, "accountId", 1);
        ReflectionTestUtils.setField(tradeOrder, "security", null);
        ReflectionTestUtils.setField(tradeOrder, "side", TradeSide.Buy);
        ReflectionTestUtils.setField(tradeOrder, "quantity", 100);

        assertThrows(Exception.class, () -> tradeOrderController.createTradeOrder(tradeOrder));
        verify(tradePublisher, never()).publish(anyString(), any());
    }

    @Test
    void testCreateTradeOrder_NullAccountId_ThrowsException() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder();
        tradeOrder.id = "trade-123";
        ReflectionTestUtils.setField(tradeOrder, "accountId", null);
        ReflectionTestUtils.setField(tradeOrder, "security", "AAPL");
        ReflectionTestUtils.setField(tradeOrder, "side", TradeSide.Buy);
        ReflectionTestUtils.setField(tradeOrder, "quantity", 100);

        Security security = new Security("AAPL", "Apple Inc.");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
            eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));

        assertThrows(Exception.class, () -> tradeOrderController.createTradeOrder(tradeOrder));
        verify(tradePublisher, never()).publish(anyString(), any());
    }

    @Test
    void testCreateTradeOrder_SellSide_ReturnsOk() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("trade-456", 2, "GOOGL", TradeSide.Sell, 50);
        Security security = new Security("GOOGL", "Alphabet Inc.");
        Account account = new Account(2, "Sell Account");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/GOOGL"),
            eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/2"),
            eq(Account.class)))
            .thenReturn(ResponseEntity.ok(account));

        doNothing().when(tradePublisher).publish(eq("/trades"), eq(tradeOrder));

        ResponseEntity<TradeOrder> response = tradeOrderController.createTradeOrder(tradeOrder);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(tradeOrder, response.getBody());
        verify(tradePublisher, times(1)).publish("/trades", tradeOrder);
    }

    @Test
    void testCreateTradeOrder_DifferentTickers_ReturnsOk() throws PubSubException {
        String[] tickers = {"MSFT", "TSLA", "AMZN"};

        for (String ticker : tickers) {
            TradeOrder tradeOrder = new TradeOrder("trade-" + ticker, 1, ticker, TradeSide.Buy, 10);
            Security security = new Security(ticker, ticker + " Company");
            Account account = new Account(1, "Test Account");

            when(restTemplate.getForEntity(
                eq(REFERENCE_DATA_SERVICE_URL + "//stocks/" + ticker),
                eq(Security.class)))
                .thenReturn(ResponseEntity.ok(security));

            when(restTemplate.getForEntity(
                eq(ACCOUNT_SERVICE_URL + "//account/1"),
                eq(Account.class)))
                .thenReturn(ResponseEntity.ok(account));

            doNothing().when(tradePublisher).publish(eq("/trades"), eq(tradeOrder));

            ResponseEntity<TradeOrder> response = tradeOrderController.createTradeOrder(tradeOrder);

            assertNotNull(response);
            assertEquals(HttpStatus.OK, response.getStatusCode());
        }

        verify(tradePublisher, times(3)).publish(eq("/trades"), any(TradeOrder.class));
    }

    @Test
    void testCreateTradeOrder_BoundaryQuantities_ReturnsOk() throws PubSubException {
        Integer[] quantities = {1, 1000, 999999};

        for (Integer quantity : quantities) {
            TradeOrder tradeOrder = new TradeOrder("trade-" + quantity, 1, "AAPL", TradeSide.Buy, quantity);
            Security security = new Security("AAPL", "Apple Inc.");
            Account account = new Account(1, "Test Account");

            when(restTemplate.getForEntity(
                eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
                eq(Security.class)))
                .thenReturn(ResponseEntity.ok(security));

            when(restTemplate.getForEntity(
                eq(ACCOUNT_SERVICE_URL + "//account/1"),
                eq(Account.class)))
                .thenReturn(ResponseEntity.ok(account));

            doNothing().when(tradePublisher).publish(eq("/trades"), eq(tradeOrder));

            ResponseEntity<TradeOrder> response = tradeOrderController.createTradeOrder(tradeOrder);

            assertNotNull(response);
            assertEquals(HttpStatus.OK, response.getStatusCode());
        }

        verify(tradePublisher, times(3)).publish(eq("/trades"), any(TradeOrder.class));
    }

    @Test
    void testCreateTradeOrder_DifferentAccounts_ReturnsOk() throws PubSubException {
        Integer[] accountIds = {1, 100, 999};

        for (Integer accountId : accountIds) {
            TradeOrder tradeOrder = new TradeOrder("trade-" + accountId, accountId, "AAPL", TradeSide.Buy, 10);
            Security security = new Security("AAPL", "Apple Inc.");
            Account account = new Account(accountId, "Account " + accountId);

            when(restTemplate.getForEntity(
                eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
                eq(Security.class)))
                .thenReturn(ResponseEntity.ok(security));

            when(restTemplate.getForEntity(
                eq(ACCOUNT_SERVICE_URL + "//account/" + accountId),
                eq(Account.class)))
                .thenReturn(ResponseEntity.ok(account));

            doNothing().when(tradePublisher).publish(eq("/trades"), eq(tradeOrder));

            ResponseEntity<TradeOrder> response = tradeOrderController.createTradeOrder(tradeOrder);

            assertNotNull(response);
            assertEquals(HttpStatus.OK, response.getStatusCode());
        }

        verify(tradePublisher, times(3)).publish(eq("/trades"), any(TradeOrder.class));
    }

    @Test
    void testCreateTradeOrder_EmptyTicker_ThrowsResourceNotFoundException() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("trade-empty", 1, "", TradeSide.Buy, 10);

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/"),
            eq(Security.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND));

        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> tradeOrderController.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("not found in Reference data service"));
        verify(tradePublisher, never()).publish(anyString(), any());
    }

    @Test
    void testCreateTradeOrder_ValidTickerInvalidAccount_ThrowsResourceNotFoundException() throws PubSubException {
        TradeOrder tradeOrder = createValidTradeOrder();
        Security security = new Security("AAPL", "Apple Inc.");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
            eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/1"),
            eq(Account.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND));

        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> tradeOrderController.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("not found in Account service"));
        verify(tradePublisher, never()).publish(anyString(), any());
    }

    private TradeOrder createValidTradeOrder() {
        return new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 100);
    }
}
