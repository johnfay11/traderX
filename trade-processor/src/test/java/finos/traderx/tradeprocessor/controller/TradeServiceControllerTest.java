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
        testOrder = new TradeOrder();
        testOrder.setAccountId(1);
        testOrder.setSecurity("AAPL");
        testOrder.setQuantity(100);
        testOrder.setSide(TradeSide.Buy);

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
        testOrder.setSide(TradeSide.Buy);
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(testResult);

        ResponseEntity<TradeBookingResult> response = tradeServiceController.processOrder(testOrder);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        verify(tradeService, times(1)).processTrade(testOrder);
    }

    @Test
    void shouldProcessOrder_WithSellOrder() {
        testOrder.setSide(TradeSide.Sell);
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(testResult);

        ResponseEntity<TradeBookingResult> response = tradeServiceController.processOrder(testOrder);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        verify(tradeService, times(1)).processTrade(testOrder);
    }

    @Test
    void shouldProcessOrder_WithZeroQuantity() {
        testOrder.setQuantity(0);
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(testResult);

        ResponseEntity<TradeBookingResult> response = tradeServiceController.processOrder(testOrder);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void shouldProcessOrder_WithLargeQuantity() {
        testOrder.setQuantity(1000000);
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(testResult);

        ResponseEntity<TradeBookingResult> response = tradeServiceController.processOrder(testOrder);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void shouldProcessOrder_WithNullSecurity() {
        testOrder.setSecurity(null);
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(testResult);

        ResponseEntity<TradeBookingResult> response = tradeServiceController.processOrder(testOrder);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void shouldProcessOrder_WithEmptySecurity() {
        testOrder.setSecurity("");
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(testResult);

        ResponseEntity<TradeBookingResult> response = tradeServiceController.processOrder(testOrder);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void shouldProcessOrder_WithZeroAccountId() {
        testOrder.setAccountId(0);
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(testResult);

        ResponseEntity<TradeBookingResult> response = tradeServiceController.processOrder(testOrder);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void shouldProcessOrder_WithNegativeAccountId() {
        testOrder.setAccountId(-1);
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
