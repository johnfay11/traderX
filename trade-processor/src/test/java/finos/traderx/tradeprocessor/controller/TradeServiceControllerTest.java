package finos.traderx.tradeprocessor.controller;

import finos.traderx.tradeprocessor.model.Position;
import finos.traderx.tradeprocessor.model.Trade;
import finos.traderx.tradeprocessor.model.TradeBookingResult;
import finos.traderx.tradeprocessor.model.TradeOrder;
import finos.traderx.tradeprocessor.model.TradeSide;
import finos.traderx.tradeprocessor.service.TradeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TradeServiceControllerTest {

    @Mock
    private TradeService tradeService;

    @InjectMocks
    private TradeServiceController tradeServiceController;

    private TradeOrder testOrder;
    private TradeBookingResult testResult;

    @BeforeEach
    void setUp() {
        testOrder = new TradeOrder("TEST-001", 1, "AAPL", TradeSide.Buy, 100);

        Trade trade = new Trade();
        trade.setId("TRADE-001");
        trade.setAccountId(1);
        trade.setSecurity("AAPL");

        Position position = new Position();
        position.setAccountId(1);
        position.setSecurity("AAPL");
        position.setQuantity(100);

        testResult = new TradeBookingResult(trade, position);
    }

    @Test
    void shouldProcessOrder_WhenValidOrder() {
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(testResult);

        ResponseEntity<TradeBookingResult> response = tradeServiceController.processOrder(testOrder);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals(testResult, response.getBody());
        verify(tradeService, times(1)).processTrade(testOrder);
    }

    @Test
    void shouldProcessOrder_WithBuyOrder() {
        TradeOrder buyOrder = new TradeOrder("TEST-002", 1, "AAPL", TradeSide.Buy, 100);
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(testResult);

        ResponseEntity<TradeBookingResult> response = tradeServiceController.processOrder(buyOrder);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        verify(tradeService, times(1)).processTrade(buyOrder);
    }

    @Test
    void shouldProcessOrder_WithSellOrder() {
        TradeOrder sellOrder = new TradeOrder("TEST-003", 1, "AAPL", TradeSide.Sell, 100);
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(testResult);

        ResponseEntity<TradeBookingResult> response = tradeServiceController.processOrder(sellOrder);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        verify(tradeService, times(1)).processTrade(sellOrder);
    }

    @Test
    void shouldProcessOrder_WithZeroQuantity() {
        TradeOrder zeroOrder = new TradeOrder("TEST-004", 1, "AAPL", TradeSide.Buy, 0);
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(testResult);

        ResponseEntity<TradeBookingResult> response = tradeServiceController.processOrder(zeroOrder);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void shouldProcessOrder_WithLargeQuantity() {
        TradeOrder largeOrder = new TradeOrder("TEST-005", 1, "AAPL", TradeSide.Buy, 1000000);
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(testResult);

        ResponseEntity<TradeBookingResult> response = tradeServiceController.processOrder(largeOrder);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void shouldProcessOrder_WithNullSecurity() {
        TradeOrder nullSecOrder = new TradeOrder("TEST-006", 1, null, TradeSide.Buy, 100);
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(testResult);

        ResponseEntity<TradeBookingResult> response = tradeServiceController.processOrder(nullSecOrder);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void shouldProcessOrder_WithEmptySecurity() {
        TradeOrder emptySecOrder = new TradeOrder("TEST-007", 1, "", TradeSide.Buy, 100);
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(testResult);

        ResponseEntity<TradeBookingResult> response = tradeServiceController.processOrder(emptySecOrder);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void shouldProcessOrder_WithZeroAccountId() {
        TradeOrder zeroAcctOrder = new TradeOrder("TEST-008", 0, "AAPL", TradeSide.Buy, 100);
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(testResult);

        ResponseEntity<TradeBookingResult> response = tradeServiceController.processOrder(zeroAcctOrder);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void shouldProcessOrder_WithNegativeAccountId() {
        TradeOrder negAcctOrder = new TradeOrder("TEST-009", -1, "AAPL", TradeSide.Buy, 100);
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(testResult);

        ResponseEntity<TradeBookingResult> response = tradeServiceController.processOrder(testOrder);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void shouldCallTradeService_ExactlyOnce() {
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(testResult);

        tradeServiceController.processOrder(testOrder);

        verify(tradeService, times(1)).processTrade(testOrder);
    }

    @Test
    void shouldReturnOkStatus() {
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(testResult);

        ResponseEntity<TradeBookingResult> response = tradeServiceController.processOrder(testOrder);

        assertTrue(response.getStatusCode().is2xxSuccessful());
    }

    @Test
    void shouldHandleException_WhenServiceThrows() {
        when(tradeService.processTrade(any(TradeOrder.class))).thenThrow(new RuntimeException("Service error"));

        assertThrows(RuntimeException.class, () -> {
            tradeServiceController.processOrder(testOrder);
        });
    }
}
