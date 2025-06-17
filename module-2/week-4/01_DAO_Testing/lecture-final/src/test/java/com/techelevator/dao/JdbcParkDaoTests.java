package com.techelevator.dao;

import com.techelevator.model.Park;
import org.junit.Before;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

public class JdbcParkDaoTests extends BaseDaoTests {

    private static final Park PARK_1 = new Park(1, "Park 1", LocalDate.parse("1800-01-02"), 100, true);
    private static final Park PARK_2 = new Park(2, "Park 2", LocalDate.parse("1900-12-31"), 200, false);
    private static final Park PARK_3 = new Park(3, "Park 3", LocalDate.parse("2000-06-15"), 300, false);

    private JdbcParkDao sut;

    @Before
    public void setup() {
        sut = new JdbcParkDao(dataSource);
    }

    @Test
    public void getParkById_with_valid_id_returns_correct_park() {
        // Arrange

        // Act
        Park retrievedPark = sut.getParkById(1);
        Park retrievedPark2 = sut.getParkById(2);

        // Assert
        assertParksMatch(PARK_1, retrievedPark);
        assertParksMatch(PARK_2, retrievedPark2);
    }

    @Test
    public void getParkById_with_invalid_id_returns_null_park() {
        // Arrange

        // Act
        Park retrievedPark = sut.getParkById(-1);
        Park retrievedPark2 = sut.getParkById(234324);

        // Assert
        assertNull(retrievedPark);
        assertNull(retrievedPark2);
    }

    @Test
    public void getParksByState_with_valid_state_returns_correct_parks() {
        // Arrange

        // Act
        List<Park> parksInAA = sut.getParksByState("AA");
        List<Park> parksInBB = sut.getParksByState("BB");

        // Assert
        assertNotNull(parksInAA);
        assertEquals(2, parksInAA.size()); // parksInAA is correct size
        assertParksMatch(PARK_1, parksInAA.get(0)); // first park in parksInAA is PARK_1
        assertParksMatch(PARK_3, parksInAA.get(1)); // second park in parksInAA is PARK_3

        assertNotNull(parksInBB);
        assertEquals(1, parksInBB.size()); // parksInBB is correct size
        assertParksMatch(PARK_2, parksInBB.get(0)); // first park in parksInBB is PARK_2
    }

    @Test
    public void getParksByState_with_invalid_state_returns_empty_list() {
        // Arrange

        // Act
        List<Park> parksInXX = sut.getParksByState("XX");

        // Assert
        assertNotNull(parksInXX);
        assertEquals(0, parksInXX.size()); // parksInXX is empty
    }

    @Test
    public void createPark_creates_park() {
        // Arrange
        Park parkToInsert = new Park(-1, "Test Park", LocalDate.of(2024, 1, 20), 25.2, true);

        // Act
        Park insertedPark = sut.createPark(parkToInsert);

        assertNotNull(insertedPark);
        parkToInsert.setParkId(insertedPark.getParkId()); // ensure the park ids will match
        assertParksMatch(parkToInsert, insertedPark);

        Park retrievedPark = sut.getParkById(insertedPark.getParkId());
        assertNotNull(retrievedPark);
        assertParksMatch(parkToInsert, retrievedPark);
    }

    @Test
    public void updatePark_updates_park() {
        // Arrange
        Park parkToUpdate = new Park(1, "Test Park", LocalDate.of(2024, 1, 20), 25.2, false);

        // Act
        Park updatedPark = sut.updatePark(parkToUpdate);

        // Assert
        assertNotNull(updatedPark);
        assertParksMatch(parkToUpdate, updatedPark);

        Park retrievedPark = sut.getParkById(parkToUpdate.getParkId());
        assertNotNull(retrievedPark);
        assertParksMatch(parkToUpdate, retrievedPark);
    }

    @Test
    public void deleteParkById_deletes_park() {
        // Act
        int countOfValidParksDeleted = sut.deleteParkById(1);
        int countOfInvalidParksDeleted = sut.deleteParkById(-1);

        // Assert
        assertEquals(1, countOfValidParksDeleted);
        assertEquals(0, countOfInvalidParksDeleted);
    }

    @Test
    public void linkParkState_adds_park_to_list_of_parks_in_state() {
        // Act
        sut.linkParkState(1, "BB");
        sut.linkParkState(2, "AA");

        // Assert
        List<Park> parksInBB = sut.getParksByState("BB");
        List<Park> parksInAA = sut.getParksByState("AA");

        assertParksMatch(PARK_1, parksInBB.get(0)); // PARK_1 should be the first park in state "BB"
        assertParksMatch(PARK_2, parksInAA.get(1)); // PARK_2 should be the second park in state "AA"
    }

    @Test
    public void unlinkParkState_removes_park_from_list_of_parks_in_state() {
        // Act
        sut.unlinkParkState(1, "AA");
        sut.unlinkParkState(2, "BB");

        // Assert
        List<Park> parksInAA = sut.getParksByState("AA");
        List<Park> parksInBB = sut.getParksByState("BB");

        assertNotNull(parksInAA);
        assertEquals(1, parksInAA.size()); // parksInAA should be reduced from 2 parks to 1 park
        assertParksMatch(PARK_3, parksInAA.get(0)); // PARK_3 should be the first park in state "AA"

        assertNotNull(parksInBB);
        assertEquals(0, parksInBB.size()); // parksInBB should be reduced from 1 park to 0 parks
    }

    private void assertParksMatch(Park expected, Park actual) {
        assertEquals(expected.getParkId(), actual.getParkId());
        assertEquals(expected.getParkName(), actual.getParkName());
        assertEquals(expected.getDateEstablished(), actual.getDateEstablished());
        assertEquals(expected.getArea(), actual.getArea(), 0.1);
        assertEquals(expected.getHasCamping(), actual.getHasCamping());
    }

}
