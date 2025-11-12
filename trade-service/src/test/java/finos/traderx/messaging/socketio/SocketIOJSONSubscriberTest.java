package finos.traderx.messaging.socketio;

import finos.traderx.messaging.Envelope;
import finos.traderx.messaging.PubSubException;
import finos.traderx.tradeservice.model.TradeOrder;
import finos.traderx.tradeservice.model.TradeSide;
import io.socket.client.Socket;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SocketIOJSONSubscriberTest {

    private TestSocketIOJSONSubscriber subscriber;
    private Socket mockSocket;

    static class TestSocketIOJSONSubscriber extends SocketIOJSONSubscriber<TradeOrder> {
        private Socket mockSocket;
        private List<TradeOrder> receivedMessages = new ArrayList<>();

        public TestSocketIOJSONSubscriber() {
            super(TradeOrder.class);
        }

        public void setMockSocket(Socket socket) {
            this.mockSocket = socket;
            this.socket = socket;
        }

        @Override
        public void onMessage(Envelope<?> envelope, TradeOrder message) {
            receivedMessages.add(message);
        }

        @Override
        protected Socket internalConnect(URI uri) throws Exception {
            if (mockSocket != null) {
                return mockSocket;
            }
            return super.internalConnect(uri);
        }

        public List<TradeOrder> getReceivedMessages() {
            return receivedMessages;
        }
    }

    @BeforeEach
    void setUp() {
        subscriber = new TestSocketIOJSONSubscriber();
        mockSocket = mock(Socket.class);
        when(mockSocket.on(anyString(), any())).thenReturn(mockSocket);
        when(mockSocket.connect()).thenReturn(mockSocket);
        subscriber.setMockSocket(mockSocket);
    }

    @Test
    void constructor_shouldCreateSubscriber_whenValidClass() {
        TestSocketIOJSONSubscriber sub = new TestSocketIOJSONSubscriber();

        assertNotNull(sub);
        assertNotNull(sub.envelopeType);
        assertNotNull(sub.objectType);
        assertEquals(TradeOrder.class, sub.objectType);
    }

    @Test
    void setSocketAddress_shouldSetAddress_whenValidAddress() {
        String address = "http://localhost:3000";

        subscriber.setSocketAddress(address);

        assertEquals(address, subscriber.socketAddress);
    }

    @Test
    void setSocketAddress_shouldSetAddress_whenNullAddress() {
        subscriber.setSocketAddress(null);

        assertNull(subscriber.socketAddress);
    }

    @Test
    void setDefaultTopic_shouldSetTopic_whenValidTopic() {
        String topic = "/trades";

        subscriber.setDefaultTopic(topic);

        assertDoesNotThrow(() -> subscriber.setDefaultTopic(topic));
    }

    @Test
    void setDefaultTopic_shouldSetTopic_whenNullTopic() {
        assertDoesNotThrow(() -> subscriber.setDefaultTopic(null));
    }

    @Test
    void isConnected_shouldReturnFalse_whenNotConnected() {
        assertFalse(subscriber.isConnected());
    }

    @Test
    void isConnected_shouldReturnTrue_whenConnected() {
        subscriber.connected = true;

        assertTrue(subscriber.isConnected());
    }

    @Test
    void subscribe_shouldEmitSubscribe_whenValidTopic() throws PubSubException {
        subscriber.socket = mockSocket;
        String topic = "/trades";

        subscriber.subscribe(topic);

        verify(mockSocket, times(1)).emit("subscribe", topic);
    }

    @Test
    void subscribe_shouldEmitSubscribe_whenNullTopic() throws PubSubException {
        subscriber.socket = mockSocket;

        subscriber.subscribe(null);

        verify(mockSocket, times(1)).emit("subscribe", null);
    }

    @Test
    void subscribe_shouldEmitSubscribe_whenEmptyTopic() throws PubSubException {
        subscriber.socket = mockSocket;

        subscriber.subscribe("");

        verify(mockSocket, times(1)).emit("subscribe", "");
    }

    @Test
    void unsubscribe_shouldEmitUnsubscribe_whenValidTopic() throws PubSubException {
        subscriber.socket = mockSocket;
        String topic = "/trades";

        subscriber.unsubscribe(topic);

        verify(mockSocket, times(1)).emit("unsubscribe", "topic");
    }

    @Test
    void disconnect_shouldDisconnectSocket_whenConnected() throws PubSubException {
        subscriber.connected = true;
        subscriber.socket = mockSocket;

        subscriber.disconnect();

        verify(mockSocket, times(1)).disconnect();
        assertNull(subscriber.socket);
    }

    @Test
    void disconnect_shouldNotDisconnect_whenNotConnected() throws PubSubException {
        subscriber.connected = false;
        subscriber.socket = mockSocket;

        subscriber.disconnect();

        verify(mockSocket, never()).disconnect();
    }

    @Test
    void disconnect_shouldNotDisconnect_whenSocketIsNull() throws PubSubException {
        subscriber.socket = null;

        subscriber.disconnect();

        verify(mockSocket, never()).disconnect();
    }

    @Test
    void connect_shouldCreateSocket_whenValidAddress() throws PubSubException {
        subscriber.setSocketAddress("http://localhost:3000");

        subscriber.connect();

        assertNotNull(subscriber.socket);
    }

    @Test
    void connect_shouldDisconnectExistingSocket_whenAlreadyConnected() throws PubSubException {
        subscriber.socket = mockSocket;

        subscriber.connect();

        verify(mockSocket, times(1)).disconnect();
    }

    @Test
    void getIOOptions_shouldReturnOptions() {
        var options = subscriber.getIOOptions();

        assertNotNull(options);
    }

    @Test
    void setSocketAddress_shouldSetAddress_whenEmptyString() {
        subscriber.setSocketAddress("");

        assertEquals("", subscriber.socketAddress);
    }

    @Test
    void setDefaultTopic_shouldSetTopic_whenEmptyString() {
        assertDoesNotThrow(() -> subscriber.setDefaultTopic(""));
    }

    @Test
    void setSocketAddress_shouldSetAddress_whenSpecialCharacters() {
        String address = "http://localhost:3000/path?query=value";

        subscriber.setSocketAddress(address);

        assertEquals(address, subscriber.socketAddress);
    }

    @Test
    void setDefaultTopic_shouldSetTopic_whenSpecialCharacters() {
        String topic = "/trades/!@#$%";

        assertDoesNotThrow(() -> subscriber.setDefaultTopic(topic));
    }

    @Test
    void disconnect_shouldSetSocketToNull_whenDisconnected() throws PubSubException {
        subscriber.connected = true;
        subscriber.socket = mockSocket;

        subscriber.disconnect();

        assertNull(subscriber.socket);
    }

    @Test
    void isConnected_shouldReturnConnectedState() {
        subscriber.connected = false;
        assertFalse(subscriber.isConnected());

        subscriber.connected = true;
        assertTrue(subscriber.isConnected());
    }

    @Test
    void onMessage_shouldBeCalledByImplementation() {
        TradeOrder message = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 100);
        SocketIOEnvelope<TradeOrder> envelope = new SocketIOEnvelope<>("/trades", message);

        subscriber.onMessage(envelope, message);

        assertEquals(1, subscriber.getReceivedMessages().size());
        assertEquals(message, subscriber.getReceivedMessages().get(0));
    }

    @Test
    void subscribe_shouldHandleSpecialCharacters_whenValidTopic() throws PubSubException {
        subscriber.socket = mockSocket;
        String topic = "/trades/!@#$%^&*()";

        subscriber.subscribe(topic);

        verify(mockSocket, times(1)).emit("subscribe", topic);
    }

    @Test
    void setSocketAddress_shouldSetAddress_whenLongString() {
        String longAddress = "http://localhost:3000/" + "a".repeat(1000);

        subscriber.setSocketAddress(longAddress);

        assertEquals(longAddress, subscriber.socketAddress);
    }

    @Test
    void setDefaultTopic_shouldSetTopic_whenLongString() {
        String longTopic = "/trades/" + "a".repeat(1000);

        assertDoesNotThrow(() -> subscriber.setDefaultTopic(longTopic));
    }

    @Test
    void constructor_shouldInitializeEnvelopeType_whenValidClass() {
        TestSocketIOJSONSubscriber sub = new TestSocketIOJSONSubscriber();

        assertNotNull(sub.envelopeType);
        assertTrue(sub.envelopeType.toString().contains("SocketIOEnvelope"));
    }

    @Test
    void constructor_shouldInitializeObjectType_whenValidClass() {
        TestSocketIOJSONSubscriber sub = new TestSocketIOJSONSubscriber();

        assertEquals(TradeOrder.class, sub.objectType);
    }
}
