package racingcar.domain.util;

public class NotMovableNumberGenerator implements NumberGenerator {
    private static final int NOT_MOVABLE_NUMBER = 3;

    @Override
    public int generate() {
        return NOT_MOVABLE_NUMBER;
    }
}
