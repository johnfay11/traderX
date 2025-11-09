package finos.traderx.tradeservice;

import finos.traderx.messaging.Publisher;
import finos.traderx.tradeservice.model.TradeOrder;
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
    void shouldCreateTradePublisher() {
        Publisher<TradeOrder> publisher = pubSubConfig.tradePublisher();

        assertNotNull(publisher);
    }

    @Test
    void shouldCreateMultipleTradePublishers() {
        Publisher<TradeOrder> publisher1 = pubSubConfig.tradePublisher();
        Publisher<TradeOrder> publisher2 = pubSubConfig.tradePublisher();

        assertNotNull(publisher1);
        assertNotNull(publisher2);
        assertNotSame(publisher1, publisher2);
    }

    @Test
    void shouldCreateTradePublisherWithNullAddress() {
        ReflectionTestUtils.setField(pubSubConfig, "tradeFeedAddress", null);

        Publisher<TradeOrder> publisher = pubSubConfig.tradePublisher();

        assertNotNull(publisher);
    }

    @Test
    void shouldCreateTradePublisherWithEmptyAddress() {
        ReflectionTestUtils.setField(pubSubConfig, "tradeFeedAddress", "");

        Publisher<TradeOrder> publisher = pubSubConfig.tradePublisher();

        assertNotNull(publisher);
    }

    @Test
    void shouldCreateTradePublisherWithCustomAddress() {
        ReflectionTestUtils.setField(pubSubConfig, "tradeFeedAddress", "http://custom-host:8080");

        Publisher<TradeOrder> publisher = pubSubConfig.tradePublisher();

        assertNotNull(publisher);
    }

    @Test
    void shouldCreatePublisherWithCorrectType() {
        Publisher<TradeOrder> publisher = pubSubConfig.tradePublisher();

        assertTrue(publisher instanceof Publisher);
    }
}
