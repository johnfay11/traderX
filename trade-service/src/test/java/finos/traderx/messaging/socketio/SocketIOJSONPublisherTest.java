package finos.traderx.messaging.socketio;

import finos.traderx.messaging.PubSubException;
import finos.traderx.tradeservice.model.TradeOrder;
import finos.traderx.tradeservice.model.TradeSide;
import io.socket.client.IO;
import io.socket.client.Socket;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.net.URI;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SocketIOJSONPublisherTest {

    private TestSocketIOJSONPublisher publisher;
    private Socket mockSocket;

    static class TestSocketIOJSONPublisher extends SocketIOJSONPublisher<TradeOrder> {
        private Socket mockSocket;

        public void setMockSocket(Socket socket) {
            this.mockSocket = socket;
            this.socket = socket;
        }

        @Override
        protected Socket internalConnect(URI uri) throws Exception {
            if (mockSocket != null) {
                return mockSocket;
            }
            return super.internalConnect(uri);
        }
    }

    @BeforeEach
    void setUp() {
        publisher = new TestSocketIOJSONPublisher();
        mockSocket = mock(Socket.class);
        publisher.setMockSocket(mockSocket);
    }

    @Test
    void setSocketAddress_shouldSetAddress_whenValidAddress() {
        String address = "http://localhost:3000";

        publisher.setSocketAddress(address);

        assertEquals(address, publisher.socketAddress);
    }

    @Test
    void setSocketAddress_shouldSetAddress_whenNullAddress() {
        publisher.setSocketAddress(null);

        assertNull(publisher.socketAddress);
    }

    @Test
    void setTopic_shouldSetTopic_whenValidTopic() {
        String topic = "/trades";

        publisher.setTopic(topic);

        assertEquals(topic, publisher.topic);
    }

    @Test
    void setTopic_shouldSetTopic_whenNullTopic() {
        publisher.setTopic(null);

        assertNull(publisher.topic);
    }

    @Test
    void isConnected_shouldReturnFalse_whenNotConnected() {
        assertFalse(publisher.isConnected());
    }

    @Test
    void isConnected_shouldReturnTrue_whenConnected() {
        publisher.connected = true;

        assertTrue(publisher.isConnected());
    }

    @Test
    void publish_shouldUseDefaultTopic_whenOnlyMessageProvided() throws PubSubException {
        publisher.setTopic("/trades");
        publisher.connected = true;
        TradeOrder message = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 100);

        publisher.publish(message);

        verify(mockSocket, times(1)).emit(eq("publish"), any());
    }

    @Test
    void publish_shouldThrowException_whenNotConnected() {
        publisher.connected = false;
        TradeOrder message = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 100);

        PubSubException exception = assertThrows(PubSubException.class, () -> {
            publisher.publish("/trades", message);
        });

        assertTrue(exception.getMessage().contains("not connected"));
    }

    @Test
    void publish_shouldEmitMessage_whenConnectedAndValidMessage() throws PubSubException {
        publisher.connected = true;
        TradeOrder message = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 100);

        publisher.publish("/trades", message);

        verify(mockSocket, times(1)).emit(eq("publish"), any());
    }

    @Test
    void publish_shouldThrowException_whenNotConnectedWithTopic() {
        publisher.connected = false;
        TradeOrder message = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 100);

        assertThrows(PubSubException.class, () -> {
            publisher.publish("/trades", message);
        });
    }

    @Test
    void disconnect_shouldDisconnectSocket_whenConnected() throws PubSubException {
        publisher.connected = true;
        when(mockSocket.connected()).thenReturn(true);

        publisher.disconnect();

        verify(mockSocket, times(1)).disconnect();
        assertNull(publisher.socket);
    }

    @Test
    void disconnect_shouldNotDisconnect_whenNotConnected() throws PubSubException {
        publisher.connected = false;

        publisher.disconnect();

        verify(mockSocket, never()).disconnect();
    }

    @Test
    void disconnect_shouldNotDisconnect_whenSocketIsNull() throws PubSubException {
        publisher.socket = null;

        publisher.disconnect();

        verify(mockSocket, never()).disconnect();
    }

    @Test
    void connect_shouldCreateSocket_whenValidAddress() throws PubSubException {
        publisher.setSocketAddress("http://localhost:3000");

        publisher.connect();

        assertNotNull(publisher.socket);
    }

    @Test
    void connect_shouldDisconnectExistingSocket_whenAlreadyConnected() throws PubSubException {
        publisher.socket = mockSocket;

        publisher.connect();

        verify(mockSocket, times(1)).disconnect();
    }

    @Test
    void getIOOptions_shouldReturnOptions() {
        IO.Options options = publisher.getIOOptions();

        assertNotNull(options);
    }

    @Test
    void setSocketAddress_shouldSetAddress_whenEmptyString() {
        publisher.setSocketAddress("");

        assertEquals("", publisher.socketAddress);
    }

    @Test
    void setTopic_shouldSetTopic_whenEmptyString() {
        publisher.setTopic("");

        assertEquals("", publisher.topic);
    }

    @Test
    void publish_shouldNotThrowException_whenNullMessage() throws PubSubException {
        publisher.connected = true;

        assertDoesNotThrow(() -> {
            publisher.publish("/trades", null);
        });
    }

    @Test
    void publish_shouldHandleNullTopic_whenConnected() throws PubSubException {
        publisher.connected = true;
        TradeOrder message = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 100);

        publisher.publish(null, message);

        verify(mockSocket, times(1)).emit(eq("publish"), any());
    }

    @Test
    void setSocketAddress_shouldSetAddress_whenSpecialCharacters() {
        String address = "http://localhost:3000/path?query=value";

        publisher.setSocketAddress(address);

        assertEquals(address, publisher.socketAddress);
    }

    @Test
    void setTopic_shouldSetTopic_whenSpecialCharacters() {
        String topic = "/trades/!@#$%";

        publisher.setTopic(topic);

        assertEquals(topic, publisher.topic);
    }

    @Test
    void disconnect_shouldSetSocketToNull_whenDisconnected() throws PubSubException {
        publisher.connected = true;
        publisher.socket = mockSocket;

        publisher.disconnect();

        assertNull(publisher.socket);
    }

    @Test
    void isConnected_shouldReturnConnectedState() {
        publisher.connected = false;
        assertFalse(publisher.isConnected());

        publisher.connected = true;
        assertTrue(publisher.isConnected());
    }

    @Test
    void publish_shouldFormatMessage_whenValidTopicAndMessage() throws PubSubException {
        publisher.connected = true;
        TradeOrder message = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 100);

        publisher.publish("/trades", message);

        ArgumentCaptor<Object> captor = ArgumentCaptor.forClass(Object.class);
        verify(mockSocket).emit(eq("publish"), captor.capture());
        assertNotNull(captor.getValue());
    }
}
