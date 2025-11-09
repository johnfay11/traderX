package finos.traderx.tradeprocessor;

import finos.traderx.messaging.Envelope;
import finos.traderx.messaging.socketio.SocketIOEnvelope;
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

        testOrder = new TradeOrder("TEST-001", 1, "AAPL", TradeSide.Buy, 100);

        testEnvelope = new SocketIOEnvelope<>("/test/topic", testOrder);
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
        TradeOrder buyOrder = new TradeOrder("TEST-002", 1, "AAPL", TradeSide.Buy, 100);
        Envelope<TradeOrder> buyEnvelope = new SocketIOEnvelope<>("/test/topic", buyOrder);
        Trade trade = new Trade();
        Position position = new Position();
        TradeBookingResult result = new TradeBookingResult(trade, position);
        
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(result);

        tradeFeedHandler.onMessage(buyEnvelope, buyOrder);

        verify(tradeService, times(1)).processTrade(buyOrder);
    }

    @Test
    void shouldProcessMessage_WithSellOrder() {
        TradeOrder sellOrder = new TradeOrder("TEST-003", 1, "AAPL", TradeSide.Sell, 100);
        Envelope<TradeOrder> sellEnvelope = new SocketIOEnvelope<>("/test/topic", sellOrder);
        Trade trade = new Trade();
        Position position = new Position();
        TradeBookingResult result = new TradeBookingResult(trade, position);
        
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(result);

        tradeFeedHandler.onMessage(sellEnvelope, sellOrder);

        verify(tradeService, times(1)).processTrade(sellOrder);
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
        TradeOrder zeroOrder = new TradeOrder("TEST-004", 1, "AAPL", TradeSide.Buy, 0);
        Envelope<TradeOrder> zeroEnvelope = new SocketIOEnvelope<>("/test/topic", zeroOrder);
        Trade trade = new Trade();
        Position position = new Position();
        TradeBookingResult result = new TradeBookingResult(trade, position);
        
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(result);

        tradeFeedHandler.onMessage(zeroEnvelope, zeroOrder);

        verify(tradeService, times(1)).processTrade(zeroOrder);
    }

    @Test
    void shouldProcessMessage_WithNullSecurity() {
        TradeOrder nullSecOrder = new TradeOrder("TEST-005", 1, null, TradeSide.Buy, 100);
        Envelope<TradeOrder> nullSecEnvelope = new SocketIOEnvelope<>("/test/topic", nullSecOrder);
        Trade trade = new Trade();
        Position position = new Position();
        TradeBookingResult result = new TradeBookingResult(trade, position);
        
        when(tradeService.processTrade(any(TradeOrder.class))).thenReturn(result);

        tradeFeedHandler.onMessage(nullSecEnvelope, nullSecOrder);

        verify(tradeService, times(1)).processTrade(nullSecOrder);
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
