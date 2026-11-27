import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WeeklyRoutineTest {
    @Test
    void testDayOfTheWeek() {
        WeeklyRoutine.dayOfTheWeek(2);
    }

    @Test
    void testMainSundayIsGardening() {
        int day = 7;
        String expectedOutput = "I do gardening";
        String actualOutput = WeeklyRoutine.activityOfTheWeek(7);
        assertEquals(expectedOutput, actualOutput);
    }
    @Test
    void testMainTuesdayIsGym() {
        int day = 2;
        String expectedOutput = "I go to the gym";
        String actualOutput = WeeklyRoutine.activityOfTheWeek(2);
        assertEquals(expectedOutput, actualOutput);
    }
    @Test
    void testMainWednesdayIsNothing() {
        int day = 3;
        String expectedOutput = null;
        String actualOutput = WeeklyRoutine.activityOfTheWeek(3);
        assertEquals(expectedOutput, actualOutput);
    }
}
