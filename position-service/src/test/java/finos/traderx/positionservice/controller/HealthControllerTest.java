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

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HealthControllerTest {

    @Mock
    private PositionService positionService;

    @InjectMocks
    private HealthController healthController;

    private Position testPosition;

    @BeforeEach
    void setUp() {
        testPosition = new Position();
        testPosition.setAccountId(1);
        testPosition.setSecurity("AAPL");
    }

    @Test
    void shouldReturnTrue_WhenIsReady_AndPositionsExist() {
        when(positionService.getAllPositions()).thenReturn(Collections.singletonList(testPosition));

        ResponseEntity response = healthController.isReady();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(true, response.getBody());
        verify(positionService, times(1)).getAllPositions();
    }

    @Test
    void shouldReturnFalse_WhenIsReady_AndNoPositionsExist() {
        when(positionService.getAllPositions()).thenReturn(Collections.emptyList());

        ResponseEntity response = healthController.isReady();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(false, response.getBody());
    }

    @Test
    void shouldReturnTrue_WhenIsReady_AndMultiplePositionsExist() {
        Position position1 = new Position();
        Position position2 = new Position();
        when(positionService.getAllPositions()).thenReturn(Arrays.asList(position1, position2));

        ResponseEntity response = healthController.isReady();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(true, response.getBody());
    }

    @Test
    void shouldReturnTrue_WhenIsAlive() {
        ResponseEntity<Boolean> response = healthController.isAlive();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(true, response.getBody());
    }

    @Test
    void shouldAlwaysReturnTrue_WhenIsAlive() {
        ResponseEntity<Boolean> response1 = healthController.isAlive();
        ResponseEntity<Boolean> response2 = healthController.isAlive();
        ResponseEntity<Boolean> response3 = healthController.isAlive();

        assertEquals(true, response1.getBody());
        assertEquals(true, response2.getBody());
        assertEquals(true, response3.getBody());
    }

    @Test
    void shouldReturnOkStatus_WhenIsAlive() {
        ResponseEntity<Boolean> response = healthController.isAlive();

        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void shouldHandleGeneralException() {
        Exception exception = new Exception("Internal error");

        ResponseEntity<String> response = healthController.generalError(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals("Internal error", response.getBody());
    }

    @Test
    void shouldHandleGeneralException_WithNullMessage() {
        Exception exception = new Exception((String) null);

        ResponseEntity<String> response = healthController.generalError(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void shouldHandleRuntimeException() {
        RuntimeException exception = new RuntimeException("Runtime error");

        ResponseEntity<String> response = healthController.generalError(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals("Runtime error", response.getBody());
    }
}
