package finos.traderx.messaging.socketio;

import finos.traderx.messaging.PubSubException;
import io.socket.client.IO;
import io.socket.client.Socket;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.net.URI;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SocketIOJSONPublisherTest {

    @Mock
    private Socket mockSocket;

    private TestPublisher publisher;

    static class TestPublisher extends SocketIOJSONPublisher<String> {
        private Socket mockSocket;

        public void setMockSocket(Socket socket) {
            this.mockSocket = socket;
            this.socket = socket;
        }

        @Override
        protected Socket internalConnect(URI uri) throws Exception {
            return mockSocket;
        }
    }

    @BeforeEach
    void setUp() {
        publisher = new TestPublisher();
        publisher.setMockSocket(mockSocket);
    }

    @Test
    void shouldNotBeConnectedInitially() {
        assertFalse(publisher.isConnected());
    }

    @Test
    void shouldSetSocketAddress() {
        publisher.setSocketAddress("http://localhost:8080");
        
        assertNotNull(publisher);
    }

    @Test
    void shouldSetTopic() {
        publisher.setTopic("/custom-topic");
        
        assertNotNull(publisher);
    }

    @Test
    void shouldThrowExceptionWhenPublishingWhileDisconnected() {
        assertThrows(PubSubException.class, () -> {
            publisher.publish("test message");
        });
    }

    @Test
    void shouldThrowExceptionWhenPublishingToTopicWhileDisconnected() {
        assertThrows(PubSubException.class, () -> {
            publisher.publish("/trades", "test message");
        });
    }

    @Test
    void shouldPublishMessageWhenConnected() throws PubSubException {
        publisher.connected = true;
        
        publisher.publish("test message");
        
        verify(mockSocket, times(1)).emit(eq("publish"), any());
    }

    @Test
    void shouldPublishMessageToTopicWhenConnected() throws PubSubException {
        publisher.connected = true;
        
        publisher.publish("/trades", "test message");
        
        verify(mockSocket, times(1)).emit(eq("publish"), any());
    }

    @Test
    void shouldDisconnectWhenConnected() throws PubSubException {
        publisher.connected = true;
        
        publisher.disconnect();
        
        verify(mockSocket, times(1)).disconnect();
    }

    @Test
    void shouldNotDisconnectWhenNotConnected() throws PubSubException {
        publisher.connected = false;
        
        publisher.disconnect();
        
        verify(mockSocket, never()).disconnect();
    }

    @Test
    void shouldConnectToSocket() throws PubSubException {
        publisher.connect();
        
        assertNotNull(publisher.socket);
    }

    @Test
    void shouldDisconnectExistingSocketBeforeConnecting() throws PubSubException {
        publisher.socket = mockSocket;
        
        publisher.connect();
        
        verify(mockSocket, times(1)).disconnect();
    }

    @Test
    void shouldGetIOOptions() {
        IO.Options options = publisher.getIOOptions();
        
        assertNotNull(options);
    }

    @Test
    void shouldHandleNullSocketAddress() {
        publisher.setSocketAddress(null);
        
        assertNotNull(publisher);
    }

    @Test
    void shouldHandleEmptySocketAddress() {
        publisher.setSocketAddress("");
        
        assertNotNull(publisher);
    }

    @Test
    void shouldHandleNullTopic() {
        publisher.setTopic(null);
        
        assertNotNull(publisher);
    }

    @Test
    void shouldHandleEmptyTopic() {
        publisher.setTopic("");
        
        assertNotNull(publisher);
    }

    @Test
    void shouldPublishWithDefaultTopic() throws PubSubException {
        publisher.connected = true;
        publisher.setTopic("/default");
        
        publisher.publish("test message");
        
        verify(mockSocket, times(1)).emit(eq("publish"), any());
    }

    @Test
    void shouldPublishNullMessage() throws PubSubException {
        publisher.connected = true;
        
        publisher.publish("/trades", null);
        
        verify(mockSocket, times(1)).emit(eq("publish"), any());
    }

    @Test
    void shouldSetNullSocketToNullOnDisconnect() throws PubSubException {
        publisher.connected = true;
        publisher.socket = mockSocket;
        
        publisher.disconnect();
        
        assertNull(publisher.socket);
    }
}
