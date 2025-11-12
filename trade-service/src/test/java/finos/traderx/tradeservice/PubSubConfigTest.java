package finos.traderx.tradeservice;

import finos.traderx.messaging.Publisher;
import finos.traderx.messaging.socketio.SocketIOJSONPublisher;
import finos.traderx.tradeservice.model.TradeOrder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

class PubSubConfigTest {

    private PubSubConfig config;

    @BeforeEach
    void setUp() {
        config = new PubSubConfig();
    }

    @Test
    void tradePublisher_shouldReturnPublisher_whenCalled() {
        ReflectionTestUtils.setField(config, "tradeFeedAddress", "http://localhost:18086");

        Publisher<TradeOrder> publisher = config.tradePublisher();

        assertNotNull(publisher);
    }

    @Test
    void tradePublisher_shouldReturnSocketIOJSONPublisher_whenCalled() {
        ReflectionTestUtils.setField(config, "tradeFeedAddress", "http://localhost:18086");

        Publisher<TradeOrder> publisher = config.tradePublisher();

        assertTrue(publisher instanceof SocketIOJSONPublisher);
    }

    @Test
    void tradePublisher_shouldSetTopic_whenCalled() {
        ReflectionTestUtils.setField(config, "tradeFeedAddress", "http://localhost:18086");

        Publisher<TradeOrder> publisher = config.tradePublisher();
        SocketIOJSONPublisher<TradeOrder> socketPublisher = (SocketIOJSONPublisher<TradeOrder>) publisher;

        String topic = (String) ReflectionTestUtils.getField(socketPublisher, "topic");
        assertEquals("/trades", topic);
    }

    @Test
    void tradePublisher_shouldSetSocketAddress_whenCalled() {
        String address = "http://localhost:18086";
        ReflectionTestUtils.setField(config, "tradeFeedAddress", address);

        Publisher<TradeOrder> publisher = config.tradePublisher();
        SocketIOJSONPublisher<TradeOrder> socketPublisher = (SocketIOJSONPublisher<TradeOrder>) publisher;

        String socketAddress = (String) ReflectionTestUtils.getField(socketPublisher, "socketAddress");
        assertEquals(address, socketAddress);
    }

    @Test
    void tradePublisher_shouldReturnNewInstance_whenCalledMultipleTimes() {
        ReflectionTestUtils.setField(config, "tradeFeedAddress", "http://localhost:18086");

        Publisher<TradeOrder> publisher1 = config.tradePublisher();
        Publisher<TradeOrder> publisher2 = config.tradePublisher();

        assertNotSame(publisher1, publisher2);
    }

    @Test
    void tradePublisher_shouldSetSocketAddress_whenNullAddress() {
        ReflectionTestUtils.setField(config, "tradeFeedAddress", null);

        Publisher<TradeOrder> publisher = config.tradePublisher();
        SocketIOJSONPublisher<TradeOrder> socketPublisher = (SocketIOJSONPublisher<TradeOrder>) publisher;

        String socketAddress = (String) ReflectionTestUtils.getField(socketPublisher, "socketAddress");
        assertNull(socketAddress);
    }

    @Test
    void tradePublisher_shouldSetSocketAddress_whenEmptyAddress() {
        ReflectionTestUtils.setField(config, "tradeFeedAddress", "");

        Publisher<TradeOrder> publisher = config.tradePublisher();
        SocketIOJSONPublisher<TradeOrder> socketPublisher = (SocketIOJSONPublisher<TradeOrder>) publisher;

        String socketAddress = (String) ReflectionTestUtils.getField(socketPublisher, "socketAddress");
        assertEquals("", socketAddress);
    }

    @Test
    void tradePublisher_shouldSetSocketAddress_whenCustomAddress() {
        String customAddress = "http://custom-host:9999";
        ReflectionTestUtils.setField(config, "tradeFeedAddress", customAddress);

        Publisher<TradeOrder> publisher = config.tradePublisher();
        SocketIOJSONPublisher<TradeOrder> socketPublisher = (SocketIOJSONPublisher<TradeOrder>) publisher;

        String socketAddress = (String) ReflectionTestUtils.getField(socketPublisher, "socketAddress");
        assertEquals(customAddress, socketAddress);
    }

