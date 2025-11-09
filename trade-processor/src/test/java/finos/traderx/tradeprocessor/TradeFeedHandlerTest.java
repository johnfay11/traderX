package finos.traderx.tradeprocessor;

import finos.traderx.messaging.Envelope;
import finos.traderx.tradeprocessor.model.*;
import finos.traderx.tradeprocessor.service.TradeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TradeFeedHandlerTest {

    @Mock
    private TradeService tradeService;

    @InjectMocks
    private TradeFeedHandler tradeFeedHandler;

    private TradeOrder testOrder;
    private Envelope<TradeOrder> testEnvelope;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(tradeFeedHandler, "tradeService", tradeService);

        testOrder = new TradeOrder();
        testOrder.setAccountId(1);
        testOrder.setSecurity("AAPL");
        testOrder.setQuantity(100);
        testOrder.setSide(TradeSide.Buy);

        testEnvelope = new Envelope<>("/test/topic", testOrder);
    }

    @Test
    void shouldCreateTradeFeedHandler() {
        TradeFeedHandler handler = new TradeFeedHandler();
        
        assertNotNull(handler);
    }

    @Test
    void shouldProcessMessage_WhenValidOrder() {
        Trade trade = new Trade();
        trade.setId("TRADE-001");
        Position position = new Position();
        TradeBookingResult result = new TradeBookingResult(trade, position);
        
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(result);

        tradeFeedHandler.onMessage(testEnvelope, testOrder);

        verify(tradeService, times(1)).processTrade(testOrder);
    }

    @Test
    void shouldHandleException_WhenServiceThrows() {
        when(tradeService.processTrade(any(TradeOrder.class))).thenThrow(new RuntimeException("Service error"));

        assertDoesNotThrow(() -> {
            tradeFeedHandler.onMessage(testEnvelope, testOrder);
        });

        verify(tradeService, times(1)).processTrade(testOrder);
    }

    @Test
    void shouldProcessMessage_WithBuyOrder() {
        testOrder.setSide(TradeSide.Buy);
        Trade trade = new Trade();
        Position position = new Position();
        TradeBookingResult result = new TradeBookingResult(trade, position);
        
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(result);

        tradeFeedHandler.onMessage(testEnvelope, testOrder);

        verify(tradeService, times(1)).processTrade(testOrder);
    }

    @Test
    void shouldProcessMessage_WithSellOrder() {
        testOrder.setSide(TradeSide.Sell);
        Trade trade = new Trade();
        Position position = new Position();
        TradeBookingResult result = new TradeBookingResult(trade, position);
        
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(result);

        tradeFeedHandler.onMessage(testEnvelope, testOrder);

        verify(tradeService, times(1)).processTrade(testOrder);
    }

    @Test
    void shouldProcessMessage_WithNullEnvelope() {
        Trade trade = new Trade();
        Position position = new Position();
        TradeBookingResult result = new TradeBookingResult(trade, position);
        
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(result);

        assertDoesNotThrow(() -> {
            tradeFeedHandler.onMessage(null, testOrder);
        });
    }

    @Test
    void shouldProcessMessage_WithZeroQuantity() {
        testOrder.setQuantity(0);
        Trade trade = new Trade();
        Position position = new Position();
        TradeBookingResult result = new TradeBookingResult(trade, position);
        
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(result);

        tradeFeedHandler.onMessage(testEnvelope, testOrder);

        verify(tradeService, times(1)).processTrade(testOrder);
    }

    @Test
    void shouldProcessMessage_WithNullSecurity() {
        testOrder.setSecurity(null);
        Trade trade = new Trade();
        Position position = new Position();
        TradeBookingResult result = new TradeBookingResult(trade, position);
        
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(result);

        tradeFeedHandler.onMessage(testEnvelope, testOrder);

        verify(tradeService, times(1)).processTrade(testOrder);
    }

    @Test
    void shouldNotThrowException_WhenServiceFails() {
        when(tradeService.processTrade(any(TradeOrder.class))).thenThrow(new RuntimeException("Database error"));

        assertDoesNotThrow(() -> {
            tradeFeedHandler.onMessage(testEnvelope, testOrder);
        });
    }

    @Test
    void shouldCallServiceExactlyOnce() {
        Trade trade = new Trade();
        Position position = new Position();
        TradeBookingResult result = new TradeBookingResult(trade, position);
        
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(result);

        tradeFeedHandler.onMessage(testEnvelope, testOrder);

        verify(tradeService, times(1)).processTrade(testOrder);
    }
}
