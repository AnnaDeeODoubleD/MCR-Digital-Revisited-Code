public class GolfScore {

    public enum ScoreType {
        HOLE_IN_ONE("Hole in one!"),
        EAGLE("Eagle"),
        BIRDIE("Birdie"),
        PAR("Par"),
        BOGEY("Bogey"),
        DOUBLE_BOGEY("Double Bogey"),
        QUIT("Quit"),
        INVALID("Invalid strokes");

        public String scoreLabel;
        ScoreType(String scoreLabel) {
            this.scoreLabel = scoreLabel;
        }
        public String getScoreLabel(){
            return scoreLabel;
        }
    }


    public static void main(String[] args) {
        int par = 4;
        int strokes = 3;

        ScoreType result = getScore(par, strokes);
        System.out.println(result.getScoreLabel()); // Prints only: Birdie
    }

    public static ScoreType getScore(int par, int strokes) {
        if(strokes <= 0 || par <= 0) {
            return ScoreType.INVALID;
        }
        if(strokes == 1) {
            return ScoreType.HOLE_IN_ONE;
        }

        int difference = strokes - par;
        return switch (difference) {
            case -2 -> ScoreType.EAGLE;
            case -1 -> ScoreType.BIRDIE;
            case 0 -> ScoreType.PAR;
            case 1 -> ScoreType.BOGEY;
            case 2 -> ScoreType.DOUBLE_BOGEY;
            default -> ScoreType.QUIT;
        };
    }
}
