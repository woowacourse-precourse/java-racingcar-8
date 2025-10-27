package racingcar.domain;

public class MoveRule {
    private static final int MOVE_THRESHOLD = 4;

    public boolean canMove(int number) {
        return number >= MOVE_THRESHOLD;
    }
}
