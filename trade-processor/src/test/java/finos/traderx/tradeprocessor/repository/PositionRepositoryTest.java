package finos.traderx.tradeprocessor.repository;

import finos.traderx.tradeprocessor.model.Position;
import finos.traderx.tradeprocessor.model.PositionID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class PositionRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private PositionRepository positionRepository;

    @Test
    void shouldSavePosition() {
        Position position = new Position();
        position.setAccountId(1);
        position.setSecurity("AAPL");
        position.setQuantity(100);
        position.setUpdated(new Date());

        Position saved = positionRepository.save(position);

        assertNotNull(saved);
        assertEquals(1, saved.getAccountId());
        assertEquals("AAPL", saved.getSecurity());
        assertEquals(100, saved.getQuantity());
    }

    @Test
    void shouldFindPositionById() {
        Position position = new Position();
        position.setAccountId(1);
        position.setSecurity("AAPL");
        position.setQuantity(100);
        entityManager.persistAndFlush(position);

        PositionID id = new PositionID(1, "AAPL");
        Optional<Position> found = positionRepository.findById(id);

        assertTrue(found.isPresent());
        assertEquals("AAPL", found.get().getSecurity());
    }

    @Test
    void shouldFindByAccountId() {
        Position position1 = new Position();
        position1.setAccountId(1);
        position1.setSecurity("AAPL");
        position1.setQuantity(100);
        entityManager.persistAndFlush(position1);

        Position position2 = new Position();
        position2.setAccountId(1);
        position2.setSecurity("GOOGL");
        position2.setQuantity(50);
        entityManager.persistAndFlush(position2);

        List<Position> positions = positionRepository.findByAccountId(1);

        assertNotNull(positions);
        assertEquals(2, positions.size());
    }

    @Test
    void shouldFindByAccountIdAndSecurity() {
        Position position = new Position();
        position.setAccountId(1);
        position.setSecurity("AAPL");
        position.setQuantity(100);
        entityManager.persistAndFlush(position);

        Position found = positionRepository.findByAccountIdAndSecurity(1, "AAPL");

        assertNotNull(found);
        assertEquals("AAPL", found.getSecurity());
        assertEquals(100, found.getQuantity());
    }

    @Test
    void shouldReturnNullWhenPositionNotFound() {
        Position found = positionRepository.findByAccountIdAndSecurity(999, "NONEXISTENT");

        assertNull(found);
    }

    @Test
    void shouldReturnEmptyListWhenNoPositionsForAccount() {
        List<Position> positions = positionRepository.findByAccountId(999);

        assertNotNull(positions);
        assertTrue(positions.isEmpty());
    }

    @Test
    void shouldUpdatePosition() {
        Position position = new Position();
        position.setAccountId(1);
        position.setSecurity("AAPL");
        position.setQuantity(100);
        entityManager.persistAndFlush(position);

        position.setQuantity(200);
        Position updated = positionRepository.save(position);

        assertEquals(200, updated.getQuantity());
    }

    @Test
    void shouldDeletePosition() {
        Position position = new Position();
        position.setAccountId(1);
        position.setSecurity("AAPL");
        position.setQuantity(100);
        entityManager.persistAndFlush(position);

        PositionID id = new PositionID(1, "AAPL");
        positionRepository.deleteById(id);

        Optional<Position> found = positionRepository.findById(id);
        assertFalse(found.isPresent());
    }

    @Test
    void shouldFindAllPositions() {
        Position position1 = new Position();
        position1.setAccountId(1);
        position1.setSecurity("AAPL");
        entityManager.persistAndFlush(position1);

        Position position2 = new Position();
        position2.setAccountId(2);
        position2.setSecurity("GOOGL");
        entityManager.persistAndFlush(position2);

        List<Position> positions = positionRepository.findAll();

        assertNotNull(positions);
        assertTrue(positions.size() >= 2);
    }

    @Test
    void shouldSavePositionWithNullQuantity() {
        Position position = new Position();
        position.setAccountId(1);
        position.setSecurity("AAPL");
        position.setQuantity(null);

        Position saved = positionRepository.save(position);

        assertNotNull(saved);
        assertNull(saved.getQuantity());
    }

    @Test
    void shouldSavePositionWithZeroQuantity() {
        Position position = new Position();
        position.setAccountId(1);
        position.setSecurity("AAPL");
        position.setQuantity(0);

        Position saved = positionRepository.save(position);

        assertNotNull(saved);
        assertEquals(0, saved.getQuantity());
    }

    @Test
    void shouldSavePositionWithNegativeQuantity() {
        Position position = new Position();
        position.setAccountId(1);
        position.setSecurity("AAPL");
        position.setQuantity(-100);

        Position saved = positionRepository.save(position);

        assertNotNull(saved);
        assertEquals(-100, saved.getQuantity());
    }

    @Test
    void shouldCountPositions() {
        Position position1 = new Position();
        position1.setAccountId(1);
        position1.setSecurity("AAPL");
        entityManager.persistAndFlush(position1);

        Position position2 = new Position();
        position2.setAccountId(2);
        position2.setSecurity("GOOGL");
        entityManager.persistAndFlush(position2);

        long count = positionRepository.count();

        assertTrue(count >= 2);
    }

    @Test
    void shouldCheckIfPositionExists() {
        Position position = new Position();
        position.setAccountId(1);
        position.setSecurity("AAPL");
        entityManager.persistAndFlush(position);

        PositionID id = new PositionID(1, "AAPL");
        boolean exists = positionRepository.existsById(id);

        assertTrue(exists);
    }
}
