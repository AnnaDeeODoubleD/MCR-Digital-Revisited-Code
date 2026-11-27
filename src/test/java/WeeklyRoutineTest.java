import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WeeklyRoutineTest {
    @Test
    void testDayOfTheWeek() {
        WeeklyRoutine.dayOfTheWeek(2);
    }

    @Test
    void testMainSundayIsGardening() {

        //Arrange
        int day = 7;
        String expectedOutput = "I do gardening";

        //Act
        String actualOutput = WeeklyRoutine.activityOfTheWeek(7);

        //Assert
        assertEquals(expectedOutput, actualOutput);
    }
    @Test
    void testMainTuesdayIsGym() {
        //Arrange
        int day = 2;
        String expectedOutput = "I go to the gym";

        //Act
        String actualOutput = WeeklyRoutine.activityOfTheWeek(2);

        //Assert
        assertEquals(expectedOutput, actualOutput);
    }
    @Test
    void testMainWednesdayIsNothing() {
        //Arrange
        int day = 3;
        String expectedOutput = null;

        //Act
        String actualOutput = WeeklyRoutine.activityOfTheWeek(3);

        //Assert
        assertEquals(expectedOutput, actualOutput);
    }
}
