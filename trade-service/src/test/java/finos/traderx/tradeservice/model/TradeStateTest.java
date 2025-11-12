package finos.traderx.tradeservice.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TradeStateTest {

    @Test
    void valueOf_shouldReturnNew_whenNewString() {
        TradeState state = TradeState.valueOf("New");

        assertEquals(TradeState.New, state);
    }

    @Test
    void valueOf_shouldReturnProcessing_whenProcessingString() {
        TradeState state = TradeState.valueOf("Processing");

        assertEquals(TradeState.Processing, state);
    }

    @Test
    void valueOf_shouldReturnSettled_whenSettledString() {
        TradeState state = TradeState.valueOf("Settled");

        assertEquals(TradeState.Settled, state);
    }

    @Test
    void valueOf_shouldReturnCancelled_whenCancelledString() {
        TradeState state = TradeState.valueOf("Cancelled");

        assertEquals(TradeState.Cancelled, state);
    }

    @Test
    void valueOf_shouldThrowException_whenInvalidString() {
        assertThrows(IllegalArgumentException.class, () -> {
            TradeState.valueOf("Invalid");
        });
    }

    @Test
    void valueOf_shouldThrowException_whenNull() {
        assertThrows(NullPointerException.class, () -> {
            TradeState.valueOf(null);
        });
    }

    @Test
    void valueOf_shouldThrowException_whenLowercase() {
        assertThrows(IllegalArgumentException.class, () -> {
            TradeState.valueOf("new");
        });
    }

    @Test
    void valueOf_shouldThrowException_whenUppercase() {
        assertThrows(IllegalArgumentException.class, () -> {
            TradeState.valueOf("NEW");
        });
    }

    @Test
    void values_shouldReturnAllValues() {
        TradeState[] values = TradeState.values();

        assertEquals(4, values.length);
        assertEquals(TradeState.New, values[0]);
        assertEquals(TradeState.Processing, values[1]);
        assertEquals(TradeState.Settled, values[2]);
        assertEquals(TradeState.Cancelled, values[3]);
    }

    @Test
    void name_shouldReturnNew_whenNewEnum() {
        assertEquals("New", TradeState.New.name());
    }

    @Test
    void name_shouldReturnProcessing_whenProcessingEnum() {
        assertEquals("Processing", TradeState.Processing.name());
    }

    @Test
    void name_shouldReturnSettled_whenSettledEnum() {
        assertEquals("Settled", TradeState.Settled.name());
    }

    @Test
    void name_shouldReturnCancelled_whenCancelledEnum() {
        assertEquals("Cancelled", TradeState.Cancelled.name());
    }

    @Test
    void toString_shouldReturnNew_whenNewEnum() {
        assertEquals("New", TradeState.New.toString());
    }

    @Test
    void toString_shouldReturnProcessing_whenProcessingEnum() {
        assertEquals("Processing", TradeState.Processing.toString());
    }

    @Test
    void toString_shouldReturnSettled_whenSettledEnum() {
        assertEquals("Settled", TradeState.Settled.toString());
    }

    @Test
    void toString_shouldReturnCancelled_whenCancelledEnum() {
        assertEquals("Cancelled", TradeState.Cancelled.toString());
    }

    @Test
    void ordinal_shouldReturnZero_whenNewEnum() {
        assertEquals(0, TradeState.New.ordinal());
    }

    @Test
    void ordinal_shouldReturnOne_whenProcessingEnum() {
        assertEquals(1, TradeState.Processing.ordinal());
    }

    @Test
    void ordinal_shouldReturnTwo_whenSettledEnum() {
        assertEquals(2, TradeState.Settled.ordinal());
    }

    @Test
    void ordinal_shouldReturnThree_whenCancelledEnum() {
        assertEquals(3, TradeState.Cancelled.ordinal());
    }

    @Test
    void compareTo_shouldReturnNegative_whenNewComparedToProcessing() {
        assertTrue(TradeState.New.compareTo(TradeState.Processing) < 0);
    }

    @Test
    void compareTo_shouldReturnPositive_whenSettledComparedToNew() {
        assertTrue(TradeState.Settled.compareTo(TradeState.New) > 0);
    }

    @Test
    void compareTo_shouldReturnZero_whenNewComparedToNew() {
        assertEquals(0, TradeState.New.compareTo(TradeState.New));
    }

    @Test
    void equals_shouldReturnTrue_whenSameEnum() {
        assertEquals(TradeState.New, TradeState.New);
        assertEquals(TradeState.Processing, TradeState.Processing);
        assertEquals(TradeState.Settled, TradeState.Settled);
        assertEquals(TradeState.Cancelled, TradeState.Cancelled);
    }

    @Test
    void equals_shouldReturnFalse_whenDifferentEnum() {
        assertNotEquals(TradeState.New, TradeState.Processing);
        assertNotEquals(TradeState.Settled, TradeState.Cancelled);
    }
}
