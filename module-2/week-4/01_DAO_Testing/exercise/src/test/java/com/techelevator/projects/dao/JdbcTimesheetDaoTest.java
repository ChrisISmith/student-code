package com.techelevator.projects.dao;

import com.techelevator.projects.model.Timesheet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

public class JdbcTimesheetDaoTest extends BaseDaoTest {

    private static final Timesheet TIMESHEET_1 = new Timesheet(1, 1, 1,
            LocalDate.parse("2021-01-01"), 1.0, true, "Timesheet 1");
    private static final Timesheet TIMESHEET_2 = new Timesheet(2, 1, 1,
            LocalDate.parse("2021-01-02"), 1.5, true, "Timesheet 2");
    private static final Timesheet TIMESHEET_3 = new Timesheet(3, 2, 1,
            LocalDate.parse("2021-01-01"), 0.25, true, "Timesheet 3");
    private static final Timesheet TIMESHEET_4 = new Timesheet(4, 2, 2,
            LocalDate.parse("2021-02-01"), 2.0, false, "Timesheet 4");

    private JdbcTimesheetDao sut;


    @BeforeEach
    public void setup() {

        sut = new JdbcTimesheetDao(dataSource);
    }

    @Test
    public void getTimesheetById_with_valid_id_returns_correct_timesheet() {

        // arrange

        // Act
        Timesheet retrievedTimesheet = sut.getTimesheetById(1);

        // assert
        assertTimesheetsMatch(TIMESHEET_1, retrievedTimesheet);

    }

    @Test
    public void getTimesheetById_with_invalid_id_returns_null_timesheet() {

        // arrange

        // Act
        Timesheet retrievedTimesheet = sut.getTimesheetById(-1);

        // assert
        assertNull(retrievedTimesheet);
    }

    @Test
    public void getTimesheetsByEmployeeId_with_valid_employee_id_returns_list_of_timesheets_for_employee() {

        // arrange

        // Act
        List<Timesheet> timesheetWithEmployeeId = sut.getTimesheetsByEmployeeId(2);

        // assert
        assertNotNull(timesheetWithEmployeeId);
        assertEquals(2,timesheetWithEmployeeId.size());
        assertTimesheetsMatch(TIMESHEET_3, timesheetWithEmployeeId.get(0));

    }

    @Test
    public void getTimesheetsByEmployeeId_with_invalid_employee_id_returns_empty_list_of_timesheets() {
        List<Timesheet> timesheetWithInvalidEmployeeId = sut.getTimesheetsByEmployeeId(9);

        // assert
        assertNotNull(timesheetWithInvalidEmployeeId);
        assertEquals(0,timesheetWithInvalidEmployeeId.size());

    }

    @Test
    public void getTimesheetsByProjectId_with_invalid_project_id_returns_empty_list_of_timesheets() {
        List<Timesheet> timesheetWithInvalidProjectId = sut.getTimesheetsByProjectId(9);

        // assert
        assertNotNull(timesheetWithInvalidProjectId);
        assertEquals(0,timesheetWithInvalidProjectId.size());


    }

    @Test
    public void createTimesheet_creates_timesheet() {

        // arrange
        Timesheet timesheetToInsert = new Timesheet(-1,1, 2, LocalDate.parse("2021-01-02"), 2.5, true, "test timesheet");

        // Act
        Timesheet insertedTimesheet = sut.createTimesheet(timesheetToInsert);

        // assert
        assertNotNull(insertedTimesheet);
        timesheetToInsert.setTimesheetId(insertedTimesheet.getTimesheetId()); // insure timesheet IDs will match
        assertTimesheetsMatch(timesheetToInsert,insertedTimesheet);

        int newId = insertedTimesheet.getTimesheetId();
        assertTrue(newId > 0);

        Timesheet retrievedTimesheet = sut.getTimesheetById(insertedTimesheet.getTimesheetId());
        assertNotNull(retrievedTimesheet);
        assertTimesheetsMatch(timesheetToInsert,retrievedTimesheet);

    }

    @Test
    public void deleteTimesheetById_deletes_timesheet() {

        // arrange

        // Act
        int countOfTimesheetsDeleted = sut.deleteTimesheetById(1);

        // assert
        assertEquals(1,countOfTimesheetsDeleted);

        Timesheet retrievedTimesheet = sut.getTimesheetById(1);
        assertNull(retrievedTimesheet);
    }

    @Test
    public void getBillableHours_returns_correct_total() {

        // arrange

        // Act
        double totalHours = sut.getBillableHours(1, 1);

        // assert
        assertEquals(2.5, totalHours, "The total billable hours should be 2.5");

    }

    private void assertTimesheetsMatch(Timesheet expected, Timesheet actual) {
        assertEquals(expected.getTimesheetId(), actual.getTimesheetId());
        assertEquals(expected.getEmployeeId(), actual.getEmployeeId());
        assertEquals(expected.getProjectId(), actual.getProjectId());
        assertEquals(expected.getDateWorked(), actual.getDateWorked());
        assertEquals(expected.getHoursWorked(), actual.getHoursWorked(), 0.001);
        assertEquals(expected.isBillable(), actual.isBillable());
        assertEquals(expected.getDescription(), actual.getDescription());
    }

}
