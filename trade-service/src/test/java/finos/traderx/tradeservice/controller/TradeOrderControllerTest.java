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
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TradeOrderControllerTest {

    @Mock
    private Publisher<TradeOrder> tradePublisher;

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private TradeOrderController tradeOrderController;

    private TradeOrder testOrder;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(tradeOrderController, "restTemplate", restTemplate);
        ReflectionTestUtils.setField(tradeOrderController, "referenceDataServiceAddress", "http://localhost:18085");
        ReflectionTestUtils.setField(tradeOrderController, "accountServiceAddress", "http://localhost:18088");

        testOrder = new TradeOrder("TEST-001", 1, "AAPL", TradeSide.Buy, 100);
    }

    @Test
    void shouldCreateTradeOrder_WhenValidOrder() throws PubSubException {
        Security security = new Security("AAPL", "Apple Inc");
        Account account = new Account(1, "Test Account");
        
        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));
        when(restTemplate.getForEntity(anyString(), eq(Account.class)))
            .thenReturn(ResponseEntity.ok(account));

        ResponseEntity<TradeOrder> response = tradeOrderController.createTradeOrder(testOrder);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        verify(tradePublisher, times(1)).publish(eq("/trades"), eq(testOrder));
    }

    @Test
    void shouldThrowException_WhenSecurityNotFound() {
        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND));

        assertThrows(ResourceNotFoundException.class, () -> {
            tradeOrderController.createTradeOrder(testOrder);
        });
    }

    @Test
    void shouldThrowException_WhenAccountNotFound() {
        Security security = new Security("AAPL", "Apple Inc");
        
        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));
        when(restTemplate.getForEntity(anyString(), eq(Account.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND));

        assertThrows(ResourceNotFoundException.class, () -> {
            tradeOrderController.createTradeOrder(testOrder);
        });
    }

    @Test
    void shouldThrowException_WhenPublishFails() throws PubSubException {
        Security security = new Security("AAPL", "Apple Inc");
        Account account = new Account(1, "Test Account");
        
        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));
        when(restTemplate.getForEntity(anyString(), eq(Account.class)))
            .thenReturn(ResponseEntity.ok(account));
        doThrow(new PubSubException("Publish failed")).when(tradePublisher).publish(anyString(), any(TradeOrder.class));

        assertThrows(RuntimeException.class, () -> {
            tradeOrderController.createTradeOrder(testOrder);
        });
    }

    @Test
    void shouldCreateTradeOrder_WithBuyOrder() throws PubSubException {
        TradeOrder buyOrder = new TradeOrder("TEST-002", 1, "AAPL", TradeSide.Buy, 100);
        Security security = new Security("AAPL", "Apple Inc");
        Account account = new Account(1, "Test Account");
        
        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));
        when(restTemplate.getForEntity(anyString(), eq(Account.class)))
            .thenReturn(ResponseEntity.ok(account));

        ResponseEntity<TradeOrder> response = tradeOrderController.createTradeOrder(buyOrder);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void shouldCreateTradeOrder_WithSellOrder() throws PubSubException {
        TradeOrder sellOrder = new TradeOrder("TEST-003", 1, "AAPL", TradeSide.Sell, 100);
        Security security = new Security("AAPL", "Apple Inc");
        Account account = new Account(1, "Test Account");
        
        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));
        when(restTemplate.getForEntity(anyString(), eq(Account.class)))
            .thenReturn(ResponseEntity.ok(account));

        ResponseEntity<TradeOrder> response = tradeOrderController.createTradeOrder(sellOrder);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void shouldCreateTradeOrder_WithZeroQuantity() throws PubSubException {
        TradeOrder zeroOrder = new TradeOrder("TEST-004", 1, "AAPL", TradeSide.Buy, 0);
        Security security = new Security("AAPL", "Apple Inc");
        Account account = new Account(1, "Test Account");
        
        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));
        when(restTemplate.getForEntity(anyString(), eq(Account.class)))
            .thenReturn(ResponseEntity.ok(account));

        ResponseEntity<TradeOrder> response = tradeOrderController.createTradeOrder(zeroOrder);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void shouldThrowException_WhenSecurityServiceReturns500() {
        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.INTERNAL_SERVER_ERROR));

        assertThrows(ResourceNotFoundException.class, () -> {
            tradeOrderController.createTradeOrder(testOrder);
        });
    }

    @Test
    void shouldThrowException_WhenAccountServiceReturns500() {
        Security security = new Security("AAPL", "Apple Inc");
        
        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));
        when(restTemplate.getForEntity(anyString(), eq(Account.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.INTERNAL_SERVER_ERROR));

        assertThrows(ResourceNotFoundException.class, () -> {
            tradeOrderController.createTradeOrder(testOrder);
        });
    }

    @Test
    void shouldValidateSecurityFirst() {
        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND));

        assertThrows(ResourceNotFoundException.class, () -> {
            tradeOrderController.createTradeOrder(testOrder);
        });

        verify(restTemplate, times(1)).getForEntity(anyString(), eq(Security.class));
        verify(restTemplate, never()).getForEntity(anyString(), eq(Account.class));
    }

    @Test
    void shouldValidateAccountAfterSecurity() {
        Security security = new Security("AAPL", "Apple Inc");
        
        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));
        when(restTemplate.getForEntity(anyString(), eq(Account.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND));

        assertThrows(ResourceNotFoundException.class, () -> {
            tradeOrderController.createTradeOrder(testOrder);
        });

        verify(restTemplate, times(1)).getForEntity(anyString(), eq(Security.class));
        verify(restTemplate, times(1)).getForEntity(anyString(), eq(Account.class));
    }

    @Test
    void shouldPublishToTradesTopic() throws PubSubException {
        Security security = new Security("AAPL", "Apple Inc");
        Account account = new Account(1, "Test Account");
        
        when(restTemplate.getForEntity(anyString(), eq(Security.class)))
            .thenReturn(ResponseEntity.ok(security));
        when(restTemplate.getForEntity(anyString(), eq(Account.class)))
            .thenReturn(ResponseEntity.ok(account));

        tradeOrderController.createTradeOrder(testOrder);

        verify(tradePublisher, times(1)).publish(eq("/trades"), any(TradeOrder.class));
    }
}
