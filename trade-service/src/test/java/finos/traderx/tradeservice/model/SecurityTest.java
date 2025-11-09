package finos.traderx.tradeservice.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SecurityTest {

    @Test
    void shouldCreateSecurityWithDefaultConstructor() {
        Security security = new Security();
        
        assertNotNull(security);
    }

    @Test
    void shouldCreateSecurityWithParameterizedConstructor() {
        Security security = new Security("AAPL", "Apple Inc");
        
        assertNotNull(security);
        assertEquals("AAPL", security.getTicker());
        assertEquals("Apple Inc", security.getcompanyName());
    }

    @Test
    void shouldGetTicker() {
        Security security = new Security("AAPL", "Apple Inc");
        
        assertEquals("AAPL", security.getTicker());
    }

    @Test
    void shouldGetCompanyName() {
        Security security = new Security("AAPL", "Apple Inc");
        
        assertEquals("Apple Inc", security.getcompanyName());
    }

    @Test
    void shouldCreateWithNullTicker() {
        Security security = new Security(null, "Apple Inc");
        
        assertNull(security.getTicker());
    }

    @Test
    void shouldCreateWithEmptyTicker() {
        Security security = new Security("", "Apple Inc");
        
        assertEquals("", security.getTicker());
    }

    @Test
    void shouldCreateWithNullCompanyName() {
        Security security = new Security("AAPL", null);
        
        assertNull(security.getcompanyName());
    }

    @Test
    void shouldCreateWithEmptyCompanyName() {
        Security security = new Security("AAPL", "");
        
        assertEquals("", security.getcompanyName());
    }

    @Test
    void shouldCreateWithLongTicker() {
        String longTicker = "A".repeat(100);
        Security security = new Security(longTicker, "Company");
        
        assertEquals(longTicker, security.getTicker());
    }

    @Test
    void shouldCreateWithLongCompanyName() {
        String longName = "A".repeat(1000);
        Security security = new Security("AAPL", longName);
        
        assertEquals(longName, security.getcompanyName());
    }

    @Test
    void shouldCreateWithSpecialCharacters() {
        Security security = new Security("AAPL@#$", "Apple @#$% Inc");
        
        assertEquals("AAPL@#$", security.getTicker());
        assertEquals("Apple @#$% Inc", security.getcompanyName());
    }

    @Test
    void shouldCreateWithUnicode() {
        Security security = new Security("股票", "公司名称");
        
        assertEquals("股票", security.getTicker());
        assertEquals("公司名称", security.getcompanyName());
    }

    @Test
    void shouldCreateMultipleInstances() {
        Security security1 = new Security("AAPL", "Apple Inc");
        Security security2 = new Security("GOOGL", "Google Inc");
        
        assertNotNull(security1);
        assertNotNull(security2);
        assertNotSame(security1, security2);
    }

    @Test
    void shouldCreateWithBothNull() {
        Security security = new Security(null, null);
        
        assertNotNull(security);
        assertNull(security.getTicker());
        assertNull(security.getcompanyName());
    }

    @Test
    void shouldCreateWithBothEmpty() {
        Security security = new Security("", "");
        
        assertNotNull(security);
        assertEquals("", security.getTicker());
        assertEquals("", security.getcompanyName());
    }
}
