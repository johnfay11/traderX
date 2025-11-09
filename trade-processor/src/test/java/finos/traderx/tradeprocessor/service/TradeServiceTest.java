package finos.traderx.tradeprocessor.service;

import finos.traderx.messaging.PubSubException;
import finos.traderx.messaging.Publisher;
import finos.traderx.tradeprocessor.model.*;
import finos.traderx.tradeprocessor.repository.PositionRepository;
import finos.traderx.tradeprocessor.repository.TradeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TradeServiceTest {

    @Mock
    private TradeRepository tradeRepository;

    @Mock
    private PositionRepository positionRepository;

    @Mock
    private Publisher<Trade> tradePublisher;

    @Mock
    private Publisher<Position> positionPublisher;

    @InjectMocks
    private TradeService tradeService;

    private TradeOrder testOrder;
    private Position testPosition;

    @BeforeEach
    void setUp() {
        testOrder = new TradeOrder("TEST-001", 1, "AAPL", TradeSide.Buy, 100);

        testPosition = new Position();
        testPosition.setAccountId(1);
        testPosition.setSecurity("AAPL");
        testPosition.setQuantity(100);
    }

    @Test
    void shouldProcessTrade_WithBuyOrder() throws PubSubException {
        when(positionRepository.findByAccountIdAndSecurity(1, "AAPL")).thenReturn(testPosition);
        when(tradeRepository.save(any(Trade.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(positionRepository.save(any(Position.class))).thenAnswer(invocation -> invocation.getArgument(0));

        TradeBookingResult result = tradeService.processTrade(testOrder);

        assertNotNull(result);
        assertNotNull(result.getTrade());
        assertNotNull(result.getPosition());
        assertEquals(200, result.getPosition().getQuantity());
        verify(tradeRepository, times(2)).save(any(Trade.class));
        verify(positionRepository, times(1)).save(any(Position.class));
        verify(tradePublisher, times(1)).publish(anyString(), any(Trade.class));
        verify(positionPublisher, times(1)).publish(anyString(), any(Position.class));
    }

    @Test
    void shouldProcessTrade_WithSellOrder() throws PubSubException {
        TradeOrder sellOrder = new TradeOrder("TEST-002", 1, "AAPL", TradeSide.Sell, 100);
        when(positionRepository.findByAccountIdAndSecurity(1, "AAPL")).thenReturn(testPosition);
        when(tradeRepository.save(any(Trade.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(positionRepository.save(any(Position.class))).thenAnswer(invocation -> invocation.getArgument(0));

        TradeBookingResult result = tradeService.processTrade(sellOrder);

        assertNotNull(result);
        assertEquals(0, result.getPosition().getQuantity());
    }

    @Test
    void shouldProcessTrade_CreateNewPosition_WhenPositionNotExists() throws PubSubException {
        when(positionRepository.findByAccountIdAndSecurity(1, "AAPL")).thenReturn(null);
        when(tradeRepository.save(any(Trade.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(positionRepository.save(any(Position.class))).thenAnswer(invocation -> invocation.getArgument(0));

        TradeBookingResult result = tradeService.processTrade(testOrder);

        assertNotNull(result);
        assertNotNull(result.getPosition());
        assertEquals(100, result.getPosition().getQuantity());
    }

    @Test
    void shouldProcessTrade_SetTradeState_ToSettled() throws PubSubException {
        when(positionRepository.findByAccountIdAndSecurity(1, "AAPL")).thenReturn(testPosition);
        when(tradeRepository.save(any(Trade.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(positionRepository.save(any(Position.class))).thenAnswer(invocation -> invocation.getArgument(0));

        TradeBookingResult result = tradeService.processTrade(testOrder);

        assertNotNull(result);
        assertEquals(TradeState.Settled, result.getTrade().getState());
    }

    @Test
    void shouldProcessTrade_GenerateRandomTradeId() throws PubSubException {
        when(positionRepository.findByAccountIdAndSecurity(1, "AAPL")).thenReturn(testPosition);
        when(tradeRepository.save(any(Trade.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(positionRepository.save(any(Position.class))).thenAnswer(invocation -> invocation.getArgument(0));

        TradeBookingResult result = tradeService.processTrade(testOrder);

        assertNotNull(result.getTrade().getId());
        assertFalse(result.getTrade().getId().isEmpty());
    }

    @Test
    void shouldProcessTrade_SetCreatedAndUpdatedDates() throws PubSubException {
        when(positionRepository.findByAccountIdAndSecurity(1, "AAPL")).thenReturn(testPosition);
        when(tradeRepository.save(any(Trade.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(positionRepository.save(any(Position.class))).thenAnswer(invocation -> invocation.getArgument(0));

        TradeBookingResult result = tradeService.processTrade(testOrder);

        assertNotNull(result.getTrade().getCreated());
        assertNotNull(result.getTrade().getUpdated());
    }

    @Test
    void shouldProcessTrade_HandlePublishException() throws PubSubException {
        when(positionRepository.findByAccountIdAndSecurity(1, "AAPL")).thenReturn(testPosition);
        when(tradeRepository.save(any(Trade.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(positionRepository.save(any(Position.class))).thenAnswer(invocation -> invocation.getArgument(0));
        doThrow(new PubSubException("Publish error")).when(tradePublisher).publish(anyString(), any(Trade.class));

        TradeBookingResult result = tradeService.processTrade(testOrder);

        assertNotNull(result);
    }

    @Test
    void shouldProcessTrade_WithZeroQuantity() throws PubSubException {
        TradeOrder zeroOrder = new TradeOrder("TEST-003", 1, "AAPL", TradeSide.Buy, 0);
        when(positionRepository.findByAccountIdAndSecurity(1, "AAPL")).thenReturn(testPosition);
        when(tradeRepository.save(any(Trade.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(positionRepository.save(any(Position.class))).thenAnswer(invocation -> invocation.getArgument(0));

        TradeBookingResult result = tradeService.processTrade(zeroOrder);

        assertNotNull(result);
        assertEquals(100, result.getPosition().getQuantity());
    }

    @Test
    void shouldProcessTrade_WithNullSecurity() throws PubSubException {
        TradeOrder nullSecOrder = new TradeOrder("TEST-004", 1, null, TradeSide.Buy, 100);
        when(positionRepository.findByAccountIdAndSecurity(1, null)).thenReturn(null);
        when(tradeRepository.save(any(Trade.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(positionRepository.save(any(Position.class))).thenAnswer(invocation -> invocation.getArgument(0));

        TradeBookingResult result = tradeService.processTrade(nullSecOrder);

        assertNotNull(result);
    }

    @Test
    void shouldProcessTrade_SaveTradeTwice() throws PubSubException {
        when(positionRepository.findByAccountIdAndSecurity(1, "AAPL")).thenReturn(testPosition);
        when(tradeRepository.save(any(Trade.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(positionRepository.save(any(Position.class))).thenAnswer(invocation -> invocation.getArgument(0));

        tradeService.processTrade(testOrder);

        verify(tradeRepository, times(2)).save(any(Trade.class));
    }

    @Test
    void shouldProcessTrade_PublishToCorrectTopic() throws PubSubException {
        when(positionRepository.findByAccountIdAndSecurity(1, "AAPL")).thenReturn(testPosition);
        when(tradeRepository.save(any(Trade.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(positionRepository.save(any(Position.class))).thenAnswer(invocation -> invocation.getArgument(0));

        tradeService.processTrade(testOrder);

        verify(tradePublisher, times(1)).publish(eq("/accounts/1/trades"), any(Trade.class));
        verify(positionPublisher, times(1)).publish(eq("/accounts/1/positions"), any(Position.class));
    }
}
