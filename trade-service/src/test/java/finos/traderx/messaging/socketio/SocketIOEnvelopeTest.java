package finos.traderx.messaging.socketio;

import org.junit.jupiter.api.Test;
import finos.traderx.tradeservice.model.TradeOrder;
import finos.traderx.tradeservice.model.TradeSide;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class SocketIOEnvelopeTest {

    @Test
    void constructor_shouldCreateEnvelope_whenValidTopicAndPayload() {
        String topic = "/trades";
        TradeOrder payload = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 100);

        SocketIOEnvelope<TradeOrder> envelope = new SocketIOEnvelope<>(topic, payload);

        assertEquals(topic, envelope.getTopic());
        assertEquals(payload, envelope.getPayload());
        assertEquals("TradeOrder", envelope.getType());
        assertNotNull(envelope.getDate());
        assertNull(envelope.getFrom());
    }

    @Test
    void constructor_shouldCreateEnvelope_whenNullTopic() {
        TradeOrder payload = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 100);

        SocketIOEnvelope<TradeOrder> envelope = new SocketIOEnvelope<>(null, payload);

        assertNull(envelope.getTopic());
        assertEquals(payload, envelope.getPayload());
    }

    @Test
    void constructor_shouldCreateEnvelope_whenNullPayload() {
        String topic = "/trades";

        assertThrows(NullPointerException.class, () -> {
            new SocketIOEnvelope<>(topic, null);
        });
    }

    @Test
    void constructor_shouldCreateEnvelope_whenEmptyTopic() {
        TradeOrder payload = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 100);

        SocketIOEnvelope<TradeOrder> envelope = new SocketIOEnvelope<>("", payload);

        assertEquals("", envelope.getTopic());
    }

    @Test
    void defaultConstructor_shouldCreateEnvelope_withNullFields() {
        SocketIOEnvelope<TradeOrder> envelope = new SocketIOEnvelope<>();

        assertNull(envelope.getTopic());
        assertNull(envelope.getPayload());
        assertNull(envelope.getType());
        assertNotNull(envelope.getDate());
        assertNull(envelope.getFrom());
    }

    @Test
    void setTopic_shouldSetTopic_whenValidValue() {
        SocketIOEnvelope<TradeOrder> envelope = new SocketIOEnvelope<>();
        envelope.setTopic("/trades");

        assertEquals("/trades", envelope.getTopic());
    }

    @Test
    void setTopic_shouldSetTopic_whenNull() {
        SocketIOEnvelope<TradeOrder> envelope = new SocketIOEnvelope<>();
        envelope.setTopic(null);

        assertNull(envelope.getTopic());
    }

    @Test
    void setPayload_shouldSetPayload_whenValidValue() {
        SocketIOEnvelope<TradeOrder> envelope = new SocketIOEnvelope<>();
        TradeOrder payload = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 100);
        envelope.setPayload(payload);

        assertEquals(payload, envelope.getPayload());
    }

    @Test
    void setPayload_shouldSetPayload_whenNull() {
        SocketIOEnvelope<TradeOrder> envelope = new SocketIOEnvelope<>();
        envelope.setPayload(null);

        assertNull(envelope.getPayload());
    }

    @Test
    void setType_shouldSetType_whenValidValue() {
        SocketIOEnvelope<TradeOrder> envelope = new SocketIOEnvelope<>();
        envelope.setType("CustomType");

        assertEquals("CustomType", envelope.getType());
    }

    @Test
    void setType_shouldSetType_whenNull() {
        SocketIOEnvelope<TradeOrder> envelope = new SocketIOEnvelope<>();
        envelope.setType(null);

        assertNull(envelope.getType());
    }

    @Test
    void setFrom_shouldSetFrom_whenValidValue() {
        SocketIOEnvelope<TradeOrder> envelope = new SocketIOEnvelope<>();
        envelope.setFrom("sender-123");

        assertEquals("sender-123", envelope.getFrom());
    }

    @Test
    void setFrom_shouldSetFrom_whenNull() {
        SocketIOEnvelope<TradeOrder> envelope = new SocketIOEnvelope<>();
        envelope.setFrom(null);

        assertNull(envelope.getFrom());
    }

    @Test
    void getDate_shouldReturnDate_whenCreated() {
        SocketIOEnvelope<TradeOrder> envelope = new SocketIOEnvelope<>();

        assertNotNull(envelope.getDate());
        assertTrue(envelope.getDate() instanceof Date);
    }

    @Test
    void getType_shouldReturnSimpleClassName_whenPayloadSet() {
        TradeOrder payload = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 100);

        SocketIOEnvelope<TradeOrder> envelope = new SocketIOEnvelope<>("/trades", payload);

        assertEquals("TradeOrder", envelope.getType());
    }

    @Test
    void constructor_shouldCreateEnvelope_whenStringPayload() {
        String payload = "test message";

        SocketIOEnvelope<String> envelope = new SocketIOEnvelope<>("/messages", payload);

        assertEquals("/messages", envelope.getTopic());
        assertEquals(payload, envelope.getPayload());
        assertEquals("String", envelope.getType());
    }

    @Test
    void constructor_shouldCreateEnvelope_whenIntegerPayload() {
        Integer payload = 42;

        SocketIOEnvelope<Integer> envelope = new SocketIOEnvelope<>("/numbers", payload);

        assertEquals("/numbers", envelope.getTopic());
        assertEquals(payload, envelope.getPayload());
        assertEquals("Integer", envelope.getType());
    }

    @Test
    void setTopic_shouldSetTopic_whenSpecialCharacters() {
        SocketIOEnvelope<TradeOrder> envelope = new SocketIOEnvelope<>();
        envelope.setTopic("/trades/!@#$%");

        assertEquals("/trades/!@#$%", envelope.getTopic());
    }

    @Test
    void setTopic_shouldSetTopic_whenLongString() {
        SocketIOEnvelope<TradeOrder> envelope = new SocketIOEnvelope<>();
        String longTopic = "/trades/" + "a".repeat(1000);
        envelope.setTopic(longTopic);

        assertEquals(longTopic, envelope.getTopic());
    }

    @Test
    void setFrom_shouldSetFrom_whenEmptyString() {
        SocketIOEnvelope<TradeOrder> envelope = new SocketIOEnvelope<>();
        envelope.setFrom("");

        assertEquals("", envelope.getFrom());
    }

    @Test
    void setType_shouldSetType_whenEmptyString() {
        SocketIOEnvelope<TradeOrder> envelope = new SocketIOEnvelope<>();
        envelope.setType("");

        assertEquals("", envelope.getType());
    }

    @Test
    void getDate_shouldReturnCurrentDate_whenEnvelopeCreated() {
        Date before = new Date();
        SocketIOEnvelope<TradeOrder> envelope = new SocketIOEnvelope<>();
        Date after = new Date();

        assertNotNull(envelope.getDate());
        assertTrue(envelope.getDate().getTime() >= before.getTime());
        assertTrue(envelope.getDate().getTime() <= after.getTime());
    }

    @Test
    void constructor_shouldSetTypeFromPayloadClass_whenCustomObject() {
        TradeOrder payload = new TradeOrder("trade-123", 1, "AAPL", TradeSide.Buy, 100);

        SocketIOEnvelope<TradeOrder> envelope = new SocketIOEnvelope<>("/trades", payload);

        assertEquals(payload.getClass().getSimpleName(), envelope.getType());
    }
}
