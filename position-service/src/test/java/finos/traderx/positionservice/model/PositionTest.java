package finos.traderx.positionservice.model;

import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test
    void shouldCreatePosition() {
        Position position = new Position();
        
        assertNotNull(position);
    }

    @Test
    void shouldSetAndGetAccountId() {
        Position position = new Position();
        position.setAccountId(1);

        assertEquals(1, position.getAccountId());
    }

    @Test
    void shouldSetAndGetSecurity() {
        Position position = new Position();
        position.setSecurity("AAPL");

        assertEquals("AAPL", position.getSecurity());
    }

    @Test
    void shouldSetAndGetQuantity() {
        Position position = new Position();
        position.setQuantity(100);

        assertEquals(100, position.getQuantity());
    }

    @Test
    void shouldSetAndGetUpdated() {
        Position position = new Position();
        Date date = new Date();
        position.setUpdated(date);

        assertEquals(date, position.getUpdated());
    }

    @Test
    void shouldSetAccountIdToNull() {
        Position position = new Position();
        position.setAccountId(null);

        assertNull(position.getAccountId());
    }

    @Test
    void shouldSetAccountIdToZero() {
        Position position = new Position();
        position.setAccountId(0);

        assertEquals(0, position.getAccountId());
    }

    @Test
    void shouldSetAccountIdToNegative() {
        Position position = new Position();
        position.setAccountId(-1);

        assertEquals(-1, position.getAccountId());
    }

    @Test
    void shouldSetSecurityToNull() {
        Position position = new Position();
        position.setSecurity(null);

        assertNull(position.getSecurity());
    }

    @Test
    void shouldSetSecurityToEmpty() {
        Position position = new Position();
        position.setSecurity("");

        assertEquals("", position.getSecurity());
    }

    @Test
    void shouldSetSecurityToLongString() {
        String longSecurity = "A".repeat(50);
        Position position = new Position();
        position.setSecurity(longSecurity);

        assertEquals(longSecurity, position.getSecurity());
    }

    @Test
    void shouldSetQuantityToNull() {
        Position position = new Position();
        position.setQuantity(null);

        assertNull(position.getQuantity());
    }

    @Test
    void shouldSetQuantityToZero() {
        Position position = new Position();
        position.setQuantity(0);

        assertEquals(0, position.getQuantity());
    }

    @Test
    void shouldSetQuantityToNegative() {
        Position position = new Position();
        position.setQuantity(-100);

        assertEquals(-100, position.getQuantity());
    }

    @Test
    void shouldSetQuantityToMaxValue() {
        Position position = new Position();
        position.setQuantity(Integer.MAX_VALUE);

        assertEquals(Integer.MAX_VALUE, position.getQuantity());
    }

    @Test
    void shouldSetUpdatedToNull() {
        Position position = new Position();
        position.setUpdated(null);

        assertNull(position.getUpdated());
    }

    @Test
    void shouldUpdateAllFields() {
        Position position = new Position();
        position.setAccountId(1);
        position.setSecurity("AAPL");
        position.setQuantity(100);
        Date date = new Date();
        position.setUpdated(date);

        position.setAccountId(2);
        position.setSecurity("GOOGL");
        position.setQuantity(200);
        Date newDate = new Date();
        position.setUpdated(newDate);

        assertEquals(2, position.getAccountId());
        assertEquals("GOOGL", position.getSecurity());
        assertEquals(200, position.getQuantity());
        assertEquals(newDate, position.getUpdated());
    }

    @Test
    void shouldBeSerializable() {
        Position position = new Position();

        assertTrue(position instanceof java.io.Serializable);
    }

    @Test
    void shouldHaveDefaultValues() {
        Position position = new Position();

        assertNull(position.getAccountId());
        assertNull(position.getSecurity());
        assertNull(position.getQuantity());
        assertNull(position.getUpdated());
    }
}
