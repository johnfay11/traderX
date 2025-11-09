package finos.traderx.positionservice.controller;

import finos.traderx.positionservice.model.Trade;
import finos.traderx.positionservice.service.TradeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TradeControllerTest {

    @Mock
    private TradeService tradeService;

    @InjectMocks
    private TradeController tradeController;

    private Trade testTrade;

    @BeforeEach
    void setUp() {
        testTrade = new Trade();
        testTrade.setAccountId(1);
        testTrade.setSecurity("AAPL");
        testTrade.setQuantity(100);
    }

    @Test
    void shouldGetTradesByAccountId_WhenTradesExist() {
        when(tradeService.getTradesByAccountID(1)).thenReturn(Collections.singletonList(testTrade));

        ResponseEntity<List<Trade>> response = tradeController.getByAccountId(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
        assertEquals("AAPL", response.getBody().get(0).getSecurity());
        verify(tradeService, times(1)).getTradesByAccountID(1);
    }

    @Test
    void shouldGetTradesByAccountId_WhenNoTradesExist() {
        when(tradeService.getTradesByAccountID(999)).thenReturn(Collections.emptyList());

        ResponseEntity<List<Trade>> response = tradeController.getByAccountId(999);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());
    }

    @Test
    void shouldGetTradesByAccountId_WithZeroId() {
        when(tradeService.getTradesByAccountID(0)).thenReturn(Collections.emptyList());

        ResponseEntity<List<Trade>> response = tradeController.getByAccountId(0);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    @Test
    void shouldGetTradesByAccountId_WithNegativeId() {
        when(tradeService.getTradesByAccountID(-1)).thenReturn(Collections.emptyList());

        ResponseEntity<List<Trade>> response = tradeController.getByAccountId(-1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void shouldGetTradesByAccountId_WithMultipleTrades() {
        Trade trade1 = new Trade();
        trade1.setAccountId(1);
        trade1.setSecurity("AAPL");

        Trade trade2 = new Trade();
        trade2.setAccountId(1);
        trade2.setSecurity("GOOGL");

        when(tradeService.getTradesByAccountID(1)).thenReturn(Arrays.asList(trade1, trade2));

        ResponseEntity<List<Trade>> response = tradeController.getByAccountId(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().size());
    }

    @Test
    void shouldGetAllTrades_WhenTradesExist() {
        Trade trade1 = new Trade();
        trade1.setAccountId(1);
        Trade trade2 = new Trade();
        trade2.setAccountId(2);

        when(tradeService.getAllTrades()).thenReturn(Arrays.asList(trade1, trade2));

        ResponseEntity<List<Trade>> response = tradeController.getAllTrades();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
        verify(tradeService, times(1)).getAllTrades();
    }

    @Test
    void shouldGetAllTrades_WhenNoTradesExist() {
        when(tradeService.getAllTrades()).thenReturn(Collections.emptyList());

        ResponseEntity<List<Trade>> response = tradeController.getAllTrades();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());
    }

    @Test
    void shouldHandleGeneralException() {
        Exception exception = new Exception("Internal error");

        ResponseEntity<String> response = tradeController.generalError(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals("Internal error", response.getBody());
    }

    @Test
    void shouldHandleGeneralException_WithNullMessage() {
        Exception exception = new Exception((String) null);

        ResponseEntity<String> response = tradeController.generalError(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void shouldHandleRuntimeException() {
        RuntimeException exception = new RuntimeException("Runtime error");

        ResponseEntity<String> response = tradeController.generalError(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals("Runtime error", response.getBody());
    }
}
