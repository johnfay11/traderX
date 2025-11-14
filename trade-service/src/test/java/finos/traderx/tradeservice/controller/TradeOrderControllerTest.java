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
    private TradeOrderController controller;

    private static final String REFERENCE_DATA_SERVICE_URL = "http://reference-data:8080";
    private static final String ACCOUNT_SERVICE_URL = "http://account-service:8080";

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(controller, "restTemplate", restTemplate);
        ReflectionTestUtils.setField(controller, "referenceDataServiceAddress", REFERENCE_DATA_SERVICE_URL);
        ReflectionTestUtils.setField(controller, "accountServiceAddress", ACCOUNT_SERVICE_URL);
    }

    @Test
    void createTradeOrder_withValidTickerAndAccount_shouldReturnOk() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("1", 123, "AAPL", TradeSide.Buy, 100);
        Security security = new Security("AAPL", "Apple Inc.");
        Account account = new Account(123, "Test Account");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
            eq(Security.class)))
            .thenReturn(new ResponseEntity<>(security, HttpStatus.OK));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/123"),
            eq(Account.class)))
            .thenReturn(new ResponseEntity<>(account, HttpStatus.OK));

        doNothing().when(tradePublisher).publish(eq("/trades"), any(TradeOrder.class));

        ResponseEntity<TradeOrder> response = controller.createTradeOrder(tradeOrder);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(tradeOrder, response.getBody());
        verify(tradePublisher, times(1)).publish(eq("/trades"), eq(tradeOrder));
    }

    @Test
    void createTradeOrder_withInvalidTicker_shouldThrowResourceNotFoundException() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("1", 123, "INVALID", TradeSide.Buy, 100);

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/INVALID"),
            eq(Security.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND));

        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> controller.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("INVALID"));
        assertTrue(exception.getMessage().contains("not found in Reference data service"));
        verify(tradePublisher, never()).publish(anyString(), any(TradeOrder.class));
    }

    @Test
    void createTradeOrder_withInvalidAccount_shouldThrowResourceNotFoundException() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("1", 999, "AAPL", TradeSide.Buy, 100);
        Security security = new Security("AAPL", "Apple Inc.");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
            eq(Security.class)))
            .thenReturn(new ResponseEntity<>(security, HttpStatus.OK));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/999"),
            eq(Account.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND));

        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> controller.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("999"));
        assertTrue(exception.getMessage().contains("not found in Account service"));
        verify(tradePublisher, never()).publish(anyString(), any(TradeOrder.class));
    }

    @Test
    void createTradeOrder_withPublishException_shouldThrowRuntimeException() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("1", 123, "AAPL", TradeSide.Buy, 100);
        Security security = new Security("AAPL", "Apple Inc.");
        Account account = new Account(123, "Test Account");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
            eq(Security.class)))
            .thenReturn(new ResponseEntity<>(security, HttpStatus.OK));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/123"),
            eq(Account.class)))
            .thenReturn(new ResponseEntity<>(account, HttpStatus.OK));

        doThrow(new PubSubException("Connection failed"))
            .when(tradePublisher).publish(eq("/trades"), any(TradeOrder.class));

        RuntimeException exception = assertThrows(
            RuntimeException.class,
            () -> controller.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("Failed to publish trade order"));
        assertNotNull(exception.getCause());
        assertTrue(exception.getCause() instanceof PubSubException);
    }

    @Test
    void createTradeOrder_withTickerServiceError_shouldThrowResourceNotFoundException() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("1", 123, "AAPL", TradeSide.Buy, 100);

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
            eq(Security.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.INTERNAL_SERVER_ERROR));

        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> controller.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("AAPL"));
        verify(tradePublisher, never()).publish(anyString(), any(TradeOrder.class));
    }

    @Test
    void createTradeOrder_withAccountServiceError_shouldThrowResourceNotFoundException() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("1", 123, "AAPL", TradeSide.Buy, 100);
        Security security = new Security("AAPL", "Apple Inc.");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
            eq(Security.class)))
            .thenReturn(new ResponseEntity<>(security, HttpStatus.OK));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/123"),
            eq(Account.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.INTERNAL_SERVER_ERROR));

        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> controller.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("123"));
        verify(tradePublisher, never()).publish(anyString(), any(TradeOrder.class));
    }

    @Test
    void createTradeOrder_withSellOrder_shouldReturnOk() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("2", 456, "GOOGL", TradeSide.Sell, 50);
        Security security = new Security("GOOGL", "Alphabet Inc.");
        Account account = new Account(456, "Another Account");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/GOOGL"),
            eq(Security.class)))
            .thenReturn(new ResponseEntity<>(security, HttpStatus.OK));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/456"),
            eq(Account.class)))
            .thenReturn(new ResponseEntity<>(account, HttpStatus.OK));

        doNothing().when(tradePublisher).publish(eq("/trades"), any(TradeOrder.class));

        ResponseEntity<TradeOrder> response = controller.createTradeOrder(tradeOrder);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(tradeOrder, response.getBody());
        verify(tradePublisher, times(1)).publish(eq("/trades"), eq(tradeOrder));
    }

    @Test
    void createTradeOrder_withNullTicker_shouldThrowNullPointerException() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("1", 123, null, TradeSide.Buy, 100);

        assertThrows(
            NullPointerException.class,
            () -> controller.createTradeOrder(tradeOrder)
        );

        verify(tradePublisher, never()).publish(anyString(), any(TradeOrder.class));
    }

    @Test
    void createTradeOrder_withNullAccountId_shouldThrowNullPointerException() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder();
        ReflectionTestUtils.setField(tradeOrder, "id", "1");
        ReflectionTestUtils.setField(tradeOrder, "security", "AAPL");
        ReflectionTestUtils.setField(tradeOrder, "side", TradeSide.Buy);
        ReflectionTestUtils.setField(tradeOrder, "quantity", 100);
        ReflectionTestUtils.setField(tradeOrder, "accountId", null);

        Security security = new Security("AAPL", "Apple Inc.");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
            eq(Security.class)))
            .thenReturn(new ResponseEntity<>(security, HttpStatus.OK));

        assertThrows(
            NullPointerException.class,
            () -> controller.createTradeOrder(tradeOrder)
        );

        verify(tradePublisher, never()).publish(anyString(), any(TradeOrder.class));
    }

    @Test
    void createTradeOrder_withEmptyTicker_shouldThrowResourceNotFoundException() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("1", 123, "", TradeSide.Buy, 100);

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/"),
            eq(Security.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND));

        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> controller.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("not found in Reference data service"));
        verify(tradePublisher, never()).publish(anyString(), any(TradeOrder.class));
    }

    @Test
    void createTradeOrder_withBadRequestFromTickerService_shouldThrowResourceNotFoundException() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("1", 123, "AAPL", TradeSide.Buy, 100);

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
            eq(Security.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.BAD_REQUEST));

        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> controller.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("AAPL"));
        verify(tradePublisher, never()).publish(anyString(), any(TradeOrder.class));
    }

    @Test
    void createTradeOrder_withBadRequestFromAccountService_shouldThrowResourceNotFoundException() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("1", 123, "AAPL", TradeSide.Buy, 100);
        Security security = new Security("AAPL", "Apple Inc.");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/AAPL"),
            eq(Security.class)))
            .thenReturn(new ResponseEntity<>(security, HttpStatus.OK));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/123"),
            eq(Account.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.BAD_REQUEST));

        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> controller.createTradeOrder(tradeOrder)
        );

        assertTrue(exception.getMessage().contains("123"));
        verify(tradePublisher, never()).publish(anyString(), any(TradeOrder.class));
    }

    @Test
    void createTradeOrder_withLargeQuantity_shouldReturnOk() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("3", 789, "MSFT", TradeSide.Buy, 1000000);
        Security security = new Security("MSFT", "Microsoft Corporation");
        Account account = new Account(789, "Large Account");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/MSFT"),
            eq(Security.class)))
            .thenReturn(new ResponseEntity<>(security, HttpStatus.OK));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/789"),
            eq(Account.class)))
            .thenReturn(new ResponseEntity<>(account, HttpStatus.OK));

        doNothing().when(tradePublisher).publish(eq("/trades"), any(TradeOrder.class));

        ResponseEntity<TradeOrder> response = controller.createTradeOrder(tradeOrder);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(tradeOrder, response.getBody());
        verify(tradePublisher, times(1)).publish(eq("/trades"), eq(tradeOrder));
    }

    @Test
    void createTradeOrder_withSpecialCharactersInTicker_shouldHandleCorrectly() {
        TradeOrder tradeOrder = new TradeOrder("1", 123, "BRK.B", TradeSide.Buy, 100);
        Security security = new Security("BRK.B", "Berkshire Hathaway Inc.");
        Account account = new Account(123, "Test Account");

        when(restTemplate.getForEntity(
            eq(REFERENCE_DATA_SERVICE_URL + "//stocks/BRK.B"),
            eq(Security.class)))
            .thenReturn(new ResponseEntity<>(security, HttpStatus.OK));

        when(restTemplate.getForEntity(
            eq(ACCOUNT_SERVICE_URL + "//account/123"),
            eq(Account.class)))
            .thenReturn(new ResponseEntity<>(account, HttpStatus.OK));

        try {
            doNothing().when(tradePublisher).publish(eq("/trades"), any(TradeOrder.class));
            ResponseEntity<TradeOrder> response = controller.createTradeOrder(tradeOrder);
            assertEquals(HttpStatus.OK, response.getStatusCode());
        } catch (PubSubException e) {
            fail("Should not throw PubSubException");
        }
    }
}
