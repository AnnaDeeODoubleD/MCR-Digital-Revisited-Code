public class ParkingCharges {

    static int midnightToFiveAm = 300;
    static int fiveAmToTenAm = 350;
    static int tenAmToThreePm = 500;
    static int threePmToEightPm = 700;
    static int eightPmToMidnight = 400;
    static int charges = 0;

    public static void main() {}

    public static String calculateCharges(int hourParked) {
    int charges = 0;
        if (hourParked <= 4) {
                charges += midnightToFiveAm;
            } else if (hourParked <= 9) {
                charges += fiveAmToTenAm;
            } else if (hourParked <= 14) {
                charges += tenAmToThreePm;
            } else if (hourParked <= 19) {
                charges += threePmToEightPm;
            } else {
                charges += eightPmToMidnight;
            }
            return "Charges " + charges;
        }
    }





