package finos.traderx.positionservice.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PositionIDTest {

    @Test
    void shouldCreatePositionIDWithDefaultConstructor() {
        PositionID positionID = new PositionID();
        
        assertNotNull(positionID);
    }

    @Test
    void shouldCreatePositionIDWithParameterizedConstructor() {
        PositionID positionID = new PositionID(1, "AAPL");
        
        assertNotNull(positionID);
    }

    @Test
    void shouldCreatePositionIDWithNullValues() {
        PositionID positionID = new PositionID(null, null);
        
        assertNotNull(positionID);
    }

    @Test
    void shouldCreatePositionIDWithZeroAccountId() {
        PositionID positionID = new PositionID(0, "AAPL");
        
        assertNotNull(positionID);
    }

    @Test
    void shouldCreatePositionIDWithNegativeAccountId() {
        PositionID positionID = new PositionID(-1, "AAPL");
        
        assertNotNull(positionID);
    }

    @Test
    void shouldCreatePositionIDWithMaxAccountId() {
        PositionID positionID = new PositionID(Integer.MAX_VALUE, "AAPL");
        
        assertNotNull(positionID);
    }

    @Test
    void shouldCreatePositionIDWithEmptySecurity() {
        PositionID positionID = new PositionID(1, "");
        
        assertNotNull(positionID);
    }

    @Test
    void shouldCreatePositionIDWithLongSecurity() {
        String longSecurity = "A".repeat(100);
        PositionID positionID = new PositionID(1, longSecurity);
        
        assertNotNull(positionID);
    }

    @Test
    void shouldBeSerializable() {
        PositionID positionID = new PositionID();

        assertTrue(positionID instanceof java.io.Serializable);
    }

    @Test
    void shouldCreateMultipleInstances() {
        PositionID id1 = new PositionID(1, "AAPL");
        PositionID id2 = new PositionID(2, "GOOGL");
        
        assertNotNull(id1);
        assertNotNull(id2);
        assertNotSame(id1, id2);
    }

    @Test
    void shouldCreateWithNullAccountId() {
        PositionID positionID = new PositionID(null, "AAPL");
        
        assertNotNull(positionID);
    }

    @Test
    void shouldCreateWithNullSecurity() {
        PositionID positionID = new PositionID(1, null);
        
        assertNotNull(positionID);
    }
}
