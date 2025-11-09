package finos.traderx.positionservice.controller;

import finos.traderx.positionservice.model.Position;
import finos.traderx.positionservice.service.PositionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PositionControllerTest {

    @Mock
    private PositionService positionService;

    @InjectMocks
    private PositionController positionController;

    private Position testPosition;

    @BeforeEach
    void setUp() {
        testPosition = new Position();
        testPosition.setAccountId(1);
        testPosition.setSecurity("AAPL");
        testPosition.setQuantity(100);
    }

    @Test
    void shouldGetPositionsByAccountId_WhenPositionsExist() {
        when(positionService.getPositionsByAccountID(1)).thenReturn(Collections.singletonList(testPosition));

        ResponseEntity<List<Position>> response = positionController.getByAccountId(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
        assertEquals("AAPL", response.getBody().get(0).getSecurity());
        verify(positionService, times(1)).getPositionsByAccountID(1);
    }

    @Test
    void shouldGetPositionsByAccountId_WhenNoPositionsExist() {
        when(positionService.getPositionsByAccountID(999)).thenReturn(Collections.emptyList());

        ResponseEntity<List<Position>> response = positionController.getByAccountId(999);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());
    }

    @Test
    void shouldGetPositionsByAccountId_WithZeroId() {
        when(positionService.getPositionsByAccountID(0)).thenReturn(Collections.emptyList());

        ResponseEntity<List<Position>> response = positionController.getByAccountId(0);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    @Test
    void shouldGetPositionsByAccountId_WithNegativeId() {
        when(positionService.getPositionsByAccountID(-1)).thenReturn(Collections.emptyList());

        ResponseEntity<List<Position>> response = positionController.getByAccountId(-1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void shouldGetPositionsByAccountId_WithMultiplePositions() {
        Position position1 = new Position();
        position1.setAccountId(1);
        position1.setSecurity("AAPL");

        Position position2 = new Position();
        position2.setAccountId(1);
        position2.setSecurity("GOOGL");

        when(positionService.getPositionsByAccountID(1)).thenReturn(Arrays.asList(position1, position2));

        ResponseEntity<List<Position>> response = positionController.getByAccountId(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().size());
    }

    @Test
    void shouldGetAllPositions_WhenPositionsExist() {
        Position position1 = new Position();
        position1.setAccountId(1);
        Position position2 = new Position();
        position2.setAccountId(2);

        when(positionService.getAllPositions()).thenReturn(Arrays.asList(position1, position2));

        ResponseEntity<List<Position>> response = positionController.getAllPositions();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
        verify(positionService, times(1)).getAllPositions();
    }

    @Test
    void shouldGetAllPositions_WhenNoPositionsExist() {
        when(positionService.getAllPositions()).thenReturn(Collections.emptyList());

        ResponseEntity<List<Position>> response = positionController.getAllPositions();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());
    }

    @Test
    void shouldHandleGeneralException() {
        Exception exception = new Exception("Internal error");

        ResponseEntity<String> response = positionController.generalError(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals("Internal error", response.getBody());
    }

    @Test
    void shouldHandleGeneralException_WithNullMessage() {
        Exception exception = new Exception((String) null);

        ResponseEntity<String> response = positionController.generalError(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void shouldHandleRuntimeException() {
        RuntimeException exception = new RuntimeException("Runtime error");

        ResponseEntity<String> response = positionController.generalError(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals("Runtime error", response.getBody());
    }
}
