import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ParkingChargesTest {
    @Test
    public void testCalculateCharges() {
        Assertions.assertEquals("Charges 300", ParkingCharges.calculateCharges(3));
        Assertions.assertEquals("Charges 350", ParkingCharges.calculateCharges(7));
        Assertions.assertEquals("Charges 500", ParkingCharges.calculateCharges(12));
        Assertions.assertEquals("Charges 700", ParkingCharges.calculateCharges(17));
        Assertions.assertEquals("Charges 400", ParkingCharges.calculateCharges(22));
    }
    @Test
    public void testCalculateChargesEdgeCases() {
        Assertions.assertEquals("Charges 300", ParkingCharges.calculateCharges(4));
        Assertions.assertEquals("Charges 350", ParkingCharges.calculateCharges(9));
        Assertions.assertEquals("Charges 500", ParkingCharges.calculateCharges(14));
        Assertions.assertEquals("Charges 700", ParkingCharges.calculateCharges(19));
        Assertions.assertEquals("Charges 400", ParkingCharges.calculateCharges(20));
    }

    @Test
    public void testCalculateChargesInvalidInput() {
        Assertions.assertEquals("Charges 300", ParkingCharges.calculateCharges(-1));
        Assertions.assertEquals("Charges 300", ParkingCharges.calculateCharges(0));
        Assertions.assertEquals("Charges 400", ParkingCharges.calculateCharges(25));
    }
}
