import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ParkingChargesTest {

    @BeforeEach
    public void resetCharges() {
        ParkingCharges.charges = 0;
    }

    // --- Standard Bracket Tests ---

    @Test
    public void testMidnightToFiveAmReturns300() {
        // Arrange
        int hourParked = 3;
        String expected = "Charges 300";

        // Act
        String actual = ParkingCharges.calculateCharges(hourParked);

        // Assert
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testFiveAmToTenAmReturns350() {
        // Arrange
        int hourParked = 7;
        String expected = "Charges 350";

        // Act
        String actual = ParkingCharges.calculateCharges(hourParked);

        // Assert
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testTenAmToThreePmReturns500() {
        // Arrange
        int hourParked = 12;
        String expected = "Charges 500";

        // Act
        String actual = ParkingCharges.calculateCharges(hourParked);

        // Assert
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testThreePmToEightPmReturns700() {
        // Arrange
        int hourParked = 17;
        String expected = "Charges 700";

        // Act
        String actual = ParkingCharges.calculateCharges(hourParked);

        // Assert
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testEightPmToMidnightReturns400() {
        // Arrange
        int hourParked = 22;
        String expected = "Charges 400";

        // Act
        String actual = ParkingCharges.calculateCharges(hourParked);

        // Assert
        Assertions.assertEquals(expected, actual);
    }

    // --- Boundary / Edge Case Tests ---

    @Test
    public void testBoundaryHour4Returns300() {
        // Arrange
        int hourParked = 4;
        String expected = "Charges 300";

        // Act
        String actual = ParkingCharges.calculateCharges(hourParked);

        // Assert
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testBoundaryHour9Returns350() {
        // Arrange
        int hourParked = 9;
        String expected = "Charges 350";

        // Act
        String actual = ParkingCharges.calculateCharges(hourParked);

        // Assert
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testBoundaryHour14Returns500() {
        // Arrange
        int hourParked = 14;
        String expected = "Charges 500";

        // Act
        String actual = ParkingCharges.calculateCharges(hourParked);

        // Assert
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testBoundaryHour19Returns700() {
        // Arrange
        int hourParked = 19;
        String expected = "Charges 700";

        // Act
        String actual = ParkingCharges.calculateCharges(hourParked);

        // Assert
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testBoundaryHour20Returns400() {
        // Arrange
        int hourParked = 20;
        String expected = "Charges 400";

        // Act
        String actual = ParkingCharges.calculateCharges(hourParked);

        // Assert
        Assertions.assertEquals(expected, actual);
    }

    // --- Invalid / Out-of-Range Input Tests ---

    @Test
    public void testNegativeHourInput() {
        // Arrange
        int hourParked = -1;
        String expected = "Charges 300";

        // Act
        String actual = ParkingCharges.calculateCharges(hourParked);

        // Assert
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testHourZeroInput() {
        // Arrange
        int hourParked = 0;
        String expected = "Charges 300";

        // Act
        String actual = ParkingCharges.calculateCharges(hourParked);

        // Assert
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testHourAbove23Input() {
        // Arrange
        int hourParked = 25;
        String expected = "Charges 400";

        // Act
        String actual = ParkingCharges.calculateCharges(hourParked);

        // Assert
        Assertions.assertEquals(expected, actual);
    }
}