    @Test
    void tradePublisher_shouldSetSocketAddress_whenAddressWithPath() {
        String addressWithPath = "http://localhost:18086/path/to/socket";
        ReflectionTestUtils.setField(config, "tradeFeedAddress", addressWithPath);

        Publisher<TradeOrder> publisher = config.tradePublisher();
        SocketIOJSONPublisher<TradeOrder> socketPublisher = (SocketIOJSONPublisher<TradeOrder>) publisher;

        String socketAddress = (String) ReflectionTestUtils.getField(socketPublisher, "socketAddress");
        assertEquals(addressWithPath, socketAddress);
    }

    @Test
    void tradePublisher_shouldSetSocketAddress_whenAddressWithQueryParams() {
        String addressWithQuery = "http://localhost:18086?param=value";
        ReflectionTestUtils.setField(config, "tradeFeedAddress", addressWithQuery);

        Publisher<TradeOrder> publisher = config.tradePublisher();
        SocketIOJSONPublisher<TradeOrder> socketPublisher = (SocketIOJSONPublisher<TradeOrder>) publisher;

        String socketAddress = (String) ReflectionTestUtils.getField(socketPublisher, "socketAddress");
        assertEquals(addressWithQuery, socketAddress);
    }

    @Test
    void tradePublisher_shouldAlwaysSetTradesTopic() {
        ReflectionTestUtils.setField(config, "tradeFeedAddress", "http://localhost:18086");

        Publisher<TradeOrder> publisher = config.tradePublisher();
        SocketIOJSONPublisher<TradeOrder> socketPublisher = (SocketIOJSONPublisher<TradeOrder>) publisher;

        String topic = (String) ReflectionTestUtils.getField(socketPublisher, "topic");
        assertEquals("/trades", topic);
    }

    @Test
    void config_shouldBeInstantiable() {
        PubSubConfig newConfig = new PubSubConfig();

        assertNotNull(newConfig);
    }

    @Test
    void tradePublisher_shouldReturnPublisherOfTradeOrder() {
        ReflectionTestUtils.setField(config, "tradeFeedAddress", "http://localhost:18086");

        Publisher<TradeOrder> publisher = config.tradePublisher();

        assertNotNull(publisher);
        assertTrue(publisher instanceof Publisher);
    }

    @Test
    void tradePublisher_shouldSetSocketAddress_whenHttpsAddress() {
        String httpsAddress = "https://secure-host:443";
        ReflectionTestUtils.setField(config, "tradeFeedAddress", httpsAddress);

        Publisher<TradeOrder> publisher = config.tradePublisher();
        SocketIOJSONPublisher<TradeOrder> socketPublisher = (SocketIOJSONPublisher<TradeOrder>) publisher;

        String socketAddress = (String) ReflectionTestUtils.getField(socketPublisher, "socketAddress");
        assertEquals(httpsAddress, socketAddress);
    }

    @Test
    void tradePublisher_shouldSetSocketAddress_whenLocalhostAddress() {
        String localhostAddress = "http://localhost:18086";
        ReflectionTestUtils.setField(config, "tradeFeedAddress", localhostAddress);

        Publisher<TradeOrder> publisher = config.tradePublisher();
        SocketIOJSONPublisher<TradeOrder> socketPublisher = (SocketIOJSONPublisher<TradeOrder>) publisher;

        String socketAddress = (String) ReflectionTestUtils.getField(socketPublisher, "socketAddress");
        assertEquals(localhostAddress, socketAddress);
    }

    @Test
    void tradePublisher_shouldSetSocketAddress_when127001Address() {
        String localAddress = "http://127.0.0.1:18086";
        ReflectionTestUtils.setField(config, "tradeFeedAddress", localAddress);

        Publisher<TradeOrder> publisher = config.tradePublisher();
        SocketIOJSONPublisher<TradeOrder> socketPublisher = (SocketIOJSONPublisher<TradeOrder>) publisher;

        String socketAddress = (String) ReflectionTestUtils.getField(socketPublisher, "socketAddress");
        assertEquals(localAddress, socketAddress);
    }
}
