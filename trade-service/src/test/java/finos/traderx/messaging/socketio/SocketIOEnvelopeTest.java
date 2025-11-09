package finos.traderx.messaging.socketio;

import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class SocketIOEnvelopeTest {

    @Test
    void shouldCreateEnvelopeWithDefaultConstructor() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        
        assertNotNull(envelope);
        assertNotNull(envelope.getDate());
    }

    @Test
    void shouldCreateEnvelopeWithParameterizedConstructor() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>("/trades", "test message");
        
        assertNotNull(envelope);
        assertEquals("/trades", envelope.getTopic());
        assertEquals("test message", envelope.getPayload());
        assertEquals("String", envelope.getType());
    }

    @Test
    void shouldSetAndGetTopic() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setTopic("/trades");
        
        assertEquals("/trades", envelope.getTopic());
    }

    @Test
    void shouldSetAndGetPayload() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setPayload("test message");
        
        assertEquals("test message", envelope.getPayload());
    }

    @Test
    void shouldSetAndGetType() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setType("CustomType");
        
        assertEquals("CustomType", envelope.getType());
    }

    @Test
    void shouldSetAndGetFrom() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setFrom("trade-service");
        
        assertEquals("trade-service", envelope.getFrom());
    }

    @Test
    void shouldHaveDefaultDate() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        
        assertNotNull(envelope.getDate());
        assertTrue(envelope.getDate() instanceof Date);
    }

    @Test
    void shouldInferTypeFromPayloadClass() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>("/trades", "test");
        
        assertEquals("String", envelope.getType());
    }

    @Test
    void shouldInferTypeFromIntegerPayload() {
        SocketIOEnvelope<Integer> envelope = new SocketIOEnvelope<>("/trades", 123);
        
        assertEquals("Integer", envelope.getType());
    }

    @Test
    void shouldHandleNullTopic() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setTopic(null);
        
        assertNull(envelope.getTopic());
    }

    @Test
    void shouldHandleEmptyTopic() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setTopic("");
        
        assertEquals("", envelope.getTopic());
    }

    @Test
    void shouldHandleNullPayload() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setPayload(null);
        
        assertNull(envelope.getPayload());
    }

    @Test
    void shouldHandleNullType() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setType(null);
        
        assertNull(envelope.getType());
    }

    @Test
    void shouldHandleNullFrom() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setFrom(null);
        
        assertNull(envelope.getFrom());
    }

    @Test
    void shouldHandleLongTopic() {
        String longTopic = "/trades/" + "a".repeat(1000);
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setTopic(longTopic);
        
        assertEquals(longTopic, envelope.getTopic());
    }

    @Test
    void shouldHandleSpecialCharactersInTopic() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setTopic("/trades/@#$%");
        
        assertEquals("/trades/@#$%", envelope.getTopic());
    }

    @Test
    void shouldHandleComplexPayload() {
        class TestPayload {
            String field1 = "value1";
            int field2 = 42;
        }
        TestPayload payload = new TestPayload();
        SocketIOEnvelope<TestPayload> envelope = new SocketIOEnvelope<>("/trades", payload);
        
        assertEquals(payload, envelope.getPayload());
        assertEquals("TestPayload", envelope.getType());
    }

    @Test
    void shouldOverrideInferredType() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>("/trades", "test");
        envelope.setType("CustomType");
        
        assertEquals("CustomType", envelope.getType());
    }

    @Test
    void shouldUpdateAllFields() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setTopic("/trades");
        envelope.setPayload("message");
        envelope.setType("String");
        envelope.setFrom("service");
        
        assertEquals("/trades", envelope.getTopic());
        assertEquals("message", envelope.getPayload());
        assertEquals("String", envelope.getType());
        assertEquals("service", envelope.getFrom());
    }

    @Test
    void shouldCreateMultipleEnvelopes() {
        SocketIOEnvelope<String> envelope1 = new SocketIOEnvelope<>("/trades", "msg1");
        SocketIOEnvelope<String> envelope2 = new SocketIOEnvelope<>("/positions", "msg2");
        
        assertNotNull(envelope1);
        assertNotNull(envelope2);
        assertNotSame(envelope1, envelope2);
        assertNotEquals(envelope1.getTopic(), envelope2.getTopic());
    }
}
