package racingcar;

public class RacingUtil {

    private static final int RANDOM_MIN = 0;
    private static final int RANDOM_MAX = 9;
    private static final int MOVE_THRESHOLD = 4;
    private static final char PROGRESS_CHAR = '-';

    private Boolean isRandomNumberAtLeastFour(int randomNumber) {
        return randomNumber >= MOVE_THRESHOLD;
    }
}
