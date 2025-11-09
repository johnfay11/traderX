package finos.traderx.tradeprocessor;

import finos.traderx.messaging.Publisher;
import finos.traderx.messaging.Subscriber;
import finos.traderx.tradeprocessor.model.Position;
import finos.traderx.tradeprocessor.model.Trade;
import finos.traderx.tradeprocessor.model.TradeOrder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class PubSubConfigTest {

    @InjectMocks
    private PubSubConfig pubSubConfig;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(pubSubConfig, "tradeFeedAddress", "http://localhost:18086");
    }

    @Test
    void shouldCreatePositionPublisher() {
        Publisher<Position> publisher = pubSubConfig.positionPublisher();

        assertNotNull(publisher);
    }

    @Test
    void shouldCreateTradePublisher() {
        Publisher<Trade> publisher = pubSubConfig.tradePublisher();

        assertNotNull(publisher);
    }

    @Test
    void shouldCreateTradeFeedHandler() {
        Subscriber<TradeOrder> subscriber = pubSubConfig.tradeFeedHandler();

        assertNotNull(subscriber);
    }

    @Test
    void shouldCreateTradeFeedHandlerAsTradeFeedHandler() {
        Subscriber<TradeOrder> subscriber = pubSubConfig.tradeFeedHandler();

        assertTrue(subscriber instanceof TradeFeedHandler);
    }

    @Test
    void shouldCreateMultiplePositionPublishers() {
        Publisher<Position> publisher1 = pubSubConfig.positionPublisher();
        Publisher<Position> publisher2 = pubSubConfig.positionPublisher();

        assertNotNull(publisher1);
        assertNotNull(publisher2);
        assertNotSame(publisher1, publisher2);
    }

    @Test
    void shouldCreateMultipleTradePublishers() {
        Publisher<Trade> publisher1 = pubSubConfig.tradePublisher();
        Publisher<Trade> publisher2 = pubSubConfig.tradePublisher();

        assertNotNull(publisher1);
        assertNotNull(publisher2);
        assertNotSame(publisher1, publisher2);
    }

    @Test
    void shouldCreateMultipleTradeFeedHandlers() {
        Subscriber<TradeOrder> subscriber1 = pubSubConfig.tradeFeedHandler();
        Subscriber<TradeOrder> subscriber2 = pubSubConfig.tradeFeedHandler();

        assertNotNull(subscriber1);
        assertNotNull(subscriber2);
        assertNotSame(subscriber1, subscriber2);
    }

    @Test
    void shouldCreatePositionPublisherWithNullAddress() {
        ReflectionTestUtils.setField(pubSubConfig, "tradeFeedAddress", null);

        Publisher<Position> publisher = pubSubConfig.positionPublisher();

        assertNotNull(publisher);
    }

    @Test
    void shouldCreateTradePublisherWithNullAddress() {
        ReflectionTestUtils.setField(pubSubConfig, "tradeFeedAddress", null);

        Publisher<Trade> publisher = pubSubConfig.tradePublisher();

        assertNotNull(publisher);
    }

    @Test
    void shouldCreateTradeFeedHandlerWithNullAddress() {
        ReflectionTestUtils.setField(pubSubConfig, "tradeFeedAddress", null);

        Subscriber<TradeOrder> subscriber = pubSubConfig.tradeFeedHandler();

        assertNotNull(subscriber);
    }

    @Test
    void shouldCreatePositionPublisherWithEmptyAddress() {
        ReflectionTestUtils.setField(pubSubConfig, "tradeFeedAddress", "");

        Publisher<Position> publisher = pubSubConfig.positionPublisher();

        assertNotNull(publisher);
    }

    @Test
    void shouldCreateTradePublisherWithEmptyAddress() {
        ReflectionTestUtils.setField(pubSubConfig, "tradeFeedAddress", "");

        Publisher<Trade> publisher = pubSubConfig.tradePublisher();

        assertNotNull(publisher);
    }

    @Test
    void shouldCreateTradeFeedHandlerWithEmptyAddress() {
        ReflectionTestUtils.setField(pubSubConfig, "tradeFeedAddress", "");

        Subscriber<TradeOrder> subscriber = pubSubConfig.tradeFeedHandler();

        assertNotNull(subscriber);
    }

    @Test
    void shouldCreateAllBeans() {
        Publisher<Position> positionPublisher = pubSubConfig.positionPublisher();
        Publisher<Trade> tradePublisher = pubSubConfig.tradePublisher();
        Subscriber<TradeOrder> tradeFeedHandler = pubSubConfig.tradeFeedHandler();

        assertNotNull(positionPublisher);
        assertNotNull(tradePublisher);
        assertNotNull(tradeFeedHandler);
    }
}
