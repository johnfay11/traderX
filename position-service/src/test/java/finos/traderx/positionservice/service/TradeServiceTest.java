package finos.traderx.positionservice.service;

import finos.traderx.positionservice.model.Trade;
import finos.traderx.positionservice.repository.TradeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TradeServiceTest {

    @Mock
    private TradeRepository tradeRepository;

    @InjectMocks
    private TradeService tradeService;

    private Trade testTrade;

    @BeforeEach
    void setUp() {
        testTrade = new Trade();
        testTrade.setAccountId(1);
        testTrade.setSecurity("AAPL");
        testTrade.setQuantity(100);
    }

    @Test
    void shouldGetAllTrades_WhenTradesExist() {
        Trade trade1 = new Trade();
        trade1.setAccountId(1);
        trade1.setSecurity("AAPL");

        Trade trade2 = new Trade();
        trade2.setAccountId(2);
        trade2.setSecurity("GOOGL");

        when(tradeRepository.findAll()).thenReturn(Arrays.asList(trade1, trade2));

        List<Trade> result = tradeService.getAllTrades();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("AAPL", result.get(0).getSecurity());
        assertEquals("GOOGL", result.get(1).getSecurity());
        verify(tradeRepository, times(1)).findAll();
    }

    @Test
    void shouldGetAllTrades_WhenNoTradesExist() {
        when(tradeRepository.findAll()).thenReturn(Collections.emptyList());

        List<Trade> result = tradeService.getAllTrades();

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(tradeRepository, times(1)).findAll();
    }

    @Test
    void shouldGetAllTrades_WithSingleTrade() {
        when(tradeRepository.findAll()).thenReturn(Collections.singletonList(testTrade));

        List<Trade> result = tradeService.getAllTrades();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("AAPL", result.get(0).getSecurity());
    }

    @Test
    void shouldGetTradesByAccountID_WhenTradesExist() {
        when(tradeRepository.findByAccountId(1)).thenReturn(Collections.singletonList(testTrade));

        List<Trade> result = tradeService.getTradesByAccountID(1);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(1, result.get(0).getAccountId());
        verify(tradeRepository, times(1)).findByAccountId(1);
    }

    @Test
    void shouldGetTradesByAccountID_WhenNoTradesExist() {
        when(tradeRepository.findByAccountId(999)).thenReturn(Collections.emptyList());

        List<Trade> result = tradeService.getTradesByAccountID(999);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void shouldGetTradesByAccountID_WithZeroId() {
        when(tradeRepository.findByAccountId(0)).thenReturn(Collections.emptyList());

        List<Trade> result = tradeService.getTradesByAccountID(0);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void shouldGetTradesByAccountID_WithNegativeId() {
        when(tradeRepository.findByAccountId(-1)).thenReturn(Collections.emptyList());

        List<Trade> result = tradeService.getTradesByAccountID(-1);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void shouldGetTradesByAccountID_WithMultipleTrades() {
        Trade trade1 = new Trade();
        trade1.setAccountId(1);
        trade1.setSecurity("AAPL");

        Trade trade2 = new Trade();
        trade2.setAccountId(1);
        trade2.setSecurity("GOOGL");

        when(tradeRepository.findByAccountId(1)).thenReturn(Arrays.asList(trade1, trade2));

        List<Trade> result = tradeService.getTradesByAccountID(1);

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("AAPL", result.get(0).getSecurity());
        assertEquals("GOOGL", result.get(1).getSecurity());
    }
}
