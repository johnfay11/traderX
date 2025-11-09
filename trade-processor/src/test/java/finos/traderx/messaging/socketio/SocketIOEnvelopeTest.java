package finos.traderx.messaging.socketio;

import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class SocketIOEnvelopeTest {

    @Test
    void shouldCreateEnvelopeWithDefaultConstructor() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        
        assertNotNull(envelope);
    }

    @Test
    void shouldCreateEnvelopeWithTopicAndPayload() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>("/test/topic", "payload");
        
        assertNotNull(envelope);
        assertEquals("/test/topic", envelope.getTopic());
        assertEquals("payload", envelope.getPayload());
        assertEquals("String", envelope.getType());
    }

    @Test
    void shouldSetAndGetTopic() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setTopic("/test/topic");
        
        assertEquals("/test/topic", envelope.getTopic());
    }

    @Test
    void shouldSetAndGetPayload() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setPayload("test payload");
        
        assertEquals("test payload", envelope.getPayload());
    }

    @Test
    void shouldSetAndGetType() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setType("TestType");
        
        assertEquals("TestType", envelope.getType());
    }

    @Test
    void shouldSetAndGetFrom() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setFrom("sender-123");
        
        assertEquals("sender-123", envelope.getFrom());
    }

    @Test
    void shouldGetDate() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        
        assertNotNull(envelope.getDate());
        assertTrue(envelope.getDate() instanceof Date);
    }

    @Test
    void shouldSetTopicToNull() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setTopic(null);
        
        assertNull(envelope.getTopic());
    }

    @Test
    void shouldSetTopicToEmpty() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setTopic("");
        
        assertEquals("", envelope.getTopic());
    }

    @Test
    void shouldSetPayloadToNull() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setPayload(null);
        
        assertNull(envelope.getPayload());
    }

    @Test
    void shouldSetTypeToNull() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setType(null);
        
        assertNull(envelope.getType());
    }

    @Test
    void shouldSetFromToNull() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setFrom(null);
        
        assertNull(envelope.getFrom());
    }

    @Test
    void shouldCreateEnvelopeWithIntegerPayload() {
        SocketIOEnvelope<Integer> envelope = new SocketIOEnvelope<>("/test/topic", 123);
        
        assertNotNull(envelope);
        assertEquals(123, envelope.getPayload());
        assertEquals("Integer", envelope.getType());
    }

    @Test
    void shouldCreateEnvelopeWithCustomObjectPayload() {
        TestObject obj = new TestObject("test");
        SocketIOEnvelope<TestObject> envelope = new SocketIOEnvelope<>("/test/topic", obj);
        
        assertNotNull(envelope);
        assertEquals(obj, envelope.getPayload());
        assertEquals("TestObject", envelope.getType());
    }

    @Test
    void shouldCreateEnvelopeWithNullTopic() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>(null, "payload");
        
        assertNotNull(envelope);
        assertNull(envelope.getTopic());
        assertEquals("payload", envelope.getPayload());
    }

    @Test
    void shouldCreateEnvelopeWithNullPayload() {
        assertThrows(NullPointerException.class, () -> {
            new SocketIOEnvelope<>("/test/topic", null);
        });
    }

    @Test
    void shouldUpdateAllFields() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setTopic("/topic1");
        envelope.setPayload("payload1");
        envelope.setType("Type1");
        envelope.setFrom("sender1");

        envelope.setTopic("/topic2");
        envelope.setPayload("payload2");
        envelope.setType("Type2");
        envelope.setFrom("sender2");

        assertEquals("/topic2", envelope.getTopic());
        assertEquals("payload2", envelope.getPayload());
        assertEquals("Type2", envelope.getType());
        assertEquals("sender2", envelope.getFrom());
    }

    @Test
    void shouldHaveDefaultDateValue() {
        Date before = new Date();
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        Date after = new Date();
        
        assertNotNull(envelope.getDate());
        assertTrue(envelope.getDate().getTime() >= before.getTime());
        assertTrue(envelope.getDate().getTime() <= after.getTime());
    }

    @Test
    void shouldSetTopicWithSpecialCharacters() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setTopic("/test/@#$%/topic");
        
        assertEquals("/test/@#$%/topic", envelope.getTopic());
    }

    @Test
    void shouldSetFromWithSpecialCharacters() {
        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>();
        envelope.setFrom("sender-@#$%");
        
        assertEquals("sender-@#$%", envelope.getFrom());
    }

    private static class TestObject {
        private String value;
        
        public TestObject(String value) {
            this.value = value;
        }
        
        public String getValue() {
            return value;
        }
    }
}
