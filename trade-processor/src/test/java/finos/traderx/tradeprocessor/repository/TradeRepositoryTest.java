package finos.traderx.tradeprocessor.repository;

import finos.traderx.tradeprocessor.model.Trade;
import finos.traderx.tradeprocessor.model.TradeSide;
import finos.traderx.tradeprocessor.model.TradeState;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class TradeRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private TradeRepository tradeRepository;

    @Test
    void shouldSaveTrade() {
        Trade trade = new Trade();
        trade.setId("TRADE-001");
        trade.setAccountId(1);
        trade.setSecurity("AAPL");
        trade.setQuantity(100);
        trade.setSide(TradeSide.Buy);
        trade.setState(TradeState.New);
        trade.setCreated(new Date());
        trade.setUpdated(new Date());

        Trade saved = tradeRepository.save(trade);

        assertNotNull(saved);
        assertEquals("TRADE-001", saved.getId());
        assertEquals(1, saved.getAccountId());
        assertEquals("AAPL", saved.getSecurity());
    }

    @Test
    void shouldFindByAccountId() {
        Trade trade1 = new Trade();
        trade1.setId("TRADE-001");
        trade1.setAccountId(1);
        trade1.setSecurity("AAPL");
        trade1.setQuantity(100);
        entityManager.persistAndFlush(trade1);

        Trade trade2 = new Trade();
        trade2.setId("TRADE-002");
        trade2.setAccountId(1);
        trade2.setSecurity("GOOGL");
        trade2.setQuantity(50);
        entityManager.persistAndFlush(trade2);

        List<Trade> trades = tradeRepository.findByAccountId(1);

        assertNotNull(trades);
        assertEquals(2, trades.size());
    }

    @Test
    void shouldReturnEmptyListWhenNoTradesForAccount() {
        List<Trade> trades = tradeRepository.findByAccountId(999);

        assertNotNull(trades);
        assertTrue(trades.isEmpty());
    }

    @Test
    void shouldUpdateTrade() {
        Trade trade = new Trade();
        trade.setId("TRADE-001");
        trade.setAccountId(1);
        trade.setSecurity("AAPL");
        trade.setQuantity(100);
        trade.setState(TradeState.New);
        entityManager.persistAndFlush(trade);

        trade.setState(TradeState.Settled);
        Trade updated = tradeRepository.save(trade);

        assertEquals(TradeState.Settled, updated.getState());
    }

    @Test
    void shouldDeleteTrade() {
        Trade trade = new Trade();
        trade.setId("TRADE-001");
        trade.setAccountId(1);
        trade.setSecurity("AAPL");
        entityManager.persistAndFlush(trade);

        tradeRepository.delete(trade);
        entityManager.flush();

        List<Trade> trades = tradeRepository.findByAccountId(1);
        assertTrue(trades.isEmpty() || !trades.contains(trade));
    }

    @Test
    void shouldFindAllTrades() {
        Trade trade1 = new Trade();
        trade1.setId("TRADE-001");
        trade1.setAccountId(1);
        trade1.setSecurity("AAPL");
        entityManager.persistAndFlush(trade1);

        Trade trade2 = new Trade();
        trade2.setId("TRADE-002");
        trade2.setAccountId(2);
        trade2.setSecurity("GOOGL");
        entityManager.persistAndFlush(trade2);

        List<Trade> trades = tradeRepository.findAll();

        assertNotNull(trades);
        assertTrue(trades.size() >= 2);
    }

    @Test
    void shouldSaveTradeWithNullQuantity() {
        Trade trade = new Trade();
        trade.setId("TRADE-001");
        trade.setAccountId(1);
        trade.setSecurity("AAPL");
        trade.setQuantity(null);

        Trade saved = tradeRepository.save(trade);

        assertNotNull(saved);
        assertNull(saved.getQuantity());
    }

    @Test
    void shouldSaveTradeWithZeroQuantity() {
        Trade trade = new Trade();
        trade.setId("TRADE-001");
        trade.setAccountId(1);
        trade.setSecurity("AAPL");
        trade.setQuantity(0);

        Trade saved = tradeRepository.save(trade);

        assertNotNull(saved);
        assertEquals(0, saved.getQuantity());
    }

    @Test
    void shouldSaveTradeWithNegativeQuantity() {
        Trade trade = new Trade();
        trade.setId("TRADE-001");
        trade.setAccountId(1);
        trade.setSecurity("AAPL");
        trade.setQuantity(-100);

        Trade saved = tradeRepository.save(trade);

        assertNotNull(saved);
        assertEquals(-100, saved.getQuantity());
    }

    @Test
    void shouldSaveTradeWithDefaultState() {
        Trade trade = new Trade();
        trade.setId("TRADE-001");
        trade.setAccountId(1);
        trade.setSecurity("AAPL");

        Trade saved = tradeRepository.save(trade);

        assertNotNull(saved);
        assertEquals(TradeState.New, saved.getState());
    }

    @Test
    void shouldSaveTradeWithBuySide() {
        Trade trade = new Trade();
        trade.setId("TRADE-001");
        trade.setAccountId(1);
        trade.setSecurity("AAPL");
        trade.setSide(TradeSide.Buy);

        Trade saved = tradeRepository.save(trade);

        assertNotNull(saved);
        assertEquals(TradeSide.Buy, saved.getSide());
    }

    @Test
    void shouldSaveTradeWithSellSide() {
        Trade trade = new Trade();
        trade.setId("TRADE-001");
        trade.setAccountId(1);
        trade.setSecurity("AAPL");
        trade.setSide(TradeSide.Sell);

        Trade saved = tradeRepository.save(trade);

        assertNotNull(saved);
        assertEquals(TradeSide.Sell, saved.getSide());
    }

    @Test
    void shouldCountTrades() {
        Trade trade1 = new Trade();
        trade1.setId("TRADE-001");
        trade1.setAccountId(1);
        trade1.setSecurity("AAPL");
        entityManager.persistAndFlush(trade1);

        Trade trade2 = new Trade();
        trade2.setId("TRADE-002");
        trade2.setAccountId(2);
        trade2.setSecurity("GOOGL");
        entityManager.persistAndFlush(trade2);

        long count = tradeRepository.count();

        assertTrue(count >= 2);
    }
}
