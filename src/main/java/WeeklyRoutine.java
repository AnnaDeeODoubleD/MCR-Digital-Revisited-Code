public class WeeklyRoutine {
    static String dayOfTheWeek(int day) {

        if (day <= 5) {

            return "It's a weekday!";
        } else {
            return "It's the weekend!";
        }
    }
    static String activityOfTheWeek(int day) {
         if((day == 2) || (day == 4)) {
            return "I go to the gym";
    } else if( day == 7){
            return "I do gardening";
        }
        return null;
    }
}
