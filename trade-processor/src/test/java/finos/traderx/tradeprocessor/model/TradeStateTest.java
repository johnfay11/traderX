package finos.traderx.tradeprocessor.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TradeStateTest {

    @Test
    void shouldHaveNewValue() {
        TradeState state = TradeState.New;
        
        assertNotNull(state);
        assertEquals("New", state.name());
    }

    @Test
    void shouldHaveProcessingValue() {
        TradeState state = TradeState.Processing;
        
        assertNotNull(state);
        assertEquals("Processing", state.name());
    }

    @Test
    void shouldHaveSettledValue() {
        TradeState state = TradeState.Settled;
        
        assertNotNull(state);
        assertEquals("Settled", state.name());
    }

    @Test
    void shouldHaveCancelledValue() {
        TradeState state = TradeState.Cancelled;
        
        assertNotNull(state);
        assertEquals("Cancelled", state.name());
    }

    @Test
    void shouldHaveFourValues() {
        TradeState[] values = TradeState.values();
        
        assertEquals(4, values.length);
    }

    @Test
    void shouldContainNew() {
        TradeState[] values = TradeState.values();
        
        boolean containsNew = false;
        for (TradeState state : values) {
            if (state == TradeState.New) {
                containsNew = true;
                break;
            }
        }
        assertTrue(containsNew);
    }

    @Test
    void shouldContainProcessing() {
        TradeState[] values = TradeState.values();
        
        boolean containsProcessing = false;
        for (TradeState state : values) {
            if (state == TradeState.Processing) {
                containsProcessing = true;
                break;
            }
        }
        assertTrue(containsProcessing);
    }

    @Test
    void shouldContainSettled() {
        TradeState[] values = TradeState.values();
        
        boolean containsSettled = false;
        for (TradeState state : values) {
            if (state == TradeState.Settled) {
                containsSettled = true;
                break;
            }
        }
        assertTrue(containsSettled);
    }

    @Test
    void shouldContainCancelled() {
        TradeState[] values = TradeState.values();
        
        boolean containsCancelled = false;
        for (TradeState state : values) {
            if (state == TradeState.Cancelled) {
                containsCancelled = true;
                break;
            }
        }
        assertTrue(containsCancelled);
    }

    @Test
    void shouldConvertFromString() {
        TradeState newState = TradeState.valueOf("New");
        TradeState processing = TradeState.valueOf("Processing");
        TradeState settled = TradeState.valueOf("Settled");
        TradeState cancelled = TradeState.valueOf("Cancelled");
        
        assertEquals(TradeState.New, newState);
        assertEquals(TradeState.Processing, processing);
        assertEquals(TradeState.Settled, settled);
        assertEquals(TradeState.Cancelled, cancelled);
    }

    @Test
    void shouldThrowExceptionForInvalidValue() {
        assertThrows(IllegalArgumentException.class, () -> {
            TradeState.valueOf("Invalid");
        });
    }

    @Test
    void shouldBeComparable() {
        TradeState newState = TradeState.New;
        TradeState settled = TradeState.Settled;
        
        assertNotEquals(newState, settled);
    }

    @Test
    void shouldBeEqual() {
        TradeState new1 = TradeState.New;
        TradeState new2 = TradeState.New;
        
        assertEquals(new1, new2);
        assertSame(new1, new2);
    }

    @Test
    void shouldHaveConsistentOrdinal() {
        assertEquals(0, TradeState.New.ordinal());
        assertEquals(1, TradeState.Processing.ordinal());
        assertEquals(2, TradeState.Settled.ordinal());
        assertEquals(3, TradeState.Cancelled.ordinal());
    }
}
