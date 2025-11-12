package finos.traderx.tradeservice.controller;

import finos.traderx.messaging.PubSubException;
import finos.traderx.messaging.Publisher;
import finos.traderx.tradeservice.exceptions.ResourceNotFoundException;
import finos.traderx.tradeservice.model.Account;
import finos.traderx.tradeservice.model.Security;
import finos.traderx.tradeservice.model.TradeOrder;
import finos.traderx.tradeservice.model.TradeSide;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class TradeOrderControllerTest {

    @Mock
    private Publisher<TradeOrder> tradePublisher;

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private TradeOrderController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        ReflectionTestUtils.setField(controller, "restTemplate", restTemplate);
        ReflectionTestUtils.setField(controller, "referenceDataServiceAddress", "http://localhost:18085");
        ReflectionTestUtils.setField(controller, "accountServiceAddress", "http://localhost:18088");
    }

    @Test
    void createTradeOrder_shouldReturnOk_whenValidTradeOrder() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 100);
        Security security = new Security("AAPL", "Apple Inc.");
        Account account = new Account(1, "Test Account");

        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
                .thenReturn(ResponseEntity.ok(security));
        when(restTemplate.getForEntity(anyString(), eq(Account.class)))
                .thenReturn(ResponseEntity.ok(account));
        doNothing().when(tradePublisher).publish(anyString(), any(TradeOrder.class));

        ResponseEntity<TradeOrder> response = controller.createTradeOrder(tradeOrder);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(tradeOrder, response.getBody());
        verify(tradePublisher, times(1)).publish("/trades", tradeOrder);
    }

    @Test
    void createTradeOrder_shouldThrowException_whenInvalidTicker() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, "INVALID", TradeSide.Buy, 100);

        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
                .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND));

        assertThrows(ResourceNotFoundException.class, () -> {
            controller.createTradeOrder(tradeOrder);
        });

        verify(tradePublisher, never()).publish(anyString(), any());
    }

    @Test
    void createTradeOrder_shouldThrowException_whenInvalidAccount() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 999, "AAPL", TradeSide.Buy, 100);
        Security security = new Security("AAPL", "Apple Inc.");

        when(restTemplate.getForEntity(contains("stocks"), eq(Security.class)))
                .thenReturn(ResponseEntity.ok(security));
        when(restTemplate.getForEntity(contains("account"), eq(Account.class)))
                .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND));

        assertThrows(ResourceNotFoundException.class, () -> {
            controller.createTradeOrder(tradeOrder);
        });

        verify(tradePublisher, never()).publish(anyString(), any());
    }

    @Test
    void createTradeOrder_shouldThrowRuntimeException_whenPublishFails() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 100);
        Security security = new Security("AAPL", "Apple Inc.");
        Account account = new Account(1, "Test Account");

        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
                .thenReturn(ResponseEntity.ok(security));
        when(restTemplate.getForEntity(anyString(), eq(Account.class)))
                .thenReturn(ResponseEntity.ok(account));
        doThrow(new PubSubException("Connection failed")).when(tradePublisher).publish(anyString(), any(TradeOrder.class));

        assertThrows(RuntimeException.class, () -> {
            controller.createTradeOrder(tradeOrder);
        });
    }

    @Test
    void createTradeOrder_shouldThrowException_whenTickerNotFoundWith404() {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, "NOTFOUND", TradeSide.Buy, 100);

        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
                .thenThrow(HttpClientErrorException.create(HttpStatus.NOT_FOUND, "Not Found", null, null, null));

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, () -> {
            controller.createTradeOrder(tradeOrder);
        });

        assertTrue(exception.getMessage().contains("NOTFOUND"));
        assertTrue(exception.getMessage().contains("not found"));
    }

    @Test
    void createTradeOrder_shouldThrowException_whenAccountNotFoundWith404() {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 999, "AAPL", TradeSide.Buy, 100);
        Security security = new Security("AAPL", "Apple Inc.");

        when(restTemplate.getForEntity(contains("stocks"), eq(Security.class)))
                .thenReturn(ResponseEntity.ok(security));
        when(restTemplate.getForEntity(contains("account"), eq(Account.class)))
                .thenThrow(HttpClientErrorException.create(HttpStatus.NOT_FOUND, "Not Found", null, null, null));

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, () -> {
            controller.createTradeOrder(tradeOrder);
        });

        assertTrue(exception.getMessage().contains("999"));
        assertTrue(exception.getMessage().contains("not found"));
    }

    @Test
    void createTradeOrder_shouldReturnOk_whenSellOrder() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Sell, 100);
        Security security = new Security("AAPL", "Apple Inc.");
        Account account = new Account(1, "Test Account");

        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
                .thenReturn(ResponseEntity.ok(security));
        when(restTemplate.getForEntity(anyString(), eq(Account.class)))
                .thenReturn(ResponseEntity.ok(account));
        doNothing().when(tradePublisher).publish(anyString(), any(TradeOrder.class));

        ResponseEntity<TradeOrder> response = controller.createTradeOrder(tradeOrder);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(tradeOrder, response.getBody());
    }

    @Test
    void createTradeOrder_shouldReturnOk_whenLargeQuantity() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 1000000);
        Security security = new Security("AAPL", "Apple Inc.");
        Account account = new Account(1, "Test Account");

        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
                .thenReturn(ResponseEntity.ok(security));
        when(restTemplate.getForEntity(anyString(), eq(Account.class)))
                .thenReturn(ResponseEntity.ok(account));
        doNothing().when(tradePublisher).publish(anyString(), any(TradeOrder.class));

        ResponseEntity<TradeOrder> response = controller.createTradeOrder(tradeOrder);

        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void createTradeOrder_shouldCallReferenceDataService_withCorrectUrl() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, "MSFT", TradeSide.Buy, 100);
        Security security = new Security("MSFT", "Microsoft");
        Account account = new Account(1, "Test Account");

        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
                .thenReturn(ResponseEntity.ok(security));
        when(restTemplate.getForEntity(anyString(), eq(Account.class)))
                .thenReturn(ResponseEntity.ok(account));
        doNothing().when(tradePublisher).publish(anyString(), any(TradeOrder.class));

        controller.createTradeOrder(tradeOrder);

        verify(restTemplate).getForEntity(contains("stocks/MSFT"), eq(Security.class));
    }

    @Test
    void createTradeOrder_shouldCallAccountService_withCorrectUrl() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 42, "AAPL", TradeSide.Buy, 100);
        Security security = new Security("AAPL", "Apple Inc.");
        Account account = new Account(42, "Test Account");

        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
                .thenReturn(ResponseEntity.ok(security));
        when(restTemplate.getForEntity(anyString(), eq(Account.class)))
                .thenReturn(ResponseEntity.ok(account));
        doNothing().when(tradePublisher).publish(anyString(), any(TradeOrder.class));

        controller.createTradeOrder(tradeOrder);

        verify(restTemplate).getForEntity(contains("account/42"), eq(Account.class));
    }

    @Test
    void createTradeOrder_shouldValidateTickerBeforeAccount() {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, "INVALID", TradeSide.Buy, 100);

        when(restTemplate.getForEntity(contains("stocks"), eq(Security.class)))
                .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND));

        assertThrows(ResourceNotFoundException.class, () -> {
            controller.createTradeOrder(tradeOrder);
        });

        verify(restTemplate, never()).getForEntity(contains("account"), eq(Account.class));
    }

    @Test
    void createTradeOrder_shouldHandleNullTradeOrder() throws PubSubException {
        Security security = new Security("AAPL", "Apple Inc.");
        Account account = new Account(1, "Test Account");

        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
                .thenReturn(ResponseEntity.ok(security));
        when(restTemplate.getForEntity(anyString(), eq(Account.class)))
                .thenReturn(ResponseEntity.ok(account));

        assertThrows(NullPointerException.class, () -> {
            controller.createTradeOrder(null);
        });
    }

    @Test
    void createTradeOrder_shouldHandleServerError_whenTickerValidationFails() {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 100);

        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
                .thenThrow(HttpClientErrorException.create(HttpStatus.INTERNAL_SERVER_ERROR, "Server Error", null, null, null));

        assertThrows(ResourceNotFoundException.class, () -> {
            controller.createTradeOrder(tradeOrder);
        });
    }

    @Test
    void createTradeOrder_shouldHandleServerError_whenAccountValidationFails() {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 100);
        Security security = new Security("AAPL", "Apple Inc.");

        when(restTemplate.getForEntity(contains("stocks"), eq(Security.class)))
                .thenReturn(ResponseEntity.ok(security));
        when(restTemplate.getForEntity(contains("account"), eq(Account.class)))
                .thenThrow(HttpClientErrorException.create(HttpStatus.INTERNAL_SERVER_ERROR, "Server Error", null, null, null));

        assertThrows(ResourceNotFoundException.class, () -> {
            controller.createTradeOrder(tradeOrder);
        });
    }

    @Test
    void createTradeOrder_shouldPublishToTradesTopic() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 100);
        Security security = new Security("AAPL", "Apple Inc.");
        Account account = new Account(1, "Test Account");

        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
                .thenReturn(ResponseEntity.ok(security));
        when(restTemplate.getForEntity(anyString(), eq(Account.class)))
                .thenReturn(ResponseEntity.ok(account));
        doNothing().when(tradePublisher).publish(anyString(), any(TradeOrder.class));

        controller.createTradeOrder(tradeOrder);

        verify(tradePublisher).publish(eq("/trades"), eq(tradeOrder));
    }

    @Test
    void createTradeOrder_shouldReturnSameTradeOrder_whenSuccessful() throws PubSubException {
        TradeOrder tradeOrder = new TradeOrder("trade-456", 2, "GOOGL", TradeSide.Sell, 50);
        Security security = new Security("GOOGL", "Alphabet Inc.");
        Account account = new Account(2, "Test Account 2");

        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
                .thenReturn(ResponseEntity.ok(security));
        when(restTemplate.getForEntity(anyString(), eq(Account.class)))
                .thenReturn(ResponseEntity.ok(account));
        doNothing().when(tradePublisher).publish(anyString(), any(TradeOrder.class));

        ResponseEntity<TradeOrder> response = controller.createTradeOrder(tradeOrder);

        assertSame(tradeOrder, response.getBody());
    }
}
