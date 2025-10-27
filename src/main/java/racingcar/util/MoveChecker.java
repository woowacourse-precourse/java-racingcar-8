package racingcar.util;

public class MoveChecker {
    private static final int MOVE_THRESHOLD = 4;

    public static boolean canMove(int number) {
        return number >= MOVE_THRESHOLD;
    }
}
