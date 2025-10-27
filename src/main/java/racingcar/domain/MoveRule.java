package racingcar.domain;

public class MoveRule {
    private static final int THRESHOLD = 4;

    public boolean canMove(int n) {
        return n >= THRESHOLD;
    }
}
