import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GolfScoreTest {
    @org.junit.jupiter.api.Test
    void testGolfScore() {
        //Arrange
        int par = 5;
        int strokes = 4;
        String expectedOutput = "Birdie";

        //Act
        String actualOutput = GolfScore.getScore(par, strokes).getScoreLabel();

        //Assert
        assertEquals(expectedOutput, actualOutput);
    }
    @Test
    void testGolfScoreInvalid() {
        //Arrange
        int par = 0;
        int strokes = 4;
        String expectedOutput = "Invalid strokes";

        //Act
        String actualOutput = GolfScore.getScore(par, strokes).getScoreLabel();

        //Assert
        assertEquals(expectedOutput, actualOutput);
    }
    @Test
    void testGolfScoreHoleInOne() {
        //Arrange
        int par = 4;
        int strokes = 1;
        String expectedOutput = "Hole in one!";

        //Act
        String actualOutput = GolfScore.getScore(par, strokes).getScoreLabel();

        //Assert
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    void testGolfScoreQuit() {
        //Arrange
        int par = 4;
        int strokes = 10;
        String expectedOutput = "Quit";

        //Act
        String actualOutput = GolfScore.getScore(par, strokes).getScoreLabel();

        //Assert
        assertEquals(expectedOutput, actualOutput);
    }
    @Test
    void testGolfScoreDoubleBogey() {
        //Arrange
        int par = 4;
        int strokes = 6;
        String expectedOutput = "Double Bogey";

        //Act
        String actualOutput = GolfScore.getScore(par, strokes).getScoreLabel();

        //Assert
        assertEquals(expectedOutput, actualOutput);
    }
    @Test
    void testGolfScoreBogey() {
        //Arrange
        int par = 4;
        int strokes = 5;
        String expectedOutput = "Bogey";

        //Act
        String actualOutput = GolfScore.getScore(par, strokes).getScoreLabel();

        //Assert
        assertEquals(expectedOutput, actualOutput);
    }
@Test
    void testGolfScorePar() {
        //Arrange
        int par = 4;
        int strokes = 4;
        String expectedOutput = "Par";

        //Act
        String actualOutput = GolfScore.getScore(par, strokes).getScoreLabel();

        //Assert
        assertEquals(expectedOutput, actualOutput);
    }
    @Test
    void testGolfScoreEagle() {
        //Arrange
        int par = 5;
        int strokes = 3;
        String expectedOutput = "Eagle";

        //Act
        String actualOutput = GolfScore.getScore(par, strokes).getScoreLabel();

        //Assert
        assertEquals(expectedOutput, actualOutput);
    }
}