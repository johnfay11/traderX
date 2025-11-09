package finos.traderx.positionservice.service;

import finos.traderx.positionservice.model.Position;
import finos.traderx.positionservice.repository.PositionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PositionServiceTest {

    @Mock
    private PositionRepository positionRepository;

    @InjectMocks
    private PositionService positionService;

    private Position testPosition;

    @BeforeEach
    void setUp() {
        testPosition = new Position();
        testPosition.setAccountId(1);
        testPosition.setSecurity("AAPL");
        testPosition.setQuantity(100);
    }

    @Test
    void shouldGetAllPositions_WhenPositionsExist() {
        Position position1 = new Position();
        position1.setAccountId(1);
        position1.setSecurity("AAPL");

        Position position2 = new Position();
        position2.setAccountId(2);
        position2.setSecurity("GOOGL");

        when(positionRepository.findAll()).thenReturn(Arrays.asList(position1, position2));

        List<Position> result = positionService.getAllPositions();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("AAPL", result.get(0).getSecurity());
        assertEquals("GOOGL", result.get(1).getSecurity());
        verify(positionRepository, times(1)).findAll();
    }

    @Test
    void shouldGetAllPositions_WhenNoPositionsExist() {
        when(positionRepository.findAll()).thenReturn(Collections.emptyList());

        List<Position> result = positionService.getAllPositions();

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(positionRepository, times(1)).findAll();
    }

    @Test
    void shouldGetAllPositions_WithSinglePosition() {
        when(positionRepository.findAll()).thenReturn(Collections.singletonList(testPosition));

        List<Position> result = positionService.getAllPositions();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("AAPL", result.get(0).getSecurity());
    }

    @Test
    void shouldGetPositionsByAccountID_WhenPositionsExist() {
        when(positionRepository.findByAccountId(1)).thenReturn(Collections.singletonList(testPosition));

        List<Position> result = positionService.getPositionsByAccountID(1);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(1, result.get(0).getAccountId());
        verify(positionRepository, times(1)).findByAccountId(1);
    }

    @Test
    void shouldGetPositionsByAccountID_WhenNoPositionsExist() {
        when(positionRepository.findByAccountId(999)).thenReturn(Collections.emptyList());

        List<Position> result = positionService.getPositionsByAccountID(999);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void shouldGetPositionsByAccountID_WithZeroId() {
        when(positionRepository.findByAccountId(0)).thenReturn(Collections.emptyList());

        List<Position> result = positionService.getPositionsByAccountID(0);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void shouldGetPositionsByAccountID_WithNegativeId() {
        when(positionRepository.findByAccountId(-1)).thenReturn(Collections.emptyList());

        List<Position> result = positionService.getPositionsByAccountID(-1);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void shouldGetPositionsByAccountID_WithMultiplePositions() {
        Position position1 = new Position();
        position1.setAccountId(1);
        position1.setSecurity("AAPL");

        Position position2 = new Position();
        position2.setAccountId(1);
        position2.setSecurity("GOOGL");

        when(positionRepository.findByAccountId(1)).thenReturn(Arrays.asList(position1, position2));

        List<Position> result = positionService.getPositionsByAccountID(1);

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("AAPL", result.get(0).getSecurity());
        assertEquals("GOOGL", result.get(1).getSecurity());
    }
}
