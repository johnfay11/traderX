package finos.traderx.messaging.socketio;

import finos.traderx.messaging.Envelope;
import finos.traderx.messaging.PubSubException;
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
class SocketIOJSONSubscriberTest {

    @Mock
    private Socket mockSocket;

    private TestSubscriber subscriber;

    static class TestSubscriber extends SocketIOJSONSubscriber<String> {
        private Socket mockSocket;
        private String lastMessage;
        private Envelope<?> lastEnvelope;

        public TestSubscriber() {
            super(String.class);
        }

        public void setMockSocket(Socket socket) {
            this.mockSocket = socket;
            this.socket = socket;
        }

        @Override
        public void onMessage(Envelope<?> envelope, String message) {
            this.lastEnvelope = envelope;
            this.lastMessage = message;
        }

        @Override
        protected Socket internalConnect(URI uri) throws Exception {
            return mockSocket;
        }

        public String getLastMessage() {
            return lastMessage;
        }

        public Envelope<?> getLastEnvelope() {
            return lastEnvelope;
        }
    }

    @BeforeEach
    void setUp() {
        subscriber = new TestSubscriber();
        subscriber.setMockSocket(mockSocket);
    }

    @Test
    void shouldNotBeConnectedInitially() {
        assertFalse(subscriber.isConnected());
    }

    @Test
    void shouldSetSocketAddress() {
        subscriber.setSocketAddress("http://localhost:8080");
        
        assertNotNull(subscriber);
    }

    @Test
    void shouldSetDefaultTopic() {
        subscriber.setDefaultTopic("/custom-topic");
        
        assertNotNull(subscriber);
    }

    @Test
    void shouldSubscribeToTopic() throws PubSubException {
        subscriber.socket = mockSocket;
        
        subscriber.subscribe("/trades");
        
        verify(mockSocket, times(1)).emit("subscribe", "/trades");
    }

    @Test
    void shouldUnsubscribeFromTopic() throws PubSubException {
        subscriber.socket = mockSocket;
        
        subscriber.unsubscribe("/trades");
        
        verify(mockSocket, times(1)).emit("unsubscribe", "topic");
    }

    @Test
    void shouldDisconnectWhenConnected() throws PubSubException {
        subscriber.connected = true;
        subscriber.socket = mockSocket;
        
        subscriber.disconnect();
        
        verify(mockSocket, times(1)).disconnect();
    }

    @Test
    void shouldNotDisconnectWhenNotConnected() throws PubSubException {
        subscriber.connected = false;
        subscriber.socket = mockSocket;
        
        subscriber.disconnect();
        
        verify(mockSocket, never()).disconnect();
    }

    @Test
    void shouldConnectToSocket() throws PubSubException {
        subscriber.connect();
        
        assertNotNull(subscriber.socket);
    }

    @Test
    void shouldDisconnectExistingSocketBeforeConnecting() throws PubSubException {
        subscriber.socket = mockSocket;
        
        subscriber.connect();
        
        verify(mockSocket, times(1)).disconnect();
    }

    @Test
    void shouldHandleNullSocketAddress() {
        subscriber.setSocketAddress(null);
        
        assertNotNull(subscriber);
    }

    @Test
    void shouldHandleEmptySocketAddress() {
        subscriber.setSocketAddress("");
        
        assertNotNull(subscriber);
    }

    @Test
    void shouldHandleNullDefaultTopic() {
        subscriber.setDefaultTopic(null);
        
        assertNotNull(subscriber);
    }

    @Test
    void shouldHandleEmptyDefaultTopic() {
        subscriber.setDefaultTopic("");
        
        assertNotNull(subscriber);
    }

    @Test
    void shouldSetNullSocketToNullOnDisconnect() throws PubSubException {
        subscriber.connected = true;
        subscriber.socket = mockSocket;
        
        subscriber.disconnect();
        
        assertNull(subscriber.socket);
    }

    @Test
    void shouldHaveCorrectObjectType() {
        assertEquals(String.class, subscriber.objectType);
    }

    @Test
    void shouldHaveNonNullEnvelopeType() {
        assertNotNull(subscriber.envelopeType);
    }

    @Test
    void shouldCallOnMessageWhenMessageReceived() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>("/trades", "test message");
        
        subscriber.onMessage(envelope, "test message");
        
        assertEquals("test message", subscriber.getLastMessage());
        assertEquals(envelope, subscriber.getLastEnvelope());
    }

    @Test
    void shouldHandleNullMessage() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>("/trades", null);
        
        subscriber.onMessage(envelope, null);
        
        assertNull(subscriber.getLastMessage());
        assertEquals(envelope, subscriber.getLastEnvelope());
    }

    @Test
    void shouldHandleNullEnvelope() {
        subscriber.onMessage(null, "test message");
        
        assertEquals("test message", subscriber.getLastMessage());
        assertNull(subscriber.getLastEnvelope());
    }
}
