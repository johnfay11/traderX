package finos.traderx.tradeservice.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SecurityTest {

    @Test
    void constructor_shouldCreateSecurity_whenValidParameters() {
        String ticker = "AAPL";
        String companyName = "Apple Inc.";

        Security security = new Security(ticker, companyName);

        assertEquals(ticker, security.getTicker());
        assertEquals(companyName, security.getcompanyName());
    }

    @Test
    void constructor_shouldCreateSecurity_whenNullTicker() {
        Security security = new Security(null, "Apple Inc.");

        assertNull(security.getTicker());
        assertEquals("Apple Inc.", security.getcompanyName());
    }

    @Test
    void constructor_shouldCreateSecurity_whenNullCompanyName() {
        Security security = new Security("AAPL", null);

        assertEquals("AAPL", security.getTicker());
        assertNull(security.getcompanyName());
    }

    @Test
    void constructor_shouldCreateSecurity_whenBothNull() {
        Security security = new Security(null, null);

        assertNull(security.getTicker());
        assertNull(security.getcompanyName());
    }

    @Test
    void constructor_shouldCreateSecurity_whenEmptyTicker() {
        Security security = new Security("", "Apple Inc.");

        assertEquals("", security.getTicker());
    }

    @Test
    void constructor_shouldCreateSecurity_whenEmptyCompanyName() {
        Security security = new Security("AAPL", "");

        assertEquals("", security.getcompanyName());
    }

    @Test
    void defaultConstructor_shouldCreateSecurity_withNullFields() {
        Security security = new Security();

        assertNull(security.getTicker());
        assertNull(security.getcompanyName());
    }

    @Test
    void getTicker_shouldReturnTicker_whenSet() {
        Security security = new Security("MSFT", "Microsoft Corporation");

        assertEquals("MSFT", security.getTicker());
    }

    @Test
    void getcompanyName_shouldReturnCompanyName_whenSet() {
        Security security = new Security("GOOGL", "Alphabet Inc.");

        assertEquals("Alphabet Inc.", security.getcompanyName());
    }

    @Test
    void constructor_shouldCreateSecurity_whenWhitespaceTicker() {
        Security security = new Security("   ", "Apple Inc.");

        assertEquals("   ", security.getTicker());
    }

    @Test
    void constructor_shouldCreateSecurity_whenWhitespaceCompanyName() {
        Security security = new Security("AAPL", "   ");

        assertEquals("   ", security.getcompanyName());
    }

    @Test
    void constructor_shouldCreateSecurity_whenLongTicker() {
        String longTicker = "A".repeat(100);
        Security security = new Security(longTicker, "Company");

        assertEquals(longTicker, security.getTicker());
    }

    @Test
    void constructor_shouldCreateSecurity_whenLongCompanyName() {
        String longName = "Company ".repeat(100);
        Security security = new Security("AAPL", longName);

        assertEquals(longName, security.getcompanyName());
    }

    @Test
    void constructor_shouldCreateSecurity_whenSpecialCharactersInTicker() {
        String specialTicker = "BRK.A";
        Security security = new Security(specialTicker, "Berkshire Hathaway");

        assertEquals(specialTicker, security.getTicker());
    }

    @Test
    void constructor_shouldCreateSecurity_whenSpecialCharactersInCompanyName() {
        String specialName = "AT&T Inc.";
        Security security = new Security("T", specialName);

        assertEquals(specialName, security.getcompanyName());
    }

    @Test
    void constructor_shouldCreateSecurity_whenUnicodeCompanyName() {
        String unicodeName = "トヨタ自動車株式会社";
        Security security = new Security("TM", unicodeName);

        assertEquals(unicodeName, security.getcompanyName());
    }

    @Test
    void constructor_shouldCreateSecurity_whenLowercaseTicker() {
        Security security = new Security("aapl", "Apple Inc.");

        assertEquals("aapl", security.getTicker());
    }

    @Test
    void constructor_shouldCreateSecurity_whenMixedCaseTicker() {
        Security security = new Security("AaPl", "Apple Inc.");

        assertEquals("AaPl", security.getTicker());
    }
}
